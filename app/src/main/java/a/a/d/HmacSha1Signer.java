package a.a.d;

import a.a.OAuthHelper;
import a.a.b.d;
import a.a.c.a;
import a.a.c.b;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public class HmacSha1Signer extends c {
    @Override // a.a.d.c
    public String a() {
        return "HMAC-SHA1";
    }

    @Override // a.a.d.c
    public String a(b bVar, a aVar) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec((b() + '&' + c()).getBytes("UTF-8"), "HmacSHA1");
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(secretKeySpec);
            String a2 = new OAuthSignatureBase(bVar, aVar).a();
            OAuthHelper.b("SBS", a2);
            return a(mac.doFinal(a2.getBytes("UTF-8"))).trim();
        } catch (UnsupportedEncodingException e) {
            throw new d(e);
        } catch (GeneralSecurityException e2) {
            throw new d(e2);
        }
    }
}
