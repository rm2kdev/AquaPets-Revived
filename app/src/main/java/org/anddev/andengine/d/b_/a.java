package org.anddev.andengine.d.b_;

import org.anddev.andengine.d.d.b;

/* loaded from: classes.dex */
public abstract class a extends b {
    public a(float f, float f2, float f3, float f4) {
        super(f, f2, f3, f4, new org.anddev.andengine.f.e.a(35044, true));
        x();
    }

    @Override // org.anddev.andengine.d.d.b, org.anddev.andengine.d.d.c
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public org.anddev.andengine.f.e.a u() {
        return (org.anddev.andengine.f.e.a) this.W;
    }

    @Override // org.anddev.andengine.d.d.c
    protected void t() {
        u().a(this.U, this.V);
    }
}
