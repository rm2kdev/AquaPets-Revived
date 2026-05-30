package com.tinidream.OpenUDID;

import android.content.SharedPreferences;
import android.os.Binder;
import android.os.Parcel;

/* loaded from: classes.dex */
final class c extends Binder {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ OpenUDID_service f557a;

    c(OpenUDID_service openUDID_service) {
        this.f557a = openUDID_service;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        SharedPreferences sharedPreferences = this.f557a.getSharedPreferences("openudid_prefs", 0);
        parcel2.writeInt(parcel.readInt());
        parcel2.writeString(sharedPreferences.getString("openudid", null));
        return true;
    }
}
