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
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class FriendProfileListAdapter extends BaseAdapter implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    protected ArrayList<com.bionicpanda.aquapets.game.FriendProfile> f247a;
    protected WeakReference<BPListActivity> b;
    protected View c;
    protected com.bionicpanda.aquapets.game.FriendProfile d;

    public FishIdComparator(BPListActivity bPListActivity, ArrayList<com.bionicpanda.aquapets.game.FriendProfile> arrayList) {
        this.f247a = arrayList;
        this.b = new WeakReference<>(bPListActivity);
    }

    public void a(ArrayList<com.bionicpanda.aquapets.game.FriendProfile> arrayList) {
        a();
        this.f247a = arrayList;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f247a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.f247a.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        com.bionicpanda.aquapets.game.FriendProfile adVar = this.f247a.get(i);
        BPListActivity bPListActivity = this.b.get();
        if (view == null) {
            view = ((LayoutInflater) bPListActivity.getSystemService("layout_inflater")).inflate(R.layout.friendlistwidget, (ViewGroup) null);
        }
        int identifier = bPListActivity.getResources().getIdentifier(adVar.c(), "drawable", bPListActivity.getPackageName());
        int i2 = identifier == 0 ? R.drawable.fish_icon_silhouette : identifier;
        GiftingActivity giftingActivity = (GiftingActivity) this.b.get();
        ((TextView) view.findViewById(R.id.textFriendName)).setText(adVar.a());
        ((TextView) view.findViewById(R.id.textFriendName)).setTypeface(BPApplication.a());
        ((TextView) view.findViewById(R.id.textFriendName)).setTextSize(bPListActivity.getResources().getDimension(R.dimen.standard_itemName_font_size));
        ((ImageView) view.findViewById(R.id.imageFriendIcon)).setImageResource(i2);
        if (!giftingActivity.a(adVar)) {
            ((TextView) view.findViewById(R.id.textFriendName)).setTextColor(-7829368);
            ((ImageView) view.findViewById(R.id.imageCheckboxBG)).setColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
            ((ImageView) view.findViewById(R.id.imageFriendIcon)).setColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
        } else {
            ((TextView) view.findViewById(R.id.textFriendName)).setTextColor(-1);
            ((ImageView) view.findViewById(R.id.imageCheckboxBG)).setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
            ((ImageView) view.findViewById(R.id.imageFriendIcon)).setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
        }
        ((ImageView) view.findViewById(R.id.imageCheck)).setVisibility(adVar.equals(this.d) ? 0 : 4);
        view.setId(i);
        view.setOnClickListener(this);
        return view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        i = GiftingActivity.M;
        if (ScreenshotCaptureCallback == 0) {
            com.bionicpanda.aquapets.game.FriendProfile adVar = this.f247a.get(view.getId());
            GiftingActivity giftingActivity = (GiftingActivity) this.b.get();
            if (!giftingActivity.a(adVar)) {
                giftingActivity.showDialog(7);
                return;
            }
            if (this.d != null) {
                ((ImageView) this.c.findViewById(R.id.imageCheck)).setVisibility(4);
            }
            if (adVar.equals(this.d)) {
                this.c = null;
                this.d = null;
            } else {
                ((ImageView) view.findViewById(R.id.imageCheck)).setVisibility(0);
                this.c = view;
                this.d = adVar;
            }
        }
    }

    public void a() {
        if (this.d != null) {
            ((ImageView) this.c.findViewById(R.id.imageCheck)).setVisibility(4);
            this.c = null;
            this.d = null;
        }
    }

    public com.bionicpanda.aquapets.game.FriendProfile b() {
        return this.d;
    }
}
