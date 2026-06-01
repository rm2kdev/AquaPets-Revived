package a.a.a;

import a.a.c.c;

import java.io.InputStream;
import org.apache.http.HttpResponse;

/* loaded from: classes.dex */
public class d implements c {
    /* renamed from: a, reason: collision with root package name */
    private HttpResponse f6a;

    public d(HttpResponse httpResponse) {
        this.f6a = httpResponse;
    }

    @Override // a.a.c.c
    public InputStream a() {
        return this.f6a.getEntity().getContent();
    }

    @Override // a.a.c.c
    public int b() {
        return this.f6a.getStatusLine().getStatusCode();
    }

    @Override // a.a.c.c
    public String c() {
        return this.f6a.getStatusLine().getReasonPhrase();
    }

    @Override // a.a.c.c
    public Object d() {
        return this.f6a;
    }
}
