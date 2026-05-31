package com.bionicpanda.aquapets.utilities;

import android.os.Bundle;
import com.bionicpanda.aquapets.activity.GiftingActivity;
import com.bionicpanda.aquapets.game.PlayerData;

/* loaded from: classes.dex */
public class GiftingFacebookHelper extends FacebookLoginHelper {
    protected GiftingActivity d;

    public GiftingFacebookHelper(GiftingActivity giftingActivity) {
        super(giftingActivity);
        this.d = giftingActivity;
    }

    @Override // com.bionicpanda.aquapets.utilities.FacebookLoginHelper
    public void a(Bundle bundle) {
        GiftingActivity giftingActivity = this.d;
        giftingActivity.getClass();
        new com.bionicpanda.aquapets.activity.GiftingFacebookFriendsTask(giftingActivity).execute(new Object[0]);
        LogUtil.c(" FACEBOOK EXECUTE FB GIFTING TASK");
    }

    public String a(String str, String str2, String str3, byte[] bArr) {
        try {
            Bundle bundle = new Bundle();
            if (!StringUtil.a(str3)) {
                bundle.putString(com.bionicpanda.aquapets.servercommunication.ApiRequestTask.JSON_MESSAGE_TAG, str3);
            }
            a("http://bit.ly/ICWv9q", str3, str);
        } catch (Exception e) {
            LogUtil.c(String.format("ERROR: Error occurred during gifting. e=%s", e.toString()));
            LogUtil.a(e);
        }
        return PlayerData.csf;
    }
}
