package com.flurry.android;

/* loaded from: classes.dex */
public enum FlurryAdSize {
    BANNER_TOP(1),
    BANNER_BOTTOM(2),
    FULLSCREEN(3);

    private int dO;

    FlurryAdSize(int i) {
        this.dO = i;
    }

    final int getValue() {
        return this.dO;
    }

    static FlurryAdSize a(AdSpaceLayout adSpaceLayout) {
        String obj = adSpaceLayout.getFormat().toString();
        String[] split = adSpaceLayout.getAlignment().toString().split("-");
        if (obj.equals(AdCreative.kFormatTakeover)) {
            return FULLSCREEN;
        }
        if (split[0].equals("b")) {
            return BANNER_BOTTOM;
        }
        return BANNER_TOP;
    }
}
