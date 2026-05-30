package com.flurry.org.codehaus.jackson.map.util;

import java.lang.annotation.Annotation;

/* loaded from: classes.dex */
public interface Annotations {
    <A extends Annotation> A get(Class<A> cls);

    int size();
}
