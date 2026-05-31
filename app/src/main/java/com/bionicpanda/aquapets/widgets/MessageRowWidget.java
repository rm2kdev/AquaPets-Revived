package com.bionicpanda.aquapets.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.facebook.widget.PlacePickerFragment;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes.dex */
public class MessageRowWidget extends RelativeLayout {

    /* renamed from: a, reason: collision with root package name */
    public com.bionicpanda.aquapets.game.TankWallComment f391a;
    private RelativeLayout b;
    private RelativeLayout c;
    private TextView d;
    private TextView e;
    private TextView f;
    private ImageView g;
    private ImageView h;

    public MessageRowWidget(Context context, com.bionicpanda.aquapets.game.TankWallComment nVar, int i) {
        super(context);
        this.f391a = nVar;
        Resources resources = context.getResources();
        try {
            this.b = new RelativeLayout(context);
            this.b.setBackgroundColor(Color.parseColor(ScreenshotCaptureCallback % 2 == 0 ? "#BEE6F4" : "#99D6EC"));
            this.b.setId(2001);
            this.c = new RelativeLayout(context);
            this.c.setId(PlacePickerFragment.DEFAULT_RADIUS_IN_METERS);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(5);
            layoutParams.addRule(15);
            this.h = new ImageView(context);
            this.h.setImageResource(R.drawable.icon_blue_shop_square);
            this.h.setSoundEffectsEnabled(false);
            this.c.addView(this.h, layoutParams);
            this.c.setSoundEffectsEnabled(false);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(14);
            layoutParams2.addRule(15);
            this.g = new ImageView(context);
            this.g.setImageResource(resources.getIdentifier(nVar.d(), "drawable", context.getPackageName()));
            this.g.setId(6001);
            this.g.setSoundEffectsEnabled(false);
            this.c.addView(this.g, layoutParams2);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(5);
            layoutParams3.addRule(15);
            this.b.addView(this.c, layoutParams3);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams4.addRule(1, this.c.getId());
            this.d = new TextView(context);
            this.d.setTypeface(BPApplication.a());
            this.d.setTextSize(resources.getDimension(R.dimen.standard_itemName_font_size));
            this.d.setTextColor(Color.parseColor("#224188"));
            this.d.setText(nVar.b());
            this.d.setId(3001);
            this.d.setPadding(10, 0, 0, 0);
            this.b.addView(this.d, layoutParams4);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams5.addRule(1, this.c.getId());
            layoutParams5.addRule(3, this.d.getId());
            this.e = new TextView(context);
            this.e.setTypeface(BPApplication.a());
            this.e.setTextSize(resources.getDimension(R.dimen.standard_itemName_font_size));
            this.e.setTextColor(-16777216);
            this.e.setText(nVar.a());
            this.e.setId(4001);
            this.e.setPadding(10, 0, 0, 0);
            this.b.addView(this.e, layoutParams5);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams6.addRule(1, this.d.getId());
            this.f = new TextView(context);
            this.f.setTypeface(BPApplication.a());
            this.f.setTextSize(resources.getDimension(R.dimen.friend_widget_update_font_size));
            this.f.setTextColor(Color.parseColor("#224188"));
            this.f.setText(a(nVar.c()));
            this.f.setId(5001);
            this.f.setPadding(30, 10, 0, 0);
            this.b.addView(this.f, layoutParams6);
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams7.addRule(14);
            layoutParams7.addRule(15);
            addView(this.b, layoutParams7);
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.b(e);
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO CREATE ROD WIDGET", new Object[0]);
        }
    }

    public RelativeLayout a() {
        return this.c;
    }

    public RelativeLayout b() {
        return this.b;
    }

    public void a(Context context, com.bionicpanda.aquapets.game.TankWallComment nVar, int i) {
        Resources resources = context.getResources();
        this.b.setBackgroundColor(Color.parseColor(ScreenshotCaptureCallback % 2 == 0 ? "#BEE6F4" : "#99D6EC"));
        this.d.setText(nVar.b());
        this.d.setTextColor(Color.parseColor("#224188"));
        this.e.setText(nVar.a());
        this.e.setTextColor(-16777216);
        this.f.setText(a(nVar.c()));
        this.f.setTextColor(Color.parseColor("#224188"));
        this.g.setImageResource(resources.getIdentifier(nVar.d(), "drawable", context.getPackageName()));
        this.f391a = nVar;
    }

    private String a(Long l) {
        return new SimpleDateFormat("MMM dd 'at' hh:mm a").format(new Date(l.longValue()));
    }
}
