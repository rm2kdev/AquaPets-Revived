package com.bionicpanda.aquapets.game;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class TankData {

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0204d)
    private Map<String, Integer> fishInTank = new HashMap();

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0204d)
    private String tankBackground = PlayerData.DEFAULT_TANK_BACKGROUND;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0204d)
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
        return new com.google.b.TankBackgroundDefinition().a(1.0319d).a().b(this, TankData.class);
    }
}
