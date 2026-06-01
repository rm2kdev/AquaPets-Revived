package com.bionicpanda.aquapets.game;

import com.bionicpanda.aquapets.utilities.PlatformUtil;

import android.content.ContentResolver;
import android.content.Intent;
import android.database.Cursor;
import android.provider.ContactsContract;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class InviteContactDirectory {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f311a;
    public static boolean b;
    private static ArrayList<InviteContact> c = new ArrayList<>();
    private static ArrayList<InviteContact> d = new ArrayList<>();

    public static ArrayList<InviteContact> a(boolean z) {
        return z ? d : c;
    }

    public static ArrayList<String> a(JSONArray jSONArray, boolean z) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (!b) {
            try {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    String string = jSONObject.getString("id");
                    d.add(new InviteContact(string, jSONObject.getString(TapjoyConstants.TJC_EVENT_IAP_NAME), null, null, true));
                    if (jSONObject.has("installed")) {
                        arrayList.add(string);
                    }
                }
                if (!z) {
                    b = true;
                }
            } catch (org.json.JSONException e) {
                throw new RuntimeException(e);
            }
        }
        return arrayList;
    }

    public static void a(ContentResolver contentResolver, boolean z) {
        String str;
        if (!f311a) {
            Cursor query = contentResolver.query(new Intent("android.intent.action.PICK", ContactsContract.Contacts.CONTENT_URI).getData(), PlatformUtil.IS_HONEYCOMB_OR_NEWER ? new String[]{"_id", "display_name", "has_phone_number", "last_time_contacted"} : new String[]{"_id", "display_name", "last_time_contacted"}, null, null, "last_time_contacted DESC LIMIT 300");
            while (query.moveToNext()) {
                String string = query.getString(query.getColumnIndexOrThrow("_id"));
                String string2 = query.getString(query.getColumnIndexOrThrow("display_name"));
                if (!z || Integer.parseInt(query.getString(query.getColumnIndexOrThrow("has_phone_number"))) <= 0) {
                    str = null;
                } else {
                    Cursor query2 = contentResolver.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, "contact_id = ?", new String[]{string}, null);
                    String str2 = null;
                    while (query2.moveToNext()) {
                        str2 = query2.getString(query2.getColumnIndexOrThrow("data1"));
                    }
                    query2.close();
                    str = str2;
                }
                Cursor query3 = contentResolver.query(ContactsContract.CommonDataKinds.Email.CONTENT_URI, null, "contact_id = ?", new String[]{string}, null);
                String str3 = null;
                while (query3.moveToNext()) {
                    str3 = query3.getString(query3.getColumnIndex("data1"));
                }
                query3.close();
                if (!com.bionicpanda.aquapets.utilities.StringUtil.a(str) || !com.bionicpanda.aquapets.utilities.StringUtil.a(str3)) {
                    c.add(new InviteContact(string, string2, str, str3, false));
                }
            }
        }
        f311a = true;
    }

    public static ArrayList<InviteContact> a(String str, boolean z) {
        ArrayList<InviteContact> arrayList = new ArrayList<>();
        Iterator<InviteContact> it = z ? d.iterator() : c.iterator();
        while (it.hasNext()) {
            InviteContact next = it.next();
            if (next.b().toLowerCase().contains(str.toLowerCase())) {
                arrayList.add(next);
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }
}
