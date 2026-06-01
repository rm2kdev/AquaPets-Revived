package a.a.d;

import a.a.c.a;
import a.a.c.b;

import java.io.Serializable;
import org.apache.commons.codec.binary.Base64;

/* loaded from: classes.dex */
public abstract class c implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private transient Base64 f12a = new Base64();
    private String b;
    private String c;

    public abstract String a();

    public abstract String a(b bVar, a aVar);

    public String b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public void a(String str) {
        this.b = str;
    }

    public void b(String str) {
        this.c = str;
    }

    protected String a(byte[] bArr) {
        return new String(this.f12a.encode(bArr));
    }
}
