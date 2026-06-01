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
