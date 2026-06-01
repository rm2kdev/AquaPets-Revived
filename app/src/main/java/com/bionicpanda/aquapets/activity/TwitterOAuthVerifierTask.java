package com.bionicpanda.aquapets.activity;

import android.os.AsyncTask;
import com.bionicpanda.aquapets.stubs.SocialUnavailableHelper;

/** No-op; Twitter OAuth disabled in this build. */
class TwitterOAuthVerifierTask extends AsyncTask<String, Void, Void> {

    final PrepareTwitterOAuthActivity f252a;

    TwitterOAuthVerifierTask(PrepareTwitterOAuthActivity prepareTwitterOAuthActivity) {
        this.f252a = prepareTwitterOAuthActivity;
    }

    @Override
    protected Void doInBackground(String... strArr) {
        return null;
    }

    @Override
    protected void onPostExecute(Void r2) {
        SocialUnavailableHelper.showSocialUnavailable(this.f252a);
        this.f252a.finish();
    }
}
