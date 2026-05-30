package com.bionicpanda.aquapets.game;

/* loaded from: classes.dex */
public class ax extends org.anddev.andengine.d.e.a {

    /* renamed from: a, reason: collision with root package name */
    private float f279a;
    private float b;
    private org.anddev.andengine.d.a.e c;
    private org.anddev.andengine.d.a.e d;

    public ax(float f, float f2, org.anddev.andengine.f.c.d.c cVar, float f3) {
        super(f, f2, cVar);
        this.f279a = 0.0f;
        this.b = f3;
    }

    public void a() {
        this.c = new org.anddev.andengine.d.a.e() { // from class: com.bionicpanda.aquapets.game.ax.1
            @Override // org.anddev.andengine.g.a.f
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
            }

            @Override // org.anddev.andengine.g.a.f
            /* renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
                com.bionicpanda.aquapets.utilities.c.a("BWAAAAAAAAAAAAAAAAAAAAA FLOAT DOWN IS FINISHED", new Object[0]);
                ax.this.b();
            }
        };
        this.d = new org.anddev.andengine.d.a.e() { // from class: com.bionicpanda.aquapets.game.ax.2
            @Override // org.anddev.andengine.g.a.f
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
            }

            @Override // org.anddev.andengine.g.a.f
            /* renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
                com.bionicpanda.aquapets.utilities.c.a("BWAAAAAAAAAAAAAAAAAAAAA FLOAT UP IS CALLED", new Object[0]);
                ax.this.c();
            }
        };
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        com.bionicpanda.aquapets.utilities.c.a("FLOAT UP CALLED", new Object[0]);
        a(new org.anddev.andengine.d.a.f(this.b / 5.0f, i(), i(), j(), j() - this.b, this.d, org.anddev.andengine.g.a.a.d.a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        com.bionicpanda.aquapets.utilities.c.a("FLOAT DOWN CALLED", new Object[0]);
        a(new org.anddev.andengine.d.a.f(this.b / 5.0f, i(), i(), j(), j() + this.b, this.c, org.anddev.andengine.g.a.a.d.a()));
    }

    @Override // org.anddev.andengine.d.e.a, org.anddev.andengine.d.a
    protected void a(float f) {
        super.a(f);
        this.f279a += 0.7f * f;
        this.f279a %= 3.0f;
        float abs = 0.5f + Math.abs(this.f279a - 1.5f);
        b(abs, abs, abs);
        g(10.0f);
    }
}
