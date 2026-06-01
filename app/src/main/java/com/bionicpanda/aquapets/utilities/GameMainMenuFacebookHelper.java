package com.bionicpanda.aquapets.utilities;

import android.os.Bundle;
import com.bionicpanda.aquapets.activity.GameMainMenuActivity;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.stubs.SocialUnavailableHelper;
import com.facebook.Request;

public class GameMainMenuFacebookHelper extends FacebookLoginHelper {
    private final GameMainMenuActivity d;

    public GameMainMenuFacebookHelper(GameMainMenuActivity gameMainMenuActivity) {
        super(gameMainMenuActivity);
        this.d = gameMainMenuActivity;
    }

    @Override
    public void a(Bundle bundle) {
        LogUtil.a("Facebook disabled in this build", new Object[0]);
        this.d.k();
    }

    public String a(String str, Request.Callback callback) {
        SocialUnavailableHelper.showSocialUnavailable(this.d);
        return PlayerData.csf;
    }

    public String a(String str, byte[] bArr, String str2, Request.Callback callback) {
        SocialUnavailableHelper.showSocialUnavailable(this.d);
        return PlayerData.csf;
    }
}
