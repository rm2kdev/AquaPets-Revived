package com.bionicpanda.aquapets.activity;

import android.content.SharedPreferences;
import android.os.AsyncTask;
import com.amazon.inapp.purchasing.Offset;
import com.amazon.inapp.purchasing.PurchaseUpdatesResponse;
import com.amazon.inapp.purchasing.PurchasingManager;
import com.amazon.inapp.purchasing.Receipt;
import com.bionicpanda.aquapets.activity.CurrencyShopActivity;

/* loaded from: classes.dex */
class AmazonPurchaseUpdatesTask extends AsyncTask<PurchaseUpdatesResponse, Void, Boolean> {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ AmazonPurchasingObserver f236a;

    private AmazonPurchaseUpdatesTask(AmazonPurchasingObserver cVar) {
        this.f236a = cVar;
    }

    /* synthetic */ AmazonPurchaseUpdatesTask(AmazonPurchasingObserver cVar, CurrencyShopActivity.AnonymousClass1 anonymousClass1) {
        this(cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean doInBackground(PurchaseUpdatesResponse... purchaseUpdatesResponseArr) {
        SharedPreferences.Editor b;
        CurrencyShopActivity currencyShopActivity;
        String a2;
        PurchaseUpdatesResponse purchaseUpdatesResponse = purchaseUpdatesResponseArr[0];
        b = this.f236a.b();
        currencyShopActivity = this.f236a.b;
        if (!purchaseUpdatesResponse.getUserId().equals(currencyShopActivity.a())) {
            return false;
        }
        for (String str : purchaseUpdatesResponse.getRevokedSkus()) {
            com.bionicpanda.aquapets.utilities.LogUtil.d("Revoked Sku:" + str);
            a2 = this.f236a.a(str);
            b.putBoolean(a2, false);
            b.commit();
        }
        switch (purchaseUpdatesResponse.getPurchaseUpdatesRequestStatus()) {
            case SUCCESSFUL:
                for (Receipt receipt : purchaseUpdatesResponse.getReceipts()) {
                    switch (receipt.getItemType()) {
                        case ENTITLED:
                        case SUBSCRIPTION:
                        default:
                            this.f236a.a(receipt);
                    }
                }
                Offset offset = purchaseUpdatesResponse.getOffset();
                b.putString("offset", offset.toString());
                b.commit();
                if (purchaseUpdatesResponse.isMore()) {
                    com.bionicpanda.aquapets.utilities.LogUtil.d("Initiating Another Purchase Updates with offset: " + offset.toString());
                    PurchasingManager.initiatePurchaseUpdatesRequest(offset);
                }
                break;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Boolean bool) {
        CurrencyShopActivity currencyShopActivity;
        super.onPostExecute(bool);
        if (bool.booleanValue()) {
            currencyShopActivity = this.f236a.b;
            currencyShopActivity.b();
        }
    }
}
