package com.google.ads.b;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    private final String f440a;

    public u(String str) {
        this.f440a = str;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("debugHeader", this.f440a);
        } catch (JSONException e) {
            com.google.ads.util.g.b("Could not build ReportAdJson from inputs.", e);
        }
        return jSONObject;
    }
}
