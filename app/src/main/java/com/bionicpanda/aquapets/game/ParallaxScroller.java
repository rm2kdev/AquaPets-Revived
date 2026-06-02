package com.bionicpanda.aquapets.game;

import java.util.ArrayList;
import javax.microedition.khronos.opengles.GL10;
import android.util.Log;

/* loaded from: classes.dex */
public class ParallaxScroller extends org.anddev.andengine.d.c.a_.b {
    private static final String TAG = "ParallaxScroller";
    private static final String AQUAPETS_TAG = "com.bionicpanda.aquapets";
    private static boolean firstDrawLogged;

    public static void resetDrawDiagnostics() {
        firstDrawLogged = false;
    }

    /* renamed from: a, reason: collision with root package name */
    protected float f275a;
    private final ArrayList<ParallaxLayer> b;
    private int c;
    private float d;
    private float e;
    private boolean f;

    public ParallaxScroller(float f, float f2, float f3, float f4, float f5, boolean z) {
        super(f, f2, f3);
        this.b = new ArrayList<>();
        this.d = f4;
        this.e = f5;
        this.f = z;
    }

    public void b(float f) {
        this.f275a = f;
    }

    @Override // org.anddev.andengine.d.c.a_.b, org.anddev.andengine.f.a
    public void a(GL10 gl10, org.anddev.andengine.c.a_.a camera) {
        if (!firstDrawLogged) {
            firstDrawLogged = true;
            Log.i(AQUAPETS_TAG, "ParallaxScroller first onDraw layers=" + this.c);
            Log.i(TAG, "first onDraw parallaxLayers=" + this.c);
        }
        super.a(gl10, camera);
        float f = this.f275a;
        ArrayList<ParallaxLayer> arrayList = this.b;
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.c) {
                arrayList.get(i2).a(gl10, f, camera, this.d, this.e, this.f);
                i = i2 + 1;
            } else {
                return;
            }
        }
    }

    public void a(ParallaxLayer parallaxLayerVar) {
        this.b.add(parallaxLayerVar);
        this.c++;
    }
}
