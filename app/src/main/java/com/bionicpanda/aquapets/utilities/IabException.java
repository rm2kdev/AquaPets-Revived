package com.bionicpanda.aquapets.utilities;

/* loaded from: classes.dex */
public class IabException extends Exception {

    /* renamed from: a, reason: collision with root package name */
    IabResult f341a;

    public IabException(IabResult ajVar) {
        this(ajVar, (Exception) null);
    }

    public IabException(int i, String str) {
        this(new IabResult(i, str));
    }

    public IabException(IabResult ajVar, Exception exc) {
        super(ajVar.a(), exc);
        this.f341a = ajVar;
    }

    public IabException(int i, String str, Exception exc) {
        this(new IabResult(i, str), exc);
    }

    public IabResult a() {
        return this.f341a;
    }
}
