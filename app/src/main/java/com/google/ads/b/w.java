package com.google.ads.b;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.gesture.Gesture;
import android.gesture.GestureOverlayView;
import android.gesture.GestureStore;
import android.gesture.Prediction;
import java.util.ArrayList;
import java.util.Iterator;
import twitter4j.conf.PropertyConfiguration;

/* loaded from: classes.dex */
public class w implements GestureOverlayView.OnGesturePerformedListener {

    /* renamed from: a, reason: collision with root package name */
    private final GestureStore f442a;
    private Activity b;
    private m c;

    public w(Activity activity, m mVar, GestureStore gestureStore) {
        this.b = activity;
        this.c = mVar;
        this.f442a = gestureStore;
    }

    @Override // android.gesture.GestureOverlayView.OnGesturePerformedListener
    public void onGesturePerformed(GestureOverlayView gestureOverlayView, Gesture gesture) {
        ArrayList<Prediction> recognize = this.f442a.recognize(gesture);
        Iterator<Prediction> it = recognize.iterator();
        while (it.hasNext()) {
            Prediction next = it.next();
            com.google.ads.util.g.a("Gesture: '" + next.name + "' = " + next.score);
        }
        if (recognize.size() == 0) {
            com.google.ads.util.g.a("Gesture: No remotely reasonable predictions");
        } else if (recognize.get(0).score > 2.0d && PropertyConfiguration.DEBUG.equals(recognize.get(0).name) && this.c != null) {
            final String b = this.c.b() == null ? "[No diagnostics available]" : this.c.b();
            new AlertDialog.Builder(this.b).setMessage(b).setTitle("Ad Information").setPositiveButton("Share", new DialogInterface.OnClickListener() { // from class: com.google.ads.b.w.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    w.this.b.startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", b), "Share via"));
                }
            }).setNeutralButton("Report", new DialogInterface.OnClickListener() { // from class: com.google.ads.b.w.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    new Thread(new t(w.this.c.c(), w.this.b.getApplicationContext())).start();
                }
            }).setNegativeButton("Close", new DialogInterface.OnClickListener() { // from class: com.google.ads.b.w.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                }
            }).create().show();
        }
    }
}
