package android.support.v4.b;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
class b<T> implements Parcelable.Creator<T> {

    /* renamed from: a, reason: collision with root package name */
    final c<T> f33a;

    public b(c<T> cVar) {
        this.f33a = cVar;
    }

    @Override // android.os.Parcelable.Creator
    public T createFromParcel(Parcel parcel) {
        return this.f33a.a(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public T[] newArray(int i) {
        return this.f33a.a(i);
    }
}
