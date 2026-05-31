package com.bionicpanda.aquapets.game;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* loaded from: classes.dex */
public class TankViewData {

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0204d)
    private List<String> friendsTanksTreasureCollected = new ArrayList();

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0204d)
    private long lastVisitedFriendsTanks = 0;

    public void collectTreasureFromFriend(String str) {
        this.friendsTanksTreasureCollected.add(str);
    }

    public void setTimeVisited(long j) {
        this.lastVisitedFriendsTanks = j;
    }

    public List<String> getFriendsTreasureCollected() {
        return this.friendsTanksTreasureCollected;
    }

    public long getTimeLastVisited() {
        return this.lastVisitedFriendsTanks;
    }

    public boolean isFriendsTreasureCollected(String str) {
        return this.friendsTanksTreasureCollected.contains(str);
    }

    public void checkNewVisit(long j) {
        boolean z = true;
        Date date = new Date(j);
        Date date2 = new Date(this.lastVisitedFriendsTanks);
        if ((date.getDate() <= date2.getDate() || date.getMonth() < date2.getMonth() || date.getYear() < date2.getYear()) && ((date.getMonth() <= date2.getMonth() || date.getYear() != date2.getYear()) && date.getYear() <= date2.getYear())) {
            z = false;
        }
        if (z) {
            setTimeVisited(j);
            this.friendsTanksTreasureCollected.clear();
        }
    }
}
