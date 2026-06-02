package org.anddev.andengine.c;

import android.util.Log;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import javax.microedition.khronos.opengles.GL10;
import javax.microedition.khronos.opengles.GL11;
import org.anddev.andengine.e.a.a_.d;
import org.anddev.andengine.f.c.e;

/* loaded from: classes.dex */
public class a implements SensorEventListener, LocationListener, View.OnTouchListener, d {
    private static final String AQUAPETS_TAG = "com.bionicpanda.aquapets";
    private static int drawFrameLogCount;
    private static final org.anddev.andengine.sensor.b e = org.anddev.andengine.sensor.b.GAME;

    /* renamed from: a, reason: collision with root package name */
    protected final org.anddev.andengine.c.a_.a f592a;
    protected org.anddev.andengine.d.c.b b;
    final org.anddev.andengine.c.c_.a l;
    private org.anddev.andengine.e.a.a_.c m;
    private org.anddev.andengine.a.b_.b n;
    private org.anddev.andengine.a.a_.b o;
    private org.anddev.andengine.sensor.location.a s;
    private Location t;
    private org.anddev.andengine.sensor.a_.c u;
    private org.anddev.andengine.sensor.a_.a v;
    private org.anddev.andengine.sensor.b_.a w;
    private org.anddev.andengine.sensor.b_.b x;
    private boolean f = false;
    private long g = -1;
    private float h = 0.0f;
    private final b i = new b(null);
    private final c j = new c(this);
    private final org.anddev.andengine.c.b_.a_.a k = new org.anddev.andengine.c.b_.a_.a();
    private final e p = new e();
    private final org.anddev.andengine.f.a_.b q = new org.anddev.andengine.f.a_.b();
    private final org.anddev.andengine.f.b.c r = new org.anddev.andengine.f.b.c();
    private final org.anddev.andengine.c.b_.b y = new org.anddev.andengine.c.b_.b(32);
    protected int c = 1;
    protected int d = 1;

    public a(org.anddev.andengine.c.c_.a aVar) {
        // texture factory init stub
        org.anddev.andengine.a.b_.a.a();
        org.anddev.andengine.a.a_.a.a();
        org.anddev.andengine.f.b.b.a();
        org.anddev.andengine.f.a_.b.a(this.q);
        this.l = aVar;
        a(new org.anddev.andengine.e.a.a_.e());
        this.f592a = aVar.f();
        if (this.l.h()) {
            this.n = new org.anddev.andengine.a.b_.b();
        }
        if (this.l.i()) {
            this.o = new org.anddev.andengine.a.a_.b();
        }
        this.j.start();
    }

    public synchronized void a() {
        if (!this.f) {
            this.g = System.nanoTime();
            this.f = true;
        }
    }

    public synchronized void b() {
        if (this.f) {
            this.f = false;
        }
    }

    public void a(org.anddev.andengine.d.c.b bVar) {
        this.b = bVar;
    }

    public org.anddev.andengine.c.c_.a c() {
        return this.l;
    }

    public org.anddev.andengine.c.a_.a d() {
        return this.f592a;
    }

    public void a(int i, int i2) {
        this.c = i;
        this.d = i2;
        e();
    }

    protected void e() {
        this.f592a.a(0, 0, this.c, this.d);
    }

    public void a(org.anddev.andengine.e.a.a_.c cVar) {
        this.m = cVar;
        this.m.a(this.l.a());
        this.m.a(this);
    }

    public org.anddev.andengine.a.b_.b f() {
        if (this.n != null) {
            return this.n;
        }
        throw new IllegalStateException("To enable the SoundManager, check the EngineOptions!");
    }

    public org.anddev.andengine.a.a_.b g() {
        if (this.o != null) {
            return this.o;
        }
        throw new IllegalStateException("To enable the MusicManager, check the EngineOptions!");
    }

    public e h() {
        return this.p;
    }

    public org.anddev.andengine.f.b.c i() {
        return this.r;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
        if (this.f) {
            switch (sensor.getType()) {
                case 1:
                    if (this.v != null) {
                        this.v.a(i);
                        this.u.a(this.v);
                        break;
                    } else if (this.x != null) {
                        this.x.b(i);
                        this.w.a(this.x);
                        break;
                    }
                    break;
                case 2:
                    this.x.c(i);
                    this.w.a(this.x);
                    break;
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (this.f) {
            switch (sensorEvent.sensor.getType()) {
                case 1:
                    if (this.v != null) {
                        this.v.a(sensorEvent.values);
                        this.u.a(this.v);
                        break;
                    } else if (this.x != null) {
                        this.x.b(sensorEvent.values);
                        this.w.a(this.x);
                        break;
                    }
                    break;
                case 2:
                    this.x.c(sensorEvent.values);
                    this.w.a(this.x);
                    break;
            }
        }
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        if (this.t == null) {
            this.t = location;
        } else if (location == null) {
            this.s.b();
        } else {
            this.t = location;
            this.s.a(location);
        }
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
        this.s.c();
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
        this.s.a();
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i, Bundle bundle) {
        switch (i) {
            case 0:
                this.s.a(org.anddev.andengine.sensor.location.b.OUT_OF_SERVICE, bundle);
                break;
            case 1:
                this.s.a(org.anddev.andengine.sensor.location.b.TEMPORARILY_UNAVAILABLE, bundle);
                break;
            case 2:
                this.s.a(org.anddev.andengine.sensor.location.b.AVAILABLE, bundle);
                break;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.f) {
            boolean a2 = this.m.a(motionEvent);
            try {
                Thread.sleep(20L);
                return a2;
            } catch (InterruptedException e2) {
                org.anddev.andengine.g.c.a(e2);
                return a2;
            }
        }
        return false;
    }

    @Override // org.anddev.andengine.e.a.a_.d
    public boolean a(org.anddev.andengine.e.a.a aVar) {
        org.anddev.andengine.d.c.b c = c(aVar);
        org.anddev.andengine.c.a_.a b = b(aVar);
        b(b, aVar);
        if (a(b, aVar)) {
            return true;
        }
        return a(c, aVar);
    }

    protected boolean a(org.anddev.andengine.c.a_.a aVar, org.anddev.andengine.e.a.a aVar2) {
        if (aVar.k()) {
            return aVar.j().a(aVar2);
        }
        return false;
    }

    protected boolean a(org.anddev.andengine.d.c.b bVar, org.anddev.andengine.e.a.a aVar) {
        if (bVar != null) {
            return bVar.a(aVar);
        }
        return false;
    }

    public void j() {
        this.j.interrupt();
    }

    public void k() {
        this.p.a();
        this.r.a();
        org.anddev.andengine.f.a_.b.a(this.q);
        this.q.b();
    }

    public void l() {
    }

    protected org.anddev.andengine.c.a_.a b(org.anddev.andengine.e.a.a aVar) {
        return d();
    }

    protected org.anddev.andengine.d.c.b c(org.anddev.andengine.e.a.a aVar) {
        return this.b;
    }

    protected void b(org.anddev.andengine.c.a_.a aVar, org.anddev.andengine.e.a.a aVar2) {
        aVar.a(aVar2, this.c, this.d);
    }

    public void b(org.anddev.andengine.d.c.b bVar) {
        a(bVar);
    }

    public org.anddev.andengine.d.c.b getScene() {
        return this.b;
    }

    void m() {
        if (this.f) {
            a(o());
            n();
        } else {
            n();
            try {
                Thread.sleep(16L);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private void n() {
        b bVar = this.i;
        bVar.a();
        bVar.d();
    }

    protected void a(long j) {
        float f = j / 1.0E9f;
        this.h += f;
        this.g += j;
        this.m.a_(f);
        b(f);
        a(f);
    }

    protected void a(float f) {
        if (this.b != null) {
            this.b.a_(f);
        }
    }

    protected void b(float f) {
        this.k.a_(f);
        this.y.a_(f);
        d().a_(f);
    }

    public void a(GL10 gl10) {
        b bVar = this.i;
        bVar.c();
        this.p.a(gl10);
        this.r.a(gl10);
        if (org.anddev.andengine.f.d.b.f639a) {
            this.q.a((GL11) gl10);
        }
        if (drawFrameLogCount < 3) {
            drawFrameLogCount++;
            Log.i(AQUAPETS_TAG, "Engine onDraw frame=" + drawFrameLogCount
                    + " sceneNull=" + (this.b == null)
                    + " running=" + this.f);
        }
        b(gl10);
        bVar.b();
    }

    protected void b(GL10 gl10) {
        org.anddev.andengine.c.a_.a d = d();
        this.b.a(gl10, d);
        d.a(gl10);
    }

    private long o() {
        return a(System.nanoTime(), this.g);
    }

    protected long a(long j, long j2) {
        return j - j2;
    }
}
