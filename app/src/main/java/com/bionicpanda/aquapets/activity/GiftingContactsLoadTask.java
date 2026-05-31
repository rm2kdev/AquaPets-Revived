package com.bionicpanda.aquapets.activity;

import android.os.AsyncTask;
import android.widget.ProgressBar;
import java.util.Collections;

/* loaded from: classes.dex */
public class GiftingContactsLoadTask extends AsyncTask<Object, Object, Object> {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ GiftingActivity f249a;

    public CategoryAchievementCatalog(GiftingActivity giftingActivity) {
        this.f249a = giftingActivity;
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        ProgressBar progressBar;
        this.f249a.K = true;
        progressBar = this.f249a.v;
        progressBar.setVisibility(0);
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object... objArr) {
        com.bionicpanda.aquapets.game.InviteContactDirectory.a(this.f249a.getContentResolver(), this.f249a.getApplicationContext().checkCallingOrSelfPermission("android.permission.SEND_SMS") == 0);
        return null;
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object obj) {
        ProgressBar progressBar;
        this.f249a.K = false;
        progressBar = this.f249a.v;
        progressBar.setVisibility(4);
        this.f249a.E = com.bionicpanda.aquapets.game.InviteContactDirectory.a(false);
        Collections.sort(this.f249a.E);
        this.f249a.I.a(this.f249a.E);
    }
}
