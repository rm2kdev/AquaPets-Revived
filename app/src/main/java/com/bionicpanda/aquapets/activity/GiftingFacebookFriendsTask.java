package com.bionicpanda.aquapets.activity;

import android.os.AsyncTask;
import android.widget.ProgressBar;
import java.util.Collections;
import org.json.JSONArray;

/* loaded from: classes.dex */
public class GiftingFacebookFriendsTask extends AsyncTask<Object, Object, Object> {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ GiftingActivity f248a;

    public CategoryAchievementDefinition(GiftingActivity giftingActivity) {
        this.f248a = giftingActivity;
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        ProgressBar progressBar;
        this.f248a.K = true;
        if (this.f248a.x == 2) {
            progressBar = this.f248a.v;
            progressBar.setVisibility(0);
        }
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object... objArr) {
        com.bionicpanda.aquapets.utilities.GiftingFacebookHelper aaVar;
        com.bionicpanda.aquapets.utilities.LogUtil.c("RUNNING FACEBOOK TASK");
        try {
            aaVar = this.f248a.B;
            JSONArray a2 = aaVar.a(0);
            com.bionicpanda.aquapets.utilities.LogUtil.c("GIFTING FACEBOOK DATA LENGTH: " + a2.length());
            com.bionicpanda.aquapets.game.InviteContactDirectory.a(a2, a2.length() < 50 ? false : false);
        } catch (Exception e) {
            e.printStackTrace();
            com.bionicpanda.aquapets.utilities.LogUtil.c("RUNNING FACEBOOK TASK ERROR");
            com.bionicpanda.aquapets.utilities.LogUtil.a(e);
        }
        publishProgress(new Object[0]);
        return null;
    }

    @Override // android.os.AsyncTask
    protected void onProgressUpdate(Object... objArr) {
        this.f248a.G = com.bionicpanda.aquapets.game.InviteContactDirectory.a(true);
        Collections.sort(this.f248a.G);
        this.f248a.H.a(this.f248a.G);
        this.f248a.setListAdapter(this.f248a.H);
        com.bionicpanda.aquapets.utilities.LogUtil.c("GIFTING FACEBOOK PROGRESS UPDATE: " + this.f248a.G.size());
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object obj) {
        this.f248a.b();
    }
}
