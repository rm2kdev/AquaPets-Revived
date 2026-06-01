package org.anddev.andengine.e.a.a_;

import android.view.MotionEvent;
import org.anddev.andengine.g.b_.f;

/* loaded from: classes.dex */
public abstract class a implements c {

    /* renamed from: a, reason: collision with root package name */
    private d f612a;
    private boolean b;
    private final f<b> c = new f<b>() { // from class: org.anddev.andengine.e.a.a_.a.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.anddev.andengine.g.b_.f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b c() {
            return new b(a.this);
        }
    };

    @Override // org.anddev.andengine.e.a.a_.c
    public void a(d dVar) {
        this.f612a = dVar;
    }

    @Override // org.anddev.andengine.c.b_.a
    public void a_(float f) {
        if (this.b) {
            this.c.a_(f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected boolean a(float f, float f2, int i, int i2, MotionEvent motionEvent) {
        if (this.b) {
            org.anddev.andengine.e.a.a a2 = org.anddev.andengine.e.a.a_.a(f, f2, i, i2, MotionEvent.obtain(motionEvent));
            b bVar = (b) this.c.d();
            bVar.a(a2);
            this.c.b(bVar);
            return true;
        }
        org.anddev.andengine.e.a.a a3 = org.anddev.andengine.e.a.a_.a(f, f2, i, i2, motionEvent);
        boolean a4 = this.f612a.a(a3);
        a3.a();
        return a4;
    }

    @Override // org.anddev.andengine.e.a.a_.c
    public void a(org.anddev.andengine.c.c_.d dVar) {
        this.b = dVar.a();
    }
}
