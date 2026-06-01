package a.a.a;

import a.a.AbstractOAuthProvider;
import a.a.c.b;
import a.a.c.c;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.DefaultHttpClient;

/* loaded from: classes.dex */
public class HttpOAuthProvider extends AbstractOAuthProvider {

    /* renamed from: a, reason: collision with root package name */
    private transient HttpClient f4a;

    public HttpOAuthProvider(String str, String str2, String str3) {
        super(str, str2, str3);
        this.f4a = new DefaultHttpClient();
    }

    @Override // a.a.AbstractOAuthProvider
    protected b a(String str) {
        return new c(new HttpPost(str));
    }

    @Override // a.a.AbstractOAuthProvider
    protected c a(b bVar) {
        return new d(this.f4a.execute((HttpUriRequest) bVar.e()));
    }

    @Override // a.a.AbstractOAuthProvider
    protected void a(b bVar, c cVar) {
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
