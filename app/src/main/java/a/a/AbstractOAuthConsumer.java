package a.a;

import com.bionicpanda.aquapets.game.PlayerData;
import java.io.IOException;
import java.util.Map;
import java.util.Random;
import java.util.SortedSet;

/* loaded from: classes.dex */
public abstract class AbstractOAuthConsumer implements OAuthConsumer {

    /* renamed from: a, reason: collision with root package name */
    private String f3a;
    private String b;
    private String c;
    private a.a.d.c d;
    private a.a.d.e e;
    private a.a.c.a f;
    private a.a.c.a g;
    private boolean h;

    public AbstractOAuthConsumer(String str, String str2) {
        this.f3a = str;
        this.b = str2;
        a(new a.a.d.HmacSha1Signer());
        a(new a.a.d.OAuthAuthorizationHeaderFormatter());
    }

    public void a(a.a.d.c cVar) {
        this.d = cVar;
        cVar.a(this.b);
    }

    public void a(a.a.d.e eVar) {
        this.e = eVar;
    }

    @Override // a.a.OAuthConsumer
    public void a(a.a.c.a aVar) {
        this.f = aVar;
    }

    @Override // a.a.OAuthConsumer
    public a.a.c.b a(a.a.c.b bVar) {
        if (this.f3a == null) {
            throw new a.a.b.c("consumer key not set");
        }
        if (this.b == null) {
            throw new a.a.b.c("consumer secret not set");
        }
        this.g = new a.a.c.a();
        try {
            if (this.f != null) {
                this.g.a((Map<? extends String, ? extends SortedSet<String>>) this.f, false);
            }
            a(bVar, this.g);
            c(bVar, this.g);
            b(bVar, this.g);
            b(this.g);
            this.g.remove("oauth_signature");
            String a2 = this.d.a(bVar, this.g);
            OAuthHelper.b("signature", a2);
            this.e.a(a2, bVar, this.g);
            OAuthHelper.b("Auth header", bVar.a("Authorization"));
            OAuthHelper.b("Request URL", bVar.b());
            return bVar;
        } catch (RuntimeException e) {
            throw new a.a.b.a(e);
        }
    }

    @Override // a.a.OAuthConsumer
    public void a(String str, String str2) {
        this.c = str;
        this.d.b(str2);
    }

    @Override // a.a.OAuthConsumer
    public String a() {
        return this.c;
    }

    @Override // a.a.OAuthConsumer
    public String b() {
        return this.d.c();
    }

    @Override // a.a.OAuthConsumer
    public String c() {
        return this.f3a;
    }

    @Override // a.a.OAuthConsumer
    public String d() {
        return this.b;
    }

    protected void b(a.a.c.a aVar) {
        if (!aVar.containsKey("oauth_consumer_key")) {
            aVar.a("oauth_consumer_key", this.f3a, true);
        }
        if (!aVar.containsKey("oauth_signature_method")) {
            aVar.a("oauth_signature_method", this.d.a(), true);
        }
        if (!aVar.containsKey("oauth_timestamp")) {
            aVar.a("oauth_timestamp", e(), true);
        }
        if (!aVar.containsKey("oauth_nonce")) {
            aVar.a("oauth_nonce", f(), true);
        }
        if (!aVar.containsKey("oauth_version")) {
            aVar.a("oauth_version", "1.0", true);
        }
        if (!aVar.containsKey("oauth_token")) {
            if ((this.c != null && !this.c.equals(PlayerData.csf)) || this.h) {
                aVar.a("oauth_token", this.c, true);
            }
        }
    }

    protected void a(a.a.c.b bVar, a.a.c.a aVar) {
        aVar.a((Map<? extends String, ? extends SortedSet<String>>) OAuthHelper.e(bVar.a("Authorization")), false);
    }

    protected void b(a.a.c.b bVar, a.a.c.a aVar) {
        String c = bVar.c();
        if (c != null && c.startsWith("application/x-www-form-urlencoded")) {
            aVar.a((Map<? extends String, ? extends SortedSet<String>>) OAuthHelper.a(bVar.d()), true);
        }
    }

    protected void c(a.a.c.b bVar, a.a.c.a aVar) {
        String b = bVar.b();
        int indexOf = b.indexOf(63);
        if (indexOf >= 0) {
            aVar.a((Map<? extends String, ? extends SortedSet<String>>) OAuthHelper.c(b.substring(indexOf + 1)), true);
        }
    }

    protected String e() {
        return Long.toString(System.currentTimeMillis() / 1000);
    }

    protected String f() {
        return Long.toString(new Random().nextLong());
    }
}
