package com.bionicpanda.aquapets.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.flurry.android.FlurryAgent;

/* loaded from: classes.dex */
public class DebugActivity extends Activity implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    private static EditText f68a;
    private static EditText b;
    private static EditText c;
    private static EditText d;
    private static ImageView e;
    private static Button f;
    private static PlayerData g;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.debug);
        f68a = (EditText) findViewById(R.id.debugLevel);
        b = (EditText) findViewById(R.id.debugExp);
        c = (EditText) findViewById(R.id.debugPearl);
        d = (EditText) findViewById(R.id.debugCoin);
        e = (ImageView) findViewById(R.id.debugSetButton);
        e.setOnClickListener(this);
        f = (Button) findViewById(R.id.serverSelectionButton);
        f.setText("Staging server: false");
        f.setOnClickListener(this);
        g = BPApplication.b();
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        FlurryAgent.onStartSession(this, "SF8WFZVDN8HF266R2TX9");
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        FlurryAgent.onEndSession(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == e) {
            try {
                if (f68a.getText().toString().length() > 0) {
                    g.level = Integer.parseInt(f68a.getText().toString()) - 1;
                }
            } catch (NumberFormatException e2) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("invalid level number", new Object[0]);
            }
            String obj = b.getText().toString();
            try {
                if (obj.length() > 0) {
                    g.experience = Integer.parseInt(obj);
                }
            } catch (NumberFormatException e3) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("invalid experience number", new Object[0]);
            }
            String obj2 = c.getText().toString();
            try {
                if (obj2.length() > 0) {
                    g.pearls = Integer.parseInt(obj2);
                }
            } catch (NumberFormatException e4) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("invalid pearl number", new Object[0]);
            }
            String obj3 = d.getText().toString();
            try {
                if (obj3.length() > 0) {
                    g.coins = Integer.parseInt(obj3);
                }
            } catch (NumberFormatException e5) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("invalid coin number", new Object[0]);
            }
            startActivity(new Intent(getApplicationContext(), (Class<?>) GameMainMenuActivity.class));
            return;
        }
        if (view == f) {
            f.setText("Staging server: false");
        }
    }
}
