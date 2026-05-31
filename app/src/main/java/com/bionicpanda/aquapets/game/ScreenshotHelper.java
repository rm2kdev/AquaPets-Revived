package com.bionicpanda.aquapets.game;

import android.content.Context;
import android.media.MediaPlayer;

/* loaded from: classes.dex */
public class ScreenshotHelper {

    /* renamed from: a, reason: collision with root package name */
    private MediaPlayer f286a;

    public void a(Context context, int i) {
        if (this.f286a != null) {
            this.f286a.release();
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a("CREATE MUSIC PLAYER===================", new Object[0]);
        this.f286a = null;
        this.f286a = MediaPlayer.create(context.getApplicationContext(), i);
    }

    public void a() {
        b();
    }

    public void b() {
        com.bionicpanda.aquapets.utilities.LogUtil.a("PLAY MUSIC? =======" + this.f286a, new Object[0]);
        if (this.f286a != null) {
            this.f286a.start();
        }
    }

    public void a(Boolean bool) {
        if (this.f286a != null) {
            this.f286a.setLooping(bool.booleanValue());
        }
    }

    public void a(float f, float f2) {
        if (this.f286a != null) {
            this.f286a.setVolume(f, f2);
        }
    }

    public void c() {
        if (this.f286a != null) {
            this.f286a.pause();
        }
    }

    public void d() {
        if (this.f286a != null) {
            this.f286a.release();
        }
        this.f286a = null;
    }
}
