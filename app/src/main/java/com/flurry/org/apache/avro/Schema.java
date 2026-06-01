package com.flurry.org.apache.avro;

import com.facebook.android.R;
import com.facebook.internal.ServerProtocol;
import com.flurry.org.apache.avro.file.DataFileConstants;
import com.flurry.org.codehaus.jackson.JsonFactory;
import com.flurry.org.codehaus.jackson.JsonGenerator;
import com.flurry.org.codehaus.jackson.JsonNode;
import com.flurry.org.codehaus.jackson.JsonParseException;
import com.flurry.org.codehaus.jackson.JsonParser;
import com.flurry.org.codehaus.jackson.map.ObjectMapper;
import com.flurry.org.codehaus.jackson.node.DoubleNode;
import com.tapjoy.TapjoyConstants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class Schema {
    private static final Set<String> FIELD_RESERVED;
    private static final int NO_HASHCODE = Integer.MIN_VALUE;
    static final Map<String, Type> PRIMITIVES;
    private static final Set<String> SCHEMA_RESERVED;
    private static final ThreadLocal<Set> SEEN_EQUALS;
    private static final ThreadLocal<Map> SEEN_HASHCODE;
    private static ThreadLocal<Boolean> validateNames;
    private final Type type;
    static final JsonFactory FACTORY = new JsonFactory();
    static final ObjectMapper MAPPER = new ObjectMapper(FACTORY);
    Props props = new Props(SCHEMA_RESERVED);
    int hashCode = NO_HASHCODE;

    static {
        FACTORY.enable(JsonParser.Feature.ALLOW_COMMENTS);
        FACTORY.setCodec(MAPPER);
        SCHEMA_RESERVED = new HashSet();
        Collections.addAll(SCHEMA_RESERVED, "doc", "fields", "items", TapjoyConstants.TJC_EVENT_IAP_NAME, "namespace", TapjoyConstants.TJC_DISPLAY_AD_SIZE, "symbols", "values", ServerProtocol.DIALOG_PARAM_TYPE);
        FIELD_RESERVED = new HashSet();
        Collections.addAll(FIELD_RESERVED, "default", "doc", TapjoyConstants.TJC_EVENT_IAP_NAME, "order", ServerProtocol.DIALOG_PARAM_TYPE);
        SEEN_EQUALS = new ThreadLocal<Set>() { // from class: com.flurry.org.apache.avro.Schema.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            public Set initialValue() {
                return new HashSet();
            }
        };
        SEEN_HASHCODE = new ThreadLocal<Map>() { // from class: com.flurry.org.apache.avro.Schema.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            public Map initialValue() {
                return new IdentityHashMap();
            }
        };
        PRIMITIVES = new HashMap();
        PRIMITIVES.put("string", Type.STRING);
        PRIMITIVES.put("bytes", Type.BYTES);
        PRIMITIVES.put("int", Type.INT);
        PRIMITIVES.put("long", Type.LONG);
        PRIMITIVES.put("float", Type.FLOAT);
        PRIMITIVES.put("double", Type.DOUBLE);
        PRIMITIVES.put("boolean", Type.BOOLEAN);
        PRIMITIVES.put(DataFileConstants.NULL_CODEC, Type.NULL);
        validateNames = new ThreadLocal<Boolean>() { // from class: com.flurry.org.apache.avro.Schema.3
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.lang.ThreadLocal
            public Boolean initialValue() {
                return true;
            }
        };
    }

    public enum Type {
        RECORD,
        ENUM,
        ARRAY,
        MAP,
        UNION,
        FIXED,
        STRING,
        BYTES,
        INT,
        LONG,
        FLOAT,
        DOUBLE,
        BOOLEAN,
        NULL;

        private String name = name().toLowerCase();

        Type() {
        }

        public String getName() {
            return this.name;
        }
    }

    Schema(Type type) {
        this.type = type;
    }

    public static Schema create(Type type) {
        switch (AnonymousClass4.$SwitchMap$org$apache$avro$Schema$Type[type.ordinal()]) {
            case 1:
                return new StringSchema();
            case 2:
                return new BytesSchema();
            case 3:
                return new IntSchema();
            case 4:
                return new LongSchema();
            case 5:
                return new FloatSchema();
            case R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                return new DoubleSchema();
            case 7:
                return new BooleanSchema();
            case 8:
                return new NullSchema();
            default:
                throw new AvroRuntimeException("Can't create a: " + type);
        }
    }

    final class Props extends LinkedHashMap<String, String> {
        private Set<String> reserved;

        public Props(Set<String> set) {
            super(1);
            this.reserved = set;
        }

        public void add(String str, String str2) {
            if (this.reserved.contains(str)) {
                throw new AvroRuntimeException("Can't set reserved property: " + str);
            }
            if (str2 == null) {
                throw new AvroRuntimeException("Can't set a property to null: " + str);
            }
            String str3 = get(str);
            if (str3 == null) {
                put(str, str2);
            } else if (!str3.equals(str2)) {
                throw new AvroRuntimeException("Can't overwrite property: " + str);
            }
        }

        public void write(JsonGenerator jsonGenerator) {
            for (Map.Entry<String, String> entry : entrySet()) {
                jsonGenerator.writeStringField(entry.getKey(), entry.getValue());
            }
        }
    }

    public synchronized String getProp(String str) {
        return this.props.get(str);
    }

    public synchronized void addProp(String str, String str2) {
        this.props.add(str, str2);
        this.hashCode = NO_HASHCODE;
    }

    public Map<String, String> getProps() {
        return Collections.unmodifiableMap(this.props);
    }

    public static Schema createRecord(List<Field> list) {
        Schema createRecord = createRecord(null, null, null, false);
        createRecord.setFields(list);
        return createRecord;
    }

    public static Schema createRecord(String str, String str2, String str3, boolean z) {
        return new RecordSchema(new Name(str, str3), str2, z);
    }

    public static Schema createEnum(String str, String str2, String str3, List<String> list) {
        return new EnumSchema(new Name(str, str3), str2, new LockableArrayList(list));
    }

    public static Schema createArray(Schema schema) {
        return new ArraySchema(schema);
    }

    public static Schema createMap(Schema schema) {
        return new MapSchema(schema);
    }

    public static Schema createUnion(List<Schema> list) {
        return new UnionSchema(new LockableArrayList(list));
    }

    public static Schema createFixed(String str, String str2, String str3, int i) {
        return new FixedSchema(new Name(str, str3), str2, i);
    }

    public Type getType() {
        return this.type;
    }

    public Field getField(String str) {
        throw new AvroRuntimeException("Not a record: " + this);
    }

    public List<Field> getFields() {
        throw new AvroRuntimeException("Not a record: " + this);
    }

    public void setFields(List<Field> list) {
        throw new AvroRuntimeException("Not a record: " + this);
    }

    public List<String> getEnumSymbols() {
        throw new AvroRuntimeException("Not an enum: " + this);
    }

    public int getEnumOrdinal(String str) {
        throw new AvroRuntimeException("Not an enum: " + this);
    }

    public boolean hasEnumSymbol(String str) {
        throw new AvroRuntimeException("Not an enum: " + this);
    }

    public String getName() {
        return this.type.name;
    }

    public String getDoc() {
        return null;
    }

    public String getNamespace() {
        throw new AvroRuntimeException("Not a named type: " + this);
    }

    public String getFullName() {
        return getName();
    }

    public void addAlias(String str) {
        throw new AvroRuntimeException("Not a named type: " + this);
    }

    public Set<String> getAliases() {
        throw new AvroRuntimeException("Not a named type: " + this);
    }

    public boolean isError() {
        throw new AvroRuntimeException("Not a record: " + this);
    }

    public Schema getElementType() {
        throw new AvroRuntimeException("Not an array: " + this);
    }

    public Schema getValueType() {
        throw new AvroRuntimeException("Not a map: " + this);
    }

    public List<Schema> getTypes() {
        throw new AvroRuntimeException("Not a union: " + this);
    }

    public Integer getIndexNamed(String str) {
        throw new AvroRuntimeException("Not a union: " + this);
    }

    public int getFixedSize() {
        throw new AvroRuntimeException("Not fixed: " + this);
    }

    public String toString() {
        return toString(false);
    }

    public String toString(boolean z) {
        try {
            StringWriter stringWriter = new StringWriter();
            JsonGenerator createJsonGenerator = FACTORY.createJsonGenerator(stringWriter);
            if (z) {
                createJsonGenerator.useDefaultPrettyPrinter();
            }
            toJson(new Names(), createJsonGenerator);
            createJsonGenerator.flush();
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AvroRuntimeException(e);
        }
    }

    void toJson(Names names, JsonGenerator jsonGenerator) {
        if (this.props.size() == 0) {
            jsonGenerator.writeString(getName());
            return;
        }
        jsonGenerator.writeStartObject();
        jsonGenerator.writeStringField(ServerProtocol.DIALOG_PARAM_TYPE, getName());
        this.props.write(jsonGenerator);
        jsonGenerator.writeEndObject();
    }

    void fieldsToJson(Names names, JsonGenerator jsonGenerator) {
        throw new AvroRuntimeException("Not a record: " + this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Schema)) {
            return false;
        }
        Schema schema = (Schema) obj;
        if (this.type != schema.type) {
            return false;
        }
        return equalCachedHash(schema) && this.props.equals(schema.props);
    }

    public final int hashCode() {
        if (this.hashCode == NO_HASHCODE) {
            this.hashCode = computeHash();
        }
        return this.hashCode;
    }

    int computeHash() {
        return getType().hashCode() + this.props.hashCode();
    }

    final boolean equalCachedHash(Schema schema) {
        return this.hashCode == schema.hashCode || this.hashCode == NO_HASHCODE || schema.hashCode == NO_HASHCODE;
    }

    public static class Field {
        private Set<String> aliases;
        private final JsonNode defaultValue;
        private final String doc;
        private final String name;
        private final Order order;
        private transient int position;
        private final Props props;
        private final Schema schema;

        public enum Order {
            ASCENDING,
            DESCENDING,
            IGNORE;

            private String name = name().toLowerCase();

            Order() {
            }
        }

        public Field(String str, Schema schema, String str2, JsonNode jsonNode) {
            this(str, schema, str2, jsonNode, Order.ASCENDING);
        }

        public Field(String str, Schema schema, String str2, JsonNode jsonNode, Order order) {
            this.position = -1;
            this.props = new Props(Schema.FIELD_RESERVED);
            this.name = Schema.validateName(str);
            this.schema = schema;
            this.doc = str2;
            this.defaultValue = jsonNode;
            this.order = order;
        }

        public String name() {
            return this.name;
        }

        public int pos() {
            return this.position;
        }

        public Schema schema() {
            return this.schema;
        }

        public String doc() {
            return this.doc;
        }

        public JsonNode defaultValue() {
            return this.defaultValue;
        }

        public Order order() {
            return this.order;
        }

        public synchronized String getProp(String str) {
            return this.props.get(str);
        }

        public synchronized void addProp(String str, String str2) {
            this.props.add(str, str2);
        }

        public Map<String, String> props() {
            return Collections.unmodifiableMap(this.props);
        }

        public void addAlias(String str) {
            if (this.aliases == null) {
                this.aliases = new LinkedHashSet();
            }
            this.aliases.add(str);
        }

        public Set<String> aliases() {
            return this.aliases == null ? Collections.emptySet() : Collections.unmodifiableSet(this.aliases);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Field)) {
                return false;
            }
            Field field = (Field) obj;
            return this.name.equals(field.name) && this.schema.equals(field.schema) && defaultValueEquals(field.defaultValue) && this.props.equals(field.props);
        }

        public int hashCode() {
            return this.name.hashCode() + this.schema.computeHash();
        }

        private boolean defaultValueEquals(JsonNode jsonNode) {
            if (this.defaultValue == null) {
                return jsonNode == null;
            }
            if (Double.isNaN(this.defaultValue.getValueAsDouble())) {
                return Double.isNaN(jsonNode.getValueAsDouble());
            }
            return this.defaultValue.equals(jsonNode);
        }

        public String toString() {
            return this.name + " type:" + this.schema.type + " pos:" + this.position;
        }
    }

    class Name {
        private final String full;
        private final String name;
        private final String space;

        public Name(String str, String str2) {
            if (str == null) {
                this.full = null;
                this.space = null;
                this.name = null;
                return;
            }
            int lastIndexOf = str.lastIndexOf(46);
            if (lastIndexOf < 0) {
                this.space = str2;
                this.name = Schema.validateName(str);
            } else {
                this.space = str.substring(0, lastIndexOf);
                this.name = Schema.validateName(str.substring(lastIndexOf + 1, str.length()));
            }
            this.full = this.space == null ? this.name : this.space + "." + this.name;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Name)) {
                return false;
            }
            Name name = (Name) obj;
            return this.full == null ? name.full == null : this.full.equals(name.full);
        }

        public int hashCode() {
            if (this.full == null) {
                return 0;
            }
            return this.full.hashCode();
        }

        public String toString() {
            return this.full;
        }

        public void writeName(Names names, JsonGenerator jsonGenerator) {
            if (this.name != null) {
                jsonGenerator.writeStringField(TapjoyConstants.TJC_EVENT_IAP_NAME, this.name);
            }
            if (this.space != null) {
                if (!this.space.equals(names.space())) {
                    jsonGenerator.writeStringField("namespace", this.space);
                }
                if (names.space() == null) {
                    names.space(this.space);
                }
            }
        }

        public String getQualified(String str) {
            return (this.space == null || this.space.equals(str)) ? this.name : this.full;
        }
    }

    abstract class NamedSchema extends Schema {
        Set<Name> aliases;
        final String doc;
        final Name name;

        public NamedSchema(Type type, Name name, String str) {
            super(type);
            this.name = name;
            this.doc = str;
            if (PRIMITIVES.containsKey(name.full)) {
                throw new AvroTypeException("Schemas may not be named after primitives: " + name.full);
            }
        }

        @Override // com.flurry.org.apache.avro.Schema
        public String getName() {
            return this.name.name;
        }

        @Override // com.flurry.org.apache.avro.Schema
        public String getDoc() {
            return this.doc;
        }

        @Override // com.flurry.org.apache.avro.Schema
        public String getNamespace() {
            return this.name.space;
        }

        @Override // com.flurry.org.apache.avro.Schema
        public String getFullName() {
            return this.name.full;
        }

        @Override // com.flurry.org.apache.avro.Schema
        public void addAlias(String str) {
            if (this.aliases == null) {
                this.aliases = new LinkedHashSet();
            }
            this.aliases.add(new Name(str, this.name.space));
        }

        @Override // com.flurry.org.apache.avro.Schema
        public Set<String> getAliases() {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (this.aliases != null) {
                Iterator<Name> it = this.aliases.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(it.next().full);
                }
            }
            return linkedHashSet;
        }

        public boolean writeNameRef(Names names, JsonGenerator jsonGenerator) {
            if (!equals(names.get((Object) this.name))) {
                if (this.name.name != null) {
                    names.put(this.name, (Schema) this);
                }
                return false;
            }
            jsonGenerator.writeString(this.name.getQualified(names.space()));
            return true;
        }

        public void writeName(Names names, JsonGenerator jsonGenerator) {
            this.name.writeName(names, jsonGenerator);
        }

        public boolean equalNames(NamedSchema namedSchema) {
            return this.name.equals(namedSchema.name);
        }

        @Override // com.flurry.org.apache.avro.Schema
        int computeHash() {
            return super.computeHash() + this.name.hashCode();
        }

        public void aliasesToJson(JsonGenerator jsonGenerator) {
            if (this.aliases != null && this.aliases.size() != 0) {
                jsonGenerator.writeFieldName("aliases");
                jsonGenerator.writeStartArray();
                Iterator<Name> it = this.aliases.iterator();
                while (it.hasNext()) {
                    jsonGenerator.writeString(it.next().getQualified(this.name.space));
                }
                jsonGenerator.writeEndArray();
            }
        }
    }

    class SeenPair {
        private Object s1;
        private Object s2;

        private SeenPair(Object obj, Object obj2) {
            this.s1 = obj;
            this.s2 = obj2;
        }

        public boolean equals(Object obj) {
            return this.s1 == ((SeenPair) obj).s1 && this.s2 == ((SeenPair) obj).s2;
        }

        public int hashCode() {
            return System.identityHashCode(this.s1) + System.identityHashCode(this.s2);
        }
    }

    class RecordSchema extends NamedSchema {
        private Map<String, Field> fieldMap;
        private List<Field> fields;
        private final boolean isError;

        public RecordSchema(Name name, String str, boolean z) {
            super(Type.RECORD, name, str);
            this.isError = z;
        }

        @Override // com.flurry.org.apache.avro.Schema
        public boolean isError() {
            return this.isError;
        }

        @Override // com.flurry.org.apache.avro.Schema
        public Field getField(String str) {
            if (this.fieldMap == null) {
                throw new AvroRuntimeException("Schema fields not set yet");
            }
            return this.fieldMap.get(str);
        }

        @Override // com.flurry.org.apache.avro.Schema
        public List<Field> getFields() {
            if (this.fields == null) {
                throw new AvroRuntimeException("Schema fields not set yet");
            }
            return this.fields;
        }

        @Override // com.flurry.org.apache.avro.Schema
        public void setFields(List<Field> list) {
            if (this.fields != null) {
                throw new AvroRuntimeException("Fields are already set");
            }
            this.fieldMap = new HashMap();
            LockableArrayList lockableArrayList = new LockableArrayList();
            int i = 0;
            for (Field field : list) {
                if (field.position != -1) {
                    throw new AvroRuntimeException("Field already used: " + field);
                }
                field.position = i;
                this.fieldMap.put(field.name(), field);
                lockableArrayList.add(field);
                i++;
            }
            this.fields = lockableArrayList.lock();
            this.hashCode = Schema.NO_HASHCODE;
        }

        @Override // com.flurry.org.apache.avro.Schema
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RecordSchema)) {
                return false;
            }
            RecordSchema recordSchema = (RecordSchema) obj;
            if (equalCachedHash(recordSchema) && equalNames(recordSchema) && this.props.equals(recordSchema.props)) {
                Set set = (Set) Schema.SEEN_EQUALS.get();
                SeenPair seenPair = new SeenPair(this, obj);
                if (set.contains(seenPair)) {
                    return true;
                }
                boolean isEmpty = set.isEmpty();
                try {
                    set.add(seenPair);
                    return this.fields.equals(((RecordSchema) obj).fields);
                } finally {
                    if (isEmpty) {
                        set.clear();
                    }
                }
            }
            return false;
        }

        @Override // com.flurry.org.apache.avro.Schema.NamedSchema, com.flurry.org.apache.avro.Schema
        int computeHash() {
            Map map = (Map) Schema.SEEN_HASHCODE.get();
            if (map.containsKey(this)) {
                return 0;
            }
            boolean isEmpty = map.isEmpty();
            try {
                map.put(this, this);
                return super.computeHash() + this.fields.hashCode();
            } finally {
                if (isEmpty) {
                    map.clear();
                }
            }
        }

        @Override // com.flurry.org.apache.avro.Schema
        void toJson(Names names, JsonGenerator jsonGenerator) {
            if (writeNameRef(names, jsonGenerator)) {
                return;
            }
            String str = names.space;
            jsonGenerator.writeStartObject();
            jsonGenerator.writeStringField(ServerProtocol.DIALOG_PARAM_TYPE, this.isError ? "error" : "record");
            writeName(names, jsonGenerator);
            names.space = this.name.space;
            if (getDoc() != null) {
                jsonGenerator.writeStringField("doc", getDoc());
            }
            jsonGenerator.writeFieldName("fields");
            fieldsToJson(names, jsonGenerator);
            this.props.write(jsonGenerator);
            aliasesToJson(jsonGenerator);
            jsonGenerator.writeEndObject();
            names.space = str;
        }

        @Override // com.flurry.org.apache.avro.Schema
        void fieldsToJson(Names names, JsonGenerator jsonGenerator) {
            jsonGenerator.writeStartArray();
            for (Field field : this.fields) {
                jsonGenerator.writeStartObject();
                jsonGenerator.writeStringField(TapjoyConstants.TJC_EVENT_IAP_NAME, field.name());
                jsonGenerator.writeFieldName(ServerProtocol.DIALOG_PARAM_TYPE);
                field.schema().toJson(names, jsonGenerator);
                if (field.doc() != null) {
                    jsonGenerator.writeStringField("doc", field.doc());
                }
                if (field.defaultValue() != null) {
                    jsonGenerator.writeFieldName("default");
                    jsonGenerator.writeTree(field.defaultValue());
                }
                if (field.order() != Field.Order.ASCENDING) {
                    jsonGenerator.writeStringField("order", field.order().name);
                }
                if (field.aliases != null && field.aliases.size() != 0) {
                    jsonGenerator.writeFieldName("aliases");
                    jsonGenerator.writeStartArray();
                    Iterator it = field.aliases.iterator();
                    while (it.hasNext()) {
                        jsonGenerator.writeString((String) it.next());
                    }
                    jsonGenerator.writeEndArray();
                }
                field.props.write(jsonGenerator);
                jsonGenerator.writeEndObject();
            }
            jsonGenerator.writeEndArray();
        }
    }

    class EnumSchema extends NamedSchema {
        private final Map<String, Integer> ordinals;
        private final List<String> symbols;

        public EnumSchema(Name name, String str, LockableArrayList<String> lockableArrayList) {
            super(Type.ENUM, name, str);
            this.symbols = lockableArrayList.lock();
            this.ordinals = new HashMap();
            Iterator<String> it = lockableArrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                String next = it.next();
                int i2 = i + 1;
                if (this.ordinals.put(Schema.validateName(next), Integer.valueOf(i)) != null) {
                    throw new SchemaParseException("Duplicate enum symbol: " + next);
                }
                i = i2;
            }
        }

        @Override // com.flurry.org.apache.avro.Schema
        public List<String> getEnumSymbols() {
            return this.symbols;
        }

        @Override // com.flurry.org.apache.avro.Schema
        public boolean hasEnumSymbol(String str) {
            return this.ordinals.containsKey(str);
        }

        @Override // com.flurry.org.apache.avro.Schema
        public int getEnumOrdinal(String str) {
            return this.ordinals.get(str).intValue();
        }

        @Override // com.flurry.org.apache.avro.Schema
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EnumSchema)) {
                return false;
            }
            EnumSchema enumSchema = (EnumSchema) obj;
            return equalCachedHash(enumSchema) && equalNames(enumSchema) && this.symbols.equals(enumSchema.symbols) && this.props.equals(enumSchema.props);
        }

        @Override // com.flurry.org.apache.avro.Schema.NamedSchema, com.flurry.org.apache.avro.Schema
        int computeHash() {
            return super.computeHash() + this.symbols.hashCode();
        }

        @Override // com.flurry.org.apache.avro.Schema
        void toJson(Names names, JsonGenerator jsonGenerator) {
            if (!writeNameRef(names, jsonGenerator)) {
                jsonGenerator.writeStartObject();
                jsonGenerator.writeStringField(ServerProtocol.DIALOG_PARAM_TYPE, "enum");
                writeName(names, jsonGenerator);
                if (getDoc() != null) {
                    jsonGenerator.writeStringField("doc", getDoc());
                }
                jsonGenerator.writeArrayFieldStart("symbols");
                Iterator<String> it = this.symbols.iterator();
                while (it.hasNext()) {
                    jsonGenerator.writeString(it.next());
                }
                jsonGenerator.writeEndArray();
                this.props.write(jsonGenerator);
                aliasesToJson(jsonGenerator);
                jsonGenerator.writeEndObject();
            }
        }
    }

    class ArraySchema extends Schema {
        private final Schema elementType;

        public ArraySchema(Schema schema) {
            super(Type.ARRAY);
            this.elementType = schema;
        }

        @Override // com.flurry.org.apache.avro.Schema
        public Schema getElementType() {
            return this.elementType;
        }

        @Override // com.flurry.org.apache.avro.Schema
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ArraySchema)) {
                return false;
            }
            ArraySchema arraySchema = (ArraySchema) obj;
            return equalCachedHash(arraySchema) && this.elementType.equals(arraySchema.elementType) && this.props.equals(arraySchema.props);
        }

        @Override // com.flurry.org.apache.avro.Schema
        int computeHash() {
            return super.computeHash() + this.elementType.computeHash();
        }

        @Override // com.flurry.org.apache.avro.Schema
        void toJson(Names names, JsonGenerator jsonGenerator) {
            jsonGenerator.writeStartObject();
            jsonGenerator.writeStringField(ServerProtocol.DIALOG_PARAM_TYPE, "array");
            jsonGenerator.writeFieldName("items");
            this.elementType.toJson(names, jsonGenerator);
            this.props.write(jsonGenerator);
            jsonGenerator.writeEndObject();
        }
    }

    class MapSchema extends Schema {
        private final Schema valueType;

        public MapSchema(Schema schema) {
            super(Type.MAP);
            this.valueType = schema;
        }

        @Override // com.flurry.org.apache.avro.Schema
        public Schema getValueType() {
            return this.valueType;
        }

        @Override // com.flurry.org.apache.avro.Schema
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MapSchema)) {
                return false;
            }
            MapSchema mapSchema = (MapSchema) obj;
            return equalCachedHash(mapSchema) && this.valueType.equals(mapSchema.valueType) && this.props.equals(mapSchema.props);
        }

        @Override // com.flurry.org.apache.avro.Schema
        int computeHash() {
            return super.computeHash() + this.valueType.computeHash();
        }

        @Override // com.flurry.org.apache.avro.Schema
        void toJson(Names names, JsonGenerator jsonGenerator) {
            jsonGenerator.writeStartObject();
            jsonGenerator.writeStringField(ServerProtocol.DIALOG_PARAM_TYPE, "map");
            jsonGenerator.writeFieldName("values");
            this.valueType.toJson(names, jsonGenerator);
            this.props.write(jsonGenerator);
            jsonGenerator.writeEndObject();
        }
    }

    class UnionSchema extends Schema {
        private final Map<String, Integer> indexByName;
        private final List<Schema> types;

        public UnionSchema(LockableArrayList<Schema> lockableArrayList) {
            super(Type.UNION);
            int i;
            String fullName;
            this.indexByName = new HashMap();
            this.types = lockableArrayList.lock();
            int i2 = 0;
            Iterator<Schema> it = lockableArrayList.iterator();
            do {
                i = i2;
                if (it.hasNext()) {
                    Schema next = it.next();
                    if (next.getType() == Type.UNION) {
                        throw new AvroRuntimeException("Nested union: " + this);
                    }
                    fullName = next.getFullName();
                    if (fullName == null) {
                        throw new AvroRuntimeException("Nameless in union:" + this);
                    }
                    i2 = i + 1;
                } else {
                    return;
                }
            } while (this.indexByName.put(fullName, Integer.valueOf(i)) == null);
            throw new AvroRuntimeException("Duplicate in union:" + fullName);
        }

        @Override // com.flurry.org.apache.avro.Schema
        public List<Schema> getTypes() {
            return this.types;
        }

        @Override // com.flurry.org.apache.avro.Schema
        public Integer getIndexNamed(String str) {
            return this.indexByName.get(str);
        }

        @Override // com.flurry.org.apache.avro.Schema
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UnionSchema)) {
                return false;
            }
            UnionSchema unionSchema = (UnionSchema) obj;
            return equalCachedHash(unionSchema) && this.types.equals(unionSchema.types) && this.props.equals(unionSchema.props);
        }

        @Override // com.flurry.org.apache.avro.Schema
        int computeHash() {
            int computeHash = super.computeHash();
            Iterator<Schema> it = this.types.iterator();
            while (true) {
                int i = computeHash;
                if (it.hasNext()) {
                    computeHash = it.next().computeHash() + i;
                } else {
                    return i;
                }
            }
        }

        @Override // com.flurry.org.apache.avro.Schema
        public void addProp(String str, String str2) {
            throw new AvroRuntimeException("Can't set properties on a union: " + this);
        }

        @Override // com.flurry.org.apache.avro.Schema
        void toJson(Names names, JsonGenerator jsonGenerator) {
            jsonGenerator.writeStartArray();
            Iterator<Schema> it = this.types.iterator();
            while (it.hasNext()) {
                it.next().toJson(names, jsonGenerator);
            }
            jsonGenerator.writeEndArray();
        }
    }

    class FixedSchema extends NamedSchema {
        private final int size;

        public FixedSchema(Name name, String str, int i) {
            super(Type.FIXED, name, str);
            if (i < 0) {
                throw new IllegalArgumentException("Invalid fixed size: " + i);
            }
            this.size = i;
        }

        @Override // com.flurry.org.apache.avro.Schema
        public int getFixedSize() {
            return this.size;
        }

        @Override // com.flurry.org.apache.avro.Schema
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FixedSchema)) {
                return false;
            }
            FixedSchema fixedSchema = (FixedSchema) obj;
            return equalCachedHash(fixedSchema) && equalNames(fixedSchema) && this.size == fixedSchema.size && this.props.equals(fixedSchema.props);
        }

        @Override // com.flurry.org.apache.avro.Schema.NamedSchema, com.flurry.org.apache.avro.Schema
        int computeHash() {
            return super.computeHash() + this.size;
        }

        @Override // com.flurry.org.apache.avro.Schema
        void toJson(Names names, JsonGenerator jsonGenerator) {
            if (!writeNameRef(names, jsonGenerator)) {
                jsonGenerator.writeStartObject();
                jsonGenerator.writeStringField(ServerProtocol.DIALOG_PARAM_TYPE, "fixed");
                writeName(names, jsonGenerator);
                if (getDoc() != null) {
                    jsonGenerator.writeStringField("doc", getDoc());
                }
                jsonGenerator.writeNumberField(TapjoyConstants.TJC_DISPLAY_AD_SIZE, this.size);
                this.props.write(jsonGenerator);
                aliasesToJson(jsonGenerator);
                jsonGenerator.writeEndObject();
            }
        }
    }

    class StringSchema extends Schema {
        public StringSchema() {
            super(Type.STRING);
        }
    }

    class BytesSchema extends Schema {
        public BytesSchema() {
            super(Type.BYTES);
        }
    }

    class IntSchema extends Schema {
        public IntSchema() {
            super(Type.INT);
        }
    }

    class LongSchema extends Schema {
        public LongSchema() {
            super(Type.LONG);
        }
    }

    class FloatSchema extends Schema {
        public FloatSchema() {
            super(Type.FLOAT);
        }
    }

    class DoubleSchema extends Schema {
        public DoubleSchema() {
            super(Type.DOUBLE);
        }
    }

    class BooleanSchema extends Schema {
        public BooleanSchema() {
            super(Type.BOOLEAN);
        }
    }

    class NullSchema extends Schema {
        public NullSchema() {
            super(Type.NULL);
        }
    }

    public class Parser {
        private Names names = new Names();
        private boolean validate = true;

        public Parser addTypes(Map<String, Schema> map) {
            Iterator<Schema> it = map.values().iterator();
            while (it.hasNext()) {
                this.names.add(it.next());
            }
            return this;
        }

        public Map<String, Schema> getTypes() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Schema schema : this.names.values()) {
                linkedHashMap.put(schema.getFullName(), schema);
            }
            return linkedHashMap;
        }

        public Parser setValidate(boolean z) {
            this.validate = z;
            return this;
        }

        public boolean getValidate() {
            return this.validate;
        }

        public Schema parse(File file) {
            return parse(Schema.FACTORY.createJsonParser(file));
        }

        public Schema parse(InputStream inputStream) {
            return parse(Schema.FACTORY.createJsonParser(inputStream));
        }

        public Schema parse(String str) {
            try {
                return parse(Schema.FACTORY.createJsonParser(new StringReader(str)));
            } catch (IOException e) {
                throw new SchemaParseException(e);
            }
        }

        private Schema parse(JsonParser jsonParser) {
            boolean booleanValue = ((Boolean) Schema.validateNames.get()).booleanValue();
            try {
                try {
                    Schema.validateNames.set(Boolean.valueOf(this.validate));
                    return Schema.parse(Schema.MAPPER.readTree(jsonParser), this.names);
                } catch (JsonParseException e) {
                    throw new SchemaParseException(e);
                }
            } finally {
                Schema.validateNames.set(Boolean.valueOf(booleanValue));
            }
        }
    }

    public static Schema parse(File file) {
        return new Parser().parse(file);
    }

    public static Schema parse(InputStream inputStream) {
        return new Parser().parse(inputStream);
    }

    public static Schema parse(String str) {
        return new Parser().parse(str);
    }

    public static Schema parse(String str, boolean z) {
        return new Parser().setValidate(z).parse(str);
    }

    class Names extends LinkedHashMap<Name, Schema> {
        private String space;

        public Names() {
        }

        public Names(String str) {
            this.space = str;
        }

        public String space() {
            return this.space;
        }

        public void space(String str) {
            this.space = str;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public Schema get(Object obj) {
            Name name;
            if (obj instanceof String) {
                Type type = Schema.PRIMITIVES.get((String) obj);
                if (type != null) {
                    return Schema.create(type);
                }
                name = new Name((String) obj, this.space);
            } else {
                name = (Name) obj;
            }
            return (Schema) super.get((Object) name);
        }

        public boolean contains(Schema schema) {
            return get((Object) ((NamedSchema) schema).name) != null;
        }

        public void add(Schema schema) {
            put(((NamedSchema) schema).name, schema);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public Schema put(Name name, Schema schema) {
            if (containsKey(name)) {
                throw new SchemaParseException("Can't redefine: " + name);
            }
            return (Schema) super.put((Names) name, (Name) schema);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String validateName(String str) {
        if (validateNames.get().booleanValue()) {
            int length = str.length();
            if (length == 0) {
                throw new SchemaParseException("Empty name");
            }
            char charAt = str.charAt(0);
            if (!Character.isLetter(charAt) && charAt != '_') {
                throw new SchemaParseException("Illegal initial character: " + str);
            }
            for (int i = 1; i < length; i++) {
                char charAt2 = str.charAt(i);
                if (!Character.isLetterOrDigit(charAt2) && charAt2 != '_') {
                    throw new SchemaParseException("Illegal character in: " + str);
                }
            }
        }
        return str;
    }

    static Schema parse(JsonNode jsonNode, Names names) {
        String str;
        Name name;
        Schema schema;
        Set<String> parseAliases;
        String str2 = null;
        if (jsonNode.isTextual()) {
            Schema schema2 = names.get((Object) jsonNode.getTextValue());
            if (schema2 == null) {
                throw new SchemaParseException("Undefined name: " + jsonNode);
            }
            return schema2;
        }
        if (jsonNode.isObject()) {
            String requiredText = getRequiredText(jsonNode, ServerProtocol.DIALOG_PARAM_TYPE, "No type");
            if (requiredText.equals("record") || requiredText.equals("error") || requiredText.equals("enum") || requiredText.equals("fixed")) {
                String optionalText = getOptionalText(jsonNode, "namespace");
                String optionalText2 = getOptionalText(jsonNode, "doc");
                if (optionalText == null) {
                    optionalText = names.space();
                }
                Name name2 = new Name(getRequiredText(jsonNode, TapjoyConstants.TJC_EVENT_IAP_NAME, "No name in schema"), optionalText);
                if (name2.space != null) {
                    String space = names.space();
                    names.space(name2.space);
                    str = space;
                    str2 = optionalText2;
                    name = name2;
                } else {
                    str = null;
                    str2 = optionalText2;
                    name = name2;
                }
            } else {
                str = null;
                name = null;
            }
            if (PRIMITIVES.containsKey(requiredText)) {
                schema = create(PRIMITIVES.get(requiredText));
            } else if (requiredText.equals("record") || requiredText.equals("error")) {
                ArrayList arrayList = new ArrayList();
                RecordSchema recordSchema = new RecordSchema(name, str2, requiredText.equals("error"));
                if (name != null) {
                    names.add(recordSchema);
                }
                JsonNode jsonNode2 = jsonNode.get("fields");
                if (jsonNode2 == null || !jsonNode2.isArray()) {
                    throw new SchemaParseException("Record has no fields: " + jsonNode);
                }
                Iterator<JsonNode> it = jsonNode2.iterator();
                while (it.hasNext()) {
                    JsonNode next = it.next();
                    String requiredText2 = getRequiredText(next, TapjoyConstants.TJC_EVENT_IAP_NAME, "No field name");
                    String optionalText3 = getOptionalText(next, "doc");
                    JsonNode jsonNode3 = next.get(ServerProtocol.DIALOG_PARAM_TYPE);
                    if (jsonNode3 == null) {
                        throw new SchemaParseException("No field type: " + next);
                    }
                    if (jsonNode3.isTextual() && names.get((Object) jsonNode3.getTextValue()) == null) {
                        throw new SchemaParseException(jsonNode3 + " is not a defined name. The type of the \"" + requiredText2 + "\" field must be a defined name or a {\"type\": ...} expression.");
                    }
                    Schema parse = parse(jsonNode3, names);
                    Field.Order order = Field.Order.ASCENDING;
                    JsonNode jsonNode4 = next.get("order");
                    if (jsonNode4 != null) {
                        order = Field.Order.valueOf(jsonNode4.getTextValue().toUpperCase());
                    }
                    JsonNode jsonNode5 = next.get("default");
                    if (jsonNode5 != null && ((Type.FLOAT.equals(parse.getType()) || Type.DOUBLE.equals(parse.getType())) && jsonNode5.isTextual())) {
                        jsonNode5 = new DoubleNode(Double.valueOf(jsonNode5.getTextValue()).doubleValue());
                    }
                    Field field = new Field(requiredText2, parse, optionalText3, jsonNode5, order);
                    Iterator<String> fieldNames = next.getFieldNames();
                    while (fieldNames.hasNext()) {
                        String next2 = fieldNames.next();
                        String textValue = next.get(next2).getTextValue();
                        if (!FIELD_RESERVED.contains(next2) && textValue != null) {
                            field.addProp(next2, textValue);
                        }
                    }
                    field.aliases = parseAliases(next);
                    arrayList.add(field);
                }
                recordSchema.setFields(arrayList);
                schema = recordSchema;
            } else if (requiredText.equals("enum")) {
                JsonNode jsonNode6 = jsonNode.get("symbols");
                if (jsonNode6 == null || !jsonNode6.isArray()) {
                    throw new SchemaParseException("Enum has no symbols: " + jsonNode);
                }
                LockableArrayList lockableArrayList = new LockableArrayList();
                Iterator<JsonNode> it2 = jsonNode6.iterator();
                while (it2.hasNext()) {
                    lockableArrayList.add(it2.next().getTextValue());
                }
                EnumSchema enumSchema = new EnumSchema(name, str2, lockableArrayList);
                if (name != null) {
                    names.add(enumSchema);
                }
                schema = enumSchema;
            } else if (requiredText.equals("array")) {
                JsonNode jsonNode7 = jsonNode.get("items");
                if (jsonNode7 == null) {
                    throw new SchemaParseException("Array has no items type: " + jsonNode);
                }
                schema = new ArraySchema(parse(jsonNode7, names));
            } else if (requiredText.equals("map")) {
                JsonNode jsonNode8 = jsonNode.get("values");
                if (jsonNode8 == null) {
                    throw new SchemaParseException("Map has no values type: " + jsonNode);
                }
                schema = new MapSchema(parse(jsonNode8, names));
            } else if (requiredText.equals("fixed")) {
                JsonNode jsonNode9 = jsonNode.get(TapjoyConstants.TJC_DISPLAY_AD_SIZE);
                if (jsonNode9 == null || !jsonNode9.isInt()) {
                    throw new SchemaParseException("Invalid or no size: " + jsonNode);
                }
                FixedSchema fixedSchema = new FixedSchema(name, str2, jsonNode9.getIntValue());
                if (name != null) {
                    names.add(fixedSchema);
                }
                schema = fixedSchema;
            } else {
                throw new SchemaParseException("Type not supported: " + requiredText);
            }
            Iterator<String> fieldNames2 = jsonNode.getFieldNames();
            while (fieldNames2.hasNext()) {
                String next3 = fieldNames2.next();
                String textValue2 = jsonNode.get(next3).getTextValue();
                if (!SCHEMA_RESERVED.contains(next3) && textValue2 != null) {
                    schema.addProp(next3, textValue2);
                }
            }
            if (str != null) {
                names.space(str);
            }
            if (!(schema instanceof NamedSchema) || (parseAliases = parseAliases(jsonNode)) == null) {
                return schema;
            }
            Iterator<String> it3 = parseAliases.iterator();
            while (it3.hasNext()) {
                schema.addAlias(it3.next());
            }
            return schema;
        }
        if (jsonNode.isArray()) {
            LockableArrayList lockableArrayList2 = new LockableArrayList(jsonNode.size());
            Iterator<JsonNode> it4 = jsonNode.iterator();
            while (it4.hasNext()) {
                lockableArrayList2.add(parse(it4.next(), names));
            }
            return new UnionSchema(lockableArrayList2);
        }
        throw new SchemaParseException("Schema not yet supported: " + jsonNode);
    }

    private static Set<String> parseAliases(JsonNode jsonNode) {
        JsonNode jsonNode2 = jsonNode.get("aliases");
        if (jsonNode2 == null) {
            return null;
        }
        if (!jsonNode2.isArray()) {
            throw new SchemaParseException("aliases not an array: " + jsonNode);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<JsonNode> it = jsonNode2.iterator();
        while (it.hasNext()) {
            JsonNode next = it.next();
            if (!next.isTextual()) {
                throw new SchemaParseException("alias not a string: " + next);
            }
            linkedHashSet.add(next.getTextValue());
        }
        return linkedHashSet;
    }

    private static String getRequiredText(JsonNode jsonNode, String str, String str2) {
        String optionalText = getOptionalText(jsonNode, str);
        if (optionalText == null) {
            throw new SchemaParseException(str2 + ": " + jsonNode);
        }
        return optionalText;
    }

    private static String getOptionalText(JsonNode jsonNode, String str) {
        JsonNode jsonNode2 = jsonNode.get(str);
        if (jsonNode2 != null) {
            return jsonNode2.getTextValue();
        }
        return null;
    }

    static JsonNode parseJson(String str) {
        try {
            return MAPPER.readTree(FACTORY.createJsonParser(new StringReader(str)));
        } catch (JsonParseException e) {
            throw new RuntimeException(e);
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static Schema applyAliases(Schema schema, Schema schema2) {
        if (schema != schema2) {
            IdentityHashMap identityHashMap = new IdentityHashMap(1);
            HashMap hashMap = new HashMap(1);
            HashMap hashMap2 = new HashMap(1);
            getAliases(schema2, identityHashMap, hashMap, hashMap2);
            if (hashMap.size() != 0 || hashMap2.size() != 0) {
                identityHashMap.clear();
                return applyAliases(schema, identityHashMap, hashMap, hashMap2);
            }
            return schema;
        }
        return schema;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static Schema applyAliases(Schema schema, Map<Schema, Schema> map, Map<Name, Name> map2, Map<Name, Map<String, String>> map3) {
        Schema createFixed;
        Name name = schema instanceof NamedSchema ? ((NamedSchema) schema).name : null;
        switch (schema.getType()) {
            case RECORD:
                if (map.containsKey(schema)) {
                    return map.get(schema);
                }
                Name name2 = map2.containsKey(name) ? map2.get(name) : name;
                Schema createRecord = createRecord(name2.full, schema.getDoc(), null, schema.isError());
                map.put(schema, createRecord);
                ArrayList arrayList = new ArrayList();
                for (Field field : schema.getFields()) {
                    Field field2 = new Field(getFieldAlias(name2, field.name, map3), applyAliases(field.schema, map, map2, map3), field.doc, field.defaultValue, field.order);
                    field2.props.putAll(field.props);
                    arrayList.add(field2);
                }
                createRecord.setFields(arrayList);
                createFixed = createRecord;
                break;
            case ENUM:
                if (map2.containsKey(name)) {
                    createFixed = createEnum(map2.get(name).full, schema.getDoc(), null, schema.getEnumSymbols());
                    break;
                }
                createFixed = schema;
                break;
            case ARRAY:
                Schema applyAliases = applyAliases(schema.getElementType(), map, map2, map3);
                if (applyAliases != schema.getElementType()) {
                    createFixed = createArray(applyAliases);
                    break;
                }
                createFixed = schema;
                break;
            case MAP:
                Schema applyAliases2 = applyAliases(schema.getValueType(), map, map2, map3);
                if (applyAliases2 != schema.getValueType()) {
                    createFixed = createMap(applyAliases2);
                    break;
                }
                createFixed = schema;
                break;
            case UNION:
                ArrayList arrayList2 = new ArrayList();
                Iterator<Schema> it = schema.getTypes().iterator();
                while (it.hasNext()) {
                    arrayList2.add(applyAliases(it.next(), map, map2, map3));
                }
                createFixed = createUnion(arrayList2);
                break;
            case FIXED:
                if (map2.containsKey(name)) {
                    createFixed = createFixed(map2.get(name).full, schema.getDoc(), null, schema.getFixedSize());
                    break;
                }
                createFixed = schema;
                break;
            default:
                createFixed = schema;
                break;
        }
        if (createFixed != schema) {
            createFixed.props.putAll(schema.props);
            return createFixed;
        }
        return createFixed;
    }

    private static void getAliases(Schema schema, Map<Schema, Schema> map, Map<Name, Name> map2, Map<Name, Map<String, String>> map3) {
        if (schema instanceof NamedSchema) {
            NamedSchema namedSchema = (NamedSchema) schema;
            if (namedSchema.aliases != null) {
                Iterator<Name> it = namedSchema.aliases.iterator();
                while (it.hasNext()) {
                    map2.put(it.next(), namedSchema.name);
                }
            }
        }
        switch (schema.getType()) {
            case RECORD:
                if (!map.containsKey(schema)) {
                    map.put(schema, schema);
                    RecordSchema recordSchema = (RecordSchema) schema;
                    for (Field field : schema.getFields()) {
                        if (field.aliases != null) {
                            for (String str : field.aliases) {
                                Map<String, String> map4 = map3.get(recordSchema.name);
                                if (map4 == null) {
                                    Name name = recordSchema.name;
                                    map4 = new HashMap<>();
                                    map3.put(name, map4);
                                }
                                map4.put(str, field.name);
                            }
                        }
                        getAliases(field.schema, map, map2, map3);
                    }
                    if (recordSchema.aliases != null && map3.containsKey(recordSchema.name)) {
                        Iterator<Name> it2 = recordSchema.aliases.iterator();
                        while (it2.hasNext()) {
                            map3.put(it2.next(), map3.get(recordSchema.name));
                        }
                        break;
                    }
                }
                break;
            case ARRAY:
                getAliases(schema.getElementType(), map, map2, map3);
                break;
            case MAP:
                getAliases(schema.getValueType(), map, map2, map3);
                break;
            case UNION:
                Iterator<Schema> it3 = schema.getTypes().iterator();
                while (it3.hasNext()) {
                    getAliases(it3.next(), map, map2, map3);
                }
                break;
        }
    }

    private static String getFieldAlias(Name name, String str, Map<Name, Map<String, String>> map) {
        String str2;
        Map<String, String> map2 = map.get(name);
        return (map2 == null || (str2 = map2.get(str)) == null) ? str : str2;
    }

    class LockableArrayList<E> extends ArrayList<E> {
        private static final long serialVersionUID = 1;
        private boolean locked;

        public LockableArrayList() {
            this.locked = false;
        }

        public LockableArrayList(int i) {
            super(i);
            this.locked = false;
        }

        public LockableArrayList(List<E> list) {
            super(list);
            this.locked = false;
        }

        public List<E> lock() {
            this.locked = true;
            return this;
        }

        private void ensureUnlocked() {
            if (this.locked) {
                throw new IllegalStateException();
            }
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(E e) {
            ensureUnlocked();
            return super.add(e);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            ensureUnlocked();
            return super.remove(obj);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public E remove(int i) {
            ensureUnlocked();
            return (E) super.remove(i);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection<? extends E> collection) {
            ensureUnlocked();
            return super.addAll(collection);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public boolean addAll(int i, Collection<? extends E> collection) {
            ensureUnlocked();
            return super.addAll(i, collection);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(Collection<?> collection) {
            ensureUnlocked();
            return super.removeAll(collection);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(Collection<?> collection) {
            ensureUnlocked();
            return super.retainAll(collection);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            ensureUnlocked();
            super.clear();
        }
    }
}
