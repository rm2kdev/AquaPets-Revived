package org.anddev.andengine.f.c.d_.a_;

/* loaded from: classes.dex */
public class a extends org.anddev.andengine.f.a_.a {
    protected final org.anddev.andengine.f.c.d_.a c;
    private boolean d;
    private boolean e;

    public a(org.anddev.andengine.f.c.d_.a aVar, int i, boolean z) {
        super(8, i, z);
        this.c = aVar;
    }

    public void c(boolean z) {
        if (this.e != z) {
            this.e = z;
            g();
        }
    }

    public synchronized void g() {
        org.anddev.andengine.f.c.d_.a aVar = this.c;
        int floatToRawIntBits = Float.floatToRawIntBits(aVar.h());
        int floatToRawIntBits2 = Float.floatToRawIntBits(aVar.i());
        int floatToRawIntBits3 = Float.floatToRawIntBits(aVar.j());
        int floatToRawIntBits4 = Float.floatToRawIntBits(aVar.k());
        int[] iArr = this.f616a;
        if (this.d) {
            if (this.e) {
                iArr[0] = floatToRawIntBits3;
                iArr[1] = floatToRawIntBits4;
                iArr[2] = floatToRawIntBits3;
                iArr[3] = floatToRawIntBits2;
                iArr[4] = floatToRawIntBits;
                iArr[5] = floatToRawIntBits4;
                iArr[6] = floatToRawIntBits;
                iArr[7] = floatToRawIntBits2;
            } else {
                iArr[0] = floatToRawIntBits;
                iArr[1] = floatToRawIntBits4;
                iArr[2] = floatToRawIntBits;
                iArr[3] = floatToRawIntBits2;
                iArr[4] = floatToRawIntBits3;
                iArr[5] = floatToRawIntBits4;
                iArr[6] = floatToRawIntBits3;
                iArr[7] = floatToRawIntBits2;
            }
        } else if (this.e) {
            iArr[0] = floatToRawIntBits3;
            iArr[1] = floatToRawIntBits2;
            iArr[2] = floatToRawIntBits3;
            iArr[3] = floatToRawIntBits4;
            iArr[4] = floatToRawIntBits;
            iArr[5] = floatToRawIntBits2;
            iArr[6] = floatToRawIntBits;
            iArr[7] = floatToRawIntBits4;
        } else {
            iArr[0] = floatToRawIntBits;
            iArr[1] = floatToRawIntBits2;
            iArr[2] = floatToRawIntBits;
            iArr[3] = floatToRawIntBits4;
            iArr[4] = floatToRawIntBits3;
            iArr[5] = floatToRawIntBits2;
            iArr[6] = floatToRawIntBits3;
            iArr[7] = floatToRawIntBits4;
        }
        org.anddev.andengine.f.d.a aVar2 = this.b;
        aVar2.a(0);
        aVar2.a(iArr);
        aVar2.a(0);
        super.d();
    }
}
