package com.google.ads;

import android.content.Context;
import android.location.Location;
import android.text.TextUtils;
import com.google.ads.util.AdUtil;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public static final String f466a;
    private static final SimpleDateFormat b = new SimpleDateFormat("yyyyMMdd");
    private static Method c;
    private static Method d;
    private f e = null;
    private Date f = null;
    private Set<String> g = null;
    private Map<String, Object> h = null;
    private final Map<Class<?>, com.google.ads.c.j> i = new HashMap();
    private Location j = null;
    private boolean k = false;
    private boolean l = false;
    private Set<String> m = null;

    static {
        c = null;
        d = null;
        try {
            for (Method method : Class.forName("com.google.analytics.tracking.android.AdMobInfo").getMethods()) {
                if (method.getName().equals("getInstance") && method.getParameterTypes().length == 0) {
                    c = method;
                } else if (method.getName().equals("getJoinIds") && method.getParameterTypes().length == 0) {
                    d = method;
                }
            }
            if (c == null || d == null) {
                c = null;
                d = null;
                com.google.ads.util.g.e("No Google Analytics: Library Incompatible.");
            }
        } catch (ClassNotFoundException e) {
            com.google.ads.util.g.a("No Google Analytics: Library Not Found.");
        } catch (Throwable th) {
            com.google.ads.util.g.a("No Google Analytics: Error Loading Library");
        }
        f466a = AdUtil.b("emulator");
    }

    public d a(Set<String> set) {
        this.g = set;
        return this;
    }

    public d a(com.google.ads.c.j jVar) {
        if (jVar != null) {
            this.i.put(jVar.getClass(), jVar);
        }
        return this;
    }

    public <T> T a(Class<T> cls) {
        return (T) this.i.get(cls);
    }

    public Map<String, Object> a(Context context) {
        String str;
        HashMap hashMap = new HashMap();
        if (this.g != null) {
            hashMap.put("kw", this.g);
        }
        if (this.e != null) {
            hashMap.put("cust_gender", Integer.valueOf(this.e.ordinal()));
        }
        if (this.f != null) {
            hashMap.put("cust_age", b.format(this.f));
        }
        if (this.j != null) {
            hashMap.put("uule", AdUtil.a(this.j));
        }
        if (this.k) {
            hashMap.put("testing", 1);
        }
        if (b(context)) {
            hashMap.put("adtest", "on");
        } else if (!this.l) {
            if (AdUtil.c()) {
                str = "AdRequest.TEST_EMULATOR";
            } else {
                str = "\"" + AdUtil.a(context) + "\"";
            }
            com.google.ads.util.g.c("To get test ads on this device, call adRequest.addTestDevice(" + str + ");");
            this.l = true;
        }
        com.google.ads.c.a.a aVar = (com.google.ads.c.a.a) a(com.google.ads.c.a.a.class);
        com.google.ads.a.b bVar = (com.google.ads.a.b) a(com.google.ads.a.b.class);
        if (bVar != null && bVar.d() != null && !bVar.d().isEmpty()) {
            hashMap.put("extras", bVar.d());
        } else if (aVar != null && aVar.d() != null && !aVar.d().isEmpty()) {
            hashMap.put("extras", aVar.d());
        }
        if (bVar != null) {
            String a2 = bVar.a();
            if (!TextUtils.isEmpty(a2)) {
                hashMap.put("ppid", a2);
            }
        }
        if (this.h != null) {
            hashMap.put("mediation_extras", this.h);
        }
        try {
            if (c != null) {
                Map map = (Map) d.invoke(c.invoke(null, new Object[0]), new Object[0]);
                if (map != null && map.size() > 0) {
                    hashMap.put("analytics_join_id", map);
                }
            }
        } catch (Throwable th) {
            com.google.ads.util.g.c("Internal Analytics Error:", th);
        }
        return hashMap;
    }

    public d a(String str) {
        if (this.m == null) {
            this.m = new HashSet();
        }
        this.m.add(str);
        return this;
    }

    public d b(Set<String> set) {
        this.m = set;
        return this;
    }

    public boolean b(Context context) {
        String a2;
        return (this.m == null || (a2 = AdUtil.a(context)) == null || !this.m.contains(a2)) ? false : true;
    }
}
