package org.anddev.andengine.c.b_.a_;

import java.util.ArrayList;

/* loaded from: classes.dex */
public class a implements org.anddev.andengine.c.b_.a {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList<Runnable> f595a = new ArrayList<>();

    @Override // org.anddev.andengine.c.b_.a
    public synchronized void a_(float f) {
        ArrayList<Runnable> arrayList = this.f595a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).run();
        }
        arrayList.clear();
    }
}
