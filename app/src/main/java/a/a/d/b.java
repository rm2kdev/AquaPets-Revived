package a.a.d;

import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public class b extends c {
    @Override // a.a.d.c
    public String a() {
        return "HMAC-SHA1";
    }

    @Override // a.a.d.c
    public String a(a.a.c.b bVar, a.a.c.a aVar) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec((a.a.c.a(b()) + '&' + a.a.c.a(c())).getBytes("UTF-8"), "HmacSHA1");
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(secretKeySpec);
            String a2 = new d(bVar, aVar).a();
            a.a.c.b("SBS", a2);
            return a(mac.doFinal(a2.getBytes("UTF-8"))).trim();
        } catch (UnsupportedEncodingException e) {
            throw new a.a.b.d(e);
        } catch (GeneralSecurityException e2) {
            throw new a.a.b.d(e2);
        }
    }
}
