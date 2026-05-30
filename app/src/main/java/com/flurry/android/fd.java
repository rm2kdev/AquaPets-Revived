package com.flurry.android;

import android.app.Activity;
import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.util.SparseArray;
import android.util.SparseIntArray;

/* loaded from: classes.dex */
final class fd {
    private static final SparseArray<SparseIntArray> gM;
    private static final String gm = fd.class.getSimpleName();

    fd() {
    }

    static {
        SparseArray<SparseIntArray> sparseArray = new SparseArray<>();
        int bf = bf();
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(-1, bf);
        sparseIntArray.put(2, bf);
        sparseIntArray.put(3, bf);
        sparseIntArray.put(4, bf);
        sparseIntArray.put(1, 1);
        sparseIntArray.put(5, 5);
        sparseIntArray.put(7, 7);
        sparseIntArray.put(9, 9);
        sparseIntArray.put(10, 7);
        sparseArray.put(1, sparseIntArray);
        int i = n.SDK_INT >= 9 ? 6 : 0;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        sparseIntArray2.put(-1, i);
        sparseIntArray2.put(2, i);
        sparseIntArray2.put(3, i);
        sparseIntArray2.put(4, i);
        sparseIntArray2.put(0, 0);
        sparseIntArray2.put(5, 5);
        sparseIntArray2.put(6, 6);
        sparseIntArray2.put(8, 8);
        sparseIntArray2.put(10, 6);
        sparseArray.put(2, sparseIntArray2);
        gM = sparseArray;
    }

    public static void a(Activity activity, int i) {
        if (activity != null) {
            activity.setRequestedOrientation(i);
        }
    }

    public static int bf() {
        if (n.SDK_INT < 9) {
            return 1;
        }
        return 7;
    }

    public static boolean a(Activity activity, int i, boolean z) {
        int i2;
        if (activity == null) {
            return false;
        }
        int a2 = a(activity == null ? null : a(activity.getPackageManager(), activity.getComponentName()));
        if (!((a2 & 128) == 0 ? false : (a2 & 1024) != 0)) {
            if (activity == null) {
                i2 = -1;
            } else {
                SparseIntArray sparseIntArray = gM.get(activity.getResources().getConfiguration().orientation);
                i2 = sparseIntArray != null ? sparseIntArray.get(i, -1) : -1;
            }
            if (-1 == i2) {
                String str = "cannot set requested orientation without restarting activity, requestedOrientation = " + i;
                cy.d(gm, "cannot set requested orientation without restarting activity. It is recommended to add keyboardHidden|orientation|screenSize for android:configChanges attribute for activity: " + activity.getComponentName().getClassName());
                return false;
            }
            i = i2;
        }
        activity.setRequestedOrientation(i);
        return true;
    }

    public static ActivityInfo a(PackageManager packageManager, ComponentName componentName) {
        if (packageManager == null || componentName == null) {
            return null;
        }
        try {
            return packageManager.getActivityInfo(componentName, 0);
        } catch (PackageManager.NameNotFoundException e) {
            String str = "cannot find info for activity: " + componentName;
            return null;
        }
    }

    public static int a(ActivityInfo activityInfo) {
        if (activityInfo == null) {
            return 0;
        }
        int i = activityInfo.configChanges;
        if (activityInfo.applicationInfo.targetSdkVersion < 13) {
            return i | 3072;
        }
        return i;
    }
}
