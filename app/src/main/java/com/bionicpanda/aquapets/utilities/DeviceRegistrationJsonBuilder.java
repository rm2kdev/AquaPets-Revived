package com.bionicpanda.aquapets.utilities;

import android.content.ContentResolver;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.bionicpanda.aquapets.game.PlayerData;
import com.tapjoy.TapjoyConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class DeviceRegistrationJsonBuilder {
    public static JSONObject a(TelephonyManager telephonyManager, ContentResolver contentResolver, boolean z, String str) {
        String str2;
        String string = Settings.Secure.getString(contentResolver, TapjoyConstants.TJC_ANDROID_ID);
        String deviceId = PlayerData.csf;
        try {
            String imei = telephonyManager.getDeviceId();
            if (imei != null) {
                deviceId = imei;
            } else {
                String subscriberId = telephonyManager.getSubscriberId();
                if (subscriberId != null) {
                    deviceId = subscriberId;
                }
            }
        } catch (SecurityException unused) {
        }
        str2 = PlayerData.csf;
        if (Integer.parseInt(Build.VERSION.SDK) >= 9) {
            try {
                str2 = Build.SERIAL;
            } catch (SecurityException unused) {
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("uuid", str);
            jSONObject.put("carrier_id", deviceId);
            jSONObject.put(TapjoyConstants.TJC_ANDROID_ID, string);
            jSONObject.put("serial", str2);
            LogUtil.a(str + "|" + deviceId + "|" + string + "|" + str2, new Object[0]);
            if (z) {
                String[] strArr = {str, deviceId, string, str2};
                LogUtil.a("input = " + strArr, new Object[0]);
                for (int i = 0; i < strArr.length; i++) {
                    LogUtil.a("input " + i + "= " + strArr[i], new Object[0]);
                }
                jSONObject.put("signature", Sha1HashUtil.a(strArr, "m]<L.7] ]wMc9ecZ OKp]![h(~@*mJu,;b(]`Oq'u5F-J'Fjxs'xwn'CE:)<;3h9L!x;@~|<Oa}~CQ4Tp*sT{*AK'_*y~$DOcllIDS9LHwBVwb9SXOaZSX'n38U.{P2*"));
            }
        } catch (JSONException e) {
            LogUtil.a("Error in JSON input", new Object[0]);
        }
        return jSONObject;
    }

    public static String b(TelephonyManager telephonyManager, ContentResolver contentResolver, boolean z, String str) {
        JSONObject a2 = a(telephonyManager, contentResolver, z, str);
        LogUtil.a("json deviceInfo = " + Base64Util.a(a2.toString().getBytes()), new Object[0]);
        return Base64Util.a(a2.toString().getBytes());
    }
}
