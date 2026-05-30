package com.tinidream.OpenUDID;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import com.tapjoy.TapjoyConstants;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class a implements ServiceConnection {
    private static String f = null;
    private static boolean g = false;

    /* renamed from: a, reason: collision with root package name */
    private final Context f555a;
    private List b;
    private final SharedPreferences d;
    private final Random e = new Random();
    private Map c = new HashMap();

    private a(Context context) {
        this.d = context.getSharedPreferences("openudid_prefs", 0);
        this.f555a = context;
    }

    public static String a() {
        if (!g) {
            Log.e("OpenUDID", "Initialisation isn't done");
        }
        return f;
    }

    public static void a(Context context) {
        a aVar = new a(context);
        String string = aVar.d.getString("openudid", null);
        f = string;
        if (string != null) {
            new StringBuilder("OpenUDID: ").append(f);
            g = true;
            return;
        }
        aVar.b = context.getPackageManager().queryIntentServices(new Intent("org.OpenUDID.GETUDID"), 0);
        new StringBuilder(String.valueOf(aVar.b.size())).append(" services matches OpenUDID");
        if (aVar.b != null) {
            aVar.c();
        }
    }

    public static boolean b() {
        return g;
    }

    private void c() {
        byte b = 0;
        if (this.b.size() > 0) {
            new StringBuilder("Trying service ").append((Object) ((ResolveInfo) this.b.get(0)).loadLabel(this.f555a.getPackageManager()));
            ServiceInfo serviceInfo = ((ResolveInfo) this.b.get(0)).serviceInfo;
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(serviceInfo.applicationInfo.packageName, serviceInfo.name));
            this.f555a.bindService(intent, this, 1);
            this.b.remove(0);
            return;
        }
        if (!this.c.isEmpty()) {
            TreeMap treeMap = new TreeMap(new b(this, b));
            treeMap.putAll(this.c);
            f = (String) treeMap.firstKey();
        }
        if (f == null) {
            String string = Settings.Secure.getString(this.f555a.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID);
            f = string;
            if (string == null || f.equals("9774d56d682e549c") || f.length() < 15) {
                f = new BigInteger(64, new SecureRandom()).toString(16);
            }
        }
        new StringBuilder("OpenUDID: ").append(f);
        SharedPreferences.Editor edit = this.d.edit();
        edit.putString("openudid", f);
        edit.commit();
        g = true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        String readString;
        try {
            Parcel obtain = Parcel.obtain();
            obtain.writeInt(this.e.nextInt());
            Parcel obtain2 = Parcel.obtain();
            iBinder.transact(1, Parcel.obtain(), obtain2, 0);
            if (obtain.readInt() == obtain2.readInt() && (readString = obtain2.readString()) != null) {
                new StringBuilder("Received ").append(readString);
                if (this.c.containsKey(readString)) {
                    this.c.put(readString, Integer.valueOf(((Integer) this.c.get(readString)).intValue() + 1));
                } else {
                    this.c.put(readString, 1);
                }
            }
        } catch (RemoteException e) {
            Log.e("OpenUDID", "RemoteException: " + e.getMessage());
        }
        this.f555a.unbindService(this);
        c();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
