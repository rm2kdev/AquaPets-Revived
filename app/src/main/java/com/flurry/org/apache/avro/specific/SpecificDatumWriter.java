package com.flurry.org.apache.avro.specific;

import com.flurry.org.apache.avro.Schema;
import com.flurry.org.apache.avro.generic.GenericDatumWriter;
import com.flurry.org.apache.avro.io.Encoder;

/* loaded from: classes.dex */
public class SpecificDatumWriter<T> extends GenericDatumWriter<T> {
    public SpecificDatumWriter() {
        super(SpecificData.get());
    }

    public SpecificDatumWriter(Class<T> cls) {
        super(SpecificData.get().getSchema(cls), SpecificData.get());
    }

    public SpecificDatumWriter(Schema schema) {
        super(schema, SpecificData.get());
    }

    protected SpecificDatumWriter(Schema schema, SpecificData specificData) {
        super(schema, specificData);
    }

    protected SpecificDatumWriter(SpecificData specificData) {
        super(specificData);
    }

    @Override // com.flurry.org.apache.avro.generic.GenericDatumWriter
    protected void writeEnum(Schema schema, Object obj, Encoder encoder) {
        if (!(obj instanceof Enum)) {
            super.writeEnum(schema, obj, encoder);
        } else {
            encoder.writeEnum(((Enum) obj).ordinal());
        }
    }
}
