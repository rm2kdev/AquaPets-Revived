package com.flurry.org.apache.avro.generic;

import com.facebook.android.R;
import com.flurry.org.apache.avro.AvroTypeException;
import com.flurry.org.apache.avro.Schema;
import com.flurry.org.apache.avro.io.DatumWriter;
import com.flurry.org.apache.avro.io.Encoder;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class GenericDatumWriter<D> implements DatumWriter<D> {
    private final GenericData data;
    private Schema root;

    public GenericDatumWriter() {
        this(GenericData.get());
    }

    protected GenericDatumWriter(GenericData genericData) {
        this.data = genericData;
    }

    public GenericDatumWriter(Schema schema) {
        this();
        setSchema(schema);
    }

    protected GenericDatumWriter(Schema schema, GenericData genericData) {
        this(genericData);
        setSchema(schema);
    }

    public GenericData getData() {
        return this.data;
    }

    @Override // com.flurry.org.apache.avro.io.DatumWriter
    public void setSchema(Schema schema) {
        this.root = schema;
    }

    @Override // com.flurry.org.apache.avro.io.DatumWriter
    public void write(D d, Encoder encoder) {
        write(this.root, d, encoder);
    }

    /* renamed from: com.flurry.org.apache.avro.generic.GenericDatumWriter$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$avro$Schema$Type = new int[Schema.Type.values().length];

        static {
            try {
                $SwitchMap$org$apache$avro$Schema$Type[Schema.Type.RECORD.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$org$apache$avro$Schema$Type[Schema.Type.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$org$apache$avro$Schema$Type[Schema.Type.ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$org$apache$avro$Schema$Type[Schema.Type.MAP.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$org$apache$avro$Schema$Type[Schema.Type.UNION.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$org$apache$avro$Schema$Type[Schema.Type.FIXED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$org$apache$avro$Schema$Type[Schema.Type.STRING.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$org$apache$avro$Schema$Type[Schema.Type.BYTES.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$org$apache$avro$Schema$Type[Schema.Type.INT.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$org$apache$avro$Schema$Type[Schema.Type.LONG.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$org$apache$avro$Schema$Type[Schema.Type.FLOAT.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$org$apache$avro$Schema$Type[Schema.Type.DOUBLE.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$org$apache$avro$Schema$Type[Schema.Type.BOOLEAN.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$org$apache$avro$Schema$Type[Schema.Type.NULL.ordinal()] = 14;
            } catch (NoSuchFieldError e14) {
            }
        }
    }

    protected void write(Schema schema, Object obj, Encoder encoder) {
        try {
            switch (AnonymousClass1.$SwitchMap$org$apache$avro$Schema$Type[schema.getType().ordinal()]) {
                case 1:
                    writeRecord(schema, obj, encoder);
                    return;
                case 2:
                    writeEnum(schema, obj, encoder);
                    return;
                case 3:
                    writeArray(schema, obj, encoder);
                    return;
                case 4:
                    writeMap(schema, obj, encoder);
                    return;
                case 5:
                    int resolveUnion = resolveUnion(schema, obj);
                    encoder.writeIndex(resolveUnion);
                    write(schema.getTypes().get(resolveUnion), obj, encoder);
                    return;
                case R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                    writeFixed(schema, obj, encoder);
                    return;
                case 7:
                    writeString(schema, obj, encoder);
                    return;
                case 8:
                    writeBytes(obj, encoder);
                    return;
                case 9:
                    encoder.writeInt(((Number) obj).intValue());
                    return;
                case 10:
                    encoder.writeLong(((Long) obj).longValue());
                    return;
                case 11:
                    encoder.writeFloat(((Float) obj).floatValue());
                    return;
                case 12:
                    encoder.writeDouble(((Double) obj).doubleValue());
                    return;
                case 13:
                    encoder.writeBoolean(((Boolean) obj).booleanValue());
                    return;
                case 14:
                    encoder.writeNull();
                    return;
                default:
                    error(schema, obj);
                    return;
            }
        } catch (NullPointerException e) {
            throw npe(e, " of " + schema.getFullName());
        }
    }

    protected NullPointerException npe(NullPointerException nullPointerException, String str) {
        NullPointerException nullPointerException2 = new NullPointerException(nullPointerException.getMessage() + str);
        Throwable cause = nullPointerException.getCause();
        Throwable th = nullPointerException;
        if (cause != null) {
            th = nullPointerException.getCause();
        }
        nullPointerException2.initCause(th);
        return nullPointerException2;
    }

    protected void writeRecord(Schema schema, Object obj, Encoder encoder) {
        Object recordState = this.data.getRecordState(obj, schema);
        for (Schema.Field field : schema.getFields()) {
            try {
                write(field.schema(), this.data.getField(obj, field.name(), field.pos(), recordState), encoder);
            } catch (NullPointerException e) {
                throw npe(e, " in field " + field.name());
            }
        }
    }

    protected void writeEnum(Schema schema, Object obj, Encoder encoder) {
        encoder.writeEnum(schema.getEnumOrdinal(obj.toString()));
    }

    protected void writeArray(Schema schema, Object obj, Encoder encoder) {
        Schema elementType = schema.getElementType();
        long arraySize = getArraySize(obj);
        encoder.writeArrayStart();
        encoder.setItemCount(arraySize);
        Iterator<? extends Object> arrayElements = getArrayElements(obj);
        while (arrayElements.hasNext()) {
            encoder.startItem();
            write(elementType, arrayElements.next(), encoder);
        }
        encoder.writeArrayEnd();
    }

    protected int resolveUnion(Schema schema, Object obj) {
        return this.data.resolveUnion(schema, obj);
    }

    protected long getArraySize(Object obj) {
        return ((Collection) obj).size();
    }

    protected Iterator<? extends Object> getArrayElements(Object obj) {
        return ((Collection) obj).iterator();
    }

    protected void writeMap(Schema schema, Object obj, Encoder encoder) {
        Schema valueType = schema.getValueType();
        int mapSize = getMapSize(obj);
        encoder.writeMapStart();
        encoder.setItemCount(mapSize);
        for (Map.Entry<Object, Object> entry : getMapEntries(obj)) {
            encoder.startItem();
            writeString(entry.getKey(), encoder);
            write(valueType, entry.getValue(), encoder);
        }
        encoder.writeMapEnd();
    }

    protected int getMapSize(Object obj) {
        return ((Map) obj).size();
    }

    protected Iterable<Map.Entry<Object, Object>> getMapEntries(Object obj) {
        return ((Map) obj).entrySet();
    }

    protected void writeString(Schema schema, Object obj, Encoder encoder) {
        writeString(obj, encoder);
    }

    protected void writeString(Object obj, Encoder encoder) {
        encoder.writeString((CharSequence) obj);
    }

    protected void writeBytes(Object obj, Encoder encoder) {
        encoder.writeBytes((ByteBuffer) obj);
    }

    protected void writeFixed(Schema schema, Object obj, Encoder encoder) {
        encoder.writeFixed(((GenericFixed) obj).bytes(), 0, schema.getFixedSize());
    }

    private void error(Schema schema, Object obj) {
        throw new AvroTypeException("Not a " + schema + ": " + obj);
    }
}
