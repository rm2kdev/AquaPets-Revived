package com.flurry.android;

import com.bionicpanda.aquapets.game.PlayerData;

/* loaded from: classes.dex */
class es implements IAppCloudModule {
    private static es gw;
    private static String p = "FlurryAgent";
    private String aA;
    private String gu = PlayerData.csf;
    private volatile boolean gv;

    static synchronized es aW() {
        es esVar;
        synchronized (es.class) {
            if (gw == null) {
                gw = new es();
            }
            esVar = gw;
        }
        return esVar;
    }

    private es() {
    }

    final void a(en enVar) {
        if (!this.gv) {
            this.aA = enVar.aA;
            this.gv = true;
        }
        FlurryAppCloud.g(this.aA);
    }

    final boolean isInitialized() {
        return this.gv;
    }

    public final void setPushToken(String str) {
        if (!str.equals(null) || !str.equals("NP")) {
            cy.e(p, "setting push token.");
            if (str.length() > 0) {
                this.gu = str;
                return;
            }
            return;
        }
        if (str.equals("NP")) {
            this.gu = str;
        }
    }

    @Override // com.flurry.android.IAppCloudModule
    public String getPushToken() {
        cy.e(p, "getting push token.");
        return this.gu;
    }

    @Override // com.flurry.android.IAppCloudModule
    public String getLastUserId() {
        return et.aZ();
    }
}
