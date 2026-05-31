package com.bionicpanda.aquapets.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.FishFoodItem;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;

/* loaded from: classes.dex */
public class FishFoodShopRowWidget extends RelativeLayout {

    /* renamed from: a, reason: collision with root package name */
    public FishFoodItem f384a;
    private ImageView b;
    private ImageView c;
    private ImageView d;
    private ImageView e;
    private ImageView f;
    private ImageView g;
    private TextView h;
    private ImageView i;
    private RelativeLayout j;
    private RelativeLayout k;
    private TextView l;
    private TextView m;
    private TextView n;

    public ImageView a() {
        return this.c;
    }

    public ImageView b() {
        return this.b;
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        if (z) {
            this.f.setVisibility(0);
        } else {
            this.f.setVisibility(4);
        }
    }

    public void a(boolean z) {
        if (z) {
            this.k.setVisibility(4);
            if (this.h != null) {
                this.h.setVisibility(4);
            }
            if (this.i != null) {
                this.i.setVisibility(4);
            }
            if (this.g != null) {
                this.g.setVisibility(4);
                return;
            }
            return;
        }
        this.k.setVisibility(0);
    }

    public FishFoodShopRowWidget(Context context, FishFoodItem foodItem, PlayerData playerData, int i) {
        super(context);
        this.f384a = foodItem;
        try {
            Resources resources = context.getResources();
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            this.k = new RelativeLayout(context);
            this.k.setId(700000 + i);
            this.b = new ImageView(context);
            this.b.setBackgroundDrawable(resources.getDrawable(R.drawable.button_buy_or_sell));
            this.b.setId(7000);
            layoutParams.addRule(14);
            layoutParams.addRule(15);
            this.k.addView(this.b, layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(14);
            layoutParams2.addRule(15);
            this.l = new TextView(context);
            this.l.setTypeface(BPApplication.a());
            this.l.setTextSize(resources.getDimension(R.dimen.standard_buyText_font_size));
            this.l.setTextColor(-1);
            this.l.setText(resources.getString(R.string.button_buy));
            this.k.addView(this.l, layoutParams2);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(14);
            layoutParams3.addRule(15);
            layoutParams3.addRule(11);
            addView(this.k, layoutParams3);
            this.j = new RelativeLayout(context);
            this.j.setId(600000 + i);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams4.addRule(5);
            layoutParams4.addRule(15);
            this.c = new ImageView(context);
            this.c.setImageResource(R.drawable.icon_blue_shop_square);
            this.c.setId(6000);
            this.j.addView(this.c, layoutParams4);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams5.addRule(14);
            layoutParams5.addRule(15);
            this.d = new ImageView(context);
            this.d.setImageResource(resources.getIdentifier(foodItem.l, "drawable", context.getPackageName()));
            this.j.addView(this.d, layoutParams5);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams6.addRule(7, this.c.getId());
            layoutParams6.addRule(8, this.c.getId());
            this.f = new ImageView(context);
            this.f.setImageResource(R.drawable.icon_checkmark);
            this.f.setId(5011);
            if (playerData.getCurrentFood() == null || !playerData.getCurrentFood().equalsIgnoreCase(foodItem.id)) {
                this.f.setVisibility(4);
            }
            this.j.addView(this.f, layoutParams6);
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams7.addRule(5);
            layoutParams7.addRule(15);
            addView(this.j, layoutParams7);
            RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams8.addRule(6);
            layoutParams8.addRule(1, this.j.getId());
            this.n = new TextView(context);
            this.n.setTypeface(BPApplication.a());
            this.n.setTextSize(resources.getDimension(R.dimen.standard_itemName_font_size));
            this.n.setTextColor(-1);
            this.n.setText(foodItem.b);
            addView(this.n, layoutParams8);
            RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams9.addRule(8, this.j.getId());
            layoutParams9.addRule(1, this.j.getId());
            layoutParams9.setMargins(0, 0, 0, resources.getDimensionPixelOffset(R.dimen.store_text_margin_bottom));
            this.e = new ImageView(context);
            if (foodItem.e.equalsIgnoreCase("pearls")) {
                this.e.setImageResource(R.drawable.icon_pearl_small);
            } else {
                this.e.setImageResource(R.drawable.icon_coin);
            }
            this.e.setId(5003);
            addView(this.e, layoutParams9);
            RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams10.addRule(8, this.e.getId());
            layoutParams10.addRule(1, this.e.getId());
            RelativeLayout relativeLayout = new RelativeLayout(context);
            relativeLayout.setId(18141);
            RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams11.addRule(8, this.e.getId());
            layoutParams11.addRule(1, this.e.getId());
            addView(relativeLayout, layoutParams11);
            RelativeLayout.LayoutParams layoutParams12 = new RelativeLayout.LayoutParams(-2, -2);
            this.m = new TextView(context);
            this.m.setTypeface(BPApplication.a());
            this.m.setTextSize(resources.getDimension(R.dimen.widget_currency_amount_font_size));
            this.m.setTextColor(-16777216);
            this.m.setText(PlayerData.csf + foodItem.d);
            relativeLayout.addView(this.m, layoutParams12);
            this.g = new ImageView(context);
            if (foodItem.q) {
                RelativeLayout.LayoutParams layoutParams13 = new RelativeLayout.LayoutParams((int) (String.valueOf(foodItem.c).length() * resources.getDimension(R.dimen.strikeThroughPerTextWidth)), (int) resources.getDimension(R.dimen.strikeThroughPerTextHeight));
                layoutParams13.addRule(15);
                this.i = new ImageView(context);
                this.i.setBackgroundColor(-65536);
                relativeLayout.addView(this.i, layoutParams13);
                RelativeLayout.LayoutParams layoutParams14 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams14.addRule(5, this.c.getId());
                layoutParams14.addRule(6, this.c.getId());
                this.g.setImageResource(R.drawable.sale_icon);
                this.j.addView(this.g, layoutParams14);
                this.g.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams15 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams15.addRule(8, relativeLayout.getId());
                layoutParams15.addRule(1, relativeLayout.getId());
                this.h = new TextView(context);
                this.h.setTypeface(BPApplication.a());
                this.h.setTextSize(resources.getDimension(R.dimen.widget_new_currency_amount_font_size));
                this.h.setTextColor(-16777216);
                this.h.setText(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + foodItem.c);
                addView(this.h, layoutParams15);
                return;
            }
            this.g.setVisibility(4);
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.b(e);
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO CREATE ROD WIDGET", new Object[0]);
        }
    }
}
