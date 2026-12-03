package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.customview.view.AbsSavedState;
import defpackage.bo9;
import defpackage.bu3;
import defpackage.co9;
import defpackage.cs2;
import defpackage.d26;
import defpackage.do9;
import defpackage.dpf;
import defpackage.eo9;
import defpackage.fj9;
import defpackage.fo9;
import defpackage.g8a;
import defpackage.hh3;
import defpackage.ho9;
import defpackage.il7;
import defpackage.in0;
import defpackage.in9;
import defpackage.jn9;
import defpackage.jx4;
import defpackage.kn9;
import defpackage.lb8;
import defpackage.lqf;
import defpackage.ms4;
import defpackage.msc;
import defpackage.nn9;
import defpackage.o26;
import defpackage.omc;
import defpackage.on9;
import defpackage.oq3;
import defpackage.osc;
import defpackage.pc;
import defpackage.pn9;
import defpackage.px3;
import defpackage.qc;
import defpackage.qn9;
import defpackage.r26;
import defpackage.r47;
import defpackage.rbc;
import defpackage.rsc;
import defpackage.sn9;
import defpackage.ssc;
import defpackage.t6b;
import defpackage.tn9;
import defpackage.ttc;
import defpackage.u5c;
import defpackage.un9;
import defpackage.vn9;
import defpackage.wc5;
import defpackage.wc8;
import defpackage.wn9;
import defpackage.x21;
import defpackage.xc8;
import defpackage.xn9;
import defpackage.yn9;
import defpackage.z86;
import defpackage.zq;
import defpackage.zr3;
import defpackage.zsc;
import io.jsonwebtoken.JwtParser;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements wc8 {
    public static boolean O2 = false;
    public static boolean P2 = false;
    public static final int[] Q2 = {R.attr.nestedScrollingEnabled};
    public static final float R2 = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final boolean S2 = true;
    public static final boolean T2 = true;
    public static final boolean U2 = true;
    public static final Class[] V2;
    public static final jn9 W2;
    public static final co9 X2;
    public final Rect A1;
    public final r26 A2;
    public final Rect B1;
    public boolean B2;
    public final RectF C1;
    public ho9 C2;
    public kn9 D1;
    public final int[] D2;
    public sn9 E1;
    public xc8 E2;
    public final ArrayList F1;
    public final int[] F2;
    public final ArrayList G1;
    public final int[] G2;
    public final ArrayList H1;
    public final int[] H2;
    public jx4 I1;
    public final ArrayList I2;
    public boolean J1;
    public final in9 J2;
    public boolean K1;
    public boolean K2;
    public boolean L1;
    public int L2;
    public int M1;
    public int M2;
    public boolean N1;
    public final d26 N2;
    public boolean O1;
    public boolean P1;
    public int Q1;
    public boolean R1;
    public final AccessibilityManager S1;
    public ArrayList T1;
    public boolean U1;
    public boolean V1;
    public int W1;
    public int X1;
    public on9 Y1;
    public EdgeEffect Z1;
    public final float a;
    public EdgeEffect a2;
    public final b b;
    public EdgeEffect b2;
    public final zr3 c;
    public EdgeEffect c2;
    public SavedState d;
    public pn9 d2;
    public final qc e;
    public int e2;
    public final rbc f;
    public int f2;
    public final u5c g;
    public VelocityTracker g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public int l2;
    public un9 m2;
    public final int n2;
    public final int o2;
    public final float p2;
    public final float q2;
    public boolean r2;
    public final eo9 s2;
    public wc5 t2;
    public final cs2 u2;
    public final bo9 v2;
    public vn9 w2;
    public ArrayList x2;
    public boolean y1;
    public boolean y2;
    public final in9 z1;
    public boolean z2;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new c();
        public Parcelable c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.c = parcel.readParcelable(classLoader == null ? sn9.class.getClassLoader() : classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.c, 0);
        }
    }

    static {
        Class cls = Integer.TYPE;
        V2 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        W2 = new jn9(0);
        X2 = new co9();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        int i;
        int i2;
        Constructor constructor;
        Object[] objArr;
        super(context, attributeSet, com.pickle.client.R.attr.recyclerViewStyle);
        this.b = new b(this);
        this.c = new zr3(this);
        this.g = new u5c(8);
        this.z1 = new in9(this, 0);
        this.A1 = new Rect();
        this.B1 = new Rect();
        this.C1 = new RectF();
        this.F1 = new ArrayList();
        this.G1 = new ArrayList();
        this.H1 = new ArrayList();
        this.M1 = 0;
        this.U1 = false;
        this.V1 = false;
        this.W1 = 0;
        this.X1 = 0;
        this.Y1 = X2;
        this.d2 = new bu3();
        this.e2 = 0;
        this.f2 = -1;
        this.p2 = Float.MIN_VALUE;
        this.q2 = Float.MIN_VALUE;
        int i3 = 1;
        this.r2 = true;
        this.s2 = new eo9(this);
        this.u2 = U2 ? new cs2() : null;
        bo9 bo9Var = new bo9();
        bo9Var.a = -1;
        bo9Var.b = 0;
        bo9Var.c = 0;
        bo9Var.d = 1;
        bo9Var.e = 0;
        bo9Var.f = false;
        bo9Var.g = false;
        bo9Var.h = false;
        bo9Var.i = false;
        bo9Var.j = false;
        bo9Var.k = false;
        this.v2 = bo9Var;
        this.y2 = false;
        this.z2 = false;
        int i4 = 16;
        r26 r26Var = new r26(this, i4);
        this.A2 = r26Var;
        this.B2 = false;
        this.D2 = new int[2];
        this.F2 = new int[2];
        this.G2 = new int[2];
        this.H2 = new int[2];
        this.I2 = new ArrayList();
        this.J2 = new in9(this, i3);
        this.L2 = 0;
        this.M2 = 0;
        this.N2 = new d26(this, 18);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.l2 = viewConfiguration.getScaledTouchSlop();
        this.p2 = viewConfiguration.getScaledHorizontalScrollFactor();
        this.q2 = viewConfiguration.getScaledVerticalScrollFactor();
        this.n2 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.o2 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.d2.a = r26Var;
        this.e = new qc(new o26(this, i4));
        this.f = new rbc(new z86((Object) this));
        WeakHashMap weakHashMap = rsc.a;
        if (msc.a(this) == 0) {
            msc.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.S1 = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new ho9(this));
        int[] iArr = fj9.a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, com.pickle.client.R.attr.recyclerViewStyle, 0);
        osc.b(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, com.pickle.client.R.attr.recyclerViewStyle, 0);
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.y1 = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                oq3.n("Trying to set fast scroller without both required drawables.".concat(A()));
                throw null;
            }
            Resources resources = getContext().getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(com.pickle.client.R.dimen.fastscroll_default_thickness);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(com.pickle.client.R.dimen.fastscroll_minimum_range);
            int dimensionPixelOffset = resources.getDimensionPixelOffset(com.pickle.client.R.dimen.fastscroll_margin);
            i2 = 4;
            i = com.pickle.client.R.attr.recyclerViewStyle;
            new jx4(this, stateListDrawable, drawable, stateListDrawable2, drawable2, dimensionPixelSize, dimensionPixelSize2, dimensionPixelOffset);
        } else {
            i = com.pickle.client.R.attr.recyclerViewStyle;
            i2 = 4;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = RecyclerView.class.getPackage().getName() + JwtParser.SEPARATOR_CHAR + strTrim;
                }
                String str = strTrim;
                try {
                    Class<? extends U> clsAsSubclass = Class.forName(str, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(sn9.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(V2);
                        objArr = new Object[i2];
                        objArr[0] = context;
                        objArr[1] = attributeSet;
                        objArr[2] = Integer.valueOf(i);
                        objArr[3] = 0;
                    } catch (NoSuchMethodException e) {
                        try {
                            constructor = clsAsSubclass.getConstructor(null);
                            objArr = null;
                        } catch (NoSuchMethodException e2) {
                            e2.initCause(e);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e2);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((sn9) constructor.newInstance(objArr));
                } catch (ClassCastException e3) {
                    lb8.i(attributeSet.getPositionDescription(), ": Class is not a LayoutManager ", str, e3);
                    throw null;
                } catch (ClassNotFoundException e4) {
                    lb8.i(attributeSet.getPositionDescription(), ": Unable to find LayoutManager ", str, e4);
                    throw null;
                } catch (IllegalAccessException e5) {
                    lb8.i(attributeSet.getPositionDescription(), ": Cannot access non-public constructor ", str, e5);
                    throw null;
                } catch (InstantiationException e6) {
                    lb8.i(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", str, e6);
                    throw null;
                } catch (InvocationTargetException e7) {
                    lb8.i(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", str, e7);
                    throw null;
                }
            }
        }
        int[] iArr2 = Q2;
        int i5 = i;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i5, 0);
        osc.b(this, context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i5, 0);
        boolean z = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z);
        setTag(com.pickle.client.R.id.is_pooling_container_tag, Boolean.TRUE);
    }

    public static RecyclerView F(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView recyclerViewF = F(viewGroup.getChildAt(i));
            if (recyclerViewF != null) {
                return recyclerViewF;
            }
        }
        return null;
    }

    public static fo9 K(View view) {
        if (view == null) {
            return null;
        }
        return ((tn9) view.getLayoutParams()).a;
    }

    private xc8 getScrollingChildHelper() {
        xc8 xc8Var = this.E2;
        if (xc8Var != null) {
            return xc8Var;
        }
        xc8 xc8Var2 = new xc8(this);
        this.E2 = xc8Var2;
        return xc8Var2;
    }

    public static void j(fo9 fo9Var) {
        WeakReference weakReference = fo9Var.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == fo9Var.a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            fo9Var.b = null;
        }
    }

    public static int m(int i, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i2) {
        if (i > 0 && edgeEffect != null && dpf.a(edgeEffect) != 0.0f) {
            int iRound = Math.round(dpf.b(edgeEffect, ((-i) * 4.0f) / i2, 0.5f) * ((-i2) / 4.0f));
            if (iRound != i) {
                edgeEffect.finish();
            }
            return i - iRound;
        }
        if (i >= 0 || edgeEffect2 == null || dpf.a(edgeEffect2) == 0.0f) {
            return i;
        }
        float f = i2;
        int iRound2 = Math.round(dpf.b(edgeEffect2, (i * 4.0f) / f, 0.5f) * (f / 4.0f));
        if (iRound2 != i) {
            edgeEffect2.finish();
        }
        return i - iRound2;
    }

    public static void setDebugAssertionsEnabled(boolean z) {
        O2 = z;
    }

    public static void setVerboseLoggingEnabled(boolean z) {
        P2 = z;
    }

    public final String A() {
        return " " + super.toString() + ", adapter:" + this.D1 + ", layout:" + this.E1 + ", context:" + getContext();
    }

    public final void B(bo9 bo9Var) {
        if (getScrollState() != 2) {
            bo9Var.getClass();
            return;
        }
        OverScroller overScroller = this.s2.c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        bo9Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public final View C(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0061 A[SYNTHETIC] */
    public final boolean D(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.H1;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            jx4 jx4Var = (jx4) arrayList.get(i);
            int i2 = jx4Var.v;
            if (i2 == 1) {
                boolean zC = jx4Var.c(motionEvent.getX(), motionEvent.getY());
                boolean zB = jx4Var.b(motionEvent.getX(), motionEvent.getY());
                if (motionEvent.getAction() == 0 && (zC || zB)) {
                    if (zB) {
                        jx4Var.w = 1;
                        jx4Var.p = (int) motionEvent.getX();
                    } else if (zC) {
                        jx4Var.w = 2;
                        jx4Var.m = (int) motionEvent.getY();
                    }
                    jx4Var.e(2);
                    if (action != 3) {
                        this.I1 = jx4Var;
                        return true;
                    }
                }
            } else if (i2 != 2) {
                continue;
            } else if (action != 3) {
                this.I1 = jx4Var;
                return true;
            }
        }
        return false;
    }

    public final void E(int[] iArr) {
        rbc rbcVar = this.f;
        int iN = rbcVar.n();
        if (iN == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < iN; i3++) {
            fo9 fo9VarK = K(rbcVar.l(i3));
            if (!fo9VarK.o()) {
                int iB = fo9VarK.b();
                if (iB < i) {
                    i = iB;
                }
                if (iB > i2) {
                    i2 = iB;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    public final fo9 G(int i) {
        fo9 fo9Var = null;
        if (this.U1) {
            return null;
        }
        rbc rbcVar = this.f;
        int iW = rbcVar.w();
        for (int i2 = 0; i2 < iW; i2++) {
            fo9 fo9VarK = K(rbcVar.v(i2));
            if (fo9VarK != null && !fo9VarK.h() && H(fo9VarK) == i) {
                if (!((ArrayList) rbcVar.e).contains(fo9VarK.a)) {
                    return fo9VarK;
                }
                fo9Var = fo9VarK;
            }
        }
        return fo9Var;
    }

    public final int H(fo9 fo9Var) {
        if ((fo9Var.j & 524) == 0 && fo9Var.e()) {
            int i = fo9Var.c;
            ArrayList arrayList = (ArrayList) this.e.d;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                pc pcVar = (pc) arrayList.get(i2);
                int i3 = pcVar.a;
                if (i3 != 1) {
                    if (i3 == 2) {
                        int i4 = pcVar.b;
                        if (i4 <= i) {
                            int i5 = pcVar.c;
                            if (i4 + i5 <= i) {
                                i -= i5;
                            }
                        } else {
                            continue;
                        }
                    } else if (i3 == 8) {
                        int i6 = pcVar.b;
                        if (i6 == i) {
                            i = pcVar.c;
                        } else {
                            if (i6 < i) {
                                i--;
                            }
                            if (pcVar.c <= i) {
                                i++;
                            }
                        }
                    }
                } else if (pcVar.b <= i) {
                    i += pcVar.c;
                }
            }
            return i;
        }
        return -1;
    }

    public final long I(fo9 fo9Var) {
        return this.D1.b ? fo9Var.e : fo9Var.c;
    }

    public final fo9 J(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return K(view);
        }
        omc.j("View ", view, " is not a direct child of ", this);
        return null;
    }

    public final Rect L(View view) {
        tn9 tn9Var = (tn9) view.getLayoutParams();
        boolean z = tn9Var.c;
        Rect rect = tn9Var.b;
        if (!z || (this.v2.g && (tn9Var.a.k() || tn9Var.a.f()))) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.G1;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Rect rect2 = this.A1;
            rect2.set(0, 0, 0, 0);
            ((qn9) arrayList.get(i)).getClass();
            ((tn9) view.getLayoutParams()).a.getClass();
            rect2.set(0, 0, 0, 0);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        tn9Var.c = false;
        return rect;
    }

    public final boolean M() {
        return !this.L1 || this.U1 || this.e.x();
    }

    public final boolean N() {
        return this.W1 > 0;
    }

    public final void O(int i) {
        if (this.E1 == null) {
            return;
        }
        setScrollState(2);
        this.E1.q0(i);
        awakenScrollBars();
    }

    public final void P() {
        rbc rbcVar = this.f;
        int iW = rbcVar.w();
        for (int i = 0; i < iW; i++) {
            ((tn9) rbcVar.v(i).getLayoutParams()).c = true;
        }
        ArrayList arrayList = (ArrayList) this.c.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            tn9 tn9Var = (tn9) ((fo9) arrayList.get(i2)).a.getLayoutParams();
            if (tn9Var != null) {
                tn9Var.c = true;
            }
        }
    }

    public final void Q(int i, int i2, boolean z) {
        int i3 = i + i2;
        rbc rbcVar = this.f;
        int iW = rbcVar.w();
        for (int i4 = 0; i4 < iW; i4++) {
            fo9 fo9VarK = K(rbcVar.v(i4));
            if (fo9VarK != null && !fo9VarK.o()) {
                int i5 = fo9VarK.c;
                bo9 bo9Var = this.v2;
                if (i5 >= i3) {
                    if (P2) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i4 + " holder " + fo9VarK + " now at position " + (fo9VarK.c - i2));
                    }
                    fo9VarK.l(-i2, z);
                    bo9Var.f = true;
                } else if (i5 >= i) {
                    if (P2) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i4 + " holder " + fo9VarK + " now REMOVED");
                    }
                    fo9VarK.a(8);
                    fo9VarK.l(-i2, z);
                    fo9VarK.c = i - 1;
                    bo9Var.f = true;
                }
            }
        }
        zr3 zr3Var = this.c;
        ArrayList arrayList = (ArrayList) zr3Var.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            fo9 fo9Var = (fo9) arrayList.get(size);
            if (fo9Var != null) {
                int i6 = fo9Var.c;
                if (i6 >= i3) {
                    if (P2) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove cached " + size + " holder " + fo9Var + " now at position " + (fo9Var.c - i2));
                    }
                    fo9Var.l(-i2, z);
                } else if (i6 >= i) {
                    fo9Var.a(8);
                    zr3Var.i(size);
                }
            }
        }
        requestLayout();
    }

    public final void R() {
        this.W1++;
    }

    public final void S(boolean z) {
        int i;
        AccessibilityManager accessibilityManager;
        int i2 = this.W1 - 1;
        this.W1 = i2;
        if (i2 < 1) {
            if (O2 && i2 < 0) {
                oq3.j("layout or scroll counter cannot go below zero.Some calls are not matching".concat(A()));
                return;
            }
            this.W1 = 0;
            if (z) {
                int i3 = this.Q1;
                this.Q1 = 0;
                if (i3 != 0 && (accessibilityManager = this.S1) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(2048);
                    accessibilityEventObtain.setContentChangeTypes(i3);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.I2;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    fo9 fo9Var = (fo9) arrayList.get(size);
                    if (fo9Var.a.getParent() == this && !fo9Var.o() && (i = fo9Var.q) != -1) {
                        View view = fo9Var.a;
                        WeakHashMap weakHashMap = rsc.a;
                        view.setImportantForAccessibility(i);
                        fo9Var.q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void T(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f2) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f2 = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.j2 = x;
            this.h2 = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.k2 = y;
            this.i2 = y;
        }
    }

    public final void U() {
        if (this.B2 || !this.J1) {
            return;
        }
        WeakHashMap weakHashMap = rsc.a;
        postOnAnimation(this.J2);
        this.B2 = true;
    }

    public final void V() {
        boolean z;
        boolean z2 = this.U1;
        qc qcVar = this.e;
        boolean z3 = false;
        if (z2) {
            qcVar.G((ArrayList) qcVar.d);
            qcVar.G((ArrayList) qcVar.e);
            qcVar.b = 0;
            if (this.V1) {
                this.E1.Z();
            }
        }
        if (this.d2 != null && this.E1.C0()) {
            qcVar.E();
        } else {
            qcVar.p();
        }
        boolean z4 = this.y2 || this.z2;
        boolean z5 = this.L1 && this.d2 != null && ((z = this.U1) || z4 || this.E1.f) && (!z || this.D1.b);
        bo9 bo9Var = this.v2;
        bo9Var.j = z5;
        if (z5 && z4 && !this.U1 && this.d2 != null && this.E1.C0()) {
            z3 = true;
        }
        bo9Var.k = z3;
    }

    public final void W(boolean z) {
        this.V1 = z | this.V1;
        this.U1 = true;
        rbc rbcVar = this.f;
        int iW = rbcVar.w();
        for (int i = 0; i < iW; i++) {
            fo9 fo9VarK = K(rbcVar.v(i));
            if (fo9VarK != null && !fo9VarK.o()) {
                fo9VarK.a(6);
            }
        }
        P();
        zr3 zr3Var = this.c;
        ArrayList arrayList = (ArrayList) zr3Var.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            fo9 fo9Var = (fo9) arrayList.get(i2);
            if (fo9Var != null) {
                fo9Var.a(6);
                fo9Var.a(1024);
            }
        }
        kn9 kn9Var = ((RecyclerView) zr3Var.h).D1;
        if (kn9Var == null || !kn9Var.b) {
            zr3Var.h();
        }
    }

    public final void X(fo9 fo9Var, in0 in0Var) {
        fo9Var.j &= -8193;
        boolean z = this.v2.h;
        u5c u5cVar = this.g;
        if (z && fo9Var.k() && !fo9Var.h() && !fo9Var.o()) {
            ((il7) u5cVar.c).i(fo9Var, I(fo9Var));
        }
        t6b t6bVar = (t6b) u5cVar.b;
        zsc zscVarA = (zsc) t6bVar.get(fo9Var);
        if (zscVarA == null) {
            zscVarA = zsc.a();
            t6bVar.put(fo9Var, zscVarA);
        }
        zscVarA.b = in0Var;
        zscVarA.a |= 4;
    }

    public final int Y(int i, float f) {
        float height = f / getHeight();
        float width = i / getWidth();
        EdgeEffect edgeEffect = this.Z1;
        float f2 = 0.0f;
        if (edgeEffect == null || dpf.a(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.b2;
            if (edgeEffect2 != null && dpf.a(edgeEffect2) != 0.0f) {
                boolean zCanScrollHorizontally = canScrollHorizontally(1);
                EdgeEffect edgeEffect3 = this.b2;
                if (zCanScrollHorizontally) {
                    edgeEffect3.onRelease();
                } else {
                    float fB = dpf.b(edgeEffect3, width, height);
                    if (dpf.a(this.b2) == 0.0f) {
                        this.b2.onRelease();
                    }
                    f2 = fB;
                }
                invalidate();
            }
        } else {
            boolean zCanScrollHorizontally2 = canScrollHorizontally(-1);
            EdgeEffect edgeEffect4 = this.Z1;
            if (zCanScrollHorizontally2) {
                edgeEffect4.onRelease();
            } else {
                float f3 = -dpf.b(edgeEffect4, -width, 1.0f - height);
                if (dpf.a(this.Z1) == 0.0f) {
                    this.Z1.onRelease();
                }
                f2 = f3;
            }
            invalidate();
        }
        return Math.round(f2 * getWidth());
    }

    public final int Z(int i, float f) {
        float width = f / getWidth();
        float height = i / getHeight();
        EdgeEffect edgeEffect = this.a2;
        float f2 = 0.0f;
        if (edgeEffect == null || dpf.a(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.c2;
            if (edgeEffect2 != null && dpf.a(edgeEffect2) != 0.0f) {
                boolean zCanScrollVertically = canScrollVertically(1);
                EdgeEffect edgeEffect3 = this.c2;
                if (zCanScrollVertically) {
                    edgeEffect3.onRelease();
                } else {
                    float fB = dpf.b(edgeEffect3, height, 1.0f - width);
                    if (dpf.a(this.c2) == 0.0f) {
                        this.c2.onRelease();
                    }
                    f2 = fB;
                }
                invalidate();
            }
        } else {
            boolean zCanScrollVertically2 = canScrollVertically(-1);
            EdgeEffect edgeEffect4 = this.a2;
            if (zCanScrollVertically2) {
                edgeEffect4.onRelease();
            } else {
                float f3 = -dpf.b(edgeEffect4, -height, width);
                if (dpf.a(this.a2) == 0.0f) {
                    this.a2.onRelease();
                }
                f2 = f3;
            }
            invalidate();
        }
        return Math.round(f2 * getHeight());
    }

    public final void a0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.A1;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof tn9) {
            tn9 tn9Var = (tn9) layoutParams;
            if (!tn9Var.c) {
                Rect rect2 = tn9Var.b;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.E1.n0(this, view, this.A1, !this.L1, view2 == null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        sn9 sn9Var = this.E1;
        if (sn9Var != null) {
            sn9Var.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public final void b0() {
        VelocityTracker velocityTracker = this.g2;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        j0(0);
        EdgeEffect edgeEffect = this.Z1;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.Z1.isFinished();
        }
        EdgeEffect edgeEffect2 = this.a2;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.a2.isFinished();
        }
        EdgeEffect edgeEffect3 = this.b2;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.b2.isFinished();
        }
        EdgeEffect edgeEffect4 = this.c2;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.c2.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = rsc.a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fc A[DONT_INVERT, PHI: r7
      0x00fc: PHI (r7v10 boolean) = (r7v8 boolean), (r7v11 boolean) binds: [B:34:0x00e3, B:32:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:41:0x0106  */
    public final boolean c0(int i, int i2, MotionEvent motionEvent, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        boolean z2;
        n();
        kn9 kn9Var = this.D1;
        int[] iArr = this.H2;
        if (kn9Var != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            d0(i, i2, iArr);
            i4 = iArr[0];
            i5 = iArr[1];
            i6 = i - i4;
            i7 = i2 - i5;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (!this.G1.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        u(i4, i5, i6, i7, this.F2, i3, iArr);
        int i8 = iArr[0];
        int i9 = i6 - i8;
        int i10 = iArr[1];
        int i11 = i7 - i10;
        boolean z3 = (i8 == 0 && i10 == 0) ? false : true;
        int i12 = this.j2;
        int[] iArr2 = this.F2;
        int i13 = iArr2[0];
        this.j2 = i12 - i13;
        int i14 = this.k2;
        int i15 = iArr2[1];
        this.k2 = i14 - i15;
        int[] iArr3 = this.G2;
        iArr3[0] = iArr3[0] + i13;
        iArr3[1] = iArr3[1] + i15;
        if (getOverScrollMode() != 2) {
            if (motionEvent == null || (motionEvent.getSource() & 8194) == 8194) {
                z = true;
            } else {
                float x = motionEvent.getX();
                float f = i9;
                float y = motionEvent.getY();
                float f2 = i11;
                if (f < 0.0f) {
                    x();
                    z = true;
                    dpf.b(this.Z1, (-f) / getWidth(), 1.0f - (y / getHeight()));
                } else {
                    z = true;
                    if (f > 0.0f) {
                        y();
                        dpf.b(this.b2, f / getWidth(), y / getHeight());
                    } else {
                        z2 = false;
                    }
                    if (f2 < 0.0f) {
                        z();
                        dpf.b(this.a2, (-f2) / getHeight(), x / getWidth());
                    } else if (f2 > 0.0f) {
                        w();
                        dpf.b(this.c2, f2 / getHeight(), 1.0f - (x / getWidth()));
                    } else if (z2 || f != 0.0f || f2 != 0.0f) {
                        WeakHashMap weakHashMap = rsc.a;
                        postInvalidateOnAnimation();
                    }
                    z2 = z;
                    if (z2) {
                        WeakHashMap weakHashMap2 = rsc.a;
                        postInvalidateOnAnimation();
                    } else {
                        WeakHashMap weakHashMap3 = rsc.a;
                        postInvalidateOnAnimation();
                    }
                }
                z2 = z;
                if (f2 < 0.0f) {
                    z();
                    dpf.b(this.a2, (-f2) / getHeight(), x / getWidth());
                } else if (f2 > 0.0f) {
                    w();
                    dpf.b(this.c2, f2 / getHeight(), 1.0f - (x / getWidth()));
                } else if (z2) {
                    WeakHashMap weakHashMap4 = rsc.a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap weakHashMap5 = rsc.a;
                    postInvalidateOnAnimation();
                }
                z2 = z;
                if (z2) {
                    WeakHashMap weakHashMap6 = rsc.a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap weakHashMap7 = rsc.a;
                    postInvalidateOnAnimation();
                }
            }
            l(i, i2);
        } else {
            z = true;
        }
        if (i4 != 0 || i5 != 0) {
            v(i4, i5);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        if (!z3 && i4 == 0 && i5 == 0) {
            return false;
        }
        return z;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof tn9) && this.E1.f((tn9) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        sn9 sn9Var = this.E1;
        if (sn9Var != null && sn9Var.d()) {
            return this.E1.j(this.v2);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        sn9 sn9Var = this.E1;
        if (sn9Var != null && sn9Var.d()) {
            return this.E1.k(this.v2);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        sn9 sn9Var = this.E1;
        if (sn9Var != null && sn9Var.d()) {
            return this.E1.l(this.v2);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        sn9 sn9Var = this.E1;
        if (sn9Var != null && sn9Var.e()) {
            return this.E1.m(this.v2);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        sn9 sn9Var = this.E1;
        if (sn9Var != null && sn9Var.e()) {
            return this.E1.n(this.v2);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        sn9 sn9Var = this.E1;
        if (sn9Var != null && sn9Var.e()) {
            return this.E1.o(this.v2);
        }
        return 0;
    }

    public final void d0(int i, int i2, int[] iArr) {
        fo9 fo9Var;
        h0();
        R();
        Trace.beginSection("RV Scroll");
        bo9 bo9Var = this.v2;
        B(bo9Var);
        zr3 zr3Var = this.c;
        int iP0 = i != 0 ? this.E1.p0(i, zr3Var, bo9Var) : 0;
        int iR0 = i2 != 0 ? this.E1.r0(i2, zr3Var, bo9Var) : 0;
        Trace.endSection();
        rbc rbcVar = this.f;
        int iN = rbcVar.n();
        for (int i3 = 0; i3 < iN; i3++) {
            View viewL = rbcVar.l(i3);
            fo9 fo9VarJ = J(viewL);
            if (fo9VarJ != null && (fo9Var = fo9VarJ.i) != null) {
                View view = fo9Var.a;
                int left = viewL.getLeft();
                int top = viewL.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        S(true);
        i0(false);
        if (iArr != null) {
            iArr[0] = iP0;
            iArr[1] = iR0;
        }
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().a(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().b(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().d(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        ArrayList arrayList = this.G1;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            ((qn9) arrayList.get(i)).a(canvas, this);
        }
        EdgeEffect edgeEffect = this.Z1;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.y1 ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.Z1;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.a2;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.y1) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.a2;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.b2;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.y1 ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.b2;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.c2;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.y1) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.c2;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.d2 == null || arrayList.size() <= 0 || !this.d2.g()) ? z : true) {
            WeakHashMap weakHashMap = rsc.a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e0(int i) {
        r47 r47Var;
        if (this.O1) {
            return;
        }
        setScrollState(0);
        eo9 eo9Var = this.s2;
        eo9Var.g.removeCallbacks(eo9Var);
        eo9Var.c.abortAnimation();
        sn9 sn9Var = this.E1;
        if (sn9Var != null && (r47Var = sn9Var.e) != null) {
            r47Var.i();
        }
        sn9 sn9Var2 = this.E1;
        if (sn9Var2 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            sn9Var2.q0(i);
            awakenScrollBars();
        }
    }

    public final boolean f0(EdgeEffect edgeEffect, int i, int i2) {
        if (i > 0) {
            return true;
        }
        float fA = dpf.a(edgeEffect) * i2;
        float fAbs = Math.abs(-i) * 0.35f;
        float f = this.a * 0.015f;
        double dLog = Math.log(fAbs / f);
        double d = R2;
        return ((float) (Math.exp((d / (d - 1.0d)) * dLog) * ((double) f))) < fA;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0157 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0159 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x015b  */
    /* JADX WARN: Code duplicated, block: B:115:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0162  */
    /* JADX WARN: Code duplicated, block: B:119:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x016f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x0172 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x0175  */
    /* JADX WARN: Code duplicated, block: B:126:0x0177  */
    /* JADX WARN: Code duplicated, block: B:127:0x0179  */
    /* JADX WARN: Code duplicated, block: B:130:0x017d  */
    /* JADX WARN: Code duplicated, block: B:131:0x017f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0181  */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:80:0x010f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0111  */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x015f, code lost:
    
        if (r16 > 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x016c, code lost:
    
        if (r5 > 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x016f, code lost:
    
        if (r16 < 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0172, code lost:
    
        if (r5 < 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x017a, code lost:
    
        if ((r5 * r6) <= 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0182, code lost:
    
        if ((r5 * r6) >= 0) goto L135;
     */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View focusSearch(android.view.View r19, int r20) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    public final void g(fo9 fo9Var) {
        View view = fo9Var.a;
        boolean z = view.getParent() == this;
        this.c.n(J(view));
        boolean zJ = fo9Var.j();
        rbc rbcVar = this.f;
        if (zJ) {
            rbcVar.h(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            rbcVar.g(view, -1, true);
            return;
        }
        int iIndexOfChild = ((RecyclerView) ((z86) rbcVar.c).a).indexOfChild(view);
        if (iIndexOfChild < 0) {
            ms4.m(view, "view is not a child, cannot hide ");
        } else {
            ((zq) rbcVar.d).L(iIndexOfChild);
            rbcVar.x(view);
        }
    }

    public final void g0(int i, int i2, boolean z) {
        sn9 sn9Var = this.E1;
        if (sn9Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.O1) {
            return;
        }
        if (!sn9Var.d()) {
            i = 0;
        }
        if (!this.E1.e()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (z) {
            int i3 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i3 |= 2;
            }
            getScrollingChildHelper().g(i3, 1);
        }
        this.s2.c(i, i2, Integer.MIN_VALUE, null);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        sn9 sn9Var = this.E1;
        if (sn9Var != null) {
            return sn9Var.r();
        }
        oq3.j("RecyclerView has no LayoutManager".concat(A()));
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        sn9 sn9Var = this.E1;
        if (sn9Var != null) {
            return sn9Var.s(getContext(), attributeSet);
        }
        oq3.j("RecyclerView has no LayoutManager".concat(A()));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public kn9 getAdapter() {
        return this.D1;
    }

    @Override // android.view.View
    public int getBaseline() {
        sn9 sn9Var = this.E1;
        if (sn9Var == null) {
            return super.getBaseline();
        }
        sn9Var.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        return super.getChildDrawingOrder(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.y1;
    }

    public ho9 getCompatAccessibilityDelegate() {
        return this.C2;
    }

    public on9 getEdgeEffectFactory() {
        return this.Y1;
    }

    public pn9 getItemAnimator() {
        return this.d2;
    }

    public int getItemDecorationCount() {
        return this.G1.size();
    }

    public sn9 getLayoutManager() {
        return this.E1;
    }

    public int getMaxFlingVelocity() {
        return this.o2;
    }

    public int getMinFlingVelocity() {
        return this.n2;
    }

    public long getNanoTime() {
        if (U2) {
            return System.nanoTime();
        }
        return 0L;
    }

    public un9 getOnFlingListener() {
        return this.m2;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.r2;
    }

    public xn9 getRecycledViewPool() {
        return this.c.d();
    }

    public int getScrollState() {
        return this.e2;
    }

    public final void h(vn9 vn9Var) {
        ArrayList arrayList = this.x2;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.x2 = arrayList;
        }
        arrayList.add(vn9Var);
    }

    public final void h0() {
        int i = this.M1 + 1;
        this.M1 = i;
        if (i != 1 || this.O1) {
            return;
        }
        this.N1 = false;
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i(String str) {
        if (!N()) {
            if (this.X1 > 0) {
                Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(A()));
            }
        } else if (str == null) {
            oq3.j("Cannot call this method while RecyclerView is computing a layout or scrolling".concat(A()));
        } else {
            oq3.j(str);
        }
    }

    public final void i0(boolean z) {
        int i = this.M1;
        if (i < 1) {
            if (O2) {
                oq3.j("stopInterceptRequestLayout was called more times than startInterceptRequestLayout.".concat(A()));
                return;
            } else {
                this.M1 = 1;
                i = 1;
            }
        }
        if (!z && !this.O1) {
            this.N1 = false;
        }
        if (i == 1) {
            if (z && this.N1 && !this.O1 && this.E1 != null && this.D1 != null) {
                q();
            }
            if (!this.O1) {
                this.N1 = false;
            }
        }
        this.M1--;
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.J1;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.O1;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().d;
    }

    public final void j0(int i) {
        getScrollingChildHelper().h(i);
    }

    public final void k() {
        rbc rbcVar = this.f;
        int iW = rbcVar.w();
        for (int i = 0; i < iW; i++) {
            fo9 fo9VarK = K(rbcVar.v(i));
            if (!fo9VarK.o()) {
                fo9VarK.d = -1;
                fo9VarK.g = -1;
            }
        }
        zr3 zr3Var = this.c;
        ArrayList arrayList = (ArrayList) zr3Var.c;
        ArrayList arrayList2 = (ArrayList) zr3Var.e;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            fo9 fo9Var = (fo9) arrayList2.get(i2);
            fo9Var.d = -1;
            fo9Var.g = -1;
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            fo9 fo9Var2 = (fo9) arrayList.get(i3);
            fo9Var2.d = -1;
            fo9Var2.g = -1;
        }
        ArrayList arrayList3 = (ArrayList) zr3Var.d;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                fo9 fo9Var3 = (fo9) ((ArrayList) zr3Var.d).get(i4);
                fo9Var3.d = -1;
                fo9Var3.g = -1;
            }
        }
    }

    public final void l(int i, int i2) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.Z1;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            zIsFinished = false;
        } else {
            this.Z1.onRelease();
            zIsFinished = this.Z1.isFinished();
        }
        EdgeEffect edgeEffect2 = this.b2;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.b2.onRelease();
            zIsFinished |= this.b2.isFinished();
        }
        EdgeEffect edgeEffect3 = this.a2;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.a2.onRelease();
            zIsFinished |= this.a2.isFinished();
        }
        EdgeEffect edgeEffect4 = this.c2;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.c2.onRelease();
            zIsFinished |= this.c2.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = rsc.a;
            postInvalidateOnAnimation();
        }
    }

    public final void n() {
        if (!this.L1 || this.U1) {
            Trace.beginSection("RV FullInvalidate");
            q();
            Trace.endSection();
            return;
        }
        qc qcVar = this.e;
        if (qcVar.x()) {
            int i = qcVar.b;
            if ((i & 4) == 0 || (i & 11) != 0) {
                if (qcVar.x()) {
                    Trace.beginSection("RV FullInvalidate");
                    q();
                    Trace.endSection();
                    return;
                }
                return;
            }
            Trace.beginSection("RV PartialInvalidate");
            h0();
            R();
            qcVar.E();
            if (!this.N1) {
                rbc rbcVar = this.f;
                int iN = rbcVar.n();
                for (int i2 = 0; i2 < iN; i2++) {
                    fo9 fo9VarK = K(rbcVar.l(i2));
                    if (fo9VarK != null && !fo9VarK.o() && fo9VarK.k()) {
                        q();
                    }
                }
                qcVar.l();
            }
            i0(true);
            S(true);
            Trace.endSection();
        }
    }

    public final void o(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = rsc.a;
        setMeasuredDimension(sn9.g(i, paddingRight, getMinimumWidth()), sn9.g(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.W1 = 0;
        this.J1 = true;
        this.L1 = this.L1 && !isLayoutRequested();
        this.c.f();
        sn9 sn9Var = this.E1;
        if (sn9Var != null) {
            sn9Var.g = true;
            sn9Var.R(this);
        }
        this.B2 = false;
        if (U2) {
            ThreadLocal threadLocal = wc5.e;
            wc5 wc5Var = (wc5) threadLocal.get();
            this.t2 = wc5Var;
            if (wc5Var == null) {
                wc5 wc5Var2 = new wc5();
                wc5Var2.a = new ArrayList();
                wc5Var2.d = new ArrayList();
                this.t2 = wc5Var2;
                WeakHashMap weakHashMap = rsc.a;
                Display display = getDisplay();
                if (isInEditMode() || display == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = display.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                wc5 wc5Var3 = this.t2;
                wc5Var3.c = (long) (1.0E9f / refreshRate);
                threadLocal.set(wc5Var3);
            }
            ArrayList arrayList = this.t2.a;
            if (O2 && arrayList.contains(this)) {
                oq3.j("RecyclerView already present in worker list!");
            } else {
                arrayList.add(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        wc5 wc5Var;
        r47 r47Var;
        super.onDetachedFromWindow();
        pn9 pn9Var = this.d2;
        if (pn9Var != null) {
            pn9Var.f();
        }
        int i = 0;
        setScrollState(0);
        eo9 eo9Var = this.s2;
        eo9Var.g.removeCallbacks(eo9Var);
        eo9Var.c.abortAnimation();
        sn9 sn9Var = this.E1;
        if (sn9Var != null && (r47Var = sn9Var.e) != null) {
            r47Var.i();
        }
        this.J1 = false;
        sn9 sn9Var2 = this.E1;
        if (sn9Var2 != null) {
            sn9Var2.g = false;
            sn9Var2.S(this);
        }
        this.I2.clear();
        removeCallbacks(this.J2);
        this.g.getClass();
        while (zsc.d.f() != null) {
        }
        zr3 zr3Var = this.c;
        ArrayList arrayList = (ArrayList) zr3Var.e;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            lqf.a(((fo9) arrayList.get(i2)).a);
        }
        zr3Var.g(((RecyclerView) zr3Var.h).D1, false);
        while (i < getChildCount()) {
            int i3 = i + 1;
            View childAt = getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            ArrayList arrayList2 = lqf.b(childAt).a;
            int size = arrayList2.size();
            while (true) {
                size--;
                if (-1 < size) {
                    ((ssc) arrayList2.get(size)).a.e();
                }
            }
            i = i3;
        }
        if (!U2 || (wc5Var = this.t2) == null) {
            return;
        }
        boolean zRemove = wc5Var.a.remove(this);
        if (!O2 || zRemove) {
            this.t2 = null;
        } else {
            oq3.j("RecyclerView removal failed!");
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.G1;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((qn9) arrayList.get(i)).getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float axisValue;
        if (this.E1 != null && !this.O1 && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f = this.E1.e() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.E1.d() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.E1.e()) {
                    f = -axisValue2;
                } else if (this.E1.d()) {
                    axisValue = axisValue2;
                    f = 0.0f;
                } else {
                    f = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f = 0.0f;
                axisValue = 0.0f;
            }
            if (f != 0.0f || axisValue != 0.0f) {
                int i = (int) (axisValue * this.p2);
                int i2 = (int) (f * this.q2);
                sn9 sn9Var = this.E1;
                if (sn9Var == null) {
                    Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                    return false;
                }
                if (!this.O1) {
                    int[] iArr = this.H2;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    boolean zD = sn9Var.d();
                    boolean zE = this.E1.e();
                    int i3 = zE ? (zD ? 1 : 0) | 2 : zD ? 1 : 0;
                    float y = motionEvent.getY();
                    float x = motionEvent.getX();
                    int iY = i - Y(i, y);
                    int iZ = i2 - Z(i2, x);
                    getScrollingChildHelper().g(i3, 1);
                    if (t(zD ? iY : 0, zE ? iZ : 0, 1, this.H2, this.F2)) {
                        iY -= iArr[0];
                        iZ -= iArr[1];
                    }
                    c0(zD ? iY : 0, zE ? iZ : 0, motionEvent, 1);
                    wc5 wc5Var = this.t2;
                    if (wc5Var != null && (iY != 0 || iZ != 0)) {
                        wc5Var.a(this, iY, iZ);
                    }
                    j0(1);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (!this.O1) {
            this.I1 = null;
            if (D(motionEvent)) {
                b0();
                setScrollState(0);
                return true;
            }
            sn9 sn9Var = this.E1;
            if (sn9Var != null) {
                boolean zD = sn9Var.d();
                boolean zE = this.E1.e();
                VelocityTracker velocityTrackerObtain = this.g2;
                if (velocityTrackerObtain == null) {
                    velocityTrackerObtain = VelocityTracker.obtain();
                    this.g2 = velocityTrackerObtain;
                }
                velocityTrackerObtain.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.P1) {
                        this.P1 = false;
                    }
                    this.f2 = motionEvent.getPointerId(0);
                    int x = (int) (motionEvent.getX() + 0.5f);
                    this.j2 = x;
                    this.h2 = x;
                    int y = (int) (motionEvent.getY() + 0.5f);
                    this.k2 = y;
                    this.i2 = y;
                    EdgeEffect edgeEffect = this.Z1;
                    if (edgeEffect == null || dpf.a(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
                        z = false;
                    } else {
                        dpf.b(this.Z1, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
                        z = true;
                    }
                    EdgeEffect edgeEffect2 = this.b2;
                    boolean z3 = z;
                    if (edgeEffect2 != null && dpf.a(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
                        z3 = z;
                        z3 = z;
                        dpf.b(this.b2, 0.0f, motionEvent.getY() / getHeight());
                        z3 = true;
                    }
                    z3 = z;
                    z3 = z;
                    z3 = z;
                    EdgeEffect edgeEffect3 = this.a2;
                    boolean z4 = z3;
                    if (edgeEffect3 != null && dpf.a(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
                        z4 = z3;
                        z4 = z3;
                        dpf.b(this.a2, 0.0f, motionEvent.getX() / getWidth());
                        z4 = true;
                    }
                    z4 = z3;
                    z4 = z3;
                    z4 = z3;
                    EdgeEffect edgeEffect4 = this.c2;
                    boolean z5 = z4;
                    if (edgeEffect4 != null && dpf.a(edgeEffect4) != 0.0f && !canScrollVertically(1)) {
                        z5 = z4;
                        z5 = z4;
                        dpf.b(this.c2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
                        z5 = true;
                    }
                    if (z5 || this.e2 == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        j0(1);
                    }
                    int[] iArr = this.G2;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i = zD;
                    if (zE) {
                        i = (zD ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i, 0);
                } else if (actionMasked == 1) {
                    this.g2.clear();
                    j0(0);
                } else if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f2);
                    if (iFindPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f2 + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    if (this.e2 != 1) {
                        int i2 = x2 - this.h2;
                        int i3 = y2 - this.i2;
                        if (!zD || Math.abs(i2) <= this.l2) {
                            z2 = false;
                        } else {
                            this.j2 = x2;
                            z2 = true;
                        }
                        if (zE && Math.abs(i3) > this.l2) {
                            this.k2 = y2;
                            z2 = true;
                        }
                        if (z2) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    b0();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.f2 = motionEvent.getPointerId(actionIndex);
                    int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.j2 = x3;
                    this.h2 = x3;
                    int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.k2 = y3;
                    this.i2 = y3;
                } else if (actionMasked == 6) {
                    T(motionEvent);
                }
                if (this.e2 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Trace.beginSection("RV OnLayout");
        q();
        Trace.endSection();
        this.L1 = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        sn9 sn9Var = this.E1;
        if (sn9Var == null) {
            o(i, i2);
            return;
        }
        boolean zL = sn9Var.L();
        boolean z = false;
        bo9 bo9Var = this.v2;
        if (zL) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.E1.b.o(i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            this.K2 = z;
            if (z || this.D1 == null) {
                return;
            }
            if (bo9Var.d == 1) {
                r();
            }
            this.E1.t0(i, i2);
            bo9Var.i = true;
            s();
            this.E1.v0(i, i2);
            if (this.E1.y0()) {
                this.E1.t0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                bo9Var.i = true;
                s();
                this.E1.v0(i, i2);
            }
            this.L2 = getMeasuredWidth();
            this.M2 = getMeasuredHeight();
            return;
        }
        if (this.K1) {
            this.E1.b.o(i, i2);
            return;
        }
        if (this.R1) {
            h0();
            R();
            V();
            S(true);
            if (bo9Var.k) {
                bo9Var.g = true;
            } else {
                this.e.p();
                bo9Var.g = false;
            }
            this.R1 = false;
            i0(false);
        } else if (bo9Var.k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        kn9 kn9Var = this.D1;
        if (kn9Var != null) {
            bo9Var.e = kn9Var.a();
        } else {
            bo9Var.e = 0;
        }
        h0();
        this.E1.b.o(i, i2);
        i0(false);
        bo9Var.g = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (N()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.d = savedState;
        super.onRestoreInstanceState(savedState.a);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.d;
        if (savedState2 != null) {
            savedState.c = savedState2.c;
            return savedState;
        }
        sn9 sn9Var = this.E1;
        if (sn9Var != null) {
            savedState.c = sn9Var.g0();
            return savedState;
        }
        savedState.c = null;
        return savedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        this.c2 = null;
        this.a2 = null;
        this.b2 = null;
        this.Z1 = null;
    }

    /* JADX WARN: Code duplicated, block: B:182:0x0344  */
    /* JADX WARN: Code duplicated, block: B:200:0x0386  */
    /* JADX WARN: Code duplicated, block: B:239:0x040e  */
    /* JADX WARN: Code duplicated, block: B:302:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:304:0x04da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:305:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:306:0x04df  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f6 A[PHI: r1
      0x01f6: PHI (r1v60 int) = (r1v44 int), (r1v64 int) binds: [B:90:0x01e1, B:95:0x01f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x03a8, code lost:
    
        if (r3 == 0) goto L308;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v34, types: [sn9] */
    /* JADX WARN: Type inference failed for: r1v17, types: [xc8] */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r2v4, types: [xc8] */
    /* JADX WARN: Type inference failed for: r3v16, types: [ytc] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [int] */
    /* JADX WARN: Type inference failed for: r9v20, types: [int] */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r25) {
        /*
            Method dump skipped, instruction units count: 1338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p(View view) {
        K(view);
        ArrayList arrayList = this.T1;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ttc) this.T1.get(size)).getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x027d  */
    /* JADX WARN: Code duplicated, block: B:163:0x034e  */
    /* JADX WARN: Code duplicated, block: B:182:0x038e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0391  */
    /* JADX WARN: Code duplicated, block: B:190:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:192:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:195:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:198:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:201:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:204:0x03ca A[LOOP:4: B:197:0x03b7->B:204:0x03ca, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:207:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:210:0x03de  */
    /* JADX WARN: Code duplicated, block: B:213:0x03e8 A[LOOP:5: B:206:0x03d5->B:213:0x03e8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:215:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:243:0x03cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x03cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x03c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x03eb A[EDGE_INSN: B:246:0x03eb->B:214:0x03eb BREAK  A[LOOP:5: B:206:0x03d5->B:213:0x03e8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x03e6 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void q() {
        boolean z;
        long j;
        fo9 fo9Var;
        int i;
        int iB;
        int i2;
        int iMin;
        fo9 fo9VarG;
        View view;
        fo9 fo9VarG2;
        View view2;
        int i3;
        View viewFindViewById;
        View view3;
        boolean z2;
        t6b t6bVar;
        in0 in0Var;
        boolean zJ;
        boolean z3;
        if (this.D1 == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.E1 == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        bo9 bo9Var = this.v2;
        boolean z4 = false;
        bo9Var.i = false;
        boolean z5 = true;
        Object[] objArr = this.K2 && !(this.L2 == getWidth() && this.M2 == getHeight());
        this.L2 = 0;
        this.M2 = 0;
        this.K2 = false;
        if (bo9Var.d == 1) {
            r();
            this.E1.s0(this);
            s();
        } else {
            qc qcVar = this.e;
            if ((((ArrayList) qcVar.e).isEmpty() || ((ArrayList) qcVar.d).isEmpty()) && !objArr == true && this.E1.n == getWidth() && this.E1.o == getHeight()) {
                this.E1.s0(this);
            } else {
                this.E1.s0(this);
                s();
            }
        }
        bo9Var.a(4);
        h0();
        R();
        bo9Var.d = 1;
        boolean z6 = bo9Var.j;
        rbc rbcVar = this.f;
        zr3 zr3Var = this.c;
        u5c u5cVar = this.g;
        if (z6) {
            int iN = rbcVar.n() - 1;
            while (iN >= 0) {
                fo9 fo9VarK = K(rbcVar.l(iN));
                if (fo9VarK.o()) {
                    z3 = z5;
                } else {
                    long jI = I(fo9VarK);
                    this.d2.getClass();
                    in0 in0Var2 = new in0();
                    in0Var2.b(fo9VarK);
                    il7 il7Var = (il7) u5cVar.c;
                    z3 = z5;
                    t6b t6bVar2 = (t6b) u5cVar.b;
                    fo9 fo9Var2 = (fo9) il7Var.d(jI);
                    if (fo9Var2 == null || fo9Var2.o()) {
                        u5cVar.b(fo9VarK, in0Var2);
                    } else {
                        zsc zscVar = (zsc) t6bVar2.get(fo9Var2);
                        boolean z7 = (zscVar == null || (zscVar.a & 1) == 0) ? z4 : z3;
                        zsc zscVar2 = (zsc) t6bVar2.get(fo9VarK);
                        boolean z8 = (zscVar2 == null || (zscVar2.a & 1) == 0) ? z4 : z3;
                        if (z7 && fo9Var2 == fo9VarK) {
                            u5cVar.b(fo9VarK, in0Var2);
                        } else {
                            in0 in0VarQ = u5cVar.q(fo9Var2, 4);
                            u5cVar.b(fo9VarK, in0Var2);
                            in0 in0VarQ2 = u5cVar.q(fo9VarK, 8);
                            if (in0VarQ == null) {
                                int iN2 = rbcVar.n();
                                for (int i4 = 0; i4 < iN2; i4++) {
                                    fo9 fo9VarK2 = K(rbcVar.l(i4));
                                    if (fo9VarK2 != fo9VarK && I(fo9VarK2) == jI) {
                                        kn9 kn9Var = this.D1;
                                        if (kn9Var == null || !kn9Var.b) {
                                            StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                            sb.append(fo9VarK2);
                                            sb.append(" \n View Holder 2:");
                                            sb.append(fo9VarK);
                                            lb8.k(A(), sb);
                                            return;
                                        }
                                        StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                        sb2.append(fo9VarK2);
                                        sb2.append(" \n View Holder 2:");
                                        sb2.append(fo9VarK);
                                        lb8.k(A(), sb2);
                                        return;
                                    }
                                }
                                Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + fo9Var2 + " cannot be found but it is necessary for " + fo9VarK + A());
                            } else {
                                fo9Var2.n(false);
                                if (z7) {
                                    g(fo9Var2);
                                }
                                if (fo9Var2 != fo9VarK) {
                                    if (z8) {
                                        g(fo9VarK);
                                    }
                                    fo9Var2.h = fo9VarK;
                                    g(fo9Var2);
                                    zr3Var.n(fo9Var2);
                                    fo9VarK.n(false);
                                    fo9VarK.i = fo9Var2;
                                }
                                if (this.d2.a(fo9Var2, fo9VarK, in0VarQ, in0VarQ2)) {
                                    U();
                                }
                            }
                        }
                    }
                }
                iN--;
                z5 = z3;
                z4 = false;
            }
            z = z5;
            t6b t6bVar3 = (t6b) u5cVar.b;
            int i5 = t6bVar3.c - 1;
            while (i5 >= 0) {
                fo9 fo9Var3 = (fo9) t6bVar3.f(i5);
                zsc zscVar3 = (zsc) t6bVar3.h(i5);
                int i6 = zscVar3.a;
                int i7 = i6 & 3;
                d26 d26Var = this.N2;
                if (i7 == 3) {
                    RecyclerView recyclerView = (RecyclerView) d26Var.b;
                    recyclerView.E1.l0(fo9Var3.a, recyclerView.c);
                } else if ((i6 & 1) != 0) {
                    in0 in0Var3 = zscVar3.b;
                    if (in0Var3 == null) {
                        RecyclerView recyclerView2 = (RecyclerView) d26Var.b;
                        recyclerView2.E1.l0(fo9Var3.a, recyclerView2.c);
                    } else {
                        d26Var.A(fo9Var3, in0Var3, zscVar3.c);
                    }
                } else if ((i6 & 14) == 14) {
                    d26Var.z(fo9Var3, zscVar3.b, zscVar3.c);
                } else {
                    if ((i6 & 12) == 12) {
                        in0 in0Var4 = zscVar3.b;
                        in0 in0Var5 = zscVar3.c;
                        d26Var.getClass();
                        fo9Var3.n(false);
                        RecyclerView recyclerView3 = (RecyclerView) d26Var.b;
                        boolean z9 = recyclerView3.U1;
                        pn9 pn9Var = recyclerView3.d2;
                        if (!z9) {
                            bu3 bu3Var = (bu3) pn9Var;
                            bu3Var.getClass();
                            int i8 = in0Var4.a;
                            int i9 = in0Var5.a;
                            if (i8 == i9) {
                                t6bVar = t6bVar3;
                                if (in0Var4.b == in0Var5.b) {
                                    bu3Var.c(fo9Var3);
                                    zJ = false;
                                }
                                if (zJ) {
                                    recyclerView3.U();
                                }
                            } else {
                                t6bVar = t6bVar3;
                            }
                            zJ = bu3Var.j(fo9Var3, i8, in0Var4.b, i9, in0Var5.b);
                            if (zJ) {
                                recyclerView3.U();
                            }
                        } else if (pn9Var.a(fo9Var3, fo9Var3, in0Var4, in0Var5)) {
                            recyclerView3.U();
                        }
                        in0Var = null;
                    } else {
                        t6bVar = t6bVar3;
                        if ((i6 & 4) != 0) {
                            in0Var = null;
                            d26Var.A(fo9Var3, zscVar3.b, null);
                        } else {
                            in0Var = null;
                            if ((i6 & 8) != 0) {
                                d26Var.z(fo9Var3, zscVar3.b, zscVar3.c);
                            }
                        }
                    }
                    zscVar3.a = 0;
                    zscVar3.b = in0Var;
                    zscVar3.c = in0Var;
                    zsc.d.b(zscVar3);
                    i5--;
                    t6bVar3 = t6bVar;
                }
                t6bVar = t6bVar3;
                in0Var = null;
                zscVar3.a = 0;
                zscVar3.b = in0Var;
                zscVar3.c = in0Var;
                zsc.d.b(zscVar3);
                i5--;
                t6bVar3 = t6bVar;
            }
        } else {
            z = true;
        }
        View view4 = null;
        this.E1.k0(zr3Var);
        bo9Var.b = bo9Var.e;
        this.U1 = false;
        this.V1 = false;
        bo9Var.j = false;
        bo9Var.k = false;
        this.E1.f = false;
        ArrayList arrayList = (ArrayList) zr3Var.d;
        if (arrayList != null) {
            arrayList.clear();
        }
        sn9 sn9Var = this.E1;
        if (sn9Var.k) {
            sn9Var.j = 0;
            sn9Var.k = false;
            zr3Var.o();
        }
        this.E1.e0(bo9Var);
        boolean z10 = z;
        S(z10);
        i0(false);
        ((t6b) u5cVar.b).clear();
        ((il7) u5cVar.c).b();
        int[] iArr = this.D2;
        int i10 = iArr[0];
        int i11 = iArr[z10 ? 1 : 0];
        E(iArr);
        if (iArr[0] != i10 || iArr[z10 ? 1 : 0] != i11) {
            v(0, 0);
        }
        if (this.r2 && this.D1 != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (isFocused()) {
                j = bo9Var.m;
                if (j == -1) {
                    fo9Var = null;
                } else {
                    fo9Var = null;
                }
                if (fo9Var != null) {
                    view3 = fo9Var.a;
                    if (!((ArrayList) rbcVar.e).contains(view3)) {
                        if (rbcVar.n() > 0) {
                            i = bo9Var.l;
                            if (i == -1) {
                                i = 0;
                            }
                            iB = bo9Var.b();
                            i2 = i;
                            while (true) {
                                if (i2 < iB) {
                                    fo9VarG2 = G(i2);
                                    if (fo9VarG2 != null) {
                                        view2 = fo9VarG2.a;
                                        if (view2.hasFocusable()) {
                                            view4 = view2;
                                        } else {
                                            i2++;
                                        }
                                    }
                                }
                                for (iMin = Math.min(iB, i) - 1; iMin >= 0; iMin--) {
                                    fo9VarG = G(iMin);
                                    if (fo9VarG == null) {
                                        break;
                                        break;
                                    }
                                    view = fo9VarG.a;
                                    if (view.hasFocusable()) {
                                        view4 = view;
                                        break;
                                    }
                                }
                            }
                        }
                    } else if (rbcVar.n() > 0) {
                        i = bo9Var.l;
                        if (i == -1) {
                            i = 0;
                        }
                        iB = bo9Var.b();
                        i2 = i;
                        while (true) {
                            if (i2 < iB) {
                                fo9VarG2 = G(i2);
                                if (fo9VarG2 != null) {
                                    view2 = fo9VarG2.a;
                                    if (view2.hasFocusable()) {
                                        view4 = view2;
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                fo9VarG = G(iMin);
                                if (fo9VarG == null) {
                                    break;
                                    break;
                                }
                                view = fo9VarG.a;
                                if (view.hasFocusable()) {
                                    view4 = view;
                                    break;
                                }
                            }
                        }
                    }
                } else if (rbcVar.n() > 0) {
                    i = bo9Var.l;
                    if (i == -1) {
                        i = 0;
                    }
                    iB = bo9Var.b();
                    i2 = i;
                    while (true) {
                        if (i2 < iB) {
                            fo9VarG2 = G(i2);
                            if (fo9VarG2 != null) {
                                view2 = fo9VarG2.a;
                                if (view2.hasFocusable()) {
                                    view4 = view2;
                                } else {
                                    i2++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            fo9VarG = G(iMin);
                            if (fo9VarG == null) {
                                break;
                                break;
                            }
                            view = fo9VarG.a;
                            if (view.hasFocusable()) {
                                view4 = view;
                                break;
                            }
                        }
                    }
                }
                if (view4 != null) {
                    i3 = bo9Var.n;
                    if (i3 != -1) {
                        view4 = viewFindViewById;
                    }
                    view4.requestFocus();
                }
            } else if (((ArrayList) rbcVar.e).contains(getFocusedChild())) {
                j = bo9Var.m;
                if (j == -1 && (z2 = this.D1.b) && z2) {
                    int iW = rbcVar.w();
                    fo9Var = null;
                    for (int i12 = 0; i12 < iW; i12++) {
                        fo9 fo9VarK3 = K(rbcVar.v(i12));
                        if (fo9VarK3 != null && !fo9VarK3.h() && fo9VarK3.e == j) {
                            if (!((ArrayList) rbcVar.e).contains(fo9VarK3.a)) {
                                fo9Var = fo9VarK3;
                                break;
                            }
                            fo9Var = fo9VarK3;
                        }
                    }
                } else {
                    fo9Var = null;
                }
                if (fo9Var != null) {
                    view3 = fo9Var.a;
                    if (!((ArrayList) rbcVar.e).contains(view3) && view3.hasFocusable()) {
                        view4 = view3;
                    } else if (rbcVar.n() > 0) {
                        i = bo9Var.l;
                        if (i == -1) {
                            i = 0;
                        }
                        iB = bo9Var.b();
                        i2 = i;
                        while (true) {
                            if (i2 < iB) {
                                fo9VarG2 = G(i2);
                                if (fo9VarG2 != null) {
                                    view2 = fo9VarG2.a;
                                    if (view2.hasFocusable()) {
                                        view4 = view2;
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                fo9VarG = G(iMin);
                                if (fo9VarG == null) {
                                    break;
                                }
                                view = fo9VarG.a;
                                if (view.hasFocusable()) {
                                    view4 = view;
                                    break;
                                }
                            }
                        }
                    }
                } else if (rbcVar.n() > 0) {
                    i = bo9Var.l;
                    if (i == -1) {
                        i = 0;
                    }
                    iB = bo9Var.b();
                    i2 = i;
                    while (true) {
                        if (i2 < iB) {
                            fo9VarG2 = G(i2);
                            if (fo9VarG2 != null) {
                                view2 = fo9VarG2.a;
                                if (view2.hasFocusable()) {
                                    view4 = view2;
                                } else {
                                    i2++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            fo9VarG = G(iMin);
                            if (fo9VarG == null) {
                                break;
                                break;
                            }
                            view = fo9VarG.a;
                            if (view.hasFocusable()) {
                                view4 = view;
                                break;
                            }
                        }
                    }
                }
                if (view4 != null) {
                    i3 = bo9Var.n;
                    if (i3 != -1 && (viewFindViewById = view4.findViewById(i3)) != null && viewFindViewById.isFocusable()) {
                        view4 = viewFindViewById;
                    }
                    view4.requestFocus();
                }
            }
        }
        bo9Var.m = -1L;
        bo9Var.l = -1;
        bo9Var.n = -1;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    public final void r() {
        int iH;
        zsc zscVar;
        View viewC;
        bo9 bo9Var = this.v2;
        bo9Var.a(1);
        B(bo9Var);
        bo9Var.i = false;
        h0();
        u5c u5cVar = this.g;
        t6b t6bVar = (t6b) u5cVar.b;
        t6b t6bVar2 = (t6b) u5cVar.b;
        t6bVar.clear();
        il7 il7Var = (il7) u5cVar.c;
        il7Var.b();
        R();
        V();
        fo9 fo9VarJ = null;
        View focusedChild = (this.r2 && hasFocus() && this.D1 != null) ? getFocusedChild() : null;
        if (focusedChild != null && (viewC = C(focusedChild)) != null) {
            fo9VarJ = J(viewC);
        }
        if (fo9VarJ == null) {
            bo9Var.m = -1L;
            bo9Var.l = -1;
            bo9Var.n = -1;
        } else {
            bo9Var.m = this.D1.b ? fo9VarJ.e : -1L;
            if (this.U1) {
                iH = -1;
            } else if (fo9VarJ.h()) {
                iH = fo9VarJ.d;
            } else {
                RecyclerView recyclerView = fo9VarJ.r;
                if (recyclerView == null) {
                    iH = -1;
                } else {
                    iH = recyclerView.H(fo9VarJ);
                }
            }
            bo9Var.l = iH;
            View focusedChild2 = fo9VarJ.a;
            int id = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id = focusedChild2.getId();
                }
            }
            bo9Var.n = id;
        }
        bo9Var.h = bo9Var.j && this.z2;
        this.z2 = false;
        this.y2 = false;
        bo9Var.g = bo9Var.k;
        bo9Var.e = this.D1.a();
        E(this.D2);
        boolean z = bo9Var.j;
        rbc rbcVar = this.f;
        if (z) {
            int iN = rbcVar.n();
            for (int i = 0; i < iN; i++) {
                fo9 fo9VarK = K(rbcVar.l(i));
                if (!fo9VarK.o() && (!fo9VarK.f() || this.D1.b)) {
                    pn9 pn9Var = this.d2;
                    pn9.b(fo9VarK);
                    fo9VarK.c();
                    pn9Var.getClass();
                    in0 in0Var = new in0();
                    in0Var.b(fo9VarK);
                    zsc zscVarA = (zsc) t6bVar2.get(fo9VarK);
                    if (zscVarA == null) {
                        zscVarA = zsc.a();
                        t6bVar2.put(fo9VarK, zscVarA);
                    }
                    zscVarA.b = in0Var;
                    zscVarA.a |= 4;
                    if (bo9Var.h && fo9VarK.k() && !fo9VarK.h() && !fo9VarK.o() && !fo9VarK.f()) {
                        il7Var.i(fo9VarK, I(fo9VarK));
                    }
                }
            }
        }
        if (bo9Var.k) {
            int iW = rbcVar.w();
            for (int i2 = 0; i2 < iW; i2++) {
                fo9 fo9VarK2 = K(rbcVar.v(i2));
                if (O2 && fo9VarK2.c == -1 && !fo9VarK2.h()) {
                    oq3.j("view holder cannot have position -1 unless it is removed".concat(A()));
                    return;
                }
                if (!fo9VarK2.o() && fo9VarK2.d == -1) {
                    fo9VarK2.d = fo9VarK2.c;
                }
            }
            boolean z2 = bo9Var.f;
            bo9Var.f = false;
            this.E1.d0(this.c, bo9Var);
            bo9Var.f = z2;
            for (int i3 = 0; i3 < rbcVar.n(); i3++) {
                fo9 fo9VarK3 = K(rbcVar.l(i3));
                if (!fo9VarK3.o() && ((zscVar = (zsc) t6bVar2.get(fo9VarK3)) == null || (zscVar.a & 4) == 0)) {
                    pn9.b(fo9VarK3);
                    boolean z3 = (fo9VarK3.j & 8192) != 0;
                    pn9 pn9Var2 = this.d2;
                    fo9VarK3.c();
                    pn9Var2.getClass();
                    in0 in0Var2 = new in0();
                    in0Var2.b(fo9VarK3);
                    if (z3) {
                        X(fo9VarK3, in0Var2);
                    } else {
                        zsc zscVarA2 = (zsc) t6bVar2.get(fo9VarK3);
                        if (zscVarA2 == null) {
                            zscVarA2 = zsc.a();
                            t6bVar2.put(fo9VarK3, zscVarA2);
                        }
                        zscVarA2.a |= 2;
                        zscVarA2.b = in0Var2;
                    }
                }
            }
            k();
        } else {
            k();
        }
        S(true);
        i0(false);
        bo9Var.d = 2;
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        fo9 fo9VarK = K(view);
        if (fo9VarK != null) {
            if (fo9VarK.j()) {
                fo9VarK.j &= -257;
            } else if (!fo9VarK.o()) {
                StringBuilder sb = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(fo9VarK);
                x21.k(A(), sb);
                return;
            }
        } else if (O2) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            x21.k(A(), sb2);
            return;
        }
        view.clearAnimation();
        p(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        r47 r47Var = this.E1.e;
        if ((r47Var == null || !r47Var.e) && !N() && view2 != null) {
            a0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.E1.n0(this, view, rect, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ArrayList arrayList = this.H1;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((jx4) arrayList.get(i)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.M1 != 0 || this.O1) {
            this.N1 = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s() {
        h0();
        R();
        bo9 bo9Var = this.v2;
        bo9Var.a(6);
        this.e.p();
        bo9Var.e = this.D1.a();
        bo9Var.c = 0;
        if (this.d != null) {
            kn9 kn9Var = this.D1;
            kn9Var.getClass();
            int iB = hh3.B(1);
            if (iB == 1 ? kn9Var.a() > 0 : iB != 2) {
                Parcelable parcelable = this.d.c;
                if (parcelable != null) {
                    this.E1.f0(parcelable);
                }
                this.d = null;
            }
        }
        bo9Var.g = false;
        this.E1.d0(this.c, bo9Var);
        bo9Var.f = false;
        bo9Var.j = bo9Var.j && this.d2 != null;
        bo9Var.d = 4;
        S(true);
        i0(false);
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        sn9 sn9Var = this.E1;
        if (sn9Var == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.O1) {
            return;
        }
        boolean zD = sn9Var.d();
        boolean zE = this.E1.e();
        if (zD || zE) {
            if (!zD) {
                i = 0;
            }
            if (!zE) {
                i2 = 0;
            }
            c0(i, i2, null, 0);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!N()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.Q1 |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(ho9 ho9Var) {
        this.C2 = ho9Var;
        rsc.j(this, ho9Var);
    }

    public void setAdapter(kn9 kn9Var) {
        setLayoutFrozen(false);
        kn9 kn9Var2 = this.D1;
        b bVar = this.b;
        if (kn9Var2 != null) {
            kn9Var2.a.unregisterObserver(bVar);
            this.D1.g(this);
        }
        pn9 pn9Var = this.d2;
        if (pn9Var != null) {
            pn9Var.f();
        }
        sn9 sn9Var = this.E1;
        zr3 zr3Var = this.c;
        if (sn9Var != null) {
            sn9Var.j0(zr3Var);
            this.E1.k0(zr3Var);
        }
        ((ArrayList) zr3Var.c).clear();
        zr3Var.h();
        qc qcVar = this.e;
        qcVar.G((ArrayList) qcVar.d);
        qcVar.G((ArrayList) qcVar.e);
        qcVar.b = 0;
        kn9 kn9Var3 = this.D1;
        this.D1 = kn9Var;
        if (kn9Var != null) {
            kn9Var.a.registerObserver(bVar);
            kn9Var.d(this);
        }
        sn9 sn9Var2 = this.E1;
        if (sn9Var2 != null) {
            sn9Var2.Q();
        }
        kn9 kn9Var4 = this.D1;
        ((ArrayList) zr3Var.c).clear();
        zr3Var.h();
        zr3Var.g(kn9Var3, true);
        xn9 xn9VarD = zr3Var.d();
        if (kn9Var3 != null) {
            xn9VarD.b--;
        }
        if (xn9VarD.b == 0) {
            SparseArray sparseArray = xn9VarD.a;
            for (int i = 0; i < sparseArray.size(); i++) {
                wn9 wn9Var = (wn9) sparseArray.valueAt(i);
                ArrayList arrayList = wn9Var.a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    lqf.a(((fo9) obj).a);
                }
                wn9Var.a.clear();
            }
        }
        if (kn9Var4 != null) {
            xn9VarD.b++;
        }
        zr3Var.f();
        this.v2.f = true;
        W(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(nn9 nn9Var) {
        if (nn9Var == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.y1) {
            this.c2 = null;
            this.a2 = null;
            this.b2 = null;
            this.Z1 = null;
        }
        this.y1 = z;
        super.setClipToPadding(z);
        if (this.L1) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(on9 on9Var) {
        on9Var.getClass();
        this.Y1 = on9Var;
        this.c2 = null;
        this.a2 = null;
        this.b2 = null;
        this.Z1 = null;
    }

    public void setHasFixedSize(boolean z) {
        this.K1 = z;
    }

    public void setItemAnimator(pn9 pn9Var) {
        pn9 pn9Var2 = this.d2;
        if (pn9Var2 != null) {
            pn9Var2.f();
            this.d2.a = null;
        }
        this.d2 = pn9Var;
        if (pn9Var != null) {
            pn9Var.a = this.A2;
        }
    }

    public void setItemViewCacheSize(int i) {
        zr3 zr3Var = this.c;
        zr3Var.a = i;
        zr3Var.o();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(sn9 sn9Var) {
        RecyclerView recyclerView;
        r47 r47Var;
        if (sn9Var == this.E1) {
            return;
        }
        setScrollState(0);
        eo9 eo9Var = this.s2;
        eo9Var.g.removeCallbacks(eo9Var);
        eo9Var.c.abortAnimation();
        sn9 sn9Var2 = this.E1;
        if (sn9Var2 != null && (r47Var = sn9Var2.e) != null) {
            r47Var.i();
        }
        sn9 sn9Var3 = this.E1;
        zr3 zr3Var = this.c;
        if (sn9Var3 != null) {
            pn9 pn9Var = this.d2;
            if (pn9Var != null) {
                pn9Var.f();
            }
            this.E1.j0(zr3Var);
            this.E1.k0(zr3Var);
            ((ArrayList) zr3Var.c).clear();
            zr3Var.h();
            if (this.J1) {
                sn9 sn9Var4 = this.E1;
                sn9Var4.g = false;
                sn9Var4.S(this);
            }
            this.E1.w0(null);
            this.E1 = null;
        } else {
            ((ArrayList) zr3Var.c).clear();
            zr3Var.h();
        }
        rbc rbcVar = this.f;
        ((zq) rbcVar.d).K();
        ArrayList arrayList = (ArrayList) rbcVar.e;
        int size = arrayList.size() - 1;
        while (true) {
            recyclerView = (RecyclerView) ((z86) rbcVar.c).a;
            if (size < 0) {
                break;
            }
            fo9 fo9VarK = K((View) arrayList.get(size));
            if (fo9VarK != null) {
                int i = fo9VarK.p;
                if (recyclerView.N()) {
                    fo9VarK.q = i;
                    recyclerView.I2.add(fo9VarK);
                } else {
                    View view = fo9VarK.a;
                    WeakHashMap weakHashMap = rsc.a;
                    view.setImportantForAccessibility(i);
                }
                fo9VarK.p = 0;
            }
            arrayList.remove(size);
            size--;
        }
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            recyclerView.p(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.E1 = sn9Var;
        if (sn9Var != null) {
            if (sn9Var.b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(sn9Var);
                g8a.o(sb, " is already attached to a RecyclerView:", sn9Var.b.A());
                return;
            } else {
                sn9Var.w0(this);
                if (this.J1) {
                    sn9 sn9Var5 = this.E1;
                    sn9Var5.g = true;
                    sn9Var5.R(this);
                }
            }
        }
        zr3Var.o();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
        } else {
            oq3.n("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        xc8 scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            ViewGroup viewGroup = scrollingChildHelper.c;
            WeakHashMap weakHashMap = rsc.a;
            viewGroup.stopNestedScroll();
        }
        scrollingChildHelper.d = z;
    }

    public void setOnFlingListener(un9 un9Var) {
        this.m2 = un9Var;
    }

    @Deprecated
    public void setOnScrollListener(vn9 vn9Var) {
        this.w2 = vn9Var;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.r2 = z;
    }

    public void setRecycledViewPool(xn9 xn9Var) {
        zr3 zr3Var = this.c;
        RecyclerView recyclerView = (RecyclerView) zr3Var.h;
        zr3Var.g(recyclerView.D1, false);
        xn9 xn9Var2 = (xn9) zr3Var.g;
        if (xn9Var2 != null) {
            xn9Var2.b--;
        }
        zr3Var.g = xn9Var;
        if (xn9Var != null && recyclerView.getAdapter() != null) {
            ((xn9) zr3Var.g).b++;
        }
        zr3Var.f();
    }

    public void setScrollState(int i) {
        r47 r47Var;
        if (i == this.e2) {
            return;
        }
        if (P2) {
            StringBuilder sbM = px3.m(i, "setting scroll state to ", " from ");
            sbM.append(this.e2);
            Log.d("RecyclerView", sbM.toString(), new Exception());
        }
        this.e2 = i;
        if (i != 2) {
            eo9 eo9Var = this.s2;
            eo9Var.g.removeCallbacks(eo9Var);
            eo9Var.c.abortAnimation();
            sn9 sn9Var = this.E1;
            if (sn9Var != null && (r47Var = sn9Var.e) != null) {
                r47Var.i();
            }
        }
        sn9 sn9Var2 = this.E1;
        if (sn9Var2 != null) {
            sn9Var2.h0(i);
        }
        vn9 vn9Var = this.w2;
        if (vn9Var != null) {
            vn9Var.a(this, i);
        }
        ArrayList arrayList = this.x2;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((vn9) this.x2.get(size)).a(this, i);
            }
        }
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.l2 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        this.l2 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(do9 do9Var) {
        this.c.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return getScrollingChildHelper().g(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        r47 r47Var;
        if (z != this.O1) {
            i("Do not suppressLayout in layout or scroll");
            if (!z) {
                this.O1 = false;
                if (this.N1 && this.E1 != null && this.D1 != null) {
                    requestLayout();
                }
                this.N1 = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.O1 = true;
            this.P1 = true;
            setScrollState(0);
            eo9 eo9Var = this.s2;
            eo9Var.g.removeCallbacks(eo9Var);
            eo9Var.c.abortAnimation();
            sn9 sn9Var = this.E1;
            if (sn9Var == null || (r47Var = sn9Var.e) == null) {
                return;
            }
            r47Var.i();
        }
    }

    public final boolean t(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, i3, iArr, iArr2);
    }

    public final void u(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().d(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public final void v(int i, int i2) {
        this.X1++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        vn9 vn9Var = this.w2;
        if (vn9Var != null) {
            vn9Var.b(this, i, i2);
        }
        ArrayList arrayList = this.x2;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((vn9) this.x2.get(size)).b(this, i, i2);
            }
        }
        this.X1--;
    }

    public final void w() {
        if (this.c2 != null) {
            return;
        }
        ((co9) this.Y1).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.c2 = edgeEffect;
        if (this.y1) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void x() {
        if (this.Z1 != null) {
            return;
        }
        ((co9) this.Y1).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.Z1 = edgeEffect;
        if (this.y1) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void y() {
        if (this.b2 != null) {
            return;
        }
        ((co9) this.Y1).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.b2 = edgeEffect;
        if (this.y1) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void z() {
        if (this.a2 != null) {
            return;
        }
        ((co9) this.Y1).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.a2 = edgeEffect;
        if (this.y1) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        sn9 sn9Var = this.E1;
        if (sn9Var != null) {
            return sn9Var.t(layoutParams);
        }
        oq3.j("RecyclerView has no LayoutManager".concat(A()));
        return null;
    }

    @Deprecated
    public void setRecyclerListener(yn9 yn9Var) {
    }

    public RecyclerView(Context context) {
        this(context, null);
    }
}
