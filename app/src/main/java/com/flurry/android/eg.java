package com.flurry.android;

import com.bionicpanda.aquapets.game.PlayerData;

/* loaded from: classes.dex */
final class eg implements Runnable {
    private String ge;
    private String gf;
    private boolean gg = true;
    private String mCollectionName;
    private String mValue;

    public eg(String str, String str2, String str3, String str4) {
        this.ge = PlayerData.csf;
        this.mValue = PlayerData.csf;
        this.gf = PlayerData.csf;
        this.mCollectionName = PlayerData.csf;
        this.ge = str;
        this.mValue = str2;
        this.gf = str3;
        this.mCollectionName = null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.gg) {
            FlurryAppCloud.D().getServerData().c(this.ge, this.mValue, this.gf, this.mCollectionName);
        } else {
            FlurryAppCloud.D().getServerData().b(this.ge, this.mValue, this.gf, this.mCollectionName);
        }
    }
}
