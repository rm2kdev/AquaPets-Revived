package com.flurry.android;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
final class x extends cd {
    private static final Map<String, Integer> am;

    x() {
    }

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("b", 12);
        hashMap.put("t", 10);
        hashMap.put("m", 15);
        hashMap.put("c", 14);
        hashMap.put("l", 9);
        hashMap.put("r", 11);
        am = Collections.unmodifiableMap(hashMap);
    }

    @Override // com.flurry.android.cd
    public final int m() {
        return -1;
    }

    @Override // com.flurry.android.cd
    public final ViewGroup.LayoutParams a(Context context, AdSpaceLayout adSpaceLayout) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(b(context, adSpaceLayout), c(context, adSpaceLayout));
        String[] split = adSpaceLayout.getAlignment().toString().split("-");
        if (split.length == 2) {
            Integer f = f(split[0]);
            if (f != null) {
                layoutParams.addRule(f.intValue());
            }
            Integer f2 = f(split[1]);
            if (f2 != null) {
                layoutParams.addRule(f2.intValue());
            }
        }
        return layoutParams;
    }

    private static Integer f(String str) {
        return am.get(str);
    }
}
