package com.google.ads.b;

import android.os.Bundle;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    private final String f434a;
    private HashMap<String, String> b;

    public n(Bundle bundle) {
        this.f434a = bundle.getString("action");
        this.b = a(bundle.getSerializable("params"));
    }

    public n(String str) {
        this.f434a = str;
    }

    public n(String str, HashMap<String, String> hashMap) {
        this(str);
        this.b = hashMap;
    }

    private HashMap<String, String> a(Serializable serializable) {
        if (serializable instanceof HashMap) {
            return (HashMap) serializable;
        }
        return null;
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("action", this.f434a);
        bundle.putSerializable("params", this.b);
        return bundle;
    }

    public String b() {
        return this.f434a;
    }

    public HashMap<String, String> c() {
        return this.b;
    }
}
