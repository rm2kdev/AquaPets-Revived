package com.bionicpanda.aquapets.game;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.utilities.BPApplication;
import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
public class FishingCatchState implements Comparable<FishingCatchState> {

    /* renamed from: a, reason: collision with root package name */
    protected String f262a;
    protected String b;
    protected int d;
    protected String i;
    protected int j;
    protected FishingRodState c = FishingRodState.UNKNOWN;
    protected int e = -1;
    protected int f = 1;
    protected boolean g = false;
    protected boolean h = false;
    protected int k = -1;

    public void a(String str) {
        this.f262a = str;
    }

    public String a() {
        return this.f262a;
    }

    public void b(String str) {
        this.b = str;
    }

    public String b() {
        return this.b;
    }

    public void a(FishingRodState fishingRodStateVar) {
        this.c = agVar;
    }

    public FishingRodState c() {
        return this.c;
    }

    public void a(int i) {
        this.d = i;
    }

    public int d() {
        return this.d;
    }

    public void b(int i) {
        this.e = i;
    }

    public int e() {
        return this.e;
    }

    public void c(int i) {
        this.f = i;
    }

    public int f() {
        return this.f;
    }

    public void a(boolean z) {
        this.g = z;
    }

    public boolean g() {
        return this.g;
    }

    public void b(boolean z) {
        this.h = z;
    }

    public boolean h() {
        return this.h;
    }

    public String i() {
        return this.i;
    }

    public void c(String str) {
        this.i = str;
    }

    public int j() {
        return this.j;
    }

    public void d(int i) {
        this.j = i;
    }

    public int k() {
        if (this.i.equalsIgnoreCase("friends")) {
            return this.j;
        }
        return 0;
    }

    public boolean l() {
        return !(this.i.equalsIgnoreCase("coins") || this.i.equalsIgnoreCase("pearls")) || this.j <= 0;
    }

    public void e(int i) {
        this.k = i;
    }

    public String a(BPApplication bPApplication) {
        Resources resources = bPApplication.getResources();
        if (FishingRodState.BAIT.equals(this.c)) {
            BaitDefinition a2 = bPApplication.getBaitCatalog().a("???");
            if (a2 == null) {
                return "???";
            }
            return a2.c;
        }
        if (FishingRodState.FISH.equals(this.c)) {
            v a3 = bPApplication.getFishCatalog().a("???");
            if (a3 == null) {
                return "???";
            }
            return a3.b;
        }
        if (FishingRodState.COIN.equals(this.c)) {
            return resources.getString(R.string.gift_name_coin);
        }
        if (!FishingRodState.PEARL.equals(this.c)) {
            return "???";
        }
        return resources.getString(R.string.gift_name_pearl);
    }

    public boolean m() {
        return (com.bionicpanda.aquapets.utilities.StringUtil.a(this.f262a) || this.e == -1 || this.c == FishingRodState.UNKNOWN) ? false : true;
    }

    public View a(LayoutInflater layoutInflater) {
        View inflate = layoutInflater.inflate(R.layout.giftwidget, (ViewGroup) null);
        ((ImageView) inflate.findViewById(R.id.imageGift)).setImageResource(this.e);
        ((TextView) inflate.findViewById(R.id.textLevel)).setText(PlayerData.csf + this.d);
        ((TextView) inflate.findViewById(R.id.textLevel)).setTypeface(BPApplication.a());
        ((ImageView) inflate.findViewById(R.id.imageSelected)).setVisibility(8);
        ((TextView) inflate.findViewById(R.id.currencyAmount)).setTypeface(BPApplication.a());
        if (this.j <= 0 || this.i.equalsIgnoreCase("friends")) {
            ((TextView) inflate.findViewById(R.id.currencyAmount)).setText("FREE!!");
        } else {
            ((TextView) inflate.findViewById(R.id.currencyAmount)).setText(PlayerData.csf + this.j);
            ((ImageView) inflate.findViewById(R.id.currency_icon)).setImageResource(this.k);
            ((ImageView) inflate.findViewById(R.id.currency_icon)).setVisibility(0);
        }
        if (this.f > 1) {
            ((TextView) inflate.findViewById(R.id.textQuantity)).setText("x" + this.f);
            ((TextView) inflate.findViewById(R.id.textQuantity)).setTypeface(BPApplication.a());
            ((TextView) inflate.findViewById(R.id.textQuantity)).setVisibility(0);
        }
        return inflate;
    }

    public Bitmap a(Resources resources) {
        Bitmap copy = BitmapFactory.decodeResource(resources, R.drawable.icon_blue_shop_square).copy(Bitmap.Config.ARGB_8888, true);
        Bitmap copy2 = BitmapFactory.decodeResource(resources, this.e).copy(Bitmap.Config.ARGB_8888, true);
        Bitmap createBitmap = Bitmap.createBitmap(copy.getWidth(), copy.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawBitmap(copy, new Matrix(), null);
        canvas.drawBitmap(copy2, (copy.getWidth() - copy2.getWidth()) / 2, (copy.getHeight() - copy2.getHeight()) / 2, (Paint) null);
        return createBitmap;
    }

    public byte[] b(Resources resources) {
        Bitmap a2 = a(resources);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        a2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(FishingCatchState afVar) {
        int i = this.d - afVar.d;
        if (ScreenshotCaptureCallback == 0) {
            int i2 = this.i.equalsIgnoreCase("coins") ? 1 : 0;
            if (this.i.equalsIgnoreCase("pearls")) {
                i2 = 2;
            }
            if (this.i.equalsIgnoreCase("friends")) {
                i2 = 3;
            }
            i = i2 - (afVar.i.equalsIgnoreCase("friends") ? 3 : afVar.i.equalsIgnoreCase("pearls") ? 2 : afVar.i.equalsIgnoreCase("coins") ? 1 : 0);
        }
        if (ScreenshotCaptureCallback == 0) {
            i = this.j - afVar.j;
        }
        if (ScreenshotCaptureCallback == 0) {
            i = this.c.compareTo(afVar.c);
        }
        if (ScreenshotCaptureCallback == 0) {
            i = this.b.compareTo(afVar.b);
        }
        if (ScreenshotCaptureCallback == 0) {
            return this.f - afVar.f;
        }
        return i;
    }

    public String toString() {
        return String.format("GIFT: %s, %s, %s (minLevel=%d)", this.f262a, this.c.toString(), this.b, Integer.valueOf(this.d));
    }
}
