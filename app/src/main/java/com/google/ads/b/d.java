package com.google.ads.b;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.ads.AdActivity;
import com.google.ads.ah;
import com.google.ads.bm;
import com.google.ads.util.AdUtil;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class d extends WebView {

    /* renamed from: a, reason: collision with root package name */
    protected final bm f419a;
    private WeakReference<AdActivity> b;
    private com.google.ads.g c;
    private boolean d;
    private boolean e;
    private boolean f;

    public d(bm bmVar, com.google.ads.g gVar) {
        super(bmVar.f.a());
        this.f419a = bmVar;
        this.c = gVar;
        this.b = null;
        this.d = false;
        this.e = false;
        this.f = false;
        setBackgroundColor(0);
        AdUtil.a(this);
        WebSettings settings = getSettings();
        settings.setSupportMultipleWindows(false);
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        setDownloadListener(new DownloadListener() { // from class: com.google.ads.b.d.1
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                try {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setDataAndType(Uri.parse(str), str4);
                    AdActivity i = d.this.i();
                    if (i != null && AdUtil.a(intent, i)) {
                        i.startActivity(intent);
                    }
                } catch (ActivityNotFoundException e) {
                    com.google.ads.util.g.a("Couldn't find an Activity to view url/mimetype: " + str + " / " + str4);
                } catch (Throwable th) {
                    com.google.ads.util.g.b("Unknown error trying to start activity to view URL: " + str, th);
                }
            }
        });
        if (AdUtil.f480a >= 17) {
            com.google.ads.util.s.a(settings, bmVar);
        } else if (AdUtil.f480a >= 11) {
            com.google.ads.util.p.a(settings, bmVar);
        }
        setScrollBarStyle(33554432);
        if (AdUtil.f480a >= 14) {
            setWebChromeClient(new com.google.ads.util.d(bmVar));
        } else if (AdUtil.f480a >= 11) {
            setWebChromeClient(new com.google.ads.util.q(bmVar));
        }
    }

    public void f() {
        AdActivity i = i();
        if (i != null) {
            i.finish();
        }
    }

    public void g() {
        if (AdUtil.f480a >= 11) {
            com.google.ads.util.p.a(this);
        }
        this.e = true;
    }

    public void h() {
        if (this.e && AdUtil.f480a >= 11) {
            com.google.ads.util.p.b(this);
        }
        this.e = false;
    }

    public AdActivity i() {
        if (this.b != null) {
            return this.b.get();
        }
        return null;
    }

    public boolean j() {
        return this.f;
    }

    public boolean k() {
        return this.e;
    }

    public void a(AdActivity adActivity) {
        this.b = new WeakReference<>(adActivity);
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        try {
            super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } catch (Throwable th) {
            com.google.ads.util.g.d("An error occurred while loading data in AdWebView:", th);
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        try {
            super.loadUrl(str);
        } catch (Throwable th) {
            com.google.ads.util.g.d("An error occurred while loading a URL in AdWebView:", th);
        }
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        try {
            super.stopLoading();
        } catch (Throwable th) {
            com.google.ads.util.g.d("An error occurred while stopping loading in AdWebView:", th);
        }
    }

    @Override // android.webkit.WebView
    public void destroy() {
        try {
            super.destroy();
        } catch (Throwable th) {
            com.google.ads.util.g.d("An error occurred while destroying an AdWebView:", th);
        }
        try {
            setWebViewClient(new WebViewClient());
        } catch (Throwable th2) {
        }
    }

    public synchronized void a(com.google.ads.g gVar) {
        this.c = gVar;
        requestLayout();
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected synchronized void onMeasure(int i, int i2) {
        synchronized (this) {
            if (isInEditMode()) {
                super.onMeasure(i, i2);
            } else if (this.c == null || this.d) {
                super.onMeasure(i, i2);
            } else {
                int mode = View.MeasureSpec.getMode(i);
                int size = View.MeasureSpec.getSize(i);
                int mode2 = View.MeasureSpec.getMode(i2);
                int size2 = View.MeasureSpec.getSize(i2);
                float f = getContext().getResources().getDisplayMetrics().density;
                int a2 = (int) (this.c.a() * f);
                int b = (int) (this.c.b() * f);
                int i3 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
                int i4 = (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) ? size2 : Integer.MAX_VALUE;
                if (a2 - (f * 6.0f) > i3 || b > i4) {
                    com.google.ads.util.g.b("Not enough space to show ad! Wants: <" + a2 + ", " + b + ">, Has: <" + size + ", " + size2 + ">");
                    setVisibility(8);
                    setMeasuredDimension(size, size2);
                } else {
                    setMeasuredDimension(a2, b);
                }
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ah a2 = this.f419a.r.a();
        if (a2 != null) {
            a2.a(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void c(boolean z) {
        AdActivity adActivity;
        this.f = z;
        if (this.b != null && (adActivity = this.b.get()) != null) {
            adActivity.a(z);
        }
    }

    public void d(boolean z) {
        this.d = z;
    }

    public void e(boolean z) {
        if (z) {
            setOnTouchListener(new View.OnTouchListener() { // from class: com.google.ads.b.d.2
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    return motionEvent.getAction() == 2;
                }
            });
        } else {
            setOnTouchListener(null);
        }
    }
}
