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
