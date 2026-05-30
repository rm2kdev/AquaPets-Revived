package com.flurry.org.apache.avro.io.parsing;

import com.facebook.android.R;
import com.flurry.org.apache.avro.AvroTypeException;
import com.flurry.org.apache.avro.Schema;
import com.flurry.org.apache.avro.io.BinaryEncoder;
import com.flurry.org.apache.avro.io.Encoder;
import com.flurry.org.apache.avro.io.EncoderFactory;
import com.flurry.org.apache.avro.io.parsing.Symbol;
import com.flurry.org.apache.avro.io.parsing.ValidatingGrammarGenerator;
import com.flurry.org.codehaus.jackson.JsonNode;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class ResolvingGrammarGenerator extends ValidatingGrammarGenerator {
    private static EncoderFactory factory = new EncoderFactory().configureBufferSize(32);

    public final Symbol generate(Schema schema, Schema schema2) {
        return Symbol.root(generate(schema, schema2, new HashMap()));
    }

    public Symbol generate(Schema schema, Schema schema2, Map<ValidatingGrammarGenerator.LitS, Symbol> map) {
        Schema.Type type = schema.getType();
        Schema.Type type2 = schema2.getType();
        if (type == type2) {
            switch (AnonymousClass1.$SwitchMap$org$apache$avro$Schema$Type[type.ordinal()]) {
                case 1:
                    return Symbol.NULL;
                case 2:
                    return Symbol.BOOLEAN;
                case 3:
                    return Symbol.INT;
                case 4:
                    return Symbol.LONG;
                case 5:
                    return Symbol.FLOAT;
                case R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                    return Symbol.DOUBLE;
                case 7:
                    return Symbol.STRING;
                case 8:
                    return Symbol.BYTES;
                case 9:
                    if (schema.getFullName().equals(schema2.getFullName()) && schema.getFixedSize() == schema2.getFixedSize()) {
                        return Symbol.seq(new Symbol.IntCheckAction(schema.getFixedSize()), Symbol.FIXED);
                    }
                    break;
                case 10:
                    if (schema.getFullName() == null || schema.getFullName().equals(schema2.getFullName())) {
                        return Symbol.seq(mkEnumAdjust(schema.getEnumSymbols(), schema2.getEnumSymbols()), Symbol.ENUM);
                    }
                    break;
                case 11:
                    return Symbol.seq(Symbol.repeat(Symbol.ARRAY_END, generate(schema.getElementType(), schema2.getElementType(), map)), Symbol.ARRAY_START);
                case 12:
                    return Symbol.seq(Symbol.repeat(Symbol.MAP_END, generate(schema.getValueType(), schema2.getValueType(), map), Symbol.STRING), Symbol.MAP_START);
                case 13:
                    return resolveRecords(schema, schema2, map);
                case 14:
                    return resolveUnion(schema, schema2, map);
                default:
                    throw new AvroTypeException("Unkown type for schema: " + type);
            }
        } else {
            if (type == Schema.Type.UNION) {
                return resolveUnion(schema, schema2, map);
            }
            switch (AnonymousClass1.$SwitchMap$org$apache$avro$Schema$Type[type2.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 7:
                case 8:
                case 10:
                case 11:
                case 12:
                case 13:
                    break;
                case 4:
                    switch (type) {
                        case INT:
                            return Symbol.resolve(super.generate(schema, map), Symbol.LONG);
                    }
                case 5:
                    switch (type) {
                        case INT:
                        case LONG:
                            return Symbol.resolve(super.generate(schema, map), Symbol.FLOAT);
                    }
                case R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                    switch (type) {
                        case INT:
                        case LONG:
                        case FLOAT:
                            return Symbol.resolve(super.generate(schema, map), Symbol.DOUBLE);
                    }
                case 9:
                default:
                    throw new RuntimeException("Unexpected schema type: " + type2);
                case 14:
                    int bestBranch = bestBranch(schema2, schema);
                    if (bestBranch >= 0) {
                        return Symbol.seq(new Symbol.UnionAdjustAction(bestBranch, generate(schema, schema2.getTypes().get(bestBranch), map)), Symbol.UNION);
                    }
                    break;
            }
        }
        return Symbol.error("Found " + schema.toString(true) + ", expecting " + schema2.toString(true));
    }

    private Symbol resolveUnion(Schema schema, Schema schema2, Map<ValidatingGrammarGenerator.LitS, Symbol> map) {
        List<Schema> types = schema.getTypes();
        int size = types.size();
        Symbol[] symbolArr = new Symbol[size];
        String[] strArr = new String[size];
        int i = 0;
        for (Schema schema3 : types) {
            symbolArr[i] = generate(schema3, schema2, map);
            strArr[i] = schema3.getFullName();
            i++;
        }
        return Symbol.seq(Symbol.alt(symbolArr, strArr), new Symbol.WriterUnionAction());
    }

    private Symbol resolveRecords(Schema schema, Schema schema2, Map<ValidatingGrammarGenerator.LitS, Symbol> map) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        LitS2 litS2 = new LitS2(schema, schema2);
        Symbol symbol = map.get(litS2);
        if (symbol == null) {
            List<Schema.Field> fields = schema.getFields();
            List<Schema.Field> fields2 = schema2.getFields();
            Schema.Field[] fieldArr = new Schema.Field[fields2.size()];
            int i6 = 0;
            int size = fields.size() + 1;
            Iterator<Schema.Field> it = fields.iterator();
            while (true) {
                i = i6;
                if (!it.hasNext()) {
                    break;
                }
                Schema.Field field = schema2.getField(it.next().name());
                if (field != null) {
                    i6 = i + 1;
                    fieldArr[i] = field;
                } else {
                    i6 = i;
                }
            }
            int i7 = i;
            int i8 = size;
            for (Schema.Field field2 : fields2) {
                if (schema.getField(field2.name()) != null) {
                    i4 = i8;
                    i5 = i7;
                } else {
                    if (field2.defaultValue() == null) {
                        Symbol error = Symbol.error("Found " + schema.toString(true) + ", expecting " + schema2.toString(true));
                        map.put(litS2, error);
                        return error;
                    }
                    fieldArr[i7] = field2;
                    i4 = i8 + 3;
                    i5 = i7 + 1;
                }
                i7 = i5;
                i8 = i4;
            }
            Symbol[] symbolArr = new Symbol[i8];
            int i9 = i8 - 1;
            symbolArr[i9] = new Symbol.FieldOrderAction(fieldArr);
            Symbol seq = Symbol.seq(symbolArr);
            map.put(litS2, seq);
            Iterator<Schema.Field> it2 = fields.iterator();
            while (true) {
                i2 = i9;
                if (!it2.hasNext()) {
                    break;
                }
                Schema.Field next = it2.next();
                Schema.Field field3 = schema2.getField(next.name());
                if (field3 == null) {
                    i3 = i2 - 1;
                    symbolArr[i3] = new Symbol.SkipAction(generate(next.schema(), next.schema(), map));
                } else {
                    i3 = i2 - 1;
                    symbolArr[i3] = generate(next.schema(), field3.schema(), map);
                }
                i9 = i3;
            }
            for (Schema.Field field4 : fields2) {
                if (schema.getField(field4.name()) == null) {
                    int i10 = i2 - 1;
                    symbolArr[i10] = new Symbol.DefaultStartAction(getBinary(field4.schema(), field4.defaultValue()));
                    int i11 = i10 - 1;
                    symbolArr[i11] = generate(field4.schema(), field4.schema(), map);
                    i2 = i11 - 1;
                    symbolArr[i2] = Symbol.DEFAULT_END_ACTION;
                }
            }
            return seq;
        }
        return symbol;
    }

    private static byte[] getBinary(Schema schema, JsonNode jsonNode) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BinaryEncoder binaryEncoder = factory.binaryEncoder(byteArrayOutputStream, null);
        encode(binaryEncoder, schema, jsonNode);
        binaryEncoder.flush();
        return byteArrayOutputStream.toByteArray();
    }

    public static void encode(Encoder encoder, Schema schema, JsonNode jsonNode) {
        byte[] bArr;
        switch (AnonymousClass1.$SwitchMap$org$apache$avro$Schema$Type[schema.getType().ordinal()]) {
            case 1:
                if (!jsonNode.isNull()) {
                    throw new AvroTypeException("Non-null default value for null type: " + jsonNode);
                }
                encoder.writeNull();
                return;
            case 2:
                if (!jsonNode.isBoolean()) {
                    throw new AvroTypeException("Non-boolean default for boolean: " + jsonNode);
                }
                encoder.writeBoolean(jsonNode.getBooleanValue());
                return;
            case 3:
                if (!jsonNode.isNumber()) {
                    throw new AvroTypeException("Non-numeric default value for int: " + jsonNode);
                }
                encoder.writeInt(jsonNode.getIntValue());
                return;
            case 4:
                if (!jsonNode.isNumber()) {
                    throw new AvroTypeException("Non-numeric default value for long: " + jsonNode);
                }
                encoder.writeLong(jsonNode.getLongValue());
                return;
            case 5:
                if (!jsonNode.isNumber()) {
                    throw new AvroTypeException("Non-numeric default value for float: " + jsonNode);
                }
                encoder.writeFloat((float) jsonNode.getDoubleValue());
                return;
            case R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                if (!jsonNode.isNumber()) {
                    throw new AvroTypeException("Non-numeric default value for double: " + jsonNode);
                }
                encoder.writeDouble(jsonNode.getDoubleValue());
                return;
            case 7:
                if (!jsonNode.isTextual()) {
                    throw new AvroTypeException("Non-string default value for string: " + jsonNode);
                }
                encoder.writeString(jsonNode.getTextValue());
                return;
            case 8:
                if (!jsonNode.isTextual()) {
                    throw new AvroTypeException("Non-string default value for bytes: " + jsonNode);
                }
                encoder.writeBytes(jsonNode.getTextValue().getBytes("ISO-8859-1"));
                return;
            case 9:
                if (!jsonNode.isTextual()) {
                    throw new AvroTypeException("Non-string default value for fixed: " + jsonNode);
                }
                byte[] bytes = jsonNode.getTextValue().getBytes("ISO-8859-1");
                if (bytes.length != schema.getFixedSize()) {
                    byte[] bArr2 = new byte[schema.getFixedSize()];
                    System.arraycopy(bytes, 0, bArr2, 0, schema.getFixedSize() > bytes.length ? bytes.length : schema.getFixedSize());
                    bArr = bArr2;
                } else {
                    bArr = bytes;
                }
                encoder.writeFixed(bArr);
                return;
            case 10:
                encoder.writeEnum(schema.getEnumOrdinal(jsonNode.getTextValue()));
                return;
            case 11:
                encoder.writeArrayStart();
                encoder.setItemCount(jsonNode.size());
                Schema elementType = schema.getElementType();
                Iterator<JsonNode> it = jsonNode.iterator();
                while (it.hasNext()) {
                    JsonNode next = it.next();
                    encoder.startItem();
                    encode(encoder, elementType, next);
                }
                encoder.writeArrayEnd();
                return;
            case 12:
                encoder.writeMapStart();
                encoder.setItemCount(jsonNode.size());
                Schema valueType = schema.getValueType();
                Iterator<String> fieldNames = jsonNode.getFieldNames();
                while (fieldNames.hasNext()) {
                    encoder.startItem();
                    String next2 = fieldNames.next();
                    encoder.writeString(next2);
                    encode(encoder, valueType, jsonNode.get(next2));
                }
                encoder.writeMapEnd();
                return;
            case 13:
                for (Schema.Field field : schema.getFields()) {
                    String name = field.name();
                    JsonNode jsonNode2 = jsonNode.get(name);
                    if (jsonNode2 == null) {
                        jsonNode2 = field.defaultValue();
                    }
                    if (jsonNode2 == null) {
                        throw new AvroTypeException("No default value for: " + name);
                    }
                    encode(encoder, field.schema(), jsonNode2);
                }
                return;
            case 14:
                encoder.writeIndex(0);
                encode(encoder, schema.getTypes().get(0), jsonNode);
                return;
            default:
                return;
        }
    }

    private static Symbol mkEnumAdjust(List<String> list, List<String> list2) {
        Object[] objArr = new Object[list.size()];
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < objArr.length) {
                int indexOf = list2.indexOf(list.get(i2));
                objArr[i2] = indexOf == -1 ? "No match for " + list.get(i2) : new Integer(indexOf);
                i = i2 + 1;
            } else {
                return new Symbol.EnumAdjustAction(list2.size(), objArr);
            }
        }
    }

    private static int bestBranch(Schema schema, Schema schema2) {
        int i = 0;
        Schema.Type type = schema2.getType();
        int i2 = 0;
        for (Schema schema3 : schema.getTypes()) {
            if (type == schema3.getType()) {
                if (type == Schema.Type.RECORD || type == Schema.Type.ENUM || type == Schema.Type.FIXED) {
                    String fullName = schema2.getFullName();
                    String fullName2 = schema3.getFullName();
                    if (fullName != null && fullName.equals(fullName2)) {
                        return i2;
                    }
                    if (fullName == fullName2 && type == Schema.Type.RECORD) {
                        return i2;
                    }
                } else {
                    return i2;
                }
            }
            i2++;
        }
        for (Schema schema4 : schema.getTypes()) {
            switch (type) {
                case INT:
                    switch (AnonymousClass1.$SwitchMap$org$apache$avro$Schema$Type[schema4.getType().ordinal()]) {
                        case 4:
                        case R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                            return i;
                    }
                case LONG:
                case FLOAT:
                    switch (AnonymousClass1.$SwitchMap$org$apache$avro$Schema$Type[schema4.getType().ordinal()]) {
                        case R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                            return i;
                    }
            }
            i++;
        }
        return -1;
    }

    class LitS2 extends ValidatingGrammarGenerator.LitS {
        public Schema expected;

        public LitS2(Schema schema, Schema schema2) {
            super(schema);
            this.expected = schema2;
        }

        @Override // com.flurry.org.apache.avro.io.parsing.ValidatingGrammarGenerator.LitS
        public boolean equals(Object obj) {
            if (!(obj instanceof LitS2)) {
                return false;
            }
            LitS2 litS2 = (LitS2) obj;
            return this.actual == litS2.actual && this.expected == litS2.expected;
        }

        @Override // com.flurry.org.apache.avro.io.parsing.ValidatingGrammarGenerator.LitS
        public int hashCode() {
            return super.hashCode() + this.expected.hashCode();
        }
    }
}
