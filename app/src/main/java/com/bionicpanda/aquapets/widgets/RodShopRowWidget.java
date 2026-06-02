package com.bionicpanda.aquapets.widgets;

import com.bionicpanda.aquapets.utilities.PlatformUtil;

import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.RodDefinition;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class RodShopRowWidget extends RelativeLayout {

    /* renamed from: a, reason: collision with root package name */
    RelativeLayout f389a;
    RelativeLayout b;
    public RodDefinition c;
    private ImageView d;
    private ImageView e;
    private ImageView f;
    private ImageView g;
    private ImageView h;
    private ImageView i;
    private ImageView j;
    private ImageView k;
    private ImageView l;
    private RelativeLayout m;
    private TextView n;
    private TextView o;
    private TextView p;
    private TextView q;
    private TextView r;
    private WeakReference<Context> s;

    public ImageView a() {
        return this.e;
    }

    public ImageView b() {
        return this.d;
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        if (z) {
            this.i.setVisibility(0);
        } else {
            this.i.setVisibility(4);
        }
    }

    public void c() {
        if (this.b != null) {
            this.b.setVisibility(8);
        }
        if (this.f389a != null) {
            this.f389a.setVisibility(8);
        }
        if (this.p != null) {
            this.p.setVisibility(8);
        }
        if (this.k != null) {
            this.k.setVisibility(8);
        }
        if (this.j != null) {
            this.j.setVisibility(8);
        }
        this.h.setVisibility(8);
        this.o.setText(this.s.get().getResources().getString(R.string.store_widget_owned));
    }

    public RodShopRowWidget(Context context, RodDefinition apVar, PlayerData playerData, int i) {
        super(context);
        this.c = apVar;
        this.s = new WeakReference<>(context);
        try {
            Resources resources = context.getResources();
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            if (!playerData.isRodUnlocked(apVar.f271a)) {
                this.f389a = new RelativeLayout(context);
                this.f389a.setId(400000 + i);
                this.d = new ImageView(context);
                this.d.setBackgroundDrawable(resources.getDrawable(R.drawable.button_buy_or_sell));
                this.d.setId(4000);
                this.d.setSoundEffectsEnabled(false);
                layoutParams.addRule(14);
                layoutParams.addRule(15);
                this.f389a.addView(this.d, layoutParams);
                this.f389a.setSoundEffectsEnabled(false);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams2.addRule(14);
                layoutParams2.addRule(15);
                this.n = new TextView(context);
                this.n.setTypeface(BPApplication.a());
                this.n.setTextSize(resources.getDimension(R.dimen.standard_buyText_font_size));
                this.n.setTextColor(-1);
                this.n.setText(resources.getString(R.string.button_buy));
                this.f389a.addView(this.n, layoutParams2);
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams3.addRule(14);
                layoutParams3.addRule(15);
                layoutParams3.addRule(11);
                addView(this.f389a, layoutParams3);
            }
            this.m = new RelativeLayout(context);
            this.m.setId(300000 + i);
            this.m.setSoundEffectsEnabled(false);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams4.addRule(5);
            layoutParams4.addRule(15);
            this.e = new ImageView(context);
            this.e.setImageResource(R.drawable.icon_blue_shop_square);
            this.e.setId(3000);
            this.e.setSoundEffectsEnabled(false);
            this.m.addView(this.e, layoutParams4);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams5.addRule(14);
            layoutParams5.addRule(15);
            this.f = new ImageView(context);
            this.f.setImageResource(resources.getIdentifier(apVar.c, "drawable", context.getPackageName()));
            this.f.setSoundEffectsEnabled(false);
            this.m.addView(this.f, layoutParams5);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams6.addRule(5);
            layoutParams6.addRule(6);
            this.l = new ImageView(context);
            this.l.setImageResource(R.drawable.new_icon);
            this.l.setVisibility(4);
            this.m.addView(this.l, layoutParams6);
            if (apVar.p) {
                this.l.setVisibility(0);
            }
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams7.addRule(7, this.e.getId());
            layoutParams7.addRule(8, this.e.getId());
            this.i = new ImageView(context);
            this.i.setImageResource(R.drawable.icon_checkmark);
            this.i.setId(1011);
            if (!playerData.currentRod.equals(apVar.f271a)) {
                this.i.setVisibility(4);
            }
            this.m.addView(this.i, layoutParams7);
            RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams8.addRule(5);
            layoutParams8.addRule(15);
            addView(this.m, layoutParams8);
            RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams9.addRule(6);
            layoutParams9.addRule(1, this.m.getId());
            this.q = new TextView(context);
            this.q.setTypeface(BPApplication.a());
            this.q.setTextSize(resources.getDimension(R.dimen.standard_itemName_font_size));
            this.q.setTextColor(-1);
            this.q.setText(apVar.b);
            this.q.setId(12345);
            addView(this.q, layoutParams9);
            if (!playerData.isRodUnlocked(apVar.f271a)) {
                boolean z = apVar.j > 1;
                this.b = new RelativeLayout(context);
                this.b.setId(PlayerData.PLAYER_ABSOLUTE_MAX_LEVEL);
                if (z) {
                    int dimension = (int) ((resources.getDimension(R.dimen.standard_requiredLevel_icon_size) * getContext().getResources().getDisplayMetrics().density) + 0.5f);
                    RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(dimension, dimension);
                    layoutParams10.addRule(3, this.m.getId());
                    com.bionicpanda.aquapets.utilities.LogUtil.a("CREATING WIDGET", new Object[0]);
                    this.g = new ImageView(context);
                    this.g.setId(1002);
                    this.g.setBackgroundDrawable(resources.getDrawable(R.drawable.icon_level_star));
                    this.b.addView(this.g, layoutParams10);
                    RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams11.addRule(13);
                    this.r = new TextView(context);
                    this.r.setTypeface(BPApplication.a());
                    this.r.setTextSize(resources.getDimension(R.dimen.standard_requiredLevel_font_size));
                    this.r.setTextColor(-1);
                    this.r.setText(PlayerData.csf + apVar.j);
                    this.r.setGravity(13);
                    this.b.addView(this.r, layoutParams11);
                    RelativeLayout.LayoutParams layoutParams12 = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams12.addRule(3, this.q.getId());
                    layoutParams12.addRule(1, this.m.getId());
                    layoutParams12.setMargins(0, 0, 0, resources.getDimensionPixelOffset(R.dimen.store_text_margin_bottom));
                    addView(this.b, layoutParams12);
                }
                RelativeLayout.LayoutParams layoutParams13 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams13.addRule(8, this.m.getId());
                layoutParams13.addRule(1, (z && PlatformUtil.IS_HONEYCOMB_OR_NEWER) ? this.b.getId() : this.m.getId());
                layoutParams13.setMargins(0, 0, 0, resources.getDimensionPixelOffset(R.dimen.store_text_margin_bottom));
                this.h = new ImageView(context);
                if (apVar.n.equalsIgnoreCase("pearls")) {
                    this.h.setImageResource(R.drawable.icon_pearl_small);
                } else {
                    this.h.setImageResource(R.drawable.icon_coin);
                }
                this.h.setId(1003);
                addView(this.h, layoutParams13);
                RelativeLayout relativeLayout = new RelativeLayout(context);
                relativeLayout.setId(18141);
                RelativeLayout.LayoutParams layoutParams14 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams14.addRule(8, this.h.getId());
                layoutParams14.addRule(1, this.h.getId());
                addView(relativeLayout, layoutParams14);
                RelativeLayout.LayoutParams layoutParams15 = new RelativeLayout.LayoutParams(-2, -2);
                this.o = new TextView(context);
                this.o.setTypeface(BPApplication.a());
                this.o.setTextSize(resources.getDimension(R.dimen.widget_currency_amount_font_size));
                this.o.setTextColor(-16777216);
                this.o.setText(PlayerData.csf + apVar.l);
                relativeLayout.addView(this.o, layoutParams15);
                this.j = new ImageView(context);
                if (apVar.q) {
                    RelativeLayout.LayoutParams layoutParams16 = new RelativeLayout.LayoutParams((int) (String.valueOf(apVar.l).length() * resources.getDimension(R.dimen.strikeThroughPerTextWidth)), (int) resources.getDimension(R.dimen.strikeThroughPerTextHeight));
                    layoutParams16.addRule(15);
                    this.k = new ImageView(context);
                    this.k.setBackgroundColor(-65536);
                    relativeLayout.addView(this.k, layoutParams16);
                    RelativeLayout.LayoutParams layoutParams17 = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams17.addRule(5, this.e.getId());
                    layoutParams17.addRule(6, this.e.getId());
                    this.j.setImageResource(R.drawable.sale_icon);
                    this.m.addView(this.j, layoutParams17);
                    this.j.setVisibility(0);
                    this.l.setVisibility(4);
                    RelativeLayout.LayoutParams layoutParams18 = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams18.addRule(8, relativeLayout.getId());
                    layoutParams18.addRule(1, relativeLayout.getId());
                    this.p = new TextView(context);
                    this.p.setTypeface(BPApplication.a());
                    this.p.setTextSize(resources.getDimension(R.dimen.widget_new_currency_amount_font_size));
                    this.p.setTextColor(-16777216);
                    this.p.setText(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + apVar.k);
                    addView(this.p, layoutParams18);
                    return;
                }
                this.j.setVisibility(4);
                return;
            }
            RelativeLayout.LayoutParams layoutParams19 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams19.addRule(8, this.m.getId());
            layoutParams19.addRule(1, this.m.getId());
            layoutParams19.setMargins(0, 0, 0, resources.getDimensionPixelOffset(R.dimen.store_text_margin_bottom));
            this.o = new TextView(context);
            this.o.setTypeface(BPApplication.a());
            this.o.setTextSize(resources.getDimension(R.dimen.widget_currency_amount_font_size));
            this.o.setText(resources.getString(R.string.store_widget_owned));
            this.o.setTextColor(-16777216);
            addView(this.o, layoutParams19);
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.b(e);
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO CREATE ROD WIDGET", new Object[0]);
        }
    }
}
