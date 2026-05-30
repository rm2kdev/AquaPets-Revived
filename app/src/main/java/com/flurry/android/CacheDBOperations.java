package com.flurry.android;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;
import com.flurry.android.caching.ObjectData;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class CacheDBOperations extends al {
    protected String TAG;

    abstract ObjectData getObjectById(String str);

    @Override // com.flurry.android.al
    public /* bridge */ /* synthetic */ void clearTable() {
        super.clearTable();
    }

    @Override // com.flurry.android.al
    public /* bridge */ /* synthetic */ boolean contains(String str) {
        return super.contains(str);
    }

    @Override // com.flurry.android.al
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.flurry.android.al
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.flurry.android.al
    public void readAll() {
        Cursor query = this.cD.getReadableDatabase().query(this.cE, null, null, null, null, null, "objectsId ASC, julianday(timestamp)");
        if (query.moveToFirst()) {
            int columnIndex = query.getColumnIndex("primery_key_id");
            int columnIndex2 = query.getColumnIndex(TapjoyConstants.TJC_TIMESTAMP);
            int columnIndex3 = query.getColumnIndex("objectsId");
            int columnIndex4 = query.getColumnIndex("objectsLocalId");
            int columnIndex5 = query.getColumnIndex("collectionName");
            int columnIndex6 = query.getColumnIndex("key");
            int columnIndex7 = query.getColumnIndex("value");
            do {
                Log.w(this.TAG, "ID = " + query.getInt(columnIndex) + ", timestamp = " + query.getLong(columnIndex2) + ", id = " + query.getString(columnIndex3) + ", local_id = " + query.getString(columnIndex4) + ", collection_name = " + query.getString(columnIndex5) + ", key = " + query.getString(columnIndex6) + ", value = " + query.getString(columnIndex7));
            } while (query.moveToNext());
        } else {
            Log.w(this.TAG, "TABLE " + this.cE + " IS EMPTY");
        }
        query.close();
    }

    public boolean isUserObject(String str) {
        boolean z;
        Cursor query = this.cD.getReadableDatabase().query(this.cE, null, "objectsId='" + str + "'", null, null, null, "objectsId ASC, julianday(timestamp)");
        if (query.moveToFirst()) {
            int columnIndex = query.getColumnIndex("collectionName");
            do {
                z = TextUtils.isEmpty(query.getString(columnIndex));
            } while (query.moveToNext());
        } else {
            z = false;
        }
        query.close();
        return z;
    }

    public boolean hasKey(String str) {
        boolean z;
        Cursor query = this.cD.getReadableDatabase().query(this.cE, null, "key='" + str + "'", null, null, null, "objectsId ASC, julianday(timestamp)");
        if (!query.moveToFirst()) {
            z = false;
        } else {
            z = true;
        }
        query.close();
        return z;
    }

    public boolean hasKeyValueObject(bm bmVar) {
        boolean z;
        String str = bmVar.dE;
        Cursor query = this.cD.getReadableDatabase().query(this.cE, null, "key='" + bmVar.dC + "'", null, null, null, "objectsId ASC, julianday(timestamp)");
        if (query.moveToFirst()) {
            int columnIndex = query.getColumnIndex("objectsId");
            while (!query.getString(columnIndex).equals(str)) {
                if (!query.moveToNext()) {
                }
            }
            z = true;
            query.close();
            return z;
        }
        z = false;
        query.close();
        return z;
    }

    public void addItem(bm bmVar) {
        Log.d(this.TAG, "--- Insert in " + this.cE + " : ---");
        SQLiteDatabase writableDatabase = this.cD.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        String str = bmVar.dE;
        String str2 = bmVar.dF;
        String str3 = bmVar.dG;
        String str4 = bmVar.dC;
        String str5 = bmVar.dD;
        contentValues.put("objectsId", str);
        contentValues.put(TapjoyConstants.TJC_TIMESTAMP, Long.valueOf(System.currentTimeMillis()));
        contentValues.put("objectsLocalId", str2);
        contentValues.put("collectionName", str3);
        contentValues.put("key", str4);
        contentValues.put("value", str5);
        writableDatabase.insert(this.cE, null, contentValues);
    }

    public String getValueByKey(String str, String str2, String str3) {
        String str4 = null;
        Cursor query = this.cD.getReadableDatabase().query(this.cE, null, "objectsId='" + str2 + "'", null, null, null, "objectsId ASC, julianday(timestamp)");
        if (query.moveToFirst()) {
            int columnIndex = query.getColumnIndex("key");
            int columnIndex2 = query.getColumnIndex("value");
            int columnIndex3 = query.getColumnIndex("collectionName");
            while (true) {
                String string = query.getString(columnIndex3);
                String string2 = query.getString(columnIndex);
                if (!TextUtils.isEmpty(string) && string.equals(str3) && string2.equals(str)) {
                    str4 = query.getString(columnIndex2);
                    break;
                }
                if (TextUtils.isEmpty(string) && TextUtils.isEmpty(str3) && string2.equals(str)) {
                    str4 = query.getString(columnIndex2);
                    break;
                }
                if (!query.moveToNext()) {
                    break;
                }
            }
        }
        query.close();
        return str4;
    }

    public void updateItem(String str, String str2, String str3, String str4) {
        boolean z;
        Log.d(this.TAG, "--- update item in " + this.cE + ": ---");
        Cursor query = this.cD.getReadableDatabase().query(this.cE, null, "objectsId='" + str3 + "'", null, null, null, "objectsId ASC, julianday(timestamp)");
        if (query.moveToFirst()) {
            int columnIndex = query.getColumnIndex("primery_key_id");
            int columnIndex2 = query.getColumnIndex("key");
            do {
                int i = query.getInt(columnIndex);
                if (query.getString(columnIndex2).equals(str)) {
                    SQLiteDatabase writableDatabase = this.cD.getWritableDatabase();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("objectsId", str3);
                    contentValues.put("objectsLocalId", (String) null);
                    contentValues.put(TapjoyConstants.TJC_TIMESTAMP, Long.valueOf(System.currentTimeMillis()));
                    contentValues.put("collectionName", str4);
                    contentValues.put("key", str);
                    contentValues.put("value", str2);
                    writableDatabase.update(this.cE, contentValues, "primery_key_id='" + i + "'", null);
                    z = true;
                    break;
                }
            } while (query.moveToNext());
        }
        z = false;
        if (!z) {
            addItem(new bm(str, str2, str3, null, str4));
        }
        query.close();
    }

    final void e(int i) {
        this.cD.getWritableDatabase().delete(this.cE, "primery_key_id='" + i + "'", null);
    }

    final void c(String str, String str2, String str3) {
        Cursor query = this.cD.getWritableDatabase().query(this.cE, null, "objectsId='" + str3 + "'", null, null, null, "objectsId ASC, julianday(timestamp)");
        if (query.moveToFirst()) {
            int columnIndex = query.getColumnIndex("primery_key_id");
            int columnIndex2 = query.getColumnIndex("key");
            int columnIndex3 = query.getColumnIndex("value");
            while (true) {
                int i = query.getInt(columnIndex);
                String string = query.getString(columnIndex2);
                String string2 = query.getString(columnIndex3);
                if (string.equals(str) && string2.equals(str2)) {
                    e(i);
                    Log.e(this.TAG, "removed as not modified (key, value) = ( " + str + " ; " + str2 + " );");
                    break;
                } else if (!query.moveToNext()) {
                    break;
                }
            }
        }
        query.close();
    }

    public ArrayList<bm> getData() {
        ArrayList<bm> arrayList = new ArrayList<>();
        Cursor query = this.cD.getReadableDatabase().query(this.cE, null, null, null, null, null, "objectsId ASC, julianday(timestamp)");
        if (query.moveToFirst()) {
            int columnIndex = query.getColumnIndex("objectsId");
            int columnIndex2 = query.getColumnIndex("objectsLocalId");
            int columnIndex3 = query.getColumnIndex("collectionName");
            int columnIndex4 = query.getColumnIndex("key");
            int columnIndex5 = query.getColumnIndex("value");
            do {
                arrayList.add(new bm(query.getString(columnIndex4), query.getString(columnIndex5), query.getString(columnIndex), query.getString(columnIndex2), query.getString(columnIndex3)));
            } while (query.moveToNext());
        } else {
            Log.w(this.TAG, "TABLE " + this.cE + " IS EMPTY");
        }
        query.close();
        return arrayList;
    }
}
