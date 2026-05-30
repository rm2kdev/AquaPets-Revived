package com.flurry.org.codehaus.jackson.map.deser.std;

import com.flurry.org.codehaus.jackson.io.NumberInput;
import com.flurry.org.codehaus.jackson.map.DeserializationContext;
import com.flurry.org.codehaus.jackson.map.KeyDeserializer;
import com.flurry.org.codehaus.jackson.map.introspect.AnnotatedMethod;
import com.flurry.org.codehaus.jackson.map.util.ClassUtil;
import com.flurry.org.codehaus.jackson.map.util.EnumResolver;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.Date;
import java.util.UUID;

/* loaded from: classes.dex */
public abstract class StdKeyDeserializer extends KeyDeserializer {
    protected final Class<?> _keyClass;

    protected abstract Object _parse(String str, DeserializationContext deserializationContext);

    protected StdKeyDeserializer(Class<?> cls) {
        this._keyClass = cls;
    }

    @Override // com.flurry.org.codehaus.jackson.map.KeyDeserializer
    public final Object deserializeKey(String str, DeserializationContext deserializationContext) {
        if (str == null) {
            return null;
        }
        try {
            Object _parse = _parse(str, deserializationContext);
            if (_parse != null) {
                return _parse;
            }
            throw deserializationContext.weirdKeyException(this._keyClass, str, "not a valid representation");
        } catch (Exception e) {
            throw deserializationContext.weirdKeyException(this._keyClass, str, "not a valid representation: " + e.getMessage());
        }
    }

    public Class<?> getKeyClass() {
        return this._keyClass;
    }

    protected int _parseInt(String str) {
        return Integer.parseInt(str);
    }

    protected long _parseLong(String str) {
        return Long.parseLong(str);
    }

    protected double _parseDouble(String str) {
        return NumberInput.parseDouble(str);
    }

    final class StringKD extends StdKeyDeserializer {
        private static final StringKD sString = new StringKD(String.class);
        private static final StringKD sObject = new StringKD(Object.class);

        private StringKD(Class<?> cls) {
            super(cls);
        }

        public static StringKD forType(Class<?> cls) {
            if (cls == String.class) {
                return sString;
            }
            if (cls == Object.class) {
                return sObject;
            }
            return new StringKD(cls);
        }

        @Override // com.flurry.org.codehaus.jackson.map.deser.std.StdKeyDeserializer
        public String _parse(String str, DeserializationContext deserializationContext) {
            return str;
        }
    }

    final class BoolKD extends StdKeyDeserializer {
        BoolKD() {
            super(Boolean.class);
        }

        @Override // com.flurry.org.codehaus.jackson.map.deser.std.StdKeyDeserializer
        public Boolean _parse(String str, DeserializationContext deserializationContext) {
            if ("true".equals(str)) {
                return Boolean.TRUE;
            }
            if ("false".equals(str)) {
                return Boolean.FALSE;
            }
            throw deserializationContext.weirdKeyException(this._keyClass, str, "value not 'true' or 'false'");
        }
    }

    final class ByteKD extends StdKeyDeserializer {
        ByteKD() {
            super(Byte.class);
        }

        @Override // com.flurry.org.codehaus.jackson.map.deser.std.StdKeyDeserializer
        public Byte _parse(String str, DeserializationContext deserializationContext) {
            int _parseInt = _parseInt(str);
            if (_parseInt < -128 || _parseInt > 127) {
                throw deserializationContext.weirdKeyException(this._keyClass, str, "overflow, value can not be represented as 8-bit value");
            }
            return Byte.valueOf((byte) _parseInt);
        }
    }

    final class ShortKD extends StdKeyDeserializer {
        ShortKD() {
            super(Integer.class);
        }

        @Override // com.flurry.org.codehaus.jackson.map.deser.std.StdKeyDeserializer
        public Short _parse(String str, DeserializationContext deserializationContext) {
            int _parseInt = _parseInt(str);
            if (_parseInt < -32768 || _parseInt > 32767) {
                throw deserializationContext.weirdKeyException(this._keyClass, str, "overflow, value can not be represented as 16-bit value");
            }
            return Short.valueOf((short) _parseInt);
        }
    }

    final class CharKD extends StdKeyDeserializer {
        CharKD() {
            super(Character.class);
        }

        @Override // com.flurry.org.codehaus.jackson.map.deser.std.StdKeyDeserializer
        public Character _parse(String str, DeserializationContext deserializationContext) {
            if (str.length() == 1) {
                return Character.valueOf(str.charAt(0));
            }
            throw deserializationContext.weirdKeyException(this._keyClass, str, "can only convert 1-character Strings");
        }
    }

    final class IntKD extends StdKeyDeserializer {
        IntKD() {
            super(Integer.class);
        }

        @Override // com.flurry.org.codehaus.jackson.map.deser.std.StdKeyDeserializer
        public Integer _parse(String str, DeserializationContext deserializationContext) {
            return Integer.valueOf(_parseInt(str));
        }
    }

    final class LongKD extends StdKeyDeserializer {
        LongKD() {
            super(Long.class);
        }

        @Override // com.flurry.org.codehaus.jackson.map.deser.std.StdKeyDeserializer
        public Long _parse(String str, DeserializationContext deserializationContext) {
            return Long.valueOf(_parseLong(str));
        }
    }

    final class DoubleKD extends StdKeyDeserializer {
        DoubleKD() {
            super(Double.class);
        }

        @Override // com.flurry.org.codehaus.jackson.map.deser.std.StdKeyDeserializer
        public Double _parse(String str, DeserializationContext deserializationContext) {
            return Double.valueOf(_parseDouble(str));
        }
    }

    final class FloatKD extends StdKeyDeserializer {
        FloatKD() {
            super(Float.class);
        }

        @Override // com.flurry.org.codehaus.jackson.map.deser.std.StdKeyDeserializer
        public Float _parse(String str, DeserializationContext deserializationContext) {
            return Float.valueOf((float) _parseDouble(str));
        }
    }

    final class EnumKD extends StdKeyDeserializer {
        protected final AnnotatedMethod _factory;
        protected final EnumResolver<?> _resolver;

        protected EnumKD(EnumResolver<?> enumResolver, AnnotatedMethod annotatedMethod) {
            super(enumResolver.getEnumClass());
            this._resolver = enumResolver;
            this._factory = annotatedMethod;
        }

        @Override // com.flurry.org.codehaus.jackson.map.deser.std.StdKeyDeserializer
        public Object _parse(String str, DeserializationContext deserializationContext) {
            if (this._factory != null) {
                try {
                    return this._factory.call1(str);
                } catch (Exception e) {
                    ClassUtil.unwrapAndThrowAsIAE(e);
                }
            }
            Object findEnum = this._resolver.findEnum(str);
            if (findEnum == null) {
                throw deserializationContext.weirdKeyException(this._keyClass, str, "not one of values for Enum class");
            }
            return findEnum;
        }
    }

    final class StringCtorKeyDeserializer extends StdKeyDeserializer {
        protected final Constructor<?> _ctor;

        public StringCtorKeyDeserializer(Constructor<?> constructor) {
            super(constructor.getDeclaringClass());
            this._ctor = constructor;
        }

        @Override // com.flurry.org.codehaus.jackson.map.deser.std.StdKeyDeserializer
        public Object _parse(String str, DeserializationContext deserializationContext) {
            return this._ctor.newInstance(str);
        }
    }

    final class StringFactoryKeyDeserializer extends StdKeyDeserializer {
        final Method _factoryMethod;

        public StringFactoryKeyDeserializer(Method method) {
            super(method.getDeclaringClass());
            this._factoryMethod = method;
        }

        @Override // com.flurry.org.codehaus.jackson.map.deser.std.StdKeyDeserializer
        public Object _parse(String str, DeserializationContext deserializationContext) {
            return this._factoryMethod.invoke(null, str);
        }
    }

    final class DateKD extends StdKeyDeserializer {
        protected DateKD() {
            super(Date.class);
        }

        @Override // com.flurry.org.codehaus.jackson.map.deser.std.StdKeyDeserializer
        public Date _parse(String str, DeserializationContext deserializationContext) {
            return deserializationContext.parseDate(str);
        }
    }

    final class CalendarKD extends StdKeyDeserializer {
        protected CalendarKD() {
            super(Calendar.class);
        }

        @Override // com.flurry.org.codehaus.jackson.map.deser.std.StdKeyDeserializer
        public Calendar _parse(String str, DeserializationContext deserializationContext) {
            Date parseDate = deserializationContext.parseDate(str);
            if (parseDate == null) {
                return null;
            }
            return deserializationContext.constructCalendar(parseDate);
        }
    }

    final class UuidKD extends StdKeyDeserializer {
        protected UuidKD() {
            super(UUID.class);
        }

        @Override // com.flurry.org.codehaus.jackson.map.deser.std.StdKeyDeserializer
        public UUID _parse(String str, DeserializationContext deserializationContext) {
            return UUID.fromString(str);
        }
    }
}
