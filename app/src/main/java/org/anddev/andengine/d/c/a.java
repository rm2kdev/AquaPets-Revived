package org.anddev.andengine.d.c;

import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class a extends b {

    /* renamed from: a, reason: collision with root package name */
    protected org.anddev.andengine.c.a_.a f604a;

    public a() {
        this(null);
    }

    public a(org.anddev.andengine.c.a_.a aVar) {
        this.f604a = aVar;
    }

    public void a(org.anddev.andengine.c.a_.a aVar) {
        this.f604a = aVar;
    }

    @Override // org.anddev.andengine.d.c.b
    public boolean a(org.anddev.andengine.e.a.a aVar) {
        if (this.f604a == null) {
            return false;
        }
        this.f604a.a(aVar);
        if (super.a(aVar)) {
            return true;
        }
        this.f604a.b(aVar);
        return false;
    }

    @Override // org.anddev.andengine.d.c.b
    protected boolean b(org.anddev.andengine.e.a.a aVar) {
        if (!(this.b instanceof a)) {
            return super.b(aVar);
        }
        this.f604a.b(aVar);
        boolean b = super.b(aVar);
        this.f604a.a(aVar);
        return b;
    }

    @Override // org.anddev.andengine.d.c.b, org.anddev.andengine.d.a
    protected void a_(GL10 gl10, org.anddev.andengine.c.a_.a aVar) {
        if (this.f604a != null) {
            gl10.glMatrixMode(5889);
            this.f604a.d(gl10);
            gl10.glMatrixMode(5888);
            gl10.glPushMatrix();
            gl10.glLoadIdentity();
            super.a_(gl10, aVar);
            gl10.glPopMatrix();
            gl10.glMatrixMode(5889);
        }
    }
}
