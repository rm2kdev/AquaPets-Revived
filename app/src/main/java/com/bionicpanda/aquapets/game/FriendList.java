package com.bionicpanda.aquapets.game;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class FriendList {

    /* renamed from: a, reason: collision with root package name */
    private static ArrayList<FriendProfile> f261a = new ArrayList<>();
    private static long b;

    public static ArrayList<FriendProfile> a() {
        return f261a;
    }

    public static int b() {
        return f261a.size();
    }

    public static void a(String str) {
        a(System.currentTimeMillis());
        try {
            JSONArray jSONArray = new JSONArray(str);
            f261a = new ArrayList<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                FriendProfile friendProfileVar = new FriendProfile();
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject.has("username")) {
                    friendProfileVar.a(jSONObject.getString("username"));
                }
                if (jSONObject.has("level")) {
                    friendProfileVar.b(jSONObject.getString("level"));
                }
                if (jSONObject.has("icon")) {
                    friendProfileVar.c(jSONObject.getString("icon"));
                }
                if (jSONObject.has("tank_changed_at")) {
                    friendProfileVar.a(Long.valueOf(jSONObject.getLong("tank_changed_at") * 1000));
                }
                if (jSONObject.has("muted")) {
                    friendProfileVar.a(jSONObject.getBoolean("muted"));
                }
                if (jSONObject.has("friends_count")) {
                    friendProfileVar.e(jSONObject.getString("friends_count"));
                }
                if (jSONObject.has("fbID")) {
                    friendProfileVar.d(jSONObject.getString("fbID"));
                }
                com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Adding Friend: %s", friendProfileVar));
                com.bionicpanda.aquapets.utilities.LogUtil.a("ADDING FRIEND " + friendProfileVar.a(), new Object[0]);
                f261a.add(friendProfileVar);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static void a(FriendProfile friendProfileVar) {
        f261a.add(friendProfileVar);
    }

    public static boolean b(String str) {
        Iterator<FriendProfile> it = f261a.iterator();
        while (it.hasNext()) {
            FriendProfile next = it.next();
            if (next.d() != null && next.d().equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean c(String str) {
        Iterator<FriendProfile> it = f261a.iterator();
        while (it.hasNext()) {
            FriendProfile next = it.next();
            if (next.a() != null && next.a().equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList<FriendProfile> d(String str) {
        ArrayList<FriendProfile> arrayList = new ArrayList<>();
        Iterator<FriendProfile> it = f261a.iterator();
        while (it.hasNext()) {
            FriendProfile next = it.next();
            String a2 = next.a();
            if (!com.bionicpanda.aquapets.utilities.StringUtil.a(a2) && (com.bionicpanda.aquapets.utilities.StringUtil.a(str) || a2.toLowerCase().contains(str.toLowerCase()))) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static long c() {
        return b;
    }

    public static void a(long j) {
        b = j;
    }

    public static void a(String str, boolean z) {
        Iterator<FriendProfile> it = f261a.iterator();
        while (it.hasNext()) {
            FriendProfile next = it.next();
            if (next.a() != null && next.a().equalsIgnoreCase(str)) {
                next.a(z);
            }
        }
    }
}
