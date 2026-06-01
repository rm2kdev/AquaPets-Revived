package twitter4j.media;

import java.io.File;
import java.io.InputStream;
import twitter4j.Status;
import twitter4j.TwitterException;

public interface ImageUpload {
    Status upload(File image, String message) throws TwitterException;

    Status upload(String fileName, InputStream image, String message) throws TwitterException;
}
