package com.bionicpanda.aquapets.activity;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.bionicpanda.aquapets.utilities.BPApplication;
import java.util.ArrayList;

/* loaded from: classes.dex */
class FishopediaFishListAdapter extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    private final Context f238a;

    public ScreenshotCaptureCallback(Context context) {
        this.f238a = context;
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
            arrayList = FishAchievementActivity.J;
            ((com.bionicpanda.aquapets.widgets.FishopediaRowWidget) view).a((com.bionicpanda.aquapets.game.FishDefinition) arrayList.get(i), this.f238a);
            return view;
        }
        StringBuilder append = new StringBuilder().append("FISH SORT LIST ");
        arrayList2 = FishAchievementActivity.J;
        com.bionicpanda.aquapets.utilities.LogUtil.a(append.append(arrayList2.size()).toString(), new Object[0]);
        Context context = this.f238a;
        arrayList3 = FishAchievementActivity.J;
        return new com.bionicpanda.aquapets.widgets.FishopediaRowWidget(context, (com.bionicpanda.aquapets.game.FishDefinition) arrayList3.get(i), BPApplication.b());
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList;
        arrayList = FishAchievementActivity.J;
        return arrayList.size();
    }
}
