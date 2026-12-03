package com.google.android.material.appbar;

import android.animation.AnimatorInflater;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.AppBarLayout;
import com.pickle.client.R;
import defpackage.acf;
import defpackage.c62;
import defpackage.c96;
import defpackage.d1;
import defpackage.dmd;
import defpackage.f3b;
import defpackage.fof;
import defpackage.gj4;
import defpackage.gm5;
import defpackage.gw;
import defpackage.hjf;
import defpackage.hu;
import defpackage.hw;
import defpackage.icf;
import defpackage.ig3;
import defpackage.im5;
import defpackage.jg3;
import defpackage.kr7;
import defpackage.ksc;
import defpackage.mg3;
import defpackage.n0d;
import defpackage.oof;
import defpackage.oq3;
import defpackage.osc;
import defpackage.pm7;
import defpackage.r1a;
import defpackage.rsc;
import defpackage.sbf;
import defpackage.sof;
import defpackage.t6b;
import defpackage.w8f;
import defpackage.wc8;
import defpackage.xbf;
import defpackage.xi9;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements ig3 {
    public static final /* synthetic */ int P1 = 0;
    public boolean A1;
    public boolean B1;
    public int C1;
    public WeakReference D1;
    public final boolean E1;
    public ValueAnimator F1;
    public final ValueAnimator.AnimatorUpdateListener G1;
    public final ArrayList H1;
    public final long I1;
    public final TimeInterpolator J1;
    public int[] K1;
    public Drawable L1;
    public Integer M1;
    public final float N1;
    public Behavior O1;
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public int f;
    public n0d g;
    public boolean y1;
    public boolean z1;

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        Integer numValueOf;
        super(w8f.h(context, attributeSet, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout), attributeSet, R.attr.appBarLayoutStyle);
        this.b = -1;
        this.c = -1;
        this.d = -1;
        int i = 0;
        this.f = 0;
        this.H1 = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            setOutlineProvider(ViewOutlineProvider.BOUNDS);
        }
        Context context3 = getContext();
        fof.a(context3, attributeSet, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout);
        int[] iArr = oof.a;
        fof.b(context3, attributeSet, iArr, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context3.obtainStyledAttributes(attributeSet, iArr, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout);
        try {
            if (typedArrayObtainStyledAttributes.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, typedArrayObtainStyledAttributes.getResourceId(0, 0)));
            }
            typedArrayObtainStyledAttributes.recycle();
            fof.a(context2, attributeSet, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout);
            int[] iArr2 = xi9.a;
            fof.b(context2, attributeSet, iArr2, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout, new int[0]);
            TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr2, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout);
            Drawable drawable = typedArrayObtainStyledAttributes2.getDrawable(0);
            WeakHashMap weakHashMap = rsc.a;
            setBackground(drawable);
            final ColorStateList colorStateListF = xbf.f(context2, typedArrayObtainStyledAttributes2, 6);
            this.E1 = colorStateListF != null;
            final ColorStateList colorStateListB = sof.b(getBackground());
            if (colorStateListB != null) {
                f3b f3bVar = new f3b();
                f3bVar.a = new r1a();
                f3bVar.b = new r1a();
                f3bVar.c = new r1a();
                f3bVar.d = new r1a();
                f3bVar.e = new d1(0.0f);
                f3bVar.f = new d1(0.0f);
                f3bVar.g = new d1(0.0f);
                f3bVar.h = new d1(0.0f);
                f3bVar.i = new gj4(i);
                f3bVar.j = new gj4(i);
                f3bVar.k = new gj4(i);
                f3bVar.l = new gj4(i);
                final kr7 kr7Var = new kr7(f3bVar);
                kr7Var.g(colorStateListB);
                if (colorStateListF != null) {
                    Context context4 = getContext();
                    TypedValue typedValueB = sbf.b(context4, R.attr.colorSurface);
                    if (typedValueB != null) {
                        int i2 = typedValueB.resourceId;
                        numValueOf = Integer.valueOf(i2 != 0 ? context4.getColor(i2) : typedValueB.data);
                    } else {
                        numValueOf = null;
                    }
                    final Integer num = numValueOf;
                    this.G1 = new ValueAnimator.AnimatorUpdateListener() { // from class: fw
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            Integer num2;
                            int i3 = AppBarLayout.P1;
                            AppBarLayout appBarLayout = this.a;
                            ArrayList arrayList = appBarLayout.H1;
                            int iE = vbf.e(colorStateListB.getDefaultColor(), ((Float) valueAnimator.getAnimatedValue()).floatValue(), colorStateListF.getDefaultColor());
                            ColorStateList colorStateListValueOf = ColorStateList.valueOf(iE);
                            kr7 kr7Var2 = kr7Var;
                            kr7Var2.g(colorStateListValueOf);
                            if (appBarLayout.L1 != null && (num2 = appBarLayout.M1) != null && num2.equals(num)) {
                                appBarLayout.L1.setTint(iE);
                            }
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                if (obj != null) {
                                    lb8.a();
                                    return;
                                } else if (kr7Var2.a.c != null) {
                                    throw null;
                                }
                            }
                        }
                    };
                    setBackground(kr7Var);
                } else {
                    kr7Var.e(context2);
                    this.G1 = new gw(i, this, kr7Var);
                    setBackground(kr7Var);
                }
            }
            this.I1 = sbf.d(context2, R.attr.motionDurationMedium2, getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            this.J1 = hjf.j(context2, R.attr.motionEasingStandardInterpolator, hu.a);
            if (typedArrayObtainStyledAttributes2.hasValue(4)) {
                d(typedArrayObtainStyledAttributes2.getBoolean(4, false), false, false);
            }
            if (typedArrayObtainStyledAttributes2.hasValue(3)) {
                oof.b(this, typedArrayObtainStyledAttributes2.getDimensionPixelSize(3, 0));
            }
            if (typedArrayObtainStyledAttributes2.hasValue(2)) {
                setKeyboardNavigationCluster(typedArrayObtainStyledAttributes2.getBoolean(2, false));
            }
            if (typedArrayObtainStyledAttributes2.hasValue(1)) {
                setTouchscreenBlocksFocus(typedArrayObtainStyledAttributes2.getBoolean(1, false));
            }
            this.N1 = getResources().getDimension(R.dimen.design_appbar_elevation);
            this.B1 = typedArrayObtainStyledAttributes2.getBoolean(5, false);
            this.C1 = typedArrayObtainStyledAttributes2.getResourceId(7, -1);
            setStatusBarForeground(typedArrayObtainStyledAttributes2.getDrawable(8));
            typedArrayObtainStyledAttributes2.recycle();
            ksc.c(this, new pm7(this));
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static hw b(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            hw hwVar = new hw((LinearLayout.LayoutParams) layoutParams);
            hwVar.a = 1;
            return hwVar;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            hw hwVar2 = new hw((ViewGroup.MarginLayoutParams) layoutParams);
            hwVar2.a = 1;
            return hwVar2;
        }
        hw hwVar3 = new hw(layoutParams);
        hwVar3.a = 1;
        return hwVar3;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final hw generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        hw hwVar = new hw(context, attributeSet);
        hwVar.a = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xi9.b);
        hwVar.a = typedArrayObtainStyledAttributes.getInt(1, 0);
        hwVar.b = typedArrayObtainStyledAttributes.getInt(0, 0) != 1 ? null : new c96(16);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            hwVar.c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        return hwVar;
    }

    public final void c() {
        Behavior behavior = this.O1;
        BaseBehavior.SavedState savedStateE = (behavior == null || this.b == -1 || this.f != 0) ? null : behavior.E(AbsSavedState.b, this);
        this.b = -1;
        this.c = -1;
        this.d = -1;
        if (savedStateE != null) {
            Behavior behavior2 = this.O1;
            if (behavior2.m != null) {
                return;
            }
            behavior2.m = savedStateE;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof hw;
    }

    public final void d(boolean z, boolean z2, boolean z3) {
        this.f = (z ? 1 : 2) | (z2 ? 4 : 0) | (z3 ? 8 : 0);
        requestLayout();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.L1 == null || getTopInset() <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(0.0f, -this.a);
        this.L1.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.L1;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public final boolean e(boolean z) {
        if (this.y1 || this.A1 == z) {
            return false;
        }
        this.A1 = z;
        refreshDrawableState();
        if (!(getBackground() instanceof kr7)) {
            return true;
        }
        if (this.E1) {
            g(z ? 0.0f : 1.0f, z ? 1.0f : 0.0f);
            return true;
        }
        if (!this.B1) {
            return true;
        }
        float f = this.N1;
        g(z ? 0.0f : f, z ? f : 0.0f);
        return true;
    }

    public final boolean f(View view) {
        int i;
        if (this.D1 == null && (i = this.C1) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.C1);
            }
            if (viewFindViewById != null) {
                this.D1 = new WeakReference(viewFindViewById);
            }
        }
        WeakReference weakReference = this.D1;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    public final void g(float f, float f2) {
        ValueAnimator valueAnimator = this.F1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        this.F1 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.I1);
        this.F1.setInterpolator(this.J1);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.G1;
        if (animatorUpdateListener != null) {
            this.F1.addUpdateListener(animatorUpdateListener);
        }
        this.F1.start();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        hw hwVar = new hw(-1, -2);
        hwVar.a = 1;
        return hwVar;
    }

    @Override // defpackage.ig3
    public jg3 getBehavior() {
        Behavior behavior = new Behavior();
        this.O1 = behavior;
        return behavior;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    public int getDownNestedPreScrollRange() {
        int iMin;
        int minimumHeight;
        int i = this.c;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                hw hwVar = (hw) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i3 = hwVar.a;
                if ((i3 & 5) != 5) {
                    if (i2 > 0) {
                        break;
                    }
                } else {
                    int i4 = ((LinearLayout.LayoutParams) hwVar).topMargin + ((LinearLayout.LayoutParams) hwVar).bottomMargin;
                    if ((i3 & 8) != 0) {
                        WeakHashMap weakHashMap = rsc.a;
                        minimumHeight = childAt.getMinimumHeight();
                    } else {
                        if ((i3 & 2) != 0) {
                            WeakHashMap weakHashMap2 = rsc.a;
                            minimumHeight = measuredHeight - childAt.getMinimumHeight();
                        } else {
                            iMin = i4 + measuredHeight;
                        }
                        if (childCount == 0) {
                            WeakHashMap weakHashMap3 = rsc.a;
                            if (childAt.getFitsSystemWindows()) {
                                iMin = Math.min(iMin, measuredHeight - getTopInset());
                            }
                        }
                        i2 += iMin;
                    }
                    iMin = minimumHeight + i4;
                    if (childCount == 0) {
                        WeakHashMap weakHashMap4 = rsc.a;
                        if (childAt.getFitsSystemWindows()) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                    }
                    i2 += iMin;
                }
            }
        }
        int iMax = Math.max(0, i2);
        this.c = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                hw hwVar = (hw) childAt.getLayoutParams();
                int measuredHeight = ((LinearLayout.LayoutParams) hwVar).topMargin + ((LinearLayout.LayoutParams) hwVar).bottomMargin + childAt.getMeasuredHeight();
                int i3 = hwVar.a;
                if ((i3 & 1) == 0) {
                    break;
                }
                minimumHeight += measuredHeight;
                if ((i3 & 2) != 0) {
                    WeakHashMap weakHashMap = rsc.a;
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
        }
        int iMax = Math.max(0, minimumHeight);
        this.d = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.C1;
    }

    public kr7 getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof kr7) {
            return (kr7) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap weakHashMap = rsc.a;
        int minimumHeight = getMinimumHeight();
        if (minimumHeight == 0) {
            int childCount = getChildCount();
            minimumHeight = childCount >= 1 ? getChildAt(childCount - 1).getMinimumHeight() : 0;
            if (minimumHeight == 0) {
                return getHeight() / 3;
            }
        }
        return (minimumHeight * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f;
    }

    public Drawable getStatusBarForeground() {
        return this.L1;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        n0d n0dVar = this.g;
        if (n0dVar != null) {
            return n0dVar.d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i = this.b;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                hw hwVar = (hw) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i3 = hwVar.a;
                if ((i3 & 1) == 0) {
                    break;
                }
                int topInset = measuredHeight + ((LinearLayout.LayoutParams) hwVar).topMargin + ((LinearLayout.LayoutParams) hwVar).bottomMargin + minimumHeight;
                if (i2 == 0) {
                    WeakHashMap weakHashMap = rsc.a;
                    if (childAt.getFitsSystemWindows()) {
                        topInset -= getTopInset();
                    }
                }
                minimumHeight = topInset;
                if ((i3 & 2) != 0) {
                    WeakHashMap weakHashMap2 = rsc.a;
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
        }
        int iMax = Math.max(0, minimumHeight);
        this.b = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof kr7) {
            acf.f(this, (kr7) background);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArr = this.K1;
        if (iArr == null) {
            iArr = new int[4];
            this.K1 = iArr;
        }
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        boolean z = this.z1;
        int i2 = R.attr.state_liftable;
        if (!z) {
            i2 = -R.attr.state_liftable;
        }
        iArr[0] = i2;
        int i3 = R.attr.state_lifted;
        if (!z || !this.A1) {
            i3 = -R.attr.state_lifted;
        }
        iArr[1] = i3;
        int i4 = R.attr.state_collapsible;
        if (!z) {
            i4 = -R.attr.state_collapsible;
        }
        iArr[2] = i4;
        int i5 = R.attr.state_collapsed;
        if (!z || !this.A1) {
            i5 = -R.attr.state_collapsed;
        }
        iArr[3] = i5;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference weakReference = this.D1;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.D1 = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        WeakHashMap weakHashMap = rsc.a;
        boolean z2 = true;
        if (getFitsSystemWindows() && getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                int topInset = getTopInset();
                for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                    getChildAt(childCount).offsetTopAndBottom(topInset);
                }
            }
        }
        c();
        this.e = false;
        int childCount2 = getChildCount();
        for (int i5 = 0; i5 < childCount2; i5++) {
            if (((hw) getChildAt(i5).getLayoutParams()).c != null) {
                this.e = true;
                break;
            }
        }
        Drawable drawable = this.L1;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.y1) {
            return;
        }
        if (!this.B1) {
            int childCount3 = getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 >= childCount3) {
                    z2 = false;
                    break;
                }
                int i7 = ((hw) getChildAt(i6).getLayoutParams()).a;
                if ((i7 & 1) == 1 && (i7 & 10) != 0) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        if (this.z1 != z2) {
            this.z1 = z2;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824) {
            WeakHashMap weakHashMap = rsc.a;
            if (getFitsSystemWindows() && getChildCount() > 0) {
                View childAt = getChildAt(0);
                if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                    int measuredHeight = getMeasuredHeight();
                    if (mode == Integer.MIN_VALUE) {
                        measuredHeight = icf.b(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i2));
                    } else if (mode == 0) {
                        measuredHeight += getTopInset();
                    }
                    setMeasuredDimension(getMeasuredWidth(), measuredHeight);
                }
            }
        }
        c();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof kr7) {
            ((kr7) background).f(f);
        }
    }

    public void setExpanded(boolean z) {
        WeakHashMap weakHashMap = rsc.a;
        d(z, isLaidOut(), true);
    }

    public void setLiftOnScroll(boolean z) {
        this.B1 = z;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.C1 = -1;
        if (view != null) {
            this.D1 = new WeakReference(view);
            return;
        }
        WeakReference weakReference = this.D1;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.D1 = null;
    }

    public void setLiftOnScrollTargetViewId(int i) {
        this.C1 = i;
        WeakReference weakReference = this.D1;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.D1 = null;
    }

    public void setLiftableOverrideEnabled(boolean z) {
        this.y1 = z;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i == 1) {
            super.setOrientation(i);
        } else {
            oq3.n("AppBarLayout is always vertical and does not support horizontal orientation");
        }
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.L1;
        if (drawable2 != drawable) {
            Integer numValueOf = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.L1 = drawableMutate;
            if (drawableMutate instanceof kr7) {
                numValueOf = Integer.valueOf(((kr7) drawableMutate).H1);
            } else {
                ColorStateList colorStateListB = sof.b(drawableMutate);
                if (colorStateListB != null) {
                    numValueOf = Integer.valueOf(colorStateListB.getDefaultColor());
                }
            }
            this.M1 = numValueOf;
            Drawable drawable3 = this.L1;
            boolean z = false;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.L1.setState(getDrawableState());
                }
                Drawable drawable4 = this.L1;
                WeakHashMap weakHashMap = rsc.a;
                drawable4.setLayoutDirection(getLayoutDirection());
                this.L1.setVisible(getVisibility() == 0, false);
                this.L1.setCallback(this);
            }
            if (this.L1 != null && getTopInset() > 0) {
                z = true;
            }
            setWillNotDraw(!z);
            WeakHashMap weakHashMap2 = rsc.a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarForegroundColor(int i) {
        setStatusBarForeground(new ColorDrawable(i));
    }

    public void setStatusBarForegroundResource(int i) {
        setStatusBarForeground(dmd.o(getContext(), i));
    }

    @Deprecated
    public void setTargetElevation(float f) {
        oof.b(this, f);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.L1;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.L1;
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return b(layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return b(layoutParams);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static class BaseBehavior<T extends AppBarLayout> extends gm5 {
        public int j;
        public int k;
        public ValueAnimator l;
        public SavedState m;
        public WeakReference n;

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new c();
            public boolean c;
            public boolean d;
            public int e;
            public float f;
            public boolean g;

            public SavedState(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.c = parcel.readByte() != 0;
                this.d = parcel.readByte() != 0;
                this.e = parcel.readInt();
                this.f = parcel.readFloat();
                this.g = parcel.readByte() != 0;
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                super.writeToParcel(parcel, i);
                parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.e);
                parcel.writeFloat(this.f);
                parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(0);
            this.f = -1;
            this.h = -1;
        }

        public static View C(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if ((childAt instanceof wc8) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x005c  */
        public static void G(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, boolean z) {
            View childAt;
            boolean zF;
            int iAbs = Math.abs(i);
            int childCount = appBarLayout.getChildCount();
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    childAt = null;
                    break;
                }
                childAt = appBarLayout.getChildAt(i3);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    break;
                } else {
                    i3++;
                }
            }
            if (childAt != null) {
                int i4 = ((hw) childAt.getLayoutParams()).a;
                if ((i4 & 1) != 0) {
                    WeakHashMap weakHashMap = rsc.a;
                    int minimumHeight = childAt.getMinimumHeight();
                    zF = true;
                    if (i2 <= 0 || (i4 & 12) == 0 ? (i4 & 2) == 0 || (-i) < (childAt.getBottom() - minimumHeight) - appBarLayout.getTopInset() : (-i) < (childAt.getBottom() - minimumHeight) - appBarLayout.getTopInset()) {
                        zF = false;
                    }
                } else {
                    zF = false;
                }
            } else {
                zF = false;
            }
            if (appBarLayout.B1) {
                zF = appBarLayout.f(C(coordinatorLayout));
            }
            boolean zE = appBarLayout.e(zF);
            if (!z) {
                if (zE) {
                    List list = (List) ((t6b) coordinatorLayout.b.c).get(appBarLayout);
                    ArrayList arrayList = coordinatorLayout.d;
                    arrayList.clear();
                    if (list != null) {
                        arrayList.addAll(list);
                    }
                    int size = arrayList.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        jg3 jg3Var = ((mg3) ((View) arrayList.get(i5)).getLayoutParams()).a;
                        if (jg3Var instanceof ScrollingViewBehavior) {
                            if (((ScrollingViewBehavior) jg3Var).f == 0) {
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (appBarLayout.getBackground() != null) {
                appBarLayout.getBackground().jumpToCurrentState();
            }
            if (appBarLayout.getForeground() != null) {
                appBarLayout.getForeground().jumpToCurrentState();
            }
            if (appBarLayout.getStateListAnimator() != null) {
                appBarLayout.getStateListAnimator().jumpToCurrentState();
            }
        }

        public final void B(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
            int iAbs = Math.abs(y() - i);
            float fAbs = Math.abs(0.0f);
            int iRound = fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / appBarLayout.getHeight()) + 1.0f) * 150.0f);
            int iY = y();
            ValueAnimator valueAnimator = this.l;
            if (iY == i) {
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.l.cancel();
                return;
            }
            if (valueAnimator == null) {
                ValueAnimator valueAnimator2 = new ValueAnimator();
                this.l = valueAnimator2;
                valueAnimator2.setInterpolator(hu.d);
                this.l.addUpdateListener(new a(coordinatorLayout, this, appBarLayout));
            } else {
                valueAnimator.cancel();
            }
            this.l.setDuration(Math.min(iRound, 600));
            this.l.setIntValues(iY, i);
            this.l.start();
        }

        /* JADX WARN: Code duplicated, block: B:9:0x002b  */
        public final void D(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int[] iArr) {
            AppBarLayout appBarLayout2;
            int i2;
            int downNestedPreScrollRange;
            if (i == 0) {
                appBarLayout2 = appBarLayout;
            } else {
                if (i < 0) {
                    i2 = -appBarLayout.getTotalScrollRange();
                    downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange() + i2;
                } else {
                    i2 = -appBarLayout.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                int i3 = i2;
                int i4 = downNestedPreScrollRange;
                if (i3 != i4) {
                    appBarLayout2 = appBarLayout;
                    iArr[1] = z(coordinatorLayout, appBarLayout2, y() - i, i3, i4);
                } else {
                    appBarLayout2 = appBarLayout;
                }
            }
            if (appBarLayout2.B1) {
                appBarLayout2.e(appBarLayout2.f(view));
            }
        }

        public final SavedState E(Parcelable parcelable, AppBarLayout appBarLayout) {
            int iW = w();
            int childCount = appBarLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = appBarLayout.getChildAt(i);
                int bottom = childAt.getBottom() + iW;
                if (childAt.getTop() + iW <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbsSavedState.b;
                    }
                    SavedState savedState = new SavedState(parcelable);
                    boolean z = iW == 0;
                    savedState.d = z;
                    savedState.c = !z && (-iW) >= appBarLayout.getTotalScrollRange();
                    savedState.e = i;
                    WeakHashMap weakHashMap = rsc.a;
                    savedState.g = bottom == appBarLayout.getTopInset() + childAt.getMinimumHeight();
                    savedState.f = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return null;
        }

        public final void F(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int paddingTop = appBarLayout.getPaddingTop() + appBarLayout.getTopInset();
            int iY = y() - paddingTop;
            int childCount = appBarLayout.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    i = -1;
                    break;
                }
                View childAt = appBarLayout.getChildAt(i);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                hw hwVar = (hw) childAt.getLayoutParams();
                if ((hwVar.a & 32) == 32) {
                    top -= ((LinearLayout.LayoutParams) hwVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) hwVar).bottomMargin;
                }
                int i2 = -iY;
                if (top <= i2 && bottom >= i2) {
                    break;
                } else {
                    i++;
                }
            }
            if (i >= 0) {
                View childAt2 = appBarLayout.getChildAt(i);
                hw hwVar2 = (hw) childAt2.getLayoutParams();
                int i3 = hwVar2.a;
                if ((i3 & 17) == 17) {
                    int topInset = -childAt2.getTop();
                    int minimumHeight = -childAt2.getBottom();
                    if (i == 0) {
                        WeakHashMap weakHashMap = rsc.a;
                        if (appBarLayout.getFitsSystemWindows() && childAt2.getFitsSystemWindows()) {
                            topInset -= appBarLayout.getTopInset();
                        }
                    }
                    if ((i3 & 2) == 2) {
                        WeakHashMap weakHashMap2 = rsc.a;
                        minimumHeight += childAt2.getMinimumHeight();
                    } else if ((i3 & 5) == 5) {
                        WeakHashMap weakHashMap3 = rsc.a;
                        int minimumHeight2 = childAt2.getMinimumHeight() + minimumHeight;
                        if (iY < minimumHeight2) {
                            topInset = minimumHeight2;
                        } else {
                            minimumHeight = minimumHeight2;
                        }
                    }
                    if ((i3 & 32) == 32) {
                        topInset += ((LinearLayout.LayoutParams) hwVar2).topMargin;
                        minimumHeight -= ((LinearLayout.LayoutParams) hwVar2).bottomMargin;
                    }
                    if (iY < (minimumHeight + topInset) / 2) {
                        topInset = minimumHeight;
                    }
                    B(coordinatorLayout, appBarLayout, icf.b(topInset + paddingTop, -appBarLayout.getTotalScrollRange(), 0));
                }
            }
        }

        @Override // defpackage.qtc, defpackage.jg3
        public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
            int iRound;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            super.l(coordinatorLayout, appBarLayout, i);
            int pendingAction = appBarLayout.getPendingAction();
            SavedState savedState = this.m;
            if (savedState == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i2 = -appBarLayout.getUpNestedPreScrollRange();
                        if (z) {
                            B(coordinatorLayout, appBarLayout, i2);
                        } else {
                            A(coordinatorLayout, appBarLayout, i2);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z) {
                            B(coordinatorLayout, appBarLayout, 0);
                        } else {
                            A(coordinatorLayout, appBarLayout, 0);
                        }
                    }
                }
            } else if (savedState.c) {
                A(coordinatorLayout, appBarLayout, -appBarLayout.getTotalScrollRange());
            } else if (savedState.d) {
                A(coordinatorLayout, appBarLayout, 0);
            } else {
                View childAt = appBarLayout.getChildAt(savedState.e);
                int i3 = -childAt.getBottom();
                if (this.m.g) {
                    WeakHashMap weakHashMap = rsc.a;
                    iRound = appBarLayout.getTopInset() + childAt.getMinimumHeight() + i3;
                } else {
                    iRound = Math.round(childAt.getHeight() * this.m.f) + i3;
                }
                A(coordinatorLayout, appBarLayout, iRound);
            }
            appBarLayout.f = 0;
            this.m = null;
            int iB = icf.b(w(), -appBarLayout.getTotalScrollRange(), 0);
            c62 c62Var = this.a;
            if (c62Var == null) {
                this.b = iB;
            } else if (c62Var.d != iB) {
                c62Var.d = iB;
                c62Var.c();
            }
            G(coordinatorLayout, appBarLayout, w(), 0, true);
            appBarLayout.a = w();
            if (!appBarLayout.willNotDraw()) {
                WeakHashMap weakHashMap2 = rsc.a;
                appBarLayout.postInvalidateOnAnimation();
            }
            WeakHashMap weakHashMap3 = rsc.a;
            if (osc.a(coordinatorLayout) != null) {
                return true;
            }
            rsc.j(coordinatorLayout, new b(coordinatorLayout, this, appBarLayout));
            return true;
        }

        @Override // defpackage.jg3
        public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((ViewGroup.MarginLayoutParams) ((mg3) appBarLayout.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.q(appBarLayout, i, i2, View.MeasureSpec.makeMeasureSpec(0, 0));
            return true;
        }

        @Override // defpackage.jg3
        public final /* bridge */ /* synthetic */ void o(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
            D(coordinatorLayout, (AppBarLayout) view, view2, i2, iArr);
        }

        @Override // defpackage.jg3
        public final void p(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
            BaseBehavior<T> baseBehavior;
            CoordinatorLayout coordinatorLayout2;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (i3 < 0) {
                baseBehavior = this;
                coordinatorLayout2 = coordinatorLayout;
                iArr[1] = baseBehavior.z(coordinatorLayout2, appBarLayout, y() - i3, -appBarLayout.getDownNestedScrollRange(), 0);
            } else {
                baseBehavior = this;
                coordinatorLayout2 = coordinatorLayout;
            }
            if (i3 == 0) {
                WeakHashMap weakHashMap = rsc.a;
                if (osc.a(coordinatorLayout2) != null) {
                    return;
                }
                rsc.j(coordinatorLayout2, new b(coordinatorLayout2, baseBehavior, appBarLayout));
            }
        }

        @Override // defpackage.jg3
        public final void r(View view, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                this.m = (SavedState) parcelable;
            } else {
                this.m = null;
            }
        }

        @Override // defpackage.jg3
        public final Parcelable s(View view) {
            android.view.AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            SavedState savedStateE = E(absSavedState, (AppBarLayout) view);
            return savedStateE == null ? absSavedState : savedStateE;
        }

        @Override // defpackage.jg3
        public final boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
            ValueAnimator valueAnimator;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            boolean z = (i & 2) != 0 && (appBarLayout.B1 || (appBarLayout.getTotalScrollRange() != 0 && coordinatorLayout.getHeight() - view2.getHeight() <= appBarLayout.getHeight()));
            if (z && (valueAnimator = this.l) != null) {
                valueAnimator.cancel();
            }
            this.n = null;
            this.k = i2;
            return z;
        }

        @Override // defpackage.jg3
        public final void u(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.k == 0 || i == 1) {
                F(coordinatorLayout, appBarLayout);
                if (appBarLayout.B1) {
                    appBarLayout.e(appBarLayout.f(view2));
                }
            }
            this.n = new WeakReference(view2);
        }

        @Override // defpackage.gm5
        public final int y() {
            return w() + this.j;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0187 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:40:0x00af  */
        /* JADX WARN: Code duplicated, block: B:43:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:73:0x0174  */
        /* JADX WARN: Code duplicated, block: B:75:0x0184  */
        /* JADX WARN: Code duplicated, block: B:79:0x0196  */
        /* JADX WARN: Code duplicated, block: B:81:0x019d  */
        @Override // defpackage.gm5
        public final int z(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
            int top;
            boolean z;
            List list;
            int i4;
            View view2;
            jg3 jg3Var;
            int i5;
            c96 c96Var;
            int topInset;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int iY = y();
            int i6 = 0;
            if (i2 == 0 || iY < i2 || iY > i3) {
                this.j = 0;
            } else {
                int iB = icf.b(i, i2, i3);
                if (iY != iB) {
                    if (!appBarLayout.e) {
                        top = iB;
                        break;
                    }
                    int iAbs = Math.abs(iB);
                    int childCount = appBarLayout.getChildCount();
                    int i7 = 0;
                    while (true) {
                        if (i7 < childCount) {
                            View childAt = appBarLayout.getChildAt(i7);
                            hw hwVar = (hw) childAt.getLayoutParams();
                            Interpolator interpolator = hwVar.c;
                            if (iAbs < childAt.getTop() || iAbs > childAt.getBottom()) {
                                i7++;
                            } else if (interpolator != null) {
                                int i8 = hwVar.a;
                                if ((i8 & 1) != 0) {
                                    topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) hwVar).topMargin + ((LinearLayout.LayoutParams) hwVar).bottomMargin;
                                    if ((i8 & 2) != 0) {
                                        WeakHashMap weakHashMap = rsc.a;
                                        topInset -= childAt.getMinimumHeight();
                                    }
                                } else {
                                    topInset = 0;
                                }
                                WeakHashMap weakHashMap2 = rsc.a;
                                if (childAt.getFitsSystemWindows()) {
                                    topInset -= appBarLayout.getTopInset();
                                }
                                if (topInset > 0) {
                                    float f = topInset;
                                    top = (childAt.getTop() + Math.round(interpolator.getInterpolation((iAbs - childAt.getTop()) / f) * f)) * Integer.signum(iB);
                                    break;
                                }
                            }
                        }
                        top = iB;
                        break;
                    }
                    c62 c62Var = this.a;
                    if (c62Var != null) {
                        if (c62Var.d != top) {
                            c62Var.d = top;
                            c62Var.c();
                            z = true;
                        }
                        int i9 = iY - iB;
                        this.j = iB - top;
                        if (z) {
                            for (i5 = 0; i5 < appBarLayout.getChildCount(); i5++) {
                                hw hwVar2 = (hw) appBarLayout.getChildAt(i5).getLayoutParams();
                                c96Var = hwVar2.b;
                                if (c96Var == null && (hwVar2.a & 1) != 0) {
                                    View childAt2 = appBarLayout.getChildAt(i5);
                                    float fW = w();
                                    Rect rect = (Rect) c96Var.c;
                                    Rect rect2 = (Rect) c96Var.b;
                                    childAt2.getDrawingRect(rect2);
                                    appBarLayout.offsetDescendantRectToMyCoords(childAt2, rect2);
                                    rect2.offset(0, -appBarLayout.getTopInset());
                                    float fAbs = rect2.top - Math.abs(fW);
                                    if (fAbs <= 0.0f) {
                                        float fAbs2 = Math.abs(fAbs / rect2.height());
                                        float f2 = 1.0f - (fAbs2 >= 0.0f ? fAbs2 > 1.0f ? 1.0f : fAbs2 : 0.0f);
                                        float fHeight = (-fAbs) - ((rect2.height() * 0.3f) * (1.0f - (f2 * f2)));
                                        childAt2.setTranslationY(fHeight);
                                        childAt2.getDrawingRect(rect);
                                        rect.offset(0, (int) (-fHeight));
                                        if (fHeight >= rect.height()) {
                                            childAt2.setVisibility(4);
                                        } else {
                                            childAt2.setVisibility(0);
                                        }
                                        WeakHashMap weakHashMap3 = rsc.a;
                                        childAt2.setClipBounds(rect);
                                    } else {
                                        WeakHashMap weakHashMap4 = rsc.a;
                                        childAt2.setClipBounds(null);
                                        childAt2.setTranslationY(0.0f);
                                        childAt2.setVisibility(0);
                                    }
                                }
                            }
                        }
                        if (!z && appBarLayout.e && (list = (List) ((t6b) coordinatorLayout.b.c).get(appBarLayout)) != null && !list.isEmpty()) {
                            for (i4 = 0; i4 < list.size(); i4++) {
                                view2 = (View) list.get(i4);
                                jg3Var = ((mg3) view2.getLayoutParams()).a;
                                if (jg3Var != null) {
                                    jg3Var.h(coordinatorLayout, view2, appBarLayout);
                                }
                            }
                        }
                        appBarLayout.a = w();
                        if (!appBarLayout.willNotDraw()) {
                            WeakHashMap weakHashMap5 = rsc.a;
                            appBarLayout.postInvalidateOnAnimation();
                        }
                        G(coordinatorLayout, appBarLayout, iB, iB < iY ? -1 : 1, false);
                        i6 = i9;
                    } else {
                        this.b = top;
                    }
                    z = false;
                    int i10 = iY - iB;
                    this.j = iB - top;
                    if (z) {
                        while (i5 < appBarLayout.getChildCount()) {
                            hw hwVar3 = (hw) appBarLayout.getChildAt(i5).getLayoutParams();
                            c96Var = hwVar3.b;
                            if (c96Var == null) {
                            }
                        }
                    }
                    if (!z) {
                        while (i4 < list.size()) {
                            view2 = (View) list.get(i4);
                            jg3Var = ((mg3) view2.getLayoutParams()).a;
                            if (jg3Var != null) {
                                jg3Var.h(coordinatorLayout, view2, appBarLayout);
                            }
                        }
                    }
                    appBarLayout.a = w();
                    if (!appBarLayout.willNotDraw()) {
                        WeakHashMap weakHashMap6 = rsc.a;
                        appBarLayout.postInvalidateOnAnimation();
                    }
                    G(coordinatorLayout, appBarLayout, iB, iB < iY ? -1 : 1, false);
                    i6 = i10;
                }
            }
            WeakHashMap weakHashMap7 = rsc.a;
            if (osc.a(coordinatorLayout) != null) {
                return i6;
            }
            rsc.j(coordinatorLayout, new b(coordinatorLayout, this, appBarLayout));
            return i6;
        }

        public BaseBehavior() {
            this.f = -1;
            this.h = -1;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        hw hwVar = new hw(-1, -2);
        hwVar.a = 1;
        return hwVar;
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static class ScrollingViewBehavior extends im5 {
        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(0);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xi9.n);
            this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public static AppBarLayout z(ArrayList arrayList) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                View view = (View) arrayList.get(i);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // defpackage.jg3
        public final boolean f(View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // defpackage.jg3
        public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            jg3 jg3Var = ((mg3) view2.getLayoutParams()).a;
            if (jg3Var instanceof BaseBehavior) {
                int bottom = (((view2.getBottom() - view.getTop()) + ((BaseBehavior) jg3Var).j) + this.e) - y(view2);
                WeakHashMap weakHashMap = rsc.a;
                view.offsetTopAndBottom(bottom);
            }
            if (!(view2 instanceof AppBarLayout)) {
                return false;
            }
            AppBarLayout appBarLayout = (AppBarLayout) view2;
            if (!appBarLayout.B1) {
                return false;
            }
            appBarLayout.e(appBarLayout.f(view));
            return false;
        }

        @Override // defpackage.jg3
        public final void i(CoordinatorLayout coordinatorLayout, View view) {
            if (view instanceof AppBarLayout) {
                rsc.j(coordinatorLayout, null);
            }
        }

        @Override // defpackage.jg3
        public final boolean q(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
            AppBarLayout appBarLayoutZ = z(coordinatorLayout.j(view));
            if (appBarLayoutZ != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                int width = coordinatorLayout.getWidth();
                int height = coordinatorLayout.getHeight();
                Rect rect3 = this.c;
                rect3.set(0, 0, width, height);
                if (!rect3.contains(rect2)) {
                    appBarLayoutZ.d(false, !z, true);
                    return true;
                }
            }
            return false;
        }

        public ScrollingViewBehavior() {
        }
    }

    public AppBarLayout(Context context) {
        this(context, null);
    }
}
