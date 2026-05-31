package com.bionicpanda.aquapets.activity;

import android.os.AsyncTask;
import com.bionicpanda.aquapets.game.SalesDataModel;
import com.bionicpanda.aquapets.utilities.BPApplication;

/* loaded from: classes.dex */
class SalesDataLoadTask extends AsyncTask<String, Void, Void> {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ BPLauncher f230a;

    private SalesDataLoadTask(BPLauncher bPLauncher) {
        this.f230a = bPLauncher;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void doInBackground(String... strArr) {
        this.f230a.o = SalesDataModel.fromJson(strArr[0]);
        boolean unused = BPLauncher.k = true;
        this.f230a.a((BPApplication) this.f230a.getApplication());
        this.f230a.runOnUiThread(new Runnable() { // from class: com.bionicpanda.aquapets.activity.SalesDataLoadTask.1
            @Override // java.lang.Runnable
            public void run() {
                SalesDataLoadTask.this.f230a.f();
            }
        });
        return null;
    }
}
