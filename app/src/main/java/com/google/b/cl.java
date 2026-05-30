package com.google.b;

import com.google.b.ck;
import java.io.Writer;

/* loaded from: classes.dex */
class cl extends Writer {

    /* renamed from: a, reason: collision with root package name */
    private final Appendable f541a;
    private final cm b;

    /* synthetic */ cl(Appendable appendable, ck.AnonymousClass1 anonymousClass1) {
        this(appendable);
    }

    private cl(Appendable appendable) {
        this.b = new cm();
        this.f541a = appendable;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        this.b.f542a = cArr;
        this.f541a.append(this.b, i, i + i2);
    }

    @Override // java.io.Writer
    public void write(int i) {
        this.f541a.append((char) i);
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
