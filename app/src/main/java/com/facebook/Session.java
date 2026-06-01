package com.facebook;

import android.app.Activity;
import android.content.Intent;
import java.util.List;

/** No-op Facebook session stub. */
public class Session {
    public interface StatusCallback {
        void call(Session session, SessionState state, Exception exception);
    }

    public static class OpenRequest {
        private final Activity activity;
        private StatusCallback callback;
        private List<String> permissions;

        public OpenRequest(Activity activity) {
            this.activity = activity;
        }

        public OpenRequest setCallback(StatusCallback callback) {
            this.callback = callback;
            return this;
        }

        public OpenRequest setPermissions(List<String> permissions) {
            this.permissions = permissions;
            return this;
        }

        public void open() {}
    }

    public static Session getActiveSession() {
        return Holder.INSTANCE;
    }

    public static void setActiveSession(Session session) {}

    public static void openActiveSession(Activity activity, boolean allowUi, StatusCallback callback) {}

    public boolean isOpened() {
        return false;
    }

    public boolean isClosed() {
        return true;
    }

    public SessionState getState() {
        return SessionState.CLOSED;
    }

    public void openForPublish(OpenRequest request) {}

    public void onActivityResult(Activity activity, int requestCode, int resultCode, Intent data) {}

    private static final class Holder {
        static final Session INSTANCE = new Session();
    }
}
