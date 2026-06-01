package a.a;

import com.bionicpanda.aquapets.game.PlayerData;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import twitter4j.conf.PropertyConfiguration;

/* loaded from: classes.dex */
public class OAuthHelper {

    public static String a(String str) {
        if (str == null) {
            return PlayerData.csf;
        }
        try {
            return URLEncoder.encode(str, "UTF-8").replace("+", "%20").replace("*", "%2A").replace("%7E", "~");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    public static String b(String str) {
        if (str == null) {
            return PlayerData.csf;
        }
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    public static a.a.c.a c(String str) {
        String b;
        String b2;
        a.a.c.a aVar = new a.a.c.a();
        if (d(str)) {
            return aVar;
        }
        for (String str2 : str.split("\\&")) {
            int indexOf = str2.indexOf(61);
            if (indexOf < 0) {
                b = b(str2);
                b2 = null;
            } else {
                b = b(str2.substring(0, indexOf));
                b2 = b(str2.substring(indexOf + 1));
            }
            aVar.a(b, b2);
        }
        return aVar;
    }

    public static a.a.c.a a(InputStream inputStream) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder sb = new StringBuilder();
            for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                sb.append(readLine);
            }
            return c(sb.toString());
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean d(String str) {
        return str == null || str.length() == 0;
    }

    public static String a(String str, String... strArr) {
        StringBuilder sb = new StringBuilder(str + (str.contains("?") ? "&" : "?"));
        for (int i = 0; i < strArr.length; i += 2) {
            if (i > 0) {
                sb.append("&");
            }
            sb.append(a(strArr[i]) + "=" + a(strArr[i + 1]));
        }
        return sb.toString();
    }

    public static a.a.c.a e(String str) {
        a.a.c.a aVar = new a.a.c.a();
        if (str != null && str.startsWith("OAuth ")) {
            for (String str2 : str.substring("OAuth ".length()).split(",")) {
                String[] split = str2.split("=");
                aVar.a(split[0].trim(), split[1].replace("\"", PlayerData.csf).trim());
            }
        }
        return aVar;
    }

    public static String a(String str, String str2) {
        return a(str) + "=\"" + a(str2) + "\"";
    }

    public static void b(String str, String str2) {
        if (System.getProperty(PropertyConfiguration.DEBUG) != null) {
            System.out.println("[SIGNPOST] " + str + ": " + str2);
        }
    }
}
