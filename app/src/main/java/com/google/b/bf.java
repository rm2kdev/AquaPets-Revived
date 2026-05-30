package com.google.b;

import com.flurry.org.apache.avro.file.DataFileConstants;

/* loaded from: classes.dex */
public final class bf extends bc {

    /* renamed from: a, reason: collision with root package name */
    private static final bf f521a = new bf();

    @Override // com.google.b.bc
    protected void a(Appendable appendable, aj ajVar) {
        appendable.append(DataFileConstants.NULL_CODEC);
    }

    public int hashCode() {
        return bf.class.hashCode();
    }

    public boolean equals(Object obj) {
        return obj instanceof bf;
    }

    static bf a() {
        return f521a;
    }
}
