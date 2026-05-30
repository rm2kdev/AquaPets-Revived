package com.flurry.org.apache.avro.specific;

import com.flurry.org.apache.avro.Schema;
import com.flurry.org.apache.avro.data.ErrorBuilder;
import com.flurry.org.apache.avro.data.RecordBuilderBase;
import com.flurry.org.apache.avro.specific.SpecificExceptionBase;
import java.lang.reflect.Constructor;

/* loaded from: classes.dex */
public abstract class SpecificErrorBuilderBase<T extends SpecificExceptionBase> extends RecordBuilderBase<T> implements ErrorBuilder<T> {
    private Throwable cause;
    private Constructor<T> errorConstructor;
    private boolean hasCause;
    private boolean hasValue;
    private Object value;

    protected SpecificErrorBuilderBase(Schema schema) {
        super(schema, SpecificData.get());
    }

    protected SpecificErrorBuilderBase(SpecificErrorBuilderBase<T> specificErrorBuilderBase) {
        super(specificErrorBuilderBase, SpecificData.get());
        this.errorConstructor = specificErrorBuilderBase.errorConstructor;
        this.value = specificErrorBuilderBase.value;
        this.hasValue = specificErrorBuilderBase.hasValue;
        this.cause = specificErrorBuilderBase.cause;
        this.hasCause = specificErrorBuilderBase.hasCause;
    }

    protected SpecificErrorBuilderBase(T t) {
        super(t.getSchema(), SpecificData.get());
        Object value = t.getValue();
        if (value != null) {
            setValue(value);
        }
        Throwable cause = t.getCause();
        if (cause != null) {
            setCause(cause);
        }
    }

    @Override // com.flurry.org.apache.avro.data.ErrorBuilder
    public Object getValue() {
        return this.value;
    }

    @Override // com.flurry.org.apache.avro.data.ErrorBuilder
    public SpecificErrorBuilderBase<T> setValue(Object obj) {
        this.value = obj;
        this.hasValue = true;
        return this;
    }

    @Override // com.flurry.org.apache.avro.data.ErrorBuilder
    public boolean hasValue() {
        return this.hasValue;
    }

    @Override // com.flurry.org.apache.avro.data.ErrorBuilder
    public SpecificErrorBuilderBase<T> clearValue() {
        this.value = null;
        this.hasValue = false;
        return this;
    }

    @Override // com.flurry.org.apache.avro.data.ErrorBuilder
    public Throwable getCause() {
        return this.cause;
    }

    @Override // com.flurry.org.apache.avro.data.ErrorBuilder
    public SpecificErrorBuilderBase<T> setCause(Throwable th) {
        this.cause = th;
        this.hasCause = true;
        return this;
    }

    @Override // com.flurry.org.apache.avro.data.ErrorBuilder
    public boolean hasCause() {
        return this.hasCause;
    }

    @Override // com.flurry.org.apache.avro.data.ErrorBuilder
    public SpecificErrorBuilderBase<T> clearCause() {
        this.cause = null;
        this.hasCause = false;
        return this;
    }
}
