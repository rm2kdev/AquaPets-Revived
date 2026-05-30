package com.flurry.android;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* loaded from: classes.dex */
final class av extends SQLiteOpenHelper {
    public av(Context context, String str) {
        super(context, "flurry_cache_DB_pending" + str, (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("create table registeredDirtyObjectsTable (primery_key_id integer primary key autoincrement, timestamp long not null, objectsId text not null, value integer not null );");
        sQLiteDatabase.execSQL("create table pendingDataTable (primery_key_id integer primary key autoincrement, timestamp long not null, objectsId text not null, objectsLocalId text, collectionName text, key text not null, value text );");
        sQLiteDatabase.execSQL("create table serverDataTable (primery_key_id integer primary key autoincrement, timestamp long not null, objectsId text not null, objectsLocalId text, collectionName text, key text not null, value text );");
        sQLiteDatabase.execSQL("create table searchRequestsTable (searchPredicat text, collectionName text,timestamp long not null, objectsId text primary key );");
        sQLiteDatabase.execSQL("create table searchItemsTable (primery_key_id integer primary key autoincrement, objectsId text not null, objectsLocalId text not null, timestamp long not null );");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
