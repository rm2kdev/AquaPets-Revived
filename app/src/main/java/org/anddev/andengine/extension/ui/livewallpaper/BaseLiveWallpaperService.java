package org.anddev.andengine.extension.ui.livewallpaper;

import android.os.Bundle;
import android.os.SystemClock;
import android.service.wallpaper.WallpaperService;
import android.view.MotionEvent;
import net.rbgrn.opengl.GLWallpaperService;
import org.anddev.andengine.f.f.g;
import org.anddev.andengine.f.f.j;

/* loaded from: classes.dex */
public abstract class BaseLiveWallpaperService extends GLWallpaperService implements org.anddev.andengine.ui.a {

    /* renamed from: a, reason: collision with root package name */
    protected org.anddev.andengine.c.a f615a;

    @Override // net.rbgrn.opengl.GLWallpaperService, android.service.wallpaper.WallpaperService, android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f615a = b_();
        a(this.f615a.c());
        a();
        this.f615a.b(b());
        c();
        this.f615a.a();
    }

    public org.anddev.andengine.c.a i() {
        return this.f615a;
    }

    protected void f() {
        this.f615a.b();
    }

    protected void e() {
        this.f615a.a();
    }

    @Override // net.rbgrn.opengl.GLWallpaperService, android.service.wallpaper.WallpaperService
    public WallpaperService.Engine onCreateEngine() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(int i, int i2) {
        this.f615a.onTouch(null, MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, i, i2, 0));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(int i, int i2) {
    }

    protected void a(org.anddev.andengine.c.c_.a aVar) {
    }

    protected class a extends GLWallpaperService.i {
        private g c;

        public a() {
            super();
            a(false);
            this.c = new j(BaseLiveWallpaperService.this.f615a);
            a(this.c);
            a(1);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public Bundle onCommand(String str, int i, int i2, int i3, Bundle bundle, boolean z) {
            if (str.equals("android.wallpaper.tap")) {
                BaseLiveWallpaperService.this.a(i, i2);
            } else if (str.equals("android.home.drop")) {
                BaseLiveWallpaperService.this.b(i, i2);
            }
            return super.onCommand(str, i, i2, i3, bundle, z);
        }

        @Override // net.rbgrn.opengl.GLWallpaperService.i
        public void b() {
            super.b();
            BaseLiveWallpaperService.this.i().k();
            BaseLiveWallpaperService.this.e();
        }

        @Override // net.rbgrn.opengl.GLWallpaperService.i
        public void a() {
            super.a();
            BaseLiveWallpaperService.this.i().l();
            BaseLiveWallpaperService.this.f();
        }

        @Override // net.rbgrn.opengl.GLWallpaperService.i, android.service.wallpaper.WallpaperService.Engine
        public void onDestroy() {
            super.onDestroy();
            this.c = null;
        }
    }
}
