package com.tapjoy;

import java.lang.reflect.Array;

/* loaded from: classes.dex */
public class TapjoyVideoObject {
    public static final int BUTTON_MAX = 10;
    public int buttonCount;
    public String[][] buttonData = (String[][]) Array.newInstance((Class<?>) String.class, 10, 2);
    public String clickURL;
    public String currencyAmount;
    public String currencyName;
    public String dataLocation;
    public String iconURL;
    public String offerID;
    public String videoAdName;
    public String videoURL;
    public String webviewURL;

    public void addButton(String str, String str2) {
        this.buttonData[this.buttonCount][0] = str;
        this.buttonData[this.buttonCount][1] = str2;
        this.buttonCount++;
    }
}
