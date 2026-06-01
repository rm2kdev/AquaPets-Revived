package com.google.b.b_;

import com.flurry.org.apache.avro.file.DataFileConstants;
import java.io.Closeable;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class d implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    private final Writer f516a;
    private final List<b> b = new ArrayList();
    private String c;
    private String d;
    private boolean e;
    private boolean f;

    public d(Writer writer) {
        this.b.add(b.EMPTY_DOCUMENT);
        this.d = ":";
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.f516a = writer;
    }

    public void a(String str) {
        if (str.length() == 0) {
            this.c = null;
            this.d = ":";
        } else {
            this.c = str;
            this.d = ": ";
        }
    }

    public void a(boolean z) {
        this.e = z;
    }

    public boolean a() {
        return this.e;
    }

    public void b(boolean z) {
        this.f = z;
    }

    public boolean b() {
        return this.f;
    }

    public d c() {
        return a(b.EMPTY_ARRAY, "[");
    }

    public d d() {
        return a(b.EMPTY_ARRAY, b.NONEMPTY_ARRAY, "]");
    }

    public d e() {
        return a(b.EMPTY_OBJECT, "{");
    }

    public d f() {
        return a(b.EMPTY_OBJECT, b.NONEMPTY_OBJECT, "}");
    }

    private d a(b bVar, String str) {
        d(true);
        this.b.add(bVar);
        this.f516a.write(str);
        return this;
    }

    private d a(b bVar, b bVar2, String str) {
        b h = h();
        if (h != bVar2 && h != bVar) {
            throw new IllegalStateException("Nesting problem: " + this.b);
        }
        this.b.remove(this.b.size() - 1);
        if (h == bVar2) {
            i();
        }
        this.f516a.write(str);
        return this;
    }

    private b h() {
        return this.b.get(this.b.size() - 1);
    }

    private void a(b bVar) {
        this.b.set(this.b.size() - 1, bVar);
    }

    public d b(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        j();
        d(str);
        return this;
    }

    public d c(String str) {
        if (str == null) {
            return g();
        }
        d(false);
        d(str);
        return this;
    }

    public d g() {
        d(false);
        this.f516a.write(DataFileConstants.NULL_CODEC);
        return this;
    }

    public d c(boolean z) {
        d(false);
        this.f516a.write(z ? "true" : "false");
        return this;
    }

    public d a(Number number) {
        if (number == null) {
            return g();
        }
        String obj = number.toString();
        if (!this.e && (obj.equals("-Infinity") || obj.equals("Infinity") || obj.equals("NaN"))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
        }
        d(false);
        this.f516a.append((CharSequence) obj);
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f516a.close();
        if (h() != b.NONEMPTY_DOCUMENT) {
            throw new IOException("Incomplete document");
        }
    }

    private void d(String str) {
        this.f516a.write("\"");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            switch (charAt) {
                case '\b':
                    this.f516a.write("\\b");
                    break;
                case '\t':
                    this.f516a.write("\\t");
                    break;
                case '\n':
                    this.f516a.write("\\n");
                    break;
                case '\f':
                    this.f516a.write("\\f");
                    break;
                case '\r':
                    this.f516a.write("\\r");
                    break;
                case '\"':
                case '\\':
                    this.f516a.write(92);
                    this.f516a.write(charAt);
                    break;
                case '&':
                case '\'':
                case '<':
                case '=':
                case '>':
                    if (this.f) {
                        this.f516a.write(String.format("\\u%04x", Integer.valueOf(charAt)));
                        break;
                    } else {
                        this.f516a.write(charAt);
                        break;
                    }
                default:
                    if (charAt <= 31) {
                        this.f516a.write(String.format("\\u%04x", Integer.valueOf(charAt)));
                        break;
                    } else {
                        this.f516a.write(charAt);
                        break;
                    }
            }
        }
        this.f516a.write("\"");
    }

    private void i() {
        if (this.c != null) {
            this.f516a.write("\n");
            for (int i = 1; i < this.b.size(); i++) {
                this.f516a.write(this.c);
            }
        }
    }

    private void j() {
        b h = h();
        if (h == b.NONEMPTY_OBJECT) {
            this.f516a.write(44);
        } else if (h != b.EMPTY_OBJECT) {
            throw new IllegalStateException("Nesting problem: " + this.b);
        }
        i();
        a(b.DANGLING_NAME);
    }

    private void d(boolean z) {
        switch (h()) {
            case EMPTY_DOCUMENT:
                if (!this.e && !z) {
                    throw new IllegalStateException("JSON must start with an array or an object.");
                }
                a(b.NONEMPTY_DOCUMENT);
                return;
            case EMPTY_ARRAY:
                a(b.NONEMPTY_ARRAY);
                i();
                return;
            case NONEMPTY_ARRAY:
                this.f516a.append(',');
                i();
                return;
            case DANGLING_NAME:
                this.f516a.append((CharSequence) this.d);
                a(b.NONEMPTY_OBJECT);
                return;
            case NONEMPTY_DOCUMENT:
                throw new IllegalStateException("JSON must have only one top-level value.");
            default:
                throw new IllegalStateException("Nesting problem: " + this.b);
        }
    }
}
