package com.tapjoy;

import android.R;
import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.bionicpanda.aquapets.game.PlayerData;

/* loaded from: classes.dex */
public class TapjoyDailyRewardAdWebView extends Activity {
    private ProgressBar progressBar;
    private WebView webView = null;
    private String htmlRawData = PlayerData.csf;
    final String TAPJOY_DAILY_REWARD = "Daily Reward";

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        TapjoyConnectCore.viewWillOpen(2);
        this.htmlRawData = getIntent().getExtras().getString(TapjoyConstants.EXTRA_RE_ENGAGEMENT_HTML_DATA);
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
        TapjoyLog.i("Daily Reward", "Opening Daily Reward ad = [" + this.htmlRawData + "]");
        TapjoyConnectCore.viewDidOpen(2);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (isFinishing()) {
            TapjoyConnectCore.viewWillClose(2);
            TapjoyConnectCore.viewDidClose(2);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.webView != null) {
            new RefreshTask().execute(new Void[0]);
        }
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
            if (TapjoyDailyRewardAdWebView.this.webView != null) {
                TapjoyDailyRewardAdWebView.this.webView.loadUrl("javascript:window.onorientationchange();");
            }
        }
    }

    class TapjoyWebViewClient extends WebViewClient {
        private TapjoyWebViewClient() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            TapjoyDailyRewardAdWebView.this.progressBar.setVisibility(0);
            TapjoyDailyRewardAdWebView.this.progressBar.bringToFront();
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            TapjoyDailyRewardAdWebView.this.progressBar.setVisibility(8);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            TapjoyLog.i("Daily Reward", "URL = [" + str + "]");
            if (str.startsWith(TapjoyConstants.TJC_REENGAGEMENT_DISMISS_URL)) {
                TapjoyLog.i("Daily Reward", TapjoyConstants.TJC_FULLSCREEN_AD_DISMISS_URL);
                TapjoyDailyRewardAdWebView.this.finishActivity();
                return true;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishActivity() {
        finish();
    }
}
