package com.bionicpanda.aquapets.widgets;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.game.PlayerData;

/* loaded from: classes.dex */
public class AquaPetsDialog extends Dialog implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    private View f366a;
    private TextView b;
    private TextView c;
    private TextView d;
    private ImageView e;
    private ImageView f;
    private Button g;
    private Button h;
    private AquaPetsDialog i;
    private DialogInterface.OnClickListener j;
    private DialogInterface.OnClickListener k;
    private ImageView l;
    private ImageView m;
    private ImageView n;
    private DialogInterface.OnClickListener o;
    private DialogInterface.OnClickListener p;
    private RelativeLayout q;
    private RelativeLayout r;
    private RelativeLayout s;
    private RelativeLayout t;
    private DialogInterface.OnClickListener u;
    private DialogInterface.OnClickListener v;
    private DialogInterface.OnClickListener w;
    private DialogInterface.OnClickListener x;
    private EditText y;
    private DialogInterface.OnClickListener z;

    public AquaPetsDialog(Context context, int i) {
        super(context, i);
        this.i = this;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("DISMISSING DIALOG", new Object[0]);
        dismiss();
    }

    public void a(String str) {
        this.c.setText(str);
    }

    public void a(int i) {
        this.c.setTextColor(i);
    }

    public void b(String str) {
        this.b.setText(str);
    }

    public void b(int i) {
        this.b.setTextColor(i);
    }

    public void c(String str) {
        this.d.setText(str);
    }

    public void a(boolean z) {
        if (z) {
            this.f.setOnClickListener(this);
            this.f.setVisibility(0);
        } else {
            this.f366a.setOnClickListener(this);
            this.f.setVisibility(8);
        }
    }

    public void a(String str, DialogInterface.OnClickListener onClickListener) {
        if (this.g != null) {
            if (str == null) {
                this.g.setVisibility(4);
                return;
            }
            this.g.setText(str);
            this.k = onClickListener;
            if (onClickListener != null) {
                this.g.setOnClickListener(new View.OnClickListener() { // from class: com.bionicpanda.aquapets.widgets.AquaPetsDialog.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        AquaPetsDialog.this.k.onClick(AquaPetsDialog.this.i, -2);
                    }
                });
            } else {
                this.g.setOnClickListener(null);
            }
        }
    }

    public void b(String str, DialogInterface.OnClickListener onClickListener) {
        if (this.h != null) {
            if (str == null) {
                this.h.setVisibility(4);
                return;
            }
            this.h.setText(str);
            this.j = onClickListener;
            if (onClickListener != null) {
                this.h.setOnClickListener(new View.OnClickListener() { // from class: com.bionicpanda.aquapets.widgets.AquaPetsDialog.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        AquaPetsDialog.this.j.onClick(AquaPetsDialog.this.i, -1);
                    }
                });
            } else {
                this.h.setOnClickListener(null);
            }
        }
    }

    public void c(String str, DialogInterface.OnClickListener onClickListener) {
        if (this.y != null) {
            this.y.setText(Html.fromHtml("<small><i>" + str + "</i></small>"));
            this.y.setTextColor(-7829368);
            this.z = onClickListener;
            if (onClickListener != null) {
                this.y.setOnClickListener(new View.OnClickListener() { // from class: com.bionicpanda.aquapets.widgets.AquaPetsDialog.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        AquaPetsDialog.this.y.setText(PlayerData.csf);
                        AquaPetsDialog.this.z.onClick(AquaPetsDialog.this.i, -3);
                    }
                });
            }
        }
    }

    public String a() {
        return this.y.getText().toString();
    }

    public void a(Drawable drawable) {
        drawable.setColorFilter(null);
        this.e.setColorFilter((ColorFilter) null);
        this.e.setBackgroundDrawable(drawable);
    }

    public void b(boolean z) {
        if (z) {
            this.q.setVisibility(8);
        } else {
            this.q.setVisibility(0);
        }
    }

    public void a(Boolean bool) {
        if (!bool.booleanValue()) {
            this.n.setVisibility(8);
        } else {
            this.n.setVisibility(0);
        }
    }

    public void c(int i) {
        int intrinsicHeight = this.e.getBackground().getIntrinsicHeight();
        int intrinsicWidth = this.e.getBackground().getIntrinsicWidth();
        if (intrinsicHeight > intrinsicWidth) {
            this.e.setMinimumWidth((intrinsicWidth * i) / intrinsicHeight);
            this.e.setMinimumHeight(i);
        } else {
            this.e.setMinimumWidth(i);
            this.e.setMinimumHeight((intrinsicHeight * i) / intrinsicWidth);
        }
    }
}
