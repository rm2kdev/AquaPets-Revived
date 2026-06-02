package org.anddev.andengine.f.c;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class e {
    private static final String TAG = "TextureManager";

    /* renamed from: a, reason: collision with root package name */
    private final HashSet<a> f635a = new HashSet<>();
    private final ArrayList<a> b = new ArrayList<>();
    private final ArrayList<a> c = new ArrayList<>();
    private final ArrayList<a> d = new ArrayList<>();

    public synchronized boolean a(a aVar) {
        boolean z;
        if (this.f635a.contains(aVar)) {
            this.d.remove(aVar);
            z = false;
        } else {
            this.f635a.add(aVar);
            this.c.add(aVar);
            z = true;
        }
        return z;
    }

    public synchronized boolean b(a aVar) {
        boolean z;
        if (this.f635a.contains(aVar)) {
            if (this.b.contains(aVar)) {
                this.d.add(aVar);
            } else if (this.c.remove(aVar)) {
                this.f635a.remove(aVar);
            }
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    public void a(a... aVarArr) {
        for (int length = aVarArr.length - 1; length >= 0; length--) {
            a(aVarArr[length]);
        }
    }

    public synchronized void a() {
        Iterator<a> it = this.f635a.iterator();
        while (it.hasNext()) {
            it.next().a(false);
        }
        this.c.addAll(this.b);
        this.b.clear();
        this.f635a.removeAll(this.d);
        this.d.clear();
    }

    public synchronized void a(GL10 gl10) {
        HashSet<a> hashSet = this.f635a;
        ArrayList<a> arrayList = this.b;
        ArrayList<a> arrayList2 = this.c;
        ArrayList<a> arrayList3 = this.d;
        int size = arrayList.size();
        if (size > 0) {
            for (int i = size - 1; i >= 0; i--) {
                a aVar = arrayList.get(i);
                if (aVar.d()) {
                    try {
                        aVar.e(gl10);
                    } catch (Exception e) {
                        org.anddev.andengine.g.c.a(e);
                    }
                }
            }
        }
        int size2 = arrayList2.size();
        if (size2 > 0) {
            for (int i2 = size2 - 1; i2 >= 0; i2--) {
                a remove = arrayList2.remove(i2);
                if (!remove.c()) {
                    try {
                        remove.c(gl10);
                        if (!remove.c()) {
                            Log.e(TAG, "Texture load finished but not marked loaded; re-queuing");
                            arrayList2.add(remove);
                            continue;
                        }
                        Log.i(TAG, "Texture loaded on GL thread " + remove.a() + "x" + remove.b());
                    } catch (Exception e2) {
                        org.anddev.andengine.g.c.c("Failed loading texture to GPU", e2);
                        arrayList2.add(remove);
                        continue;
                    }
                }
                arrayList.add(remove);
            }
        }
        int size3 = arrayList3.size();
        if (size3 > 0) {
            for (int i3 = size3 - 1; i3 >= 0; i3--) {
                a remove2 = arrayList3.remove(i3);
                if (remove2.c()) {
                    remove2.d(gl10);
                }
                arrayList.remove(remove2);
                hashSet.remove(remove2);
            }
        }
        if (size2 > 0 || size3 > 0) {
            org.anddev.andengine.f.d.b.invalidateBindCaches();
            System.gc();
        }
    }
}
