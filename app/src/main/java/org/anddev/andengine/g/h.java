package org.anddev.andengine.g;

import java.util.ArrayList;

/* loaded from: classes.dex */
public class h<T> extends ArrayList<T> {
    public h() {
    }

    public h(int i) {
        super(i);
    }

    public boolean a(T t, g<T> gVar) {
        boolean remove = remove(t);
        if (remove) {
            gVar.a(t);
        }
        return remove;
    }
}
