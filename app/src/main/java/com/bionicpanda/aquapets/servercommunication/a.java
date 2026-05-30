package com.bionicpanda.aquapets.servercommunication;

import android.content.Context;
import com.facebook.widget.PlacePickerFragment;
import twitter4j.internal.http.HttpResponseCode;

/* loaded from: classes.dex */
public abstract class a implements Comparable<a> {
    protected static b c;

    /* renamed from: a, reason: collision with root package name */
    public String f331a;
    public int b;
    public int d;
    private boolean e;

    public abstract void a(Context context);

    public abstract void b(Context context);

    public abstract String toString();

    public void a(b bVar) {
        com.bionicpanda.aquapets.utilities.c.c(bVar + " event manager set " + c);
        c = bVar;
    }

    public boolean a() {
        return this.e;
    }

    protected void a(boolean z) {
        this.e = z;
    }

    public static a a(String str) {
        String[] split = str.split("\\|");
        int parseInt = Integer.parseInt(split[0]);
        switch (parseInt) {
            case 100:
                k kVar = new k(false);
                kVar.a(split);
                return kVar;
            case HttpResponseCode.BAD_REQUEST /* 400 */:
            case HttpResponseCode.UNAUTHORIZED /* 401 */:
                c cVar = new c();
                cVar.a(split);
                return cVar;
            case HttpResponseCode.INTERNAL_SERVER_ERROR /* 500 */:
                return new f();
            case 600:
                d dVar = new d();
                dVar.a(split);
                return dVar;
            case 700:
                e eVar = new e();
                eVar.a(split);
                return eVar;
            case PlacePickerFragment.DEFAULT_RADIUS_IN_METERS /* 1000 */:
                h hVar = new h();
                hVar.a(split);
                return hVar;
            default:
                com.bionicpanda.aquapets.utilities.c.a("WARNING: Could not find event of type " + parseInt, new Object[0]);
                return null;
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(a aVar) {
        if (this.d < aVar.d) {
            return -1;
        }
        if (this.d > aVar.d) {
            return 1;
        }
        return 0;
    }
}
