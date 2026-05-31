package com.bionicpanda.aquapets.activity;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.utilities.BPApplication;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
class CategoryFishAchievementAdapter extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    private Context f240a;

    public CategoryFishAchievementAdapter(Context context) {
        this.f240a = context;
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
        ArrayList arrayList4;
        if (view == null) {
            Context context = this.f240a;
            HashMap<String, com.bionicpanda.aquapets.game.FishDefinition> hashMap = FishAchievementActivity.b;
            arrayList3 = FishAchievementActivity.E;
            com.bionicpanda.aquapets.game.FishDefinition vVar = hashMap.get(((com.bionicpanda.aquapets.game.CategoryFishRequirement) arrayList3.get(i)).fishId);
            PlayerData b = BPApplication.b();
            arrayList4 = FishAchievementActivity.E;
            return new com.bionicpanda.aquapets.widgets.CategoryFishRowWidget(context, vVar, b, (com.bionicpanda.aquapets.game.CategoryFishRequirement) arrayList4.get(i));
        }
        HashMap<String, com.bionicpanda.aquapets.game.FishDefinition> hashMap2 = FishAchievementActivity.b;
        arrayList = FishAchievementActivity.E;
        com.bionicpanda.aquapets.game.FishDefinition vVar2 = hashMap2.get(((com.bionicpanda.aquapets.game.CategoryFishRequirement) arrayList.get(i)).fishId);
        Context context2 = this.f240a;
        arrayList2 = FishAchievementActivity.E;
        ((com.bionicpanda.aquapets.widgets.CategoryFishRowWidget) view).a(vVar2, context2, (com.bionicpanda.aquapets.game.CategoryFishRequirement) arrayList2.get(i));
        return view;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList;
        arrayList = FishAchievementActivity.E;
        return arrayList.size();
    }
}
