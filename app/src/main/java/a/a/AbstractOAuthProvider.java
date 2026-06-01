package a.a;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import twitter4j.internal.http.HttpResponseCode;

/* loaded from: classes.dex */
public abstract class AbstractOAuthProvider implements e {

    /* renamed from: a, reason: collision with root package name */
    private String f7a;
    private String b;
    private String c;
    private a.a.c.a d = new a.a.c.a();
    private Map<String, String> e = new HashMap();
    private boolean f;
    private transient f g;

    protected abstract a.a.c.b a(String str);

    protected abstract a.a.c.c a(a.a.c.b bVar);

    public AbstractOAuthProvider(String str, String str2, String str3) {
        this.f7a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // a.a.e
    public String a(OAuthConsumer dVar, String str) {
        dVar.a(null, null);
        a(dVar, this.f7a, "oauth_callback", str);
        String b = this.d.b("oauth_callback_confirmed");
        this.d.remove("oauth_callback_confirmed");
        this.f = Boolean.TRUE.toString().equals(b);
        return this.f ? OAuthHelper.a(this.c, "oauth_token", dVar.a()) : OAuthHelper.a(this.c, "oauth_token", dVar.a(), "oauth_callback", str);
    }

    public void b(OAuthConsumer dVar, String str) {
        if (dVar.a() == null || dVar.b() == null) {
            throw new a.a.b.c("Authorized request token or token secret not set. Did you retrieve an authorized request token before?");
        }
        if (this.f && str != null) {
            a(dVar, this.b, "oauth_verifier", str);
        } else {
            a(dVar, this.b, new String[0]);
        }
    }

    protected void a(OAuthConsumer dVar, String str, String... strArr) {
        a.a.c.b bVar;
        a.a.c.c cVar;
        a.a.c.c cVar2 = null;
        Map<String, String> a2 = a();
        if (dVar.c() != null) {
            try {
                if (dVar.d() != null) {
                    try {
                        bVar = a(str);
                        try {
                            for (String str2 : a2.keySet()) {
                                bVar.a(str2, a2.get(str2));
                            }
                            if (strArr != null) {
                                a.a.c.a aVar = new a.a.c.a();
                                aVar.a(strArr, true);
                                dVar.a(aVar);
                            }
                            if (this.g != null) {
                                this.g.a(bVar);
                            }
                            dVar.a(bVar);
                            if (this.g != null) {
                                this.g.b(bVar);
                            }
                            cVar = a(bVar);
                            try {
                                int b = cVar.b();
                                if (this.g != null ? this.g.a(bVar, cVar) : false) {
                                    try {
                                        a(bVar, cVar);
                                        return;
                                    } catch (Exception e) {
                                        throw new a.a.b.a(e);
                                    }
                                }
                                if (b >= 300) {
                                    a(b, cVar);
                                }
                                a.a.c.a a3 = OAuthHelper.a(cVar.a());
                                String b2 = a3.b("oauth_token");
                                String b3 = a3.b("oauth_token_secret");
                                a3.remove("oauth_token");
                                a3.remove("oauth_token_secret");
                                a(a3);
                                if (b2 == null || b3 == null) {
                                    throw new a.a.b.c("Request token or token secret not set in server reply. The service provider you use is probably buggy.");
                                }
                                dVar.a(b2, b3);
                                try {
                                    a(bVar, cVar);
                                    return;
                                } catch (Exception e2) {
                                    throw new a.a.b.a(e2);
                                }
                            } catch (a.a.b.c e3) {
                                throw e3;
                            } catch (a.a.b.e e4) {
                                e = e4;
                                cVar2 = bVar;
                                try {
                                    throw e;
                                } catch (Throwable th) {
                                    th = th;
                                    bVar = cVar2;
                                    cVar2 = cVar;
                                    try {
                                        a(bVar, cVar2);
                                        throw th;
                                    } catch (Exception e5) {
                                        throw new a.a.b.a(e5);
                                    }
                                }
                            } catch (Exception e6) {
                                e = e6;
                                throw new a.a.b.a(e);
                            } catch (Throwable th2) {
                                th = th2;
                                cVar2 = cVar;
                                a(bVar, cVar2);
                                throw th;
                            }
                        } catch (a.a.b.c e7) {
                            throw e7;
                        } catch (a.a.b.e e8) {
                            e = e8;
                            cVar = null;
                            cVar2 = bVar;
                        } catch (Exception e9) {
                            e = e9;
                        }
                    } catch (a.a.b.c e10) {
                        throw e10;
                    } catch (a.a.b.e e11) {
                        e = e11;
                        cVar = null;
                    } catch (Exception e12) {
                        e = e12;
                    } catch (Throwable th3) {
                        th = th3;
                        bVar = null;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        throw new a.a.b.c("Consumer key or secret not set");
    }

    protected void a(int i, a.a.c.c cVar) {
        if (cVar == null) {
            return;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(cVar.a()));
        StringBuilder sb = new StringBuilder();
        for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
            sb.append(readLine);
        }
        switch (i) {
            case HttpResponseCode.UNAUTHORIZED /* 401 */:
                throw new a.a.b.e(sb.toString());
            default:
                throw new a.a.b.a("Service provider responded in error: " + i + " (" + cVar.c() + ")", sb.toString());
        }
    }

    protected void a(a.a.c.b bVar, a.a.c.c cVar) {
    }

    public void a(a.a.c.a aVar) {
        this.d = aVar;
    }

    public Map<String, String> a() {
        return this.e;
    }
}
