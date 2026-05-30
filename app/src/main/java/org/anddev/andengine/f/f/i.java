package org.anddev.andengine.f.f;

import android.content.Context;

/* loaded from: classes.dex */
public class i extends d {

    /* renamed from: a, reason: collision with root package name */
    private j f644a;

    public i(Context context) {
        super(context);
    }

    public void a(org.anddev.andengine.c.a aVar) {
        setOnTouchListener(aVar);
        this.f644a = new j(aVar);
        a(this.f644a);
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        org.anddev.andengine.c.a aVar;
        aVar = this.f644a.f645a;
        aVar.c().e().a(this, i, i2);
    }

    public void a(int i, int i2) {
        setMeasuredDimension(i, i2);
    }
}
