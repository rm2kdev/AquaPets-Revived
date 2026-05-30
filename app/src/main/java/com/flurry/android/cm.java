package com.flurry.android;

import android.content.Context;
import android.view.ViewGroup;
import com.bionicpanda.aquapets.game.PlayerData;

/* loaded from: classes.dex */
final class cm extends fp {
    private /* synthetic */ FlurryAds du;
    private /* synthetic */ Context n;

    cm(FlurryAds flurryAds, Context context) {
        this.du = flurryAds;
        this.n = context;
    }

    @Override // com.flurry.android.fp
    public final void c() {
        this.du.b(this.n, this.du.a(this.n, PlayerData.csf, (ViewGroup) null, true, FlurryAdSize.BANNER_BOTTOM));
    }
}
