package com.flurry.org.codehaus.jackson.map;

/* loaded from: classes.dex */
public abstract class KeyDeserializer {

    public abstract class None extends KeyDeserializer {
    }

    public abstract Object deserializeKey(String str, DeserializationContext deserializationContext);
}
