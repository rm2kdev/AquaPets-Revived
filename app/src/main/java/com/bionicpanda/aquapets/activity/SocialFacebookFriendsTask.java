package com.bionicpanda.aquapets.activity;

import android.os.AsyncTask;
import android.widget.EditText;
import android.widget.RelativeLayout;
import com.bionicpanda.aquapets.utilities.SocialFacebookHelper;
import java.util.ArrayList;
import org.json.JSONArray;

/* loaded from: classes.dex */
class SocialFacebookFriendsTask extends AsyncTask<Object, Integer, Object> {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ SocialActivity f227a;

    SocialFacebookFriendsTask(SocialActivity socialActivity) {
        this.f227a = socialActivity;
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object... objArr) {
        ArrayList arrayList;
        com.bionicpanda.aquapets.utilities.LogUtil.c("RUNNING FACEBOOK TASK");
        try {
            SocialFacebookHelper facebookHelper = SocialActivity.af;
            JSONArray a2 = facebookHelper.a(0);
            ArrayList<String> a3 = com.bionicpanda.aquapets.game.InviteContactDirectory.a(a2, a2.length() < 50 ? false : false);
            arrayList = SocialActivity.as;
            arrayList.addAll(a3);
            com.bionicpanda.aquapets.utilities.LogUtil.c("ADDING FRIENDS " + a3);
        } catch (Exception e) {
            e.printStackTrace();
            com.bionicpanda.aquapets.utilities.LogUtil.c("RUNNING FACEBOOK TASK ERROR");
            com.bionicpanda.aquapets.utilities.LogUtil.a(e);
        }
        publishProgress(new Integer[0]);
        return null;
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object obj) {
        RelativeLayout relativeLayout;
        boolean z;
        EditText editText;
        relativeLayout = this.f227a.p;
        relativeLayout.setVisibility(8);
        boolean unused = SocialActivity.ao = false;
        this.f227a.d(true);
        if (SocialActivity.ParallaxLayer == 4) {
            z = SocialActivity.aE;
            if (z) {
                editText = this.f227a.Y;
                ArrayList unused2 = SocialActivity.aC = com.bionicpanda.aquapets.game.InviteContactDirectory.a(editText.getText().toString(), SocialActivity.ParallaxLayer == 4);
                this.f227a.aD = new SocialInviteContactAdapter(this.f227a);
            }
            this.f227a.setListAdapter(this.f227a.aD);
        }
        this.f227a.y();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onProgressUpdate(Integer... numArr) {
        RelativeLayout relativeLayout;
        if (SocialActivity.ParallaxLayer == 4) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("PROGRESS UPDATE SET LIST ADAPTER");
            relativeLayout = this.f227a.p;
            relativeLayout.setVisibility(8);
            boolean unused = SocialActivity.ao = false;
            this.f227a.d(true);
            this.f227a.setListAdapter(this.f227a.aD);
        }
    }
}
