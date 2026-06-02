package org.anddev.andengine.f.c.a_;

import java.util.ArrayList;
import org.anddev.andengine.f.c.d;
import org.anddev.andengine.f.c.e_.b;
import org.anddev.andengine.f.c.f;

/* loaded from: classes.dex */
public abstract class c<T extends org.anddev.andengine.f.c.e_.b> extends org.anddev.andengine.f.c.c implements a<T> {
    protected final int g;
    protected final int h;
    protected final ArrayList<T> i;

    public c(int i, int i2, d dVar, f fVar, org.anddev.andengine.f.c.a_.b<T> bVar) {
        super(dVar, fVar, bVar);
        this.i = new ArrayList<>();
        if (!org.anddev.andengine.g.f.a(i) || !org.anddev.andengine.g.f.a(i2)) {
            throw new IllegalArgumentException("pWidth and pHeight must be a power of 2!");
        }
        this.g = i;
        this.h = i2;
    }

    @Override // org.anddev.andengine.f.c.a
    public int a() {
        return this.g;
    }

    @Override // org.anddev.andengine.f.c.a
    public int b() {
        return this.h;
    }

    @Override // org.anddev.andengine.f.c.c
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public org.anddev.andengine.f.c.a_.b<T> f() {
        return (org.anddev.andengine.f.c.a_.b) super.f();
    }

    @Override // org.anddev.andengine.f.c.a_.a
    public void a(T t, int i, int i2) {
        b(t, i, i2);
        t.a(i);
        t.b(i2);
        this.i.add(t);
        this.e = true;
    }

    @Override // org.anddev.andengine.f.c.a_.a
    public void g() {
        this.i.clear();
        this.e = true;
    }

    public int packedSourceCount() {
        return this.i.size();
    }

    public void clearPackedSources() {
        this.i.clear();
        this.e = true;
    }

    private void b(T t, int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("Illegal negative pTexturePositionX supplied: '" + i + "'");
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("Illegal negative pTexturePositionY supplied: '" + i2 + "'");
        }
        if (t.a() + i > a() || t.b() + i2 > b()) {
            throw new IllegalArgumentException("Supplied pTextureAtlasSource must not exceed bounds of Texture.");
        }
    }
}
