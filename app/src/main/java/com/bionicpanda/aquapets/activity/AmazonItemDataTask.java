package com.bionicpanda.aquapets.activity;

import android.os.AsyncTask;
import com.amazon.inapp.purchasing.Item;
import com.amazon.inapp.purchasing.ItemDataResponse;
import com.bionicpanda.aquapets.activity.CurrencyShopActivity;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
class AmazonItemDataTask extends AsyncTask<ItemDataResponse, Void, Void> {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ AmazonPurchasingObserver f234a;

    private AmazonItemDataTask(AmazonPurchasingObserver cVar) {
        this.f234a = cVar;
    }

    /* synthetic */ AmazonItemDataTask(AmazonPurchasingObserver cVar, CurrencyShopActivity.AnonymousClass1 anonymousClass1) {
        this(cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void doInBackground(ItemDataResponse... itemDataResponseArr) {
        ItemDataResponse itemDataResponse = itemDataResponseArr[0];
        switch (itemDataResponse.getItemDataRequestStatus()) {
            case SUCCESSFUL_WITH_UNAVAILABLE_SKUS:
                Iterator<String> it = itemDataResponse.getUnavailableSkus().iterator();
                while (it.hasNext()) {
                    com.bionicpanda.aquapets.utilities.LogUtil.d("Unavailable SKU:" + it.next());
                }
                break;
            case SUCCESSFUL:
                break;
            default:
                return null;
        }
        Map<String, Item> itemData = itemDataResponse.getItemData();
        Iterator<String> it2 = itemData.keySet().iterator();
        while (it2.hasNext()) {
            Item item = itemData.get(it2.next());
            com.bionicpanda.aquapets.utilities.LogUtil.d(String.format("Item: %s\n Type: %s\n SKU: %s\n Price: %s\n Description: %s\n", item.getTitle(), item.getItemType(), item.getSku(), item.getPrice(), item.getDescription()));
        }
        return null;
    }
}
