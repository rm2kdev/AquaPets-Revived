package com.google.ads;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

/* loaded from: classes.dex */
public class ax {
    private static ax c = null;
    private BigInteger b = BigInteger.ONE;

    /* renamed from: a, reason: collision with root package name */
    private final BigInteger f413a = d();

    public static synchronized ax a() {
        ax axVar;
        synchronized (ax.class) {
            if (c == null) {
                c = new ax();
            }
            axVar = c;
        }
        return axVar;
    }

    public synchronized BigInteger b() {
        return this.f413a;
    }

    public synchronized BigInteger c() {
        BigInteger bigInteger;
        bigInteger = this.b;
        this.b = this.b.add(BigInteger.ONE);
        return bigInteger;
    }

    private ax() {
    }

    private static BigInteger d() {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            UUID randomUUID = UUID.randomUUID();
            messageDigest.update(a(randomUUID.getLeastSignificantBits()));
            messageDigest.update(a(randomUUID.getMostSignificantBits()));
            byte[] bArr = new byte[9];
            bArr[0] = 0;
            System.arraycopy(messageDigest.digest(), 0, bArr, 1, 8);
            return new BigInteger(bArr);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Cannot find MD5 message digest algorithm.");
        }
    }

    private static byte[] a(long j) {
        return BigInteger.valueOf(j).toByteArray();
    }
}
