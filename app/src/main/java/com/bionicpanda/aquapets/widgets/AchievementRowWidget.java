package com.bionicpanda.aquapets.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.utilities.BPApplication;

/* loaded from: classes.dex */
public class AchievementRowWidget extends RelativeLayout {

    /* renamed from: a, reason: collision with root package name */
    public com.bionicpanda.aquapets.game.PlayerAchievementDefinition f365a;
    private ImageView b;
    private ImageView c;
    private RelativeLayout d;
    private TextView e;
    private TextView f;
    private TextView g;
    private ImageView h;

    public AchievementRowWidget(Context context, com.bionicpanda.aquapets.game.PlayerAchievementDefinition aVar, PlayerData playerData) {
        super(context);
        int totalFishOfType;
        this.f365a = aVar;
        boolean achievementUnlocked = playerData.achievementUnlocked(this.f365a.id);
        try {
            Resources resources = context.getResources();
            new RelativeLayout.LayoutParams(-2, -2);
            this.d = new RelativeLayout(context);
            this.d.setId(7000);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(5);
            layoutParams.addRule(15);
            this.b = new ImageView(context);
            this.b.setImageResource(R.drawable.icon_blue_shop_square);
            this.b.setId(1001);
            if (!achievementUnlocked) {
                this.b.setColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
            }
            this.d.addView(this.b, layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(14);
            layoutParams2.addRule(15);
            this.c = new ImageView(context);
            if (!achievementUnlocked) {
                this.c.setColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
            }
            this.c.setImageResource(resources.getIdentifier(aVar.b, "drawable", context.getPackageName()));
            this.d.addView(this.c, layoutParams2);
            if (aVar.g.equalsIgnoreCase("buy_tank_upgrade")) {
                totalFishOfType = playerData.tankUpgradesBought;
            } else if (aVar.g.equalsIgnoreCase("buy_tank_background")) {
                totalFishOfType = playerData.tankBackgroundsBought;
            } else if (aVar.g.equalsIgnoreCase("sell_any_fish")) {
                totalFishOfType = playerData.lifetimeFishSold;
            } else if (aVar.g.equalsIgnoreCase("catch_different_fish")) {
                totalFishOfType = playerData.numFishUnlocked();
            } else if (aVar.g.equalsIgnoreCase("buy_rod")) {
                totalFishOfType = playerData.numRodsUnlocked();
            } else if (aVar.g.equalsIgnoreCase("catch_common_fish")) {
                totalFishOfType = playerData.lifetimeCommonFishCaught;
            } else if (aVar.g.equalsIgnoreCase("catch_uncommon_fish")) {
                totalFishOfType = playerData.lifetimeUncommonFishCaught;
            } else if (aVar.g.equalsIgnoreCase("catch_rare_fish")) {
                totalFishOfType = playerData.lifetimeRareFishCaught;
            } else if (aVar.g.equalsIgnoreCase("catch_legendary_fish")) {
                totalFishOfType = playerData.lifetimeLegendaryFishCaught;
            } else if (aVar.g.equalsIgnoreCase("share_tank_facebook")) {
                totalFishOfType = playerData.facebookNumPosts;
            } else if (aVar.g.equalsIgnoreCase("catch_fish_type_distinct")) {
                totalFishOfType = playerData.getDistinctFishOfType(aVar.i);
            } else {
                totalFishOfType = aVar.g.equalsIgnoreCase("catch_fish_type_total") ? playerData.getTotalFishOfType(aVar.i) : 0;
            }
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(5);
            layoutParams3.addRule(12, -1);
            layoutParams3.setMargins(resources.getDimensionPixelOffset(R.dimen.icon_quantity_margin_left), 0, 0, resources.getDimensionPixelOffset(R.dimen.icon_quantity_margin_bottom));
            this.f = new TextView(context);
            this.f.setId(1018);
            if (achievementUnlocked) {
                this.f.setTextColor(-16777216);
            } else {
                this.f.setTextColor(-1);
            }
            this.f.setText(achievementUnlocked ? PlayerData.csf + this.f365a.h : String.format(resources.getString(R.string.achievement_widget_progress), Integer.valueOf(Math.max(this.f365a.h - totalFishOfType, 0))));
            this.f.setTypeface(BPApplication.a());
            this.f.setTextSize(resources.getDimension(R.dimen.achievement_more_font_size));
            this.d.addView(this.f, layoutParams3);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams4.addRule(5);
            layoutParams4.addRule(15);
            addView(this.d, layoutParams4);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams5.addRule(6);
            layoutParams5.addRule(1, this.d.getId());
            this.e = new TextView(context);
            this.e.setTypeface(BPApplication.a());
            this.e.setTextSize(resources.getDimension(R.dimen.achievement_itemName_font_size));
            this.e.setTextColor(achievementUnlocked ? -1 : -7829368);
            this.e.setText(aVar.c);
            this.e.setId(800);
            addView(this.e, layoutParams5);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams6.addRule(3, this.e.getId());
            layoutParams6.addRule(1, this.d.getId());
            layoutParams6.setMargins(0, 0, 0, resources.getDimensionPixelOffset(R.dimen.store_text_margin_bottom));
            this.h = new ImageView(context);
            if (this.f365a.f.equalsIgnoreCase("pearls")) {
                this.h.setImageResource(R.drawable.icon_pearl_small);
            } else {
                this.h.setImageResource(R.drawable.icon_coin);
            }
            this.h.setId(1003);
            addView(this.h, layoutParams6);
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams7.addRule(8, this.h.getId());
            layoutParams7.addRule(1, this.h.getId());
            this.g = new TextView(context);
            this.g.setTypeface(BPApplication.a());
            this.g.setTextSize(resources.getDimension(R.dimen.widget_currency_amount_font_size));
            this.g.setTextColor(-16777216);
            this.g.setText(PlayerData.csf + this.f365a.e);
            addView(this.g, layoutParams7);
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.b(e);
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO CREATE ROD WIDGET", new Object[0]);
        }
    }

    public void a(com.bionicpanda.aquapets.game.PlayerAchievementDefinition aVar, Context context) {
        int totalFishOfType;
        this.f365a = aVar;
        Resources resources = context.getResources();
        PlayerData b = BPApplication.b();
        boolean achievementUnlocked = b.achievementUnlocked(aVar.id);
        if (aVar.g.equalsIgnoreCase("buy_tank_upgrade")) {
            totalFishOfType = b.tankUpgradesBought;
        } else if (aVar.g.equalsIgnoreCase("buy_tank_background")) {
            totalFishOfType = b.tankBackgroundsBought;
        } else if (aVar.g.equalsIgnoreCase("sell_any_fish")) {
            totalFishOfType = b.lifetimeFishSold;
        } else if (aVar.g.equalsIgnoreCase("catch_different_fish")) {
            totalFishOfType = b.numFishUnlocked();
        } else if (aVar.g.equalsIgnoreCase("buy_rod")) {
            totalFishOfType = b.numRodsUnlocked();
        } else if (aVar.g.equalsIgnoreCase("catch_common_fish")) {
            totalFishOfType = b.lifetimeCommonFishCaught;
        } else if (aVar.g.equalsIgnoreCase("catch_uncommon_fish")) {
            totalFishOfType = b.lifetimeUncommonFishCaught;
        } else if (aVar.g.equalsIgnoreCase("catch_rare_fish")) {
            totalFishOfType = b.lifetimeRareFishCaught;
        } else if (aVar.g.equalsIgnoreCase("catch_legendary_fish")) {
            totalFishOfType = b.lifetimeLegendaryFishCaught;
        } else if (aVar.g.equalsIgnoreCase("share_tank_facebook")) {
            totalFishOfType = b.facebookNumPosts;
        } else if (aVar.g.equalsIgnoreCase("catch_fish_type_distinct")) {
            totalFishOfType = b.getDistinctFishOfType(aVar.i);
        } else {
            totalFishOfType = aVar.g.equalsIgnoreCase("catch_fish_type_total") ? b.getTotalFishOfType(aVar.i) : 0;
        }
        if (!achievementUnlocked) {
            this.b.setColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
        } else {
            this.b.setColorFilter((ColorFilter) null);
        }
        this.c.setImageResource(resources.getIdentifier(aVar.b, "drawable", context.getPackageName()));
        if (!achievementUnlocked) {
            this.c.setColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
        } else {
            this.c.setColorFilter((ColorFilter) null);
        }
        this.e.setTextColor(achievementUnlocked ? -1 : -7829368);
        this.e.setText(aVar.c);
        this.f.setText(achievementUnlocked ? PlayerData.csf + this.f365a.h : String.format(resources.getString(R.string.achievement_widget_progress), Integer.valueOf(Math.max(this.f365a.h - totalFishOfType, 0))));
        this.g.setText(PlayerData.csf + aVar.e);
        if (aVar.f.equalsIgnoreCase("pearls")) {
            this.h.setImageResource(R.drawable.icon_pearl_small);
        } else {
            this.h.setImageResource(R.drawable.icon_coin);
        }
    }
}
