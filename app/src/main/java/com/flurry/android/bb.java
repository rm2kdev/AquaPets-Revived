package com.flurry.android;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
final class bb implements ba {
    private final List<ba> dd;

    public bb() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cv());
        this.dd = Collections.unmodifiableList(arrayList);
    }

    @Override // com.flurry.android.ba
    public final ae a(Context context, FlurryAds flurryAds, cw cwVar, AdUnit adUnit) {
        ae aeVar = null;
        Iterator<ba> it = this.dd.iterator();
        while (it.hasNext() && (aeVar = it.next().a(context, flurryAds, cwVar, adUnit)) == null) {
        }
        return aeVar;
    }
}
