package com.bionicpanda.aquapets.activity;

import android.os.AsyncTask;
import com.amazon.inapp.purchasing.PurchaseResponse;
import com.bionicpanda.aquapets.activity.CurrencyShopActivity;

/* loaded from: classes.dex */
class AmazonPurchaseTask extends AsyncTask<PurchaseResponse, Void, Boolean> {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f235a;

    private AmazonPurchaseTask(c cVar) {
        this.f235a = cVar;
    }

    /* synthetic */ AmazonPurchaseTask(c cVar, CurrencyShopActivity.AnonymousClass1 anonymousClass1) {
        this(cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Incorrect condition in loop: B:15:0x006f */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Boolean doInBackground(com.amazon.inapp.purchasing.PurchaseResponse... r9) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bionicpanda.aquapets.activity.AmazonPurchaseTask.doInBackground(com.amazon.inapp.purchasing.PurchaseResponse[]):java.lang.Boolean");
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
