package com.flurry.android;

import java.io.DataInput;
import java.io.DataOutput;

/* loaded from: classes.dex */
final class bl {
    private int dA;
    private int dB;
    private String dv;
    private long dw;
    private long dx;
    private int dy;
    private int dz;

    bl() {
    }

    bl(String str, long j, long j2, int i, int i2, int i3) {
        this.dv = str;
        this.dw = j;
        this.dx = j2;
        this.dz = i;
        this.dA = i2;
        this.dB = i3;
        this.dy = 0;
    }

    bl(DataInput dataInput) {
        this.dv = dataInput.readUTF();
        this.dw = dataInput.readLong();
        this.dx = dataInput.readLong();
        this.dy = dataInput.readInt();
        this.dz = dataInput.readInt();
        this.dA = dataInput.readInt();
        this.dB = dataInput.readInt();
    }

    final void a(DataOutput dataOutput) {
        dataOutput.writeUTF(this.dv);
        dataOutput.writeLong(this.dw);
        dataOutput.writeLong(this.dx);
        dataOutput.writeInt(this.dy);
        dataOutput.writeInt(this.dz);
        dataOutput.writeInt(this.dA);
        dataOutput.writeInt(this.dB);
    }

    public final bl aa() {
        bl blVar = new bl(this.dv, this.dw, this.dx, this.dz, this.dA, this.dB);
        blVar.dy = this.dy;
        return blVar;
    }

    public final String ab() {
        return this.dv;
    }

    public final int ac() {
        return this.dy;
    }

    public final void ad() {
        this.dy++;
    }

    public final int ae() {
        return this.dz;
    }

    public final int af() {
        return this.dA;
    }

    public final int ag() {
        return this.dB;
    }

    public final long ah() {
        return this.dx;
    }

    public final long ai() {
        return this.dw;
    }
}
