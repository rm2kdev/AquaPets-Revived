package com.bionicpanda.aquapets.game;

import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import twitter4j.conf.PropertyConfiguration;

/* loaded from: classes.dex */
public class TankWallCommentStore {

    /* renamed from: a, reason: collision with root package name */
    private static ArrayList<TankWallComment> f283a;

    public TankWallCommentStore() {
        if (f283a == null || f283a.isEmpty()) {
            return;
        }
        f283a.clear();
    }

    public ArrayList<TankWallComment> a() {
        return f283a;
    }

    public static boolean a(String str) {
        boolean z = false;
        if (f283a == null || f283a.size() == 0) {
            f283a = new ArrayList<>();
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String string = jSONObject.getString(PropertyConfiguration.USER);
                    boolean z2 = (string == null || !string.equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.SessionState.d())) ? z : true;
                    TankWallComment comment = new TankWallComment(jSONObject.getString("uuid"), Long.valueOf(jSONObject.getLong(TapjoyConstants.TJC_TIMESTAMP) * 1000), jSONObject.getString(com.bionicpanda.aquapets.servercommunication.ApiRequestTask.JSON_BODY_TAG), jSONObject.getString("commenter"), jSONObject.getString("icon"));
                    if (!f283a.contains(comment)) {
                        f283a.add(comment);
                    }
                    z = z2;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return z;
                }
            }
        } catch (Exception e4) {
            e4.printStackTrace();
            return false;
        }
        return z;
    }

    public void a(TankWallComment comment) {
        if (f283a == null || f283a.size() == 0) {
            f283a = new ArrayList<>();
        }
        f283a.add(comment);
    }

    public void b(TankWallComment comment) {
        if (f283a.contains(comment)) {
            f283a.remove(comment);
        }
    }

    public void b(String str) {
        Iterator<TankWallComment> it = f283a.iterator();
        while (it.hasNext()) {
            TankWallComment next = it.next();
            if (next != null && next.b() != null && !com.bionicpanda.aquapets.utilities.StringUtil.a(next.b()) && next.b().equalsIgnoreCase(str)) {
                it.remove();
            }
        }
    }
}
