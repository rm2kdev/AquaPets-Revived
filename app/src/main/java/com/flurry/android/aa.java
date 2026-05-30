package com.flurry.android;

import android.content.Context;
import android.util.Pair;
import com.bionicpanda.aquapets.game.PlayerData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class aa {
    private static String bm = aa.class.getSimpleName();
    private final Map<Pair<String, Integer>, List<AdUnit>> bn = new HashMap();
    private bi bo;

    aa() {
    }

    final void a(Context context, List<AdUnit> list) {
        synchronized (this.bn) {
            int u = fl.u(context);
            String str = "putting " + list.size() + " orientation: " + u;
            for (AdUnit adUnit : list) {
                if (adUnit.getIdHash().length() > 0) {
                    ca.aq().a(new bl(adUnit.getIdHash().toString(), adUnit.getServeTime().longValue(), adUnit.getExpirationTime().longValue(), adUnit.getNewCap().intValue(), adUnit.getPreviousCap().intValue(), adUnit.getPreviousCapType().intValue()));
                }
                Pair<String, Integer> create = Pair.create(adUnit.getAdSpace().toString(), Integer.valueOf(u));
                List<AdUnit> list2 = this.bn.get(create);
                if (list2 == null) {
                    list2 = new ArrayList<>();
                }
                list2.add(adUnit);
                this.bn.put(create, list2);
            }
        }
    }

    final synchronized void a(Context context, String str, String str2) {
        List<AdUnit> list = this.bn.get(Pair.create(str, Integer.valueOf(fl.u(context))));
        if (list != null) {
            Iterator<AdUnit> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().getGroupId().toString().equals(str2)) {
                    it.remove();
                }
            }
        }
        c(context, str, 0);
    }

    final synchronized void a(Context context, String str, int i) {
        Pair<String, Integer> create = Pair.create(str, Integer.valueOf(fl.u(context)));
        List<AdUnit> list = this.bn.get(create);
        if (list != null) {
            if (i <= -1 || i > list.size()) {
                this.bn.put(create, new ArrayList());
            } else if (i > 0) {
                list.subList(0, i).clear();
                this.bn.put(create, list);
            }
        }
        c(context, str, 0);
    }

    final synchronized AdUnit b(Context context, String str) {
        AdUnit adUnit;
        int u = fl.u(context);
        List<AdUnit> list = this.bn.get(Pair.create(str, Integer.valueOf(u)));
        if (a(list)) {
            String str2 = "no valid ad units in cache for current orientation for " + str;
            list = this.bn.get(new Pair(str, Integer.valueOf(u == 1 ? 2 : 1)));
            if (a(list) || !list.get(0).getAdFrames().get(0).getAdSpaceLayout().getFormat().equals(AdCreative.kFormatTakeover)) {
                String str3 = "no valid ad units in cache for other orientation for " + str;
                adUnit = null;
            }
        }
        if (!a(list)) {
            Iterator<AdUnit> it = list.iterator();
            while (it.hasNext()) {
                adUnit = it.next();
                if (fl.g(adUnit.getExpiration().longValue()) && adUnit.getAdFrames().size() > 0) {
                    it.remove();
                    String str4 = "found valid ad unit for " + str;
                    c(context, str, 0);
                    break;
                }
            }
        }
        String str5 = "no valid ad units for " + str;
        c(context, str, 0);
        adUnit = null;
        return adUnit;
    }

    private static boolean a(List<AdUnit> list) {
        return list == null || list.size() == 0 || list.get(0).getAdFrames().size() == 0 || list.get(0).getAdFrames().get(0).getAdSpaceLayout() == null;
    }

    final synchronized List<AdUnit> b(Context context, String str, int i) {
        ArrayList arrayList;
        List<AdUnit> list = this.bn.get(Pair.create(str, Integer.valueOf(fl.u(context))));
        arrayList = new ArrayList();
        if (list != null) {
            Iterator<AdUnit> it = list.iterator();
            while (it.hasNext() && arrayList.size() <= i) {
                AdUnit next = it.next();
                if (fl.g(next.getExpiration().longValue()) && next.getCombinable().intValue() == 1 && next.getAdFrames().size() > 0) {
                    arrayList.add(next);
                    it.remove();
                }
            }
        }
        c(context, str, 0);
        return arrayList;
    }

    final synchronized boolean c(Context context, String str) {
        boolean z;
        List<AdUnit> list = this.bn.get(Pair.create(str, Integer.valueOf(fl.u(context))));
        if (!a(list)) {
            Iterator<AdUnit> it = list.iterator();
            while (it.hasNext()) {
                if (fl.g(it.next().getExpiration().longValue())) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        return z;
    }

    private synchronized void c(Context context, String str, int i) {
        List<AdUnit> list = this.bn.get(Pair.create(str, Integer.valueOf(fl.u(context))));
        FlurryAdSize flurryAdSize = FlurryAdSize.BANNER_BOTTOM;
        if (!a(list)) {
            flurryAdSize = FlurryAdSize.a(list.get(0).getAdFrames().get(0).getAdSpaceLayout());
        }
        if (b(list)) {
            String str2 = "Starting AsyncAdTask from EnsureCacheNotEmpty size: " + (list != null ? Integer.toString(list.size()) : PlayerData.csf) + " wait: " + Integer.toString(0);
            FlurryAds flurryAds = FlurryAds.getInstance();
            flurryAds.getClass();
            this.bo = new bi(flurryAds, context, str, flurryAdSize);
            this.bo.execute(new Void[0]);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0008, code lost:
    
        if (r3.size() < 2) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized boolean b(java.util.List<com.flurry.android.AdUnit> r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            if (r3 == 0) goto La
            int r0 = r3.size()     // Catch: java.lang.Throwable -> L30
            r1 = 2
            if (r0 >= r1) goto L1f
        La:
            com.flurry.android.bi r0 = r2.bo     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L1c
            com.flurry.android.bi r0 = r2.bo     // Catch: java.lang.Throwable -> L30
            android.os.AsyncTask$Status r0 = r0.getStatus()     // Catch: java.lang.Throwable -> L30
            android.os.AsyncTask$Status r1 = android.os.AsyncTask.Status.FINISHED     // Catch: java.lang.Throwable -> L30
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L1f
        L1c:
            r0 = 1
        L1d:
            monitor-exit(r2)
            return r0
        L1f:
            com.flurry.android.bi r0 = r2.bo     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L2e
            com.flurry.android.bi r0 = r2.bo     // Catch: java.lang.Throwable -> L30
            android.os.AsyncTask$Status r0 = r0.getStatus()     // Catch: java.lang.Throwable -> L30
            android.os.AsyncTask$Status r1 = android.os.AsyncTask.Status.FINISHED     // Catch: java.lang.Throwable -> L30
            r0.equals(r1)     // Catch: java.lang.Throwable -> L30
        L2e:
            r0 = 0
            goto L1d
        L30:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.flurry.android.aa.b(java.util.List):boolean");
    }
}
