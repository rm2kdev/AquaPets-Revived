package com.flurry.android;

import android.content.Context;
import android.os.Looper;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
final class ce {
    private static volatile String ei = null;
    private static volatile String ej = "http://data.flurry.com/aap.do";
    private static volatile String ek = "https://data.flurry.com/aap.do";
    private static boolean el = false;
    FlurryDataSenderIndex em;
    private String en;
    private String eo;
    Set<String> ep = new HashSet();
    private Context mContext;

    ce(Context context, String str, String str2) {
        this.mContext = null;
        this.em = null;
        this.en = null;
        this.eo = null;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            cy.d("FlurryDataSender", "FlurryDataSender constructor running on the MAIN thread!");
        }
        this.mContext = context;
        this.en = str;
        this.eo = str2;
        this.em = new FlurryDataSenderIndex(context, au());
        av();
    }

    final void onNetworkStateChanged(boolean z) {
        if (z) {
            av();
        }
    }

    static void setReportUrl(String str) {
        if (str != null) {
            str.endsWith(".do");
        }
        ei = str;
    }

    static void setUseHttps(boolean z) {
        el = z;
    }

    static boolean getUseHttps() {
        return el;
    }

    final String au() {
        return "Data_" + this.en + "_" + this.eo;
    }

    public final void a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            cy.d("FlurryDataSender", "Report that has to be sent is EMPTY or NULL");
            return;
        }
        String au = au();
        if (au != null) {
            FlurryDataSenderBlockInfo flurryDataSenderBlockInfo = new FlurryDataSenderBlockInfo(this.mContext);
            flurryDataSenderBlockInfo.setData(bArr);
            flurryDataSenderBlockInfo.getIdentifier();
            this.em.addBlockInfo(flurryDataSenderBlockInfo, au);
        }
        av();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void av() {
        if (FlurryAgent.an != null && !FlurryAgent.an.getNetworkStatus()) {
            cy.g("FlurryDataSender", "Reports were not sent! No Internet connection!");
            return;
        }
        String au = au();
        List<String> notSentBlocksForDataKey = this.em.getNotSentBlocksForDataKey(au);
        if (notSentBlocksForDataKey != null && !notSentBlocksForDataKey.isEmpty()) {
            cy.e("FlurryDataSender", "Number of not sent blocks = " + notSentBlocksForDataKey.size());
            for (int i = 0; i < notSentBlocksForDataKey.size(); i++) {
                String str = notSentBlocksForDataKey.get(i);
                if (!this.ep.contains(str)) {
                    if (this.ep.size() <= 8) {
                        byte[] data = new FlurryDataSenderBlockInfo(this.mContext, str).getData();
                        if (data == null || data.length == 0) {
                            cy.d("FlurryDataSender", "Internal ERROR! Report is empty!");
                            this.em.removeBlockInfoWithIdentifier(str, au);
                        } else {
                            this.ep.add(str);
                            String str2 = ei != null ? ei : el ? ek : ej;
                            cy.e("FlurryDataSender", "FlurryDataSender: start upload data with id = " + str + " to " + str2);
                            HashMap hashMap = new HashMap();
                            hashMap.put("del", new cu(this));
                            hashMap.put(FlurryFullscreenTakeoverActivity.EXTRA_KEY_URL, str2);
                            hashMap.put(com.bionicpanda.aquapets.servercommunication.i.JSON_DATA_TAG, data);
                            hashMap.put("id", str);
                            new FlurryDataSenderAsyncOperation().execute(hashMap);
                        }
                    } else {
                        return;
                    }
                }
            }
        }
    }
}
