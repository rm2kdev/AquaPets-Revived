package com.bionicpanda.aquapets.activity;

import com.bionicpanda.aquapets.utilities.PlatformUtil;

import android.opengl.GLSurfaceView;
import android.service.wallpaper.WallpaperService;
import android.view.SurfaceHolder;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;

/* loaded from: classes.dex */
public class LiveWallpaperEngine extends WallpaperService.Engine {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ LiveWallpaperActivity f250a;
    private com.bionicpanda.aquapets.utilities.GlRenderThread b;
    private GLSurfaceView.EGLConfigChooser c;
    private GLSurfaceView.EGLContextFactory d;
    private GLSurfaceView.EGLWindowSurfaceFactory e;
    private GLSurfaceView.GLWrapper f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryFishRequirement(LiveWallpaperActivity liveWallpaperActivity) {
        super(liveWallpaperActivity);
        this.f250a = liveWallpaperActivity;
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public void onVisibilityChanged(boolean z) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("VISIBILITY CHANGED " + z + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.b.c, new Object[0]);
        if (hasFocus && this.b.c) {
            b();
        } else if (!z) {
            a();
        }
        super.onVisibilityChanged(z);
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public void onCreate(SurfaceHolder surfaceHolder) {
        super.onCreate(surfaceHolder);
        com.bionicpanda.aquapets.utilities.LogUtil.a("GLENGINE. ONCREATE", new Object[0]);
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public void onDestroy() {
        super.onDestroy();
        com.bionicpanda.aquapets.utilities.LogUtil.a("GLENGINE. ONDESTROY", new Object[0]);
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public void onSurfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("onSurfaceChanged()", new Object[0]);
        this.b.a(i2, i3);
        super.onSurfaceChanged(surfaceHolder, i, i2, i3);
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public void onSurfaceCreated(SurfaceHolder surfaceHolder) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("onSurfaceCreated()", new Object[0]);
        this.b.a(surfaceHolder);
        super.onSurfaceCreated(surfaceHolder);
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public void onSurfaceDestroyed(SurfaceHolder surfaceHolder) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("onSurfaceDestroyed()", new Object[0]);
        this.b.a();
        super.onSurfaceDestroyed(surfaceHolder);
    }

    public void a(org.anddev.andengine.f.f.j jVar) {
        c();
        if (this.c == null) {
            this.c = new com.bionicpanda.aquapets.utilities.DefaultEglConfigChooser(true);
        }
        if (this.d == null) {
            this.d = new com.bionicpanda.aquapets.utilities.DefaultEglContextFactory();
        }
        if (this.e == null) {
            this.e = new com.bionicpanda.aquapets.utilities.DefaultEglWindowSurfaceFactory();
        }
        this.b = new com.bionicpanda.aquapets.utilities.GlRenderThread(jVar, this.c, this.d, this.e, this.f);
        this.b.start();
    }

    public void a(GLSurfaceView.EGLConfigChooser eGLConfigChooser) {
        c();
        this.c = eGLConfigChooser;
    }

    public void a(boolean z) {
        a(new com.bionicpanda.aquapets.utilities.DefaultEglConfigChooser(z));
    }

    public void a(int i) {
        this.b.a(i);
    }

    public void a() {
        this.b.b();
    }

    public void b() {
        this.b.c();
    }

    private void c() {
        if (this.b != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }
}
