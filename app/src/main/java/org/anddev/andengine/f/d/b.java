package org.anddev.andengine.f.d;

import android.graphics.Bitmap;
import android.os.Build;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import javax.microedition.khronos.opengles.GL10;
import javax.microedition.khronos.opengles.GL11;
import org.anddev.andengine.c.c_.c;
import org.anddev.andengine.f.c.d;

/* loaded from: classes.dex */
public class b {
    private static float A;
    private static float B;
    private static /* synthetic */ int[] C;

    /* renamed from: a, reason: collision with root package name */
    public static boolean f639a;
    public static boolean b;
    public static boolean c;
    private static final boolean d;
    private static final int[] e;
    private static final int[] f;
    private static int g;
    private static int h;
    private static int i;
    private static int j;
    private static int k;
    private static a l;
    private static a m;
    private static boolean n;
    private static boolean o;
    private static boolean p;
    private static boolean q;
    private static boolean r;
    private static boolean s;
    private static boolean t;
    private static boolean u;
    private static boolean v;
    private static boolean w;
    private static float x;
    private static float y;
    private static float z;

    static /* synthetic */ int[] a() {
        int[] iArr = C;
        if (iArr == null) {
            iArr = new int[org.anddev.andengine.f.c.d.valuesCustom().length];
            try {
                iArr[org.anddev.andengine.f.c.d.AI_88.ordinal()] = 8;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[org.anddev.andengine.f.c.d.A_8.ordinal()] = 6;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[org.anddev.andengine.f.c.d.I_8.ordinal()] = 7;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[org.anddev.andengine.f.c.d.RGBA_4444.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[org.anddev.andengine.f.c.d.RGBA_5551.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[org.anddev.andengine.f.c.d.RGBA_8888.ordinal()] = 4;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[org.anddev.andengine.f.c.d.RGB_565.ordinal()] = 5;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[org.anddev.andengine.f.c.d.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError e9) {
            }
            C = iArr;
        }
        return iArr;
    }

    static {
        d = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN;
        e = new int[1];
        f = new int[1];
        g = -1;
        h = -1;
        i = -1;
        j = -1;
        k = -1;
        l = null;
        m = null;
        n = true;
        o = true;
        p = true;
        q = true;
        r = false;
        s = false;
        t = false;
        u = false;
        v = false;
        w = false;
        x = 1.0f;
        y = -1.0f;
        z = -1.0f;
        A = -1.0f;
        B = -1.0f;
        f639a = false;
        b = false;
        c = false;
    }

    /** Clears cached GL pointer/texture binds after atlas reload (Engine.k / GPU re-upload). */
    public static void invalidateBindCaches() {
        g = -1;
        h = -1;
        l = null;
        m = null;
    }

    public static void a(GL10 gl10) {
        g = -1;
        h = -1;
        i = -1;
        j = -1;
        k = -1;
        l = null;
        m = null;
        n(gl10);
        l(gl10);
        p(gl10);
        r(gl10);
        g(gl10);
        i(gl10);
        k(gl10);
        e(gl10);
        c(gl10);
        x = 1.0f;
        y = -1.0f;
        z = -1.0f;
        A = -1.0f;
        B = -1.0f;
        f639a = false;
        b = false;
        c = false;
    }

    public static void a(GL10 gl10, c cVar) {
        String glGetString = gl10.glGetString(7938);
        String glGetString2 = gl10.glGetString(7937);
        String glGetString3 = gl10.glGetString(7939);
        org.anddev.andengine.g.c.a("RENDERER: " + glGetString2);
        org.anddev.andengine.g.c.a("VERSION: " + glGetString);
        org.anddev.andengine.g.c.a("EXTENSIONS: " + glGetString3);
        boolean contains = glGetString.contains("1.0");
        boolean contains2 = glGetString.contains("2.");
        boolean contains3 = glGetString2.contains("PixelFlinger");
        boolean contains4 = glGetString3.contains("_vertex_buffer_object");
        boolean contains5 = glGetString3.contains("draw_texture");
        boolean contains6 = glGetString3.contains("texture_npot");
        f639a = (cVar.a() || contains3 || (!contains4 && contains)) ? false : true;
        b = !cVar.a() && (contains5 || !contains);
        c = contains6 || contains2;
        b();
        org.anddev.andengine.g.c.a("EXTENSIONS_VERXTEXBUFFEROBJECTS = " + f639a);
        org.anddev.andengine.g.c.a("EXTENSIONS_DRAWTEXTURE = " + b);
    }

    private static void b() {
        if (Build.PRODUCT.contains("morrison")) {
            f639a = false;
        }
    }

    public static void a(GL10 gl10, float f2, float f3, float f4, float f5) {
        if (f5 != B || f2 != y || f3 != z || f4 != A) {
            B = f5;
            y = f2;
            z = f3;
            A = f4;
            gl10.glColor4f(f2, f3, f4, f5);
        }
    }

    public static void b(GL10 gl10) {
        if (!w) {
            w = true;
            gl10.glEnableClientState(32884);
        }
    }

    public static void c(GL10 gl10) {
        if (w) {
            w = false;
            gl10.glDisableClientState(32884);
        }
    }

    public static void d(GL10 gl10) {
        if (!v) {
            v = true;
            gl10.glEnableClientState(32888);
        }
    }

    public static void e(GL10 gl10) {
        if (v) {
            v = false;
            gl10.glDisableClientState(32888);
        }
    }

    public static void f(GL10 gl10) {
        if (!s) {
            s = true;
            gl10.glEnable(3042);
        }
    }

    public static void g(GL10 gl10) {
        if (s) {
            s = false;
            gl10.glDisable(3042);
        }
    }

    public static void h(GL10 gl10) {
        if (!t) {
            t = true;
            gl10.glEnable(2884);
        }
    }

    public static void i(GL10 gl10) {
        if (t) {
            t = false;
            gl10.glDisable(2884);
        }
    }

    public static void j(GL10 gl10) {
        if (!u) {
            u = true;
            gl10.glEnable(3553);
        }
    }

    public static void k(GL10 gl10) {
        if (u) {
            u = false;
            gl10.glDisable(3553);
        }
    }

    public static void l(GL10 gl10) {
        if (!o) {
            o = true;
            gl10.glEnable(2896);
        }
    }

    public static void m(GL10 gl10) {
        if (o) {
            o = false;
            gl10.glDisable(2896);
        }
    }

    public static void n(GL10 gl10) {
        if (!n) {
            n = true;
            gl10.glEnable(3024);
        }
    }

    public static void o(GL10 gl10) {
        if (n) {
            n = false;
            gl10.glDisable(3024);
        }
    }

    public static void p(GL10 gl10) {
        if (!p) {
            p = true;
            gl10.glEnable(2929);
        }
    }

    public static void q(GL10 gl10) {
        if (p) {
            p = false;
            gl10.glDisable(2929);
        }
    }

    public static void r(GL10 gl10) {
        if (!q) {
            q = true;
            gl10.glEnable(32925);
        }
    }

    public static void s(GL10 gl10) {
        if (q) {
            q = false;
            gl10.glDisable(32925);
        }
    }

    public static void a(GL11 gl11, int i2) {
        if (g != i2) {
            g = i2;
            gl11.glBindBuffer(34962, i2);
        }
    }

    public static void b(GL11 gl11, int i2) {
        f[0] = i2;
        gl11.glDeleteBuffers(1, f, 0);
    }

    public static void a(GL10 gl10, int i2) {
        if (h != i2) {
            h = i2;
            gl10.glBindTexture(3553, i2);
        }
    }

    public static void b(GL10 gl10, int i2) {
        h = i2;
        gl10.glBindTexture(3553, i2);
    }

    public static void c(GL10 gl10, int i2) {
        e[0] = i2;
        gl10.glDeleteTextures(1, e, 0);
    }

    public static void a(GL10 gl10, a aVar) {
        if (m != aVar) {
            m = aVar;
            gl10.glTexCoordPointer(2, 5126, 0, aVar.f638a);
        }
    }

    public static void a(GL11 gl11) {
        gl11.glTexCoordPointer(2, 5126, 0, 0);
    }

    public static void b(GL10 gl10, a aVar) {
        if (l != aVar) {
            l = aVar;
            gl10.glVertexPointer(2, 5126, 0, aVar.f638a);
        }
    }

    public static void b(GL11 gl11) {
        gl11.glVertexPointer(2, 5126, 0, 0);
    }

    public static void a(GL10 gl10, int i2, int i3) {
        if (j != i2 || k != i3) {
            j = i2;
            k = i3;
            gl10.glBlendFunc(i2, i3);
        }
    }

    public static void t(GL10 gl10) {
        if (i != 5888) {
            i = 5888;
            gl10.glMatrixMode(5888);
        }
    }

    public static void u(GL10 gl10) {
        if (i != 5889) {
            i = 5889;
            gl10.glMatrixMode(5889);
        }
    }

    public static void v(GL10 gl10) {
        u(gl10);
        gl10.glLoadIdentity();
    }

    public static void w(GL10 gl10) {
        t(gl10);
        gl10.glLoadIdentity();
    }

    public static void x(GL10 gl10) {
        gl10.glShadeModel(7424);
    }

    public static void y(GL10 gl10) {
        gl10.glHint(3152, 4353);
    }

    public static void a(GL11 gl11, ByteBuffer byteBuffer, int i2) {
        gl11.glBufferData(34962, byteBuffer.capacity(), byteBuffer, i2);
    }

    public static void a(GL10 gl10, int i2, int i3, int i4, int i5, Bitmap bitmap, d dVar) {
        gl10.glTexSubImage2D(i2, i3, i4, i5, bitmap.getWidth(), bitmap.getHeight(), dVar.a(), dVar.b(), a(bitmap, dVar));
    }

    private static Buffer a(Bitmap bitmap, d dVar) {
        int[] a2 = a(bitmap);
        switch (a()[dVar.ordinal()]) {
            case 2:
                return ByteBuffer.wrap(c(a2));
            case 3:
            default:
                throw new IllegalArgumentException("Unexpected " + d.class.getSimpleName() + ": '" + dVar + "'.");
            case 4:
                return IntBuffer.wrap(a(a2));
            case 5:
                return ByteBuffer.wrap(b(a2));
            case 6:
                return ByteBuffer.wrap(d(a2));
        }
    }

    private static int[] a(int[] iArr) {
        if (d) {
            for (int length = iArr.length - 1; length >= 0; length--) {
                int i2 = iArr[length];
                iArr[length] = ((i2 & 16711680) >> 16) | ((-16711936) & i2) | ((i2 & 255) << 16);
            }
        } else {
            for (int length2 = iArr.length - 1; length2 >= 0; length2--) {
                int i3 = iArr[length2];
                iArr[length2] = ((i3 & (-16777216)) >> 24) | ((16777215 & i3) << 8);
            }
        }
        return iArr;
    }

    private static byte[] b(int[] iArr) {
        byte[] bArr = new byte[iArr.length * 2];
        if (d) {
            int length = bArr.length - 1;
            for (int length2 = iArr.length - 1; length2 >= 0; length2--) {
                int i2 = iArr[length2];
                int i3 = (i2 >> 8) & 255;
                int i4 = length - 1;
                bArr[length] = (byte) (((i2 >> 16) & 255 & 248) | (i3 >> 5));
                length = i4 - 1;
                bArr[i4] = (byte) (((i2 & 255) >> 3) | ((i3 << 3) & 224));
            }
        } else {
            int length3 = bArr.length - 1;
            for (int length4 = iArr.length - 1; length4 >= 0; length4--) {
                int i5 = iArr[length4];
                int i6 = (i5 >> 8) & 255;
                int i7 = length3 - 1;
                bArr[length3] = (byte) (((i5 & 255) >> 3) | ((i6 << 3) & 224));
                length3 = i7 - 1;
                bArr[i7] = (byte) (((i5 >> 16) & 255 & 248) | (i6 >> 5));
            }
        }
        return bArr;
    }

    private static byte[] c(int[] iArr) {
        byte[] bArr = new byte[iArr.length * 2];
        if (d) {
            int length = bArr.length - 1;
            for (int length2 = iArr.length - 1; length2 >= 0; length2--) {
                int i2 = iArr[length2];
                int i3 = length - 1;
                bArr[length] = (byte) (((i2 >> 28) & 15) | ((i2 >> 16) & 240));
                length = i3 - 1;
                bArr[i3] = (byte) ((i2 & 15) | ((i2 >> 8) & 240));
            }
        } else {
            int length3 = bArr.length - 1;
            for (int length4 = iArr.length - 1; length4 >= 0; length4--) {
                int i4 = iArr[length4];
                int i5 = length3 - 1;
                bArr[length3] = (byte) ((i4 & 15) | ((i4 >> 8) & 240));
                length3 = i5 - 1;
                bArr[i5] = (byte) (((i4 >> 28) & 15) | ((i4 >> 16) & 240));
            }
        }
        return bArr;
    }

    private static byte[] d(int[] iArr) {
        byte[] bArr = new byte[iArr.length];
        if (d) {
            for (int length = iArr.length - 1; length >= 0; length--) {
                bArr[length] = (byte) (iArr[length] >> 24);
            }
        } else {
            for (int length2 = iArr.length - 1; length2 >= 0; length2--) {
                bArr[length2] = (byte) (iArr[length2] & 255);
            }
        }
        return bArr;
    }

    public static int[] a(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        return iArr;
    }
}
