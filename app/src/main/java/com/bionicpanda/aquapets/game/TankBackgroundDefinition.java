package com.bionicpanda.aquapets.game;

/* loaded from: classes.dex */
public class TankBackgroundDefinition implements Comparable<TankBackgroundDefinition> {

    /* renamed from: a, reason: collision with root package name */
    public static String f273a = "tank_upgrade";
    public static String b = "background";
    public static String c = "additional_tank";
    public String d;
    public String e;
    public String f;
    public int g;
    public int h;
    public int i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public boolean q;
    public boolean r;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(TankBackgroundDefinition arVar) {
        if (this.p.equalsIgnoreCase(f273a) && arVar.p.equalsIgnoreCase(b)) {
            return -1;
        }
        if (this.p.equalsIgnoreCase(f273a) && arVar.p.equalsIgnoreCase(c)) {
            return -1;
        }
        if (this.p.equalsIgnoreCase(c) && arVar.p.equalsIgnoreCase(b)) {
            return -1;
        }
        if (this.p.equalsIgnoreCase(c) && arVar.p.equalsIgnoreCase(f273a)) {
            return 1;
        }
        if (this.p.equalsIgnoreCase(b) && arVar.p.equalsIgnoreCase(c)) {
            return 1;
        }
        if (this.p.equalsIgnoreCase(b) && arVar.p.equalsIgnoreCase(f273a)) {
            return 1;
        }
        if (this.j.equalsIgnoreCase("pearls") && arVar.j.equalsIgnoreCase("coins")) {
            return 1;
        }
        if (!(this.j.equalsIgnoreCase("coins") && arVar.j.equalsIgnoreCase("pearls")) && this.h >= arVar.h) {
            return this.h > arVar.h ? 1 : 0;
        }
        return -1;
    }
}
