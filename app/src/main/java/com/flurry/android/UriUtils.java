package com.flurry.android;

import android.text.TextUtils;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.regex.Pattern;
import org.apache.http.client.utils.URIUtils;

/* loaded from: classes.dex */
public final class UriUtils {
    private static final Pattern je = Pattern.compile("/");

    public static String root(String str) {
        URI N;
        URI b;
        if (!TextUtils.isEmpty(str) && (N = N(str)) != null) {
            URI normalize = N.normalize();
            if (!normalize.isOpaque() && (b = b(normalize.getScheme(), normalize.getAuthority(), "/", null, null)) != null) {
                return b.toString();
            }
            return str;
        }
        return str;
    }

    public static String currentDir(String str) {
        URI N;
        URI resolve;
        if (!TextUtils.isEmpty(str) && (N = N(str)) != null) {
            URI normalize = N.normalize();
            if (!normalize.isOpaque() && (resolve = URIUtils.resolve(normalize, "./")) != null) {
                return resolve.toString();
            }
            return str;
        }
        return str;
    }

    public static String relativize(String str, String str2) {
        URI N;
        String str3;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (N = N(str)) != null) {
            URI normalize = N.normalize();
            URI N2 = N(str2);
            if (N2 != null) {
                URI normalize2 = N2.normalize();
                if (!normalize.isOpaque() && !normalize2.isOpaque()) {
                    String scheme = normalize.getScheme();
                    String scheme2 = normalize2.getScheme();
                    if (scheme2 != null || scheme == null) {
                        if (scheme2 == null || scheme2.equals(scheme)) {
                            String authority = normalize.getAuthority();
                            String authority2 = normalize2.getAuthority();
                            if (authority2 != null || authority == null) {
                                if (authority2 == null || authority2.equals(authority)) {
                                    String path = normalize.getPath();
                                    String path2 = normalize2.getPath();
                                    String[] split = je.split(path, -1);
                                    String[] split2 = je.split(path2, -1);
                                    int length = split.length;
                                    int length2 = split2.length;
                                    int i = 0;
                                    while (i < length2 && i < length && split[i].equals(split2[i])) {
                                        i++;
                                    }
                                    String query = normalize.getQuery();
                                    String fragment = normalize.getFragment();
                                    StringBuilder sb = new StringBuilder();
                                    if (i == length2 && i == length) {
                                        String query2 = normalize2.getQuery();
                                        String fragment2 = normalize2.getFragment();
                                        boolean equals = TextUtils.equals(query, query2);
                                        boolean equals2 = TextUtils.equals(fragment, fragment2);
                                        if (equals && equals2) {
                                            fragment = null;
                                            query = null;
                                        } else {
                                            String str4 = (!equals || TextUtils.isEmpty(fragment)) ? query : null;
                                            if (TextUtils.isEmpty(str4) && TextUtils.isEmpty(fragment)) {
                                                sb.append(split[length - 1]);
                                                str3 = fragment;
                                            } else {
                                                query = str4;
                                                str3 = fragment;
                                            }
                                            fragment = str3;
                                        }
                                    } else {
                                        int i2 = length - 1;
                                        int i3 = length2 - 1;
                                        for (int i4 = i; i4 < i3; i4++) {
                                            sb.append("..");
                                            sb.append("/");
                                        }
                                        while (i < i2) {
                                            sb.append(split[i]);
                                            sb.append("/");
                                            i++;
                                        }
                                        if (i < length) {
                                            sb.append(split[i]);
                                        }
                                        if (sb.length() == 0) {
                                            sb.append(".");
                                            sb.append("/");
                                        }
                                    }
                                    URI b = b(null, null, sb.toString(), query, fragment);
                                    if (b != null) {
                                        return b.toString();
                                    }
                                    return str;
                                }
                                return str;
                            }
                            return str;
                        }
                        return str;
                    }
                    return str;
                }
                return str;
            }
            return str;
        }
        return str;
    }

    private static URI N(String str) {
        try {
            return new URI(str);
        } catch (URISyntaxException e) {
            return null;
        }
    }

    private static URI b(String str, String str2, String str3, String str4, String str5) {
        try {
            return new URI(str, str2, str3, str4, str5);
        } catch (URISyntaxException e) {
            return null;
        }
    }
}
