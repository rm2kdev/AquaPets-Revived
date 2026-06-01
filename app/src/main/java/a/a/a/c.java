package a.a.a;

import a.a.c.b;

import java.io.InputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.client.methods.HttpUriRequest;

/* loaded from: classes.dex */
public class c implements b {
    /* renamed from: a, reason: collision with root package name */
    private HttpUriRequest f5a;
    private HttpEntity b;

    public c(HttpUriRequest httpUriRequest) {
        this.f5a = httpUriRequest;
        if (httpUriRequest instanceof HttpEntityEnclosingRequest) {
            this.b = ((HttpEntityEnclosingRequest) httpUriRequest).getEntity();
        }
    }

    @Override // a.a.c.b
    public String a() {
        return this.f5a.getRequestLine().getMethod();
    }

    @Override // a.a.c.b
    public String b() {
        return this.f5a.getURI().toString();
    }

    @Override // a.a.c.b
    public String a(String str) {
        Header firstHeader = this.f5a.getFirstHeader(str);
        if (firstHeader == null) {
            return null;
        }
        return firstHeader.getValue();
    }

    @Override // a.a.c.b
    public void a(String str, String str2) {
        this.f5a.setHeader(str, str2);
    }

    @Override // a.a.c.b
    public String c() {
        Header contentType;
        if (this.b == null || (contentType = this.b.getContentType()) == null) {
            return null;
        }
        return contentType.getValue();
    }

    @Override // a.a.c.b
    public InputStream d() {
        if (this.b == null) {
            return null;
        }
        return this.b.getContent();
    }

    @Override // a.a.c.b
    public Object e() {
        return this.f5a;
    }
}
