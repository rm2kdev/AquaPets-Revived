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
        super.run();
        this.f53a++;
        if (this.f53a == getNumberOfFrames() - 1 && this.b > 0 && !isOneShot()) {
            this.b--;
            if (this.b == 0) {
                setOneShot(true);
            }
        }
        if (this.f53a == getNumberOfFrames() - 1 && this.c != null) {
            scheduleSelf(this.c, SystemClock.uptimeMillis() + getDuration(this.f53a));
        }
    }

    @Override // android.graphics.drawable.AnimationDrawable, android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        super.unscheduleSelf(runnable);
        this.f53a = -1;
    }

    public void a(Runnable runnable) {
        this.c = runnable;
    }
}
