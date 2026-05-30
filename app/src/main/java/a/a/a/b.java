package a.a.a;

import java.io.IOException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.DefaultHttpClient;

/* loaded from: classes.dex */
public class b extends a.a.b {

    /* renamed from: a, reason: collision with root package name */
    private transient HttpClient f4a;

    public b(String str, String str2, String str3) {
        super(str, str2, str3);
        this.f4a = new DefaultHttpClient();
    }

    @Override // a.a.b
    protected a.a.c.b a(String str) {
        return new c(new HttpPost(str));
    }

    @Override // a.a.b
    protected a.a.c.c a(a.a.c.b bVar) {
        return new d(this.f4a.execute((HttpUriRequest) bVar.e()));
    }

    @Override // a.a.b
    protected void a(a.a.c.b bVar, a.a.c.c cVar) {
        HttpEntity entity;
        if (cVar != null && (entity = ((HttpResponse) cVar.d()).getEntity()) != null) {
            try {
                entity.consumeContent();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
