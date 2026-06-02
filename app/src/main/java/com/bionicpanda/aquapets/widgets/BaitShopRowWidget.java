package com.bionicpanda.aquapets.widgets;

import com.bionicpanda.aquapets.utilities.PlatformUtil;

import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;

/* loaded from: classes.dex */
public class BaitShopRowWidget extends RelativeLayout {

    /* renamed from: a, reason: collision with root package name */
    RelativeLayout f379a;
    public com.bionicpanda.aquapets.game.BaitDefinition b;
    private ImageView c;
    private ImageView d;
    private ImageView e;
    private ImageView f;
    private ImageView g;
    private ImageView h;
    private ImageView i;
    private TextView j;
    private ImageView k;
    private ImageView l;
    private RelativeLayout m;
    private RelativeLayout n;
    private TextView o;
    private TextView p;
    private TextView q;
    private TextView r;
    private TextView s;

    public ImageView a() {
        return this.d;
    }

    public RelativeLayout c() {
        return this.m;
    }

    public ImageView b() {
        return this.c;
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        if (z) {
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(4);
        }
    }

    public void a(int i) {
        this.o.setText(PlayerData.csf + i);
    }

    public BaitShopRowWidget(Context context, com.bionicpanda.aquapets.game.BaitDefinition jVar, PlayerData playerData, int i) {
        super(context);
        this.b = jVar;
        try {
            Resources resources = context.getResources();
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            if (!jVar.f289a.equalsIgnoreCase(PlayerData.DEFAULT_BAIT)) {
                this.n = new RelativeLayout(context);
                this.n.setId(400000 + i);
                this.n.setSoundEffectsEnabled(false);
                this.c = new ImageView(context);
                this.c.setBackgroundDrawable(resources.getDrawable(R.drawable.button_buy_or_sell));
                this.c.setId(4000);
                this.c.setSoundEffectsEnabled(false);
                layoutParams.addRule(14);
                layoutParams.addRule(15);
                this.n.addView(this.c, layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams2.addRule(14);
                layoutParams2.addRule(15);
                this.p = new TextView(context);
                this.p.setTypeface(BPApplication.a());
                this.p.setTextSize(resources.getDimension(R.dimen.standard_buyText_font_size));
                this.p.setTextColor(-1);
                this.p.setText(resources.getString(R.string.button_buy));
                this.n.addView(this.p, layoutParams2);
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams3.addRule(14);
                layoutParams3.addRule(15);
                layoutParams3.addRule(11);
                addView(this.n, layoutParams3);
            }
            this.m = new RelativeLayout(context);
            this.m.setId(300000 + i);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams4.addRule(5);
            layoutParams4.addRule(15);
            this.m.setSoundEffectsEnabled(false);
            this.m.setClickable(true);
            this.m.setLongClickable(true);
            this.d = new ImageView(context);
            this.d.setImageResource(R.drawable.icon_blue_shop_square);
            this.d.setSoundEffectsEnabled(false);
            this.d.setId(3000);
            this.m.addView(this.d, layoutParams4);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams5.addRule(14);
            layoutParams5.addRule(15);
            this.e = new ImageView(context);
            this.e.setImageResource(resources.getIdentifier(jVar.b, "drawable", context.getPackageName()));
            this.e.setSoundEffectsEnabled(false);
            this.m.addView(this.e, layoutParams5);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams6.addRule(5);
            layoutParams6.addRule(6);
            this.l = new ImageView(context);
            this.l.setImageResource(R.drawable.new_icon);
            this.l.setVisibility(4);
            this.m.addView(this.l, layoutParams6);
            if (jVar.p) {
                this.l.setVisibility(0);
            }
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams7.addRule(7, this.d.getId());
            layoutParams7.addRule(8, this.d.getId());
            this.h = new ImageView(context);
            this.h.setImageResource(R.drawable.icon_checkmark);
            this.h.setId(1011);
            this.h.setSoundEffectsEnabled(false);
            if (!playerData.currentBait.equals(jVar.f289a)) {
                this.h.setVisibility(4);
            }
            this.m.addView(this.h, layoutParams7);
            RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams8.addRule(5);
            layoutParams8.addRule(12, -1);
            layoutParams8.setMargins(resources.getDimensionPixelOffset(R.dimen.icon_quantity_margin_left), 0, 0, resources.getDimensionPixelOffset(R.dimen.icon_quantity_margin_bottom));
            this.o = new TextView(context);
            this.o.setId(1018);
            this.o.setTextColor(-16777216);
            this.o.setText(PlayerData.csf + playerData.getBaitQuantity(jVar.f289a));
            this.o.setTypeface(BPApplication.a());
            this.o.setTextSize(resources.getDimension(R.dimen.widget_currency_amount_font_size));
            this.m.addView(this.o, layoutParams8);
            RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams9.addRule(5);
            layoutParams9.addRule(15);
            addView(this.m, layoutParams9);
            RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams10.addRule(6);
            layoutParams10.addRule(1, this.m.getId());
            this.r = new TextView(context);
            this.r.setTypeface(BPApplication.a());
            this.r.setTextSize(resources.getDimension(R.dimen.standard_itemName_font_size));
            this.r.setTextColor(-1);
            this.r.setText(jVar.c);
            this.r.setId(12345);
            addView(this.r, layoutParams10);
            if (!jVar.f289a.equalsIgnoreCase(PlayerData.DEFAULT_BAIT)) {
                boolean z = jVar.e > 1;
                this.f379a = new RelativeLayout(context);
                this.f379a.setId(PlayerData.PLAYER_ABSOLUTE_MAX_LEVEL);
                if (z) {
                    int dimension = (int) ((resources.getDimension(R.dimen.standard_requiredLevel_icon_size) * getContext().getResources().getDisplayMetrics().density) + 0.5f);
                    RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(dimension, dimension);
                    this.f = new ImageView(context);
                    this.f.setId(1002);
                    this.f.setBackgroundDrawable(resources.getDrawable(R.drawable.icon_level_star));
                    this.f379a.addView(this.f, layoutParams11);
                    RelativeLayout.LayoutParams layoutParams12 = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams12.addRule(13);
                    this.s = new TextView(context);
                    this.s.setTypeface(BPApplication.a());
                    this.s.setTextSize(resources.getDimension(R.dimen.standard_requiredLevel_font_size));
                    this.s.setTextColor(-1);
                    this.s.setText(PlayerData.csf + jVar.e);
                    this.s.setGravity(13);
                    this.f379a.addView(this.s, layoutParams12);
                    RelativeLayout.LayoutParams layoutParams13 = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams13.addRule(3, this.r.getId());
                    layoutParams13.addRule(1, this.m.getId());
                    layoutParams13.setMargins(0, 0, 0, resources.getDimensionPixelOffset(R.dimen.store_text_margin_bottom));
                    addView(this.f379a, layoutParams13);
                }
                RelativeLayout.LayoutParams layoutParams14 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams14.addRule(8, this.m.getId());
                layoutParams14.addRule(1, (z && PlatformUtil.IS_HONEYCOMB_OR_NEWER) ? this.f379a.getId() : this.m.getId());
                layoutParams14.setMargins(0, 0, 0, resources.getDimensionPixelOffset(R.dimen.store_text_margin_bottom));
                this.g = new ImageView(context);
                if (jVar.i.equalsIgnoreCase("pearls")) {
                    this.g.setImageResource(R.drawable.icon_pearl_small);
                } else {
                    this.g.setImageResource(R.drawable.icon_coin);
                }
                this.g.setId(1003);
                addView(this.g, layoutParams14);
                RelativeLayout relativeLayout = new RelativeLayout(context);
                relativeLayout.setId(18141);
                RelativeLayout.LayoutParams layoutParams15 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams15.addRule(8, this.g.getId());
                layoutParams15.addRule(1, this.g.getId());
                addView(relativeLayout, layoutParams15);
                RelativeLayout.LayoutParams layoutParams16 = new RelativeLayout.LayoutParams(-2, -2);
                this.q = new TextView(context);
                this.q.setTypeface(BPApplication.a());
                this.q.setTextSize(resources.getDimension(R.dimen.widget_currency_amount_font_size));
                this.q.setTextColor(-16777216);
                this.q.setText(String.format(resources.getString(R.string.baitshop_currency_amount), Integer.valueOf(jVar.g), Integer.valueOf(jVar.h)));
                relativeLayout.addView(this.q, layoutParams16);
                this.i = new ImageView(context);
                if (jVar.o) {
                    this.q.setText(PlayerData.csf + jVar.g);
                    RelativeLayout.LayoutParams layoutParams17 = new RelativeLayout.LayoutParams((int) (String.valueOf(jVar.g).length() * resources.getDimension(R.dimen.strikeThroughPerTextWidth)), (int) resources.getDimension(R.dimen.strikeThroughPerTextHeight));
                    layoutParams17.addRule(15);
                    this.k = new ImageView(context);
                    this.k.setBackgroundColor(-65536);
                    relativeLayout.addView(this.k, layoutParams17);
                    RelativeLayout.LayoutParams layoutParams18 = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams18.addRule(5, this.d.getId());
                    layoutParams18.addRule(6, this.d.getId());
                    this.i.setImageResource(R.drawable.sale_icon);
                    this.m.addView(this.i, layoutParams18);
                    this.i.setVisibility(0);
                    this.l.setVisibility(4);
                    RelativeLayout.LayoutParams layoutParams19 = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams19.addRule(8, relativeLayout.getId());
                    layoutParams19.addRule(1, relativeLayout.getId());
                    this.j = new TextView(context);
                    this.j.setTypeface(BPApplication.a());
                    this.j.setTextSize(resources.getDimension(R.dimen.widget_new_currency_amount_font_size));
                    this.j.setTextColor(-16777216);
                    this.j.setText(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + String.format(resources.getString(R.string.baitshop_currency_amount), Integer.valueOf(jVar.f), Integer.valueOf(jVar.h)));
                    addView(this.j, layoutParams19);
                    return;
                }
                this.i.setVisibility(4);
                return;
            }
            RelativeLayout.LayoutParams layoutParams20 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams20.addRule(8, this.m.getId());
            layoutParams20.addRule(1, this.m.getId());
            layoutParams20.setMargins(0, 0, 0, resources.getDimensionPixelOffset(R.dimen.store_text_margin_bottom));
            this.q = new TextView(context);
            this.q.setTypeface(BPApplication.a());
            this.q.setTextSize(resources.getDimension(R.dimen.widget_currency_amount_font_size));
            this.q.setTextColor(-16777216);
            this.q.setText(resources.getString(R.string.baitshop_currency_free));
            addView(this.q, layoutParams20);
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.b(e);
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO CREATE ROD WIDGET", new Object[0]);
        }
    }
}
