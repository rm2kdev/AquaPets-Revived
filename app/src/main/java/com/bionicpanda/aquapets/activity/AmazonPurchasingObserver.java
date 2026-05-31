package com.bionicpanda.aquapets.activity;

import android.content.SharedPreferences;
import com.amazon.inapp.purchasing.BasePurchasingObserver;
import com.amazon.inapp.purchasing.GetUserIdResponse;
import com.amazon.inapp.purchasing.ItemDataResponse;
import com.amazon.inapp.purchasing.PurchaseResponse;
import com.amazon.inapp.purchasing.PurchaseUpdatesResponse;
import com.amazon.inapp.purchasing.PurchasingManager;
import com.amazon.inapp.purchasing.Receipt;
import com.bionicpanda.aquapets.game.PlayerData;

/* loaded from: classes.dex */
public class AmazonPurchasingObserver extends BasePurchasingObserver {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ CurrencyShopActivity f232a;
    private final CurrencyShopActivity b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AmazonPurchasingObserver(CurrencyShopActivity currencyShopActivity, CurrencyShopActivity currencyShopActivity2) {
        super(currencyShopActivity2);
        this.f232a = currencyShopActivity;
        this.b = currencyShopActivity2;
    }

    @Override // com.amazon.inapp.purchasing.BasePurchasingObserver, com.amazon.inapp.purchasing.PurchasingObserver
    public void onSdkAvailable(boolean z) {
        com.bionicpanda.aquapets.utilities.LogUtil.d("onSdkAvailable recieved: Response -" + z);
        PurchasingManager.initiateGetUserIdRequest();
    }

    @Override // com.amazon.inapp.purchasing.BasePurchasingObserver, com.amazon.inapp.purchasing.PurchasingObserver
    public void onGetUserIdResponse(GetUserIdResponse getUserIdResponse) {
        com.bionicpanda.aquapets.utilities.LogUtil.d("onGetUserIdResponse recieved: Response -" + getUserIdResponse);
        com.bionicpanda.aquapets.utilities.LogUtil.d("RequestId:" + getUserIdResponse.getRequestId());
        com.bionicpanda.aquapets.utilities.LogUtil.d("IdRequestStatus:" + getUserIdResponse.getUserIdRequestStatus());
        new AmazonGetUserIdTask(this, null).execute(getUserIdResponse);
    }

    @Override // com.amazon.inapp.purchasing.BasePurchasingObserver, com.amazon.inapp.purchasing.PurchasingObserver
    public void onItemDataResponse(ItemDataResponse itemDataResponse) {
        com.bionicpanda.aquapets.utilities.LogUtil.d("onItemDataResponse recieved");
        com.bionicpanda.aquapets.utilities.LogUtil.d("ItemDataRequestStatus" + itemDataResponse.getItemDataRequestStatus());
        com.bionicpanda.aquapets.utilities.LogUtil.d("ItemDataRequestId" + itemDataResponse.getRequestId());
        new AmazonItemDataTask(this, null).execute(itemDataResponse);
    }

    @Override // com.amazon.inapp.purchasing.BasePurchasingObserver, com.amazon.inapp.purchasing.PurchasingObserver
    public void onPurchaseResponse(PurchaseResponse purchaseResponse) {
        com.bionicpanda.aquapets.utilities.LogUtil.d("onPurchaseResponse recieved");
        com.bionicpanda.aquapets.utilities.LogUtil.d("PurchaseRequestStatus:" + purchaseResponse.getPurchaseRequestStatus());
        new AmazonPurchaseTask(this, null).execute(purchaseResponse);
    }

    @Override // com.amazon.inapp.purchasing.BasePurchasingObserver, com.amazon.inapp.purchasing.PurchasingObserver
    public void onPurchaseUpdatesResponse(PurchaseUpdatesResponse purchaseUpdatesResponse) {
        com.bionicpanda.aquapets.utilities.LogUtil.d("onPurchaseUpdatesRecived recieved: Response -" + purchaseUpdatesResponse);
        com.bionicpanda.aquapets.utilities.LogUtil.d("PurchaseUpdatesRequestStatus:" + purchaseUpdatesResponse.getPurchaseUpdatesRequestStatus());
        com.bionicpanda.aquapets.utilities.LogUtil.d("RequestID:" + purchaseUpdatesResponse.getRequestId());
        new AmazonPurchaseUpdatesTask(this, null).execute(purchaseUpdatesResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Receipt receipt) {
        com.bionicpanda.aquapets.utilities.LogUtil.d(String.format("Receipt: ItemType: %s Sku: %s SubscriptionPeriod: %s", receipt.getItemType(), receipt.getSku(), receipt.getSubscriptionPeriod()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str) {
        return str;
    }

    private SharedPreferences a() {
        return this.b.getSharedPreferences(this.b.a(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SharedPreferences.Editor b() {
        return a().edit();
    }
}
