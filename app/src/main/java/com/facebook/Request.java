package com.facebook;

import android.graphics.Bitmap;
import android.os.Bundle;
import java.util.List;

/** No-op Graph API request stub. */
public class Request {
    public Request() {}

    public interface Callback {
        void onCompleted(Response response);
    }

    public interface GraphUserCallback {
        void onCompleted(com.facebook.model.GraphUser user, Response response);
    }

    public interface GraphUserListCallback {
        void onCompleted(List<com.facebook.model.GraphUser> users, Response response);
    }

    public static Request newMeRequest(Session session, GraphUserCallback callback) {
        return new Request();
    }

    public static Request newMyFriendsRequest(Session session, GraphUserListCallback callback) {
        return new Request();
    }

    public static Request newUploadPhotoRequest(Session session, Bitmap image, Callback callback) {
        return new Request();
    }

    public Request(Session session, String graphPath, Bundle params, HttpMethod method, Callback callback) {}

    public Response executeAndWait() {
        return new Response();
    }

    public void executeAsync() {}
}
