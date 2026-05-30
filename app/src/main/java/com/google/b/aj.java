package com.google.b;

import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
final class aj {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f504a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final Set<Character> b;
    private static final Set<Character> c;
    private final boolean d;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add('\"');
        hashSet.add('\\');
        b = Collections.unmodifiableSet(hashSet);
        HashSet hashSet2 = new HashSet();
        hashSet2.add('<');
        hashSet2.add('>');
        hashSet2.add('&');
        hashSet2.add('=');
        hashSet2.add('\'');
        c = Collections.unmodifiableSet(hashSet2);
    }

    aj(boolean z) {
        this.d = z;
    }

    public String a(CharSequence charSequence) {
        StringBuffer stringBuffer = new StringBuffer(charSequence.length() + 20);
        try {
            a(charSequence, stringBuffer);
            return stringBuffer.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void a(CharSequence charSequence, StringBuffer stringBuffer) {
        int i = 0;
        int length = charSequence.length();
        int i2 = 0;
        while (i2 < length) {
            int codePointAt = Character.codePointAt(charSequence, i2);
            int charCount = Character.charCount(codePointAt);
            if (b(codePointAt) || a(codePointAt)) {
                stringBuffer.append(charSequence, i, i2);
                i = i2 + charCount;
                switch (codePointAt) {
                    case 8:
                        stringBuffer.append("\\b");
                        break;
                    case 9:
                        stringBuffer.append("\\t");
                        break;
                    case 10:
                        stringBuffer.append("\\n");
                        break;
                    case 12:
                        stringBuffer.append("\\f");
                        break;
                    case 13:
                        stringBuffer.append("\\r");
                        break;
                    case 34:
                        stringBuffer.append("\\\"");
                        break;
                    case 47:
                        stringBuffer.append("\\/");
                        break;
                    case 92:
                        stringBuffer.append("\\\\");
                        break;
                    default:
                        a(codePointAt, stringBuffer);
                        break;
                }
            }
            i2 += charCount;
        }
        stringBuffer.append(charSequence, i, length);
    }

    private boolean a(int i) {
        if (Character.isSupplementaryCodePoint(i)) {
            return false;
        }
        char c2 = (char) i;
        return b.contains(Character.valueOf(c2)) || (this.d && c.contains(Character.valueOf(c2)));
    }

    private static boolean b(int i) {
        return i < 32 || i == 8232 || i == 8233 || (i >= 127 && i <= 159);
    }

    private static void a(int i, Appendable appendable) {
        if (Character.isSupplementaryCodePoint(i)) {
            char[] chars = Character.toChars(i);
            a(chars[0], appendable);
            a(chars[1], appendable);
            return;
        }
        appendable.append("\\u").append(f504a[(i >>> 12) & 15]).append(f504a[(i >>> 8) & 15]).append(f504a[(i >>> 4) & 15]).append(f504a[i & 15]);
    }
}
