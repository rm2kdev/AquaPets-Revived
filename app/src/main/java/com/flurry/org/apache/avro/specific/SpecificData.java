package com.flurry.org.apache.avro.specific;

import com.bionicpanda.aquapets.game.PlayerData;
import com.facebook.android.R;
import com.flurry.org.apache.avro.AvroRuntimeException;
import com.flurry.org.apache.avro.AvroTypeException;
import com.flurry.org.apache.avro.Protocol;
import com.flurry.org.apache.avro.Schema;
import com.flurry.org.apache.avro.generic.GenericData;
import com.flurry.org.apache.avro.io.DatumReader;
import java.lang.reflect.Constructor;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class SpecificData extends GenericData {
    private Map<String, Class> classCache;
    private final ClassLoader classLoader;
    private final WeakHashMap<Type, Schema> schemaCache;
    private static final SpecificData INSTANCE = new SpecificData();
    private static final Class<?>[] NO_ARG = new Class[0];
    private static final Class<?>[] SCHEMA_ARG = {Schema.class};
    private static final Map<Class, Constructor> CTOR_CACHE = new ConcurrentHashMap();
    private static final Class NO_CLASS = new Object() { // from class: com.flurry.org.apache.avro.specific.SpecificData.1
    }.getClass();
    private static final Schema NULL_SCHEMA = Schema.create(Schema.Type.NULL);

    public interface SchemaConstructable {
    }

    protected SpecificData() {
        this(SpecificData.class.getClassLoader());
    }

    public SpecificData(ClassLoader classLoader) {
        this.classCache = new ConcurrentHashMap();
        this.schemaCache = new WeakHashMap<>();
        this.classLoader = classLoader;
    }

    @Override // com.flurry.org.apache.avro.generic.GenericData
    public DatumReader createDatumReader(Schema schema) {
        return new SpecificDatumReader(schema, schema, this);
    }

    public static SpecificData get() {
        return INSTANCE;
    }

    @Override // com.flurry.org.apache.avro.generic.GenericData
    protected boolean isEnum(Object obj) {
        return (obj instanceof Enum) || super.isEnum(obj);
    }

    @Override // com.flurry.org.apache.avro.generic.GenericData
    protected Schema getEnumSchema(Object obj) {
        return obj instanceof Enum ? getSchema(obj.getClass()) : super.getEnumSchema(obj);
    }

    public Class getClass(Schema schema) {
        switch (AnonymousClass2.$SwitchMap$org$apache$avro$Schema$Type[schema.getType().ordinal()]) {
            case 1:
            case 2:
            case 3:
                String fullName = schema.getFullName();
                if (fullName == null) {
                    return null;
                }
                Class<?> cls = this.classCache.get(fullName);
                if (cls == null) {
                    try {
                        cls = this.classLoader.loadClass(getClassName(schema));
                    } catch (ClassNotFoundException e) {
                        cls = NO_CLASS;
                    }
                    this.classCache.put(fullName, cls);
                }
                if (cls == NO_CLASS) {
                    cls = null;
                }
                return cls;
            case 4:
                return List.class;
            case 5:
                return Map.class;
            case R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                List<Schema> types = schema.getTypes();
                if (types.size() == 2 && types.contains(NULL_SCHEMA)) {
                    return getClass(types.get(types.get(0).equals(NULL_SCHEMA) ? 1 : 0));
                }
                return Object.class;
            case 7:
                if ("String".equals(schema.getProp("avro.java.string"))) {
                    return String.class;
                }
                return CharSequence.class;
            case 8:
                return ByteBuffer.class;
            case 9:
                return Integer.TYPE;
            case 10:
                return Long.TYPE;
            case 11:
                return Float.TYPE;
            case 12:
                return Double.TYPE;
            case 13:
                return Boolean.TYPE;
            case 14:
                return Void.TYPE;
            default:
                throw new AvroRuntimeException("Unknown type: " + schema);
        }
    }

    public static String getClassName(Schema schema) {
        String namespace = schema.getNamespace();
        String name = schema.getName();
        if (namespace == null || PlayerData.csf.equals(namespace)) {
            return name;
        }
        return namespace + (namespace.endsWith("$") ? PlayerData.csf : ".") + name;
    }

    public Schema getSchema(Type type) {
        Schema schema = this.schemaCache.get(type);
        if (schema == null) {
            Schema createSchema = createSchema(type, new LinkedHashMap());
            this.schemaCache.put(type, createSchema);
            return createSchema;
        }
        return schema;
    }

    protected Schema createSchema(Type type, Map<String, Schema> map) {
        if ((type instanceof Class) && CharSequence.class.isAssignableFrom((Class) type)) {
            return Schema.create(Schema.Type.STRING);
        }
        if (type == ByteBuffer.class) {
            return Schema.create(Schema.Type.BYTES);
        }
        if (type == Integer.class || type == Integer.TYPE) {
            return Schema.create(Schema.Type.INT);
        }
        if (type == Long.class || type == Long.TYPE) {
            return Schema.create(Schema.Type.LONG);
        }
        if (type == Float.class || type == Float.TYPE) {
            return Schema.create(Schema.Type.FLOAT);
        }
        if (type == Double.class || type == Double.TYPE) {
            return Schema.create(Schema.Type.DOUBLE);
        }
        if (type == Boolean.class || type == Boolean.TYPE) {
            return Schema.create(Schema.Type.BOOLEAN);
        }
        if (type == Void.class || type == Void.TYPE) {
            return Schema.create(Schema.Type.NULL);
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Class cls = (Class) parameterizedType.getRawType();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            if (Collection.class.isAssignableFrom(cls)) {
                if (actualTypeArguments.length != 1) {
                    throw new AvroTypeException("No array type specified.");
                }
                return Schema.createArray(createSchema(actualTypeArguments[0], map));
            }
            if (Map.class.isAssignableFrom(cls)) {
                Type type2 = actualTypeArguments[0];
                Type type3 = actualTypeArguments[1];
                if (!(type instanceof Class) || !CharSequence.class.isAssignableFrom((Class) type)) {
                    throw new AvroTypeException("Map key class not CharSequence: " + type2);
                }
                return Schema.createMap(createSchema(type3, map));
            }
            return createSchema(cls, map);
        }
        if (type instanceof Class) {
            Class cls2 = (Class) type;
            String name = cls2.getName();
            Schema schema = map.get(name);
            if (schema == null) {
                try {
                    schema = (Schema) cls2.getDeclaredField("SCHEMA$").get(null);
                    if (!name.equals(getClassName(schema))) {
                        schema = Schema.parse(schema.toString().replace(schema.getNamespace(), cls2.getPackage().getName()));
                    }
                } catch (IllegalAccessException e) {
                    throw new AvroRuntimeException(e);
                } catch (NoSuchFieldException e2) {
                    throw new AvroRuntimeException("Not a Specific class: " + cls2);
                }
            }
            map.put(name, schema);
            return schema;
        }
        throw new AvroTypeException("Unknown type: " + type);
    }

    public Protocol getProtocol(Class cls) {
        try {
            Protocol protocol = (Protocol) cls.getDeclaredField("PROTOCOL").get(null);
            if (!protocol.getNamespace().equals(cls.getPackage().getName())) {
                return Protocol.parse(protocol.toString().replace(protocol.getNamespace(), cls.getPackage().getName()));
            }
            return protocol;
        } catch (IllegalAccessException e) {
            throw new AvroRuntimeException(e);
        } catch (NoSuchFieldException e2) {
            throw new AvroRuntimeException("Not a Specific protocol: " + cls);
        }
    }

    @Override // com.flurry.org.apache.avro.generic.GenericData
    protected int compare(Object obj, Object obj2, Schema schema, boolean z) {
        switch (schema.getType()) {
            case ENUM:
                if (obj instanceof Enum) {
                    return ((Enum) obj).ordinal() - ((Enum) obj2).ordinal();
                }
                break;
        }
        return super.compare(obj, obj2, schema, z);
    }

    public static Object newInstance(Class cls, Schema schema) {
        boolean isAssignableFrom = SchemaConstructable.class.isAssignableFrom(cls);
        try {
            Constructor constructor = CTOR_CACHE.get(cls);
            if (constructor == null) {
                constructor = cls.getDeclaredConstructor(isAssignableFrom ? SCHEMA_ARG : NO_ARG);
                constructor.setAccessible(true);
                CTOR_CACHE.put(cls, constructor);
            }
            return constructor.newInstance(isAssignableFrom ? new Object[]{schema} : (Object[]) null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.flurry.org.apache.avro.generic.GenericData
    public Object createFixed(Object obj, Schema schema) {
        Class cls = get().getClass(schema);
        return cls == null ? super.createFixed(obj, schema) : !cls.isInstance(obj) ? newInstance(cls, schema) : obj;
    }

    @Override // com.flurry.org.apache.avro.generic.GenericData
    public Object newRecord(Object obj, Schema schema) {
        Class cls = get().getClass(schema);
        return cls == null ? super.newRecord(obj, schema) : !cls.isInstance(obj) ? newInstance(cls, schema) : obj;
    }
}
