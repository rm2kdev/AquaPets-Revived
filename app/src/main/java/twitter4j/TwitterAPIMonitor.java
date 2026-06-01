package twitter4j;

import twitter4j.internal.http.HttpResponse;

/** Compile stub — bundled monitor excluded from build. */
public final class TwitterAPIMonitor {
    private static final TwitterAPIMonitor INSTANCE = new TwitterAPIMonitor();

    private TwitterAPIMonitor() {
    }

    public static TwitterAPIMonitor getInstance() {
        return INSTANCE;
    }

    public void methodCalled(String str, long j, boolean z) {
    }

    public void methodCalled(String str, long j, HttpResponse httpResponse) {
    }
}
