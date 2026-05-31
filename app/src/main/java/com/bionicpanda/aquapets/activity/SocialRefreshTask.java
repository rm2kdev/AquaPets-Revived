package com.bionicpanda.aquapets.activity;

import android.os.AsyncTask;
import android.widget.RelativeLayout;

/* loaded from: classes.dex */
class SocialRefreshTask extends AsyncTask<Object, Integer, Object> {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ SocialActivity f254a;

    private SocialRefreshTask(SocialActivity socialActivity) {
        this.f254a = socialActivity;
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object... objArr) {
        this.f254a.x();
        return null;
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object obj) {
        RelativeLayout relativeLayout;
        relativeLayout = this.f254a.p;
        relativeLayout.setVisibility(8);
        boolean unused = SocialActivity.ao = false;
        this.f254a.d(false);
        this.f254a.setListAdapter(this.f254a.aD);
    }
}
