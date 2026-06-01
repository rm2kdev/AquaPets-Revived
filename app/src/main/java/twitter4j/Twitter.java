package twitter4j;

import twitter4j.auth.AccessToken;

public interface Twitter {
    void setOAuthAccessToken(AccessToken token);

    void setOAuthConsumer(String key, String secret);

    void getAccountSettings() throws TwitterException;

    Status updateStatus(String status) throws TwitterException;
}
