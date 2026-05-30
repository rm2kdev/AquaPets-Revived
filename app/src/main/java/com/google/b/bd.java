package com.google.b;

import com.bionicpanda.aquapets.game.PlayerData;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
class bd {

    /* renamed from: a, reason: collision with root package name */
    private static final Pattern f520a = Pattern.compile("(^[a-zA-Z][a-zA-Z0-9\\ \\$_\\-]*$)|(^[\\$_][a-zA-Z][a-zA-Z0-9\\ \\$_\\-]*$)");

    bd() {
    }

    public String a(String str) {
        cg.a(str);
        cg.a(!PlayerData.csf.equals(str.trim()));
        if (!f520a.matcher(str).matches()) {
            throw new IllegalArgumentException(str + " is not a valid JSON field name.");
        }
        return str;
    }
}
