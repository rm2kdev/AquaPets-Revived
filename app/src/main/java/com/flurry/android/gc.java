package com.flurry.android;

import android.text.TextUtils;
import java.io.DataInput;
import java.io.DataOutput;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class gc {
    private static List<String> ip = Arrays.asList("requested", "filled", "unfilled", "rendered", "clicked", "videoStart", "videoCompleted", "videoProgressed", "sentToUrl", "adClosed", "adWillClose", "renderFailed", "requestAdComponents", "urlVerified", "capExhausted", "capNotExhausted");
    private final Map<String, String> bj;
    private final String iq;
    private final boolean ir;
    private final long is;

    gc(String str, boolean z, long j, Map<String, String> map) {
        if (!ip.contains(str)) {
            cy.c("FlurryAgent", "AdEvent initialized with unrecognized type: " + str);
        }
        this.iq = str;
        this.ir = z;
        this.is = j;
        if (map == null) {
            this.bj = new HashMap();
        } else {
            this.bj = map;
        }
    }

    gc(DataInput dataInput) {
        this.iq = dataInput.readUTF();
        this.ir = dataInput.readBoolean();
        this.is = dataInput.readLong();
        this.bj = new HashMap();
        short readShort = dataInput.readShort();
        for (short s = 0; s < readShort; s = (short) (s + 1)) {
            this.bj.put(dataInput.readUTF(), dataInput.readUTF());
        }
    }

    final void a(DataOutput dataOutput) {
        dataOutput.writeUTF(this.iq);
        dataOutput.writeBoolean(this.ir);
        dataOutput.writeLong(this.is);
        dataOutput.writeShort(this.bj.size());
        for (Map.Entry<String, String> entry : this.bj.entrySet()) {
            dataOutput.writeUTF(entry.getKey());
            dataOutput.writeUTF(entry.getValue());
        }
    }

    final String getType() {
        return this.iq;
    }

    final boolean bD() {
        return this.ir;
    }

    final long bh() {
        return this.is;
    }

    final Map<String, String> getParams() {
        return this.bj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gc)) {
            return false;
        }
        gc gcVar = (gc) obj;
        if (TextUtils.equals(this.iq, gcVar.iq) && this.ir == gcVar.ir && this.is == gcVar.is) {
            if (this.bj == gcVar.bj) {
                return true;
            }
            if (this.bj != null && this.bj.equals(gcVar.bj)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = 17;
        if (this.iq != null) {
            i = this.iq.hashCode() | 17;
        }
        if (this.ir) {
            i |= 1;
        }
        int i2 = (int) (i | this.is);
        if (this.bj != null) {
            return i2 | this.bj.hashCode();
        }
        return i2;
    }
}
