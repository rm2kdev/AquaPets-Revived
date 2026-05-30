package com.flurry.org.apache.avro.generic;

import java.util.List;

/* loaded from: classes.dex */
public interface GenericArray<T> extends GenericContainer, List<T> {
    T peek();

    void reverse();
}
