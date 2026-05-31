package com.bionicpanda.aquapets.activity;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.bionicpanda.aquapets.utilities.BPApplication;
import java.util.ArrayList;

/* loaded from: classes.dex */
class FishAchievementFishAdapter extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    private Context f237a;

    public FishAchievementFishAdapter(Context context) {
        this.f237a = context;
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
        ArrayList arrayList2;
        ArrayList arrayList3;
        if (view != null) {
            arrayList = FishAchievementActivity.H;
            ((com.bionicpanda.aquapets.widgets.AchievementRowWidget) view).a((com.bionicpanda.aquapets.game.PlayerAchievementDefinition) arrayList.get(i), this.f237a);
            return view;
        }
        StringBuilder append = new StringBuilder().append("FISH SORT LIST ");
        arrayList2 = FishAchievementActivity.J;
        com.bionicpanda.aquapets.utilities.LogUtil.a(append.append(arrayList2.size()).toString(), new Object[0]);
        Context context = this.f237a;
        arrayList3 = FishAchievementActivity.H;
        return new com.bionicpanda.aquapets.widgets.AchievementRowWidget(context, (com.bionicpanda.aquapets.game.PlayerAchievementDefinition) arrayList3.get(i), BPApplication.b());
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList;
        arrayList = FishAchievementActivity.H;
        return arrayList.size();
    }
}
