package twitter4j.media;

import com.bionicpanda.aquapets.game.PlayerData;
import java.io.File;
import java.io.InputStream;
import twitter4j.StatusUpdate;
import twitter4j.Twitter;
import twitter4j.TwitterFactory;
import twitter4j.auth.OAuthAuthorization;
import twitter4j.conf.Configuration;

/* loaded from: classes.dex */
class TwitterUpload implements ImageUpload {
    private Twitter twitter;

    public TwitterUpload(Configuration configuration, OAuthAuthorization oAuthAuthorization) {
        this.twitter = new TwitterFactory(configuration).getInstance(oAuthAuthorization);
    }

    @Override // twitter4j.media.ImageUpload
    public String upload(File file, String str) {
        return this.twitter.updateStatus(new StatusUpdate(str).media(file)).getText();
    }

    @Override // twitter4j.media.ImageUpload
    public String upload(File file) {
        return this.twitter.updateStatus(new StatusUpdate(PlayerData.csf).media(file)).getText();
    }

    @Override // twitter4j.media.ImageUpload
    public String upload(String str, InputStream inputStream) {
        return this.twitter.updateStatus(new StatusUpdate(PlayerData.csf).media(str, inputStream)).getText();
    }

    @Override // twitter4j.media.ImageUpload
    public String upload(String str, InputStream inputStream, String str2) {
        return this.twitter.updateStatus(new StatusUpdate(str2).media(str, inputStream)).getText();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TwitterUpload twitterUpload = (TwitterUpload) obj;
        if (this.twitter != null) {
            if (this.twitter.equals(twitterUpload.twitter)) {
                return true;
            }
        } else if (twitterUpload.twitter == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (this.twitter != null) {
            return this.twitter.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "TwitterUpload{twitter=" + this.twitter + '}';
    }
}
