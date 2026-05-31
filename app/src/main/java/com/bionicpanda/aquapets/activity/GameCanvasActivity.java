package com.bionicpanda.aquapets.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Debug;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.BaseGameCanvas;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.EntityLayer;
import com.bionicpanda.aquapets.game.ar;
import com.bionicpanda.aquapets.game.as;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.bionicpanda.aquapets.utilities.at;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import com.tapjoy.TapjoyConstants;
import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class GameCanvasActivity extends BaseGameCanvas implements com.bionicpanda.aquapets.utilities.f, com.bionicpanda.aquapets.utilities.g, com.bionicpanda.aquapets.utilities.GameCanvasListener, com.bionicpanda.aquapets.utilities.OwnTankSceneListener {
    private static final Random l = new Random();

    @Override // com.bionicpanda.aquapets.game.BaseGameCanvas, org.anddev.andengine.ui.activity.BaseGameActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c.setTankToDefault();
    }

    @Override // com.bionicpanda.aquapets.game.BaseGameCanvas, org.anddev.andengine.ui.a
    public void a() {
        com.bionicpanda.aquapets.game.FishFoodItem foodItem;
        super.a();
        ar a2 = this.d.s().a(c.getCurrentTankBackground());
        if (a2 == null) {
            as s = this.d.s();
            PlayerData playerData = c;
            a2 = s.a(PlayerData.DEFAULT_TANK_BACKGROUND);
        }
        if (c.getCurrentFood() != null) {
            foodItem = this.d.u().a(c.getCurrentFood());
        } else {
            foodItem = null;
        }
        this.tankSceneController.loadTankBackground(a2);
        this.tankSceneController.enterFishFoodMode(foodItem);
        this.tankSceneController.loadFishIntoTank(c.getTank());
        this.tankSceneController.updateHudFromPlayerData(c);
        if (c.getNumTanks() > 1) {
            this.tankSceneController.loadFriendTankHudIcons();
        }
        this.tankSceneController.a(this.i.h(), this.i.i());
    }

    @Override // com.bionicpanda.aquapets.game.BaseGameCanvas, org.anddev.andengine.ui.a
    public org.anddev.andengine.d.c.b b() {
        int i = 2;
        if (a(this, "android.service.wallpaper.LIVE_WALLPAPER_CHOOSER")) {
            i = 1;
        }
        return this.tankSceneController.createScene(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0082, code lost:
    
        if (r4.getYear() >= r5.getYear()) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c3, code lost:
    
        if (r4.getYear() == r5.getYear()) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00cd, code lost:
    
        if (r4.getYear() > r5.getYear()) goto L12;
     */
    @Override // com.bionicpanda.aquapets.game.BaseGameCanvas, org.anddev.andengine.ui.activity.BaseGameActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onResume() {
        /*
            r10 = this;
            r0 = 1
            r1 = 0
            super.onResume()
            java.lang.String r2 = "RESUME CANVAS"
            java.lang.Object[] r3 = new java.lang.Object[r1]
            com.bionicpanda.aquapets.utilities.LogUtil.a(r2, r3)
            long r2 = java.lang.System.currentTimeMillis()
            java.util.Date r4 = new java.util.Date
            r4.<init>(r2)
            java.util.Date r5 = new java.util.Date
            com.bionicpanda.aquapets.game.PlayerData r6 = com.bionicpanda.aquapets.activity.GameCanvasActivity.c
            long r6 = r6.lastLocalFeedCheckTime
            r5.<init>(r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "CHECKING LOCAL, today = "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r4)
            java.lang.String r7 = ", previous = "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r5)
            java.lang.String r7 = ",lastServerCheckTime = "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.util.Date r7 = new java.util.Date
            com.bionicpanda.aquapets.utilities.BPApplication r8 = r10.d
            long r8 = r8.q
            r7.<init>(r8)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.bionicpanda.aquapets.utilities.LogUtil.c(r6)
            com.bionicpanda.aquapets.utilities.BPApplication r6 = r10.d
            if (r6 == 0) goto Lcf
            com.bionicpanda.aquapets.utilities.BPApplication r6 = r10.d
            long r6 = r6.q
            long r2 = r2 - r6
            r6 = 3600000(0x36ee80, double:1.7786363E-317)
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 <= 0) goto Lcf
            java.lang.String r2 = "GETTING HERE"
            com.bionicpanda.aquapets.utilities.LogUtil.c(r2)
            int r2 = r4.getDate()
            int r3 = r5.getDate()
            if (r2 <= r3) goto Lb1
            int r2 = r4.getMonth()
            int r3 = r5.getMonth()
            if (r2 < r3) goto Lb1
            int r2 = r4.getYear()
            int r3 = r5.getYear()
            if (r2 < r3) goto Lb1
        L84:
            if (r0 == 0) goto L8b
            java.lang.String r0 = "bpapi_success_get_time_check"
            r10.d(r0)
        L8b:
            boolean r0 = r10.e
            if (r0 == 0) goto Lb0
            com.bionicpanda.aquapets.game.PlayerData r0 = com.bionicpanda.aquapets.activity.GameCanvasActivity.c
            boolean r0 = r0.tankChanged
            if (r0 == 0) goto Lb0
            java.lang.String r0 = "RELOAD TANK ABCDFEGH"
            java.lang.Object[] r2 = new java.lang.Object[r1]
            com.bionicpanda.aquapets.utilities.LogUtil.a(r0, r2)
            java.lang.System.gc()
            r10.a()
            org.anddev.andengine.d.c.b r0 = r10.b()
            org.anddev.andengine.c.a r2 = r10.i
            r2.b(r0)
            r10.c()
            r10.e = r1
        Lb0:
            return
        Lb1:
            int r2 = r4.getMonth()
            int r3 = r5.getMonth()
            if (r2 <= r3) goto Lc5
            int r2 = r4.getYear()
            int r3 = r5.getYear()
            if (r2 == r3) goto L84
        Lc5:
            int r2 = r4.getYear()
            int r3 = r5.getYear()
            if (r2 > r3) goto L84
        Lcf:
            r0 = r1
            goto L84
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bionicpanda.aquapets.activity.GameCanvasActivity.onResume():void");
    }

    @Override // com.bionicpanda.aquapets.game.BaseGameCanvas, org.anddev.andengine.ui.a
    public void c() {
        com.bionicpanda.aquapets.utilities.LogUtil.a("On Loadcomplete", new Object[0]);
        super.c();
        c.tankChanged = false;
        ((BPApplication) getApplication()).b(c);
    }

    public static boolean a(Context context, String str) {
        return context.getPackageManager().queryIntentActivities(new Intent(str), 65536).size() > 0;
    }

    private void d(String str) {
        com.bionicpanda.aquapets.servercommunication.ApiClient.c((BPApplication) getApplication(), this, str);
    }

    @Override // com.bionicpanda.aquapets.utilities.f
    public void a(int i, String str, JSONObject jSONObject) {
        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("GameCanvasActivity: onNetworkSuccess: %s", str));
        switch (i) {
            case 20000:
                this.d.q = System.currentTimeMillis();
                if (str.equals("bpapi_success_get_time_check")) {
                    try {
                        a(((long) jSONObject.getDouble(TapjoyConstants.TJC_TIMESTAMP)) * 1000);
                        break;
                    } catch (JSONException e) {
                        com.bionicpanda.aquapets.utilities.LogUtil.c("Error getting server time for pearl check!");
                        com.bionicpanda.aquapets.utilities.LogUtil.a(e);
                        return;
                    }
                } else if (str.equalsIgnoreCase("bpapi_success_get_time_set")) {
                    try {
                        long j = ((long) jSONObject.getDouble(TapjoyConstants.TJC_TIMESTAMP)) * 1000;
                        c.lastFeedCheckTime = j;
                        c.lastLocalFeedCheckTime = j;
                        break;
                    } catch (JSONException e2) {
                        com.bionicpanda.aquapets.utilities.LogUtil.c("Detected error in JSON Object, should not occur: " + e2.toString());
                        return;
                    }
                }
                break;
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.f
    public void a(int i, String str, JSONObject jSONObject, String str2) {
    }

    protected void a(long j) {
        boolean z;
        int i;
        Date date = new Date(j);
        Date date2 = new Date(c.lastFeedCheckTime);
        long currentTimeMillis = System.currentTimeMillis();
        if (date.getDate() > date2.getDate() && date.getMonth() >= date2.getMonth() && date.getYear() >= date2.getYear()) {
            z = true;
        } else if (date.getMonth() <= date2.getMonth() || date.getYear() != date2.getYear()) {
            z = date.getYear() > date2.getYear();
        } else {
            z = true;
        }
        if (!z) {
            if (currentTimeMillis - j > 1800000) {
                com.bionicpanda.aquapets.utilities.LogUtil.c("CAUGHT CHEATING, UPDATING LOCAL TIME SO WE DON'T CHECK SERVERS");
                c.lastLocalFeedCheckTime = currentTimeMillis;
                c(this.d.getResources().getString(R.string.time_inconsistency_detected));
                return;
            } else {
                if (c.lastLocalFeedCheckTime == 0) {
                    c.lastLocalFeedCheckTime = c.lastFeedCheckTime;
                    return;
                }
                return;
            }
        }
        c.lastFeedCheckTime = j;
        c.lastLocalFeedCheckTime = j;
        if (c.getFoodCurrentFed().size() > 0) {
            c.setLastFed();
            c.clearCurrentFood();
            c.markGlowingFish();
            int i2 = -1;
            String str = null;
            HashMap<String, com.bionicpanda.aquapets.game.FishFoodItem> a2 = this.d.u().a();
            for (String str2 : c.getFoodLastFed()) {
                com.bionicpanda.aquapets.game.FishFoodItem foodItem = a2.get(str2);
                if (foodItem.c > i2) {
                    i = foodItem.c;
                } else {
                    str2 = str;
                    i = i2;
                }
                str = str2;
                i2 = i;
            }
            if (!at.a(str)) {
                if (l.nextFloat() < a2.get(str).n) {
                    c.dailyPearlClaim = true;
                } else {
                    c.dailyPearlClaim = false;
                }
            }
            c.tankChanged = true;
            this.e = true;
            c.wallpaperChanged = true;
            onResume();
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.GameCanvasListener
    public void d() {
        startActivity(new Intent(getApplicationContext(), (Class<?>) TankShopActivity.class).addFlags(65536));
    }

    @Override // com.bionicpanda.aquapets.utilities.GameCanvasListener
    public void e() {
        startActivity(new Intent(getApplicationContext(), (Class<?>) ManageTankActivity.class).addFlags(65536));
    }

    @Override // com.bionicpanda.aquapets.utilities.GameCanvasListener
    public void f() {
        c(this.d.getResources().getString(R.string.set_wallpaper_message));
        Intent intent = new Intent();
        intent.setAction("android.service.wallpaper.LIVE_WALLPAPER_CHOOSER");
        startActivityForResult(intent.addFlags(65536), 1);
        com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Set Live Wallpaper", (JSONObject) null);
    }

    @Override // com.bionicpanda.aquapets.utilities.GameCanvasListener
    public void a(com.bionicpanda.aquapets.game.RenderHelper gVar, ai aiVar) {
        int width = this.j.getWidth();
        int height = this.j.getHeight();
        if (gVar != null) {
            gVar.a(this);
            gVar.a(width, height);
        } else {
            com.bionicpanda.aquapets.game.RenderHelper gVar2 = new com.bionicpanda.aquapets.game.RenderHelper();
            gVar2.a(this);
            aiVar.b(gVar2);
            gVar2.a(width, height);
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.OwnTankSceneListener
    public void b(int i) {
        c.pearls += i;
    }

    @Override // com.bionicpanda.aquapets.utilities.OwnTankSceneListener
    public void a(boolean z) {
        c.dailyPearlClaim = z;
    }

    @Override // com.bionicpanda.aquapets.utilities.OwnTankSceneListener
    public void a(String str) {
        c.removeGlowingFish(str);
    }

    @Override // com.bionicpanda.aquapets.utilities.OwnTankSceneListener
    public void b(boolean z) {
        c.wallpaperChanged = z;
    }

    @Override // com.bionicpanda.aquapets.utilities.OwnTankSceneListener
    public void b(String str) {
        if (c.getFoodCurrentFed().size() == 0) {
            d("bpapi_success_get_time_set");
        }
        c.addFoodFed(str);
    }

    @Override // com.bionicpanda.aquapets.game.BaseGameCanvas, com.bionicpanda.aquapets.utilities.TankEventListener
    public Map<String, Integer> c_() {
        return c.getGlowingFish();
    }

    @Override // com.bionicpanda.aquapets.utilities.g
    public void a(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        com.bionicpanda.aquapets.utilities.LogUtil.a("BITMAP WITH " + bitmap.getWidth() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + bitmap.getHeight(), new Object[0]);
        byte[] bArr = new byte[byteArrayOutputStream.size()];
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        com.bionicpanda.aquapets.utilities.LogUtil.a("Before recycle bitmap", new Object[0]);
        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("saving captured bmp - Memory Used: %d MB", Integer.valueOf((int) (Debug.getNativeHeapAllocatedSize() / 1048576))), new Object[0]);
        bitmap.recycle();
        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("saving captured bmp post recycle - Memory Used: %d MB", Integer.valueOf((int) (Debug.getNativeHeapAllocatedSize() / 1048576))), new Object[0]);
        com.bionicpanda.aquapets.utilities.LogUtil.a("After recycle bitmap", new Object[0]);
        Intent intent = new Intent(getApplicationContext(), (Class<?>) TankShareActivity.class);
        com.bionicpanda.aquapets.utilities.LogUtil.a("screengrab not null before passing to intent? " + (byteArray != null), new Object[0]);
        intent.putExtra("screengrab", byteArray);
        startActivity(intent.addFlags(65536));
    }

    @Override // com.bionicpanda.aquapets.utilities.g
    public void a(Exception exc) {
    }

    @Override // com.bionicpanda.aquapets.utilities.GameCanvasListener
    public void a(boolean z, boolean z2) {
        if (com.bionicpanda.aquapets.servercommunication.SessionState.h() == -1) {
            Intent intent = new Intent(getApplicationContext(), (Class<?>) TankWallActivity.class);
            intent.addFlags(536870912);
            intent.putExtra("isSelf", z);
            intent.putExtra("isFriend", z2);
            intent.putExtra("owner", com.bionicpanda.aquapets.servercommunication.SessionState.d());
            startActivity(intent.addFlags(65536));
            return;
        }
        startActivity(new Intent(getApplicationContext(), (Class<?>) RegistrationActivity.class));
    }
}
