package com.flurry.android;

import com.bionicpanda.aquapets.game.PlayerData;

/* loaded from: classes.dex */
public class AppCloudSearchOrderPredicateCreator {
    private AppCloudSearchOrderPredicateCreator() {
    }

    public static AppCloudSearchPredicateReturnOrder ascending() {
        return new AppCloudSearchPredicateReturnOrder(PlayerData.csf + "/order_dir=ASC");
    }

    public static AppCloudSearchPredicateReturnOrder descending() {
        return new AppCloudSearchPredicateReturnOrder(PlayerData.csf + "/order_dir=DESC");
    }

    public static AppCloudSearchPredicateReturnOrder ascending(String str) {
        return new AppCloudSearchPredicateReturnOrder(PlayerData.csf + "/order_by=" + str + "/order_dir=ASC");
    }

    public static AppCloudSearchPredicateReturnOrder descending(String str) {
        return new AppCloudSearchPredicateReturnOrder(PlayerData.csf + "/order_by=" + str + "/order_dir=DESC");
    }
}
