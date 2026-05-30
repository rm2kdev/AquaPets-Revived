package com.flurry.android;

import com.bionicpanda.aquapets.game.PlayerData;
import java.util.TimerTask;

/* loaded from: classes.dex */
final class gf extends TimerTask {
    private /* synthetic */ bv di;
    private String ge;

    public gf(bv bvVar, String str) {
        this.di = bvVar;
        this.ge = PlayerData.csf;
        this.ge = str;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.di.k(this.ge);
    }
}
