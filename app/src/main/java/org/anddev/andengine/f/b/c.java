package org.anddev.andengine.f.b;

import java.util.ArrayList;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList<a> f620a = new ArrayList<>();

    public synchronized void a(a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("pFont must not be null!");
        }
        this.f620a.add(aVar);
    }

    public synchronized void a(GL10 gl10) {
        ArrayList<a> arrayList = this.f620a;
        int size = arrayList.size();
        if (size > 0) {
            for (int i = size - 1; i >= 0; i--) {
                arrayList.get(i).a(gl10);
            }
        }
    }

    public synchronized void a() {
        ArrayList<a> arrayList = this.f620a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).d();
        }
    }
}
