#!/usr/bin/env python3
"""Chunk 3: screenshot capture types h/i + RenderHelper fix."""
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
GAME = ROOT / "app/src/main/java/com/bionicpanda/aquapets/game"

FILES = {
    "GlScreenshotCapture.java": '''package com.bionicpanda.aquapets.game;

import android.graphics.Bitmap;
import java.nio.IntBuffer;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class GlScreenshotCapture extends org.anddev.andengine.d.a {

    /* renamed from: a, reason: collision with root package name */
    private int readX;
    private int readY;
    private int readWidth;
    private int readHeight;
    private boolean capturePending = false;
    private ScreenshotCaptureCallback callback;

    @Override // org.anddev.andengine.d.a
    public void a_(GL10 gl10, org.anddev.andengine.c.a.a aVar) {
        if (this.capturePending) {
            try {
                this.callback.onScreenshotCaptured(readPixels(this.readX, this.readY, this.readWidth, this.readHeight, gl10));
            } catch (Exception e) {
                this.callback.onScreenshotFailed(e);
            }
            this.capturePending = false;
        }
    }

    @Override // org.anddev.andengine.d.a
    protected void a(float f) {
    }

    public void scheduleCapture(int readX, int readY, int readWidth, int readHeight, ScreenshotCaptureCallback callback) {
        this.readX = readX;
        this.readY = readY;
        this.readWidth = readWidth;
        this.readHeight = readHeight;
        this.callback = callback;
        this.capturePending = true;
    }

    private static Bitmap readPixels(int readX, int readY, int readWidth, int readHeight, GL10 gl10) {
        int[] iArr = new int[(readY + readHeight) * readWidth];
        IntBuffer wrap = IntBuffer.wrap(iArr);
        wrap.position(0);
        gl10.glReadPixels(readX, 0, readWidth, readY + readHeight, 6408, 5121, wrap);
        int[] iArr2 = new int[readWidth * readHeight];
        for (int row = 0; row < readHeight; row++) {
            for (int col = 0; col < readWidth; col++) {
                int i7 = iArr[((readY + row) * readWidth) + col];
                iArr2[(((readHeight - row) - 1) * readWidth) + col] = (i7 & (-16711936)) | ((i7 & 255) << 16) | ((16711680 & i7) >> 16);
            }
        }
        try {
            return Bitmap.createBitmap(iArr2, readWidth, readHeight, Bitmap.Config.ARGB_8888);
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.b(e);
            return null;
        } catch (OutOfMemoryError e2) {
            return Bitmap.createBitmap(iArr2, readWidth, readHeight, Bitmap.Config.RGB_565);
        }
    }
}
''',
    "ScreenshotCaptureCallback.java": '''package com.bionicpanda.aquapets.game;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public interface ScreenshotCaptureCallback {
    void onScreenshotCaptured(Bitmap bitmap);

    void onScreenshotFailed(Exception exc);
}
''',
    "RenderHelper.java": '''package com.bionicpanda.aquapets.game;

import android.graphics.Bitmap;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class RenderHelper extends org.anddev.andengine.d.a implements ScreenshotCaptureCallback {

    /* renamed from: a, reason: collision with root package name */
    private final GlScreenshotCapture screenshotCapture = new GlScreenshotCapture();
    private com.bionicpanda.aquapets.utilities.g callback;

    public void a(com.bionicpanda.aquapets.utilities.g callback) {
        this.callback = callback;
    }

    @Override // org.anddev.andengine.d.a
    protected void a_(GL10 gl10, org.anddev.andengine.c.a.a aVar) {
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
''',
}


def main():
    for name, content in FILES.items():
        (GAME / name).write_text(content, encoding="utf-8", newline="\n")
    for old in ("h.java", "i.java"):
        path = GAME / old
        if path.exists():
            path.unlink()
    print("chunk3 done")


if __name__ == "__main__":
    main()
