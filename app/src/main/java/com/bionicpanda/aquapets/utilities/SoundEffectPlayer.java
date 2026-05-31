package com.bionicpanda.aquapets.utilities;

import android.content.Context;
import android.media.AudioManager;
import android.media.SoundPool;
import java.util.HashMap;

/* loaded from: classes.dex */
public class SoundEffectPlayer {
    private static Context d;
    private static boolean e;

    /* renamed from: a, reason: collision with root package name */
    private SoundPool f352a;
    private HashMap<Integer, Integer> b;
    private AudioManager c;

    public void a(Context context) {
        if (this.f352a != null) {
            this.f352a.release();
        }
        this.f352a = new SoundPool(3, 3, 0);
        this.b = new HashMap<>();
        this.c = (AudioManager) context.getSystemService("audio");
        d = context;
    }

    public SoundEffectPlayer(boolean z) {
        e = z;
    }

    public void a(int i, int i2) {
        this.b.put(Integer.valueOf(i), Integer.valueOf(this.f352a.load(d, i2, 1)));
    }

    public void a(int i) {
        if (this.b.get(Integer.valueOf(i)) != null && e) {
            float streamVolume = this.c.getStreamVolume(3) / this.c.getStreamMaxVolume(3);
            this.f352a.play(this.b.get(Integer.valueOf(i)).intValue(), streamVolume, streamVolume, 1, 0, 1.0f);
        }
    }

    public void a(boolean z) {
        e = z;
    }
}
