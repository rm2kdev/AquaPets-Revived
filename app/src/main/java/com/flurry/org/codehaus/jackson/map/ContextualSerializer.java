package com.flurry.org.codehaus.jackson.map;

/* loaded from: classes.dex */
public interface ContextualSerializer<T> {
    JsonSerializer<T> createContextual(SerializationConfig serializationConfig, BeanProperty beanProperty);
}
