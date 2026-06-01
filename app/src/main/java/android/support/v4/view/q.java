package android.support.v4.view;

import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    static final w f45a;

    static {
        int sdk = Build.VERSION.SDK_INT;
        if (sdk >= 16 || Build.VERSION.CODENAME.equals("JellyBean")) {
            f45a = new v();
        } else if (sdk >= 14) {
            f45a = new u();
        } else if (sdk >= 11) {
            f45a = new t();
        } else if (sdk >= 9) {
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
