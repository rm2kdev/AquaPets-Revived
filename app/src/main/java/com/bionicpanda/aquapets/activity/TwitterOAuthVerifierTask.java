package com.bionicpanda.aquapets.activity;

import android.os.AsyncTask;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.utilities.BPApplication;

/* loaded from: classes.dex */
class TwitterOAuthVerifierTask extends AsyncTask<String, Void, Void> {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ PrepareTwitterOAuthActivity f252a;

    TwitterOAuthVerifierTask(PrepareTwitterOAuthActivity prepareTwitterOAuthActivity) {
        this.f252a = prepareTwitterOAuthActivity;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void doInBackground(String... strArr) {
        a.a.oauth.HttpOAuthProvider bVar;
        a.a.a.a aVar;
        a.a.a.a aVar2;
        a.a.a.a aVar3;
        PlayerData playerData;
        PlayerData playerData2;
        PlayerData playerData3;
        String str;
        String str2;
        String str3;
        a.a.a.a aVar4;
        try {
            bVar = this.f252a.f;
            aVar = this.f252a.e;
            bVar.b(aVar, strArr[0]);
            aVar2 = this.f252a.e;
            String a2 = aVar2.a();
            aVar3 = this.f252a.e;
            String b = aVar3.b();
            playerData = PrepareTwitterOAuthActivity.g;
            playerData.setTwitterToken(a2);
            playerData2 = PrepareTwitterOAuthActivity.g;
            playerData2.setTwitterTokenSecret(b);
            BPApplication bPApplication = (BPApplication) this.f252a.getApplication();
            playerData3 = PrepareTwitterOAuthActivity.g;
            bPApplication.b(playerData3);
            str = this.f252a.h;
            if (!str.equalsIgnoreCase(PrepareTwitterOAuthActivity.c)) {
                str2 = this.f252a.h;
                if (!str2.equalsIgnoreCase(PrepareTwitterOAuthActivity.b)) {
                    str3 = this.f252a.h;
                    if (str3.equalsIgnoreCase(PrepareTwitterOAuthActivity.d)) {
                        SocialActivity.f179a = true;
                        SocialActivity.b = true;
                    }
                } else {
                    GameMainMenuActivity.Q = true;
                    GameMainMenuActivity.pendingRodPurchase = true;
                }
            } else {
                TankShareActivity.f186a = true;
                TankShareActivity.b = true;
            }
            GameMainMenuActivity.pendingRodPurchase = true;
            aVar4 = this.f252a.e;
            aVar4.a(a2, b);
            return null;
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("OAuth - Access Token Retrieval Error: " + e.toString(), new Object[0]);
            TankShareActivity.c = true;
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Void r2) {
        this.f252a.finish();
    }
}
