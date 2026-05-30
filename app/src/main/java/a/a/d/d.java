package a.a.d;

import com.bionicpanda.aquapets.game.PlayerData;
import java.net.URI;
import java.util.Iterator;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private a.a.c.b f13a;
    private a.a.c.a b;

    public d(a.a.c.b bVar, a.a.c.a aVar) {
        this.f13a = bVar;
        this.b = aVar;
    }

    public String a() {
        try {
            return this.f13a.a() + '&' + a.a.c.a(b()) + '&' + a.a.c.a(c());
        } catch (Exception e) {
            throw new a.a.b.d(e);
        }
    }

    public String b() {
        int lastIndexOf;
        URI uri = new URI(this.f13a.b());
        String lowerCase = uri.getScheme().toLowerCase();
        String lowerCase2 = uri.getAuthority().toLowerCase();
        if (((lowerCase.equals("http") && uri.getPort() == 80) || (lowerCase.equals("https") && uri.getPort() == 443)) && (lastIndexOf = lowerCase2.lastIndexOf(":")) >= 0) {
            lowerCase2 = lowerCase2.substring(0, lastIndexOf);
        }
        String rawPath = uri.getRawPath();
        if (rawPath == null || rawPath.length() <= 0) {
            rawPath = "/";
        }
        return lowerCase + "://" + lowerCase2 + rawPath;
    }

    public String c() {
        if (this.b == null) {
            return PlayerData.csf;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = this.b.keySet().iterator();
        int i = 0;
        while (true) {
            int i2 = i;
            if (it.hasNext()) {
                String next = it.next();
                if (!"oauth_signature".equals(next) && !"realm".equals(next)) {
                    if (i2 > 0) {
                        sb.append("&");
                    }
                    sb.append(this.b.c(next));
                }
                i = i2 + 1;
            } else {
                return sb.toString();
            }
        }
    }
}
