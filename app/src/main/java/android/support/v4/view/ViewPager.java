package android.support.v4.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import com.facebook.widget.PlacePickerFragment;
import java.util.ArrayList;
import java.util.Comparator;

/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f38a = {android.R.attr.layout_gravity};
    private static final Comparator<ac> b = new Comparator<ac>() { // from class: android.support.v4.view.ViewPager.1
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ac acVar, ac acVar2) {
            return acVar.b - acVar2.b;
        }
    };
    private static final Interpolator c = new Interpolator() { // from class: android.support.v4.view.ViewPager.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    private int A;
    private int B;
    private int C;
    private float D;
    private float E;
    private float F;
    private int G;
    private VelocityTracker H;
    private int I;
    private int J;
    private int K;
    private int L;
    private boolean M;
    private android.support.v4.d.a N;
    private android.support.v4.d.a O;
    private boolean P;
    private boolean Q;
    private boolean R;
    private int S;
    private ad T;
    private ad U;
    private int V;
    private final ArrayList<ac> d;
    private final ac e;
    private final Rect f;
    private k g;
    private int h;
    private int i;
    private Parcelable j;
    private ClassLoader k;
    private Scroller l;
    private int m;
    private Drawable n;
    private int o;
    private int p;
    private float q;
    private float r;
    private int s;
    private int t;
    private boolean u;
    private boolean v;
    private boolean w;
    private int x;
    private boolean y;
    private boolean z;

    public ViewPager(Context context) {
        this(context, null);
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new ArrayList<>();
        this.e = new ac();
        this.f = new Rect();
        this.l = new Scroller(context, c);
        this.x = 1;
        this.N = new android.support.v4.d.a();
        this.O = new android.support.v4.d.a();
        this.K = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
        this.I = 400;
        this.J = 25;
        this.L = android.view.ViewConfiguration.get(context).getScaledPagingTouchSlop();
        setFocusable(true);
        setWillNotDraw(false);
        setDescendantFocusability(262144);
    }

    private void d(int i) {
        if (this.V != i) {
            this.V = i;
            if (this.T != null) {
                this.T.b(i);
            }
        }
    }

    public void a(int i, boolean z) {
        this.w = false;
        a(i, z, false);
    }

    void a(int i, boolean z, boolean z2) {
        a(i, z, z2, 0);
    }

    void a(int i, boolean z, boolean z2, int i2) {
        if (this.g == null || this.g.a() <= 0) {
            a(false);
            return;
        }
        if (!z2 && this.h == i && this.d.size() != 0) {
            a(false);
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i >= this.g.a()) {
            i = this.g.a() - 1;
        }
        int i3 = this.x;
        if (i > this.h + i3 || i < this.h - i3) {
            for (int i4 = 0; i4 < this.d.size(); i4++) {
                this.d.get(i4).c = true;
            }
        }
        boolean z3 = this.h != i;
        a(i);
        ac b2 = b(i);
        int max = b2 != null ? (int) (Math.max(this.q, Math.min(b2.e, this.r)) * getWidth()) : 0;
        if (z) {
            a(max, 0, i2);
            if (z3 && this.T != null) {
                this.T.a(i);
            }
            if (z3 && this.U != null) {
                this.U.a(i);
                return;
            }
            return;
        }
        if (z3 && this.T != null) {
            this.T.a(i);
        }
        if (z3 && this.U != null) {
            this.U.a(i);
        }
        e();
        scrollTo(max, 0);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.n;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.n;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    float a(float f) {
        return (float) Math.sin((float) ((f - 0.5f) * 0.4712389167638204d));
    }

    void a(int i, int i2, int i3) {
        int abs;
        if (getChildCount() == 0) {
            a(false);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int i4 = i - scrollX;
        int i5 = i2 - scrollY;
        if (i4 == 0 && i5 == 0) {
            e();
            a();
            d(0);
            return;
        }
        a(true);
        d(2);
        int width = getWidth();
        int i6 = width / 2;
        float a2 = (i6 * a(Math.min(1.0f, (Math.abs(i4) * 1.0f) / width))) + i6;
        int abs2 = Math.abs(i3);
        if (abs2 > 0) {
            abs = Math.round(1000.0f * Math.abs(a2 / abs2)) * 4;
        } else {
            abs = (int) (((Math.abs(i4) / ((width * this.g.a(this.h)) + this.m)) + 1.0f) * 100.0f);
        }
        this.l.startScroll(scrollX, scrollY, i4, i5, Math.min(abs, 600));
        android.support.v4.view.q.b(this);
    }

    ac a(int i, int i2) {
        ac acVar = new ac();
        acVar.b = i;
        acVar.f42a = this.g.a((ViewGroup) this, i);
        acVar.d = this.g.a(i);
        if (i2 < 0 || i2 >= this.d.size()) {
            this.d.add(acVar);
        } else {
            this.d.add(i2, acVar);
        }
        return acVar;
    }

    void a() {
        a(this.h);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        if (r0.b == r14.h) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void a(int r15) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.view.ViewPager.a(int):void");
    }

    private void a(ac acVar, int i, ac acVar2) {
        ac acVar3;
        ac acVar4;
        int a2 = this.g.a();
        int width = getWidth();
        float f = width > 0 ? this.m / width : 0.0f;
        if (acVar2 != null) {
            int i2 = acVar2.b;
            if (i2 < acVar.b) {
                float f2 = acVar2.e + acVar2.d + f;
                int i3 = i2 + 1;
                int i4 = 0;
                while (i3 <= acVar.b && i4 < this.d.size()) {
                    ac acVar5 = this.d.get(i4);
                    while (true) {
                        acVar4 = acVar5;
                        if (i3 <= acVar4.b || i4 >= this.d.size() - 1) {
                            break;
                        }
                        i4++;
                        acVar5 = this.d.get(i4);
                    }
                    while (i3 < acVar4.b) {
                        f2 += this.g.a(i3) + f;
                        i3++;
                    }
                    acVar4.e = f2;
                    f2 += acVar4.d + f;
                    i3++;
                }
            } else if (i2 > acVar.b) {
                int size = this.d.size() - 1;
                float f3 = acVar2.e;
                int i5 = i2 - 1;
                while (i5 >= acVar.b && size >= 0) {
                    ac acVar6 = this.d.get(size);
                    while (true) {
                        acVar3 = acVar6;
                        if (i5 >= acVar3.b || size <= 0) {
                            break;
                        }
                        size--;
                        acVar6 = this.d.get(size);
                    }
                    while (i5 > acVar3.b) {
                        f3 -= this.g.a(i5) + f;
                        i5--;
                    }
                    f3 -= acVar3.d + f;
                    acVar3.e = f3;
                    i5--;
                }
            }
        }
        int size2 = this.d.size();
        float f4 = acVar.e;
        int i6 = acVar.b - 1;
        this.q = acVar.b == 0 ? acVar.e : -3.4028235E38f;
        this.r = acVar.b == a2 + (-1) ? (acVar.e + acVar.d) - 1.0f : Float.MAX_VALUE;
        for (int i7 = i - 1; i7 >= 0; i7--) {
            ac acVar7 = this.d.get(i7);
            float f5 = f4;
            while (i6 > acVar7.b) {
                f5 -= this.g.a(i6) + f;
                i6--;
            }
            f4 = f5 - (acVar7.d + f);
            acVar7.e = f4;
            if (acVar7.b == 0) {
                this.q = f4;
            }
            i6--;
        }
        float f6 = acVar.e + acVar.d + f;
        int i8 = acVar.b + 1;
        for (int i9 = i + 1; i9 < size2; i9++) {
            ac acVar8 = this.d.get(i9);
            float f7 = f6;
            while (i8 < acVar8.b) {
                f7 = this.g.a(i8) + f + f7;
                i8++;
            }
            if (acVar8.b == a2 - 1) {
                this.r = (acVar8.d + f7) - 1.0f;
            }
            acVar8.e = f7;
            f6 = f7 + acVar8.d + f;
            i8++;
        }
        this.Q = false;
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = android.support.v4.b.a.a(new android.support.v4.b.c<SavedState>() { // from class: android.support.v4.view.ViewPager.SavedState.1
            @Override // android.support.v4.b.c
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState a(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.support.v4.b.c
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] a(int i) {
                return new SavedState[i];
            }
        });

        /* renamed from: a, reason: collision with root package name */
        int f40a;
        Parcelable b;
        ClassLoader c;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f40a);
            parcel.writeParcelable(this.b, i);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f40a + "}";
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f40a = parcel.readInt();
            this.b = parcel.readParcelable(classLoader);
            this.c = classLoader;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f40a = this.h;
        if (this.g != null) {
            savedState.b = this.g.b();
        }
        return savedState;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (this.g != null) {
            this.g.a(savedState.b, savedState.c);
            a(savedState.f40a, false, true);
        } else {
            this.i = savedState.f40a;
            this.j = savedState.b;
            this.k = savedState.c;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        ViewGroup.LayoutParams generateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : layoutParams;
        LayoutParams layoutParams2 = (LayoutParams) generateLayoutParams;
        layoutParams2.f39a |= view instanceof ab;
        if (this.u) {
            if (layoutParams2 != null && layoutParams2.f39a) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            layoutParams2.d = true;
            addViewInLayout(view, i, generateLayoutParams);
            return;
        }
        super.addView(view, i, generateLayoutParams);
    }

    ac a(View view) {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.d.size()) {
                ac acVar = this.d.get(i2);
                if (!this.g.a(view, acVar.f42a)) {
                    i = i2 + 1;
                } else {
                    return acVar;
                }
            } else {
                return null;
            }
        }
    }

    ac b(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent != this) {
                if (parent == null || !(parent instanceof View)) {
                    break;
                }
                view = (View) parent;
            } else {
                return a(view);
            }
        }
        return null;
    }

    ac b(int i) {
        int i2 = 0;
        while (true) {
            int i3 = i2;
            if (i3 < this.d.size()) {
                ac acVar = this.d.get(i3);
                if (acVar.b != i) {
                    i2 = i3 + 1;
                } else {
                    return acVar;
                }
            } else {
                return null;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.view.ViewPager.onMeasure(int, int):void");
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            a(i, i3, this.m, this.m);
        }
    }

    private void a(int i, int i2, int i3, int i4) {
        if (i2 > 0 && !this.d.isEmpty()) {
            int scrollX = (int) ((i + i3) * (getScrollX() / (i2 + i4)));
            scrollTo(scrollX, getScrollY());
            if (!this.l.isFinished()) {
                this.l.startScroll(scrollX, 0, (int) (b(this.h).e * i), 0, this.l.getDuration() - this.l.timePassed());
                return;
            }
            return;
        }
        ac b2 = b(this.h);
        int min = (int) ((b2 != null ? Math.min(b2.e, this.r) : 0.0f) * i);
        if (min != getScrollX()) {
            e();
            scrollTo(min, getScrollY());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ac a2;
        int i5;
        int i6;
        int i7;
        int measuredHeight;
        int i8;
        int i9;
        this.u = true;
        a();
        this.u = false;
        int childCount = getChildCount();
        int i10 = i3 - i;
        int i11 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i12 = 0;
        int i13 = 0;
        while (i13 < childCount) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f39a) {
                    int i14 = layoutParams.b & 7;
                    int i15 = layoutParams.b & 112;
                    switch (i14) {
                        case 1:
                            i7 = Math.max((i10 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                            break;
                        case 2:
                        case 4:
                        default:
                            i7 = paddingLeft;
                            break;
                        case 3:
                            i7 = paddingLeft;
                            paddingLeft = childAt.getMeasuredWidth() + paddingLeft;
                            break;
                        case 5:
                            int measuredWidth = (i10 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                            i7 = measuredWidth;
                            break;
                    }
                    switch (i15) {
                        case 16:
                            measuredHeight = Math.max((i11 - childAt.getMeasuredHeight()) / 2, paddingTop);
                            int i16 = paddingBottom;
                            i8 = paddingTop;
                            i9 = i16;
                            break;
                        case 48:
                            int measuredHeight2 = childAt.getMeasuredHeight() + paddingTop;
                            int i17 = paddingTop;
                            i9 = paddingBottom;
                            i8 = measuredHeight2;
                            measuredHeight = i17;
                            break;
                        case 80:
                            measuredHeight = (i11 - paddingBottom) - childAt.getMeasuredHeight();
                            int measuredHeight3 = paddingBottom + childAt.getMeasuredHeight();
                            i8 = paddingTop;
                            i9 = measuredHeight3;
                            break;
                        default:
                            measuredHeight = paddingTop;
                            int i18 = paddingBottom;
                            i8 = paddingTop;
                            i9 = i18;
                            break;
                    }
                    int i19 = i7 + scrollX;
                    childAt.layout(i19, measuredHeight, childAt.getMeasuredWidth() + i19, childAt.getMeasuredHeight() + measuredHeight);
                    i5 = i12 + 1;
                    i6 = i8;
                    paddingBottom = i9;
                    i13++;
                    paddingLeft = paddingLeft;
                    paddingRight = paddingRight;
                    paddingTop = i6;
                    i12 = i5;
                }
            }
            i5 = i12;
            i6 = paddingTop;
            i13++;
            paddingLeft = paddingLeft;
            paddingRight = paddingRight;
            paddingTop = i6;
            i12 = i5;
        }
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt2 = getChildAt(i20);
            if (childAt2.getVisibility() != 8) {
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                if (!layoutParams2.f39a && (a2 = a(childAt2)) != null) {
                    int i21 = ((int) (a2.e * i10)) + paddingLeft;
                    if (layoutParams2.d) {
                        layoutParams2.d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (layoutParams2.c * ((i10 - paddingLeft) - paddingRight)), 1073741824), View.MeasureSpec.makeMeasureSpec((i11 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i21, paddingTop, childAt2.getMeasuredWidth() + i21, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.o = paddingTop;
        this.p = i11 - paddingBottom;
        this.S = i12;
        this.P = false;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.l.isFinished() && this.l.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.l.getCurrX();
            int currY = this.l.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
                if (!e(currX)) {
                    this.l.abortAnimation();
                    scrollTo(0, currY);
                }
            }
            android.support.v4.view.q.b(this);
            return;
        }
        e();
    }

    private boolean e(int i) {
        if (this.d.size() == 0) {
            this.R = false;
            a(0, 0.0f, 0);
            if (this.R) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        ac f = f();
        int width = getWidth();
        int i2 = this.m + width;
        int i3 = f.b;
        float f2 = ((i / width) - f.e) / (f.d + (this.m / width));
        this.R = false;
        a(i3, f2, (int) (i2 * f2));
        if (!this.R) {
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        return true;
    }

    protected void a(int i, float f, int i2) {
        int measuredWidth;
        int i3;
        int i4;
        if (this.S > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width = getWidth();
            int childCount = getChildCount();
            int i5 = 0;
            while (i5 < childCount) {
                View childAt = getChildAt(i5);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f39a) {
                    switch (layoutParams.b & 7) {
                        case 1:
                            measuredWidth = Math.max((width - childAt.getMeasuredWidth()) / 2, paddingLeft);
                            int i6 = paddingRight;
                            i3 = paddingLeft;
                            i4 = i6;
                            break;
                        case 2:
                        case 4:
                        default:
                            measuredWidth = paddingLeft;
                            int i7 = paddingRight;
                            i3 = paddingLeft;
                            i4 = i7;
                            break;
                        case 3:
                            int width2 = childAt.getWidth() + paddingLeft;
                            int i8 = paddingLeft;
                            i4 = paddingRight;
                            i3 = width2;
                            measuredWidth = i8;
                            break;
                        case 5:
                            measuredWidth = (width - paddingRight) - childAt.getMeasuredWidth();
                            int measuredWidth2 = paddingRight + childAt.getMeasuredWidth();
                            i3 = paddingLeft;
                            i4 = measuredWidth2;
                            break;
                    }
                    int left = (measuredWidth + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                } else {
                    int i9 = paddingRight;
                    i3 = paddingLeft;
                    i4 = i9;
                }
                i5++;
                int i10 = i4;
                paddingLeft = i3;
                paddingRight = i10;
            }
        }
        if (this.T != null) {
            this.T.a(i, f, i2);
        }
        if (this.U != null) {
            this.U.a(i, f, i2);
        }
        this.R = true;
    }

    private void e() {
        boolean z = this.V == 2;
        if (z) {
            a(false);
            this.l.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.l.getCurrX();
            int currY = this.l.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
            }
            d(0);
        }
        this.w = false;
        boolean z2 = z;
        for (int i = 0; i < this.d.size(); i++) {
            ac acVar = this.d.get(i);
            if (acVar.c) {
                acVar.c = false;
                z2 = true;
            }
        }
        if (z2) {
            a();
        }
    }

    private boolean a(float f, float f2) {
        return (f < ((float) this.B) && f2 > 0.0f) || (f > ((float) (getWidth() - this.B)) && f2 < 0.0f);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            this.y = false;
            this.z = false;
            this.G = -1;
            if (this.H == null) {
                return false;
            }
            this.H.recycle();
            this.H = null;
            return false;
        }
        if (action != 0) {
            if (this.y) {
                return true;
            }
            if (this.z) {
                return false;
            }
        }
        switch (action) {
            case 0:
                float x = motionEvent.getX();
                this.D = x;
                this.E = x;
                this.F = motionEvent.getY();
                this.G = android.support.v4.view.f.b(motionEvent, 0);
                this.z = false;
                this.l.computeScrollOffset();
                if (this.V == 2 && Math.abs(this.l.getFinalX() - this.l.getCurrX()) > this.L) {
                    this.l.abortAnimation();
                    this.w = false;
                    a();
                    this.y = true;
                    d(1);
                    break;
                } else {
                    e();
                    this.y = false;
                    break;
                }
            case 2:
                int i = this.G;
                if (i != -1) {
                    int a2 = android.support.v4.view.f.a(motionEvent, i);
                    float c2 = android.support.v4.view.f.c(motionEvent, a2);
                    float f = c2 - this.E;
                    float abs = Math.abs(f);
                    float d = android.support.v4.view.f.d(motionEvent, a2);
                    float abs2 = Math.abs(d - this.F);
                    if (f != 0.0f && !a(this.E, f) && a(this, false, (int) f, (int) c2, (int) d)) {
                        this.E = c2;
                        this.D = c2;
                        this.F = d;
                        this.z = true;
                        return false;
                    }
                    if (abs > this.C && abs > abs2) {
                        this.y = true;
                        d(1);
                        this.E = f > 0.0f ? this.D + this.C : this.D - this.C;
                        a(true);
                    } else if (abs2 > this.C) {
                        this.z = true;
                    }
                    if (this.y && b(c2)) {
                        android.support.v4.view.q.b(this);
                        break;
                    }
                }
                break;
            case com.facebook.android.R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                a(motionEvent);
                break;
        }
        if (this.H == null) {
            this.H = VelocityTracker.obtain();
        }
        this.H.addMovement(motionEvent);
        return this.y;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (this.M) {
            return true;
        }
        if (motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) {
            return false;
        }
        if (this.g == null || this.g.a() == 0) {
            return false;
        }
        if (this.H == null) {
            this.H = VelocityTracker.obtain();
        }
        this.H.addMovement(motionEvent);
        switch (motionEvent.getAction() & 255) {
            case 0:
                this.l.abortAnimation();
                this.w = false;
                a();
                this.y = true;
                d(1);
                float x = motionEvent.getX();
                this.D = x;
                this.E = x;
                this.G = android.support.v4.view.f.b(motionEvent, 0);
                break;
            case 1:
                if (this.y) {
                    VelocityTracker velocityTracker = this.H;
                    velocityTracker.computeCurrentVelocity(PlacePickerFragment.DEFAULT_RADIUS_IN_METERS, this.J);
                    int a2 = (int) android.support.v4.view.l.a(velocityTracker, this.G);
                    this.w = true;
                    int width = getWidth();
                    int scrollX = getScrollX();
                    ac f = f();
                    a(a(f.b, ((scrollX / width) - f.e) / f.d, a2, (int) (android.support.v4.view.f.c(motionEvent, android.support.v4.view.f.a(motionEvent, this.G)) - this.D)), true, true, a2);
                    this.G = -1;
                    g();
                    z = this.O.c() | this.N.c();
                    break;
                }
                break;
            case 2:
                if (!this.y) {
                    int a3 = android.support.v4.view.f.a(motionEvent, this.G);
                    float c2 = android.support.v4.view.f.c(motionEvent, a3);
                    float abs = Math.abs(c2 - this.E);
                    float abs2 = Math.abs(android.support.v4.view.f.d(motionEvent, a3) - this.F);
                    if (abs > this.C && abs > abs2) {
                        this.y = true;
                        this.E = c2 - this.D > 0.0f ? this.D + this.C : this.D - this.C;
                        d(1);
                        a(true);
                    }
                }
                if (this.y) {
                    z = false | b(android.support.v4.view.f.c(motionEvent, android.support.v4.view.f.a(motionEvent, this.G)));
                    break;
                }
                break;
            case 3:
                if (this.y) {
                    a(this.h, true, true);
                    this.G = -1;
                    g();
                    z = this.O.c() | this.N.c();
                    break;
                }
                break;
            case 5:
                int a4 = android.support.v4.view.f.a(motionEvent);
                this.E = android.support.v4.view.f.c(motionEvent, a4);
                this.G = android.support.v4.view.f.b(motionEvent, a4);
                break;
            case com.facebook.android.R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                a(motionEvent);
                this.E = android.support.v4.view.f.c(motionEvent, android.support.v4.view.f.a(motionEvent, this.G));
                break;
        }
        if (z) {
            android.support.v4.view.q.b(this);
        }
        return true;
    }

    private boolean b(float f) {
        boolean r2 = false;
        boolean z;
        float f2;
        boolean z2 = true;
        float f3 = this.E - f;
        this.E = f;
        float scrollX = getScrollX() + f3;
        int width = getWidth();
        float f4 = width * this.q;
        float f5 = width * this.r;
        ac acVar = this.d.get(0);
        ac acVar2 = this.d.get(this.d.size() - 1);
        if (acVar.b != 0) {
            f4 = acVar.e * width;
            z = false;
        } else {
            z = true;
        }
        if (acVar2.b != this.g.a() - 1) {
            f2 = acVar2.e * width;
            z2 = false;
        } else {
            f2 = f5;
        }
        if (scrollX < f4) {
            if (z) {
                r2 = this.N.a(Math.abs(f4 - scrollX) / width);
            }
        } else if (scrollX > f2) {
            r2 = z2 ? this.O.a(Math.abs(scrollX - f2) / width) : false;
            f4 = f2;
        } else {
            f4 = scrollX;
        }
        this.E += f4 - ((int) f4);
        scrollTo((int) f4, getScrollY());
        e((int) f4);
        return r2;
    }

    private ac f() {
        int i;
        ac acVar;
        int width = getWidth();
        float scrollX = width > 0 ? getScrollX() / width : 0.0f;
        float f = width > 0 ? this.m / width : 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        int i2 = -1;
        int i3 = 0;
        boolean z = true;
        ac acVar2 = null;
        while (i3 < this.d.size()) {
            ac acVar3 = this.d.get(i3);
            if (z || acVar3.b == i2 + 1) {
                i = i3;
                acVar = acVar3;
            } else {
                ac acVar4 = this.e;
                acVar4.e = f2 + f3 + f;
                acVar4.b = i2 + 1;
                acVar4.d = this.g.a(acVar4.b);
                i = i3 - 1;
                acVar = acVar4;
            }
            float f4 = acVar.e;
            float f5 = acVar.d + f4 + f;
            if (!z && scrollX < f4) {
                return acVar2;
            }
            if (scrollX < f5 || i == this.d.size() - 1) {
                return acVar;
            }
            f3 = f4;
            i2 = acVar.b;
            z = false;
            f2 = acVar.d;
            acVar2 = acVar;
            i3 = i + 1;
        }
        return acVar2;
    }

    private int a(int i, float f, int i2, int i3) {
        if (Math.abs(i3) > this.K && Math.abs(i2) > this.I) {
            if (i2 <= 0) {
                i++;
            }
        } else {
            i = (int) (i + f + 0.5f);
        }
        if (this.d.size() > 0) {
            return Math.max(this.d.get(0).b, Math.min(i, this.d.get(this.d.size() - 1).b));
        }
        return i;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        boolean z = false;
        int a2 = android.support.v4.view.q.a(this);
        if (a2 == 0 || (a2 == 1 && this.g != null && this.g.a() > 1)) {
            if (!this.N.a()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.q * width);
                this.N.a(height, width);
                z = false | this.N.a(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.O.a()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.r + 1.0f)) * width2);
                this.O.a(height2, width2);
                z |= this.O.a(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.N.b();
            this.O.b();
        }
        if (z) {
            android.support.v4.view.q.b(this);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.m > 0 && this.n != null && this.d.size() > 0 && this.g != null) {
            int scrollX = getScrollX();
            int width = getWidth();
            float f2 = this.m / width;
            ac acVar = this.d.get(0);
            float f3 = acVar.e;
            int size = this.d.size();
            int i = acVar.b;
            int i2 = this.d.get(size - 1).b;
            int i3 = 0;
            for (int i4 = i; i4 < i2; i4++) {
                while (i4 > acVar.b && i3 < size) {
                    i3++;
                    acVar = this.d.get(i3);
                }
                if (i4 == acVar.b) {
                    f = (acVar.e + acVar.d) * width;
                    f3 = acVar.e + acVar.d + f2;
                } else {
                    float a2 = this.g.a(i4);
                    f = (f3 + a2) * width;
                    f3 += a2 + f2;
                }
                if (this.m + f > scrollX) {
                    this.n.setBounds((int) f, this.o, (int) (this.m + f + 0.5f), this.p);
                    this.n.draw(canvas);
                }
                if (f > scrollX + width) {
                    return;
                }
            }
        }
    }

    private void a(MotionEvent motionEvent) {
        int a2 = android.support.v4.view.f.a(motionEvent);
        if (android.support.v4.view.f.b(motionEvent, a2) == this.G) {
            int i = a2 == 0 ? 1 : 0;
            this.E = android.support.v4.view.f.c(motionEvent, i);
            this.G = android.support.v4.view.f.b(motionEvent, i);
            if (this.H != null) {
                this.H.clear();
            }
        }
    }

    private void g() {
        this.y = false;
        this.z = false;
        if (this.H != null) {
            this.H.recycle();
            this.H = null;
        }
    }

    private void a(boolean z) {
        if (this.v != z) {
            this.v = z;
        }
    }

    protected boolean a(View view, boolean z, int i, int i2, int i3) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (i2 + scrollX >= childAt.getLeft() && i2 + scrollX < childAt.getRight() && i3 + scrollY >= childAt.getTop() && i3 + scrollY < childAt.getBottom() && a(childAt, true, i, (i2 + scrollX) - childAt.getLeft(), (i3 + scrollY) - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && android.support.v4.view.q.a(view, -i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || a(keyEvent);
    }

    public boolean a(KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return false;
        }
        switch (keyEvent.getKeyCode()) {
            case 21:
                break;
            case 22:
                break;
            case 61:
                if (Build.VERSION.SDK_INT >= 11) {
                    if (!a.a(keyEvent)) {
                        if (a.a(keyEvent, 1)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                break;
        }
        return false;
    }

    public boolean c(int i) {
        boolean b2;
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
        if (findNextFocus != null && findNextFocus != findFocus) {
            if (i == 17) {
                int i2 = a(this.f, findNextFocus).left;
                int i3 = a(this.f, findFocus).left;
                if (findFocus != null && i2 >= i3) {
                    b2 = b();
                } else {
                    b2 = findNextFocus.requestFocus();
                }
            } else {
                if (i == 66) {
                    int i4 = a(this.f, findNextFocus).left;
                    int i5 = a(this.f, findFocus).left;
                    if (findFocus != null && i4 <= i5) {
                        b2 = c();
                    } else {
                        b2 = findNextFocus.requestFocus();
                    }
                }
                b2 = false;
            }
        } else if (i == 17 || i == 1) {
            b2 = b();
        } else {
            if (i == 66 || i == 2) {
                b2 = c();
            }
            b2 = false;
        }
        if (b2) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return b2;
    }

    private Rect a(Rect rect, View view) {
        Rect rect2 = rect == null ? new Rect() : rect;
        if (view == null) {
            rect2.set(0, 0, 0, 0);
            return rect2;
        }
        rect2.left = view.getLeft();
        rect2.right = view.getRight();
        rect2.top = view.getTop();
        rect2.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect2.left += viewGroup.getLeft();
            rect2.right += viewGroup.getRight();
            rect2.top += viewGroup.getTop();
            rect2.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect2;
    }

    boolean b() {
        if (this.h <= 0) {
            return false;
        }
        a(this.h - 1, true);
        return true;
    }

    boolean c() {
        if (this.g == null || this.h >= this.g.a() - 1) {
            return false;
        }
        a(this.h + 1, true);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        ac a2;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (a2 = a(childAt)) != null && a2.b == this.h) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if (((i2 & 1) != 1 || !isInTouchMode() || isFocusableInTouchMode()) && arrayList != null) {
                arrayList.add(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        ac a2;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (a2 = a(childAt)) != null && a2.b == this.h) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        ac a2;
        int i3 = -1;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = 1;
            i2 = 0;
        } else {
            i2 = childCount - 1;
            childCount = -1;
        }
        while (i2 != childCount) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (a2 = a(childAt)) != null && a2.b == this.h && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        ac a2;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (a2 = a(childAt)) != null && a2.b == this.h && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public boolean f39a;
        public int b;
        public float c;
        public boolean d;

        public LayoutParams() {
            super(-1, -1);
            this.c = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.c = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f38a);
            this.b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }
}
