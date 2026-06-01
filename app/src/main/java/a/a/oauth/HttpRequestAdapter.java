package a.a.oauth;

import a.a.c.b;
import java.io.InputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.client.methods.HttpUriRequest;

/** Apache HttpClient request wrapper for Signpost OAuth. */
public class HttpRequestAdapter implements b {
    private HttpUriRequest request;
    private HttpEntity entity;

    public HttpRequestAdapter(HttpUriRequest httpUriRequest) {
        this.request = httpUriRequest;
        if (httpUriRequest instanceof HttpEntityEnclosingRequest) {
            this.entity = ((HttpEntityEnclosingRequest) httpUriRequest).getEntity();
        }
    }

    @Override
    public String a() {
        return this.request.getRequestLine().getMethod();
    }

    @Override
    public String b() {
        return this.request.getURI().toString();
    }

    @Override
    public String a(String str) {
        Header firstHeader = this.request.getFirstHeader(str);
        if (firstHeader == null) {
            return null;
        }
        return firstHeader.getValue();
    }

    @Override
    public void a(String str, String str2) {
        this.request.setHeader(str, str2);
    }

    @Override
    public String c() {
        Header contentType;
        if (this.entity == null || (contentType = this.entity.getContentType()) == null) {
            return null;
        }
        return contentType.getValue();
    }

    @Override
    public InputStream d() {
        if (this.entity == null) {
            return null;
        }
        try {
            return this.entity.getContent();
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Object e() {
        return this.request;
    }
}
