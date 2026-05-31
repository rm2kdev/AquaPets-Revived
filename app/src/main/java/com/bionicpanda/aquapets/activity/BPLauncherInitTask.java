package com.bionicpanda.aquapets.activity;

import android.os.AsyncTask;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.facebook.android.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
class BPLauncherInitTask extends AsyncTask<Object, Integer, Object> {

    /* renamed from: a, reason: collision with root package name */
    WeakReference<BPApplication> f224a;
    WeakReference<BPLauncher> b;

    private BPLauncherInitTask() {
    }

    public void a(BPApplication bPApplication, BPLauncher bPLauncher) {
        this.f224a = new WeakReference<>(bPApplication);
        this.b = new WeakReference<>(bPLauncher);
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object... objArr) {
        this.f224a.get().getResources();
        publishProgress(0);
        com.bionicpanda.aquapets.utilities.LogUtil.a("FISH DICTIONARY NULL AT THIS POINT:" + (this.f224a.get().getFishCatalog() == null), new Object[0]);
        this.f224a.get().getFishCatalog();
        com.bionicpanda.aquapets.utilities.LogUtil.a("FISH DICTIONARY NULL AT THIS POINT(LATER):" + (this.f224a.get().getFishCatalog() == null), new Object[0]);
        publishProgress(1);
        this.f224a.get().getRodCatalog();
        publishProgress(2);
        this.f224a.get().getBaitCatalog();
        publishProgress(3);
        this.f224a.get().getAchievementCatalog();
        publishProgress(4);
        this.f224a.get().getRodLootTableRegistry();
        this.f224a.get().getTankBackgroundCatalog();
        this.f224a.get().getTipCatalog();
        publishProgress(5);
        this.f224a.get().getFoodCatalog();
        this.f224a.get();
        BPApplication.b().initializeFishMetaData(this.f224a.get().getFishCatalog());
        publishProgress(6);
        this.f224a.get().v();
        this.f224a.get().r = true;
        this.f224a.get();
        Map<String, Integer> tank = BPApplication.b().getTank();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (String str : tank.keySet()) {
            com.bionicpanda.aquapets.game.FishDefinition a2 = this.f224a.get().getFishCatalog().a(str);
            int intValue = tank.get(str).intValue();
            for (int i2 = 0; i2 < intValue; i2++) {
                int i3 = i + a2.displaySize;
                this.f224a.get();
                if (i3 > BPApplication.b().getMaxTank()) {
                    arrayList.add(str);
                    arrayList2.add(Integer.valueOf(a2.displaySize));
                } else {
                    i += a2.displaySize;
                }
            }
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("REMOVING FISH: " + ((String) arrayList.get(i4)), new Object[0]);
            this.f224a.get();
            BPApplication.b().removeFishFromTank((String) arrayList.get(i4), ((Integer) arrayList2.get(i4)).intValue());
        }
        this.f224a.get();
        BPApplication.b().setTankContentsSize(i);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onProgressUpdate(Integer... numArr) {
        if (this.b != null && this.b.get() != null) {
            switch (numArr[0].intValue()) {
                case 0:
                    this.b.get().a("fish");
                    break;
                case 1:
                    this.b.get().a("rods");
                    break;
                case 2:
                    this.b.get().a("bait");
                    break;
                case 3:
                    this.b.get().a("achievements");
                    break;
                case 4:
                    this.b.get().a("tanks");
                    break;
                case 5:
                    this.b.get().a("food");
                    break;
                case R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                    this.b.get().a("gifts");
                    break;
            }
        }
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object obj) {
        if (this.b != null && this.b.get() != null) {
            this.b.get().b();
        }
    }
}
