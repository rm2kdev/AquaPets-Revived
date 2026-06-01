package org.anddev.andengine.c.c_.a_;

import android.view.View;
import org.anddev.andengine.f.f.i;

/* loaded from: classes.dex */
public class c extends a {

    /* renamed from: a, reason: collision with root package name */
    private final float f598a;

    public c(float f, float f2) {
        this.f598a = f / f2;
    }

    @Override // org.anddev.andengine.c.c_.a_.b
    public void a(i iVar, int i, int i2) {
        a.a(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        float f = this.f598a;
        if (size / size2 < f) {
            size2 = Math.round(size / f);
        } else {
            size = Math.round(size2 * f);
        }
        iVar.a(size, size2);
    }
}
