package com.google.b;

import java.lang.reflect.Type;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* loaded from: classes.dex */
class l implements ba<Date>, bn<Date> {

    /* renamed from: a, reason: collision with root package name */
    private final DateFormat f550a = new SimpleDateFormat("MMM d, yyyy");

    l() {
    }

    @Override // com.google.b.bn
    public bc a(Date date, Type type, bk bkVar) {
        bj bjVar;
        synchronized (this.f550a) {
            bjVar = new bj(this.f550a.format((java.util.Date) date));
        }
        return bjVar;
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Date b(bc bcVar, Type type, ax axVar) {
        Date date;
        if (!(bcVar instanceof bj)) {
            throw new bi("The date should be a string value");
        }
        try {
            synchronized (this.f550a) {
                date = new Date(this.f550a.parse(bcVar.c()).getTime());
            }
            return date;
        } catch (ParseException e) {
            throw new bo(e);
        }
    }
}
