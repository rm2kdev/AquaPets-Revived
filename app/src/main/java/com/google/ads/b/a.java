package com.google.ads.b;

import com.google.ads.bk;
import com.google.ads.bm;
import com.google.ads.util.AdUtil;

/* loaded from: classes.dex */
public class a extends d {
    private volatile boolean b;
    private boolean c;
    private int d;
    private int e;
    private final s f;

    public a(bm bmVar) {
        super(bmVar, null);
        this.b = true;
        this.c = true;
        this.d = 0;
        this.e = 0;
        if (AdUtil.f480a < bmVar.d.a().b.a().c.a().intValue()) {
            com.google.ads.util.g.a("Disabling hardware acceleration for an activation overlay.");
            g();
        }
        this.f = s.a(bmVar.b.a(), e.c, true, true);
        setWebViewClient(this.f);
    }

    public void a(boolean z) {
        if (!z) {
            bk.a().c.a().post(new Runnable() { // from class: com.google.ads.b.a.1
                @Override // java.lang.Runnable
                public void run() {
                    a.this.f419a.j.a().removeView(this);
                }
            });
        }
        this.b = z;
    }

    public void b(boolean z) {
        this.c = z;
    }

    public boolean a() {
        return this.b;
    }

    public boolean b() {
        return this.c;
    }

    public int c() {
        return this.e;
    }

    public void a(int i) {
        this.e = i;
    }

    public int d() {
        return this.d;
    }

    public void b(int i) {
        this.d = i;
    }

    public s e() {
        return this.f;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        return false;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        return false;
    }
}
