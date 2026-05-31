package com.bionicpanda.aquapets.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.facebook.widget.PlacePickerFragment;
import com.flurry.org.codehaus.jackson.util.BufferRecycler;

/* loaded from: classes.dex */
public class InviteContactRowWidget extends RelativeLayout {
    public static PlayerData b;

    /* renamed from: a, reason: collision with root package name */
    public com.bionicpanda.aquapets.game.InviteContact f387a;
    private RelativeLayout c;
    private TextView d;
    private ImageView e;
    private Button f;
    private ImageView g;

    public InviteContactRowWidget(Context context, com.bionicpanda.aquapets.game.InviteContact oVar, PlayerData playerData, int i) {
        super(context);
        b = playerData;
        this.f387a = oVar;
        Resources resources = context.getResources();
        Resources resources2 = context.getResources();
        try {
            this.c = new RelativeLayout(context);
            this.f = new Button(context);
            this.e = new ImageView(context);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(5);
            layoutParams.addRule(15);
            this.c.setId(PlacePickerFragment.DEFAULT_RADIUS_IN_METERS);
            this.f.setId(ScreenshotCaptureCallback + BufferRecycler.DEFAULT_WRITE_CONCAT_BUFFER_LEN);
            this.f.setBackgroundDrawable(resources.getDrawable(R.drawable.icon_contact_whitebox));
            this.c.addView(this.f, layoutParams);
            this.e.setBackgroundDrawable(resources.getDrawable(R.drawable.icon_checkmark));
            this.e.setId(ScreenshotCaptureCallback + 3000);
            this.e.setVisibility(oVar.f() ? 0 : 4);
            this.e.setTag(oVar.b());
            this.c.addView(this.e, layoutParams);
            this.c.setPadding(10, 5, 10, 5);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(5);
            layoutParams2.addRule(15);
            addView(this.c, layoutParams2);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(1, this.c.getId());
            layoutParams3.addRule(15);
            this.g = new ImageView(context);
            if (!oVar.e()) {
                if (oVar.c() != null) {
                    this.g.setBackgroundDrawable(resources.getDrawable(R.drawable.icon_contact_phone));
                } else if (oVar.d() != null) {
                    this.g.setBackgroundDrawable(resources.getDrawable(R.drawable.icon_contact_email));
                }
            }
            this.g.setPadding(10, 0, 10, 0);
            this.g.setId(4002);
            addView(this.g, layoutParams3);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams4.addRule(1, oVar.e() ? this.c.getId() : this.g.getId());
            layoutParams4.addRule(15);
            this.d = new TextView(context);
            this.d.setTypeface(BPApplication.a());
            this.d.setTextSize(resources2.getDimension(R.dimen.standard_itemName_font_size));
            this.d.setTextColor(-1);
            this.d.setText(oVar.b());
            this.d.setMaxLines(1);
            this.d.setSingleLine(true);
            this.d.setEllipsize(TextUtils.TruncateAt.END);
            this.d.setPadding(10, 5, 10, 0);
            this.d.setId(4001);
            addView(this.d, layoutParams4);
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.b(e);
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO CREATE INVITE WIDGET", new Object[0]);
        }
    }

    public void a(com.bionicpanda.aquapets.game.InviteContact oVar, Context context, int i) {
        Resources resources = context.getResources();
        this.d.setText(oVar.b());
        this.d.setTextColor(-1);
        this.f387a = oVar;
        this.f.setId(ScreenshotCaptureCallback + BufferRecycler.DEFAULT_WRITE_CONCAT_BUFFER_LEN);
        this.e.setId(ScreenshotCaptureCallback + 3000);
        this.e.setVisibility(oVar.f() ? 0 : 4);
        if (!oVar.e()) {
            if (oVar.c() != null) {
                this.g.setBackgroundDrawable(resources.getDrawable(R.drawable.icon_contact_phone));
            } else if (oVar.d() != null) {
                this.g.setBackgroundDrawable(resources.getDrawable(R.drawable.icon_contact_email));
            }
        }
    }

    public Button a() {
        return this.f;
    }

    public void b() {
        if (this.e.getVisibility() == 4) {
            this.e.setVisibility(0);
        } else {
            this.e.setVisibility(4);
        }
    }

    public int c() {
        return this.f.getId();
    }
}
