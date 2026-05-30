package android.support.v4.view;

import android.os.Build;
import android.view.KeyEvent;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    static final d f41a;

    static {
        if (Build.VERSION.SDK_INT >= 11) {
            f41a = new c();
        } else {
            f41a = new b();
        }
    }

    public static boolean a(KeyEvent keyEvent, int i) {
        return f41a.a(keyEvent.getMetaState(), i);
    }

    public static boolean a(KeyEvent keyEvent) {
        return f41a.b(keyEvent.getMetaState());
    }
}
