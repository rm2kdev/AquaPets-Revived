package com.flurry.org.apache.avro.specific;

import com.flurry.org.apache.avro.Schema;
import com.flurry.org.apache.avro.generic.GenericDatumReader;

/* loaded from: classes.dex */
public class SpecificDatumReader<T> extends GenericDatumReader<T> {
    public SpecificDatumReader() {
        this(null, null, SpecificData.get());
    }

    public SpecificDatumReader(Class<T> cls) {
        this(SpecificData.get().getSchema(cls));
    }

    public SpecificDatumReader(Schema schema) {
        this(schema, schema, SpecificData.get());
    }

    public SpecificDatumReader(Schema schema, Schema schema2) {
        this(schema, schema2, SpecificData.get());
    }

    public SpecificDatumReader(Schema schema, Schema schema2, SpecificData specificData) {
        super(schema, schema2, specificData);
    }

    public SpecificData getSpecificData() {
        return (SpecificData) getData();
    }

    @Override // com.flurry.org.apache.avro.generic.GenericDatumReader, com.flurry.org.apache.avro.io.DatumReader
    public void setSchema(Schema schema) {
        SpecificData specificData;
        Class cls;
        if (getExpected() == null && schema != null && schema.getType() == Schema.Type.RECORD && (cls = (specificData = getSpecificData()).getClass(schema)) != null && SpecificRecord.class.isAssignableFrom(cls)) {
            setExpected(specificData.getSchema(cls));
        }
        super.setSchema(schema);
    }

    @Override // com.flurry.org.apache.avro.generic.GenericDatumReader
    protected Object createEnum(String str, Schema schema) {
        Class cls = getSpecificData().getClass(schema);
        return cls == null ? super.createEnum(str, schema) : Enum.valueOf(cls, str);
    }
}
