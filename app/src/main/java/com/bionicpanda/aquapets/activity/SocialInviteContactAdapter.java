package com.bionicpanda.aquapets.activity;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* loaded from: classes.dex */
class SocialInviteContactAdapter extends BaseAdapter implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    final SocialActivity f226a;

    public SocialInviteContactAdapter(SocialActivity socialActivity) {
        this.f226a = socialActivity;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return Integer.valueOf(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        boolean z;
        ArrayList arrayList;
        com.bionicpanda.aquapets.game.InviteContact oVar;
        ArrayList arrayList2;
        View view2;
        ArrayList arrayList3;
        boolean z2;
        ArrayList arrayList4;
        com.bionicpanda.aquapets.game.InviteContact oVar2;
        ArrayList arrayList5;
        ArrayList arrayList6;
        SocialActivity socialActivity = this.f226a;
        if (view == null) {
            Context applicationContext = socialActivity.getApplicationContext();
            z2 = SocialActivity.aE;
            if (z2) {
                arrayList6 = SocialActivity.aC;
                oVar2 = (com.bionicpanda.aquapets.game.InviteContact) arrayList6.get(i);
            } else if (SocialActivity.ParallaxLayer == 4) {
                arrayList5 = SocialActivity.aB;
                oVar2 = (com.bionicpanda.aquapets.game.InviteContact) arrayList5.get(i);
            } else {
                arrayList4 = SocialActivity.aA;
                oVar2 = (com.bionicpanda.aquapets.game.InviteContact) arrayList4.get(i);
            }
            view2 = new com.bionicpanda.aquapets.widgets.InviteContactRowWidget(applicationContext, oVar2, socialActivity.f, i);
        } else {
            com.bionicpanda.aquapets.widgets.InviteContactRowWidget lVar = (com.bionicpanda.aquapets.widgets.InviteContactRowWidget) view;
            z = SocialActivity.aE;
            if (z) {
                arrayList3 = SocialActivity.aC;
                oVar = (com.bionicpanda.aquapets.game.InviteContact) arrayList3.get(i);
            } else if (SocialActivity.ParallaxLayer == 4) {
                arrayList2 = SocialActivity.aB;
                oVar = (com.bionicpanda.aquapets.game.InviteContact) arrayList2.get(i);
            } else {
                arrayList = SocialActivity.aA;
                oVar = (com.bionicpanda.aquapets.game.InviteContact) arrayList.get(i);
            }
            lVar.a(oVar, socialActivity.getApplicationContext(), i);
            view2 = view;
        }
        ((com.bionicpanda.aquapets.widgets.InviteContactRowWidget) view2).a().setOnClickListener(this);
        return view2;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        z = SocialActivity.aE;
        if (z) {
            arrayList3 = SocialActivity.aC;
            return arrayList3.size();
        }
        SocialActivity socialActivity = this.f226a;
        if (SocialActivity.ParallaxLayer == 4) {
            arrayList2 = SocialActivity.aB;
            return arrayList2.size();
        }
        arrayList = SocialActivity.aA;
        return arrayList.size();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.bionicpanda.aquapets.game.InviteContact oVar;
        com.bionicpanda.aquapets.game.InviteContact oVar2;
        com.bionicpanda.aquapets.game.InviteContact oVar3;
        com.bionicpanda.aquapets.game.InviteContact oVar4;
        com.bionicpanda.aquapets.game.InviteContact oVar5;
        com.bionicpanda.aquapets.game.InviteContact oVar6;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        com.bionicpanda.aquapets.game.InviteContact oVar7;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        com.bionicpanda.aquapets.game.InviteContact oVar8;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        com.bionicpanda.aquapets.game.InviteContact unused = SocialActivity.az = ((com.bionicpanda.aquapets.widgets.InviteContactRowWidget) view.getParent().getParent()).f387a;
        if (view.getId() == ((com.bionicpanda.aquapets.widgets.InviteContactRowWidget) view.getParent().getParent()).c()) {
            ((com.bionicpanda.aquapets.widgets.InviteContactRowWidget) view.getParent().getParent()).b();
            oVar = SocialActivity.az;
            oVar2 = SocialActivity.az;
            oVar.a(!oVar2.f());
            oVar3 = SocialActivity.az;
            if (oVar3.e()) {
                oVar8 = SocialActivity.az;
                String a2 = oVar8.a();
                arrayList7 = SocialActivity.ai;
                if (arrayList7.contains(a2)) {
                    arrayList10 = SocialActivity.ai;
                    arrayList10.remove(a2);
                    return;
                }
                arrayList8 = SocialActivity.ai;
                arrayList8.add(a2);
                this.f226a.B();
                arrayList9 = SocialActivity.ai;
                arrayList9.remove(a2);
                ((com.bionicpanda.aquapets.widgets.InviteContactRowWidget) view.getParent().getParent()).b();
                return;
            }
            oVar4 = SocialActivity.az;
            if (oVar4.c() != null) {
                oVar7 = SocialActivity.az;
                String c = oVar7.c();
                arrayList4 = SocialActivity.ag;
                if (arrayList4.contains(c)) {
                    arrayList6 = SocialActivity.ag;
                    arrayList6.remove(c);
                    return;
                } else {
                    arrayList5 = SocialActivity.ag;
                    arrayList5.add(c);
                    return;
                }
            }
            oVar5 = SocialActivity.az;
            if (oVar5.d() != null) {
                oVar6 = SocialActivity.az;
                String d = oVar6.d();
                arrayList = SocialActivity.aC;
                if (arrayList.contains(d)) {
                    arrayList3 = SocialActivity.aC;
                    arrayList3.remove(d);
                } else {
                    arrayList2 = SocialActivity.aC;
                    arrayList2.add(d);
                }
            }
        }
    }
}
