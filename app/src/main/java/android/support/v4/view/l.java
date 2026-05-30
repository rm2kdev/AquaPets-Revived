package android.support.v4.view;

import android.os.Build;
import android.view.VelocityTracker;

/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    static final o f44a;

    static {
        if (Build.VERSION.SDK_INT >= 11) {
            f44a = new n();
        } else {
            f44a = new m();
        }
    }

    public static float a(VelocityTracker velocityTracker, int i) {
        return f44a.a(velocityTracker, i);
    }
}
