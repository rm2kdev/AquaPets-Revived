package com.bionicpanda.aquapets.utilities;

import android.content.Context;
import android.text.Editable;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.facebook.widget.PlacePickerFragment;
import com.flurry.org.apache.avro.file.DataFileConstants;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLDecoder;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class StringUtil {
    public static boolean a(String str) {
        return DataFileConstants.NULL_CODEC.equalsIgnoreCase(str) || str == null || str.replaceAll("\\s", PlayerData.csf).length() == 0;
    }

    public static boolean a(Editable editable) {
        return a(editable.toString());
    }

    public static String a(int i) {
        SecureRandom secureRandom = new SecureRandom();
        String str = PlayerData.csf;
        for (int i2 = 0; i2 < i; i2++) {
            str = str + ((char) (secureRandom.nextInt(95) + 32));
        }
        return str;
    }

    public static String a(Context context, String str) {
        return a(context, str, context.getString(R.string.bpapi_bp_platform_default_error_message));
    }

    public static String a(Context context, String str, String str2) {
        int identifier = context.getResources().getIdentifier(str, "string", context.getPackageName());
        LogUtil.c(String.format("Getting Network Message for %s: %d!", str, Integer.valueOf(identifier)));
        if (identifier != 0) {
            return context.getString(identifier);
        }
        return str2;
    }

    public static String a(ArrayList<String> arrayList, String str) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < arrayList.size()) {
                if (i2 != 0) {
                    sb.append(str);
                }
                sb.append(arrayList.get(i2));
                i = i2 + 1;
            } else {
                return sb.toString();
            }
        }
    }

    public static String a(InputStream inputStream) throws java.io.IOException {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream), PlacePickerFragment.DEFAULT_RADIUS_IN_METERS);
        for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
            sb.append(readLine);
        }
        inputStream.close();
        return sb.toString();
    }

    public static Map<String, List<String>> b(String str) throws java.io.UnsupportedEncodingException {
        String str2;
        HashMap hashMap = new HashMap();
        for (String str3 : str.split("&")) {
            String[] split = str3.split("=");
            String decode = URLDecoder.decode(split[0], "UTF-8");
            if (split.length <= 1) {
                str2 = PlayerData.csf;
            } else {
                str2 = URLDecoder.decode(split[1], "UTF-8");
            }
            List list = (List) hashMap.get(decode);
            if (list == null) {
                list = new ArrayList();
                hashMap.put(decode, list);
            }
            list.add(str2);
        }
        return hashMap;
    }

    public static String a(String str, boolean z) {
        String replaceAll = str.replaceAll("\\s+", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        return z ? replaceAll.replaceAll("\\A\\s+|\\s+\\z", PlayerData.csf) : replaceAll;
    }
}
