package com.bionicpanda.aquapets.activity;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
class TankWallCommentAdapter extends BaseAdapter implements View.OnClickListener, View.OnLongClickListener, AbsListView.OnScrollListener {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference<TankWallActivity> f229a;

    public TankWallCommentAdapter(TankWallActivity tankWallActivity) {
        this.f229a = new WeakReference<>(tankWallActivity);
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
        TankWallActivity tankWallActivity = this.f229a.get();
        if (view == null) {
            Context applicationContext = tankWallActivity.getApplicationContext();
            arrayList2 = tankWallActivity.q;
            view2 = new com.bionicpanda.aquapets.widgets.MessageRowWidget(applicationContext, (com.bionicpanda.aquapets.game.TankWallComment) arrayList2.get(i), i);
        } else {
            Context applicationContext2 = tankWallActivity.getApplicationContext();
            arrayList = tankWallActivity.q;
            ((com.bionicpanda.aquapets.widgets.MessageRowWidget) view).a(applicationContext2, (com.bionicpanda.aquapets.game.TankWallComment) arrayList.get(i), i);
            view2 = view;
        }
        ((com.bionicpanda.aquapets.widgets.MessageRowWidget) view2).a().setOnClickListener(this);
        ((com.bionicpanda.aquapets.widgets.MessageRowWidget) view2).b().setOnLongClickListener(this);
        return view2;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList;
        arrayList = this.f229a.get().q;
        return arrayList.size();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        TankWallActivity tankWallActivity = this.f229a.get();
        if (view.getId() == 1000) {
            tankWallActivity.p = ((com.bionicpanda.aquapets.widgets.MessageRowWidget) view.getParent().getParent()).f391a;
            if (com.bionicpanda.aquapets.servercommunication.SessionState.d().equalsIgnoreCase(tankWallActivity.p.b())) {
                tankWallActivity.a(3);
            } else {
                tankWallActivity.a(1);
            }
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        TankWallActivity tankWallActivity = this.f229a.get();
        if (view.getId() == 2001) {
            tankWallActivity.p = ((com.bionicpanda.aquapets.widgets.MessageRowWidget) view.getParent()).f391a;
            if (com.bionicpanda.aquapets.servercommunication.SessionState.d().equalsIgnoreCase(tankWallActivity.p.b())) {
                tankWallActivity.a(3);
                return false;
            }
            tankWallActivity.a(1);
            return false;
        }
        return false;
    }
}
