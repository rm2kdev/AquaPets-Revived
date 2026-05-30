package com.flurry.android;

import com.bionicpanda.aquapets.game.PlayerData;

/* loaded from: classes.dex */
public class AppCloudSearchPaginatingOrLimitPredicateCreator {
    private AppCloudSearchPaginatingOrLimitPredicateCreator() {
    }

    public static AppCloudSearchPredicatePaginationOrLimit preginateResult(int i, int i2) {
        return new AppCloudSearchPredicatePaginationOrLimit(PlayerData.csf + "/pagebreak=" + i + "/page=" + i2);
    }

    public static AppCloudSearchPredicatePaginationOrLimit limitResult(int i) {
        return new AppCloudSearchPredicatePaginationOrLimit(PlayerData.csf + "/limit=" + i);
    }
}
