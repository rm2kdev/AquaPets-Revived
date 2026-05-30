package org.OpenUDID;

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
public class a implements ServiceConnection {
    private static String f = null;
    private static boolean g = false;

    /* renamed from: a, reason: collision with root package name */
    private final Context f586a;
    private List<ResolveInfo> b;
    private final SharedPreferences d;
    private final Random e = new Random();
    private Map<String, Integer> c = new HashMap();

    private a(Context context) {
        this.d = context.getSharedPreferences("openudid_prefs", 0);
        this.f586a = context;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        String readString;
        try {
            Parcel obtain = Parcel.obtain();
            obtain.writeInt(this.e.nextInt());
            Parcel obtain2 = Parcel.obtain();
            iBinder.transact(1, Parcel.obtain(), obtain2, 0);
            if (obtain.readInt() == obtain2.readInt() && (readString = obtain2.readString()) != null) {
                Log.d("OpenUDID", "Received " + readString);
                if (this.c.containsKey(readString)) {
                    this.c.put(readString, Integer.valueOf(this.c.get(readString).intValue() + 1));
                } else {
                    this.c.put(readString, 1);
                }
            }
        } catch (RemoteException e) {
            Log.e("OpenUDID", "RemoteException: " + e.getMessage());
        }
        this.f586a.unbindService(this);
        d();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }

    private void b() {
        SharedPreferences.Editor edit = this.d.edit();
        edit.putString("openudid", f);
        edit.commit();
    }

    private void c() {
        Log.d("OpenUDID", "Generating openUDID");
        f = Settings.Secure.getString(this.f586a.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID);
        if (f == null || f.equals("9774d56d682e549c") || f.length() < 15) {
            f = new BigInteger(64, new SecureRandom()).toString(16);
        }
    }

    private void d() {
        if (this.b.size() > 0) {
            Log.d("OpenUDID", "Trying service " + ((Object) this.b.get(0).loadLabel(this.f586a.getPackageManager())));
            ServiceInfo serviceInfo = this.b.get(0).serviceInfo;
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(serviceInfo.applicationInfo.packageName, serviceInfo.name));
            this.f586a.bindService(intent, this, 1);
            this.b.remove(0);
            return;
        }
        e();
        if (f == null) {
            c();
        }
        Log.d("OpenUDID", "OpenUDID: " + f);
        b();
        g = true;
    }

    private void e() {
        if (!this.c.isEmpty()) {
            TreeMap treeMap = new TreeMap(new b(this));
            treeMap.putAll(this.c);
            f = (String) treeMap.firstKey();
        }
    }

    public static String a() {
        if (!g) {
            Log.e("OpenUDID", "Initialisation isn't done");
        }
        return f;
    }

    public static void a(Context context) {
        a aVar = new a(context);
        f = aVar.d.getString("openudid", null);
        if (f == null) {
            aVar.b = context.getPackageManager().queryIntentServices(new Intent("org.OpenUDID.GETUDID"), 0);
            Log.d("OpenUDID", aVar.b.size() + " services matches OpenUDID");
            if (aVar.b != null) {
                aVar.d();
                return;
            }
            return;
        }
        Log.d("OpenUDID", "OpenUDID: " + f);
        g = true;
    }
}
