package com.bionicpanda.aquapets.activity;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.utilities.BPApplication;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
class w extends BaseAdapter implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    WeakReference<Context> f251a;
    WeakReference<ManageTankActivity> b;

    public w(Context context, ManageTankActivity manageTankActivity) {
        this.f251a = new WeakReference<>(context);
        this.b = new WeakReference<>(manageTankActivity);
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
        ArrayList arrayList;
        View view2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        if (view != null) {
            arrayList = this.b.get().H;
            ((com.bionicpanda.aquapets.widgets.m) view).a((com.bionicpanda.aquapets.game.v) arrayList.get(i), this.f251a.get());
            view2 = view;
        } else {
            StringBuilder append = new StringBuilder().append("FISH SORT LIST ");
            arrayList2 = this.b.get().H;
            com.bionicpanda.aquapets.utilities.c.a(append.append(arrayList2.size()).toString(), new Object[0]);
            Context context = this.f251a.get();
            arrayList3 = this.b.get().H;
            view2 = new com.bionicpanda.aquapets.widgets.m(context, (com.bionicpanda.aquapets.game.v) arrayList3.get(i), BPApplication.b());
        }
        ((com.bionicpanda.aquapets.widgets.m) view2).a().setOnClickListener(this);
        ((com.bionicpanda.aquapets.widgets.m) view2).b().setOnClickListener(this);
        ((com.bionicpanda.aquapets.widgets.m) view2).c().setOnClickListener(this);
        return view2;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList;
        arrayList = this.b.get().H;
        return arrayList.size();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.bionicpanda.aquapets.widgets.m mVar;
        com.bionicpanda.aquapets.game.v vVar;
        com.bionicpanda.aquapets.game.v vVar2;
        com.bionicpanda.aquapets.game.v vVar3;
        com.bionicpanda.aquapets.widgets.m mVar2;
        com.bionicpanda.aquapets.game.v vVar4;
        com.bionicpanda.aquapets.game.v vVar5;
        com.bionicpanda.aquapets.game.v vVar6;
        com.bionicpanda.aquapets.widgets.m mVar3;
        com.bionicpanda.aquapets.game.v vVar7;
        com.bionicpanda.aquapets.widgets.m mVar4;
        com.bionicpanda.aquapets.game.v vVar8;
        com.bionicpanda.aquapets.game.v vVar9;
        com.bionicpanda.aquapets.widgets.m mVar5;
        com.bionicpanda.aquapets.game.v vVar10;
        com.bionicpanda.aquapets.game.v vVar11;
        com.bionicpanda.aquapets.game.v vVar12;
        com.bionicpanda.aquapets.game.v vVar13;
        com.bionicpanda.aquapets.game.v vVar14;
        com.bionicpanda.aquapets.game.v vVar15;
        com.bionicpanda.aquapets.game.v vVar16;
        com.bionicpanda.aquapets.widgets.m mVar6;
        com.bionicpanda.aquapets.game.v vVar17;
        com.bionicpanda.aquapets.widgets.m mVar7;
        com.bionicpanda.aquapets.game.v vVar18;
        com.bionicpanda.aquapets.game.v vVar19;
        com.bionicpanda.aquapets.utilities.c.a(PlayerData.csf + view.getId(), new Object[0]);
        ManageTankActivity manageTankActivity = this.b.get();
        if (view.getId() == 3000) {
            manageTankActivity.K = (com.bionicpanda.aquapets.widgets.m) view.getParent().getParent();
            mVar5 = manageTankActivity.K;
            manageTankActivity.J = mVar5.f388a;
            int tankContentsSize = manageTankActivity.x.getTankContentsSize();
            vVar10 = manageTankActivity.J;
            if (tankContentsSize + vVar10.s <= manageTankActivity.x.getMaxTank()) {
                PlayerData playerData = manageTankActivity.x;
                vVar13 = manageTankActivity.J;
                int fishFromTank = playerData.getFishFromTank(vVar13.f326a);
                PlayerData playerData2 = manageTankActivity.x;
                vVar14 = manageTankActivity.J;
                if (fishFromTank < playerData2.getFishFromInventory(vVar14.f326a)) {
                    manageTankActivity.p.a(25);
                    PlayerData playerData3 = manageTankActivity.x;
                    vVar15 = manageTankActivity.J;
                    String str = vVar15.f326a;
                    vVar16 = manageTankActivity.J;
                    playerData3.addFishToTank(str, 1, vVar16.s);
                    mVar6 = manageTankActivity.K;
                    PlayerData playerData4 = manageTankActivity.x;
                    vVar17 = manageTankActivity.J;
                    mVar6.b(playerData4.getFishFromTank(vVar17.f326a));
                    mVar7 = manageTankActivity.K;
                    PlayerData playerData5 = manageTankActivity.x;
                    vVar18 = manageTankActivity.J;
                    int fishFromInventory = playerData5.getFishFromInventory(vVar18.f326a);
                    PlayerData playerData6 = manageTankActivity.x;
                    vVar19 = manageTankActivity.J;
                    mVar7.a(fishFromInventory - playerData6.getFishFromTank(vVar19.f326a));
                    this.b.get().a();
                    return;
                }
            }
            manageTankActivity.p.a(6);
            PlayerData playerData7 = manageTankActivity.x;
            vVar11 = manageTankActivity.J;
            int fishFromInventory2 = playerData7.getFishFromInventory(vVar11.f326a);
            PlayerData playerData8 = manageTankActivity.x;
            vVar12 = manageTankActivity.J;
            if (fishFromInventory2 - playerData8.getFishFromTank(vVar12.f326a) > 0) {
                this.b.get().a(2);
                return;
            }
            return;
        }
        if (view.getId() == 3008) {
            manageTankActivity.K = (com.bionicpanda.aquapets.widgets.m) view.getParent().getParent();
            mVar2 = manageTankActivity.K;
            manageTankActivity.J = mVar2.f388a;
            PlayerData playerData9 = manageTankActivity.x;
            vVar4 = manageTankActivity.J;
            if (playerData9.isFishInTank(vVar4.f326a)) {
                manageTankActivity.p.a(26);
                PlayerData playerData10 = manageTankActivity.x;
                vVar5 = manageTankActivity.J;
                String str2 = vVar5.f326a;
                vVar6 = manageTankActivity.J;
                playerData10.removeFishFromTank(str2, vVar6.s);
                mVar3 = manageTankActivity.K;
                PlayerData playerData11 = manageTankActivity.x;
                vVar7 = manageTankActivity.J;
                mVar3.b(playerData11.getFishFromTank(vVar7.f326a));
                mVar4 = manageTankActivity.K;
                PlayerData playerData12 = manageTankActivity.x;
                vVar8 = manageTankActivity.J;
                int fishFromInventory3 = playerData12.getFishFromInventory(vVar8.f326a);
                PlayerData playerData13 = manageTankActivity.x;
                vVar9 = manageTankActivity.J;
                mVar4.a(fishFromInventory3 - playerData13.getFishFromTank(vVar9.f326a));
                this.b.get().a();
                return;
            }
            manageTankActivity.p.a(6);
            return;
        }
        if (view.getId() == 1051) {
            manageTankActivity.K = (com.bionicpanda.aquapets.widgets.m) view.getParent().getParent();
            mVar = manageTankActivity.K;
            manageTankActivity.J = mVar.f388a;
            PlayerData playerData14 = manageTankActivity.x;
            vVar = manageTankActivity.J;
            if (playerData14.playerHasFish(vVar.f326a)) {
                vVar2 = manageTankActivity.J;
                if (!vVar2.r.equalsIgnoreCase("rare")) {
                    vVar3 = manageTankActivity.J;
                    if (!vVar3.r.equalsIgnoreCase("legendary")) {
                        this.b.get().c();
                        return;
                    }
                }
                this.b.get().a(5);
                return;
            }
            manageTankActivity.p.a(6);
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return false;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i) {
        return false;
    }
}
