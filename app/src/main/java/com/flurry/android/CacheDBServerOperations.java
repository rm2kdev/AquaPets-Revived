package com.flurry.android;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.flurry.android.caching.ObjectData;

/* loaded from: classes.dex */
public class CacheDBServerOperations extends CacheDBOperations {
    public CacheDBServerOperations(Context context, String str) {
        this.cD = dw.e(context, str);
        this.TAG = "CacheServerOperationsDB";
        this.cE = "serverDataTable";
    }

    @Override // com.flurry.android.CacheDBOperations
    public ObjectData getObjectById(String str) {
        ObjectData objectData;
        Cursor query = this.cD.getReadableDatabase().query(this.cE, null, null, null, null, null, null);
        if (query.moveToFirst()) {
            int columnIndex = query.getColumnIndex("objectsId");
            int columnIndex2 = query.getColumnIndex("objectsLocalId");
            int columnIndex3 = query.getColumnIndex("collectionName");
            int columnIndex4 = query.getColumnIndex("key");
            int columnIndex5 = query.getColumnIndex("value");
            objectData = null;
            do {
                String string = query.getString(columnIndex);
                Object string2 = query.getString(columnIndex2);
                String string3 = query.getString(columnIndex3);
                String string4 = query.getString(columnIndex4);
                String string5 = query.getString(columnIndex5);
                if (str.equals(string) || str.equals(string2)) {
                    if (objectData == null) {
                        if (TextUtils.isEmpty(string3)) {
                            objectData = new ObjectData(string);
                        } else {
                            objectData = new ObjectData(string, string3);
                        }
                    }
                    objectData.addKeyValue(string4, string5);
                }
            } while (query.moveToNext());
        } else {
            objectData = null;
        }
        query.close();
        return objectData;
    }
}
