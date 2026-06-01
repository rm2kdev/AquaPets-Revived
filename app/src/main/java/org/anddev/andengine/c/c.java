package org.anddev.andengine.c;

import android.os.Process;

/* loaded from: classes.dex */
class c extends Thread {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f596a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar) {
        super("UpdateThread");
        this.f596a = aVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        org.anddev.andengine.c.c_.a aVar;
        aVar = this.f596a.l;
        Process.setThreadPriority(aVar.g());
        while (true) {
            try {
                this.f596a.m();
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    org.anddev.andengine.g.c.a("UpdateThread interrupted. Don't worry - this Exception is most likely expected!", e);
                    interrupt();
                    return;
                }
                throw new RuntimeException(e);
            }
        }
    }
}
