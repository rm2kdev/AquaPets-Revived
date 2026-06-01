package org.anddev.andengine.f.c.a_.a_.a_;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.IOException;
import java.io.InputStream;
import org.anddev.andengine.g.c;
import org.anddev.andengine.g.i;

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
            c.c("Failed loading Bitmap in AssetBitmapTextureAtlasSource. AssetPath: " + str, e);
        } finally {
            i.a(inputStream);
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
        InputStream inputStream;
        Throwable th;
        BitmapFactory.Options options;
        Bitmap bitmap = null;
        try {
            try {
                options = new BitmapFactory.Options();
                options.inPreferredConfig = config;
                inputStream = this.f.getAssets().open(this.e);
            } catch (IOException e) {
                e = e;
                inputStream = null;
            } catch (Throwable th2) {
                inputStream = null;
                th = th2;
                i.a(inputStream);
                throw th;
            }
            try {
                bitmap = BitmapFactory.decodeStream(inputStream, null, options);
                i.a(inputStream);
            } catch (IOException e2) {
                e = e2;
                c.c("Failed loading Bitmap in " + getClass().getSimpleName() + ". AssetPath: " + this.e, e);
                i.a(inputStream);
                return bitmap;
            }
            return bitmap;
        } catch (Throwable th3) {
            th = th3;
            i.a(inputStream);
            throw th;
        }
    }

    @Override // org.anddev.andengine.f.c.e_.a
    public String toString() {
        return String.valueOf(getClass().getSimpleName()) + "(" + this.e + ")";
    }
}
