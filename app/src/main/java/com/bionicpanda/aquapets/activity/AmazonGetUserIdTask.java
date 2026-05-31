package com.bionicpanda.aquapets.activity;

import android.content.Context;
import android.os.AsyncTask;
import com.amazon.inapp.purchasing.GetUserIdResponse;
import com.amazon.inapp.purchasing.Offset;
import com.amazon.inapp.purchasing.PurchasingManager;
import com.bionicpanda.aquapets.activity.CurrencyShopActivity;

/* loaded from: classes.dex */
class AmazonGetUserIdTask extends AsyncTask<GetUserIdResponse, Void, Boolean> {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ AmazonPurchasingObserver f233a;

    private AmazonGetUserIdTask(AmazonPurchasingObserver cVar) {
        this.f233a = cVar;
    }

    /* synthetic */ AmazonGetUserIdTask(AmazonPurchasingObserver cVar, CurrencyShopActivity.AnonymousClass1 anonymousClass1) {
        this(cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean doInBackground(GetUserIdResponse... getUserIdResponseArr) {
        CurrencyShopActivity currencyShopActivity;
        GetUserIdResponse getUserIdResponse = getUserIdResponseArr[0];
        if (getUserIdResponse.getUserIdRequestStatus() == GetUserIdResponse.GetUserIdRequestStatus.SUCCESSFUL) {
            String userId = getUserIdResponse.getUserId();
            currencyShopActivity = this.f233a.b;
            currencyShopActivity.a(userId);
            return true;
        }
        com.bionicpanda.aquapets.utilities.LogUtil.d("onGetUserIdResponse: Unable to get user ID.");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Boolean bool) {
        CurrencyShopActivity currencyShopActivity;
        CurrencyShopActivity currencyShopActivity2;
        super.onPostExecute(bool);
        if (bool.booleanValue()) {
            currencyShopActivity = this.f233a.b;
            Context applicationContext = currencyShopActivity.getApplicationContext();
            currencyShopActivity2 = this.f233a.b;
            PurchasingManager.initiatePurchaseUpdatesRequest(Offset.fromString(applicationContext.getSharedPreferences(currencyShopActivity2.a(), 0).getString("offset", Offset.BEGINNING.toString())));
        }
    }
}
