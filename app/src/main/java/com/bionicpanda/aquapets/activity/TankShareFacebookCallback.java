package com.bionicpanda.aquapets.activity;

import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.facebook.Request;
import com.facebook.Response;
import java.util.Date;

/* loaded from: classes.dex */
public class TankShareFacebookCallback implements Request.Callback {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ TankShareActivity f228a;

    public TankShareFacebookCallback(TankShareActivity tankShareActivity) {
        this.f228a = tankShareActivity;
    }

    @Override // com.facebook.Request.Callback
    public void onCompleted(Response response) {
        PlayerData playerData;
        PlayerData playerData2;
        PlayerData playerData3;
        boolean z = true;
        com.bionicpanda.aquapets.utilities.LogUtil.a("Facebook Upload complete" + response, new Object[0]);
        try {
            if (response.getGraphObject().getInnerJSONObject().isNull("error")) {
                Date date = new Date(System.currentTimeMillis());
                playerData = BPApplication.b();
                Date date2 = new Date(playerData.facebookLastPost);
                if ((date.getDate() <= date2.getDate() || date.getMonth() < date2.getMonth() || date.getYear() < date2.getYear()) && ((date.getMonth() <= date2.getMonth() || date.getYear() != date2.getYear()) && date.getYear() <= date2.getYear())) {
                    z = false;
                }
                if (z) {
                    playerData2 = BPApplication.b();
                    playerData2.facebookLastPost = System.currentTimeMillis();
                    playerData3 = BPApplication.b();
                    playerData3.facebookNumPosts++;
                }
                this.f228a.a(this.f228a.h);
                com.bionicpanda.aquapets.utilities.FlurryAnalytics.c("Facebook");
                return;
            }
            this.f228a.a(this.f228a.j);
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("JSON Error in response", new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.a("Error: " + e.getMessage(), new Object[0]);
            this.f228a.a(this.f228a.i);
        }
    }
}
