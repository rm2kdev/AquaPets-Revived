package com.google.ads;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

/* loaded from: classes.dex */
public abstract class ag implements af {
    protected DisplayMetrics b;
    private au c = null;
    private ByteArrayOutputStream d = null;

    /* renamed from: a, reason: collision with root package name */
    protected MotionEvent f403a = null;

    protected abstract void b(Context context);

    protected abstract void c(Context context);

    protected ag(Context context) {
        this.b = null;
        try {
            this.b = context.getResources().getDisplayMetrics();
        } catch (UnsupportedOperationException e) {
            this.b = new DisplayMetrics();
            this.b.density = 1.0f;
        }
    }

    @Override // com.google.ads.af
    public String a(Context context) {
        return a(context, (String) null, false);
    }

    @Override // com.google.ads.af
    public String a(Context context, String str) {
        return a(context, str, true);
    }

    public void a(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (this.f403a != null) {
                this.f403a.recycle();
            }
            this.f403a = MotionEvent.obtain(motionEvent);
        }
    }

    public void a(int i, int i2, int i3) {
        if (this.f403a != null) {
            this.f403a.recycle();
        }
        this.f403a = MotionEvent.obtain(0L, i3, 1, i * this.b.density, i2 * this.b.density, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
    }

    private String a(Context context, String str, boolean z) {
        try {
            a();
            if (z) {
                c(context);
            } else {
                b(context);
            }
            byte[] b = b();
            if (b.length == 0) {
                return Integer.toString(5);
            }
            return a(b, str);
        } catch (UnsupportedEncodingException e) {
            return Integer.toString(7);
        } catch (IOException e2) {
            return Integer.toString(3);
        } catch (NoSuchAlgorithmException e3) {
            return Integer.toString(7);
        }
    }

    protected void a(int i, long j) {
        this.c.a(i, j);
    }

    protected void a(int i, String str) {
        this.c.a(i, str);
    }

    private void a() {
        this.d = new ByteArrayOutputStream();
        this.c = au.a(this.d);
    }

    private byte[] b() {
        this.c.a();
        return this.d.toByteArray();
    }

    String a(byte[] bArr, String str) {
        byte[] array;
        if (bArr.length > 239) {
            a();
            a(20, 1L);
            bArr = b();
        }
        if (bArr.length < 239) {
            byte[] bArr2 = new byte[239 - bArr.length];
            new SecureRandom().nextBytes(bArr2);
            array = ByteBuffer.allocate(240).put((byte) bArr.length).put(bArr).put(bArr2).array();
        } else {
            array = ByteBuffer.allocate(240).put((byte) bArr.length).put(bArr).array();
        }
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        messageDigest.update(array);
        byte[] array2 = ByteBuffer.allocate(256).put(messageDigest.digest()).put(array).array();
        byte[] bArr3 = new byte[256];
        new q().a(array2, bArr3);
        if (str != null && str.length() > 0) {
            a(str, bArr3);
        }
        return ap.a(bArr3, false);
    }

    void a(String str, byte[] bArr) {
        if (str.length() > 32) {
            str = str.substring(0, 32);
        }
        new aq(str.getBytes("UTF-8")).a(bArr);
    }
}
