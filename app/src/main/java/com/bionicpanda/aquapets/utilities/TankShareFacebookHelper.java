package com.bionicpanda.aquapets.utilities;

import android.os.Bundle;
import com.bionicpanda.aquapets.activity.TankShareActivity;

/* loaded from: classes.dex */
public class TankShareFacebookHelper extends FacebookLoginHelper {
    private TankShareActivity d;

    public TankShareFacebookHelper(TankShareActivity tankShareActivity) {
        super(tankShareActivity);
        this.d = tankShareActivity;
    }

    @Override // com.bionicpanda.aquapets.utilities.FacebookLoginHelper
    public void a(Bundle bundle) {
        this.d.e();
    }
}
