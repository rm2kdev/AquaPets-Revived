package com.bionicpanda.aquapets.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.FishDefinition;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.facebook.widget.PlacePickerFragment;
import com.flurry.org.codehaus.jackson.util.BufferRecycler;

/* loaded from: classes.dex */
public class InventoryFishRowWidget extends RelativeLayout {

    /* renamed from: a, reason: collision with root package name */
    public FishDefinition f386a;
    private ImageView b;
    private ImageView c;
    private TextView d;
    private RelativeLayout e;

    public ImageView a() {
        return this.b;
    }

    public InventoryFishRowWidget(Context context, FishDefinition vVar, PlayerData playerData, int i) {
        super(context);
        this.f386a = vVar;
        Resources resources = context.getResources();
        new RelativeLayout.LayoutParams(-2, -2);
        this.e = new RelativeLayout(context);
        this.e.setId(ScreenshotCaptureCallback + PlacePickerFragment.DEFAULT_RADIUS_IN_METERS);
        this.e.setSoundEffectsEnabled(false);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(5);
        layoutParams.addRule(15);
        this.b = new ImageView(context);
        this.b.setImageResource(R.drawable.icon_blue_shop_square);
        this.b.setId(BufferRecycler.DEFAULT_WRITE_CONCAT_BUFFER_LEN);
        this.b.setSoundEffectsEnabled(false);
        this.e.addView(this.b, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(14);
        layoutParams2.addRule(15);
        this.c = new ImageView(context);
        this.c.setImageResource(resources.getIdentifier(vVar.iconName, "drawable", context.getPackageName()));
        this.c.setSoundEffectsEnabled(false);
        this.e.addView(this.c, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        addView(this.e, layoutParams3);
        this.d = new TextView(context);
        this.d.setTypeface(BPApplication.a());
        this.d.setTextSize(resources.getDimension(R.dimen.standard_buyText_font_size));
        this.d.setTextColor(-1);
        this.d.setText(vVar.name);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(14);
        layoutParams4.addRule(15);
        layoutParams4.addRule(1, this.e.getId());
        addView(this.d, layoutParams4);
    }
}
