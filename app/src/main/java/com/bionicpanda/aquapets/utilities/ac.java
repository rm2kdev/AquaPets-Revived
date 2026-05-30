package com.bionicpanda.aquapets.utilities;

/* loaded from: classes.dex */
public class ac extends Exception {

    /* renamed from: a, reason: collision with root package name */
    aj f341a;

    public ac(aj ajVar) {
        this(ajVar, (Exception) null);
    }

    public ac(int i, String str) {
        this(new aj(i, str));
    }

    public ac(aj ajVar, Exception exc) {
        super(ajVar.a(), exc);
        this.f341a = ajVar;
    }

    public ac(int i, String str, Exception exc) {
        this(new aj(i, str), exc);
    }

    public aj a() {
        return this.f341a;
    }
}
