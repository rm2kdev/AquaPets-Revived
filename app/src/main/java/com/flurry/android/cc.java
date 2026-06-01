package com.flurry.android;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class cc extends fp {
    private /* synthetic */ String ef;
    private /* synthetic */ InstallReceiver eg;

    cc(InstallReceiver installReceiver, String str) {
        this.eg = installReceiver;
        this.ef = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object] */
    @Override // com.flurry.android.fp
    public final void c() {
        File file;
        File file2;
        File file3;
        String b;
        FileOutputStream fileOutputStream = null;
        fileOutputStream = null;
        FileOutputStream fileOutputStream2 = null;
        fileOutputStream = null;
        try {
            try {
                file = this.eg.iz;
                File parentFile = file.getParentFile();
                String str = "dir is..." + parentFile.toString();
                if (parentFile.mkdirs() || parentFile.exists()) {
                    file2 = this.eg.iz;
                    FileOutputStream fileOutputStream3 = new FileOutputStream(file2);
                    try {
                        fileOutputStream3.write(this.ef.getBytes());
                        file3 = this.eg.iz;
                        b = InstallReceiver.b(file3);
                        for (Map.Entry<String, List<String>> entry : InstallReceiver.h(b).entrySet()) {
                            StringBuilder append = new StringBuilder().append("entry: ").append(entry.getKey()).append("=");
                            java.util.List<String> value = entry.getValue();
                            append.append(value).toString();
                            fileOutputStream2 = fileOutputStream3;
                        }
                        fl.a(fileOutputStream3);
                        fileOutputStream = fileOutputStream2;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream3;
                        fl.a(fileOutputStream);
                        throw th;
                    }
                } else {
                    cy.d("InstallReceiver", "Unable to create persistent dir: " + parentFile);
                    fl.a(null);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
