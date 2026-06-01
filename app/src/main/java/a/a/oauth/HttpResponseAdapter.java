package a.a.oauth;

import a.a.c.c;
import java.io.InputStream;
import org.apache.http.HttpResponse;

/** Apache HttpClient response wrapper for Signpost OAuth. */
public class HttpResponseAdapter implements c {
    private HttpResponse response;

    public HttpResponseAdapter(HttpResponse httpResponse) {
        this.response = httpResponse;
    }

    @Override
    public InputStream a() {
        try {
            return this.response.getEntity().getContent();
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int b() {
        return this.response.getStatusLine().getStatusCode();
    }

    @Override
    public String c() {
        return this.response.getStatusLine().getReasonPhrase();
    }

    @Override
    public Object d() {
        return this.response;
    }
}
