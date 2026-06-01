package android.support.v4.app;

import android.os.Bundle;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
class m extends k {

    /* renamed from: a, reason: collision with root package name */
    static boolean f31a = false;
    final android.support.v4.c.c<n> b = new android.support.v4.c.c<>();
    final android.support.v4.c.c<n> c = new android.support.v4.c.c<>();
    FragmentActivity d;
    boolean e;
    boolean f;
    boolean g;

    m(FragmentActivity fragmentActivity, boolean z) {
        this.d = fragmentActivity;
        this.e = z;
    }

    void a(FragmentActivity fragmentActivity) {
        this.d = fragmentActivity;
    }

    private n b(int i, Bundle bundle, l<Object> lVar) {
        n nVar = new n(this, i, bundle, lVar);
        nVar.d = lVar.onCreateLoader(i, bundle);
        return nVar;
    }

    private n c(int i, Bundle bundle, l<Object> lVar) {
        try {
            this.g = true;
            n b = b(i, bundle, lVar);
            a(b);
            return b;
        } finally {
            this.g = false;
        }
    }

    void a(n nVar) {
        this.b.b(nVar.f32a, nVar);
        if (this.e) {
            nVar.a();
        }
    }

    @Override // android.support.v4.app.k
    public <D> android.support.v4.a.a<D> a(int i, Bundle bundle, l<D> lVar) {
        if (this.g) {
            throw new IllegalStateException("Called while creating a loader");
        }
        n a2 = this.b.a(i);
        if (f31a) {
            Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle);
        }
        if (a2 == null) {
            a2 = c(i, bundle, (l) lVar);
            if (f31a) {
                Log.v("LoaderManager", "  Created new loader " + a2);
            }
        } else {
            if (f31a) {
                Log.v("LoaderManager", "  Re-using existing loader " + a2);
            }
            a2.c = (l) lVar;
        }
        if (a2.e && this.e) {
            a2.b(a2.d, a2.g);
        }
        return (android.support.v4.a.a<D>) a2.d;
    }

    void b() {
        if (f31a) {
            Log.v("LoaderManager", "Starting in " + this);
        }
        if (this.e) {
            RuntimeException runtimeException = new RuntimeException("here");
            runtimeException.fillInStackTrace();
            Log.w("LoaderManager", "Called doStart when already started: " + this, runtimeException);
        } else {
            this.e = true;
            for (int a2 = this.b.a() - 1; a2 >= 0; a2--) {
                this.b.f(a2).a();
            }
        }
    }

    void c() {
        if (f31a) {
            Log.v("LoaderManager", "Stopping in " + this);
        }
        if (!this.e) {
            RuntimeException runtimeException = new RuntimeException("here");
            runtimeException.fillInStackTrace();
            Log.w("LoaderManager", "Called doStop when not started: " + this, runtimeException);
        } else {
            for (int a2 = this.b.a() - 1; a2 >= 0; a2--) {
                this.b.f(a2).e();
            }
            this.e = false;
        }
    }

    void d() {
        if (f31a) {
            Log.v("LoaderManager", "Retaining in " + this);
        }
        if (!this.e) {
            RuntimeException runtimeException = new RuntimeException("here");
            runtimeException.fillInStackTrace();
            Log.w("LoaderManager", "Called doRetain when not started: " + this, runtimeException);
        } else {
            this.f = true;
            this.e = false;
            for (int a2 = this.b.a() - 1; a2 >= 0; a2--) {
                this.b.f(a2).b();
            }
        }
    }

    void e() {
        if (this.f) {
            if (f31a) {
                Log.v("LoaderManager", "Finished Retaining in " + this);
            }
            this.f = false;
            for (int a2 = this.b.a() - 1; a2 >= 0; a2--) {
                this.b.f(a2).c();
            }
        }
    }

    void f() {
        for (int a2 = this.b.a() - 1; a2 >= 0; a2--) {
            this.b.f(a2).k = true;
        }
    }

    void g() {
        for (int a2 = this.b.a() - 1; a2 >= 0; a2--) {
            this.b.f(a2).d();
        }
    }

    void h() {
        if (!this.f) {
            if (f31a) {
                Log.v("LoaderManager", "Destroying Active in " + this);
            }
            for (int a2 = this.b.a() - 1; a2 >= 0; a2--) {
                this.b.f(a2).f();
            }
        }
        if (f31a) {
            Log.v("LoaderManager", "Destroying Inactive in " + this);
        }
        for (int a3 = this.c.a() - 1; a3 >= 0; a3--) {
            this.c.f(a3).f();
        }
        this.c.b();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        android.support.v4.c.a.a(this.d, sb);
        sb.append("}}");
        return sb.toString();
    }

    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (this.b.a() > 0) {
            printWriter.print(str);
            printWriter.println("Active Loaders:");
            String str2 = str + "    ";
            for (int i = 0; i < this.b.a(); i++) {
                n f = this.b.f(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(this.b.e(i));
                printWriter.print(": ");
                printWriter.println(f.toString());
                f.a(str2, fileDescriptor, printWriter, strArr);
            }
        }
        if (this.c.a() > 0) {
            printWriter.print(str);
            printWriter.println("Inactive Loaders:");
            String str3 = str + "    ";
            for (int i2 = 0; i2 < this.c.a(); i2++) {
                n f2 = this.c.f(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(this.c.e(i2));
                printWriter.print(": ");
                printWriter.println(f2.toString());
                f2.a(str3, fileDescriptor, printWriter, strArr);
            }
        }
    }

    @Override // android.support.v4.app.k
    public boolean a() {
        int a2 = this.b.a();
        boolean z = false;
        for (int i = 0; i < a2; i++) {
            n f = this.b.f(i);
            z |= f.h && !f.f;
        }
        return z;
    }
}
