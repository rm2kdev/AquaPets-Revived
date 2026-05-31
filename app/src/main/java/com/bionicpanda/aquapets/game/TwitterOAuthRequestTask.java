package com.bionicpanda.aquapets.game;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;

/* loaded from: classes.dex */
public class TwitterOAuthRequestTask extends AsyncTask<Void, Void, Void> {

    /* renamed from: a, reason: collision with root package name */
    private Context f268a;
    private PlayerAchievementDefinition.a.e b;
    private PlayerAchievementDefinition.a.d c;

    public TwitterOAuthRequestTask(Context context, a.a.TextureLoader textureLoaderVar, a.a.TextureAtlas textureAtlasVar) {
        this.f268a = context;
        this.c = dVar;
        this.b = eVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void doInBackground(Void... voidArr) {
        try {
            com.bionicpanda.aquapets.utilities.LogUtil.a("Retrieving request token from Google servers", new Object[0]);
            String a2 = this.b.a(this.c, "aquapets://callback");
            com.bionicpanda.aquapets.utilities.LogUtil.a("Popping a browser with the authorize URL : " + a2, new Object[0]);
            this.f268a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(a2)).setFlags(1610612740));
            return null;
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("Error during OAUth retrieve request token: " + e.toString(), new Object[0]);
            return null;
        }
    }
}
