package com.flurry.android;

import java.io.File;
import java.io.FilenameFilter;

/* loaded from: classes.dex */
final class fs implements FilenameFilter {
    fs() {
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str.startsWith(".flurryagent.");
    }
}
