package com.flurry.android;

import java.io.File;

/* loaded from: classes.dex */
final class an {
    private static String p = "FlurryAgent";

    private an() {
    }

    static boolean a(File file) {
        if (file == null) {
            return false;
        }
        File parentFile = file.getParentFile();
        if (!parentFile.mkdirs() && !parentFile.exists()) {
            cy.d(p, "Unable to create persistent dir: " + parentFile);
            return false;
        }
        return true;
    }
}
