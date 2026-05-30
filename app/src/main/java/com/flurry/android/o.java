package com.flurry.android;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.flurry.org.apache.avro.file.DataFileConstants;
import com.tapjoy.TapjoyConstants;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
final class o {
    private static final Set<String> P;
    private static final String p = o.class.getName();

    o() {
    }

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(DataFileConstants.NULL_CODEC);
        hashSet.add("9774d56d682e549c");
        hashSet.add("dead00beef");
        P = Collections.unmodifiableSet(hashSet);
    }

    public static String a(Context context) {
        String str;
        DataOutputStream dataOutputStream;
        Throwable th;
        boolean z = false;
        if (context == null) {
            return null;
        }
        if (context == null) {
            str = null;
        } else {
            String string = Settings.Secure.getString(context.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID);
            if (!TextUtils.isEmpty(string)) {
                if (!P.contains(string.toLowerCase(Locale.US))) {
                    z = true;
                }
            }
            str = !z ? null : "AND" + string;
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        if (context == null) {
            return null;
        }
        String b = b(context);
        if (TextUtils.isEmpty(b)) {
            b = c(context);
            if (TextUtils.isEmpty(b)) {
                b = context == null ? null : "ID" + Long.toString(Double.doubleToLongBits(Math.random()) + (37 * (System.nanoTime() + (aw.j(context).hashCode() * 37))), 16);
            }
            if (context != null && !TextUtils.isEmpty(b)) {
                File fileStreamPath = context.getFileStreamPath(".flurryb.");
                if (an.a(fileStreamPath)) {
                    try {
                        dataOutputStream = new DataOutputStream(new FileOutputStream(fileStreamPath));
                    } catch (Throwable th2) {
                        th = th2;
                        dataOutputStream = null;
                        fl.a(dataOutputStream);
                        throw th;
                    }
                    try {
                        try {
                            dataOutputStream.writeInt(1);
                            dataOutputStream.writeUTF(b);
                            fl.a(dataOutputStream);
                        } catch (Throwable th3) {
                            th = th3;
                            fl.a(dataOutputStream);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        cy.a(6, p, "Error when saving phoneId", th);
                        fl.a(dataOutputStream);
                        return b;
                    }
                }
            }
        }
        return b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v3 */
    private static String b(Context context) {
        File fileStreamPath;
        DataInputStream dataInputStream;
        if (context != null && (fileStreamPath = context.getFileStreamPath(".flurryb.")) != null) {
            ?? exists = fileStreamPath.exists();
            try {
                if (exists != 0) {
                    try {
                        dataInputStream = new DataInputStream(new FileInputStream(fileStreamPath));
                    } catch (Throwable th) {
                        th = th;
                        dataInputStream = null;
                    }
                    try {
                        r0 = 1 == dataInputStream.readInt() ? dataInputStream.readUTF() : null;
                        fl.a(dataInputStream);
                    } catch (Throwable th2) {
                        th = th2;
                        cy.a(6, p, "Error when loading phoneId", th);
                        fl.a(dataInputStream);
                        return r0;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    private static String c(Context context) {
        File filesDir;
        String[] list;
        File fileStreamPath;
        DataInputStream dataInputStream;
        String str = null;
        if (context != null && (filesDir = context.getFilesDir()) != null && (list = filesDir.list(new fs())) != null && list.length != 0 && (fileStreamPath = context.getFileStreamPath(list[0])) != null) {
            ?? exists = fileStreamPath.exists();
            try {
                if (exists != 0) {
                    try {
                        dataInputStream = new DataInputStream(new FileInputStream(fileStreamPath));
                    } catch (Throwable th) {
                        th = th;
                        dataInputStream = null;
                    }
                    try {
                        if (46586 == dataInputStream.readUnsignedShort() && 2 == dataInputStream.readUnsignedShort()) {
                            dataInputStream.readUTF();
                            str = dataInputStream.readUTF();
                        }
                        fl.a(dataInputStream);
                    } catch (Throwable th2) {
                        th = th2;
                        cy.a(6, p, "Error when loading phoneId", th);
                        fl.a(dataInputStream);
                        return str;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return str;
    }
}
