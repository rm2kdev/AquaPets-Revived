package com.tinidream.ngage;

import org.json.JSONObject;

/* loaded from: classes.dex */
final class h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f563a;

    h(g gVar) {
        this.f563a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            new JSONObject(this.f563a.a("resetdevice", this.f563a.a())).getJSONObject("result");
            System.exit(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
