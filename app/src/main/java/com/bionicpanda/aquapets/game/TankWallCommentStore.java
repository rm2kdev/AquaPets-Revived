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
        boolean z;
        Exception e;
        JSONObject jSONObject;
        boolean z2;
        if (f283a == null || f283a.size() == 0) {
            f283a = new ArrayList<>();
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int i = 0;
            z = false;
            while (ScreenshotCaptureCallback < jSONArray.length()) {
                try {
                    jSONObject = jSONArray.getJSONObject(i);
                    String string = jSONObject.getString(PropertyConfiguration.USER);
                    z2 = (string == null || !string.equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.SessionState.d())) ? z : true;
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    TankWallComment comment = new TankWallComment(jSONObject.getString("uuid"), Long.valueOf(jSONObject.getLong(TapjoyConstants.TJC_TIMESTAMP) * 1000), jSONObject.getString(com.bionicpanda.aquapets.servercommunication.ApiRequestTask.JSON_BODY_TAG), jSONObject.getString("commenter"), jSONObject.getString("icon"));
                    if (!f283a.contains(comment)) {
                        f283a.add(comment);
                    }
                    i++;
                    z = z2;
                } catch (Exception e3) {
                    e = e3;
                    z = z2;
                    e.printStackTrace();
                    return z;
                }
            }
        } catch (Exception e4) {
            z = false;
            e = e4;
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
