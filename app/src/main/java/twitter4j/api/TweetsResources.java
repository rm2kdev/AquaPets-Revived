package twitter4j.api;

import twitter4j.OEmbed;
import twitter4j.OEmbedRequest;
import twitter4j.ResponseList;
import twitter4j.Status;
import twitter4j.StatusUpdate;

/* loaded from: classes.dex */
public interface TweetsResources {
    Status destroyStatus(long j);

    OEmbed getOEmbed(OEmbedRequest oEmbedRequest);

    ResponseList<Status> getRetweets(long j);

    Status retweetStatus(long j);

    Status showStatus(long j);

    Status updateStatus(String str);

    Status updateStatus(StatusUpdate statusUpdate);
}
