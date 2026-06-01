package com.bionicpanda.aquapets.activity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.utilities.BPActivity;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.facebook.widget.PlacePickerFragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class IconSelectionActivity extends BPActivity implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, View.OnClickListener, View.OnLongClickListener {
    private static RelativeLayout c;
    private static RelativeLayout d;
    private static ImageView e;
    private static ImageView f;
    private static TextView g;
    private static TextView h;
    private static TextView i;

    /* renamed from: a, reason: collision with root package name */
    ArrayList<com.bionicpanda.aquapets.game.FishDefinition> f154a;
    com.bionicpanda.aquapets.game.FishDefinition b;

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.icon_selection);
        playerData = BPApplication.b();
        d = (RelativeLayout) findViewById(R.id.iconStoreScrollContents);
        g = (TextView) findViewById(R.id.cointext);
        g.setTypeface(BPApplication.a());
        h = (TextView) findViewById(R.id.pearltext);
        h.setTypeface(BPApplication.a());
        i = (TextView) findViewById(R.id.leveltext);
        i.setTypeface(BPApplication.a());
        e = (ImageView) findViewById(R.id.iconBack);
        e.setOnClickListener(this);
        f = (ImageView) findViewById(R.id.helpButton);
        f.setOnClickListener(this);
        c = (RelativeLayout) findViewById(R.id.CurrencyBar);
        c.setOnClickListener(this);
        ((TextView) findViewById(R.id.iconTitle)).setTypeface(BPApplication.a());
        b();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == e) {
            this.ar.a(6);
            finish();
        } else {
            if (view == f) {
                this.ar.a(5);
                return;
            }
            if (view.getId() == 2000) {
                this.b = ((com.bionicpanda.aquapets.widgets.InventoryFishRowWidget) view.getParent().getParent()).f386a;
                com.bionicpanda.aquapets.servercommunication.SessionState.d(this.b.iconName);
                BPApplication.b().userIcon = this.b.iconName;
                startActivity(new Intent(getApplicationContext(), (Class<?>) SocialActivity.class));
            }
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        playerData = BPApplication.b();
        a();
        this.aj = ((BPApplication) getApplicationContext()).k;
        this.aj.a(this, R.raw.aquapets_shopping_v1);
        this.aj.a(0.2f, 0.2f);
        this.aj.a(true);
        if (playerData.musicOn && hasWindowFocus()) {
            this.aj.a();
        }
    }

    private void b() {
        int i2 = 0;
        d.removeViews(0, d.getChildCount());
        Iterator<Map.Entry<String, Integer>> it = playerData.getUnlockedFish().entrySet().iterator();
        this.f154a = new ArrayList<>();
        while (it.hasNext()) {
            this.f154a.add(((BPApplication) getApplication()).m().getFish(it.next().getKey()));
        }
        Collections.sort(this.f154a);
        for (int i3 = 0; i3 < this.f154a.size(); i3++) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(5);
            if (i2 > 0) {
                layoutParams.addRule(3, d.getChildAt(i2 - 1).getId());
            }
            com.bionicpanda.aquapets.widgets.InventoryFishRowWidget kVar = new com.bionicpanda.aquapets.widgets.InventoryFishRowWidget(getApplicationContext(), this.f154a.get(i3), playerData, i3);
            kVar.setId(i2 + PlacePickerFragment.DEFAULT_RADIUS_IN_METERS);
            i2++;
            d.addView(kVar, layoutParams);
            kVar.a().setOnClickListener(this);
        }
    }

    public void a() {
        h.setText(PlayerData.csf + playerData.pearls);
        g.setText(PlayerData.csf + playerData.coins);
        i.setText(PlayerData.csf + (playerData.level + 1));
    }
}
