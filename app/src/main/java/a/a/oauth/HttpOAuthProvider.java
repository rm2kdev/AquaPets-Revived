package a.a.oauth;

import a.a.AbstractOAuthProvider;
import a.a.c.b;
import a.a.c.c;
import java.io.IOException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.DefaultHttpClient;

/** Signpost HTTP OAuth provider using Apache HttpClient. */
public class HttpOAuthProvider extends AbstractOAuthProvider {
    private transient HttpClient httpClient;

    public HttpOAuthProvider(String requestTokenUrl, String accessTokenUrl, String authorizeUrl) {
        super(requestTokenUrl, accessTokenUrl, authorizeUrl);
        this.httpClient = new DefaultHttpClient();
    }

    @Override
    protected b a(String str) {
        return new HttpRequestAdapter(new HttpPost(str));
    }

    @Override
    protected c a(b bVar) {
        try {
            try {
            return new HttpResponseAdapter(this.httpClient.execute((HttpUriRequest) bVar.e()));
        } catch (IOException e) {
            throw new a.a.b.d(e);
        }
        } catch (IOException e) {
            throw new a.a.b.d(e);
        }
    }

    @Override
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
