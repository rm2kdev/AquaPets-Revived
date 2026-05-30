package com.tapjoy;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.bionicpanda.aquapets.game.PlayerData;
import java.util.Hashtable;

/* loaded from: classes.dex */
public class TapjoyFullScreenAdWebView extends Activity {
    private String htmlRawData;
    private ProgressBar progressBar;
    private WebView webView = null;
    private Dialog dialog = null;
    private boolean resumeCalled = false;
    final String TAPJOY_FULL_SCREEN_AD = "Full Screen Ad";

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        TapjoyConnectCore.viewWillOpen(1);
        this.htmlRawData = getIntent().getExtras().getString(TapjoyConstants.EXTRA_FULLSCREEN_HTML_DATA);
        super.onCreate(bundle);
        requestWindowFeature(1);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.webView = new WebView(this);
        this.webView.setWebViewClient(new TapjoyWebViewClient());
        this.webView.getSettings().setJavaScriptEnabled(true);
        this.progressBar = new ProgressBar(this, null, R.attr.progressBarStyleLarge);
        this.progressBar.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        this.progressBar.setLayoutParams(layoutParams);
        relativeLayout.addView(this.webView, -1, -1);
        relativeLayout.addView(this.progressBar);
        setContentView(relativeLayout);
        this.webView.loadDataWithBaseURL(TapjoyConstants.TJC_SERVICE_URL, this.htmlRawData, "text/html", "utf-8", null);
        TapjoyConnectCore.viewDidOpen(1);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (isFinishing()) {
            TapjoyConnectCore.viewWillClose(1);
            TapjoyConnectCore.viewDidClose(1);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.webView != null) {
            new RefreshTask().execute(new Void[0]);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.resumeCalled && TapjoyConnectCore.getInstance() != null) {
            TapjoyLog.i("Full Screen Ad", "call connect");
            TapjoyConnectCore.getInstance().callConnect();
        }
        this.resumeCalled = true;
    }

    class RefreshTask extends AsyncTask<Void, Void, Boolean> {
        private RefreshTask() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Boolean doInBackground(Void... voidArr) {
            try {
                Thread.sleep(200L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean bool) {
            if (TapjoyFullScreenAdWebView.this.webView != null) {
                TapjoyFullScreenAdWebView.this.webView.loadUrl("javascript:window.onorientationchange();");
            }
        }
    }

    class TapjoyWebViewClient extends WebViewClient {
        private TapjoyWebViewClient() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            TapjoyFullScreenAdWebView.this.progressBar.setVisibility(0);
            TapjoyFullScreenAdWebView.this.progressBar.bringToFront();
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            TapjoyFullScreenAdWebView.this.progressBar.setVisibility(8);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            TapjoyLog.i("Full Screen Ad", "URL = [" + str + "]");
            if (str.startsWith(TapjoyConstants.TJC_VIDEO_AD_URL)) {
                Hashtable hashtable = new Hashtable();
                int indexOf = str.indexOf("://") + "://".length();
                String str2 = PlayerData.csf;
                String str3 = PlayerData.csf;
                boolean z = false;
                for (int i = indexOf; i < str.length() && i != -1; i++) {
                    char charAt = str.charAt(i);
                    if (!z) {
                        if (charAt == '=') {
                            str3 = Uri.decode(str2);
                            str2 = PlayerData.csf;
                            z = true;
                        } else {
                            str2 = str2 + charAt;
                        }
                    } else if (z) {
                        if (charAt == '&') {
                            String decode = Uri.decode(str2);
                            str2 = PlayerData.csf;
                            TapjoyLog.i("Full Screen Ad", "k:v: " + str3 + ", " + decode);
                            hashtable.put(str3, decode);
                            z = false;
                        } else {
                            str2 = str2 + charAt;
                        }
                    }
                }
                if (z && str2.length() > 0) {
                    String decode2 = Uri.decode(str2);
                    TapjoyLog.i("Full Screen Ad", "k:v: " + str3 + ", " + decode2);
                    hashtable.put(str3, decode2);
                }
                String str4 = (String) hashtable.get("video_id");
                String str5 = (String) hashtable.get("amount");
                String str6 = (String) hashtable.get("currency_name");
                String str7 = (String) hashtable.get("click_url");
                String str8 = (String) hashtable.get("video_complete_url");
                String str9 = (String) hashtable.get("video_url");
                TapjoyLog.i("Full Screen Ad", "videoID: " + str4);
                TapjoyLog.i("Full Screen Ad", "currencyAmount: " + str5);
                TapjoyLog.i("Full Screen Ad", "currencyName: " + str6);
                TapjoyLog.i("Full Screen Ad", "clickURL: " + str7);
                TapjoyLog.i("Full Screen Ad", "webviewURL: " + str8);
                TapjoyLog.i("Full Screen Ad", "videoURL: " + str9);
                if (TapjoyVideo.getInstance().startVideo(str4, str6, str5, str7, str8, str9)) {
                    TapjoyLog.i("Full Screen Ad", "VIDEO");
                } else {
                    TapjoyLog.e("Full Screen Ad", "Unable to play video: " + str4);
                    TapjoyFullScreenAdWebView.this.dialog = new AlertDialog.Builder(TapjoyFullScreenAdWebView.this).setTitle(PlayerData.csf).setMessage("Unable to play video.").setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: com.tapjoy.TapjoyFullScreenAdWebView.TapjoyWebViewClient.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i2) {
                            dialogInterface.dismiss();
                        }
                    }).create();
                    try {
                        TapjoyFullScreenAdWebView.this.dialog.show();
                    } catch (Exception e) {
                        TapjoyLog.e("Full Screen Ad", "e: " + e.toString());
                    }
                }
            } else if (str.contains(TapjoyConstants.TJC_FULLSCREEN_AD_SHOW_OFFERS_URL)) {
                TapjoyLog.i("Full Screen Ad", "show offers");
                TapjoyFullScreenAdWebView.this.showOffers();
            } else if (str.contains(TapjoyConstants.TJC_FULLSCREEN_AD_DISMISS_URL)) {
                TapjoyLog.i("Full Screen Ad", TapjoyConstants.TJC_FULLSCREEN_AD_DISMISS_URL);
                TapjoyFullScreenAdWebView.this.finishActivity();
            } else if (str.contains(TapjoyConstants.TJC_BASE_REDIRECT_DOMAIN)) {
                TapjoyLog.i("Full Screen Ad", "Open redirecting URL = [" + str + "]");
                webView.loadUrl(str);
            } else {
                TapjoyLog.i("Full Screen Ad", "Opening URL in new browser = [" + str + "]");
                TapjoyFullScreenAdWebView.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOffers() {
        TapjoyLog.i("Full Screen Ad", "Showing offers");
        Intent intent = new Intent(this, (Class<?>) TJCOffersWebView.class);
        intent.putExtra(TapjoyConstants.EXTRA_USER_ID, TapjoyConnectCore.getUserID());
        intent.putExtra(TapjoyConstants.EXTRA_URL_PARAMS, TapjoyConnectCore.getURLParams());
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishActivity() {
        finish();
    }
}
