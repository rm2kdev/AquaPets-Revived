package com.flurry.android;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
final class fr extends BroadcastReceiver {
    private boolean hL;
    private WeakReference<FlurryAgent> hM;
    private Context mContext;

    public fr(Context context, FlurryAgent flurryAgent) {
        this.hM = new WeakReference<>(flurryAgent);
        this.mContext = context;
        this.hL = v(context);
    }

    public final boolean bu() {
        return this.hL;
    }

    public final void bv() {
        this.hL = v(this.mContext);
        this.mContext.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean v = v(context);
        FlurryAgent flurryAgent = this.hM.get();
        if (flurryAgent != null && this.hL != v) {
            this.hL = v;
            flurryAgent.onNetworkStateChanged(this.hL);
        }
    }

    private static boolean v(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }
}
