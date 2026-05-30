package com.google.b;

import java.math.BigDecimal;
import java.math.BigInteger;

/* loaded from: classes.dex */
public final class bj extends bc {

    /* renamed from: a, reason: collision with root package name */
    private static final Class<?>[] f523a = {Integer.TYPE, Long.TYPE, Short.TYPE, Float.TYPE, Double.TYPE, Byte.TYPE, Boolean.TYPE, Character.TYPE, Integer.class, Long.class, Short.class, Float.class, Double.class, Byte.class, Boolean.class, Character.class};
    private static final BigInteger b = BigInteger.valueOf(2147483647L);
    private static final BigInteger c = BigInteger.valueOf(Long.MAX_VALUE);
    private Object d;

    public bj(Boolean bool) {
        a(bool);
    }

    public bj(Number number) {
        a(number);
    }

    public bj(String str) {
        a((Object) str);
    }

    public bj(Character ch) {
        a(ch);
    }

    bj(Object obj) {
        a(obj);
    }

    void a(Object obj) {
        if (obj instanceof Character) {
            this.d = String.valueOf(((Character) obj).charValue());
        } else {
            cg.a((obj instanceof Number) || b(obj));
            this.d = obj;
        }
    }

    public boolean a() {
        return this.d instanceof Boolean;
    }

    @Override // com.google.b.bc
    Boolean v() {
        return (Boolean) this.d;
    }

    @Override // com.google.b.bc
    public boolean m() {
        return a() ? v().booleanValue() : Boolean.parseBoolean(c());
    }

    public boolean w() {
        return this.d instanceof Number;
    }

    @Override // com.google.b.bc
    public Number b() {
        return this.d instanceof String ? a((String) this.d) : (Number) this.d;
    }

    static Number a(String str) {
        Number valueOf;
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong >= -2147483648L && parseLong <= 2147483647L) {
                valueOf = Integer.valueOf((int) parseLong);
            } else {
                valueOf = Long.valueOf(parseLong);
            }
            return valueOf;
        } catch (NumberFormatException e) {
            try {
                return new BigDecimal(str);
            } catch (NumberFormatException e2) {
                return Double.valueOf(Double.parseDouble(str));
            }
        }
    }

    public boolean x() {
        return this.d instanceof String;
    }

    @Override // com.google.b.bc
    public String c() {
        if (w()) {
            return b().toString();
        }
        if (a()) {
            return v().toString();
        }
        return (String) this.d;
    }

    @Override // com.google.b.bc
    public double d() {
        return w() ? b().doubleValue() : Double.parseDouble(c());
    }

    @Override // com.google.b.bc
    public BigDecimal e() {
        return this.d instanceof BigDecimal ? (BigDecimal) this.d : new BigDecimal(this.d.toString());
    }

    @Override // com.google.b.bc
    public BigInteger f() {
        return this.d instanceof BigInteger ? (BigInteger) this.d : new BigInteger(this.d.toString());
    }

    @Override // com.google.b.bc
    public float g() {
        return w() ? b().floatValue() : Float.parseFloat(c());
    }

    @Override // com.google.b.bc
    public long h() {
        return w() ? b().longValue() : Long.parseLong(c());
    }

    @Override // com.google.b.bc
    public short l() {
        return w() ? b().shortValue() : Short.parseShort(c());
    }

    @Override // com.google.b.bc
    public int i() {
        return w() ? b().intValue() : Integer.parseInt(c());
    }

    @Override // com.google.b.bc
    public byte j() {
        return w() ? b().byteValue() : Byte.parseByte(c());
    }

    @Override // com.google.b.bc
    public char k() {
        return c().charAt(0);
    }

    @Override // com.google.b.bc
    Object n() {
        if (this.d instanceof BigInteger) {
            BigInteger bigInteger = (BigInteger) this.d;
            if (bigInteger.compareTo(b) < 0) {
                return Integer.valueOf(bigInteger.intValue());
            }
            if (bigInteger.compareTo(c) < 0) {
                return Long.valueOf(bigInteger.longValue());
            }
        }
        return this.d;
    }

    @Override // com.google.b.bc
    protected void a(Appendable appendable, aj ajVar) {
        if (x()) {
            appendable.append('\"');
            appendable.append(ajVar.a(this.d.toString()));
            appendable.append('\"');
            return;
        }
        appendable.append(this.d.toString());
    }

    private static boolean b(Object obj) {
        if (obj instanceof String) {
            return true;
        }
        Class<?> cls = obj.getClass();
        for (Class<?> cls2 : f523a) {
            if (cls2.isAssignableFrom(cls)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.d == null) {
            return 31;
        }
        if (a(this)) {
            long longValue = b().longValue();
            return (int) (longValue ^ (longValue >>> 32));
        }
        if (b(this)) {
            long doubleToLongBits = Double.doubleToLongBits(b().doubleValue());
            return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
        }
        return this.d.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        bj bjVar = (bj) obj;
        if (this.d == null) {
            return bjVar.d == null;
        }
        if (a(this) && a(bjVar)) {
            return b().longValue() == bjVar.b().longValue();
        }
        if (b(this) && b(bjVar)) {
            return b().doubleValue() == bjVar.b().doubleValue();
        }
        return this.d.equals(bjVar.d);
    }

    private static boolean a(bj bjVar) {
        if (!(bjVar.d instanceof Number)) {
            return false;
        }
        Number number = (Number) bjVar.d;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    private static boolean b(bj bjVar) {
        if (!(bjVar.d instanceof Number)) {
            return false;
        }
        Number number = (Number) bjVar.d;
        return (number instanceof BigDecimal) || (number instanceof Double) || (number instanceof Float);
    }
}
