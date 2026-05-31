package com.bionicpanda.aquapets.activity;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.bionicpanda.aquapets.utilities.BPApplication;
import java.util.ArrayList;

/* loaded from: classes.dex */
class AchievementGiftAdapter extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    private Activity f239a;

    public AchievementGiftAdapter(Activity activity) {
        this.f239a = activity;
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
        if (view == null) {
            Activity activity = this.f239a;
            arrayList2 = FishAchievementActivity.D;
            return new com.bionicpanda.aquapets.widgets.CategoryRowWidget(activity, (com.bionicpanda.aquapets.game.CategoryAchievementDefinition) arrayList2.get(i), BPApplication.b());
        }
        arrayList = FishAchievementActivity.D;
        ((com.bionicpanda.aquapets.widgets.CategoryRowWidget) view).a((com.bionicpanda.aquapets.game.CategoryAchievementDefinition) arrayList.get(i), this.f239a);
        return view;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList;
        arrayList = FishAchievementActivity.D;
        return arrayList.size();
    }
}
