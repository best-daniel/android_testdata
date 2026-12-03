package com.google.android.material.sidesheet;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.pickle.client.R;
import defpackage.ar7;
import defpackage.ch0;
import defpackage.co0;
import defpackage.d1;
import defpackage.d9;
import defpackage.f3b;
import defpackage.fx4;
import defpackage.hh3;
import defpackage.hu;
import defpackage.i5;
import defpackage.j;
import defpackage.jg3;
import defpackage.ji0;
import defpackage.kr7;
import defpackage.lb8;
import defpackage.lr7;
import defpackage.m17;
import defpackage.mg3;
import defpackage.mr7;
import defpackage.mx0;
import defpackage.nsc;
import defpackage.oq;
import defpackage.oq3;
import defpackage.qq6;
import defpackage.rsc;
import defpackage.vs3;
import defpackage.vsc;
import defpackage.xbf;
import defpackage.xi9;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends jg3 implements ar7 {
    public m17 a;
    public final kr7 b;
    public final ColorStateList c;
    public final f3b d;
    public final j e;
    public final float f;
    public final boolean g;
    public int h;
    public vsc i;
    public boolean j;
    public final float k;
    public int l;
    public int m;
    public int n;
    public int o;
    public WeakReference p;
    public WeakReference q;
    public final int r;
    public VelocityTracker s;
    public mr7 t;
    public int u;
    public final LinkedHashSet v;
    public final mx0 w;

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        this.e = new j(this);
        this.g = true;
        this.h = 5;
        this.k = 0.1f;
        this.r = -1;
        this.v = new LinkedHashSet();
        this.w = new mx0(this, 1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xi9.p);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.c = xbf.f(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.d = f3b.a(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).c();
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, -1);
            this.r = resourceId;
            WeakReference weakReference = this.q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.q = null;
            WeakReference weakReference2 = this.p;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap weakHashMap = rsc.a;
                    if (view.isLaidOut()) {
                        view.requestLayout();
                    }
                }
            }
        }
        f3b f3bVar = this.d;
        if (f3bVar != null) {
            kr7 kr7Var = new kr7(f3bVar);
            this.b = kr7Var;
            kr7Var.e(context);
            ColorStateList colorStateList = this.c;
            if (colorStateList != null) {
                this.b.g(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.b.setTint(typedValue.data);
            }
        }
        this.f = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        this.g = typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public final void A() {
        View view;
        WeakReference weakReference = this.p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        rsc.h(view, 262144);
        rsc.e(view, 0);
        rsc.h(view, 1048576);
        rsc.e(view, 0);
        int i = 4;
        int i2 = 5;
        if (this.h != 5) {
            rsc.i(view, i5.k, new vs3(this, i2, i));
        }
        int i3 = 3;
        if (this.h != 3) {
            rsc.i(view, i5.i, new vs3(this, i3, i));
        }
    }

    @Override // defpackage.ar7
    public final void a() {
        int i;
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        final int i2;
        mr7 mr7Var = this.t;
        if (mr7Var == null) {
            return;
        }
        co0 co0Var = mr7Var.f;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
        mr7Var.f = null;
        if (co0Var == null || Build.VERSION.SDK_INT < 34) {
            w(5);
            return;
        }
        m17 m17Var = this.a;
        int i3 = (m17Var == null || m17Var.f() == 0) ? 5 : 3;
        d9 d9Var = new d9(this, 5);
        WeakReference weakReference = this.q;
        final View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            switch (this.a.a) {
                case 0:
                    i2 = marginLayoutParams.leftMargin;
                    break;
                default:
                    i2 = marginLayoutParams.rightMargin;
                    break;
            }
            animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: t5b
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.a.a.h(marginLayoutParams, hu.c(i2, valueAnimator.getAnimatedFraction(), 0));
                    view.requestLayout();
                }
            };
        }
        View view2 = mr7Var.b;
        boolean z = co0Var.d == 0;
        WeakHashMap weakHashMap = rsc.a;
        boolean z2 = (Gravity.getAbsoluteGravity(i3, view2.getLayoutDirection()) & 3) == 3;
        float scaleX = view2.getScaleX() * view2.getWidth();
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            i = z2 ? marginLayoutParams2.leftMargin : marginLayoutParams2.rightMargin;
        } else {
            i = 0;
        }
        float f = scaleX + i;
        Property property = View.TRANSLATION_X;
        if (z2) {
            f = -f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, f);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.setInterpolator(new fx4(1));
        objectAnimatorOfFloat.setDuration(hu.c(mr7Var.c, co0Var.c, mr7Var.d));
        objectAnimatorOfFloat.addListener(new lr7(mr7Var, z, i3));
        objectAnimatorOfFloat.addListener(d9Var);
        objectAnimatorOfFloat.start();
    }

    @Override // defpackage.ar7
    public final void b(co0 co0Var) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        mr7 mr7Var = this.t;
        if (mr7Var == null) {
            return;
        }
        m17 m17Var = this.a;
        int i = (m17Var == null || m17Var.f() == 0) ? 5 : 3;
        if (mr7Var.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        co0 co0Var2 = mr7Var.f;
        mr7Var.f = co0Var;
        if (co0Var2 != null) {
            mr7Var.a(co0Var.c, i, co0Var.d == 0);
        }
        WeakReference weakReference = this.p;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.p.get();
        WeakReference weakReference2 = this.q;
        View view2 = weakReference2 != null ? (View) weakReference2.get() : null;
        if (view2 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) == null) {
            return;
        }
        this.a.h(marginLayoutParams, (int) ((view.getScaleX() * this.l) + this.o));
        view2.requestLayout();
    }

    @Override // defpackage.ar7
    public final void c(co0 co0Var) {
        mr7 mr7Var = this.t;
        if (mr7Var == null) {
            return;
        }
        mr7Var.f = co0Var;
    }

    @Override // defpackage.ar7
    public final void d() {
        mr7 mr7Var = this.t;
        if (mr7Var == null) {
            return;
        }
        View view = mr7Var.b;
        if (mr7Var.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        co0 co0Var = mr7Var.f;
        mr7Var.f = null;
        if (co0Var == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(mr7Var.e);
        animatorSet.start();
    }

    @Override // defpackage.jg3
    public final void g(mg3 mg3Var) {
        this.p = null;
        this.i = null;
        this.t = null;
    }

    @Override // defpackage.jg3
    public final void j() {
        this.p = null;
        this.i = null;
        this.t = null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:18:0x0033  */
    /* JADX WARN: Code duplicated, block: B:26:0x0040  */
    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.jg3
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int actionMasked;
        VelocityTracker velocityTrackerObtain;
        vsc vscVar;
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            WeakHashMap weakHashMap = rsc.a;
            if (nsc.a(view) != null) {
                if (this.g) {
                    actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 0 && (velocityTracker = this.s) != null) {
                        velocityTracker.recycle();
                        this.s = null;
                    }
                    velocityTrackerObtain = this.s;
                    if (velocityTrackerObtain == null) {
                        velocityTrackerObtain = VelocityTracker.obtain();
                        this.s = velocityTrackerObtain;
                    }
                    velocityTrackerObtain.addMovement(motionEvent);
                    if (actionMasked == 0) {
                        this.u = (int) motionEvent.getX();
                    } else if ((actionMasked != 1 || actionMasked == 3) && this.j) {
                        this.j = false;
                        return false;
                    }
                    return this.j && (vscVar = this.i) != null && vscVar.p(motionEvent);
                }
            }
        } else if (this.g) {
            actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                velocityTracker.recycle();
                this.s = null;
            }
            velocityTrackerObtain = this.s;
            if (velocityTrackerObtain == null) {
                velocityTrackerObtain = VelocityTracker.obtain();
                this.s = velocityTrackerObtain;
            }
            velocityTrackerObtain.addMovement(motionEvent);
            if (actionMasked == 0) {
                if (actionMasked != 1) {
                    this.j = false;
                    return false;
                }
                this.j = false;
                return false;
            }
            this.u = (int) motionEvent.getX();
            if (this.j) {
            }
        }
        this.j = true;
        return false;
    }

    @Override // defpackage.jg3
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        View view2;
        View view3;
        int left;
        int i2;
        int iE;
        int i3;
        View viewFindViewById;
        WeakHashMap weakHashMap = rsc.a;
        int i4 = 1;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        WeakReference weakReference = this.p;
        kr7 kr7Var = this.b;
        int i5 = 0;
        if (weakReference == null) {
            this.p = new WeakReference(view);
            this.t = new mr7(view);
            if (kr7Var != null) {
                view.setBackground(kr7Var);
                float elevation = this.f;
                if (elevation == -1.0f) {
                    elevation = view.getElevation();
                }
                kr7Var.f(elevation);
            } else {
                ColorStateList colorStateList = this.c;
                if (colorStateList != null) {
                    view.setBackgroundTintList(colorStateList);
                }
            }
            int i6 = this.h == 5 ? 4 : 0;
            if (view.getVisibility() != i6) {
                view.setVisibility(i6);
            }
            A();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            if (nsc.a(view) == null) {
                rsc.k(view, view.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        int i7 = Gravity.getAbsoluteGravity(((mg3) view.getLayoutParams()).c, i) == 3 ? 1 : 0;
        m17 m17Var = this.a;
        if (m17Var == null || m17Var.f() != i7) {
            mg3 mg3Var = null;
            f3b f3bVar = this.d;
            if (i7 == 0) {
                this.a = new m17(this, i4);
                if (f3bVar != null) {
                    WeakReference weakReference2 = this.p;
                    if (weakReference2 != null && (view3 = (View) weakReference2.get()) != null && (view3.getLayoutParams() instanceof mg3)) {
                        mg3Var = (mg3) view3.getLayoutParams();
                    }
                    if (mg3Var == null || ((ViewGroup.MarginLayoutParams) mg3Var).rightMargin <= 0) {
                        ji0 ji0VarD = f3bVar.d();
                        ji0VarD.f = new d1(0.0f);
                        ji0VarD.g = new d1(0.0f);
                        f3b f3bVarC = ji0VarD.c();
                        if (kr7Var != null) {
                            kr7Var.setShapeAppearanceModel(f3bVarC);
                        }
                    }
                }
            } else {
                if (i7 != 1) {
                    oq3.n(qq6.f(i7, "Invalid sheet edge position value: ", ". Must be 0 or 1."));
                    return false;
                }
                this.a = new m17(this, i5);
                if (f3bVar != null) {
                    WeakReference weakReference3 = this.p;
                    if (weakReference3 != null && (view2 = (View) weakReference3.get()) != null && (view2.getLayoutParams() instanceof mg3)) {
                        mg3Var = (mg3) view2.getLayoutParams();
                    }
                    if (mg3Var == null || ((ViewGroup.MarginLayoutParams) mg3Var).leftMargin <= 0) {
                        ji0 ji0VarD2 = f3bVar.d();
                        ji0VarD2.e = new d1(0.0f);
                        ji0VarD2.h = new d1(0.0f);
                        f3b f3bVarC2 = ji0VarD2.c();
                        if (kr7Var != null) {
                            kr7Var.setShapeAppearanceModel(f3bVarC2);
                        }
                    }
                }
            }
        }
        if (this.i == null) {
            this.i = new vsc(coordinatorLayout.getContext(), coordinatorLayout, this.w);
        }
        int iE2 = this.a.e(view);
        coordinatorLayout.p(view, i);
        this.m = coordinatorLayout.getWidth();
        switch (this.a.a) {
            case 0:
                left = coordinatorLayout.getLeft();
                break;
            default:
                left = coordinatorLayout.getRight();
                break;
        }
        this.n = left;
        this.l = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams != null) {
            switch (this.a.a) {
                case 0:
                    i2 = marginLayoutParams.leftMargin;
                    break;
                default:
                    i2 = marginLayoutParams.rightMargin;
                    break;
            }
        } else {
            i2 = 0;
        }
        this.o = i2;
        int i8 = this.h;
        if (i8 == 1 || i8 == 2) {
            iE = iE2 - this.a.e(view);
        } else if (i8 == 3) {
            iE = 0;
        } else {
            if (i8 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.h);
            }
            iE = this.a.d();
        }
        view.offsetLeftAndRight(iE);
        if (this.q == null && (i3 = this.r) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i3)) != null) {
            this.q = new WeakReference(viewFindViewById);
        }
        Iterator it = this.v.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                lb8.a();
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.jg3
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // defpackage.jg3
    public final void r(View view, Parcelable parcelable) {
        int i = ((SavedState) parcelable).c;
        if (i == 1 || i == 2) {
            i = 5;
        }
        this.h = i;
    }

    @Override // defpackage.jg3
    public final Parcelable s(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new SavedState(this);
    }

    @Override // defpackage.jg3
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.h == 1 && actionMasked == 0) {
            return true;
        }
        if (y()) {
            this.i.j(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.s) != null) {
            velocityTracker.recycle();
            this.s = null;
        }
        VelocityTracker velocityTrackerObtain = this.s;
        if (velocityTrackerObtain == null) {
            velocityTrackerObtain = VelocityTracker.obtain();
            this.s = velocityTrackerObtain;
        }
        velocityTrackerObtain.addMovement(motionEvent);
        if (y() && actionMasked == 2 && !this.j && y()) {
            float fAbs = Math.abs(this.u - motionEvent.getX());
            vsc vscVar = this.i;
            if (fAbs > vscVar.b) {
                vscVar.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.j;
    }

    public final void w(int i) {
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(ch0.l(new StringBuilder("STATE_"), i == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        WeakReference weakReference = this.p;
        if (weakReference == null || weakReference.get() == null) {
            x(i);
            return;
        }
        View view = (View) this.p.get();
        oq oqVar = new oq(this, i, 8);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = rsc.a;
            if (view.isAttachedToWindow()) {
                view.post(oqVar);
                return;
            }
        }
        oqVar.run();
    }

    public final void x(int i) {
        View view;
        if (this.h == i) {
            return;
        }
        this.h = i;
        WeakReference weakReference = this.p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i2 = this.h == 5 ? 4 : 0;
        if (view.getVisibility() != i2) {
            view.setVisibility(i2);
        }
        Iterator it = this.v.iterator();
        if (it.hasNext()) {
            throw hh3.h(it);
        }
        A();
    }

    public final boolean y() {
        if (this.i != null) {
            return this.g || this.h == 1;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r1.o(r0, r3.getTop()) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
    
        if (r3 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        x(2);
        r2.e.c(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z(android.view.View r3, int r4, boolean r5) {
        /*
            r2 = this;
            r0 = 3
            if (r4 == r0) goto L17
            r0 = 5
            if (r4 != r0) goto Ld
            m17 r0 = r2.a
            int r0 = r0.d()
            goto L1d
        Ld:
            java.lang.String r2 = "Invalid state to get outer edge offset: "
            java.lang.String r2 = defpackage.oe9.j(r4, r2)
            defpackage.oq3.n(r2)
            return
        L17:
            m17 r0 = r2.a
            int r0 = r0.c()
        L1d:
            vsc r1 = r2.i
            if (r1 == 0) goto L55
            if (r5 == 0) goto L2e
            int r3 = r3.getTop()
            boolean r3 = r1.o(r0, r3)
            if (r3 == 0) goto L55
            goto L4b
        L2e:
            int r5 = r3.getTop()
            r1.r = r3
            r3 = -1
            r1.c = r3
            r3 = 0
            boolean r3 = r1.h(r0, r5, r3, r3)
            if (r3 != 0) goto L49
            int r5 = r1.a
            if (r5 != 0) goto L49
            android.view.View r5 = r1.r
            if (r5 == 0) goto L49
            r5 = 0
            r1.r = r5
        L49:
            if (r3 == 0) goto L55
        L4b:
            r3 = 2
            r2.x(r3)
            j r2 = r2.e
            r2.c(r4)
            return
        L55:
            r2.x(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.sidesheet.SideSheetBehavior.z(android.view.View, int, boolean):void");
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static class SavedState extends androidx.customview.view.AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public final int c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.c = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.c);
        }

        public SavedState(SideSheetBehavior sideSheetBehavior) {
            super(AbsSavedState.EMPTY_STATE);
            this.c = sideSheetBehavior.h;
        }
    }

    public SideSheetBehavior() {
        this.e = new j(this);
        this.g = true;
        this.h = 5;
        this.k = 0.1f;
        this.r = -1;
        this.v = new LinkedHashSet();
        this.w = new mx0(this, 1);
    }
}
