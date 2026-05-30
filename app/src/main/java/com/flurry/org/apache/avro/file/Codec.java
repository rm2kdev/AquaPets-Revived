package com.flurry.org.apache.avro.file;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
abstract class Codec {
    abstract ByteBuffer compress(ByteBuffer byteBuffer);

    abstract ByteBuffer decompress(ByteBuffer byteBuffer);

    public abstract boolean equals(Object obj);

    abstract String getName();

    public abstract int hashCode();

    Codec() {
    }

    public String toString() {
        return getName();
    }
}
