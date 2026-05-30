package android.support.v4.a;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

/* loaded from: classes.dex */
class e {

    /* renamed from: a, reason: collision with root package name */
    final IntentFilter f17a;
    final BroadcastReceiver b;
    boolean c;

    e(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
        this.f17a = intentFilter;
        this.b = broadcastReceiver;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("Receiver{");
        sb.append(this.b);
        sb.append(" filter=");
        sb.append(this.f17a);
        sb.append("}");
        return sb.toString();
    }
}
