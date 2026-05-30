package com.flurry.org.codehaus.jackson.map;

/* loaded from: classes.dex */
public interface ContextualDeserializer<T> {
    JsonDeserializer<T> createContextual(DeserializationConfig deserializationConfig, BeanProperty beanProperty);
}
