package com.bionicpanda.aquapets.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Debug;
import android.util.Log;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.BaseGameCanvas;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.EntityLayer;
import com.bionicpanda.aquapets.game.TankBackgroundDefinition;
import com.bionicpanda.aquapets.game.TankSceneController;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.bionicpanda.aquapets.utilities.StringUtil;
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
public class GameCanvasActivity extends BaseGameCanvas implements com.bionicpanda.aquapets.utilities.ApiResponseCallback, com.bionicpanda.aquapets.utilities.ScreenshotCaptureCallback, com.bionicpanda.aquapets.utilities.GameCanvasListener, com.bionicpanda.aquapets.utilities.OwnTankSceneListener {
    private static final String TAG = "GameCanvasActivity";

    private static boolean isFeedCheckDue(Date today, Date previous) {
        if (today.getDate() > previous.getDate()) {
            if (today.getMonth() >= previous.getMonth() && today.getYear() >= previous.getYear()) {
                return true;
            }
        }
        if (today.getMonth() > previous.getMonth()) {
            if (today.getYear() == previous.getYear()) {
                return true;
            }
        }
        return today.getYear() > previous.getYear();
    }

    private static final Random l = new Random();
    private boolean pendingTankReload;

    @Override // com.bionicpanda.aquapets.game.BaseGameCanvas, org.anddev.andengine.ui.activity.BaseGameActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c.setTankToDefault();
    }

    @Override // com.bionicpanda.aquapets.game.BaseGameCanvas, org.anddev.andengine.ui.a
    public void a() {
        com.bionicpanda.aquapets.game.FishFoodItem foodItem;
        Log.i(TAG, "onLoadResources: building tank scene assets");
        super.a();
        this.tankSceneController.loadOwnTankHudIcons();
        String tankBackgroundId = c.getCurrentTankBackground();
        TankBackgroundDefinition a2 = TankSceneController.resolveTankBackground(
                this.application.getTankBackgroundCatalog(), tankBackgroundId);
        if (a2 != null && tankBackgroundId != null
                && !tankBackgroundId.trim().equals(a2.d)
                && !tankBackgroundId.trim().equals(PlayerData.DEFAULT_TANK_BACKGROUND)) {
            c.setCurrentTankBackground(a2.d);
        }
        if (c.getCurrentFood() != null) {
            foodItem = this.application.u().getFood(c.getCurrentFood());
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
        Log.i(TAG, "onLoadResources: tank background valid="
                + this.tankSceneController.hasValidBackgroundRegions()
                + " fishSlots=" + (c.getTank() != null ? c.getTank().size() : 0));
        this.tankSceneController.uploadTexturesToGpu(this.i.h(), this.i.i());
        Log.i(TAG, "onLoadResources: GPU texture upload queued before createScene");
    }

    @Override // com.bionicpanda.aquapets.game.BaseGameCanvas, org.anddev.andengine.ui.a
    public org.anddev.andengine.d.c.b b() {
        int i = 2;
        if (a(this, "android.service.wallpaper.LIVE_WALLPAPER_CHOOSER")) {
            i = 1;
        }
        Log.i(TAG, "createScene hudMode=" + i);
        org.anddev.andengine.d.c.b scene = this.tankSceneController.createScene(i);
        Log.i(TAG, "createScene done sceneNull=" + (scene == null)
                + " engineNull=" + (this.i == null));
        return scene;
    }

    public void onResume() {
        super.onResume();
        com.bionicpanda.aquapets.utilities.LogUtil.a("RESUME CANVAS", new Object[0]);
        long now = System.currentTimeMillis();
        Date today = new Date(now);
        Date previous = new Date(c.lastLocalFeedCheckTime);
        com.bionicpanda.aquapets.utilities.LogUtil.c("CHECKING LOCAL, today = " + today + ", previous = " + previous + ",lastServerCheckTime = " + new Date(this.application.q));
        if (this.application != null && now - this.application.q > 3600000L && isFeedCheckDue(today, previous)) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("GETTING HERE");
            d("bpapi_success_get_time_check");
        }
        if (this.pendingTankReload && c.tankChanged) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("RELOAD TANK ABCDFEGH", new Object[0]);
            System.gc();
            a();
            this.i.b(b());
            this.tankSceneController.uploadTexturesToGpu(this.i.h(), this.i.i());
            c();
            this.pendingTankReload = false;
        }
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

    @Override // com.bionicpanda.aquapets.utilities.ApiResponseCallback
    public void a(int i, String str, JSONObject jSONObject) {
        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("GameCanvasActivity: onNetworkSuccess: %s", str));
        switch (i) {
            case 20000:
                this.application.q = System.currentTimeMillis();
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

    @Override // com.bionicpanda.aquapets.utilities.ApiResponseCallback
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
                c(getResources().getString(R.string.time_inconsistency_detected));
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
            HashMap<String, com.bionicpanda.aquapets.game.FishFoodItem> a2 = this.application.u().getAllFood();
            for (String str2 : c.getFoodLastFed()) {
                com.bionicpanda.aquapets.game.FishFoodItem foodItem = a2.get(str2);
                if (foodItem.coinCost > i2) {
                    i = foodItem.coinCost;
                } else {
                    str2 = str;
                    i = i2;
                }
                str = str2;
                i2 = i;
            }
            if (!com.bionicpanda.aquapets.utilities.StringUtil.a(str)) {
                if (l.nextFloat() < a2.get(str).dailyPearlChance) {
                    c.dailyPearlClaim = true;
                } else {
                    c.dailyPearlClaim = false;
                }
            }
            c.tankChanged = true;
            this.pendingTankReload = true;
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
        c(getResources().getString(R.string.set_wallpaper_message));
        Intent intent = new Intent();
        intent.setAction("android.service.wallpaper.LIVE_WALLPAPER_CHOOSER");
        startActivityForResult(intent.addFlags(65536), 1);
        com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Set Live Wallpaper", (JSONObject) null);
    }

    @Override // com.bionicpanda.aquapets.utilities.GameCanvasListener
    public void a(com.bionicpanda.aquapets.game.RenderHelper gVar, com.bionicpanda.aquapets.game.EntityLayer aiVar) {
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

    @Override // com.bionicpanda.aquapets.utilities.ScreenshotCaptureCallback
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

    @Override // com.bionicpanda.aquapets.utilities.ScreenshotCaptureCallback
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
