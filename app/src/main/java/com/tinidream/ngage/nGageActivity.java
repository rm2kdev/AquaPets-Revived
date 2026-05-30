package com.tinidream.ngage;

import android.app.Activity;
import android.os.Bundle;
import android.widget.RelativeLayout;

/* loaded from: classes.dex */
public class nGageActivity extends Activity {

    /* renamed from: a, reason: collision with root package name */
    nGage f574a;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f574a = nGage.getInstance();
        if (this.f574a.n.o == null) {
            finish();
        }
        this.f574a.d = this;
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        getWindow().addFlags(6815872);
        this.f574a.r = new RelativeLayout(getApplicationContext());
        nGage ngage = this.f574a;
        g gVar = this.f574a.n;
        ngage.o = new Engagement(this);
        this.f574a.r.addView(this.f574a.o);
        setContentView(this.f574a.r);
        nGage.log("onCreate Called");
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        nGage.log("onDestroy...");
        this.f574a.s = false;
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onPause() {
        nGage.log("onPause...");
        this.f574a.o.ah = false;
        this.f574a.s = true;
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onResume() {
        nGage.log("onResume...");
        this.f574a.o.ah = true;
        if (this.f574a.s) {
            new Thread(new Runnable() { // from class: com.tinidream.ngage.nGageActivity.1
                @Override // java.lang.Runnable
                public void run() {
                    nGageActivity.this.f574a.n.c();
                    nGageActivity.this.f574a.o.a();
                    nGageActivity.this.f574a.d.runOnUiThread(new Runnable() { // from class: com.tinidream.ngage.nGageActivity.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            nGageActivity.this.f574a.o.invalidate();
                        }
                    });
                }
            }).start();
        }
        super.onResume();
    }
}
