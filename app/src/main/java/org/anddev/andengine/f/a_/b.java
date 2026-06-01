package org.anddev.andengine.f.a_;

import java.util.ArrayList;
import java.util.HashSet;
import javax.microedition.khronos.opengles.GL11;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static final HashSet<a> f617a = new HashSet<>();
    private static final ArrayList<a> b = new ArrayList<>();
    private static final ArrayList<a> c = new ArrayList<>();
    private static final ArrayList<a> d = new ArrayList<>();
    private static b e = null;

    public static b a() {
        return e;
    }

    public static void a(b bVar) {
        e = bVar;
    }

    public synchronized void a(a aVar) {
        if (aVar != null) {
            if (f617a.contains(aVar)) {
                d.remove(aVar);
            } else {
                f617a.add(aVar);
                c.add(aVar);
            }
        }
    }

    public synchronized void b(a aVar) {
        if (aVar != null) {
            if (f617a.contains(aVar)) {
                if (b.contains(aVar)) {
                    d.add(aVar);
                } else if (c.remove(aVar)) {
                    f617a.remove(aVar);
                }
            }
        }
    }

    public synchronized void b() {
        ArrayList<a> arrayList = b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).b(false);
        }
        c.addAll(arrayList);
        arrayList.clear();
    }

    public synchronized void a(GL11 gl11) {
        HashSet<a> hashSet = f617a;
        ArrayList<a> arrayList = b;
        ArrayList<a> arrayList2 = c;
        ArrayList<a> arrayList3 = d;
        int size = arrayList2.size();
        if (size > 0) {
            for (int i = size - 1; i >= 0; i--) {
                a aVar = arrayList2.get(i);
                if (!aVar.c()) {
                    aVar.b(gl11);
                    aVar.d();
                }
                arrayList.add(aVar);
            }
            arrayList2.clear();
        }
        int size2 = arrayList3.size();
        if (size2 > 0) {
            for (int i2 = size2 - 1; i2 >= 0; i2--) {
                a remove = arrayList3.remove(i2);
                if (remove.c()) {
                    remove.c(gl11);
                }
                arrayList.remove(remove);
                hashSet.remove(remove);
            }
        }
    }
}
