package com.flurry.android;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
abstract class ff implements ba, m {
    protected abstract String O();

    protected abstract List<cs> P();

    protected abstract List<ActivityInfo> Q();

    protected abstract List<cs> R();

    protected abstract List<String> S();

    protected abstract List<String> T();

    protected abstract ae a(Context context, FlurryAds flurryAds, cw cwVar, AdUnit adUnit, Bundle bundle);

    protected abstract p a(Context context, FlurryAds flurryAds, cw cwVar, AdCreative adCreative, Bundle bundle);

    ff() {
    }

    @Override // com.flurry.android.ba
    public final ae a(Context context, FlurryAds flurryAds, cw cwVar, AdUnit adUnit) {
        boolean z;
        Bundle l;
        if (context == null || flurryAds == null || cwVar == null || adUnit == null) {
            return null;
        }
        gl glVar = new gl(O(), P(), aj(), T(), Q());
        if (context == null || glVar == null) {
            z = false;
        } else {
            ai aiVar = new ai();
            z = aiVar == null ? false : aiVar.a(context, glVar);
        }
        if (z && (l = aw.l(context)) != null) {
            return a(context, flurryAds, cwVar, adUnit, l);
        }
        return null;
    }

    @Override // com.flurry.android.m
    public final p b(Context context, FlurryAds flurryAds, cw cwVar, AdUnit adUnit) {
        boolean z;
        Bundle l;
        AdCreative adCreative;
        if (context == null || flurryAds == null || cwVar == null || adUnit == null) {
            return null;
        }
        gl glVar = new gl(O(), R(), ak(), T(), Collections.emptyList());
        if (context == null || glVar == null) {
            z = false;
        } else {
            ai aiVar = new ai();
            z = aiVar == null ? false : aiVar.a(context, glVar);
        }
        if (z && (l = aw.l(context)) != null) {
            if (adUnit == null) {
                adCreative = null;
            } else {
                List<AdFrame> adFrames = adUnit.getAdFrames();
                if (adFrames == null || adFrames.isEmpty()) {
                    adCreative = null;
                } else {
                    AdFrame adFrame = adFrames.get(0);
                    if (adFrame == null) {
                        adCreative = null;
                    } else {
                        AdSpaceLayout adSpaceLayout = adFrame.getAdSpaceLayout();
                        adCreative = adSpaceLayout == null ? null : ct.b(adSpaceLayout);
                    }
                }
            }
            if (adCreative == null) {
                return null;
            }
            return a(context, flurryAds, cwVar, adCreative, l);
        }
        return null;
    }

    protected List<String> aj() {
        return S();
    }

    protected List<String> ak() {
        return S();
    }
}
