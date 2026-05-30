package com.google.ads.util;

import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f496a = new Object();
    private static int b = 0;
    private static HashMap<Class<?>, Integer> c = new HashMap<>();
    private final ArrayList<u<?>> d = new ArrayList<>();
    public final int u;

    public t() {
        synchronized (f496a) {
            int i = b;
            b = i + 1;
            this.u = i;
            Integer num = c.get(getClass());
            if (num == null) {
                c.put(getClass(), 1);
            } else {
                c.put(getClass(), Integer.valueOf(num.intValue() + 1));
            }
        }
        g.d("State created: " + toString());
    }

    protected void finalize() {
        synchronized (f496a) {
            c.put(getClass(), Integer.valueOf(c.get(getClass()).intValue() - 1));
        }
        super.finalize();
    }

    public String toString() {
        return getClass().getSimpleName() + "[" + this.u + "]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(u<?> uVar) {
        this.d.add(uVar);
    }
}
