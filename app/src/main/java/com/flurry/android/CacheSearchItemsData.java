package com.flurry.android;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class CacheSearchItemsData extends al {
    private static String TAG = "CacheSearchData";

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

    public CacheSearchItemsData(Context context, String str) {
        this.cD = dw.e(context, str);
        this.cE = "searchItemsTable";
    }

    public void addItem(String str, String str2, long j) {
        Log.d(TAG, "--- Insert in mytable: ---");
        SQLiteDatabase writableDatabase = this.cD.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("objectsId", str);
        contentValues.put("objectsLocalId", str2);
        contentValues.put(TapjoyConstants.TJC_TIMESTAMP, Long.valueOf(j));
        Log.d(TAG, "row inserted, ID = " + writableDatabase.insert(this.cE, null, contentValues));
    }

    public ArrayList<String> getItemsById(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        Cursor query = this.cD.getReadableDatabase().query(this.cE, null, "objectsId='" + str + "'", null, null, null, null);
        if (query.moveToFirst()) {
            int columnIndex = query.getColumnIndex("objectsLocalId");
            do {
                arrayList.add(query.getString(columnIndex));
            } while (query.moveToNext());
        }
        query.close();
        return arrayList;
    }

    @Override // com.flurry.android.al
    public void readAll() {
        Cursor query = this.cD.getReadableDatabase().query(this.cE, null, null, null, null, null, null);
        if (query.moveToFirst()) {
            int columnIndex = query.getColumnIndex("objectsId");
            int columnIndex2 = query.getColumnIndex("objectsLocalId");
            int columnIndex3 = query.getColumnIndex(TapjoyConstants.TJC_TIMESTAMP);
            do {
                Log.w(TAG, "id = " + query.getString(columnIndex) + ", objects_id = " + query.getString(columnIndex2) + ", timestamp = " + query.getLong(columnIndex3));
            } while (query.moveToNext());
        } else {
            Log.w(TAG, "TABLE IS EMPTY");
        }
        query.close();
    }

    public void removeItemsById(String str) {
        this.cD.getWritableDatabase().delete(this.cE, "objectsId='" + str + "'", null);
    }
}
