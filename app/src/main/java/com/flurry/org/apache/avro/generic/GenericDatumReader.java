package com.flurry.org.apache.avro.generic;

import com.facebook.android.R;
import com.flurry.org.apache.avro.AvroRuntimeException;
import com.flurry.org.apache.avro.Schema;
import com.flurry.org.apache.avro.generic.GenericData;
import com.flurry.org.apache.avro.io.DatumReader;
import com.flurry.org.apache.avro.io.Decoder;
import com.flurry.org.apache.avro.io.DecoderFactory;
import com.flurry.org.apache.avro.io.ResolvingDecoder;
import com.flurry.org.apache.avro.util.Utf8;
import com.flurry.org.apache.avro.util.WeakIdentityHashMap;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class GenericDatumReader<D> implements DatumReader<D> {
    private static final ThreadLocal<Map<Schema, Map<Schema, ResolvingDecoder>>> RESOLVER_CACHE = new ThreadLocal<Map<Schema, Map<Schema, ResolvingDecoder>>>() { // from class: com.flurry.org.apache.avro.generic.GenericDatumReader.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public Map<Schema, Map<Schema, ResolvingDecoder>> initialValue() {
            return new WeakIdentityHashMap();
        }
    };
    private Schema actual;
    private final Thread creator;
    private ResolvingDecoder creatorResolver;
    private final GenericData data;
    private Schema expected;

    public GenericDatumReader() {
        this(null, null, GenericData.get());
    }

    public GenericDatumReader(Schema schema) {
        this(schema, schema, GenericData.get());
    }

    public GenericDatumReader(Schema schema, Schema schema2) {
        this(schema, schema2, GenericData.get());
    }

    protected GenericDatumReader(Schema schema, Schema schema2, GenericData genericData) {
        this.creatorResolver = null;
        this.actual = schema;
        this.expected = schema2;
        this.data = genericData;
        this.creator = Thread.currentThread();
    }

    public GenericData getData() {
        return this.data;
    }

    public Schema getSchema() {
        return this.actual;
    }

    @Override // com.flurry.org.apache.avro.io.DatumReader
    public void setSchema(Schema schema) {
        this.actual = schema;
        if (this.expected == null) {
            this.expected = this.actual;
        }
        this.creatorResolver = null;
    }

    public Schema getExpected() {
        return this.expected;
    }

    public void setExpected(Schema schema) {
        this.expected = schema;
        this.creatorResolver = null;
    }

    protected final ResolvingDecoder getResolver(Schema schema, Schema schema2) {
        Map<Schema, ResolvingDecoder> map;
        Thread currentThread = Thread.currentThread();
        if (currentThread == this.creator && this.creatorResolver != null) {
            return this.creatorResolver;
        }
        Map<Schema, ResolvingDecoder> map2 = RESOLVER_CACHE.get().get(schema);
        if (map2 == null) {
            map = new WeakIdentityHashMap<>();
            RESOLVER_CACHE.get().put(schema, map);
        } else {
            map = map2;
        }
        ResolvingDecoder resolvingDecoder = map.get(schema2);
        if (resolvingDecoder == null) {
            resolvingDecoder = DecoderFactory.get().resolvingDecoder(Schema.applyAliases(schema, schema2), schema2, null);
            map.put(schema2, resolvingDecoder);
        }
        if (currentThread == this.creator) {
            this.creatorResolver = resolvingDecoder;
            return resolvingDecoder;
        }
        return resolvingDecoder;
    }

    @Override // com.flurry.org.apache.avro.io.DatumReader
    public D read(D d, Decoder decoder) {
        ResolvingDecoder resolver = getResolver(this.actual, this.expected);
        resolver.configure(decoder);
        D d2 = (D) read(d, this.expected, resolver);
        resolver.drain();
        return d2;
    }

    /* renamed from: com.flurry.org.apache.avro.generic.GenericDatumReader$2, reason: invalid class name */
    /* synthetic */ class AnonymousClass2 {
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

    protected Object read(Object obj, Schema schema, ResolvingDecoder resolvingDecoder) {
        switch (AnonymousClass2.$SwitchMap$org$apache$avro$Schema$Type[schema.getType().ordinal()]) {
            case 1:
                return readRecord(obj, schema, resolvingDecoder);
            case 2:
                return readEnum(schema, resolvingDecoder);
            case 3:
                return readArray(obj, schema, resolvingDecoder);
            case 4:
                return readMap(obj, schema, resolvingDecoder);
            case 5:
                return read(obj, schema.getTypes().get(resolvingDecoder.readIndex()), resolvingDecoder);
            case R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                return readFixed(obj, schema, resolvingDecoder);
            case 7:
                return readString(obj, schema, resolvingDecoder);
            case 8:
                return readBytes(obj, resolvingDecoder);
            case 9:
                return readInt(obj, schema, resolvingDecoder);
            case 10:
                return Long.valueOf(resolvingDecoder.readLong());
            case 11:
                return Float.valueOf(resolvingDecoder.readFloat());
            case 12:
                return Double.valueOf(resolvingDecoder.readDouble());
            case 13:
                return Boolean.valueOf(resolvingDecoder.readBoolean());
            case 14:
                resolvingDecoder.readNull();
                return null;
            default:
                throw new AvroRuntimeException("Unknown type: " + schema);
        }
    }

    protected Object readRecord(Object obj, Schema schema, ResolvingDecoder resolvingDecoder) {
        Object newRecord = this.data.newRecord(obj, schema);
        Object recordState = this.data.getRecordState(newRecord, schema);
        for (Schema.Field field : resolvingDecoder.readFieldOrder()) {
            int pos = field.pos();
            String name = field.name();
            this.data.setField(newRecord, name, pos, read(obj != null ? this.data.getField(newRecord, name, pos, recordState) : null, field.schema(), resolvingDecoder), recordState);
        }
        return newRecord;
    }

    protected Object readEnum(Schema schema, Decoder decoder) {
        return createEnum(schema.getEnumSymbols().get(decoder.readEnum()), schema);
    }

    protected Object createEnum(String str, Schema schema) {
        return new GenericData.EnumSymbol(schema, str);
    }

    protected Object readArray(Object obj, Schema schema, ResolvingDecoder resolvingDecoder) {
        Schema elementType = schema.getElementType();
        long readArrayStart = resolvingDecoder.readArrayStart();
        long j = 0;
        if (readArrayStart <= 0) {
            return newArray(obj, 0, schema);
        }
        Object newArray = newArray(obj, (int) readArrayStart, schema);
        do {
            for (long j2 = 0; j2 < readArrayStart; j2++) {
                addToArray(newArray, j + j2, read(peekArray(newArray), elementType, resolvingDecoder));
            }
            j += readArrayStart;
            readArrayStart = resolvingDecoder.arrayNext();
        } while (readArrayStart > 0);
        return newArray;
    }

    protected Object peekArray(Object obj) {
        if (obj instanceof GenericArray) {
            return ((GenericArray) obj).peek();
        }
        return null;
    }

    protected void addToArray(Object obj, long j, Object obj2) {
        ((Collection) obj).add(obj2);
    }

    protected Object readMap(Object obj, Schema schema, ResolvingDecoder resolvingDecoder) {
        Schema valueType = schema.getValueType();
        long readMapStart = resolvingDecoder.readMapStart();
        Object newMap = newMap(obj, (int) readMapStart);
        if (readMapStart > 0) {
            do {
                for (int i = 0; i < readMapStart; i++) {
                    addToMap(newMap, readString(null, schema, resolvingDecoder), read(null, valueType, resolvingDecoder));
                }
                readMapStart = resolvingDecoder.mapNext();
            } while (readMapStart > 0);
        }
        return newMap;
    }

    protected void addToMap(Object obj, Object obj2, Object obj3) {
        ((Map) obj).put(obj2, obj3);
    }

    protected Object readFixed(Object obj, Schema schema, Decoder decoder) {
        GenericFixed genericFixed = (GenericFixed) this.data.createFixed(obj, schema);
        decoder.readFixed(genericFixed.bytes(), 0, schema.getFixedSize());
        return genericFixed;
    }

    @Deprecated
    protected Object createFixed(Object obj, Schema schema) {
        return this.data.createFixed(obj, schema);
    }

    @Deprecated
    protected Object createFixed(Object obj, byte[] bArr, Schema schema) {
        return this.data.createFixed(obj, bArr, schema);
    }

    @Deprecated
    protected Object newRecord(Object obj, Schema schema) {
        return this.data.newRecord(obj, schema);
    }

    protected Object newArray(Object obj, int i, Schema schema) {
        if (!(obj instanceof Collection)) {
            return new GenericData.Array(i, schema);
        }
        ((Collection) obj).clear();
        return obj;
    }

    protected Object newMap(Object obj, int i) {
        if (!(obj instanceof Map)) {
            return new HashMap(i);
        }
        ((Map) obj).clear();
        return obj;
    }

    protected Object readString(Object obj, Schema schema, Decoder decoder) {
        GenericData genericData = this.data;
        GenericData genericData2 = this.data;
        return "String".equals(schema.getProp("avro.java.string")) ? decoder.readString() : readString(obj, decoder);
    }

    protected Object readString(Object obj, Decoder decoder) {
        return decoder.readString(obj instanceof Utf8 ? (Utf8) obj : null);
    }

    protected Object createString(String str) {
        return new Utf8(str);
    }

    protected Object readBytes(Object obj, Decoder decoder) {
        return decoder.readBytes(obj instanceof ByteBuffer ? (ByteBuffer) obj : null);
    }

    protected Object readInt(Object obj, Schema schema, Decoder decoder) {
        return Integer.valueOf(decoder.readInt());
    }

    protected Object createBytes(byte[] bArr) {
        return ByteBuffer.wrap(bArr);
    }

    public static void skip(Schema schema, Decoder decoder) {
        switch (AnonymousClass2.$SwitchMap$org$apache$avro$Schema$Type[schema.getType().ordinal()]) {
            case 1:
                Iterator<Schema.Field> it = schema.getFields().iterator();
                while (it.hasNext()) {
                    skip(it.next().schema(), decoder);
                }
                return;
            case 2:
                decoder.readInt();
                return;
            case 3:
                Schema elementType = schema.getElementType();
                long skipArray = decoder.skipArray();
                while (true) {
                    long j = skipArray;
                    if (j > 0) {
                        for (long j2 = 0; j2 < j; j2++) {
                            skip(elementType, decoder);
                        }
                        skipArray = decoder.skipArray();
                    } else {
                        return;
                    }
                }
            case 4:
                Schema valueType = schema.getValueType();
                long skipMap = decoder.skipMap();
                while (true) {
                    long j3 = skipMap;
                    if (j3 > 0) {
                        for (long j4 = 0; j4 < j3; j4++) {
                            decoder.skipString();
                            skip(valueType, decoder);
                        }
                        skipMap = decoder.skipMap();
                    } else {
                        return;
                    }
                }
            case 5:
                skip(schema.getTypes().get(decoder.readIndex()), decoder);
                return;
            case R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                decoder.skipFixed(schema.getFixedSize());
                return;
            case 7:
                decoder.skipString();
                return;
            case 8:
                decoder.skipBytes();
                return;
            case 9:
                decoder.readInt();
                return;
            case 10:
                decoder.readLong();
                return;
            case 11:
                decoder.readFloat();
                return;
            case 12:
                decoder.readDouble();
                return;
            case 13:
                decoder.readBoolean();
                return;
            case 14:
                return;
            default:
                throw new RuntimeException("Unknown type: " + schema);
        }
    }
}
