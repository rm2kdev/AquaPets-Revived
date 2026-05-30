package com.flurry.android;

import android.database.Cursor;
import com.bionicpanda.aquapets.game.PlayerData;

/* loaded from: classes.dex */
abstract class al {
    av cD;
    String cE = PlayerData.csf;

    public abstract void readAll();

    al() {
    }

    public boolean isEmpty() {
        boolean z;
        Cursor query = this.cD.getReadableDatabase().query(this.cE, null, null, null, null, null, null);
        if (query.moveToFirst()) {
            z = false;
        } else {
            z = true;
        }
        query.close();
        return z;
    }

    public void clearTable() {
        this.cD.getWritableDatabase().delete(this.cE, null, null);
        readAll();
    }

    public int size() {
        Cursor query = this.cD.getWritableDatabase().query(this.cE, null, null, null, null, null, "objectsId ASC, julianday(timestamp)");
        int count = query.getCount();
        query.close();
        return count;
    }

    public boolean contains(String str) {
        boolean z;
        Cursor query = this.cD.getReadableDatabase().query(this.cE, null, "objectsId='" + str + "'", null, null, null, "objectsId ASC, julianday(timestamp)");
        if (!query.moveToFirst()) {
            z = false;
        } else {
            z = true;
        }
        query.close();
        return z;
    }
}
