package com.amazon.inapp.purchasing;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import com.amazon.inapp.purchasing.ContentDownloadResponse;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class SandboxRequestHandler implements RequestHandler {
    static final /* synthetic */ boolean $assertionsDisabled;
    private static final String CONTENT_DOWNLOAD_RESPONSES = "contentDownloadResponses";
    private static final String JSON_FILE_LOCATION;
    private static final String REQUEST_STATUS = "requestStatus";
    private static final String TAG = "SandboxRequestHandler";
    private static volatile Handler mainLooperHandler;

    static {
        $assertionsDisabled = !SandboxRequestHandler.class.desiredAssertionStatus() ? true : $assertionsDisabled;
        JSON_FILE_LOCATION = Environment.getExternalStorageDirectory() + "/InAppSDK-SandboxData.json";
    }

    SandboxRequestHandler() {
    }

    private List<ContentDownloadResponse> getContentDownloadResponsesFromJson(String str, String str2) {
        JSONObject jSONObject = getJsonData().getJSONObject(CONTENT_DOWNLOAD_RESPONSES);
        if (!$assertionsDisabled && jSONObject == null) {
            throw new AssertionError();
        }
        ArrayList arrayList = new ArrayList();
        if (jSONObject.has(str)) {
            ContentDownloadResponse.ContentDownloadRequestStatus valueOf = ContentDownloadResponse.ContentDownloadRequestStatus.valueOf(jSONObject.getJSONObject(str).getString(REQUEST_STATUS));
            if (ContentDownloadResponse.ContentDownloadRequestStatus.IN_PROGRESS == valueOf) {
                throw new SandboxException("requestStatus \"IN_PROGRESS\" not allowed for SKU " + str);
            }
            if (ContentDownloadResponse.ContentDownloadRequestStatus.COMPLETE == valueOf) {
                int i = 10;
                while (i <= 100) {
                    arrayList.add(new ContentDownloadResponse(str2, i, i < 100 ? ContentDownloadResponse.ContentDownloadRequestStatus.IN_PROGRESS : ContentDownloadResponse.ContentDownloadRequestStatus.COMPLETE));
                    i += 10;
                }
            } else {
                arrayList.add(new ContentDownloadResponse(str2, 0, valueOf));
            }
        } else {
            arrayList.add(new ContentDownloadResponse(str2, 0, ContentDownloadResponse.ContentDownloadRequestStatus.INVALID_SKU));
        }
        return arrayList;
    }

    private static Handler getHandler(Context context) {
        if (mainLooperHandler == null) {
            synchronized (SandboxRequestHandler.class) {
                if (mainLooperHandler == null) {
                    mainLooperHandler = new Handler(context.getMainLooper());
                }
            }
        }
        return mainLooperHandler;
    }

    private JSONObject getJsonData() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(JSON_FILE_LOCATION)));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                stringBuffer.append(readLine);
            }
            bufferedReader.close();
            if (stringBuffer == null || stringBuffer.length() <= 0) {
                throw new SandboxException("No sandbox data found in " + JSON_FILE_LOCATION);
            }
            try {
                return new JSONObject(stringBuffer.toString());
            } catch (JSONException e) {
                throw new SandboxException(e);
            }
        } catch (IOException e2) {
            throw new SandboxException(e2);
        }
    }

    private void post(Runnable runnable) {
        Handler handler;
        Context observerContext = PurchasingManager.getObserverContext();
        if (observerContext == null || (handler = getHandler(observerContext)) == null) {
            return;
        }
        handler.post(runnable);
    }

    @Override // com.amazon.inapp.purchasing.RequestHandler
    public void sendContentDownloadRequest(final String str, final String str2, String str3) {
        if (Logger.isTraceOn()) {
            Logger.trace(TAG, "sendContentDownloadRequest");
        }
        try {
            List<ContentDownloadResponse> contentDownloadResponsesFromJson = getContentDownloadResponsesFromJson(str, str3);
            if (!$assertionsDisabled && contentDownloadResponsesFromJson == null) {
                throw new AssertionError();
            }
            if (!$assertionsDisabled && contentDownloadResponsesFromJson.size() <= 0) {
                throw new AssertionError();
            }
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= contentDownloadResponsesFromJson.size()) {
                    return;
                }
                final ContentDownloadResponse contentDownloadResponse = contentDownloadResponsesFromJson.get(i2);
                post(new Runnable() { // from class: com.amazon.inapp.purchasing.SandboxRequestHandler.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (Logger.isTraceOn()) {
                            Logger.trace(SandboxRequestHandler.TAG, "Running runnable for sentContentDonwloadRequest with sku " + str + " and location " + str2);
                        }
                        PurchasingObserver purchasingObserver = PurchasingManager.getPurchasingObserver();
                        if (purchasingObserver != null) {
                            purchasingObserver.onContentDownloadResponse(contentDownloadResponse);
                        }
                    }
                });
                if (i2 < contentDownloadResponsesFromJson.size() - 1) {
                    try {
                        Thread.sleep(500L);
                    } catch (InterruptedException e) {
                    }
                }
                i = i2 + 1;
            }
        } catch (JSONException e2) {
            throw new SandboxException(e2);
        }
    }

    @Override // com.amazon.inapp.purchasing.RequestHandler
    public void sendGetUserIdRequest(String str) {
        if (Logger.isTraceOn()) {
            Logger.trace(TAG, "sendGetUserIdRequest");
        }
        try {
            Bundle bundle = new Bundle();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("requestId", str);
            jSONObject.put("packageName", PurchasingManager.getObserverContext().getPackageName());
            bundle.putString("userInput", jSONObject.toString());
            Intent intent = new Intent("com.amazon.testclient.iap.appUserId");
            intent.addFlags(268435456);
            intent.putExtras(bundle);
            PurchasingManager.getObserverContext().startService(intent);
        } catch (JSONException e) {
            throw new SandboxException(e);
        }
    }

    @Override // com.amazon.inapp.purchasing.RequestHandler
    public void sendItemDataRequest(Set<String> set, String str) {
        if (Logger.isTraceOn()) {
            Logger.trace(TAG, "sendItemDataRequest");
        }
        try {
            Bundle bundle = new Bundle();
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray((Collection) set);
            jSONObject.put("requestId", str);
            jSONObject.put("packageName", PurchasingManager.getObserverContext().getPackageName());
            jSONObject.put("skus", jSONArray);
            bundle.putString("itemDataInput", jSONObject.toString());
            Intent intent = new Intent("com.amazon.testclient.iap.itemData");
            intent.addFlags(268435456);
            intent.putExtras(bundle);
            PurchasingManager.getObserverContext().startService(intent);
        } catch (JSONException e) {
            throw new SandboxException(e);
        }
    }

    @Override // com.amazon.inapp.purchasing.RequestHandler
    public void sendPurchaseRequest(String str, String str2) {
        if (Logger.isTraceOn()) {
            Logger.trace(TAG, "sendPurchaseRequest");
        }
        try {
            Bundle bundle = new Bundle();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sku", str);
            jSONObject.put("requestId", str2);
            jSONObject.put("packageName", PurchasingManager.getObserverContext().getPackageName());
            bundle.putString("purchaseInput", jSONObject.toString());
            Intent intent = new Intent("com.amazon.testclient.iap.purchase");
            intent.addFlags(268435456);
            intent.putExtras(bundle);
            PurchasingManager.getObserverContext().startService(intent);
        } catch (JSONException e) {
            throw new SandboxException(e);
        }
    }

    @Override // com.amazon.inapp.purchasing.RequestHandler
    public void sendPurchaseResponseReceivedRequest(String str) {
    }

    @Override // com.amazon.inapp.purchasing.RequestHandler
    public void sendPurchaseUpdatesRequest(Offset offset, String str) {
        if (Logger.isTraceOn()) {
            Logger.trace(TAG, "sendPurchaseUpdatesRequest");
        }
        try {
            Bundle bundle = new Bundle();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("requestId", str);
            jSONObject.put("packageName", PurchasingManager.getObserverContext().getPackageName());
            jSONObject.put("offset", offset.toString());
            bundle.putString("purchaseUpdatesInput", jSONObject.toString());
            Intent intent = new Intent("com.amazon.testclient.iap.purchaseUpdates");
            intent.addFlags(268435456);
            intent.putExtras(bundle);
            PurchasingManager.getObserverContext().startService(intent);
        } catch (JSONException e) {
            throw new SandboxException(e);
        }
    }
}
