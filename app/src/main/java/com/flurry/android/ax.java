package com.flurry.android;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import java.util.List;

/* loaded from: classes.dex */
final class ax implements gj {
    private static final String p = ax.class.getSimpleName();

    ax() {
    }

    @Override // com.flurry.android.gj
    public final boolean a(Context context, gl glVar) {
        List<String> bI;
        boolean z;
        if (glVar == null) {
            return false;
        }
        String O = glVar.O();
        if (TextUtils.isEmpty(O) || (bI = glVar.bI()) == null) {
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        String packageName = context.getPackageName();
        boolean z2 = true;
        for (String str : bI) {
            if (TextUtils.isEmpty(O) || packageManager == null || TextUtils.isEmpty(packageName) || TextUtils.isEmpty(str)) {
                z = false;
            } else if (-1 == packageManager.checkPermission(str, packageName)) {
                cy.d(p, O + ": package=\"" + packageName + "\": AndroidManifest.xml should include uses-permission node with android:name=\"" + str + "\"");
                z = false;
            } else {
                String str2 = O + ": package=\"" + packageName + "\": AndroidManifest.xml has uses-permission node with android:name=\"" + str + "\"";
                z = true;
            }
            z2 = !z ? false : z2;
        }
        return z2;
    }
}
