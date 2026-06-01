package com.bionicpanda.aquapets.activity;

import android.graphics.PorterDuff;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.bionicpanda.aquapets.utilities.BPListActivity;
import com.bionicpanda.aquapets.utilities.StringUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class InviteContactListAdapter extends BaseAdapter implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    protected ArrayList<com.bionicpanda.aquapets.game.InviteContact> f246a;
    protected WeakReference<BPListActivity> b;
    protected com.bionicpanda.aquapets.game.InviteContact c;
    protected View d;

    public InviteContactListAdapter(BPListActivity bPListActivity, ArrayList<com.bionicpanda.aquapets.game.InviteContact> arrayList) {
        this.b = new WeakReference<>(bPListActivity);
        this.f246a = arrayList;
    }

    public void a(ArrayList<com.bionicpanda.aquapets.game.InviteContact> arrayList) {
        a();
        this.f246a = arrayList;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f246a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.f246a.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        BPListActivity bPListActivity = this.b.get();
        com.bionicpanda.aquapets.game.InviteContact oVar = this.f246a.get(i);
        if (view == null) {
            view = ((LayoutInflater) bPListActivity.getSystemService("layout_inflater")).inflate(R.layout.contactwidget, (ViewGroup) null);
        }
        if (oVar.e()) {
            ((ImageView) view.findViewById(R.id.imageContact)).setImageResource(R.drawable.icon_facebook);
            ((ImageView) view.findViewById(R.id.imageContact)).setVisibility(8);
        } else if (!com.bionicpanda.aquapets.utilities.StringUtil.a(oVar.d())) {
            ((ImageView) view.findViewById(R.id.imageContact)).setImageResource(R.drawable.icon_contact_email);
        } else if (!com.bionicpanda.aquapets.utilities.StringUtil.a(oVar.c())) {
            ((ImageView) view.findViewById(R.id.imageContact)).setImageResource(R.drawable.icon_contact_phone);
        }
        ((TextView) view.findViewById(R.id.textContactName)).setText(oVar.b());
        ((TextView) view.findViewById(R.id.textContactName)).setTypeface(BPApplication.a());
        ((TextView) view.findViewById(R.id.textContactName)).setTextSize(this.b.get().getResources().getDimension(R.dimen.standard_itemName_font_size));
        if (!((GiftingActivity) this.b.get()).a(oVar)) {
            ((TextView) view.findViewById(R.id.textContactName)).setTextColor(-7829368);
            ((ImageView) view.findViewById(R.id.imageCheckboxBG)).setColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
        } else {
            ((TextView) view.findViewById(R.id.textContactName)).setTextColor(-1);
            ((ImageView) view.findViewById(R.id.imageCheckboxBG)).setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
        }
        ((ImageView) view.findViewById(R.id.imageCheck)).setVisibility(oVar.equals(this.c) ? 0 : 4);
        view.setId(i);
        view.setOnClickListener(this);
        return view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        boolean z;
        GiftingActivity giftingActivity = (GiftingActivity) this.b.get();
        i = GiftingActivity.M;
        if (i == 0) {
            z = giftingActivity.K;
            if (!z) {
                com.bionicpanda.aquapets.game.InviteContact oVar = this.f246a.get(view.getId());
                if (!giftingActivity.a(oVar)) {
                    giftingActivity.showDialog(7);
                    return;
                }
                if (this.c != null) {
                    ((ImageView) this.d.findViewById(R.id.imageCheck)).setVisibility(4);
                }
                if (oVar.equals(this.c)) {
                    this.d = null;
                    this.c = null;
                } else {
                    ((ImageView) view.findViewById(R.id.imageCheck)).setVisibility(0);
                    this.d = view;
                    this.c = oVar;
                }
            }
        }
    }

    public void a() {
        if (this.c != null) {
            ((ImageView) this.d.findViewById(R.id.imageCheck)).setVisibility(4);
            this.d = null;
            this.c = null;
        }
    }

    public com.bionicpanda.aquapets.game.InviteContact b() {
        return this.c;
    }
}
