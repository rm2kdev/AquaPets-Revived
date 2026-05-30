package com.tinidream.ngage;

import org.json.JSONObject;

/* loaded from: classes.dex */
final class i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f564a;
    private final /* synthetic */ int b;
    private final /* synthetic */ int c;
    private final /* synthetic */ int d;
    private final /* synthetic */ int e;
    private final /* synthetic */ int f;

    i(g gVar, int i, int i2, int i3, int i4, int i5) {
        this.f564a = gVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            new JSONObject(this.f564a.a("tap", String.valueOf(String.valueOf(this.f564a.a()) + "/advertiser_app_id/" + this.b + "/campaign_id/" + this.c) + "/achievement_set_action_id/" + this.d + "/action_type_id/" + this.e + "/id/" + this.f)).getJSONObject("result");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
