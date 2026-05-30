package org.anddev.andengine.a;

import java.util.ArrayList;
import org.anddev.andengine.a.b;

/* loaded from: classes.dex */
public abstract class a<T extends b> {

    /* renamed from: a, reason: collision with root package name */
    protected final ArrayList<T> f588a = new ArrayList<>();
    protected float b = 1.0f;

    public void a() {
        ArrayList<T> arrayList = this.f588a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            T t = arrayList.get(size);
            t.a();
            t.b();
        }
    }
}
