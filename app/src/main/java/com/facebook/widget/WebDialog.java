package com.facebook.widget;

import android.app.Activity;
import android.os.Bundle;
import com.facebook.FacebookException;
import com.facebook.Session;

/** No-op feed dialog stub. */
public class WebDialog {
    public interface OnCompleteListener {
        void onComplete(Bundle values, FacebookException error);
    }

    public static class FeedDialogBuilder {
        public FeedDialogBuilder(Activity activity, Session session, Bundle parameters) {}

        public FeedDialogBuilder setOnCompleteListener(OnCompleteListener listener) {
            return this;
        }

        public WebDialog build() {
            return new WebDialog();
        }
    }

    public void show() {}
}
