package com.flurry.android;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
final class gv {
    private static String p = "FlurryAgent";
    private Map<String, fm> jh = new HashMap();
    private Map<String, Stack<WeakReference<v>>> ji = new HashMap();
    private final ScheduledExecutorService ai = Executors.newSingleThreadScheduledExecutor();

    gv() {
    }

    final synchronized List<v> w(Context context) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<Stack<WeakReference<v>>> it = this.ji.values().iterator();
        while (it.hasNext()) {
            Iterator<WeakReference<v>> it2 = it.next().iterator();
            while (it2.hasNext()) {
                v vVar = it2.next().get();
                if (vVar != null && (context == null || context == vVar.getContext())) {
                    arrayList.add(vVar);
                }
            }
        }
        return arrayList;
    }

    final synchronized void d(v vVar) {
        if (vVar != null) {
            String i = vVar.i();
            Stack<WeakReference<v>> stack = this.ji.get(i);
            if (stack != null) {
                Iterator<WeakReference<v>> it = stack.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    WeakReference<v> next = it.next();
                    if (vVar == next.get()) {
                        if (stack.remove(next)) {
                            String str = "removed banner holder for adSpaceName: " + vVar.i();
                        }
                    }
                }
                if (stack.size() == 0) {
                    this.ji.remove(i);
                }
            }
        }
    }

    final synchronized v O(String str) {
        v vVar;
        if (this.ji.containsKey(str)) {
            Stack<WeakReference<v>> stack = this.ji.get(str);
            vVar = stack.size() > 0 ? stack.peek().get() : null;
        } else {
            vVar = null;
        }
        return vVar;
    }

    final synchronized v a(FlurryAds flurryAds, Context context, ViewGroup viewGroup, String str) {
        v O;
        O = O(str);
        if (O == null || !O.getContext().equals(context)) {
            O = new v(flurryAds, context, str, viewGroup, this.ai);
            Stack<WeakReference<v>> stack = this.ji.get(str);
            if (stack == null) {
                stack = new Stack<>();
                this.ji.put(str, stack);
            }
            stack.push(new WeakReference<>(O));
        }
        return O;
    }

    final synchronized void a(String str, fm fmVar) {
        this.jh.put(str, fmVar);
    }

    final synchronized fm P(String str) {
        return this.jh.remove(str);
    }

    final synchronized void C(String str) {
        this.jh.remove(str);
    }

    final synchronized boolean Q(String str) {
        return this.jh.containsKey(str);
    }
}
