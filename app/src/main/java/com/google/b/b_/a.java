package com.google.b.b_;

import com.facebook.android.R;
import com.flurry.org.apache.avro.file.DataFileConstants;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class a implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f512a = ")]}'\n".toCharArray();
    private final Reader b;
    private boolean c = false;
    private final char[] d = new char[1024];
    private int e = 0;
    private int f = 0;
    private final List<b> g = new ArrayList();
    private boolean h;
    private c i;
    private String j;
    private String k;
    private boolean l;

    public a(Reader reader) {
        a(b.EMPTY_DOCUMENT);
        this.l = false;
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.b = reader;
    }

    public void a(boolean z) {
        this.c = z;
    }

    public boolean a() {
        return this.c;
    }

    public void b() {
        a(c.BEGIN_ARRAY);
    }

    public void c() {
        a(c.END_ARRAY);
    }

    public void d() {
        a(c.BEGIN_OBJECT);
    }

    public void e() {
        a(c.END_OBJECT);
    }

    private void a(c cVar) {
        l();
        if (this.i != cVar) {
            throw new IllegalStateException("Expected " + cVar + " but was " + g());
        }
        n();
    }

    public boolean f() {
        l();
        return (this.i == c.END_OBJECT || this.i == c.END_ARRAY) ? false : true;
    }

    public c g() {
        l();
        if (this.i == null) {
            y();
        }
        return this.i;
    }

    private c l() {
        if (this.h) {
            return this.i;
        }
        switch (AnonymousClass1.f513a[o().ordinal()]) {
            case 1:
                if (this.c) {
                    m();
                }
                b(b.NONEMPTY_DOCUMENT);
                c r = r();
                if (!this.c && r != c.BEGIN_ARRAY && r != c.BEGIN_OBJECT) {
                    b("Expected JSON document to start with '[' or '{'");
                    return r;
                }
                return r;
            case 2:
                return b(true);
            case 3:
                return b(false);
            case 4:
                return c(true);
            case 5:
                return q();
            case R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                return c(false);
            case 7:
                try {
                    c r2 = r();
                    if (!this.c) {
                        throw b("Expected EOF");
                    }
                    return r2;
                } catch (EOFException e) {
                    this.h = true;
                    c cVar = c.END_DOCUMENT;
                    this.i = cVar;
                    return cVar;
                }
            case 8:
                throw new IllegalStateException("JsonReader is closed");
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: com.google.b.b_.a$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f513a = new int[b.values().length];

        static {
            try {
                f513a[b.EMPTY_DOCUMENT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                f513a[b.EMPTY_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                f513a[b.NONEMPTY_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                f513a[b.EMPTY_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                f513a[b.DANGLING_NAME.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                f513a[b.NONEMPTY_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                f513a[b.NONEMPTY_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                f513a[b.CLOSED.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
        }
    }

    private void m() {
        s();
        this.e--;
        if (this.e + f512a.length <= this.f || a(f512a.length)) {
            for (int i = 0; i < f512a.length; i++) {
                if (this.d[this.e + i] != f512a[i]) {
                    return;
                }
            }
            this.e += f512a.length;
        }
    }

    private c n() {
        l();
        c cVar = this.i;
        this.h = false;
        this.i = null;
        this.k = null;
        this.j = null;
        return cVar;
    }

    public String h() {
        l();
        if (this.i != c.NAME) {
            throw new IllegalStateException("Expected a name but was " + g());
        }
        String str = this.j;
        n();
        return str;
    }

    public String i() {
        g();
        if (this.k == null || (this.i != c.STRING && this.i != c.NUMBER)) {
            throw new IllegalStateException("Expected a string but was " + g());
        }
        String str = this.k;
        n();
        return str;
    }

    public boolean j() {
        boolean z;
        l();
        if (this.k == null || this.i == c.STRING) {
            throw new IllegalStateException("Expected a boolean but was " + g());
        }
        if (this.k.equalsIgnoreCase("true")) {
            z = true;
        } else if (this.k.equalsIgnoreCase("false")) {
            z = false;
        } else {
            throw new IllegalStateException("Not a boolean: " + this.k);
        }
        n();
        return z;
    }

    public void k() {
        l();
        if (this.k == null || this.i == c.STRING) {
            throw new IllegalStateException("Expected null but was " + g());
        }
        if (!this.k.equalsIgnoreCase(DataFileConstants.NULL_CODEC)) {
            throw new IllegalStateException("Not a null: " + this.k);
        }
        n();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.h = false;
        this.k = null;
        this.i = null;
        this.g.clear();
        this.g.add(b.CLOSED);
        this.b.close();
    }

    private b o() {
        return this.g.get(this.g.size() - 1);
    }

    private b p() {
        return this.g.remove(this.g.size() - 1);
    }

    private void a(b bVar) {
        this.g.add(bVar);
    }

    private void b(b bVar) {
        this.g.set(this.g.size() - 1, bVar);
    }

    private c b(boolean z) {
        if (z) {
            b(b.NONEMPTY_ARRAY);
        } else {
            switch (s()) {
                case 44:
                    break;
                case 59:
                    t();
                    break;
                case 93:
                    p();
                    this.h = true;
                    c cVar = c.END_ARRAY;
                    this.i = cVar;
                    return cVar;
                default:
                    throw b("Unterminated array");
            }
        }
        switch (s()) {
            case 44:
            case 59:
                break;
            case 93:
                if (z) {
                    p();
                    this.h = true;
                    c cVar2 = c.END_ARRAY;
                    this.i = cVar2;
                    return cVar2;
                }
                break;
            default:
                this.e--;
                return r();
        }
        t();
        this.e--;
        this.h = true;
        this.k = DataFileConstants.NULL_CODEC;
        c cVar3 = c.NULL;
        this.i = cVar3;
        return cVar3;
    }

    private c c(boolean z) {
        if (z) {
            switch (s()) {
                case 125:
                    p();
                    this.h = true;
                    c cVar = c.END_OBJECT;
                    this.i = cVar;
                    return cVar;
                default:
                    this.e--;
                    break;
            }
        } else {
            switch (s()) {
                case 44:
                case 59:
                    break;
                case 125:
                    p();
                    this.h = true;
                    c cVar2 = c.END_OBJECT;
                    this.i = cVar2;
                    return cVar2;
                default:
                    throw b("Unterminated object");
            }
        }
        int s = s();
        switch (s) {
            case 39:
                t();
            case 34:
                this.j = a((char) s);
                b(b.DANGLING_NAME);
                this.h = true;
                c cVar3 = c.NAME;
                this.i = cVar3;
                return cVar3;
            default:
                t();
                this.e--;
                this.j = v();
                if (this.j.length() == 0) {
                    throw b("Expected name");
                }
                b(b.DANGLING_NAME);
                this.h = true;
                c cVar32 = c.NAME;
                this.i = cVar32;
                return cVar32;
        }
    }

    private c q() {
        switch (s()) {
            case 58:
                break;
            case 59:
            case 60:
            default:
                throw b("Expected ':'");
            case 61:
                t();
                if ((this.e < this.f || a(1)) && this.d[this.e] == '>') {
                    this.e++;
                    break;
                }
                break;
        }
        b(b.NONEMPTY_OBJECT);
        return r();
    }

    private c r() {
        int s = s();
        switch (s) {
            case 34:
                break;
            case 39:
                t();
                break;
            case 91:
                a(b.EMPTY_ARRAY);
                this.h = true;
                c cVar = c.BEGIN_ARRAY;
                this.i = cVar;
                return cVar;
            case 123:
                a(b.EMPTY_OBJECT);
                this.h = true;
                c cVar2 = c.BEGIN_OBJECT;
                this.i = cVar2;
                return cVar2;
            default:
                this.e--;
                return x();
        }
        this.k = a((char) s);
        this.h = true;
        c cVar3 = c.STRING;
        this.i = cVar3;
        return cVar3;
    }

    private boolean a(int i) {
        if (this.f != this.e) {
            this.f -= this.e;
            System.arraycopy(this.d, this.e, this.d, 0, this.f);
        } else {
            this.f = 0;
        }
        this.e = 0;
        do {
            int read = this.b.read(this.d, this.f, this.d.length - this.f);
            if (read == -1) {
                return false;
            }
            this.f = read + this.f;
        } while (this.f < i);
        return true;
    }

    private int s() {
        char c;
        while (true) {
            if (this.e < this.f || a(1)) {
                char[] cArr = this.d;
                int i = this.e;
                this.e = i + 1;
                c = cArr[i];
                switch (c) {
                    case '\t':
                    case '\n':
                    case '\r':
                    case ' ':
                        break;
                    case '#':
                        t();
                        u();
                        break;
                    case '/':
                        if (this.e == this.f && !a(1)) {
                            break;
                        } else {
                            t();
                            switch (this.d[this.e]) {
                                case '*':
                                    this.e++;
                                    if (!a("*/")) {
                                        throw b("Unterminated comment");
                                    }
                                    this.e += 2;
                                    break;
                                case '/':
                                    this.e++;
                                    u();
                                    break;
                            }
                        }
                        break;
                }
            } else {
                throw new EOFException("End of input");
            }
        }
        return c;
    }

    private void t() {
        if (!this.c) {
            throw b("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void u() {
        char c;
        do {
            if (this.e < this.f || a(1)) {
                char[] cArr = this.d;
                int i = this.e;
                this.e = i + 1;
                c = cArr[i];
                if (c == '\r') {
                    return;
                }
            } else {
                return;
            }
        } while (c != '\n');
    }

    private boolean a(String str) {
        while (true) {
            if (this.e + str.length() >= this.f && !a(str.length())) {
                return false;
            }
            for (int i = 0; i < str.length(); i++) {
                if (this.d[this.e + i] != str.charAt(i)) {
                    break;
                }
            }
            return true;
            this.e++;
        }
    }

    private String a(char c) {
        StringBuilder sb = null;
        do {
            int i = this.e;
            while (this.e < this.f) {
                char[] cArr = this.d;
                int i2 = this.e;
                this.e = i2 + 1;
                char c2 = cArr[i2];
                if (c2 == c) {
                    if (this.l) {
                        return "skipped!";
                    }
                    if (sb == null) {
                        return new String(this.d, i, (this.e - i) - 1);
                    }
                    sb.append(this.d, i, (this.e - i) - 1);
                    return sb.toString();
                }
                if (c2 == '\\') {
                    if (sb == null) {
                        sb = new StringBuilder();
                    }
                    sb.append(this.d, i, (this.e - i) - 1);
                    sb.append(w());
                    i = this.e;
                }
                sb = sb;
                i = i;
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.d, i, this.e - i);
        } while (a(1));
        throw b("Unterminated string");
    }

    private String v() {
        StringBuilder sb = null;
        do {
            int i = this.e;
            while (this.e < this.f) {
                char[] cArr = this.d;
                int i2 = this.e;
                this.e = i2 + 1;
                switch (cArr[i2]) {
                    case '\t':
                    case '\n':
                    case '\f':
                    case '\r':
                    case ' ':
                    case ',':
                    case ':':
                    case '[':
                    case ']':
                    case '{':
                    case '}':
                        break;
                    case '#':
                    case '/':
                    case ';':
                    case '=':
                    case '\\':
                        t();
                        break;
                }
                this.e--;
                if (this.l) {
                    return "skipped!";
                }
                if (sb == null) {
                    return new String(this.d, i, this.e - i);
                }
                sb.append(this.d, i, this.e - i);
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.d, i, this.e - i);
        } while (a(1));
        return sb.toString();
    }

    public String toString() {
        return getClass().getSimpleName() + " near " + ((Object) z());
    }

    private char w() {
        if (this.e == this.f && !a(1)) {
            throw b("Unterminated escape sequence");
        }
        char[] cArr = this.d;
        int i = this.e;
        this.e = i + 1;
        char c = cArr[i];
        switch (c) {
            case 'b':
                return '\b';
            case 'f':
                return '\f';
            case 'n':
                return '\n';
            case 'r':
                return '\r';
            case 't':
                return '\t';
            case 'u':
                if (this.e + 4 > this.f && !a(4)) {
                    throw b("Unterminated escape sequence");
                }
                String str = new String(this.d, this.e, 4);
                this.e += 4;
                return (char) Integer.parseInt(str, 16);
            default:
                return c;
        }
    }

    private c x() {
        String v = v();
        if (v.length() == 0) {
            throw b("Expected literal value");
        }
        this.k = v;
        this.h = true;
        this.i = null;
        return null;
    }

    private void y() {
        if (this.k.equalsIgnoreCase(DataFileConstants.NULL_CODEC)) {
            this.i = c.NULL;
            return;
        }
        if (this.k.equalsIgnoreCase("true") || this.k.equalsIgnoreCase("false")) {
            this.i = c.BOOLEAN;
            return;
        }
        try {
            Double.parseDouble(this.k);
            this.i = c.NUMBER;
        } catch (NumberFormatException e) {
            throw b("invalid number or unquoted string");
        }
    }

    private IOException b(String str) {
        throw new e(str + " near " + ((Object) z()));
    }

    private CharSequence z() {
        StringBuilder sb = new StringBuilder();
        int min = Math.min(this.e, 20);
        sb.append(this.d, this.e - min, min);
        sb.append(this.d, this.e, Math.min(this.f - this.e, 20));
        return sb;
    }
}
