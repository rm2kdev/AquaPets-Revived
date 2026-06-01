package com.bionicpanda.aquapets.game;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class TankData {
    private Map<String, Integer> fishInTank = new HashMap();
    private String tankBackground = PlayerData.DEFAULT_TANK_BACKGROUND;
    private int tankContents = 0;

    public Map<String, Integer> getFishInTank() {
        return this.fishInTank;
    }

    public String getBackground() {
        return this.tankBackground;
    }

    public void setTank(Map<String, Integer> map) {
        this.fishInTank = new HashMap(map);
    }

    public void clearTank() {
        this.fishInTank.clear();
        this.tankContents = 0;
    }

    public void setBackground(String str) {
        this.tankBackground = str;
    }

    public void modifyContentSize(int i) {
        this.tankContents += i;
    }

    public void setContentsSize(int i) {
        this.tankContents = i;
    }

    public int getContentsSize() {
        return this.tankContents;
    }

    public String toJson() {
        return new GsonBuilder().setVersion(1.0319).create().toJson(this, TankData.class);
    }
}
