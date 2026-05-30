package twitter4j.media;

import twitter4j.TwitterException;
import twitter4j.auth.OAuthAuthorization;
import twitter4j.conf.Configuration;
import twitter4j.internal.http.HttpParameter;

/* loaded from: classes.dex */
class TwippleUpload extends AbstractImageUploadImpl {
    public TwippleUpload(Configuration configuration, OAuthAuthorization oAuthAuthorization) {
        super(configuration, oAuthAuthorization);
    }

    @Override // twitter4j.media.AbstractImageUploadImpl
    protected String postUpload() {
        if (this.httpResponse.getStatusCode() != 200) {
            throw new TwitterException("Twipple image upload returned invalid status code", this.httpResponse);
        }
        String asString = this.httpResponse.asString();
        if (asString.contains("<rsp stat=\"fail\">")) {
            throw new TwitterException("Twipple image upload failed with this error message: " + asString.substring(asString.indexOf("msg") + 5, asString.lastIndexOf("\"")), this.httpResponse);
        }
        if (asString.contains("<rsp stat=\"ok\">")) {
            return asString.substring(asString.indexOf("<mediaurl>") + "<mediaurl>".length(), asString.indexOf("</mediaurl>"));
        }
        throw new TwitterException("Unknown Twipple response", this.httpResponse);
    }

    @Override // twitter4j.media.AbstractImageUploadImpl
    protected void preUpload() {
        this.uploadUrl = "http://p.twipple.jp/api/upload";
        this.postParameter = new HttpParameter[]{new HttpParameter("verify_url", generateVerifyCredentialsAuthorizationURL(AbstractImageUploadImpl.TWITTER_VERIFY_CREDENTIALS_JSON_V1_1)), this.image};
    }
}
