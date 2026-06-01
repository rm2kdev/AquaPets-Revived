package com.bionicpanda.aquapets.utilities;

import com.bionicpanda.aquapets.game.PlayerData;
import com.flurry.android.Constants;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
public class Sha1HashUtil {
    public static void a(BPApplication bPApplication, String str) {
    }

    public static void a(BPApplication bPApplication) {
    }

    public static String a(String[] strArr, String str) {
        return a((Object[]) strArr, str);
    }

    public static String a(Object[] objArr, String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < objArr.length; i++) {
                if (objArr[i] != null) {
                    sb.append(objArr[i].toString() + "|");
                } else {
                    sb.append("|");
                }
            }
            sb.append(str);
            LogUtil.b("complete = " + sb.toString());
            messageDigest.update(sb.toString().getBytes("US-ASCII"));
            return a(messageDigest.digest());
        } catch (UnsupportedEncodingException e) {
            LogUtil.a("ascii not a proper encoding???", new Object[0]);
            return PlayerData.csf;
        } catch (NoSuchAlgorithmException e2) {
            LogUtil.a("SHA-1 not a proper algorithm???", new Object[0]);
            return PlayerData.csf;
        }
    }

    private static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                hexString = "0" + hexString;
            }
            sb.append(hexString);
        }
        return sb.toString();
    }
}
