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
class ManageTankFishAdapter extends BaseAdapter implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    WeakReference<Context> f251a;
    WeakReference<ManageTankActivity> b;

    public ManageTankFishAdapter(Context context, ManageTankActivity manageTankActivity) {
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
            ((com.bionicpanda.aquapets.widgets.TankManageFishRowWidget) view).a((com.bionicpanda.aquapets.game.FishDefinition) arrayList.get(i), this.f251a.get());
            view2 = view;
        } else {
            StringBuilder append = new StringBuilder().append("FISH SORT LIST ");
            arrayList2 = this.b.get().H;
            com.bionicpanda.aquapets.utilities.LogUtil.a(append.append(arrayList2.size()).toString(), new Object[0]);
            Context context = this.f251a.get();
            arrayList3 = this.b.get().H;
            view2 = new com.bionicpanda.aquapets.widgets.TankManageFishRowWidget(context, (com.bionicpanda.aquapets.game.FishDefinition) arrayList3.get(i), BPApplication.b());
        }
        ((com.bionicpanda.aquapets.widgets.TankManageFishRowWidget) view2).a().setOnClickListener(this);
        ((com.bionicpanda.aquapets.widgets.TankManageFishRowWidget) view2).b().setOnClickListener(this);
        ((com.bionicpanda.aquapets.widgets.TankManageFishRowWidget) view2).c().setOnClickListener(this);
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
        com.bionicpanda.aquapets.widgets.TankManageFishRowWidget mVar;
        com.bionicpanda.aquapets.game.FishDefinition vVar;
        com.bionicpanda.aquapets.game.FishDefinition vVar2;
        com.bionicpanda.aquapets.game.FishDefinition vVar3;
        com.bionicpanda.aquapets.widgets.TankManageFishRowWidget mVar2;
        com.bionicpanda.aquapets.game.FishDefinition vVar4;
        com.bionicpanda.aquapets.game.FishDefinition vVar5;
        com.bionicpanda.aquapets.game.FishDefinition vVar6;
        com.bionicpanda.aquapets.widgets.TankManageFishRowWidget mVar3;
        com.bionicpanda.aquapets.game.FishDefinition vVar7;
        com.bionicpanda.aquapets.widgets.TankManageFishRowWidget mVar4;
        com.bionicpanda.aquapets.game.FishDefinition vVar8;
        com.bionicpanda.aquapets.game.FishDefinition vVar9;
        com.bionicpanda.aquapets.widgets.TankManageFishRowWidget mVar5;
        com.bionicpanda.aquapets.game.FishDefinition vVar10;
        com.bionicpanda.aquapets.game.FishDefinition vVar11;
        com.bionicpanda.aquapets.game.FishDefinition vVar12;
        com.bionicpanda.aquapets.game.FishDefinition vVar13;
        com.bionicpanda.aquapets.game.FishDefinition vVar14;
        com.bionicpanda.aquapets.game.FishDefinition vVar15;
        com.bionicpanda.aquapets.game.FishDefinition vVar16;
        com.bionicpanda.aquapets.widgets.TankManageFishRowWidget mVar6;
        com.bionicpanda.aquapets.game.FishDefinition vVar17;
        com.bionicpanda.aquapets.widgets.TankManageFishRowWidget mVar7;
        com.bionicpanda.aquapets.game.FishDefinition vVar18;
        com.bionicpanda.aquapets.game.FishDefinition vVar19;
        com.bionicpanda.aquapets.utilities.LogUtil.a(PlayerData.csf + view.getId(), new Object[0]);
        ManageTankActivity manageTankActivity = this.b.get();
        if (view.getId() == 3000) {
            manageTankActivity.K = (com.bionicpanda.aquapets.widgets.TankManageFishRowWidget) view.getParent().getParent();
            mVar5 = manageTankActivity.K;
            manageTankActivity.J = mVar5.f388a;
            int tankContentsSize = manageTankActivity.x.getTankContentsSize();
            vVar10 = manageTankActivity.J;
            if (tankContentsSize + vVar10.displaySize <= manageTankActivity.x.getMaxTank()) {
                PlayerData playerData = manageTankActivity.x;
                vVar13 = manageTankActivity.J;
                int fishFromTank = playerData.getFishFromTank(vVar13.id);
                PlayerData playerData2 = manageTankActivity.x;
                vVar14 = manageTankActivity.J;
                if (fishFromTank < playerData2.getFishFromInventory(vVar14.id)) {
                    manageTankActivity.p.a(25);
                    PlayerData playerData3 = manageTankActivity.x;
                    vVar15 = manageTankActivity.J;
                    String str = vVar15.id;
                    vVar16 = manageTankActivity.J;
                    playerData3.addFishToTank(str, 1, vVar16.displaySize);
                    mVar6 = manageTankActivity.K;
                    PlayerData playerData4 = manageTankActivity.x;
                    vVar17 = manageTankActivity.J;
                    mVar6.b(playerData4.getFishFromTank(vVar17.id));
                    mVar7 = manageTankActivity.K;
                    PlayerData playerData5 = manageTankActivity.x;
                    vVar18 = manageTankActivity.J;
                    int fishFromInventory = playerData5.getFishFromInventory(vVar18.id);
                    PlayerData playerData6 = manageTankActivity.x;
                    vVar19 = manageTankActivity.J;
                    mVar7.a(fishFromInventory - playerData6.getFishFromTank(vVar19.id));
                    this.b.get().a();
                    return;
                }
            }
            manageTankActivity.p.a(6);
            PlayerData playerData7 = manageTankActivity.x;
            vVar11 = manageTankActivity.J;
            int fishFromInventory2 = playerData7.getFishFromInventory(vVar11.id);
            PlayerData playerData8 = manageTankActivity.x;
            vVar12 = manageTankActivity.J;
            if (fishFromInventory2 - playerData8.getFishFromTank(vVar12.id) > 0) {
                this.b.get().a(2);
                return;
            }
            return;
        }
        if (view.getId() == 3008) {
            manageTankActivity.K = (com.bionicpanda.aquapets.widgets.TankManageFishRowWidget) view.getParent().getParent();
            mVar2 = manageTankActivity.K;
            manageTankActivity.J = mVar2.f388a;
            PlayerData playerData9 = manageTankActivity.x;
            vVar4 = manageTankActivity.J;
            if (playerData9.isFishInTank(vVar4.id)) {
                manageTankActivity.p.a(26);
                PlayerData playerData10 = manageTankActivity.x;
                vVar5 = manageTankActivity.J;
                String str2 = vVar5.id;
                vVar6 = manageTankActivity.J;
                playerData10.removeFishFromTank(str2, vVar6.displaySize);
                mVar3 = manageTankActivity.K;
                PlayerData playerData11 = manageTankActivity.x;
                vVar7 = manageTankActivity.J;
                mVar3.b(playerData11.getFishFromTank(vVar7.id));
                mVar4 = manageTankActivity.K;
                PlayerData playerData12 = manageTankActivity.x;
                vVar8 = manageTankActivity.J;
                int fishFromInventory3 = playerData12.getFishFromInventory(vVar8.id);
                PlayerData playerData13 = manageTankActivity.x;
                vVar9 = manageTankActivity.J;
                mVar4.a(fishFromInventory3 - playerData13.getFishFromTank(vVar9.id));
                this.b.get().a();
                return;
            }
            manageTankActivity.p.a(6);
            return;
        }
        if (view.getId() == 1051) {
            manageTankActivity.K = (com.bionicpanda.aquapets.widgets.TankManageFishRowWidget) view.getParent().getParent();
            mVar = manageTankActivity.K;
            manageTankActivity.J = mVar.f388a;
            PlayerData playerData14 = manageTankActivity.x;
            vVar = manageTankActivity.J;
            if (playerData14.playerHasFish(vVar.id)) {
                vVar2 = manageTankActivity.J;
                if (!vVar2.rarity.equalsIgnoreCase("rare")) {
                    vVar3 = manageTankActivity.J;
                    if (!vVar3.rarity.equalsIgnoreCase("legendary")) {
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
