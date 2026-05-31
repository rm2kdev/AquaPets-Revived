package com.bionicpanda.aquapets.activity;

import android.content.SharedPreferences;
import android.os.AsyncTask;
import com.amazon.inapp.purchasing.PurchaseResponse;
import com.amazon.inapp.purchasing.Receipt;

/* loaded from: classes.dex */
class AmazonPurchaseTask extends AsyncTask<PurchaseResponse, Void, Boolean> {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ AmazonPurchasingObserver f235a;

    private AmazonPurchaseTask(AmazonPurchasingObserver cVar) {
        this.f235a = cVar;
    }

    /* synthetic */ AmazonPurchaseTask(AmazonPurchasingObserver cVar, CurrencyShopActivity.AnonymousClass1 anonymousClass1) {
        this(cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean doInBackground(PurchaseResponse... purchaseResponseArr) {
        CurrencyShopActivity currencyShopActivity;
        SharedPreferences.Editor b;
        PurchaseResponse purchaseResponse = purchaseResponseArr[0];
        currencyShopActivity = this.f235a.b;
        if (!purchaseResponse.getUserId().equals(currencyShopActivity.a())) {
            return false;
        }
        switch (purchaseResponse.getPurchaseRequestStatus()) {
            case SUCCESSFUL:
            case ALREADY_ENTITLED:
                Receipt receipt = purchaseResponse.getReceipt();
                if (receipt == null) {
                    return false;
                }
                b = this.f235a.b();
                b.putBoolean(this.f235a.a(receipt.getSku()), true);
                b.commit();
                this.f235a.a(receipt);
                currencyShopActivity.grantAmazonPurchase(receipt.getSku());
                return true;
            case FAILED:
            case INVALID_SKU:
            default:
                com.bionicpanda.aquapets.utilities.LogUtil.d("PurchaseRequestStatus:" + purchaseResponse.getPurchaseRequestStatus());
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Boolean bool) {
        CurrencyShopActivity currencyShopActivity;
        super.onPostExecute(bool);
        if (bool.booleanValue()) {
            currencyShopActivity = this.f235a.b;
            currencyShopActivity.b();
        }
    }
}
