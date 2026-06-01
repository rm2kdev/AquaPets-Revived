package android.support.v4.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;

/* loaded from: classes.dex */
final class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new Parcelable.Creator<BackStackState>() { // from class: android.support.v4.app.BackStackState.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BackStackState createFromParcel(Parcel parcel) {
            return new BackStackState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BackStackState[] newArray(int i) {
            return new BackStackState[i];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    final int[] f18a;
    final int b;
    final int c;
    final String d;
    final int e;
    final int f;
    final CharSequence g;
    final int h;
    final CharSequence i;

    public BackStackState(i iVar, b bVar) {
        int i = 0;
        for (c cVar = bVar.b; cVar != null; cVar = cVar.f25a) {
            if (cVar.i != null) {
                i += cVar.i.size();
            }
        }
        this.f18a = new int[i + (bVar.d * 7)];
        if (!bVar.k) {
            throw new IllegalStateException("Not on back stack");
        }
        int i2 = 0;
        for (c cVar2 = bVar.b; cVar2 != null; cVar2 = cVar2.f25a) {
            int i3 = i2 + 1;
            this.f18a[i2] = cVar2.c;
            int i4 = i3 + 1;
            this.f18a[i3] = cVar2.d != null ? cVar2.d.mIndex : -1;
            int i5 = i4 + 1;
            this.f18a[i4] = cVar2.e;
            int i6 = i5 + 1;
            this.f18a[i5] = cVar2.f;
            int i7 = i6 + 1;
            this.f18a[i6] = cVar2.g;
            int i8 = i7 + 1;
            this.f18a[i7] = cVar2.h;
            if (cVar2.i != null) {
                int size = cVar2.i.size();
                int i9 = i8 + 1;
                this.f18a[i8] = size;
                int i10 = 0;
                while (i10 < size) {
                    this.f18a[i9] = cVar2.i.get(i10).mIndex;
                    i10++;
                    i9++;
                }
                i2 = i9;
            } else {
                i2 = i8 + 1;
                this.f18a[i8] = 0;
            }
        }
        this.b = bVar.i;
        this.c = bVar.j;
        this.d = bVar.m;
        this.e = bVar.o;
        this.f = bVar.p;
        this.g = bVar.q;
        this.h = bVar.r;
        this.i = bVar.s;
    }

    public BackStackState(Parcel parcel) {
        this.f18a = parcel.createIntArray();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readString();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.h = parcel.readInt();
        this.i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
    }

    public b a(i iVar) {
        b bVar = new b(iVar);
        int i = 0;
        while (i < this.f18a.length) {
            c cVar = new c();
            int i2 = i + 1;
            cVar.c = this.f18a[i];
            if (android.support.v4.app.i.f28a) {
                Log.v("FragmentManager", "BSE " + bVar + " set base fragment #" + this.f18a[i2]);
            }
            int i3 = i2 + 1;
            int i4 = this.f18a[i2];
            if (i4 >= 0) {
                cVar.d = iVar.f.get(i4);
            } else {
                cVar.d = null;
            }
            int i5 = i3 + 1;
            cVar.e = this.f18a[i3];
            int i6 = i5 + 1;
            cVar.f = this.f18a[i5];
            int i7 = i6 + 1;
            cVar.g = this.f18a[i6];
            int i8 = i7 + 1;
            cVar.h = this.f18a[i7];
            i = i8 + 1;
            int i9 = this.f18a[i8];
            if (i9 > 0) {
                cVar.i = new ArrayList<>(i9);
                int i10 = 0;
                while (i10 < i9) {
                    if (android.support.v4.app.i.f28a) {
                        Log.v("FragmentManager", "BSE " + bVar + " set remove fragment #" + this.f18a[i]);
                    }
                    cVar.i.add(iVar.f.get(this.f18a[i]));
                    i10++;
                    i++;
                }
            }
            bVar.a(cVar);
        }
        bVar.i = this.b;
        bVar.j = this.c;
        bVar.m = this.d;
        bVar.o = this.e;
        bVar.k = true;
        bVar.p = this.f;
        bVar.q = this.g;
        bVar.r = this.h;
        bVar.s = this.i;
        bVar.a(1);
        return bVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f18a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeString(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        TextUtils.writeToParcel(this.g, parcel, 0);
        parcel.writeInt(this.h);
        TextUtils.writeToParcel(this.i, parcel, 0);
    }
}
