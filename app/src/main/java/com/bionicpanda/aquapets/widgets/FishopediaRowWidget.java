package com.bionicpanda.aquapets.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.FishDefinition;
import com.bionicpanda.aquapets.utilities.BPApplication;

/* loaded from: classes.dex */
public class FishopediaRowWidget extends RelativeLayout {
    public static PlayerData b;

    /* renamed from: a, reason: collision with root package name */
    public FishDefinition f383a;
    private ImageView c;
    private ImageView d;
    private ImageView e;
    private RelativeLayout f;
    private TextView g;
    private TextView h;

    public FishopediaRowWidget(Context context, FishDefinition vVar, PlayerData playerData) {
        super(context);
        b = playerData;
        this.f383a = vVar;
        Resources resources = context.getResources();
        boolean isFishUnlocked = playerData.isFishUnlocked(vVar.id);
        try {
            new RelativeLayout.LayoutParams(-2, -2);
            this.f = new RelativeLayout(context);
            this.f.setId(3000);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(5);
            layoutParams.addRule(15);
            this.c = new ImageView(context);
            this.c.setImageResource(R.drawable.icon_blue_shop_square);
            this.c.setId(1001);
            this.c.setSoundEffectsEnabled(false);
            if (!isFishUnlocked) {
                this.c.setColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
            }
            this.f.addView(this.c, layoutParams);
            this.f.setSoundEffectsEnabled(false);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(14);
            layoutParams2.addRule(15);
            this.d = new ImageView(context);
            this.d.setSoundEffectsEnabled(false);
            if (!isFishUnlocked) {
                this.d.setColorFilter(-587202560, PorterDuff.Mode.SRC_ATOP);
            }
            this.d.setImageResource(resources.getIdentifier(vVar.iconName, "drawable", context.getPackageName()));
            this.f.addView(this.d, layoutParams2);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(5);
            layoutParams3.addRule(6);
            this.e = new ImageView(context);
            this.e.setImageResource(R.drawable.new_icon);
            this.e.setVisibility(4);
            this.f.addView(this.e, layoutParams3);
            if (vVar.isNew) {
                this.e.setVisibility(0);
            }
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams4.addRule(5);
            layoutParams4.addRule(15);
            addView(this.f, layoutParams4);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams5.addRule(6);
            layoutParams5.addRule(1, this.f.getId());
            this.g = new TextView(context);
            this.g.setTypeface(BPApplication.a());
            this.g.setTextSize(resources.getDimension(R.dimen.standard_itemName_font_size));
            int i = -1;
            if (vVar.rarity.equalsIgnoreCase("uncommon")) {
                i = -4925277;
            } else if (vVar.rarity.equalsIgnoreCase("rare")) {
                i = -9475921;
            } else if (vVar.rarity.equalsIgnoreCase("legendary")) {
                i = -1391804;
            } else if (vVar.rarity.equalsIgnoreCase("gift")) {
                i = -735515;
            }
            this.g.setTextColor(isFishUnlocked ? i : -7829368);
            this.g.setText(vVar.name);
            this.g.setId(800);
            addView(this.g, layoutParams5);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams6.addRule(3, this.g.getId());
            layoutParams6.addRule(1, this.f.getId());
            this.h = new TextView(context);
            this.h.setTypeface(BPApplication.a());
            this.h.setTextSize(resources.getDimension(R.dimen.standard_itemName_font_size));
            this.h.setTextColor(-16777216);
            this.h.setText(String.format(resources.getString(R.string.fishopedia_widget_fishcaught), Integer.valueOf(playerData.getFishFromUnlocks(vVar.id))));
            addView(this.h, layoutParams6);
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.b(e);
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO CREATE ROD WIDGET", new Object[0]);
        }
    }

    public void a(FishDefinition vVar, Context context) {
        boolean isFishUnlocked = b.isFishUnlocked(vVar.id);
        Resources resources = context.getResources();
        this.h.setText("Total Caught: " + b.getFishFromUnlocks(vVar.id));
        this.g.setText(vVar.name);
        int i = -1;
        if (vVar.rarity.equalsIgnoreCase("uncommon")) {
            i = -4925277;
        } else if (vVar.rarity.equalsIgnoreCase("rare")) {
            i = -9475921;
        } else if (vVar.rarity.equalsIgnoreCase("legendary")) {
            i = -1391804;
        } else if (vVar.rarity.equalsIgnoreCase("gift")) {
            i = -735515;
        }
        TextView textView = this.g;
        if (!isFishUnlocked) {
            i = -7829368;
        }
        textView.setTextColor(i);
        if (!isFishUnlocked) {
            this.d.setColorFilter(-587202560, PorterDuff.Mode.SRC_ATOP);
            this.c.setColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
        } else {
            this.d.clearColorFilter();
            this.c.clearColorFilter();
        }
        if (vVar.isNew) {
            this.e.setVisibility(0);
        } else {
            this.e.setVisibility(4);
        }
        this.d.setImageResource(resources.getIdentifier(vVar.iconName, "drawable", context.getPackageName()));
        this.f383a = vVar;
    }
}
