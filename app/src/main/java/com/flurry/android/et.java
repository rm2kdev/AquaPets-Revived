package com.flurry.android;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.bionicpanda.aquapets.game.PlayerData;

/* loaded from: classes.dex */
final class et {
    private static Context mContext = null;

    et() {
    }

    static void g(Context context) {
        mContext = context;
    }

    static synchronized void z(String str) {
        synchronized (et.class) {
            if (mContext != null) {
                SharedPreferences.Editor edit = mContext.getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
                edit.putString("flurry_last_user_id", str);
                edit.commit();
                if (!TextUtils.isEmpty(str)) {
                    FlurryAppCloud.d(mContext, str);
                }
            }
        }
    }

    static synchronized void d(String str, String str2, String str3) {
        synchronized (et.class) {
            if (mContext != null) {
                SharedPreferences.Editor edit = mContext.getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
                if (!TextUtils.isEmpty(str)) {
                    edit.putString("flurry_last_user_name", str);
                }
                if (!TextUtils.isEmpty(str)) {
                    edit.putString("flurry_last_user_email", str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    edit.putString("flurry_last_user_session", str3);
                }
                edit.commit();
                Log.i("AppCloudUserHelper", "saveLastLoggedInUserData, (Name, Email, Token) = ( " + str + " , " + str2 + " , " + str3 + " )");
            }
        }
    }

    static synchronized void A(String str) {
        synchronized (et.class) {
            if (mContext != null) {
                SharedPreferences.Editor edit = mContext.getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
                edit.putString("flurry_last_user_pass", str);
                edit.commit();
            }
        }
    }

    static synchronized void aX() {
        synchronized (et.class) {
            if (mContext != null) {
                SharedPreferences.Editor edit = mContext.getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
                edit.putString("flurry_last_user_session", PlayerData.csf);
                edit.commit();
            }
        }
    }

    static synchronized AppCloudUser aY() {
        AppCloudUser appCloudUser = null;
        synchronized (et.class) {
            if (mContext != null) {
                AppCloudUser appCloudUser2 = new AppCloudUser();
                String aZ = aZ();
                if (!TextUtils.isEmpty(aZ)) {
                    appCloudUser2.setId(aZ);
                    String ba = ba();
                    if (!TextUtils.isEmpty(ba)) {
                        appCloudUser2.setUsername(ba);
                    }
                    String bb = bb();
                    if (!TextUtils.isEmpty(bb)) {
                        appCloudUser2.setEmail(bb);
                    }
                    appCloudUser2.password = bc();
                    appCloudUser = appCloudUser2;
                }
            }
        }
        return appCloudUser;
    }

    static synchronized String aZ() {
        String string;
        synchronized (et.class) {
            if (mContext == null) {
                string = PlayerData.csf;
            } else {
                string = mContext.getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).getString("flurry_last_user_id", PlayerData.csf);
            }
        }
        return string;
    }

    static synchronized String ba() {
        String string;
        synchronized (et.class) {
            if (mContext == null) {
                string = PlayerData.csf;
            } else {
                string = mContext.getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).getString("flurry_last_user_name", PlayerData.csf);
            }
        }
        return string;
    }

    static synchronized String bb() {
        String string;
        synchronized (et.class) {
            if (mContext == null) {
                string = PlayerData.csf;
            } else {
                string = mContext.getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).getString("flurry_last_user_email", PlayerData.csf);
            }
        }
        return string;
    }

    static synchronized String bc() {
        String string;
        synchronized (et.class) {
            if (mContext == null) {
                string = PlayerData.csf;
            } else {
                string = mContext.getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).getString("flurry_last_user_pass", PlayerData.csf);
            }
        }
        return string;
    }

    static synchronized String bd() {
        String string;
        synchronized (et.class) {
            if (mContext == null) {
                string = PlayerData.csf;
            } else {
                string = mContext.getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).getString("flurry_last_user_session", PlayerData.csf);
                Log.i("AppCloudUserHelper", "User Session = " + string);
            }
        }
        return string;
    }

    static synchronized void be() {
        synchronized (et.class) {
            if (mContext != null) {
                mContext.getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit().clear().commit();
            }
        }
    }
}
