package com.flurry.android;

import android.content.Context;
import android.text.TextUtils;
import com.bionicpanda.aquapets.game.PlayerData;
import com.flurry.android.caching.CachingManager;

/* loaded from: classes.dex */
public class FlurryAppCloud {
    private static String bt = "appcloud.flurry.com";
    private static String bu = "appcloud-node-stage.corp.flurry.com";
    private static String p = "FlurryAgent";
    private static CachingManager bv = null;
    private static CacheSyncManager bw = null;
    private static fk bx = null;
    private static r by = null;
    private static at g = null;
    private static az f = null;
    private static dc h = null;
    private static CacheSearchData bz = null;
    private static CacheSearchItemsData bA = null;
    private static boolean bB = true;
    private static boolean bC = false;
    private static es bD = es.aW();

    static void d(Context context, String str) {
        g = new at(context, str);
        f = new az(context, str);
        h = new dc(context, str);
        bz = new CacheSearchData(context, str);
        bA = new CacheSearchItemsData(context, str);
        bw.a();
        bw.synchronize();
    }

    static Object a(gn gnVar) {
        switch (ez.gI[gnVar.ordinal()]) {
            case 1:
                return g;
            case 2:
                return f;
            case 3:
                return h;
            case 4:
                return bz;
            case 5:
                return bA;
            default:
                return null;
        }
    }

    static CachingManager C() {
        return bv;
    }

    static CacheSyncManager D() {
        return bw;
    }

    static fk E() {
        return bx;
    }

    static r F() {
        return by;
    }

    public static void printDB() {
        bw.toStringAndPrint();
        AppCloudSearch.toStringAndPrint();
    }

    public static void synchronize() {
        bw.synchronize();
    }

    static void G() {
        if (by != null) {
            by.start();
        }
    }

    static void H() {
        if (by != null) {
            by.stop();
        }
    }

    static void g(String str) {
        FlurryAppCloudRequestManager.g(str);
    }

    public static void setAppCloudServerToStaging(boolean z) {
        if (!z) {
            bB = true;
        } else {
            bB = false;
        }
    }

    static String I() {
        return bB ? bt : bu;
    }

    public static void initAppCloudModule(Context context) {
        if (context == null) {
            try {
                cy.d(p, "Context passed to getAppCloud was null.");
            } catch (Throwable th) {
                cy.b(p, PlayerData.csf, th);
                return;
            }
        }
        if (!bC) {
            if (!bD.isInitialized()) {
                cy.c(p, "Initializing Flurry AppCloud");
                en enVar = new en();
                enVar.aA = FlurryAgent.y();
                es.aW().a(enVar);
                cy.c(p, "Flurry AppCloud initialized");
            }
            bC = true;
        }
        bx = new fk();
        by = new r();
        bv = new CachingManager(context);
        bw = new CacheSyncManager();
        et.g(context);
        FlurryWallet.g(context);
        String aZ = et.aZ();
        if (!TextUtils.isEmpty(aZ)) {
            d(context, aZ);
        }
    }

    public static String getPushToken() {
        return bD.getPushToken();
    }

    public static void setPushToken(String str) {
        if (!str.equals(null) || !str.equals("NP")) {
            cy.e(p, "setting push token.");
            if (str.length() > 0) {
                bD.setPushToken(str);
                return;
            }
            return;
        }
        if (str.equals("NP")) {
            bD.setPushToken(str);
        }
    }
}
