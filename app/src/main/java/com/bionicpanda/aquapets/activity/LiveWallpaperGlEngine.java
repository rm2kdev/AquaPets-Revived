package com.bionicpanda.aquapets.activity;

import android.os.Bundle;

/* loaded from: classes.dex */
public class LiveWallpaperGlEngine extends LiveWallpaperEngine {
    final /* synthetic */ LiveWallpaperActivity b;
    private org.anddev.andengine.f.f.j c;
    private com.bionicpanda.aquapets.utilities.FoodDropListener d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveWallpaperGlEngine(LiveWallpaperActivity liveWallpaperActivity, com.bionicpanda.aquapets.utilities.FoodDropListener foodItem) {
        super(liveWallpaperActivity);
        org.anddev.andengine.c.a aVar;
        this.b = liveWallpaperActivity;
        this.d = null;
        a(false);
        aVar = liveWallpaperActivity.f615a;
        this.c = new org.anddev.andengine.f.f.j(aVar);
        a(this.c);
        a(1);
        this.d = foodItem;
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public Bundle onCommand(String str, int i, int i2, int i3, Bundle bundle, boolean z) {
        if (str.equals("android.wallpaper.tap")) {
            this.b.a(i, i2);
        } else if (str.equals("android.home.drop")) {
            this.b.b(i, i2);
        }
        return super.onCommand(str, i, i2, i3, bundle, z);
    }

    @Override // com.bionicpanda.aquapets.activity.LiveWallpaperEngine
    public void b() {
        super.b();
        this.b.i().k();
        this.b.e();
        com.bionicpanda.aquapets.utilities.LogUtil.a("LIVE WALLPAPER RESUME", new Object[0]);
    }

    @Override // com.bionicpanda.aquapets.activity.LiveWallpaperEngine
    public void a() {
        super.a();
        this.b.i().l();
        this.b.f();
        com.bionicpanda.aquapets.utilities.LogUtil.a("LIVE WALLPAPER PAUSE", new Object[0]);
    }

    @Override // com.bionicpanda.aquapets.activity.LiveWallpaperEngine, android.service.wallpaper.WallpaperService.Engine
    public void onDestroy() {
        super.onDestroy();
        if (this.c != null) {
        }
        this.c = null;
        com.bionicpanda.aquapets.utilities.LogUtil.a("LIVE WALLPAPER DESTROY", new Object[0]);
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public void onOffsetsChanged(float f, float f2, float f3, float f4, int i, int i2) {
        super.onOffsetsChanged(f, f2, f3, f4, i, i2);
        if (this.d != null) {
            this.d.a(f, f2, f3, f4, i, i2);
        }
    }
}
