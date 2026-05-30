package com.google.ads;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes.dex */
public class aj {
    private af d;

    /* renamed from: a, reason: collision with root package name */
    private String f404a = "googleads.g.doubleclick.net";
    private String b = "/pagead/ads";
    private String[] c = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
    private ae e = new ae();

    public aj(af afVar) {
        this.d = afVar;
    }

    public boolean a(Uri uri) {
        if (uri == null) {
            throw new NullPointerException();
        }
        try {
            String host = uri.getHost();
            for (String str : this.c) {
                if (host.endsWith(str)) {
                    return true;
                }
            }
            return false;
        } catch (NullPointerException e) {
            return false;
        }
    }

    public void a(String str) {
        this.c = str.split(",");
    }

    public Uri a(Uri uri, Context context) {
        try {
            return a(uri, context, uri.getQueryParameter("ai"), true);
        } catch (UnsupportedOperationException e) {
            throw new ak("Provided Uri is not in a valid state");
        }
    }

    private Uri a(Uri uri, String str, String str2) {
        String uri2 = uri.toString();
        int indexOf = uri2.indexOf("&adurl");
        if (indexOf == -1) {
            indexOf = uri2.indexOf("?adurl");
        }
        if (indexOf != -1) {
            return Uri.parse(uri2.substring(0, indexOf + 1) + str + "=" + str2 + "&" + uri2.substring(indexOf + 1));
        }
        return uri.buildUpon().appendQueryParameter(str, str2).build();
    }

    private Uri a(Uri uri, Context context, String str, boolean z) {
        String a2;
        try {
            if (uri.getQueryParameter("ms") != null) {
                throw new ak("Query parameter already exists: ms");
            }
            if (z) {
                a2 = this.d.a(context, str);
            } else {
                a2 = this.d.a(context);
            }
            return a(uri, "ms", a2);
        } catch (UnsupportedOperationException e) {
            throw new ak("Provided Uri is not in a valid state");
        }
    }
}
