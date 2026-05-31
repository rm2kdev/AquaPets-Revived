package com.bionicpanda.aquapets.game;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public interface ScreenshotCaptureCallback {
    void onScreenshotCaptured(Bitmap bitmap);

    void onScreenshotFailed(Exception exc);
}
