package com.tinidream.statstracker;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.bionicpanda.aquapets.game.PlayerData;
import com.facebook.widget.PlacePickerFragment;
import com.tapjoy.TapjoyConstants;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Locale;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.DefaultHttpClient;

/* loaded from: classes.dex */
public class StatsTracker {
    Activity activity;
    boolean showLog;

    public StatsTracker(Activity activity, boolean z) {
        this.showLog = z;
        this.activity = activity;
        if (this.activity == null) {
            Log.w("StatsTracker", "ERROR:activity is null.");
        }
    }

    String parseURL(String str, String str2) {
        String str3;
        String iPAddress;
        String str4 = PlayerData.csf;
        try {
            String string = Settings.Secure.getString(this.activity.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID);
            if (string != null && !string.equals(PlayerData.csf)) {
                str4 = String.valueOf(PlayerData.csf) + "/android_id/" + string;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (str != null) {
            try {
                if (!str.equals(PlayerData.csf)) {
                    str4 = String.valueOf(str4) + "/open_udid/" + str;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        try {
            String deviceId = ((TelephonyManager) this.activity.getSystemService("phone")).getDeviceId();
            if (deviceId != null && deviceId != PlayerData.csf) {
                str4 = String.valueOf(str4) + "/imei/" + deviceId;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        try {
            String mACAddress = getMACAddress();
            if (mACAddress != null && !mACAddress.equals(PlayerData.csf)) {
                str4 = String.valueOf(str4) + "/mac_address/" + mACAddress;
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        try {
            iPAddress = getIPAddress(true);
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        if (iPAddress != null && !iPAddress.equals(PlayerData.csf)) {
            str3 = String.valueOf(str4) + "/ip_address/" + iPAddress;
            if (str2 == null && str2 != PlayerData.csf) {
                try {
                    return String.valueOf(str3) + "/odin/" + str2;
                } catch (Exception e6) {
                    e6.printStackTrace();
                    return str3;
                }
            }
        }
        str3 = str4;
        return str2 == null ? str3 : str3;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:22:0x0064
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    private java.lang.String getIPAddress(boolean r6) {
        /*
            r5 = this;
            java.util.Enumeration r0 = java.net.NetworkInterface.getNetworkInterfaces()     // Catch: java.lang.Exception -> L64
            java.util.ArrayList r0 = java.util.Collections.list(r0)     // Catch: java.lang.Exception -> L64
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Exception -> L64
        Lc:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> L64
            if (r0 != 0) goto L15
        L12:
            java.lang.String r0 = ""
        L14:
            return r0
        L15:
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Exception -> L64
            java.net.NetworkInterface r0 = (java.net.NetworkInterface) r0     // Catch: java.lang.Exception -> L64
            java.util.Enumeration r0 = r0.getInetAddresses()     // Catch: java.lang.Exception -> L64
            java.util.ArrayList r0 = java.util.Collections.list(r0)     // Catch: java.lang.Exception -> L64
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Exception -> L64
        L27:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Exception -> L64
            if (r0 == 0) goto Lc
            java.lang.Object r0 = r3.next()     // Catch: java.lang.Exception -> L64
            java.net.InetAddress r0 = (java.net.InetAddress) r0     // Catch: java.lang.Exception -> L64
            boolean r1 = r0.isLoopbackAddress()     // Catch: java.lang.Exception -> L64
            if (r1 != 0) goto L27
            java.lang.String r1 = r0.getHostAddress()     // Catch: java.lang.Exception -> L64
            java.util.Locale r4 = java.util.Locale.ENGLISH     // Catch: java.lang.Exception -> L64
            java.lang.String r1 = r1.toUpperCase(r4)     // Catch: java.lang.Exception -> L64
            boolean r4 = org.apache.http.conn.util.InetAddressUtils.isIPv4Address(r1)     // Catch: java.lang.Exception -> L64
            if (r6 == 0) goto L52
            int r0 = r0.hashCode()     // Catch: java.lang.Exception -> L64
            java.lang.String r0 = android.text.format.Formatter.formatIpAddress(r0)     // Catch: java.lang.Exception -> L64
            goto L14
        L52:
            if (r4 != 0) goto L27
            r0 = 37
            int r0 = r1.indexOf(r0)     // Catch: java.lang.Exception -> L64
            if (r0 >= 0) goto L5e
            r0 = r1
            goto L14
        L5e:
            r2 = 0
            java.lang.String r0 = r1.substring(r2, r0)     // Catch: java.lang.Exception -> L64
            goto L14
        L64:
            r0 = move-exception
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tinidream.statstracker.StatsTracker.getIPAddress(boolean):java.lang.String");
    }

    private String getMACAddress() {
        if (Build.VERSION.SDK_INT >= 9) {
            String mACAddress = getMACAddress("wlan0");
            if (mACAddress == null || mACAddress.equals(PlayerData.csf)) {
                return getMACAddress("eth0");
            }
            return mACAddress;
        }
        return getMacAddressLegacy();
    }

    private static String loadFileAsString(String str) {
        StringBuffer stringBuffer = new StringBuffer(PlacePickerFragment.DEFAULT_RADIUS_IN_METERS);
        BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
        char[] cArr = new char[1024];
        while (true) {
            int read = bufferedReader.read(cArr);
            if (read != -1) {
                stringBuffer.append(String.valueOf(cArr, 0, read));
            } else {
                bufferedReader.close();
                return stringBuffer.toString();
            }
        }
    }

    private String getMacAddressLegacy() {
        try {
            return loadFileAsString("/sys/class/net/eth0/address").toUpperCase(Locale.ENGLISH).substring(0, 17);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    @SuppressLint({"NewApi"})
    private String getMACAddress(String str) {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (str == null || networkInterface.getName().equalsIgnoreCase(str)) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return PlayerData.csf;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (byte b : hardwareAddress) {
                        sb.append(String.format("%02X:", Byte.valueOf(b)));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
        } catch (Exception e) {
        }
        return PlayerData.csf;
    }

    public void createUserWithOpenUDID(String str, String str2) {
        final String parseURL = parseURL(str, str2);
        new Thread(new Runnable() { // from class: com.tinidream.statstracker.StatsTracker.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    StatsTracker.this.sendFeed("create", parseURL);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    public void loginUserWithOpenUDID(String str, String str2) {
        final String parseURL = parseURL(str, str2);
        new Thread(new Runnable() { // from class: com.tinidream.statstracker.StatsTracker.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    StatsTracker.this.sendFeed("login", parseURL);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    public void purchasInAppWithOpenUDID(String str, String str2, String str3) {
        final String str4 = String.valueOf(parseURL(str, str2)) + "/amount/" + str3;
        new Thread(new Runnable() { // from class: com.tinidream.statstracker.StatsTracker.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    StatsTracker.this.sendFeed("purchaseinapp", str4);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String sendFeed(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        try {
            DefaultHttpClient defaultHttpClient = new DefaultHttpClient();
            String str3 = "http://public.pxladdicts.com/track/" + str + "/app_bundle_id/" + this.activity.getPackageName() + str2;
            if (this.showLog) {
                Log.w("StatsTracker", str3);
            }
            HttpResponse execute = defaultHttpClient.execute(new HttpGet(str3));
            if (execute.getStatusLine().getStatusCode() == 200) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(execute.getEntity().getContent()));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    sb.append(readLine);
                }
                if (this.showLog) {
                    Log.w("StatsTracker", sb.toString());
                }
            } else if (this.showLog) {
                Log.w("StatsTracker", "Failed to sent data");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sb.toString();
    }
}
