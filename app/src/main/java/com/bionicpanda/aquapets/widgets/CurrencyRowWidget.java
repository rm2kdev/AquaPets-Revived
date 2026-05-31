package com.bionicpanda.aquapets.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.utilities.BPApplication;

/* loaded from: classes.dex */
public class CurrencyRowWidget extends RelativeLayout {

    /* renamed from: a, reason: collision with root package name */
    RelativeLayout f380a;
    private ImageView b;
    private ImageView c;
    private TextView d;
    private TextView e;
    private TextView f;

    public CurrencyRowWidget(Context context, int i, String str, String str2, String str3, int i2) {
        super(context);
        setId(i2 + 8000);
        a(context, i, str3, i2);
        a(context, str, i2);
        b(context, str2, i2);
    }

    public void a(Context context, int i, String str, int i2) {
        Resources resources = context.getResources();
        this.f380a = new RelativeLayout(context);
        this.f380a.setId(i2 + 9000);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(9);
        this.b = new ImageView(context);
        this.b.setBackgroundDrawable(resources.getDrawable(R.drawable.icon_blue_shop_square));
        this.f380a.addView(this.b, layoutParams);
        this.c = new ImageView(context);
        this.c.setBackgroundDrawable(resources.getDrawable(i));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        this.f380a.addView(this.c, layoutParams2);
        this.f = new TextView(context);
        this.f.setText(str);
        this.f.setTypeface(BPApplication.a());
        this.f.setTextSize(0, resources.getDimension(R.dimen.currency_num_font_size));
        this.f.setTextColor(-16777216);
        this.f.setPadding(0, resources.getDimensionPixelOffset(R.dimen.currency_num_padding_top), 0, 0);
        this.f.setGravity(80);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.setMargins(7, 0, 0, 5);
        layoutParams3.addRule(15);
        this.f380a.addView(this.f, layoutParams3);
        addView(this.f380a, new RelativeLayout.LayoutParams(-2, -2));
    }

    public void a(Context context, String str, int i) {
        Resources resources = context.getResources();
        this.d = new TextView(context);
        this.d.setId(ScreenshotCaptureCallback + 9700);
        this.d.setText(str);
        this.d.setTypeface(BPApplication.a());
        this.d.setTextSize(0, resources.getDimension(R.dimen.currency_num_font_size));
        this.d.setTextColor(-1);
        this.d.setPadding(0, 7, 0, 0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(1, ScreenshotCaptureCallback + 9000);
        layoutParams.setMargins(7, 0, 0, 0);
        addView(this.d, layoutParams);
    }

    public void b(Context context, String str, int i) {
        Resources resources = context.getResources();
        this.e = new TextView(context);
        this.e.setText(str);
        this.e.setTypeface(BPApplication.a());
        this.e.setTextSize(0, resources.getDimension(R.dimen.currency_num_font_size));
        this.e.setTextColor(-16777216);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(1, ScreenshotCaptureCallback + 9000);
        layoutParams.addRule(3, ScreenshotCaptureCallback + 9700);
        layoutParams.setMargins(7, 0, 0, 0);
        addView(this.e, layoutParams);
    }
}
