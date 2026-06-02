package com.bionicpanda.aquapets.animation;

import android.graphics.drawable.AnimationDrawable;
import android.os.SystemClock;

/* loaded from: classes.dex */
public class LoopingAnimationDrawable extends AnimationDrawable {

    /* renamed from: a, reason: collision with root package name */
    private int f53a = -1;
    private int b = -1;
    private Runnable c = null;

    @Override // android.graphics.drawable.AnimationDrawable, java.lang.Runnable
    public void run() {
        this.f53a++;
        int lastFrameIndex = getNumberOfFrames() - 1;
        boolean atLastFrame = this.f53a == lastFrameIndex;
        super.run();
        if (atLastFrame && this.b > 0 && !isOneShot()) {
            this.b--;
            if (this.b == 0) {
                setOneShot(true);
            }
        }
        if (atLastFrame && this.c != null) {
            scheduleSelf(this.c, SystemClock.uptimeMillis() + getDuration(lastFrameIndex));
        }
    }

    @Override // android.graphics.drawable.AnimationDrawable, android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        super.unscheduleSelf(runnable);
        if (runnable == this) {
            this.f53a = -1;
        }
    }

    @Override // android.graphics.drawable.AnimationDrawable
    public void start() {
        this.f53a = -1;
        super.start();
    }

    @Override // android.graphics.drawable.AnimationDrawable
    public void stop() {
        if (this.c != null) {
            unscheduleSelf(this.c);
        }
        super.stop();
    }

    public void a(Runnable runnable) {
        this.c = runnable;
    }
}
