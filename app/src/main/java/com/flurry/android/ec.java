package com.flurry.android;

import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import java.util.List;
import org.apache.http.NameValuePair;

/* loaded from: classes.dex */
final class ec {
    public static String g(List<NameValuePair> list) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < list.size()) {
                StringBuilder sb2 = new StringBuilder();
                NameValuePair nameValuePair = list.get(i2);
                sb.append(sb2.append((nameValuePair.getName() + "=" + nameValuePair.getValue()).replaceAll(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "%20")).append("/").toString());
                i = i2 + 1;
            } else {
                return sb.toString();
            }
        }
    }
}
