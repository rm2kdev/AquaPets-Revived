package com.bionicpanda.aquapets.activity;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import com.bionicpanda.aquapets.utilities.BPApplication;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
class SocialFriendListAdapter extends BaseAdapter implements View.OnClickListener, AbsListView.OnScrollListener {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference<SocialActivity> f225a;

    public SocialFriendListAdapter(SocialActivity socialActivity) {
        this.f225a = new WeakReference<>(socialActivity);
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
        SocialActivity socialActivity = this.f225a.get();
        if (view == null) {
            Context applicationContext = socialActivity.getApplicationContext();
            arrayList2 = socialActivity.ax;
            view2 = new com.bionicpanda.aquapets.widgets.FriendRowWidget(applicationContext, (com.bionicpanda.aquapets.game.FriendProfile) arrayList2.get(i), socialActivity.f, i);
        } else {
            arrayList = socialActivity.ax;
            ((com.bionicpanda.aquapets.widgets.FriendRowWidget) view).a((com.bionicpanda.aquapets.game.FriendProfile) arrayList.get(i), socialActivity.getApplicationContext());
            view2 = view;
        }
        ((com.bionicpanda.aquapets.widgets.FriendRowWidget) view2).a().setOnClickListener(this);
        ((com.bionicpanda.aquapets.widgets.FriendRowWidget) view2).c().setOnClickListener(this);
        ((com.bionicpanda.aquapets.widgets.FriendRowWidget) view2).b().setOnClickListener(this);
        return view2;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList;
        arrayList = this.f225a.get().ax;
        return arrayList.size();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.bionicpanda.aquapets.game.FriendProfile adVar;
        com.bionicpanda.aquapets.game.FriendProfile adVar2;
        com.bionicpanda.aquapets.game.FriendProfile adVar3;
        com.bionicpanda.aquapets.game.FriendProfile adVar4;
        SocialActivity socialActivity = this.f225a.get();
        com.bionicpanda.aquapets.game.FriendProfile unused = SocialActivity.aw = ((com.bionicpanda.aquapets.widgets.FriendRowWidget) view.getParent()).f385a;
        if (view.getId() == 5000) {
            adVar4 = SocialActivity.aw;
            socialActivity.a(adVar4.a());
            return;
        }
        if (view.getId() == 7000) {
            adVar2 = SocialActivity.aw;
            boolean f = adVar2.f();
            BPApplication bPApplication = (BPApplication) socialActivity.getApplication();
            adVar3 = SocialActivity.aw;
            com.bionicpanda.aquapets.servercommunication.ApiClient.b(bPApplication, socialActivity, adVar3.a(), !f);
            ((com.bionicpanda.aquapets.widgets.FriendRowWidget) view.getParent()).a(socialActivity.getApplicationContext(), ScreenshotHelper ? false : true);
            return;
        }
        if (view.getId() == 8000) {
            adVar = SocialActivity.aw;
            socialActivity.b(adVar.a());
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
    }
}
