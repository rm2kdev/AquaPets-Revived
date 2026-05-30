package com.flurry.android;

import android.text.TextUtils;
import android.util.Log;
import com.bionicpanda.aquapets.game.PlayerData;
import com.flurry.android.caching.ObjectOperationData;
import com.flurry.android.responses.AppCloudSearchResultCompletionHandler;
import java.util.ArrayList;
import twitter4j.conf.PropertyConfiguration;

/* loaded from: classes.dex */
final class eq implements Runnable {
    private AppCloudSearchResultCompletionHandler gp;
    private /* synthetic */ AppCloudSearch gq;

    eq(AppCloudSearch appCloudSearch, AppCloudSearchResultCompletionHandler appCloudSearchResultCompletionHandler) {
        this.gq = appCloudSearch;
        this.gp = null;
        this.gp = appCloudSearchResultCompletionHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        String sb;
        boolean z;
        CacheSearchData cacheSearchData;
        String str3;
        CacheSearchItemsData cacheSearchItemsData;
        String str4;
        str = this.gq.mCollectionName;
        if (TextUtils.isEmpty(str)) {
            sb = "v1/" + PropertyConfiguration.USER;
            z = true;
        } else {
            StringBuilder append = new StringBuilder().append("v1/").append("object/");
            str2 = this.gq.mCollectionName;
            sb = append.append(str2).toString();
            z = false;
        }
        String b = AppCloudSearch.b(this.gq);
        String str5 = sb + b;
        Log.w("SearchCache", "url = " + str5);
        cacheSearchData = this.gq.bz;
        str3 = this.gq.mCollectionName;
        String contains = cacheSearchData.contains(b, str3);
        if (!TextUtils.isEmpty(contains)) {
            cacheSearchItemsData = this.gq.bA;
            ArrayList<String> itemsById = cacheSearchItemsData.getItemsById(contains);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < itemsById.size(); i++) {
                if (!z) {
                    str4 = this.gq.mCollectionName;
                    AppCloudObject appCloudObject = new AppCloudObject(str4);
                    appCloudObject.q(itemsById.get(i));
                    arrayList.add(appCloudObject);
                } else {
                    AppCloudUser appCloudUser = new AppCloudUser();
                    appCloudUser.q(itemsById.get(i));
                    arrayList.add(appCloudUser);
                }
            }
            this.gp.onOperationSucceed(arrayList.toArray());
            return;
        }
        ObjectOperationData objectOperationData = new ObjectOperationData(PlayerData.csf);
        objectOperationData.setSearchURL(str5);
        FlurryAppCloud.C().searchOperation(objectOperationData, new fa(this.gq, z, b, this.gp));
    }
}
