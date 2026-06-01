#!/usr/bin/env python3
"""Chunk 18: prune dead SDK sources, write minimal compile stubs, wire no-op helpers."""
from __future__ import annotations

import os
import shutil
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA = ROOT / "app" / "src" / "main" / "java"

KEEP = {
    # flurry compile-only constants (already stubs)
    "com/flurry/android/FlurryAgent.java",
    "com/flurry/android/Constants.java",
    "com/flurry/org/apache/avro/file/DataFileConstants.java",
    "com/flurry/org/apache/http/entity/mime/MIME.java",
    "com/flurry/org/codehaus/jackson/util/MinimalPrettyPrinter.java",
    "com/flurry/org/codehaus/jackson/util/BufferRecycler.java",
    # tapjoy
    "com/tapjoy/TapjoyConstants.java",
    # tinidream
    "com/tinidream/ngage/nGageListener.java",
    # facebook R + minimal stubs written below
    "com/facebook/android/R.java",
}

PRUNE_PREFIXES = [
    "com/facebook/",
    "com/tapjoy/",
    "com/tinidream/",
    "com/b/a/a/",
    "twitter4j/",
]

STUBS: dict[str, str] = {}


def _add(path: str, content: str) -> None:
    STUBS[path] = content.strip() + "\n"


_add(
    "com/bionicpanda/aquapets/stubs/SocialUnavailableHelper.java",
    r"""
package com.bionicpanda.aquapets.stubs;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
/** User-facing messaging when cloud / social SDKs are disabled in this build. */
public final class SocialUnavailableHelper {
    public static final boolean CLOUD_API_ENABLED = false;
    public static final boolean SOCIAL_SDK_ENABLED = false;

    private static final String SOCIAL_MESSAGE =
            "Social / cloud save unavailable in this build.";
    private static final String CLOUD_MESSAGE =
            "Cloud save and account linking are unavailable in this build. Progress is stored locally on your device.";

    private SocialUnavailableHelper() {}

    public static void showSocialUnavailable(Context context) {
        toast(context, SOCIAL_MESSAGE);
    }

    public static void showCloudSaveUnavailable(Context context) {
        toast(context, CLOUD_MESSAGE);
    }

    public static void showSocialUnavailable(Activity activity) {
        if (activity != null) {
            showSocialUnavailable((Context) activity);
        }
    }

    public static void showCloudSaveUnavailable(Activity activity) {
        if (activity != null) {
            showCloudSaveUnavailable((Context) activity);
        }
    }

    private static void toast(Context context, String message) {
        if (context == null) {
            return;
        }
        Toast.makeText(context.getApplicationContext(), message, Toast.LENGTH_LONG).show();
    }
}
""",
)

_add(
    "com/tapjoy/TapjoyConnect.java",
    r"""
package com.tapjoy;

import android.content.Context;

/** No-op Tapjoy stub for offline revived build. */
public final class TapjoyConnect {
    private static TapjoyConnect instance;

    private TapjoyConnect() {}

    public static void requestTapjoyConnect(Context context, String appId, String secretKey) {
        if (instance == null) {
            instance = new TapjoyConnect();
        }
    }

    public static TapjoyConnect getTapjoyConnectInstance() {
        return instance;
    }

    public void setUserID(String userId) {}

    public void actionComplete(String actionId) {}

    public void showOffers() {}
}
""",
)

_add(
    "com/tinidream/ngage/nGage.java",
    r"""
package com.tinidream.ngage;

import android.app.Activity;

/** No-op nGage engagement; rewards always 0. */
public class nGage {
    private static nGage instance;
    private nGageListener listener;

    public static nGage getInstance() {
        if (instance == null) {
            instance = new nGage();
        }
        return instance;
    }

    public void setTrackerListener(nGageListener listener) {
        this.listener = listener;
    }

    public void setRewardListener(nGageListener listener) {
        this.listener = listener;
    }

    public void showDebugLog(boolean enabled) {}

    public void onCreate(Activity activity) {}

    public void onCreate(Activity activity, String apiKey) {}

    public void completeAction(String action) {}

    public void completeAction(String action, long delayMs) {}

    public void getPendingRewards() {
        deliverReward(0);
    }

    public void getPendingRewards(int attempts, int delayMs) {
        deliverReward(0);
    }

    public void showAchievements() {}

    public void onDestroy() {}

    private void deliverReward(int reward) {
        if (listener != null) {
            listener.nGageReward(reward);
        }
    }
}
""",
)

_add(
    "com/tinidream/statstracker/StatsTracker.java",
    r"""
package com.tinidream.statstracker;

import android.app.Activity;

/** No-op stats tracker stub. */
public class StatsTracker {
    public StatsTracker(Activity activity, boolean debug) {}

    public void createUserWithOpenUDID(String openUdid, String deviceId) {}

    public void loginUserWithOpenUDID(String openUdid, String deviceId) {}

    public void purchasInAppWithOpenUDID(String openUdid, String deviceId, String sku) {}
}
""",
)

_add(
    "com/facebook/widget/PlacePickerFragment.java",
    r"""
package com.facebook.widget;

/** Constant holder stub (aquapets uses DEFAULT_RADIUS_IN_METERS as int literal). */
public class PlacePickerFragment {
    public static final int DEFAULT_RADIUS_IN_METERS = 1000;
}
""",
)

_add(
    "com/facebook/internal/ServerProtocol.java",
    r"""
package com.facebook.internal;

public final class ServerProtocol {
    public static final String DIALOG_PARAM_TYPE = "type";
    private ServerProtocol() {}
}
""",
)

_add(
    "com/facebook/HttpMethod.java",
    r"""
package com.facebook;

public enum HttpMethod {
    GET, POST, DELETE
}
""",
)

_add(
    "com/facebook/FacebookException.java",
    r"""
package com.facebook;

public class FacebookException extends Exception {
    public FacebookException() {}
    public FacebookException(String message) {
        super(message);
    }
}
""",
)

_add(
    "com/facebook/SessionState.java",
    r"""
package com.facebook;

public enum SessionState {
    CREATED, OPENING, OPENED, CLOSED
}
""",
)

_add(
    "com/facebook/Session.java",
    r"""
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
""",
)

_add(
    "com/facebook/widget/ProfilePictureView.java",
    r"""
package com.facebook.widget;

public class ProfilePictureView {
    public static final int LARGE = -4;
    public static final int NORMAL = -3;
}
""",
)

_add(
    "com/facebook/Request.java",
    r"""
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
""",
)

_add(
    "com/facebook/Response.java",
    r"""
package com.facebook;

import com.facebook.model.GraphObject;

/** Empty Graph API response stub. */
public class Response {
    public GraphObject getGraphObject() {
        return new GraphObject();
    }
}
""",
)

_add(
    "com/facebook/model/GraphObject.java",
    r"""
package com.facebook.model;

import org.json.JSONObject;

public class GraphObject {
    public JSONObject getInnerJSONObject() {
        return new JSONObject();
    }
}
""",
)

_add(
    "com/facebook/model/GraphUser.java",
    r"""
package com.facebook.model;

public class GraphUser extends GraphObject {}
""",
)

_add(
    "com/facebook/widget/WebDialog.java",
    r"""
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
""",
)

_add(
    "com/facebook/android/FacebookError.java",
    r"""
package com.facebook.android;

public class FacebookError extends Exception {
    public FacebookError() {}
    public FacebookError(String message) {
        super(message);
    }
}
""",
)

_add(
    "com/facebook/android/Util.java",
    r"""
package com.facebook.android;

import org.json.JSONException;
import org.json.JSONObject;

public final class Util {
    private Util() {}

    public static JSONObject parseJson(String raw) throws FacebookError {
        try {
            return new JSONObject(raw == null ? "{}" : raw);
        } catch (JSONException e) {
            throw new FacebookError(e.getMessage());
        }
    }
}
""",
)

_add(
    "twitter4j/TwitterException.java",
    r"""
package twitter4j;

public class TwitterException extends Exception {
    public TwitterException() {}
    public TwitterException(String msg) {
        super(msg);
    }
}
""",
)

_add(
    "twitter4j/Twitter.java",
    r"""
package twitter4j;

import twitter4j.auth.AccessToken;

public interface Twitter {
    void setOAuthAccessToken(AccessToken token);

    void setOAuthConsumer(String key, String secret);

    void getAccountSettings() throws TwitterException;

    Status updateStatus(String status) throws TwitterException;
}
""",
)

_add(
    "twitter4j/Status.java",
    r"""
package twitter4j;

public interface Status {
    long getId();
}
""",
)

_add(
    "twitter4j/TwitterFactory.java",
    r"""
package twitter4j;

import twitter4j.auth.AccessToken;
import twitter4j.conf.Configuration;

public class TwitterFactory {
    public TwitterFactory() {}

    public TwitterFactory(Configuration configuration) {}

    public Twitter getInstance() {
        return new StubTwitter();
    }

    private static final class StubTwitter implements Twitter {
        @Override
        public void setOAuthAccessToken(AccessToken token) {}

        @Override
        public void setOAuthConsumer(String key, String secret) {}

        @Override
        public void getAccountSettings() {}

        @Override
        public Status updateStatus(String status) {
            return new StubStatus();
        }
    }

    private static final class StubStatus implements Status {
        @Override
        public long getId() {
            return 0L;
        }
    }
}
""",
)

_add(
    "twitter4j/auth/AccessToken.java",
    r"""
package twitter4j.auth;

public class AccessToken {
    private final String token;
    private final String tokenSecret;

    public AccessToken(String token, String tokenSecret) {
        this.token = token;
        this.tokenSecret = tokenSecret;
    }

    public String getToken() {
        return token;
    }

    public String getTokenSecret() {
        return tokenSecret;
    }
}
""",
)

_add(
    "twitter4j/conf/Configuration.java",
    r"""
package twitter4j.conf;

public interface Configuration {}
""",
)

_add(
    "twitter4j/conf/ConfigurationBuilder.java",
    r"""
package twitter4j.conf;

public class ConfigurationBuilder {
    public ConfigurationBuilder setOAuthConsumerKey(String key) {
        return this;
    }

    public ConfigurationBuilder setOAuthConsumerSecret(String secret) {
        return this;
    }

    public ConfigurationBuilder setOAuthAccessToken(String token) {
        return this;
    }

    public ConfigurationBuilder setOAuthAccessTokenSecret(String secret) {
        return this;
    }

    public ConfigurationBuilder setMediaProvider(String provider) {
        return this;
    }

    public ConfigurationBuilder setMediaProviderAPIKey(String key) {
        return this;
    }

    public Configuration build() {
        return new StubConfiguration();
    }

    private static final class StubConfiguration implements Configuration {}
}
""",
)

_add(
    "twitter4j/conf/PropertyConfiguration.java",
    r"""
package twitter4j.conf;

/** JSON field name stub (TankWallCommentStore). */
public final class PropertyConfiguration {
    public static final String USER = "user";
    public static final String DEBUG = "twitter4j.debug";
    private PropertyConfiguration() {}
}
""",
)

_add(
    "twitter4j/media/MediaProvider.java",
    r"""
package twitter4j.media;

public enum MediaProvider {
    TWITTER,
    TWITPIC
}
""",
)

_add(
    "twitter4j/media/ImageUpload.java",
    r"""
package twitter4j.media;

import java.io.File;
import java.io.InputStream;
import twitter4j.Status;
import twitter4j.TwitterException;

public interface ImageUpload {
    Status upload(File image, String message) throws TwitterException;

    Status upload(String fileName, InputStream image, String message) throws TwitterException;
}
""",
)

_add(
    "twitter4j/media/ImageUploadFactory.java",
    r"""
package twitter4j.media;

import java.io.File;
import java.io.InputStream;
import twitter4j.Status;
import twitter4j.conf.Configuration;

public class ImageUploadFactory {
    public ImageUploadFactory(Configuration configuration) {}

    public ImageUpload getInstance(MediaProvider provider) {
        return new StubImageUpload();
    }

    private static final class StubImageUpload implements ImageUpload {
        @Override
        public Status upload(File image, String message) {
            return new StubStatus();
        }

        @Override
        public Status upload(String fileName, InputStream image, String message) {
            return new StubStatus();
        }
    }

    private static final class StubStatus implements Status {
        @Override
        public long getId() {
            return 0L;
        }
    }
}
""",
)

_add(
    "twitter4j/internal/http/HttpResponseCode.java",
    r"""
package twitter4j.internal.http;

public final class HttpResponseCode {
    public static final int OK = 200;
    public static final int UNAUTHORIZED = 401;
    private HttpResponseCode() {}
}
""",
)


def prune_tree(prefix: str) -> int:
    removed = 0
    base = JAVA / prefix.replace("/", os.sep)
    if not base.exists():
        return 0
    for path in sorted(base.rglob("*"), reverse=True):
        rel = path.relative_to(JAVA).as_posix()
        if path.is_file() and rel not in KEEP and rel not in STUBS:
            path.unlink()
            removed += 1
        elif path.is_dir() and not any(path.iterdir()):
            path.rmdir()
    return removed


def main() -> None:
    removed = 0
    for prefix in PRUNE_PREFIXES:
        removed += prune_tree(prefix)

    for rel, content in STUBS.items():
        out = JAVA / rel
        out.parent.mkdir(parents=True, exist_ok=True)
        out.write_text(content, encoding="utf-8", newline="\n")

    print(f"Pruned {removed} SDK source files")
    print(f"Wrote {len(STUBS)} stub/helper files")


if __name__ == "__main__":
    main()
