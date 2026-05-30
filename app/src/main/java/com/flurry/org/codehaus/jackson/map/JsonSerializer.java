package com.flurry.org.codehaus.jackson.map;

import com.flurry.org.codehaus.jackson.JsonGenerator;

/* loaded from: classes.dex */
public abstract class JsonSerializer<T> {

    public abstract class None extends JsonSerializer<Object> {
    }

    public abstract void serialize(T t, JsonGenerator jsonGenerator, SerializerProvider serializerProvider);

    public JsonSerializer<T> unwrappingSerializer() {
        return this;
    }

    public boolean isUnwrappingSerializer() {
        return false;
    }

    public void serializeWithType(T t, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        serialize(t, jsonGenerator, serializerProvider);
    }

    public Class<T> handledType() {
        return null;
    }
}
