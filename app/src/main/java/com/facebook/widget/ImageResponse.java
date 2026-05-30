package com.facebook.widget;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
class ImageResponse {
    private Bitmap bitmap;
    private Exception error;
    private boolean isCachedRedirect;
    private ImageRequest request;

    ImageResponse(ImageRequest imageRequest, Exception exc, boolean z, Bitmap bitmap) {
        this.request = imageRequest;
        this.error = exc;
        this.bitmap = bitmap;
        this.isCachedRedirect = z;
    }

    ImageRequest getRequest() {
        return this.request;
    }

    Exception getError() {
        return this.error;
    }

    Bitmap getBitmap() {
        return this.bitmap;
    }

    boolean isCachedRedirect() {
        return this.isCachedRedirect;
    }
}
