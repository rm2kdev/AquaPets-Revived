package com.google.b;

import java.lang.reflect.Type;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes.dex */
class m implements ba<Time>, bn<Time> {

    /* renamed from: a, reason: collision with root package name */
    private final DateFormat f551a = new SimpleDateFormat("hh:mm:ss a");

    m() {
    }

    @Override // com.google.b.bn
    public bc a(Time time, Type type, bk bkVar) {
        bj bjVar;
        synchronized (this.f551a) {
            bjVar = new bj(this.f551a.format((Date) time));
        }
        return bjVar;
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Time b(bc bcVar, Type type, ax axVar) {
        Time time;
        if (!(bcVar instanceof bj)) {
            throw new bi("The date should be a string value");
        }
        try {
            synchronized (this.f551a) {
                time = new Time(this.f551a.parse(bcVar.c()).getTime());
            }
            return time;
        } catch (ParseException e) {
            throw new bo(e);
        }
    }
}
