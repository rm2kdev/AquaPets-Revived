package com.bionicpanda.aquapets.game;

import android.graphics.Bitmap;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class RenderHelper extends org.anddev.andengine.d.a implements ScreenshotCaptureCallback {

    /* renamed from: a, reason: collision with root package name */
    private final GlScreenshotCapture screenshotCapture = new GlScreenshotCapture();
    private com.bionicpanda.aquapets.utilities.ScreenshotCaptureCallback callback;

    public void a(com.bionicpanda.aquapets.utilities.ScreenshotCaptureCallback callback) {
        this.callback = callback;
    }

    @Override // org.anddev.andengine.d.a
    protected void a_(GL10 gl10, org.anddev.andengine.c.a.PlayerAchievementDefinition playerAchievementDefinitionVar) {
        this.screenshotCapture.a_(gl10, aVar);
    }

    @Override // org.anddev.andengine.d.a
    protected void a(float f) {
    }

    @Override // com.bionicpanda.aquapets.game.ScreenshotCaptureCallback
    public void onScreenshotCaptured(Bitmap bitmap) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("Screengrab success!", new Object[0]);
        this.callback.a(bitmap);
    }

    @Override // com.bionicpanda.aquapets.game.ScreenshotCaptureCallback
    public void onScreenshotFailed(Exception exc) {
        this.callback.a(exc);
    }

    public void a(int width, int height) {
        a(0, 0, width, height);
    }

    public void a(int x, int y, int width, int height) {
        this.screenshotCapture.scheduleCapture(x, y, width, height, this);
    }
}
