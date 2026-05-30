package com.google.ads;

import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public class al {
    static void a(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = (byte) (bArr[i] ^ 68);
        }
    }

    public static byte[] a(String str) {
        byte[] a2 = ap.a(str);
        if (a2.length != 32) {
            throw new am();
        }
        byte[] bArr = new byte[16];
        ByteBuffer.wrap(a2, 4, 16).get(bArr);
        a(bArr);
        return bArr;
    }

    public static byte[] a(byte[] bArr, String str) {
        if (bArr.length != 16) {
            throw new am();
        }
        try {
            byte[] a2 = ap.a(str);
            if (a2.length <= 16) {
                throw new am();
            }
            ByteBuffer allocate = ByteBuffer.allocate(a2.length);
            allocate.put(a2);
            allocate.flip();
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[a2.length - 16];
            allocate.get(bArr2);
            allocate.get(bArr3);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr2));
            return cipher.doFinal(bArr3);
        } catch (InvalidAlgorithmParameterException e) {
            throw new am(e);
        } catch (InvalidKeyException e2) {
            throw new am(e2);
        } catch (NoSuchAlgorithmException e3) {
            throw new am(e3);
        } catch (BadPaddingException e4) {
            throw new am(e4);
        } catch (IllegalBlockSizeException e5) {
            throw new am(e5);
        } catch (NoSuchPaddingException e6) {
            throw new am(e6);
        }
    }
}
