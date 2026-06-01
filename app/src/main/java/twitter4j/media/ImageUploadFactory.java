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
