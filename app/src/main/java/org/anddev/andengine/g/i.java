package org.anddev.andengine.g;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes.dex */
public class i {
    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
