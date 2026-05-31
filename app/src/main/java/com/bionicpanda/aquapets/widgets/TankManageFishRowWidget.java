package com.bionicpanda.aquapets.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.FishDefinition;
import com.bionicpanda.aquapets.utilities.BPApplication;

/* loaded from: classes.dex */
public class TankManageFishRowWidget extends RelativeLayout {

    /* renamed from: a, reason: collision with root package name */
    public FishDefinition f388a;
    private ImageView b;
    private ImageView c;
    private ImageView d;
    private ImageView e;
    private ImageView f;
    private ImageView g;
    private ImageView h;
    private RelativeLayout i;
    private RelativeLayout j;
    private RelativeLayout k;
    private TextView l;
    private TextView m;
    private TextView n;
    private TextView o;
    private TextView p;
    private TextView q;
    private TextView r;
    private PlayerData s;

    public ImageView a() {
        return this.d;
    }

    public ImageView b() {
        return this.c;
    }

    public ImageView c() {
        return this.b;
    }

    public void a(int i) {
        this.o.setText(PlayerData.csf + i);
    }

    public void b(int i) {
        this.p.setText(PlayerData.csf + i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TankManageFishRowWidget(Context context, FishDefinition vVar, PlayerData playerData) {
        super(context);
        int i = -1;
        this.s = playerData;
        this.f388a = vVar;
        try {
            Resources resources = context.getApplicationContext().getResources();
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(14);
            this.l = new TextView(context.getApplicationContext());
            this.l.setTypeface(BPApplication.a());
            this.l.setTextSize(resources.getDimension(R.dimen.tank_fish_name_font_size));
            if (vVar.rarity.equalsIgnoreCase("uncommon")) {
                i = -4925277;
            } else if (vVar.rarity.equalsIgnoreCase("rare")) {
                i = -9475921;
            } else if (vVar.rarity.equalsIgnoreCase("legendary")) {
                i = -1391804;
            } else if (vVar.rarity.equalsIgnoreCase("gift")) {
                i = -735515;
            }
            this.l.setTextColor(i);
            this.l.setText(this.f388a.name);
            this.l.setId(996);
            addView(this.l, layoutParams);
            this.i = new RelativeLayout(context.getApplicationContext());
            this.i.setId(998);
            this.i.setSoundEffectsEnabled(false);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(5);
            layoutParams2.addRule(15);
            this.c = new ImageView(context.getApplicationContext());
            this.c.setImageResource(R.drawable.icon_blue_shop_square);
            this.c.setId(3000);
            this.c.setSoundEffectsEnabled(false);
            this.i.addView(this.c, layoutParams2);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(14);
            layoutParams3.addRule(15);
            this.g = new ImageView(context.getApplicationContext().getApplicationContext());
            this.g.setSoundEffectsEnabled(false);
            this.g.setId(1021);
            this.g.setImageResource(R.drawable.icon_tank);
            this.i.addView(this.g, layoutParams3);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams4.addRule(5);
            layoutParams4.addRule(12, -1);
            layoutParams4.setMargins(resources.getDimensionPixelOffset(R.dimen.icon_quantity_margin_left), 0, 0, resources.getDimensionPixelOffset(R.dimen.icon_quantity_margin_bottom));
            this.p = new TextView(context.getApplicationContext().getApplicationContext());
            this.p.setId(1018);
            this.p.setTextSize(resources.getDimension(R.dimen.tank_quantity_font_size));
            this.p.setTextColor(-16777216);
            this.p.setText(PlayerData.csf + playerData.getFishFromTank(this.f388a.id));
            this.p.setTypeface(BPApplication.a());
            this.i.addView(this.p, layoutParams4);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams5.addRule(5);
            layoutParams5.addRule(3, this.l.getId());
            addView(this.i, layoutParams5);
            this.h = new ImageView(context.getApplicationContext());
            this.h.setImageResource(R.drawable.icon_arrow_2sided);
            this.h.setId(1041);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams6.addRule(1, this.i.getId());
            layoutParams6.addRule(15);
            addView(this.h, layoutParams6);
            this.j = new RelativeLayout(context.getApplicationContext());
            this.j.setId(997);
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams7.addRule(5);
            layoutParams7.addRule(15);
            this.d = new ImageView(context.getApplicationContext());
            this.d.setImageResource(R.drawable.icon_storagebox);
            this.d.setId(3008);
            this.d.setSoundEffectsEnabled(false);
            this.j.addView(this.d, layoutParams7);
            RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams8.addRule(14);
            layoutParams8.addRule(15);
            this.e = new ImageView(context.getApplicationContext());
            this.e.setSoundEffectsEnabled(false);
            this.e.setId(1081);
            this.e.setImageResource(resources.getIdentifier(this.f388a.iconName, "drawable", context.getApplicationContext().getPackageName()));
            this.j.addView(this.e, layoutParams8);
            RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams9.addRule(5);
            layoutParams9.addRule(12, -1);
            layoutParams9.setMargins(resources.getDimensionPixelOffset(R.dimen.icon_quantity_margin_left), 0, 0, resources.getDimensionPixelOffset(R.dimen.icon_quantity_margin_bottom));
            this.o = new TextView(context.getApplicationContext());
            this.o.setId(1019);
            this.o.setTextSize(resources.getDimension(R.dimen.tank_quantity_font_size));
            this.o.setTextColor(-16777216);
            this.o.setText(PlayerData.csf + (playerData.getFishFromInventory(this.f388a.id) - playerData.getFishFromTank(this.f388a.id)));
            this.o.setTypeface(BPApplication.a());
            this.j.addView(this.o, layoutParams9);
            RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams10.addRule(1, this.h.getId());
            layoutParams10.addRule(3, this.l.getId());
            addView(this.j, layoutParams10);
            this.m = new TextView(context.getApplicationContext());
            this.m.setTypeface(BPApplication.a());
            this.m.setTextSize(resources.getDimension(R.dimen.tank_fish_size_header_font_size));
            this.m.setTextColor(-1);
            this.m.setText(resources.getString(R.string.managetank_widget_size));
            this.m.setId(1042);
            RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams11.addRule(1, this.j.getId());
            layoutParams11.addRule(3, this.l.getId());
            layoutParams11.setMargins(0, (int) resources.getDimension(R.dimen.tank_manage_arrows_padding_top), 0, 0);
            addView(this.m, layoutParams11);
            this.n = new TextView(context.getApplicationContext());
            this.n.setTypeface(BPApplication.a());
            this.n.setTextSize(resources.getDimension(R.dimen.tank_fish_size_header_font_size));
            this.n.setTextColor(-1);
            switch (this.f388a.displaySize) {
                case 1:
                    this.n.setText("1");
                    break;
                case 2:
                    this.n.setText("2");
                    break;
                case 3:
                    this.n.setText("3");
                    break;
                case 4:
                    this.n.setText("4");
                    break;
                case 5:
                    this.n.setText("5");
                    break;
            }
            RelativeLayout.LayoutParams layoutParams12 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams12.addRule(1, this.j.getId());
            layoutParams12.addRule(3, this.m.getId());
            addView(this.n, layoutParams12);
            this.k = new RelativeLayout(context.getApplicationContext());
            this.k.setId(546);
            this.b = new ImageView(context.getApplicationContext());
            this.b.setBackgroundDrawable(resources.getDrawable(R.drawable.button_buy_or_sell));
            this.b.setId(1051);
            this.b.setSoundEffectsEnabled(false);
            RelativeLayout.LayoutParams layoutParams13 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams13.addRule(14);
            layoutParams13.addRule(15);
            this.k.addView(this.b, layoutParams13);
            RelativeLayout.LayoutParams layoutParams14 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams14.addRule(14);
            layoutParams14.addRule(15);
            this.q = new TextView(context.getApplicationContext());
            this.q.setTypeface(BPApplication.a());
            this.q.setTextSize(resources.getDimension(R.dimen.tank_fish_name_font_size));
            this.q.setTextColor(-1);
            this.q.setText(resources.getString(R.string.button_sell));
            this.k.addView(this.q, layoutParams14);
            RelativeLayout.LayoutParams layoutParams15 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams15.addRule(3, this.l.getId());
            layoutParams15.addRule(11);
            addView(this.k, layoutParams15);
            RelativeLayout.LayoutParams layoutParams16 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams16.addRule(3, this.k.getId());
            layoutParams16.addRule(5, this.k.getId());
            layoutParams16.setMargins(0, 0, 0, resources.getDimensionPixelOffset(R.dimen.store_text_margin_bottom));
            this.f = new ImageView(context.getApplicationContext());
            this.f.setImageResource(R.drawable.icon_coin);
            this.f.setId(1003);
            addView(this.f, layoutParams16);
            RelativeLayout.LayoutParams layoutParams17 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams17.addRule(8, this.f.getId());
            layoutParams17.addRule(1, this.f.getId());
            layoutParams17.setMargins(0, 0, 0, resources.getDimensionPixelOffset(R.dimen.store_text_margin_bottom));
            this.r = new TextView(context.getApplicationContext());
            this.r.setTypeface(BPApplication.a());
            this.r.setTextSize(resources.getDimension(R.dimen.widget_currency_amount_font_size));
            this.r.setTextColor(-16777216);
            this.r.setText(PlayerData.csf + vVar.a());
            addView(this.r, layoutParams17);
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.b(e);
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO CREATE TANK WIDGET", new Object[0]);
        }
    }

    public void a(FishDefinition vVar, Context context) {
        this.f388a = vVar;
        this.r.setText(PlayerData.csf + this.f388a.a());
        switch (this.f388a.displaySize) {
            case 1:
                this.n.setText("1");
                break;
            case 2:
                this.n.setText("2");
                break;
            case 3:
                this.n.setText("3");
                break;
            case 4:
                this.n.setText("4");
                break;
            case 5:
                this.n.setText("5");
                break;
        }
        this.o.setText(PlayerData.csf + (this.s.getFishFromInventory(this.f388a.id) - this.s.getFishFromTank(this.f388a.id)));
        this.e.setImageResource(context.getResources().getIdentifier(this.f388a.iconName, "drawable", context.getPackageName()));
        this.p.setText(PlayerData.csf + this.s.getFishFromTank(this.f388a.id));
        int i = -1;
        if (this.f388a.rarity.equalsIgnoreCase("uncommon")) {
            i = -4925277;
        } else if (this.f388a.rarity.equalsIgnoreCase("rare")) {
            i = -9475921;
        } else if (this.f388a.rarity.equalsIgnoreCase("legendary")) {
            i = -1391804;
        } else if (this.f388a.rarity.equalsIgnoreCase("gift")) {
            i = -735515;
        }
        this.l.setTextColor(i);
        this.l.setText(this.f388a.name);
        this.l.setText(this.f388a.name);
    }
}
