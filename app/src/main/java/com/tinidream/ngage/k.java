package com.tinidream.ngage;

import org.json.JSONObject;

/* loaded from: classes.dex */
final class k implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f566a;
    private final /* synthetic */ int b;
    private final /* synthetic */ int c;

    k(g gVar, int i, int i2) {
        this.f566a = gVar;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (new JSONObject(this.f566a.a("claimreward", String.valueOf(this.f566a.a()) + "/reward_id/" + this.b + "/auth_hash/" + g.a(String.valueOf(this.f566a.f562a.i) + this.f566a.f562a.h + this.b + "enGageToNum1"))).getJSONObject("result").getInt(com.bionicpanda.aquapets.servercommunication.i.JSON_OLD_SUCCESS_TAG) == 1) {
                this.f566a.p[this.c].h = 1;
                Engagement engagement = this.f566a.f562a.o;
                this.f566a.f562a.o.getClass();
                engagement.aa = 3;
                this.f566a.f562a.o.a(this.f566a.f562a.o.F, "Claim successful.\n\n Return to the app to receive your reward.");
                Engagement engagement2 = this.f566a.f562a.o;
                this.f566a.f562a.o.getClass();
                engagement2.a(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
