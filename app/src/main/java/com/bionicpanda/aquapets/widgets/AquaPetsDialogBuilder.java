package com.bionicpanda.aquapets.widgets;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.utilities.BPApplication;

/* loaded from: classes.dex */
public class AquaPetsDialogBuilder {
    private boolean A;

    /* renamed from: a, reason: collision with root package name */
    AquaPetsDialog f370a;
    private Context b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private View k;
    private Drawable l;
    private DialogInterface.OnClickListener m;
    private DialogInterface.OnClickListener n;
    private DialogInterface.OnClickListener o;
    private DialogInterface.OnClickListener p;
    private DialogInterface.OnClickListener q;
    private DialogInterface.OnClickListener r;
    private DialogInterface.OnClickListener s;
    private DialogInterface.OnClickListener t;
    private DialogInterface.OnClickListener u;
    private boolean y;
    private boolean z;
    private Boolean i = false;
    private Boolean j = false;
    private int v = 0;
    private int w = -1;
    private int x = -1;

    public AquaPetsDialogBuilder(Context context) {
        this.b = context;
    }

    public AquaPetsDialogBuilder a(String str) {
        this.e = str;
        return this;
    }

    public AquaPetsDialogBuilder a(Drawable drawable) {
        this.l = drawable;
        return this;
    }

    public AquaPetsDialogBuilder a(int i) {
        this.c = (String) this.b.getText(i);
        return this;
    }

    public AquaPetsDialogBuilder b(int i) {
        this.v = i;
        return this;
    }

    public AquaPetsDialogBuilder b(String str) {
        this.c = str;
        return this;
    }

    public AquaPetsDialogBuilder c(int i) {
        this.x = i;
        return this;
    }

    public AquaPetsDialogBuilder c(String str) {
        this.d = str;
        return this;
    }

    public AquaPetsDialogBuilder d(int i) {
        this.w = i;
        return this;
    }

    public AquaPetsDialogBuilder a(Boolean bool) {
        this.i = bool;
        return this;
    }

    public AquaPetsDialogBuilder a(String str, DialogInterface.OnClickListener onClickListener) {
        this.f = str;
        this.m = onClickListener;
        return this;
    }

    public AquaPetsDialogBuilder b(String str, DialogInterface.OnClickListener onClickListener) {
        this.g = str;
        this.n = onClickListener;
        return this;
    }

    public AquaPetsDialogBuilder a(DialogInterface.OnClickListener onClickListener) {
        this.o = onClickListener;
        return this;
    }

    public AquaPetsDialogBuilder b(DialogInterface.OnClickListener onClickListener) {
        this.p = onClickListener;
        return this;
    }

    public AquaPetsDialogBuilder c(DialogInterface.OnClickListener onClickListener) {
        this.q = onClickListener;
        return this;
    }

    public AquaPetsDialogBuilder d(DialogInterface.OnClickListener onClickListener) {
        this.r = onClickListener;
        return this;
    }

    public AquaPetsDialogBuilder e(DialogInterface.OnClickListener onClickListener) {
        this.s = onClickListener;
        return this;
    }

    public AquaPetsDialogBuilder f(DialogInterface.OnClickListener onClickListener) {
        this.t = onClickListener;
        return this;
    }

    public AquaPetsDialogBuilder c(String str, DialogInterface.OnClickListener onClickListener) {
        this.h = str;
        this.u = onClickListener;
        return this;
    }

    public AquaPetsDialogBuilder a(boolean z, boolean z2, boolean z3) {
        this.y = z;
        this.z = z2;
        this.A = z3;
        return this;
    }

    public AquaPetsDialog a() {
        View view;
        View view2;
        View view3;
        View view4;
        View view5;
        View view6;
        View view7;
        View view8;
        View view9;
        View view10;
        View view11;
        View view12;
        View view13;
        RelativeLayout relativeLayout;
        RelativeLayout relativeLayout2;
        RelativeLayout relativeLayout3;
        RelativeLayout relativeLayout4;
        RelativeLayout relativeLayout5;
        RelativeLayout relativeLayout6;
        View view14;
        View view15;
        View view16;
        View view17;
        View view18;
        ImageView imageView;
        View view19;
        View view20;
        View view21;
        View view22;
        ImageView imageView2;
        View view23;
        View view24;
        TextView textView;
        TextView textView2;
        TextView textView3;
        View view25;
        TextView textView4;
        View view26;
        View view27;
        View view28;
        View view29;
        View view30;
        View view31;
        View view32;
        ImageView imageView3;
        View view33;
        View view34;
        View view35;
        View view36;
        View view37;
        View view38;
        View view39;
        View view40;
        View view41;
        TextView textView5;
        TextView textView6;
        View view42;
        View view43;
        TextView textView7;
        TextView textView8;
        TextView textView9;
        TextView textView10;
        TextView textView11;
        ImageView imageView4;
        ImageView imageView5;
        View view44;
        ImageView imageView6;
        LayoutInflater layoutInflater = (LayoutInflater) this.b.getSystemService("layout_inflater");
        Typeface a2 = BPApplication.a();
        this.f370a = new AquaPetsDialog(this.b, R.style.Dialog);
        switch (this.v) {
            case 1:
                this.f370a.f366a = layoutInflater.inflate(R.layout.aquapets_dialog_dark, (ViewGroup) null);
                break;
            case 2:
                this.f370a.f366a = layoutInflater.inflate(R.layout.aquapets_dialog_brag, (ViewGroup) null);
                view14 = this.f370a.f366a;
                ((TextView) view14.findViewById(R.id.dialog_sub_message)).setTypeface(a2);
                view15 = this.f370a.f366a;
                ((TextView) view15.findViewById(R.id.share_via)).setTypeface(a2);
                AquaPetsDialog bVar = this.f370a;
                view16 = this.f370a.f366a;
                bVar.l = (ImageView) view16.findViewById(R.id.fb_button);
                AquaPetsDialog bVar2 = this.f370a;
                view17 = this.f370a.f366a;
                bVar2.m = (ImageView) view17.findViewById(R.id.twitter_button);
                if (this.o != null) {
                    this.f370a.o = this.o;
                    view20 = this.f370a.f366a;
                    ((ImageView) view20.findViewById(R.id.fb_button)).setOnClickListener(new View.OnClickListener() { // from class: com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view45) {
                            AquaPetsDialogBuilder.this.o.onClick(AquaPetsDialogBuilder.this.f370a, -3);
                        }
                    });
                }
                if (this.p != null) {
                    this.f370a.p = this.p;
                    view19 = this.f370a.f366a;
                    ((ImageView) view19.findViewById(R.id.twitter_button)).setOnClickListener(new View.OnClickListener() { // from class: com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view45) {
                            AquaPetsDialogBuilder.this.p.onClick(AquaPetsDialogBuilder.this.f370a, -3);
                        }
                    });
                }
                AquaPetsDialog bVar3 = this.f370a;
                view18 = this.f370a.f366a;
                bVar3.n = (ImageView) view18.findViewById(R.id.newIcon);
                imageView = this.f370a.n;
                imageView.setVisibility(4);
                break;
            case 3:
                this.f370a.f366a = layoutInflater.inflate(R.layout.aquapets_dialog_tank_wall, (ViewGroup) null);
                AquaPetsDialog bVar4 = this.f370a;
                view2 = this.f370a.f366a;
                bVar4.q = (RelativeLayout) view2.findViewById(R.id.addFriendLayout);
                AquaPetsDialog bVar5 = this.f370a;
                view3 = this.f370a.f366a;
                bVar5.r = (RelativeLayout) view3.findViewById(R.id.visitTankLayout);
                AquaPetsDialog bVar6 = this.f370a;
                view4 = this.f370a.f366a;
                bVar6.s = (RelativeLayout) view4.findViewById(R.id.deleteMsgLayout);
                AquaPetsDialog bVar7 = this.f370a;
                view5 = this.f370a.f366a;
                bVar7.t = (RelativeLayout) view5.findViewById(R.id.blockUserLayout);
                view6 = this.f370a.f366a;
                ((TextView) view6.findViewById(R.id.frnd_text)).setTypeface(a2);
                view7 = this.f370a.f366a;
                ((TextView) view7.findViewById(R.id.tank_text)).setTypeface(a2);
                view8 = this.f370a.f366a;
                ((TextView) view8.findViewById(R.id.delete_text)).setTypeface(a2);
                view9 = this.f370a.f366a;
                ((TextView) view9.findViewById(R.id.block_text)).setTypeface(a2);
                if (!this.y) {
                    if (!this.z) {
                        relativeLayout6 = this.f370a.s;
                        relativeLayout6.setVisibility(8);
                    }
                    relativeLayout5 = this.f370a.t;
                    relativeLayout5.setVisibility(8);
                }
                if (this.z) {
                    relativeLayout2 = this.f370a.q;
                    relativeLayout2.setVisibility(8);
                    relativeLayout3 = this.f370a.r;
                    relativeLayout3.setVisibility(8);
                    relativeLayout4 = this.f370a.t;
                    relativeLayout4.setVisibility(8);
                }
                if (this.A) {
                    relativeLayout = this.f370a.q;
                    relativeLayout.setVisibility(8);
                }
                if (this.q != null) {
                    this.f370a.u = this.q;
                    view13 = this.f370a.f366a;
                    ((ImageView) view13.findViewById(R.id.frnd_button)).setOnClickListener(new View.OnClickListener() { // from class: com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder.3
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view45) {
                            AquaPetsDialogBuilder.this.q.onClick(AquaPetsDialogBuilder.this.f370a, -3);
                        }
                    });
                }
                if (this.r != null) {
                    this.f370a.v = this.r;
                    view12 = this.f370a.f366a;
                    ((ImageView) view12.findViewById(R.id.tank_button)).setOnClickListener(new View.OnClickListener() { // from class: com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder.4
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view45) {
                            AquaPetsDialogBuilder.this.r.onClick(AquaPetsDialogBuilder.this.f370a, -3);
                        }
                    });
                }
                if (this.s != null) {
                    this.f370a.w = this.s;
                    view11 = this.f370a.f366a;
                    ((ImageView) view11.findViewById(R.id.delete_button)).setOnClickListener(new View.OnClickListener() { // from class: com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder.5
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view45) {
                            AquaPetsDialogBuilder.this.s.onClick(AquaPetsDialogBuilder.this.f370a, -3);
                        }
                    });
                }
                if (this.t != null) {
                    this.f370a.x = this.t;
                    view10 = this.f370a.f366a;
                    ((ImageView) view10.findViewById(R.id.block_button)).setOnClickListener(new View.OnClickListener() { // from class: com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder.6
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view45) {
                            AquaPetsDialogBuilder.this.t.onClick(AquaPetsDialogBuilder.this.f370a, -3);
                        }
                    });
                    break;
                }
                break;
            case 4:
                this.f370a.f366a = layoutInflater.inflate(R.layout.aquapets_dialog_note, (ViewGroup) null);
                AquaPetsDialog bVar8 = this.f370a;
                view = this.f370a.f366a;
                bVar8.y = (EditText) view.findViewById(R.id.noteBox);
                this.f370a.y.setText(Html.fromHtml("<small><i>" + this.h + "</i></small>"));
                this.f370a.y.setTextColor(-7829368);
                break;
            default:
                this.f370a.f366a = layoutInflater.inflate(R.layout.aquapets_dialog, (ViewGroup) null);
                AquaPetsDialog bVar9 = this.f370a;
                view44 = this.f370a.f366a;
                bVar9.n = (ImageView) view44.findViewById(R.id.newIcon);
                imageView6 = this.f370a.n;
                imageView6.setVisibility(4);
                break;
        }
        AquaPetsDialog bVar10 = this.f370a;
        view21 = this.f370a.f366a;
        bVar10.f = (ImageView) view21.findViewById(R.id.dialog_closeButton);
        if (this.i.booleanValue()) {
            imageView4 = this.f370a.f;
            imageView4.setOnClickListener(this.f370a);
            imageView5 = this.f370a.f;
            imageView5.setVisibility(0);
        } else {
            view22 = this.f370a.f366a;
            view22.setOnClickListener(this.f370a);
            imageView2 = this.f370a.f;
            imageView2.setVisibility(8);
        }
        AquaPetsDialog bVar11 = this.f370a;
        view23 = this.f370a.f366a;
        bVar11.addContentView(view23, new ViewGroup.LayoutParams(-1, -2));
        AquaPetsDialog bVar12 = this.f370a;
        view24 = this.f370a.f366a;
        bVar12.b = (TextView) view24.findViewById(R.id.dialog_header);
        textView = this.f370a.b;
        textView.setTextColor(this.x);
        textView2 = this.f370a.b;
        textView2.setText(this.c);
        textView3 = this.f370a.b;
        textView3.setTypeface(a2);
        if (this.c.length() <= 0) {
            textView11 = this.f370a.b;
            textView11.setVisibility(8);
        }
        if (this.d != null) {
            AquaPetsDialog bVar13 = this.f370a;
            view42 = this.f370a.f366a;
            bVar13.c = (TextView) view42.findViewById(R.id.dialog_subheader);
            AquaPetsDialog bVar14 = this.f370a;
            view43 = this.f370a.f366a;
            bVar14.c = (TextView) view43.findViewById(R.id.dialog_subheader);
            textView7 = this.f370a.c;
            textView7.setText(this.d);
            textView8 = this.f370a.c;
            textView8.setVisibility(0);
            textView9 = this.f370a.c;
            textView9.setTypeface(a2);
            textView10 = this.f370a.c;
            textView10.setTextColor(this.w);
        } else if (this.k != null) {
            view25 = this.f370a.f366a;
            ((LinearLayout) view25.findViewById(R.id.dialog_subheader)).removeAllViews();
            textView4 = this.f370a.c;
            textView4.setVisibility(8);
            view26 = this.f370a.f366a;
            ((LinearLayout) view26.findViewById(R.id.dialog_subheader)).addView(this.k, new ViewGroup.LayoutParams(-2, -2));
        }
        if (this.e != null) {
            AquaPetsDialog bVar15 = this.f370a;
            view41 = this.f370a.f366a;
            bVar15.d = (TextView) view41.findViewById(R.id.dialog_message);
            textView5 = this.f370a.d;
            textView5.setText(this.e);
            textView6 = this.f370a.d;
            textView6.setTypeface(a2);
        } else if (this.k != null) {
            view27 = this.f370a.f366a;
            ((LinearLayout) view27.findViewById(R.id.dialog_message)).removeAllViews();
            view28 = this.f370a.f366a;
            ((LinearLayout) view28.findViewById(R.id.dialog_message)).addView(this.k, new ViewGroup.LayoutParams(-2, -2));
        }
        if (this.g == null) {
            view29 = this.f370a.f366a;
            view29.findViewById(R.id.negativeButton).setVisibility(8);
        } else {
            AquaPetsDialog bVar16 = this.f370a;
            view37 = this.f370a.f366a;
            bVar16.g = (Button) view37.findViewById(R.id.negativeButton);
            view38 = this.f370a.f366a;
            ((Button) view38.findViewById(R.id.negativeButton)).setText(this.g);
            view39 = this.f370a.f366a;
            ((Button) view39.findViewById(R.id.negativeButton)).setTypeface(a2);
            if (this.n != null) {
                this.f370a.k = this.n;
                view40 = this.f370a.f366a;
                ((Button) view40.findViewById(R.id.negativeButton)).setOnClickListener(new View.OnClickListener() { // from class: com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder.7
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view45) {
                        AquaPetsDialogBuilder.this.n.onClick(AquaPetsDialogBuilder.this.f370a, -2);
                    }
                });
            }
        }
        if (this.f == null) {
            view30 = this.f370a.f366a;
            view30.findViewById(R.id.positiveButton).setVisibility(8);
        } else {
            AquaPetsDialog bVar17 = this.f370a;
            view33 = this.f370a.f366a;
            bVar17.h = (Button) view33.findViewById(R.id.positiveButton);
            view34 = this.f370a.f366a;
            ((Button) view34.findViewById(R.id.positiveButton)).setText(this.f);
            view35 = this.f370a.f366a;
            ((Button) view35.findViewById(R.id.positiveButton)).setTypeface(a2);
            if (this.m != null) {
                this.f370a.j = this.m;
                view36 = this.f370a.f366a;
                ((Button) view36.findViewById(R.id.positiveButton)).setOnClickListener(new View.OnClickListener() { // from class: com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder.8
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view45) {
                        AquaPetsDialogBuilder.this.m.onClick(AquaPetsDialogBuilder.this.f370a, -1);
                    }
                });
            }
        }
        if (this.l != null) {
            AquaPetsDialog bVar18 = this.f370a;
            view32 = this.f370a.f366a;
            bVar18.e = (ImageView) view32.findViewById(R.id.dialog_image);
            imageView3 = this.f370a.e;
            imageView3.setBackgroundDrawable(this.l);
        }
        if (this.v == 2) {
        }
        if (this.v == 3) {
        }
        if (this.v == 4) {
        }
        AquaPetsDialog bVar19 = this.f370a;
        view31 = this.f370a.f366a;
        bVar19.setContentView(view31);
        return this.f370a;
    }
}
