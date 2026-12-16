shader_type canvas_item;
// Draws portrait artwork into a control of any shape without black bars.
// art_rect = where the sharp art sits (control pixels). Outside it:
//   mode 0 (extend): edge pixels are stretched outward and blurred across the
//                    seam direction, so sky/sea bands continue smoothly.
//   mode 1 (mirror): to the right of the art, the band [band_start, 1] (scenery
//                    with no landmarks) repeats back and forth, so seams are
//                    continuous and huts/docks are never duplicated.

// The art is bound as a uniform (set by Backdrop) instead of passing TEXTURE to a helper:
// stage built-ins cannot be function arguments on every renderer (headless compiler error).
uniform sampler2D art_tex : filter_linear, repeat_disable;
uniform vec2 ctrl_size;
uniform vec4 art_rect;
uniform int mode = 0;
uniform float blur = 0.05;
uniform float seam = 0.06;
uniform float band_start = 0.63;

vec2 to_art(vec2 uv) {
	return (uv * ctrl_size - art_rect.xy) / art_rect.zw;
}

vec4 extended(vec2 a) {
	vec2 c = clamp(a, vec2(0.002), vec2(0.998));
	vec2 out_d = max(max(-a, a - 1.0), vec2(0.0));
	// blur perpendicular to the direction we stepped out in
	vec2 dir = out_d.x >= out_d.y ? vec2(0.0, 1.0) : vec2(1.0, 0.0);
	float r = blur + 0.25 * max(out_d.x, out_d.y) * blur * 4.0;
	vec4 acc = vec4(0.0);
	for (int i = -8; i <= 8; i++) {
		acc += texture(art_tex, clamp(c + dir * r * float(i) / 8.0, vec2(0.0), vec2(1.0)));
	}
	return acc / 17.0;
}

void fragment() {
	vec2 a = to_art(UV);
	if (mode == 1) {
		vec2 m = clamp(a, vec2(0.0), vec2(1.0));
		if (a.x > 1.0) {
			float bw = 1.0 - band_start;
			float t = mod(a.x - 1.0, 2.0 * bw);
			m.x = t < bw ? 1.0 - t : band_start + (t - bw);
		} else if (a.x < 0.0) {
			float bw = band_start;
			float t = mod(-a.x, 2.0 * bw);
			m.x = t < bw ? t : bw - (t - bw);
		}
		COLOR = texture(art_tex, m);
	} else {
		bool inside = a.x >= 0.0 && a.x <= 1.0 && a.y >= 0.0 && a.y <= 1.0;
		if (inside) {
			vec4 sharp = texture(art_tex, a);
			// soften the last strip of art so it blends into the extension
			float ex = min(a.x, 1.0 - a.x);
			float ey = min(a.y, 1.0 - a.y);
			bool ext_x = art_rect.x > 0.5;
			bool ext_y = art_rect.y > 0.5;
			float w = 1.0;
			if (ext_x) w = min(w, smoothstep(0.0, seam, ex));
			if (ext_y) w = min(w, smoothstep(0.0, seam, ey));
			COLOR = w < 1.0 ? mix(extended(a), sharp, w) : sharp;
		} else {
			COLOR = extended(a);
		}
	}
}
