package com.flurry.android;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
final class ai implements gj {
    private final List<gj> cc;

    public ai() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dq());
        arrayList.add(new ax());
        arrayList.add(new fi());
        arrayList.add(new g());
        this.cc = Collections.unmodifiableList(arrayList);
    }

    @Override // com.flurry.android.gj
    public final boolean a(Context context, gl glVar) {
        if (context == null || glVar == null) {
            return false;
        }
        boolean z = true;
        Iterator<gj> it = this.cc.iterator();
        while (true) {
            boolean z2 = z;
            if (it.hasNext()) {
                z = !it.next().a(context, glVar) ? false : z2;
            } else {
                return z2;
            }
        }
    }
}
