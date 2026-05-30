package com.flurry.android;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
final class ca {
    private static ca dX;
    private HashMap<String, bl> dY = new HashMap<>();

    ca() {
    }

    static ca aq() {
        if (dX == null) {
            dX = new ca();
        }
        return dX;
    }

    final void a(bl blVar) {
        try {
            if (blVar.ab().length() != 0) {
                synchronized (this) {
                    if (this.dY.containsKey(blVar.ab())) {
                        this.dY.remove(blVar.ab());
                        if (blVar.ae() != -1) {
                            this.dY.put(blVar.ab(), blVar);
                        }
                    } else {
                        this.dY.put(blVar.ab(), blVar);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    final bl l(String str) {
        bl blVar;
        try {
            synchronized (this) {
                blVar = this.dY.containsKey(str) ? this.dY.get(str) : null;
            }
            return blVar;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    final List<bl> ar() {
        ArrayList arrayList;
        try {
            synchronized (this) {
                arrayList = new ArrayList();
                Iterator<bl> it = this.dY.values().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().aa());
                }
            }
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    final void m(String str) {
        try {
            synchronized (this) {
                if (this.dY.containsKey(str)) {
                    this.dY.remove(str);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    final void as() {
        try {
            synchronized (this) {
                for (bl blVar : ar()) {
                    if (c(blVar.ah())) {
                        String str = "expiring adunit freq cap for idHash: " + blVar.ab() + " adunit exp: " + blVar.ah() + " device epoch" + System.currentTimeMillis();
                        m(blVar.ab());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static boolean c(long j) {
        return j <= System.currentTimeMillis();
    }
}
