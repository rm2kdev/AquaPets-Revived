package com.google.ads;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.ads.util.AdUtil;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class AdView extends RelativeLayout implements a {
    private static final com.google.ads.b.e b = com.google.ads.b.e.f422a.b();

    /* renamed from: a, reason: collision with root package name */
    protected com.google.ads.b.m f396a;

    public AdView(Activity activity, g gVar, String str) {
        super(activity.getApplicationContext());
        try {
            a(activity, gVar, (AttributeSet) null);
            b(activity, gVar, null);
            a(activity, gVar, str);
        } catch (com.google.ads.b.f e) {
            a(activity, e.c("Could not initialize AdView"), gVar, (AttributeSet) null);
            e.a("Could not initialize AdView");
        }
    }

    protected AdView(Activity activity, g[] gVarArr, String str) {
        this(activity, new g(0, 0), str);
        a(gVarArr);
    }

    public AdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public AdView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet);
    }

    void a(Context context, String str, int i, g gVar, AttributeSet attributeSet) {
        if (gVar == null) {
            gVar = g.b;
        }
        g a2 = g.a(gVar, context.getApplicationContext());
        if (getChildCount() == 0) {
            TextView textView = attributeSet == null ? new TextView(context) : new TextView(context, attributeSet);
            textView.setGravity(17);
            textView.setText(str);
            textView.setTextColor(i);
            textView.setBackgroundColor(-16777216);
            LinearLayout linearLayout = attributeSet == null ? new LinearLayout(context) : new LinearLayout(context, attributeSet);
            linearLayout.setGravity(17);
            LinearLayout linearLayout2 = attributeSet == null ? new LinearLayout(context) : new LinearLayout(context, attributeSet);
            linearLayout2.setGravity(17);
            linearLayout2.setBackgroundColor(i);
            int a3 = AdUtil.a(context, a2.a());
            int a4 = AdUtil.a(context, a2.b());
            linearLayout.addView(textView, a3 - 2, a4 - 2);
            linearLayout2.addView(linearLayout);
            addView(linearLayout2, a3, a4);
        }
    }

    private boolean a(Context context, g gVar, AttributeSet attributeSet) {
        if (AdUtil.c(context)) {
            return true;
        }
        a(context, "You must have AdActivity declared in AndroidManifest.xml with configChanges.", gVar, attributeSet);
        return false;
    }

    private boolean b(Context context, g gVar, AttributeSet attributeSet) {
        if (AdUtil.b(context)) {
            return true;
        }
        a(context, "You must have INTERNET and ACCESS_NETWORK_STATE permissions in AndroidManifest.xml.", gVar, attributeSet);
        return false;
    }

    private void a(Context context, String str, g gVar, AttributeSet attributeSet) {
        com.google.ads.util.g.b(str);
        a(context, str, -65536, gVar, attributeSet);
    }

    g[] a(String str) {
        g gVar;
        String[] split = str.split(",");
        g[] gVarArr = new g[split.length];
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (trim.matches("^(\\d+|FULL_WIDTH)\\s*[xX]\\s*(\\d+|AUTO_HEIGHT)$")) {
                String[] split2 = trim.split("[xX]");
                split2[0] = split2[0].trim();
                split2[1] = split2[1].trim();
                try {
                    gVar = new g("FULL_WIDTH".equals(split2[0]) ? -1 : Integer.parseInt(split2[0]), "AUTO_HEIGHT".equals(split2[1]) ? -2 : Integer.parseInt(split2[1]));
                } catch (NumberFormatException e) {
                    return null;
                }
            } else {
                gVar = "BANNER".equals(trim) ? g.b : "SMART_BANNER".equals(trim) ? g.f470a : "IAB_MRECT".equals(trim) ? g.c : "IAB_BANNER".equals(trim) ? g.d : "IAB_LEADERBOARD".equals(trim) ? g.e : "IAB_WIDE_SKYSCRAPER".equals(trim) ? g.f : null;
            }
            if (gVar == null) {
                return null;
            }
            gVarArr[i] = gVar;
        }
        return gVarArr;
    }

    private void a(Context context, AttributeSet attributeSet) {
        g[] gVarArr;
        com.google.ads.b.f fVar;
        if (attributeSet != null) {
            try {
                String b2 = b("adSize", context, attributeSet, true);
                g[] a2 = a(b2);
                if (a2 != null) {
                    try {
                        if (a2.length != 0) {
                            if (!a("adUnitId", attributeSet)) {
                                throw new com.google.ads.b.f("Required XML attribute \"adUnitId\" missing", true);
                            }
                            if (isInEditMode()) {
                                a(context, "Ads by Google", -1, a2[0], attributeSet);
                                return;
                            }
                            String b3 = b("adUnitId", context, attributeSet, true);
                            boolean a3 = a("loadAdOnCreate", context, attributeSet, false);
                            if (context instanceof Activity) {
                                Activity activity = (Activity) context;
                                a(activity, a2[0], attributeSet);
                                b(activity, a2[0], attributeSet);
                                if (a2.length == 1) {
                                    a(activity, a2[0], b3);
                                } else {
                                    a(activity, new g(0, 0), b3);
                                    a(a2);
                                }
                                if (a3) {
                                    Set<String> c = c("testDevices", context, attributeSet, false);
                                    if (c.contains("TEST_EMULATOR")) {
                                        c.remove("TEST_EMULATOR");
                                        c.add(d.f466a);
                                    }
                                    a(new d().b(c).a(c("keywords", context, attributeSet, false)));
                                    return;
                                }
                                return;
                            }
                            throw new com.google.ads.b.f("AdView was initialized with a Context that wasn't an Activity.", true);
                        }
                    } catch (com.google.ads.b.f e) {
                        fVar = e;
                        gVarArr = a2;
                        a(context, fVar.c("Could not initialize AdView"), (gVarArr == null || gVarArr.length <= 0) ? g.b : gVarArr[0], attributeSet);
                        fVar.a("Could not initialize AdView");
                        if (!isInEditMode()) {
                            fVar.b("Could not initialize AdView");
                            return;
                        }
                        return;
                    }
                }
                throw new com.google.ads.b.f("Attribute \"adSize\" invalid: " + b2, true);
            } catch (com.google.ads.b.f e2) {
                gVarArr = null;
                fVar = e2;
            }
        }
    }

    private boolean a(String str, Context context, AttributeSet attributeSet, boolean z) {
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/lib/com.google.ads", str);
        boolean attributeBooleanValue = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/lib/com.google.ads", str, z);
        if (attributeValue != null) {
            String packageName = context.getPackageName();
            if (attributeValue.matches("^@([^:]+)\\:(.*)$")) {
                packageName = attributeValue.replaceFirst("^@([^:]+)\\:(.*)$", "$1");
                attributeValue = attributeValue.replaceFirst("^@([^:]+)\\:(.*)$", "@$2");
            }
            if (attributeValue.startsWith("@bool/")) {
                String substring = attributeValue.substring("@bool/".length());
                TypedValue typedValue = new TypedValue();
                try {
                    getResources().getValue(packageName + ":bool/" + substring, typedValue, true);
                    if (typedValue.type == 18) {
                        return typedValue.data != 0;
                    }
                    throw new com.google.ads.b.f("Resource " + str + " was not a boolean: " + typedValue, true);
                } catch (Resources.NotFoundException e) {
                    throw new com.google.ads.b.f("Could not find resource for " + str + ": " + attributeValue, true, e);
                }
            }
        }
        return attributeBooleanValue;
    }

    private String b(String str, Context context, AttributeSet attributeSet, boolean z) {
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/lib/com.google.ads", str);
        if (attributeValue != null) {
            String packageName = context.getPackageName();
            if (attributeValue.matches("^@([^:]+)\\:(.*)$")) {
                packageName = attributeValue.replaceFirst("^@([^:]+)\\:(.*)$", "$1");
                attributeValue = attributeValue.replaceFirst("^@([^:]+)\\:(.*)$", "@$2");
            }
            if (attributeValue.startsWith("@string/")) {
                String substring = attributeValue.substring("@string/".length());
                TypedValue typedValue = new TypedValue();
                try {
                    getResources().getValue(packageName + ":string/" + substring, typedValue, true);
                    if (typedValue.string != null) {
                        attributeValue = typedValue.string.toString();
                    } else {
                        throw new com.google.ads.b.f("Resource " + str + " was not a string: " + typedValue, true);
                    }
                } catch (Resources.NotFoundException e) {
                    throw new com.google.ads.b.f("Could not find resource for " + str + ": " + attributeValue, true, e);
                }
            }
        }
        if (z && attributeValue == null) {
            throw new com.google.ads.b.f("Required XML attribute \"" + str + "\" missing", true);
        }
        return attributeValue;
    }

    private Set<String> c(String str, Context context, AttributeSet attributeSet, boolean z) {
        String b2 = b(str, context, attributeSet, z);
        HashSet hashSet = new HashSet();
        if (b2 != null) {
            String[] split = b2.split(",");
            for (String str2 : split) {
                String trim = str2.trim();
                if (trim.length() != 0) {
                    hashSet.add(trim);
                }
            }
        }
        return hashSet;
    }

    private boolean a(String str, AttributeSet attributeSet) {
        return attributeSet.getAttributeValue("http://schemas.android.com/apk/lib/com.google.ads", str) != null;
    }

    private void a(Activity activity, g gVar, String str) {
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setFocusable(false);
        this.f396a = new com.google.ads.b.m(this, activity, gVar, str, frameLayout, false);
        setGravity(17);
        try {
            ViewGroup a2 = com.google.ads.b.v.a(activity, this.f396a);
            if (a2 != null) {
                a2.addView(frameLayout, -2, -2);
                addView(a2, -2, -2);
            } else {
                addView(frameLayout, -2, -2);
            }
        } catch (VerifyError e) {
            com.google.ads.util.g.a("Gestures disabled: Not supported on this version of Android.", e);
            addView(frameLayout, -2, -2);
        }
    }

    public boolean a() {
        if (this.f396a == null) {
            return false;
        }
        return this.f396a.r();
    }

    public void a(d dVar) {
        if (this.f396a != null) {
            if (a()) {
                this.f396a.e();
            }
            this.f396a.a(dVar);
        }
    }

    public void a(c cVar) {
        this.f396a.h().o.a(cVar);
    }

    private void a(g... gVarArr) {
        g[] gVarArr2 = new g[gVarArr.length];
        for (int i = 0; i < gVarArr.length; i++) {
            gVarArr2[i] = g.a(gVarArr[i], getContext());
        }
        this.f396a.h().n.a(gVarArr2);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        com.google.ads.b.d k;
        if (!isInEditMode() && (k = this.f396a.k()) != null) {
            k.setVisibility(0);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (!isInEditMode() && this.f396a.h().g.a().b() && i != 0 && this.f396a.h().l.a() != null && this.f396a.h().e.a() != null) {
            if (AdActivity.b() && !AdActivity.c()) {
                b.a(this.f396a.h().e.a(), "onopeninapp", null);
            } else {
                b.a(this.f396a.h().e.a(), "onleaveapp", null);
            }
        }
    }
}
