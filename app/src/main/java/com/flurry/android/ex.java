package com.flurry.android;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.AbsoluteLayout;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
final class ex extends fm {
    private static final Map<Class<? extends ViewGroup>, cd> gC;
    private static final String p = ex.class.getSimpleName();
    private final p gD;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(LinearLayout.class, new bw());
        hashMap.put(AbsoluteLayout.class, new fq());
        hashMap.put(FrameLayout.class, new eu());
        hashMap.put(RelativeLayout.class, new x());
        gC = Collections.unmodifiableMap(hashMap);
    }

    public ex(p pVar, AdUnit adUnit) {
        super(adUnit);
        this.gD = pVar;
    }

    @Override // com.flurry.android.fm
    public final void a(Context context, ViewGroup viewGroup) {
        ViewGroup.LayoutParams layoutParams;
        int i;
        String str = "render(" + context + ", " + viewGroup + ")";
        if (this.gD == null || context == null || viewGroup == null) {
            String str2 = "failed to render banner ad for bannerView = " + this.gD + " for context = " + context + " for viewGroup = " + viewGroup;
            return;
        }
        FlurryAds flurryAds = FlurryAds.getInstance();
        v a2 = flurryAds.hn.a(flurryAds, context, viewGroup, bs());
        if (a2 == null) {
            String str3 = "failed to render banner ad for holder = " + a2 + " for adSpaceName = " + bs();
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) a2.getParent();
        if (viewGroup2 != null) {
            viewGroup2.removeView(a2);
        }
        a2.stop();
        a2.removeAllViews();
        ViewGroup viewGroup3 = (ViewGroup) this.gD.getParent();
        if (viewGroup3 != null) {
            viewGroup3.removeView(this.gD);
        }
        a2.addView(this.gD, new RelativeLayout.LayoutParams(-1, -1));
        this.gD.initLayout(context);
        if (L() == null || L().getAdFrames().size() < 1) {
            layoutParams = null;
        } else {
            AdSpaceLayout adSpaceLayout = L().getAdFrames().get(0).getAdSpaceLayout();
            if (adSpaceLayout == null) {
                layoutParams = null;
            } else {
                cd cdVar = gC.get(viewGroup.getClass());
                if (cdVar == null) {
                    String str4 = "Ad space layout and alignment from the server is being ignored for ViewGroup subclass " + viewGroup.getClass().getSimpleName();
                    layoutParams = null;
                } else {
                    layoutParams = cdVar.a(context, adSpaceLayout);
                    if (layoutParams == null) {
                        String str5 = "Ad space layout and alignment from the server is being ignored for ViewGroup subclass " + viewGroup.getClass().getSimpleName();
                    }
                }
            }
        }
        if (layoutParams != null) {
            a2.setLayoutParams(layoutParams);
            String str6 = "banner ad holder layout params = " + layoutParams.getClass().getName() + " {width = " + layoutParams.width + ", height = " + layoutParams.height + "} for banner ad with adSpaceName = " + bs();
        }
        int childCount = viewGroup.getChildCount();
        if (L() == null || L().getAdFrames().size() < 1) {
            i = childCount;
        } else {
            AdSpaceLayout adSpaceLayout2 = L().getAdFrames().get(0).getAdSpaceLayout();
            if (adSpaceLayout2 != null) {
                String[] split = adSpaceLayout2.getAlignment().toString().split("-");
                if (split.length == 2 && "t".equals(split[0])) {
                    i = 0;
                }
            }
            i = childCount;
        }
        viewGroup.addView(a2, i);
    }
}
