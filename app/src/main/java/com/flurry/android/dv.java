package com.flurry.android;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.MotionEvent;

/* loaded from: classes.dex */
final class dv extends Dialog {
    private /* synthetic */ co fC;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    dv(co coVar, Context context, int i) {
        super(context, i);
        this.fC = coVar;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Activity activity;
        Activity activity2;
        activity = this.fC.dp.id;
        if (activity != null) {
            activity2 = this.fC.dp.id;
            return activity2.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        Activity activity;
        Activity activity2;
        activity = this.fC.dp.id;
        if (activity != null) {
            activity2 = this.fC.dp.id;
            return activity2.dispatchTrackballEvent(motionEvent);
        }
        return false;
    }
}
