package com.flurry.android;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
final class dw {
    private static final dw fF = new dw();
    private final Map<String, av> fG = new HashMap();

    public static av e(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return fF.f(context, str);
    }

    private dw() {
    }

    private synchronized av f(Context context, String str) {
        av avVar;
        avVar = this.fG.get(str);
        if (avVar == null) {
            avVar = new av(context.getApplicationContext(), str);
            this.fG.put(str, avVar);
        }
        return avVar;
    }
}
