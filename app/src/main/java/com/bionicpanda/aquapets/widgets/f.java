package com.bionicpanda.aquapets.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.u;
import com.bionicpanda.aquapets.game.v;
import com.bionicpanda.aquapets.utilities.BPApplication;

/* loaded from: classes.dex */
public class f extends RelativeLayout {

    /* renamed from: a, reason: collision with root package name */
    public v f381a;
    private ImageView b;
    private ImageView c;
    private RelativeLayout d;
    private TextView e;
    private TextView f;

    public f(Context context, v vVar, PlayerData playerData, u uVar) {
        super(context);
        this.f381a = vVar;
        try {
            Resources resources = context.getResources();
            new RelativeLayout.LayoutParams(-2, -2);
            this.d = new RelativeLayout(context);
            this.d.setId(7000000);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(5);
            layoutParams.addRule(15);
            this.b = new ImageView(context);
            this.b.setImageResource(R.drawable.icon_blue_shop_square);
            this.b.setId(10001);
            this.d.addView(this.b, layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(14);
            layoutParams2.addRule(15);
            this.c = new ImageView(context);
            this.c.setImageResource(resources.getIdentifier(vVar.e, "drawable", context.getPackageName()));
            this.d.addView(this.c, layoutParams2);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(5);
            layoutParams3.addRule(15);
            addView(this.d, layoutParams3);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams4.addRule(6);
            layoutParams4.addRule(1, this.d.getId());
            this.e = new TextView(context);
            this.e.setTypeface(BPApplication.a());
            this.e.setTextSize(resources.getDimension(R.dimen.achievement_itemName_font_size));
            this.e.setTextColor(-1);
            this.e.setText(vVar.b);
            this.e.setId(8000);
            addView(this.e, layoutParams4);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams5.addRule(8, this.d.getId());
            layoutParams5.addRule(1, this.d.getId());
            if (!playerData.isCategoryUnlocked(vVar.c)) {
                int fishFromInventory = playerData.getFishFromInventory(vVar.f326a) + playerData.getFishFromTank(vVar.f326a);
                fishFromInventory = fishFromInventory > uVar.b ? uVar.b : fishFromInventory;
                this.f = new TextView(context);
                this.f.setTypeface(BPApplication.a());
                this.f.setTextSize(resources.getDimension(R.dimen.widget_currency_amount_font_size));
                this.f.setTextColor(-16777216);
                this.f.setText(fishFromInventory + "/" + uVar.b);
                addView(this.f, layoutParams5);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.c.b(e);
            com.bionicpanda.aquapets.utilities.c.a("FAILED TO CREATE ROD WIDGET", new Object[0]);
        }
    }

    public void a(v vVar, Context context, u uVar) {
        this.f381a = vVar;
        Resources resources = context.getResources();
        PlayerData b = BPApplication.b();
        if (!b.isCategoryUnlocked(vVar.c)) {
            int fishFromTank = b.getFishFromTank(vVar.f326a) + b.getFishFromInventory(vVar.f326a);
            if (fishFromTank > uVar.b) {
                fishFromTank = uVar.b;
            }
            this.f.setText(fishFromTank + "/" + uVar.b);
        }
        this.b.setColorFilter((ColorFilter) null);
        this.c.setImageResource(resources.getIdentifier(vVar.e, "drawable", context.getPackageName()));
        this.e.setText(vVar.b);
    }
}
