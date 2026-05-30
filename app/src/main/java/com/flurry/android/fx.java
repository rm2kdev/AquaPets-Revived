package com.flurry.android;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes.dex */
final class fx {
    private int dZ;
    private String ih;
    private Map<String, String> ii;
    private long ij;
    private boolean ik;
    private boolean il;
    private long im;

    public fx(int i, String str, Map<String, String> map, long j, boolean z) {
        this.dZ = i;
        this.ih = str;
        this.ii = map;
        this.ij = j;
        this.ik = z;
        if (this.ik) {
            this.il = false;
        } else {
            this.il = true;
        }
    }

    public final boolean bC() {
        return this.ik;
    }

    public final boolean isFinished() {
        return this.il;
    }

    public final boolean K(String str) {
        return this.ik && this.im == 0 && this.ih.equals(str);
    }

    public final void h(long j) {
        this.il = true;
        this.im = j - this.ij;
        cy.c("FlurryAgent", "Ended event '" + this.ih + "' (" + this.ij + ") after " + this.im + "ms");
    }

    public final void d(Map<String, String> map) {
        if (this.ii == null || this.ii.size() == 0) {
            this.ii = map;
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (this.ii.containsKey(entry.getKey())) {
                this.ii.remove(entry.getKey());
                this.ii.put(entry.getKey(), entry.getValue());
            } else {
                this.ii.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public final Map<String, String> getParameters() {
        return this.ii;
    }

    public final void e(Map<String, String> map) {
        this.ii = map;
    }

    public final byte[] getBytes() {
        DataOutputStream dataOutputStream;
        Throwable th;
        DataOutputStream dataOutputStream2;
        byte[] bArr;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeShort(this.dZ);
                dataOutputStream.writeUTF(this.ih);
                if (this.ii == null) {
                    dataOutputStream.writeShort(0);
                } else {
                    dataOutputStream.writeShort(this.ii.size());
                    for (Map.Entry<String, String> entry : this.ii.entrySet()) {
                        dataOutputStream.writeUTF(fl.sanitize(entry.getKey()));
                        dataOutputStream.writeUTF(fl.sanitize(entry.getValue()));
                    }
                }
                dataOutputStream.writeLong(this.ij);
                dataOutputStream.writeLong(this.im);
                dataOutputStream.flush();
                bArr = byteArrayOutputStream.toByteArray();
                fl.a(dataOutputStream);
            } catch (IOException e) {
                dataOutputStream2 = dataOutputStream;
                try {
                    bArr = new byte[0];
                    fl.a(dataOutputStream2);
                    return bArr;
                } catch (Throwable th2) {
                    th = th2;
                    dataOutputStream = dataOutputStream2;
                    fl.a(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                fl.a(dataOutputStream);
                throw th;
            }
        } catch (IOException e2) {
            dataOutputStream2 = null;
        } catch (Throwable th4) {
            dataOutputStream = null;
            th = th4;
        }
        return bArr;
    }
}
