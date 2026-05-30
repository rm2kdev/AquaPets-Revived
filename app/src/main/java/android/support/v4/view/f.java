package android.support.v4.view;

import android.os.Build;
import android.view.MotionEvent;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    static final i f43a;

    static {
        if (Build.VERSION.SDK_INT >= 5) {
            f43a = new h();
        } else {
            f43a = new g();
        }
    }

    public static int a(MotionEvent motionEvent) {
        return (motionEvent.getAction() & 65280) >> 8;
    }

    public static int a(MotionEvent motionEvent, int i) {
        return f43a.a(motionEvent, i);
    }

    public static int b(MotionEvent motionEvent, int i) {
        return f43a.b(motionEvent, i);
    }

    public static float c(MotionEvent motionEvent, int i) {
        return f43a.c(motionEvent, i);
    }

    public static float d(MotionEvent motionEvent, int i) {
        return f43a.d(motionEvent, i);
    }
}
