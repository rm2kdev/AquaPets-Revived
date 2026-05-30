package com.flurry.android;

/* loaded from: classes.dex */
final class ct {
    private ct() {
    }

    static cw a(FlurryAds flurryAds, String str) {
        long aJ = flurryAds.aJ();
        flurryAds.bh();
        cw cwVar = new cw(aJ, str);
        flurryAds.a(cwVar);
        return cwVar;
    }

    static AdCreative b(AdSpaceLayout adSpaceLayout) {
        return new AdCreative(adSpaceLayout.getAdHeight().intValue(), adSpaceLayout.getAdWidth().intValue(), adSpaceLayout.getFormat().toString(), adSpaceLayout.getFix().toString(), adSpaceLayout.getAlignment().toString());
    }
}
