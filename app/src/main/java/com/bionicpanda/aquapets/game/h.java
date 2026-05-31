package com.bionicpanda.aquapets.game;

import android.graphics.Bitmap;
import java.nio.IntBuffer;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class h extends org.anddev.andengine.d.a {

    /* renamed from: a, reason: collision with root package name */
    private int f288a;
    private int b;
    private int c;
    private int d;
    private boolean e = false;
    private i f;

    @Override // org.anddev.andengine.d.a
    public void a_(GL10 gl10, org.anddev.andengine.c.a.a aVar) {
        if (this.e) {
            try {
                this.f.a(a(this.f288a, this.b, this.c, this.d, gl10));
            } catch (Exception e) {
                this.f.a(e);
            }
            this.e = false;
        }
    }

    @Override // org.anddev.andengine.d.a
    protected void a(float f) {
    }

    public void a(int i, int i2, int i3, int i4, i iVar) {
        this.f288a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.f = iVar;
        this.e = true;
    }

    private static Bitmap a(int i, int i2, int i3, int i4, GL10 gl10) {
        int[] iArr = new int[(i2 + i4) * i3];
        IntBuffer wrap = IntBuffer.wrap(iArr);
        wrap.position(0);
        gl10.glReadPixels(i, 0, i3, i2 + i4, 6408, 5121, wrap);
        int[] iArr2 = new int[i3 * i4];
        for (int i5 = 0; i5 < i4; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                int i7 = iArr[((i2 + i5) * i3) + i6];
                iArr2[(((i4 - i5) - 1) * i3) + i6] = (i7 & (-16711936)) | ((i7 & 255) << 16) | ((16711680 & i7) >> 16);
            }
        }
        try {
            return Bitmap.createBitmap(iArr2, i3, i4, Bitmap.Config.ARGB_8888);
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.b(e);
            return null;
        } catch (OutOfMemoryError e2) {
            return Bitmap.createBitmap(iArr2, i3, i4, Bitmap.Config.RGB_565);
        }
    }
}
