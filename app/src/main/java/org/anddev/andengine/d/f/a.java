package org.anddev.andengine.d.f;

import javax.microedition.khronos.opengles.GL10;
import org.anddev.andengine.g.e;
import org.anddev.andengine.g.j;

/* loaded from: classes.dex */
public class a extends b {
    private static final int c = "...".length();
    private int d;

    public a(float f, float f2, org.anddev.andengine.f.b.a aVar, String str, e eVar, int i) {
        super(f, f2, aVar, str, eVar, i);
        this.d = str.length() - j.a(str, '\n');
    }

    public void a(String str) {
        a(str, false);
    }

    public void a(String str, boolean z) {
        int length = str.length() - j.a(str, '\n');
        if (length > this.f610a) {
            if (z && this.f610a > c) {
                b(str.substring(0, this.f610a - c).concat("..."));
            } else {
                b(str.substring(0, this.f610a));
            }
            this.d = this.f610a;
            return;
        }
        b(str);
        this.d = length;
    }

    @Override // org.anddev.andengine.d.f.b, org.anddev.andengine.d.d.b, org.anddev.andengine.d.d.c
    protected void b(GL10 gl10, org.anddev.andengine.c.a_.a aVar) {
        gl10.glDrawArrays(4, 0, this.d * 6);
    }
}
