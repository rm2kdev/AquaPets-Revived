package com.google.b;

import java.lang.reflect.Type;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes.dex */
class k implements ba<Date>, bn<Date> {

    /* renamed from: a, reason: collision with root package name */
    private final DateFormat f549a;

    k() {
        this.f549a = DateFormat.getDateTimeInstance();
    }

    k(String str) {
        this.f549a = new SimpleDateFormat(str);
    }

    public k(int i, int i2) {
        this.f549a = DateFormat.getDateTimeInstance(i, i2);
    }

    @Override // com.google.b.bn
    public bc a(Date date, Type type, bk bkVar) {
        bj bjVar;
        synchronized (this.f549a) {
            bjVar = new bj(this.f549a.format(date));
        }
        return bjVar;
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Date b(bc bcVar, Type type, ax axVar) {
        Date parse;
        if (!(bcVar instanceof bj)) {
            throw new bi("The date should be a string value");
        }
        try {
            synchronized (this.f549a) {
                parse = this.f549a.parse(bcVar.c());
            }
            return parse;
        } catch (ParseException e) {
            throw new bo(e);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(k.class.getSimpleName());
        sb.append('(').append(this.f549a.getClass().getSimpleName()).append(')');
        return sb.toString();
    }
}
