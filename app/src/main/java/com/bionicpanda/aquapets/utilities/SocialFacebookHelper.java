package com.bionicpanda.aquapets.utilities;

import android.os.Bundle;
import com.bionicpanda.aquapets.activity.SocialActivity;

/* loaded from: classes.dex */
public class SocialFacebookHelper extends FacebookLoginHelper {
    private SocialActivity d;

    public SocialFacebookHelper(SocialActivity socialActivity) {
        super(socialActivity);
        this.d = socialActivity;
    }

    @Override // com.bionicpanda.aquapets.utilities.FacebookLoginHelper
    public void a(Bundle bundle) {
        if (!this.d.f()) {
            this.d.g();
        } else {
            this.d.c();
        }
    }
}
