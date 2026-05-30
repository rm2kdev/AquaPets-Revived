package com.flurry.android.caching;

import android.util.Log;
import java.util.LinkedList;

/* loaded from: classes.dex */
final class n {
    private LinkedList<ObjectOperationData> iA = new LinkedList<>();

    n() {
    }

    public final void j(ObjectOperationData objectOperationData) {
        this.iA.add(objectOperationData);
    }

    public final ObjectOperationData bE() {
        if (this.iA.size() > 0) {
            return this.iA.getFirst();
        }
        Log.e("AppCloudOperationsManager", "NO SUCH OPERATION");
        return null;
    }

    public final ObjectOperationData bF() {
        return this.iA.removeFirst();
    }
}
