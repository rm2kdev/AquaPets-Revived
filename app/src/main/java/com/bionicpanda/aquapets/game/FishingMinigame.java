package com.bionicpanda.aquapets.game;

import android.graphics.Bitmap;
import android.opengl.GLUtils;
import android.util.Log;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class FishingMinigame extends org.anddev.andengine.f.c.a_.c<org.anddev.andengine.f.c.a_.a_.a_.b> {
    private static final String TAG = "BitmapTextureAtlas";

    private final org.anddev.andengine.f.c.b_.b j;

    public FishingMinigame(int i, int i2, org.anddev.andengine.f.c.b_.b bVar, org.anddev.andengine.f.c.f fVar, org.anddev.andengine.f.c.a_.b<org.anddev.andengine.f.c.a_.a_.a_.b> bVar2) {
        super(i, i2, bVar.b(), fVar, bVar2);
        this.j = bVar;
    }

    @Override // org.anddev.andengine.f.c.c
    protected void a(GL10 gl10) {
        org.anddev.andengine.f.d.b.b(gl10, this.c);
        int uploaded = 0;
        for (int i = 0; i < this.i.size(); i++) {
            org.anddev.andengine.f.c.a_.a_.a_.b bVar = this.i.get(i);
            Bitmap bitmap = bVar.a(this.j.a());
            if (bitmap == null) {
                Log.e(TAG, "GPU upload skipped null bitmap for " + bVar);
                continue;
            }
            GLUtils.texSubImage2D(3553, 0, bVar.c(), bVar.d(), bitmap);
            bitmap.recycle();
            uploaded++;
        }
        if (this.i.size() > 0 && uploaded == 0) {
            Log.e(TAG, "GPU upload uploaded zero bitmaps but had " + this.i.size() + " packed sources"
                    + " texId=" + this.c + " size=" + this.g + "x" + this.h);
        }
        Log.i(TAG, "GPU upload subImages=" + uploaded + "/" + this.i.size()
                + " texId=" + this.c + " size=" + this.g + "x" + this.h);
    }

    @Override // org.anddev.andengine.f.c.c
    protected void b(GL10 gl10) {
        super.b(gl10);
        org.anddev.andengine.f.c.d format = this.j.b();
        int internalFormat = format.a();
        gl10.glTexImage2D(3553, 0, internalFormat, this.g, this.h, 0, internalFormat, format.b(), null);
        Log.i(TAG, "GPU alloc empty atlas texId=" + this.c + " size=" + this.g + "x" + this.h);
    }
}
