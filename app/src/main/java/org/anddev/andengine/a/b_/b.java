package org.anddev.andengine.a.b_;

import android.media.SoundPool;
import org.anddev.andengine.audio.sound.Sound;

/* loaded from: classes.dex */
public class b extends org.anddev.andengine.a.a<Sound> {
    private final SoundPool c;

    public b() {
        this(5);
    }

    public b(int i) {
        this.c = new SoundPool(i, 3, 0);
    }

    @Override // org.anddev.andengine.a.a
    public void a() {
        super.a();
        this.c.release();
    }
}
