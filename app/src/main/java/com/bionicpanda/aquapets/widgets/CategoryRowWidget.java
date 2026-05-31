package com.bionicpanda.aquapets.widgets;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.os.Build;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.CategoryAchievementDefinition;
import com.bionicpanda.aquapets.game.CategoryFishRequirement;
import com.bionicpanda.aquapets.utilities.BPApplication;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class CategoryRowWidget extends RelativeLayout {

    /* renamed from: a, reason: collision with root package name */
    public CategoryAchievementDefinition categoryAchievement;
    private ImageView b;
    private ImageView c;
    private ImageView d;
    private ImageView e;
    private ImageView f;
    private ImageView g;
    private ProgressBar h;
    private RelativeLayout i;
    private TextView j;
    private TextView k;
    private TextView l;

    public CategoryRowWidget(Activity activity, CategoryAchievementDefinition sVar, PlayerData playerData) {
        super(activity);
        this.f382a = sVar;
        try {
            Resources resources = activity.getResources();
            new RelativeLayout.LayoutParams(-2, -2);
            this.i = new RelativeLayout(activity);
            this.i.setId(700000);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(5);
            layoutParams.addRule(15);
            this.b = new ImageView(activity);
            this.b.setImageResource(R.drawable.icon_blue_shop_square);
            this.b.setId(100001);
            this.b.setColorFilter((ColorFilter) null);
            this.i.addView(this.b, layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(14);
            layoutParams2.addRule(15);
            this.c = new ImageView(activity);
            this.c.setColorFilter((ColorFilter) null);
            this.c.setImageResource(resources.getIdentifier(sVar.b, "drawable", activity.getPackageName()));
            this.i.addView(this.c, layoutParams2);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(5);
            layoutParams3.addRule(15);
            addView(this.i, layoutParams3);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams4.addRule(6);
            layoutParams4.addRule(1, this.i.getId());
            this.j = new TextView(activity);
            this.j.setTypeface(BPApplication.a());
            this.j.setTextSize(resources.getDimension(R.dimen.achievement_itemName_font_size));
            this.j.setTextColor(-1);
            this.j.setText(sVar.c);
            this.j.setId(80000);
            addView(this.j, layoutParams4);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams5.addRule(15, this.i.getId());
            layoutParams5.addRule(11);
            layoutParams5.setMargins(0, 0, 20, 0);
            this.k = new TextView(activity);
            this.k.setTypeface(BPApplication.a());
            this.k.setTextSize(resources.getDimension(R.dimen.widget_currency_amount_font_size));
            this.k.setTextColor(-16777216);
            addView(this.k, layoutParams5);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams6.addRule(3, this.j.getId());
            layoutParams6.addRule(1, this.i.getId());
            layoutParams6.setMargins(0, 0, 0, resources.getDimensionPixelOffset(R.dimen.store_text_margin_bottom));
            this.g = new ImageView(activity);
            if (this.f382a.f.equalsIgnoreCase("pearls")) {
                this.g.setImageResource(R.drawable.icon_pearl_small);
            } else {
                this.g.setImageResource(R.drawable.icon_coin);
            }
            this.g.setId(10003);
            addView(this.g, layoutParams6);
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams7.addRule(8, this.g.getId());
            layoutParams7.addRule(1, this.g.getId());
            this.l = new TextView(activity);
            this.l.setTypeface(BPApplication.a());
            this.l.setTextSize(resources.getDimension(R.dimen.widget_currency_amount_font_size));
            this.l.setTextColor(-16777216);
            this.l.setText(PlayerData.csf + this.f382a.g);
            addView(this.l, layoutParams7);
            RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams8.addRule(11);
            layoutParams8.addRule(15);
            layoutParams8.setMargins(0, 0, 25, 0);
            this.d = new ImageView(activity);
            this.d.setColorFilter((ColorFilter) null);
            this.d.setImageResource(R.drawable.tick_icon);
            addView(this.d, layoutParams8);
            this.d.setVisibility(8);
            if (Build.VERSION.SDK_INT >= 11) {
                RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams9.addRule(11);
                layoutParams9.setMargins(0, 0, 100, 0);
                layoutParams9.addRule(15);
                this.e = new ImageView(activity);
                this.e.setColorFilter((ColorFilter) null);
                this.e.setImageResource(R.drawable.bar_back);
                this.e.setVisibility(8);
                addView(this.e, layoutParams9);
                RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams10.addRule(11);
                layoutParams10.setMargins(0, 0, 100, 0);
                layoutParams10.addRule(15);
                this.f = new ImageView(activity);
                this.f.setPivotX(3.5f);
                this.f.setColorFilter((ColorFilter) null);
                this.f.setImageResource(R.drawable.bar_filler);
                this.f.setVisibility(8);
                this.f.setAdjustViewBounds(true);
                addView(this.f, layoutParams10);
            } else {
                RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams11.addRule(11);
                layoutParams11.setMargins(0, 0, 100, 0);
                layoutParams11.addRule(15);
                this.h = new ProgressBar(activity, null, android.R.attr.progressBarStyleHorizontal);
                this.h.setMax(100);
                this.h.setMinimumHeight(R.dimen.bp_logo_max_width);
                this.h.setPadding(5, 5, 5, 5);
                this.h.setVisibility(8);
                addView(this.h, layoutParams11);
            }
            if (playerData.isCategoryUnlocked(sVar.id)) {
                this.d.setVisibility(0);
                this.k.setVisibility(8);
                if (Build.VERSION.SDK_INT >= 11) {
                    this.f.setVisibility(8);
                    this.e.setVisibility(8);
                    return;
                } else {
                    this.h.setVisibility(8);
                    return;
                }
            }
            this.d.setVisibility(8);
            HashMap<String, CategoryFishRequirement> hashMap = sVar.n;
            Iterator<Map.Entry<String, u>> it = hashMap.entrySet().iterator();
            int i = 0;
            while (it.hasNext()) {
                CategoryFishRequirement value = it.next().getValue();
                int fishFromInventory = playerData.getFishFromInventory(value.fishId) + playerData.getFishFromTank(value.fishId);
                i = (fishFromInventory > value.b ? value.b : fishFromInventory) + i;
            }
            this.k.setVisibility(0);
            this.k.setText(((ScreenshotCaptureCallback * 100) / hashMap.size()) + "%");
            if (Build.VERSION.SDK_INT >= 11) {
                this.f.setScaleX(((ScreenshotCaptureCallback * 100) / hashMap.size()) / 100.0f);
                this.e.setVisibility(0);
                this.f.setVisibility(0);
            } else {
                this.h.setProgress((ScreenshotCaptureCallback * 100) / hashMap.size());
                this.h.setVisibility(0);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.b(e);
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO CREATE ROD WIDGET", new Object[0]);
        }
    }

    public void a(CategoryAchievementDefinition sVar, Activity activity) {
        this.f382a = sVar;
        Resources resources = activity.getResources();
        PlayerData b = BPApplication.b();
        if (b.isCategoryUnlocked(sVar.id)) {
            this.d.setVisibility(0);
            this.k.setVisibility(8);
            if (Build.VERSION.SDK_INT >= 11) {
                this.f.setVisibility(8);
                this.e.setVisibility(8);
            } else {
                this.h.setVisibility(8);
            }
        } else {
            this.d.setVisibility(8);
            HashMap<String, CategoryFishRequirement> hashMap = sVar.n;
            Iterator<Map.Entry<String, u>> it = hashMap.entrySet().iterator();
            int i = 0;
            while (it.hasNext()) {
                CategoryFishRequirement value = it.next().getValue();
                int fishFromInventory = b.getFishFromInventory(value.fishId) + b.getFishFromTank(value.fishId);
                i = (fishFromInventory > value.b ? value.b : fishFromInventory) + i;
            }
            this.k.setVisibility(0);
            if (Build.VERSION.SDK_INT >= 11) {
                this.f.setVisibility(0);
                this.f.setScaleX(((ScreenshotCaptureCallback * 100) / hashMap.size()) / 100.0f);
                this.e.setVisibility(0);
            } else {
                this.h.setProgress((ScreenshotCaptureCallback * 100) / hashMap.size());
                this.h.setVisibility(0);
            }
            this.k.setText(((ScreenshotCaptureCallback * 100) / hashMap.size()) + "%");
        }
        if (this.f382a.f.equalsIgnoreCase("pearls")) {
            this.g.setImageResource(R.drawable.icon_pearl_small);
        } else {
            this.g.setImageResource(R.drawable.icon_coin);
        }
        this.l.setText(PlayerData.csf + this.f382a.g);
        this.b.setColorFilter((ColorFilter) null);
        this.c.setImageResource(resources.getIdentifier(sVar.b, "drawable", activity.getPackageName()));
        this.c.setColorFilter((ColorFilter) null);
        this.j.setTextColor(-1);
        this.j.setText(sVar.c);
    }
}
