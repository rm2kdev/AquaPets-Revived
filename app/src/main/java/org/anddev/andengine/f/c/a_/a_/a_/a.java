package org.anddev.andengine.f.c.a_.a_.a_;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class a extends org.anddev.andengine.f.c.e_.a implements b {
    private final int c;
    private final int d;
    private final String e;
    private final Context f;

    public a(Context context, String str) {
        this(context, str, 0, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, String str, int i, int i2) {
        super(i, i2);
        InputStream inputStream = null;
        this.f = context;
        this.e = str;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            inputStream = context.getAssets().open(str);
            BitmapFactory.decodeStream(inputStream, null, options);
        } catch (IOException e) {
            org.anddev.andengine.g.c.c("Failed loading Bitmap in AssetBitmapTextureAtlasSource. AssetPath: " + str, e);
        } finally {
            org.anddev.andengine.g.i.a(inputStream);
        }
        this.c = options.outWidth;
        this.d = options.outHeight;
    }

    @Override // org.anddev.andengine.f.c.e_.b
    public int a() {
        return this.c;
    }

    @Override // org.anddev.andengine.f.c.e_.b
    public int b() {
        return this.d;
    }

    @Override // org.anddev.andengine.f.c.a_.a_.a_.b
    public Bitmap a(Bitmap.Config config) {
        InputStream inputStream = null;
        Bitmap bitmap = null;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = config;
            inputStream = this.f.getAssets().open(this.e);
            bitmap = BitmapFactory.decodeStream(inputStream, null, options);
        } catch (IOException e) {
            org.anddev.andengine.g.c.c("Failed loading Bitmap in " + getClass().getSimpleName() + ". AssetPath: " + this.e, e);
        } finally {
            org.anddev.andengine.g.i.a(inputStream);
        }
        return bitmap;
    }

    @Override // org.anddev.andengine.f.c.e_.a
    public String toString() {
        return String.valueOf(getClass().getSimpleName()) + "(" + this.e + ")";
    }
}
