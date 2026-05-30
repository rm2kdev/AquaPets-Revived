package com.flurry.org.apache.avro.io;

import com.flurry.org.apache.avro.Schema;

/* loaded from: classes.dex */
public interface DatumWriter<D> {
    void setSchema(Schema schema);

    void write(D d, Encoder encoder);
}
