package com.flurry.android;

/* loaded from: classes.dex */
public class AdCreative {
    public static final String kAlignmentBottom = "bottom";
    public static final String kAlignmentCenter = "center";
    public static final String kAlignmentLeft = "left";
    public static final String kAlignmentMiddle = "middle";
    public static final String kAlignmentRight = "right";
    public static final String kAlignmentTop = "top";
    public static final String kFixBoth = "both";
    public static final String kFixHeight = "height";
    public static final String kFixNone = "none";
    public static final String kFixWidth = "width";
    public static final String kFormatBanner = "banner";
    public static final String kFormatCustom = "custom";
    public static final String kFormatTakeover = "takeover";
    private int v;
    private int w;
    private String x;
    private String y;
    private String z;

    AdCreative(int i, int i2, String str, String str2, String str3) {
        this.v = i;
        this.w = i2;
        this.x = str;
        this.y = str2;
        this.z = str3;
    }

    public int getHeight() {
        return this.v;
    }

    public int getWidth() {
        return this.w;
    }

    public String getFormat() {
        return this.x;
    }

    public String getFix() {
        return this.y;
    }

    public String getAlignment() {
        return this.z;
    }
}
