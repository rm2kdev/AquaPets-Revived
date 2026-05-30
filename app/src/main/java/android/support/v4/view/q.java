package android.support.v4.view;

import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    static final w f45a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 16 || Build.VERSION.CODENAME.equals("JellyBean")) {
            f45a = new v();
            return;
        }
        if (i >= 14) {
            f45a = new u();
            return;
        }
        if (i >= 11) {
            f45a = new t();
        } else if (i >= 9) {
            f45a = new s();
        } else {
            f45a = new r();
        }
    }

    public static boolean a(View view, int i) {
        return f45a.a(view, i);
    }

    public static int a(View view) {
        return f45a.a(view);
    }

    public static void b(View view) {
        f45a.b(view);
    }
}
