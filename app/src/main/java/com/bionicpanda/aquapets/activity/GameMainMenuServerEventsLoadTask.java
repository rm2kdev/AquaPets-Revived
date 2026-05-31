package com.bionicpanda.aquapets.activity;

import android.content.Context;
import android.os.AsyncTask;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
class GameMainMenuServerEventsLoadTask extends AsyncTask<Object, Integer, Object> {

    /* renamed from: a, reason: collision with root package name */
    WeakReference<Context> f245a;
    WeakReference<GameMainMenuActivity> b;
    ConcurrentHashMap<String, com.bionicpanda.aquapets.servercommunication.ServerEvent> c;

    private GameMainMenuServerEventsLoadTask() {
    }

    public void a(Context context, GameMainMenuActivity gameMainMenuActivity, ConcurrentHashMap<String, com.bionicpanda.aquapets.servercommunication.ServerEvent> concurrentHashMap) {
        this.f245a = new WeakReference<>(context);
        this.b = new WeakReference<>(gameMainMenuActivity);
        this.c = new ConcurrentHashMap<>(concurrentHashMap);
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object... objArr) {
        PlayerData playerData;
        ConcurrentHashMap concurrentHashMap;
        com.bionicpanda.aquapets.utilities.LogUtil.a("****************", new Object[0]);
        com.bionicpanda.aquapets.utilities.LogUtil.a("SET UP UI IN BACKGROUND", new Object[0]);
        com.bionicpanda.aquapets.utilities.LogUtil.a("****************", new Object[0]);
        com.bionicpanda.aquapets.utilities.LogUtil.c("EVENT REGISTRY LENGTH:" + this.c.size() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.c.values().size());
        Iterator<Map.Entry<String, com.bionicpanda.aquapets.servercommunication.ServerEvent>> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            com.bionicpanda.aquapets.servercommunication.ServerEvent value = it.next().getValue();
            com.bionicpanda.aquapets.utilities.LogUtil.c("EVENT = " + value.toString());
            value.a(this.f245a.get());
            if (!value.a()) {
                value.a((com.bionicpanda.aquapets.servercommunication.ServerEventListener) this.b.get());
                concurrentHashMap = this.b.get().aR;
                concurrentHashMap.put(value.f331a, value);
            }
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a("*******************", new Object[0]);
        com.bionicpanda.aquapets.utilities.LogUtil.a("MOVING TO SET UP UI", new Object[0]);
        com.bionicpanda.aquapets.utilities.LogUtil.a("*******************", new Object[0]);
        this.b.get().aC();
        BPApplication bPApplication = (BPApplication) this.b.get().getApplication();
        playerData = GameMainMenuActivity.playerData;
        bPApplication.b(playerData);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onProgressUpdate(Integer... numArr) {
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object obj) {
    }
}
