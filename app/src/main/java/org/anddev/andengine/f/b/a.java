package org.anddev.andengine.f.b;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.opengl.GLUtils;
import android.util.FloatMath;
import android.util.SparseArray;
import java.util.ArrayList;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class a {
    protected final Paint.FontMetrics b;
    private final org.anddev.andengine.f.c.a d;
    private final float e;
    private final float f;
    private final Paint k;
    private final int l;
    private final int m;
    private int g = 0;
    private int h = 0;
    private final SparseArray<d> i = new SparseArray<>();
    private final ArrayList<d> j = new ArrayList<>();
    private final e n = new e();
    private final Rect o = new Rect();
    private final Rect p = new Rect();
    private final Rect q = new Rect();
    private final float[] r = new float[1];
    protected final Canvas c = new Canvas();

    /* renamed from: a, reason: collision with root package name */
    protected final Paint f618a = new Paint();

    public a(org.anddev.andengine.f.c.a aVar, Typeface typeface, float f, boolean z, int i) {
        this.d = aVar;
        this.e = aVar.a();
        this.f = aVar.b();
        this.f618a.setTypeface(typeface);
        this.f618a.setColor(i);
        this.f618a.setTextSize(f);
        this.f618a.setAntiAlias(z);
        this.k = new Paint();
        this.k.setColor(0);
        this.k.setStyle(Paint.Style.FILL);
        this.b = this.f618a.getFontMetrics();
        this.l = ((int) (float) Math.ceil(Math.abs(this.b.ascent) + Math.abs(this.b.descent))) + 2;
        this.m = (int) (float) Math.ceil(this.b.leading);
    }

    public int a() {
        return this.m;
    }

    public int b() {
        return this.l;
    }

    public org.anddev.andengine.f.c.a c() {
        return this.d;
    }

    public synchronized void d() {
        ArrayList<d> arrayList = this.j;
        SparseArray<d> sparseArray = this.i;
        for (int size = sparseArray.size() - 1; size >= 0; size--) {
            arrayList.add(sparseArray.valueAt(size));
        }
    }

    private int b(char c) {
        this.f618a.getTextWidths(String.valueOf(c), this.r);
        return (int) (float) Math.ceil(this.r[0]);
    }

    private Bitmap c(char c) {
        Rect rect = this.o;
        String valueOf = String.valueOf(c);
        this.f618a.getTextBounds(valueOf, 0, 1, rect);
        rect.right += 2;
        Bitmap createBitmap = Bitmap.createBitmap(rect.width() == 0 ? 3 : rect.width() + 10, b(), Bitmap.Config.ARGB_8888);
        this.c.setBitmap(createBitmap);
        this.c.drawRect(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight(), this.k);
        a(valueOf);
        return createBitmap;
    }

    protected void a(String str) {
        this.c.drawText(str, 1.0f, (-this.b.ascent) + 1.0f, this.f618a);
    }

    public int b(String str) {
        this.f618a.getTextBounds(str, 0, str.length(), this.p);
        return this.p.width();
    }

    private void a(char c, e eVar) {
        this.f618a.getTextBounds(String.valueOf(c), 0, 1, this.q);
        eVar.a(this.q.width() + 10 + 2, b());
    }

    public synchronized d a(char c) {
        d dVar;
        SparseArray<d> sparseArray = this.i;
        dVar = sparseArray.get(c);
        if (dVar == null) {
            dVar = d(c);
            this.j.add(dVar);
            sparseArray.put(c, dVar);
        }
        return dVar;
    }

    private d d(char c) {
        float f = this.e;
        float f2 = this.f;
        e eVar = this.n;
        a(c, eVar);
        float a2 = eVar.a();
        float b = eVar.b();
        if (this.g + a2 >= f) {
            this.g = 0;
            this.h += a() + b();
        }
        d dVar = new d(c, b(c), (int) a2, (int) b, this.g / f, this.h / f2, a2 / f, b / f2);
        this.g = (int) (this.g + a2);
        return dVar;
    }

    public synchronized void a(GL10 gl10) {
        ArrayList<d> arrayList = this.j;
        if (arrayList.size() > 0) {
            this.d.f(gl10);
            float f = this.e;
            float f2 = this.f;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                d dVar = arrayList.get(size);
                Bitmap c = c(dVar.h);
                GLUtils.texSubImage2D(3553, 0, (int) (dVar.d * f), (int) (dVar.e * f2), c);
                c.recycle();
            }
            arrayList.clear();
            System.gc();
        }
    }
}
