package com.tinidream.ngage;

import com.bionicpanda.aquapets.game.PlayerData;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class f {
    public static void a(String str, WeakReference weakReference, int i, boolean z) {
        try {
            String str2 = nGage.getInstance().n.c;
            ((m) weakReference.get()).a(i);
            ((m) weakReference.get()).f = n.enLoading;
            if (str == null || str.equals(PlayerData.csf)) {
                if (i != 0) {
                    ((m) weakReference.get()).a(i);
                    ((m) weakReference.get()).a();
                    return;
                }
                return;
            }
            int identifier = nGage.getInstance().d.getResources().getIdentifier(str, "drawable", nGage.getInstance().d.getApplicationContext().getPackageName());
            if (identifier != 0) {
                ((m) weakReference.get()).a(identifier);
                ((m) weakReference.get()).a();
                return;
            }
            if (str.contains("http:") || str.contains("https:")) {
                String substring = str.substring(0, str.lastIndexOf("/") + 1);
                str = str.substring(str.lastIndexOf("/") + 1, str.length());
                nGage.log("Loading image from full URL" + str + "###" + substring);
                str2 = substring;
            }
            if (((m) weakReference.get()).f568a == null) {
                if (i != 0) {
                    ((m) weakReference.get()).a(i);
                    ((m) weakReference.get()).a();
                }
                new Thread(new d(weakReference, str2, str, false)).start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
