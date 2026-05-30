package com.b.a.a;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.util.Log;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private c f48a;

    public b(Context context) {
        this.f48a = new c(context);
    }

    public void a(long j) {
        synchronized (this) {
            if (a.f47a) {
                Log.d("MPDbAdapter", "cleanupEvent");
            }
            try {
                try {
                    this.f48a.getWritableDatabase().delete("events", "created_at <= " + j, null);
                } finally {
                    this.f48a.close();
                }
            } catch (SQLiteException e) {
                Log.e("MPDbAdapter", "cleanupEvents", e);
                this.f48a.close();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0095 A[Catch: all -> 0x0099, TryCatch #4 {, blocks: (B:25:0x0029, B:27:0x0030, B:30:0x0037, B:31:0x004e, B:34:0x009c, B:39:0x007f, B:41:0x0086, B:48:0x008e, B:50:0x0095, B:51:0x0098), top: B:3:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String a() {
        /*
            r6 = this;
            r0 = 0
            monitor-enter(r6)
            com.b.a.a.c r1 = r6.f48a     // Catch: android.database.sqlite.SQLiteException -> L75 java.lang.Throwable -> L8b
            android.database.sqlite.SQLiteDatabase r1 = r1.getReadableDatabase()     // Catch: android.database.sqlite.SQLiteException -> L75 java.lang.Throwable -> L8b
            java.lang.String r2 = "SELECT * FROM events ORDER BY created_at ASC"
            r3 = 0
            android.database.Cursor r3 = r1.rawQuery(r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L75 java.lang.Throwable -> L8b
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L9e android.database.sqlite.SQLiteException -> La0
            r1.<init>()     // Catch: java.lang.Throwable -> L9e android.database.sqlite.SQLiteException -> La0
            r2 = r0
        L15:
            boolean r4 = r3.moveToNext()     // Catch: java.lang.Throwable -> L9e android.database.sqlite.SQLiteException -> La3
            if (r4 != 0) goto L50
            int r4 = r1.length()     // Catch: java.lang.Throwable -> L9e android.database.sqlite.SQLiteException -> La3
            if (r4 <= 0) goto La7
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L9e android.database.sqlite.SQLiteException -> La3
            java.lang.String r1 = com.b.a.b.a.a(r1)     // Catch: java.lang.Throwable -> L9e android.database.sqlite.SQLiteException -> La3
        L29:
            com.b.a.a.c r4 = r6.f48a     // Catch: java.lang.Throwable -> L99
            r4.close()     // Catch: java.lang.Throwable -> L99
            if (r3 == 0) goto L33
            r3.close()     // Catch: java.lang.Throwable -> L99
        L33:
            if (r2 == 0) goto L9c
            if (r1 == 0) goto L9c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L99
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> L99
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L99
            java.lang.String r2 = ":"
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> L99
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.Throwable -> L99
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L99
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L99
        L4f:
            return r0
        L50:
            boolean r4 = r3.isLast()     // Catch: java.lang.Throwable -> L9e android.database.sqlite.SQLiteException -> La3
            if (r4 == 0) goto L60
            java.lang.String r4 = "created_at"
            int r4 = r3.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L9e android.database.sqlite.SQLiteException -> La3
            java.lang.String r2 = r3.getString(r4)     // Catch: java.lang.Throwable -> L9e android.database.sqlite.SQLiteException -> La3
        L60:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: org.json.JSONException -> L73 java.lang.Throwable -> L9e android.database.sqlite.SQLiteException -> La3
            java.lang.String r5 = "data"
            int r5 = r3.getColumnIndex(r5)     // Catch: org.json.JSONException -> L73 java.lang.Throwable -> L9e android.database.sqlite.SQLiteException -> La3
            java.lang.String r5 = r3.getString(r5)     // Catch: org.json.JSONException -> L73 java.lang.Throwable -> L9e android.database.sqlite.SQLiteException -> La3
            r4.<init>(r5)     // Catch: org.json.JSONException -> L73 java.lang.Throwable -> L9e android.database.sqlite.SQLiteException -> La3
            r1.put(r4)     // Catch: org.json.JSONException -> L73 java.lang.Throwable -> L9e android.database.sqlite.SQLiteException -> La3
            goto L15
        L73:
            r4 = move-exception
            goto L15
        L75:
            r1 = move-exception
            r2 = r0
            r3 = r0
        L78:
            java.lang.String r4 = "MPDbAdapter"
            java.lang.String r5 = "generateDataString"
            android.util.Log.e(r4, r5, r1)     // Catch: java.lang.Throwable -> L9e
            com.b.a.a.c r1 = r6.f48a     // Catch: java.lang.Throwable -> L99
            r1.close()     // Catch: java.lang.Throwable -> L99
            if (r3 == 0) goto La5
            r3.close()     // Catch: java.lang.Throwable -> L99
            r1 = r0
            goto L33
        L8b:
            r1 = move-exception
            r3 = r0
            r0 = r1
        L8e:
            com.b.a.a.c r1 = r6.f48a     // Catch: java.lang.Throwable -> L99
            r1.close()     // Catch: java.lang.Throwable -> L99
            if (r3 == 0) goto L98
            r3.close()     // Catch: java.lang.Throwable -> L99
        L98:
            throw r0     // Catch: java.lang.Throwable -> L99
        L99:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L99
            throw r0
        L9c:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L99
            goto L4f
        L9e:
            r0 = move-exception
            goto L8e
        La0:
            r1 = move-exception
            r2 = r0
            goto L78
        La3:
            r1 = move-exception
            goto L78
        La5:
            r1 = r0
            goto L33
        La7:
            r1 = r0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.b.a.a.b.a():java.lang.String");
    }
}
