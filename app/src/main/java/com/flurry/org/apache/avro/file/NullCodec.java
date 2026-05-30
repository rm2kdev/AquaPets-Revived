package com.flurry.org.apache.avro.file;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
final class NullCodec extends Codec {
    private static final NullCodec INSTANCE = new NullCodec();
    public static final CodecFactory OPTION = new Option();

    NullCodec() {
    }

    class Option extends CodecFactory {
        Option() {
        }

        @Override // com.flurry.org.apache.avro.file.CodecFactory
        protected Codec createInstance() {
            return NullCodec.INSTANCE;
        }
    }

    @Override // com.flurry.org.apache.avro.file.Codec
    String getName() {
        return DataFileConstants.NULL_CODEC;
    }

    @Override // com.flurry.org.apache.avro.file.Codec
    ByteBuffer compress(ByteBuffer byteBuffer) {
        return byteBuffer;
    }

    @Override // com.flurry.org.apache.avro.file.Codec
    ByteBuffer decompress(ByteBuffer byteBuffer) {
        return byteBuffer;
    }

    @Override // com.flurry.org.apache.avro.file.Codec
    public boolean equals(Object obj) {
        return this == obj || getClass() == obj.getClass();
    }

    @Override // com.flurry.org.apache.avro.file.Codec
    public int hashCode() {
        return 2;
    }
}
