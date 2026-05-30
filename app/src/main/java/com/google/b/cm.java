package com.google.b;

/* loaded from: classes.dex */
class cm implements CharSequence {

    /* renamed from: a, reason: collision with root package name */
    char[] f542a;

    cm() {
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f542a.length;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.f542a[i];
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return new String(this.f542a, i, i2 - i);
    }
}
