package com.bionicpanda.aquapets.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.FriendProfile;
import com.bionicpanda.aquapets.game.FriendList;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.facebook.widget.PlacePickerFragment;

/* loaded from: classes.dex */
public class FriendRowWidget extends RelativeLayout {
    public static PlayerData b;

    /* renamed from: a, reason: collision with root package name */
    public FriendProfile f385a;
    private RelativeLayout c;
    private ImageView d;
    private ImageView e;
    private ImageView f;
    private ImageView g;
    private ImageView h;
    private TextView i;
    private TextView j;
    private TextView k;
    private TextView l;

    public FriendRowWidget(Context context, FriendProfile adVar, PlayerData playerData, int i) {
        super(context);
        String g;
        b = playerData;
        this.f385a = adVar;
        Resources resources = context.getResources();
        try {
            this.c = new RelativeLayout(context);
            this.c.setId(ScreenshotCaptureCallback + PlacePickerFragment.DEFAULT_RADIUS_IN_METERS);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(5);
            layoutParams.addRule(15);
            this.d = new ImageView(context);
            this.d.setImageResource(R.drawable.icon_blue_shop_square);
            this.d.setId(1001);
            this.d.setSoundEffectsEnabled(false);
            this.c.addView(this.d, layoutParams);
            this.c.setSoundEffectsEnabled(false);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(14);
            layoutParams2.addRule(15);
            this.e = new ImageView(context);
            this.e.setSoundEffectsEnabled(false);
            int identifier = resources.getIdentifier(adVar.c(), "drawable", context.getPackageName());
            this.e.setImageResource(identifier == 0 ? resources.getIdentifier("fish_icon_silhouette", "drawable", context.getPackageName()) : identifier);
            this.c.addView(this.e, layoutParams2);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(5);
            layoutParams3.addRule(15);
            addView(this.c, layoutParams3);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams4.addRule(6);
            layoutParams4.addRule(1, this.c.getId());
            this.i = new TextView(context);
            this.i.setTypeface(BPApplication.a());
            this.i.setTextSize(resources.getDimension(R.dimen.standard_itemName_font_size));
            this.i.setTextColor(-1);
            if (adVar.a().equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.SessionState.d())) {
                this.i.setText(String.format(resources.getString(R.string.friend_widget_self), adVar.a()));
            } else {
                this.i.setText(adVar.a());
            }
            this.i.setId(3001);
            this.i.setPadding(10, 0, 0, 0);
            addView(this.i, layoutParams4);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams5.addRule(14);
            layoutParams5.addRule(15);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams6.addRule(15);
            layoutParams6.addRule(11);
            this.h = new ImageView(context);
            this.h.setSoundEffectsEnabled(false);
            this.h.setImageResource(resources.getIdentifier("icon_socialize_visit", "drawable", context.getPackageName()));
            this.h.setId(5000);
            this.h.setPadding(8, 0, 0, 0);
            if (adVar.a().equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.SessionState.d())) {
                this.h.setVisibility(4);
            } else {
                this.h.setVisibility(0);
            }
            addView(this.h, layoutParams6);
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams7.addRule(15);
            layoutParams7.addRule(0, this.h.getId());
            this.g = new ImageView(context);
            this.g.setSoundEffectsEnabled(false);
            this.g.setImageResource(resources.getIdentifier("icon_socialize_message", "drawable", context.getPackageName()));
            this.g.setId(8000);
            this.g.setPadding(8, 0, 0, 0);
            if (adVar.a().equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.SessionState.d())) {
                this.g.setVisibility(4);
            } else {
                this.g.setVisibility(0);
            }
            addView(this.g, layoutParams7);
            RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams8.addRule(15);
            layoutParams8.addRule(0, this.g.getId());
            this.f = new ImageView(context);
            this.f.setSoundEffectsEnabled(false);
            if (adVar.f()) {
                this.f.setImageResource(resources.getIdentifier("icon_socialize_mute", "drawable", context.getPackageName()));
            } else {
                this.f.setImageResource(resources.getIdentifier("icon_socialize_unmute", "drawable", context.getPackageName()));
            }
            this.f.setId(7000);
            if (adVar.a().equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.SessionState.d())) {
                this.f.setVisibility(4);
            } else {
                this.f.setVisibility(0);
            }
            addView(this.f, layoutParams8);
            RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams9.addRule(3, this.i.getId());
            layoutParams9.addRule(1, this.c.getId());
            this.j = new TextView(context);
            this.j.setTypeface(BPApplication.a());
            this.j.setTextSize(resources.getDimension(R.dimen.friend_widget_font_size));
            this.j.setTextColor(-1);
            this.j.setText(String.format(resources.getString(R.string.friend_widget_level), adVar.b()));
            this.j.setId(4001);
            this.j.setPadding(10, 0, 0, 0);
            addView(this.j, layoutParams9);
            RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams10.addRule(3, this.i.getId());
            layoutParams10.addRule(1, this.j.getId());
            this.k = new TextView(context);
            this.k.setTypeface(BPApplication.a());
            this.k.setTextSize(resources.getDimension(R.dimen.friend_widget_font_size));
            this.k.setTextColor(-1);
            if (adVar.a().equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.SessionState.d())) {
                g = String.valueOf(ae.b());
            } else {
                g = adVar.g();
            }
            this.k.setText(String.format(resources.getString(R.string.friend_widget_friends_count), g));
            this.k.setId(5001);
            this.k.setPadding(10, 0, 0, 0);
            addView(this.k, layoutParams10);
            RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams11.addRule(3, this.j.getId());
            layoutParams11.addRule(1, this.c.getId());
            this.l = new TextView(context);
            this.l.setTypeface(BPApplication.a());
            this.l.setTextSize(resources.getDimension(R.dimen.friend_widget_update_font_size));
            this.l.setTextColor(-16777216);
            this.l.setText(String.format(resources.getString(R.string.tankUpdate), a(context, adVar)));
            this.l.setId(6001);
            this.l.setPadding(10, 0, 0, 0);
            addView(this.l, layoutParams11);
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.b(e);
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO CREATE ROD WIDGET", new Object[0]);
        }
    }

    public void a(FriendProfile adVar, Context context) {
        String g;
        Resources resources = context.getResources();
        this.j.setText(String.format(resources.getString(R.string.friend_widget_level), adVar.b()));
        if (adVar.a().equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.SessionState.d())) {
            g = String.valueOf(ae.b());
        } else {
            g = adVar.g();
        }
        this.k.setText(String.format(resources.getString(R.string.friend_widget_friends_count), g));
        this.l.setTag(String.format(resources.getString(R.string.tankUpdate), a(context, adVar)));
        if (adVar.a().equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.SessionState.d())) {
            this.i.setText(String.format(resources.getString(R.string.friend_widget_self), adVar.a()));
        } else {
            this.i.setText(adVar.a());
        }
        this.i.setTextColor(-1);
        int identifier = resources.getIdentifier(adVar.c(), "drawable", context.getPackageName());
        if (identifier == 0) {
            identifier = resources.getIdentifier("fish_icon_silhouette", "drawable", context.getPackageName());
        }
        this.e.setImageResource(identifier);
        if (adVar.f()) {
            this.f.setImageResource(resources.getIdentifier("icon_socialize_mute", "drawable", context.getPackageName()));
        } else {
            this.f.setImageResource(resources.getIdentifier("icon_socialize_unmute", "drawable", context.getPackageName()));
        }
        this.f.setId(7000);
        if (adVar.a().equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.SessionState.d())) {
            this.f.setVisibility(4);
        } else {
            this.f.setVisibility(0);
        }
        this.h.setImageResource(resources.getIdentifier("icon_socialize_visit", "drawable", context.getPackageName()));
        this.h.setId(5000);
        if (adVar.a().equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.SessionState.d())) {
            this.h.setVisibility(4);
        } else {
            this.h.setVisibility(0);
        }
        this.g.setImageResource(resources.getIdentifier("icon_socialize_message", "drawable", context.getPackageName()));
        this.g.setId(8000);
        if (adVar.a().equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.SessionState.d())) {
            this.g.setVisibility(4);
        } else {
            this.g.setVisibility(0);
        }
        this.f385a = adVar;
    }

    public ImageView a() {
        return this.h;
    }

    public ImageView b() {
        return this.g;
    }

    public ImageView c() {
        return this.f;
    }

    private String a(Context context, FriendProfile adVar) {
        Resources resources = context.getResources();
        Long valueOf = Long.valueOf(System.currentTimeMillis() - adVar.e().longValue());
        if (valueOf.longValue() <= 86400000) {
            if (valueOf.longValue() > 3600000) {
                return String.format(resources.getString(R.string.tankUpdateHour, Integer.valueOf((int) (valueOf.longValue() / 3600000))), new Object[0]);
            }
            return String.format(resources.getString(R.string.tankUpdateMinute, Integer.valueOf((int) (valueOf.longValue() / 60000))), new Object[0]);
        }
        int longValue = (int) (valueOf.longValue() / 86400000);
        if (longValue < 6) {
            return String.format(resources.getString(R.string.tankUpdateDay, Integer.valueOf(longValue)), new Object[0]);
        }
        return String.format(resources.getString(R.string.tankUpdateWhile), new Object[0]);
    }

    public void a(Context context, boolean z) {
        Resources resources = context.getResources();
        if (z) {
            this.f.setImageResource(resources.getIdentifier("icon_socialize_mute", "drawable", context.getPackageName()));
        } else {
            this.f.setImageResource(resources.getIdentifier("icon_socialize_unmute", "drawable", context.getPackageName()));
        }
    }
}
