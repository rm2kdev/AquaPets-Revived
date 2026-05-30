package com.flurry.org.codehaus.jackson.map.ser;

@Deprecated
/* loaded from: classes.dex */
public abstract class ScalarSerializerBase<T> extends com.flurry.org.codehaus.jackson.map.ser.std.SerializerBase<T> {
    protected ScalarSerializerBase(Class<T> cls) {
        super(cls);
    }

    protected ScalarSerializerBase(Class<?> cls, boolean z) {
        super(cls);
    }
}
