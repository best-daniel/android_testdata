package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import com.pickle.client.R;
import defpackage.a0d;
import defpackage.b0d;
import defpackage.d9;
import defpackage.dmd;
import defpackage.duc;
import defpackage.e9;
import defpackage.f9;
import defpackage.g9;
import defpackage.h9;
import defpackage.hzc;
import defpackage.in0;
import defpackage.j9c;
import defpackage.k0d;
import defpackage.ksc;
import defpackage.lr3;
import defpackage.n0d;
import defpackage.oq3;
import defpackage.p9c;
import defpackage.r96;
import defpackage.rsc;
import defpackage.rv7;
import defpackage.sw7;
import defpackage.ua;
import defpackage.vzc;
import defpackage.wzc;
import defpackage.xzc;
import defpackage.yc8;
import defpackage.yzc;
import defpackage.zc8;
import defpackage.zzc;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements yc8, zc8 {
    public static final int[] T1 = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public static final n0d U1;
    public static final Rect V1;
    public boolean A1;
    public int B1;
    public int C1;
    public final Rect D1;
    public final Rect E1;
    public final Rect F1;
    public final Rect G1;
    public n0d H1;
    public n0d I1;
    public n0d J1;
    public n0d K1;
    public f9 L1;
    public OverScroller M1;
    public ViewPropertyAnimator N1;
    public final d9 O1;
    public final e9 P1;
    public final e9 Q1;
    public final in0 R1;
    public final h9 S1;
    public int a;
    public int b;
    public ContentFrameLayout c;
    public ActionBarContainer d;
    public lr3 e;
    public Drawable f;
    public boolean g;
    public boolean y1;
    public boolean z1;

    static {
        b0d wzcVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            wzcVar = new a0d();
        } else if (i >= 35) {
            wzcVar = new zzc();
        } else if (i >= 34) {
            wzcVar = new yzc();
        } else if (i >= 31) {
            wzcVar = new xzc();
        } else {
            wzcVar = i >= 30 ? new wzc() : new vzc();
        }
        wzcVar.h(r96.c(0, 1, 0, 1));
        U1 = wzcVar.b();
        V1 = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
        this.D1 = new Rect();
        this.E1 = new Rect();
        this.F1 = new Rect();
        this.G1 = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        n0d n0dVar = n0d.b;
        this.H1 = n0dVar;
        this.I1 = n0dVar;
        this.J1 = n0dVar;
        this.K1 = n0dVar;
        this.O1 = new d9(this, 0);
        this.P1 = new e9(this, 0);
        this.Q1 = new e9(this, 1);
        i(context);
        this.R1 = new in0();
        h9 h9Var = new h9(context);
        h9Var.setWillNotDraw(true);
        this.S1 = h9Var;
        addView(h9Var);
    }

    public static boolean a(View view, Rect rect, boolean z) {
        boolean z2;
        g9 g9Var = (g9) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) g9Var).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) g9Var).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) g9Var).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) g9Var).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) g9Var).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) g9Var).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) g9Var).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) g9Var).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    public final void b() {
        removeCallbacks(this.P1);
        removeCallbacks(this.Q1);
        ViewPropertyAnimator viewPropertyAnimator = this.N1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @Override // defpackage.zc8
    public final void c(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        d(view, i, i2, i3, i4, i5);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof g9;
    }

    @Override // defpackage.yc8
    public final void d(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f != null) {
            if (this.d.getVisibility() == 0) {
                translationY = (int) (this.d.getTranslationY() + this.d.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.f.setBounds(0, translationY, getWidth(), this.f.getIntrinsicHeight() + translationY);
            this.f.draw(canvas);
        }
    }

    @Override // defpackage.yc8
    public final boolean e(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // defpackage.yc8
    public final void f(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // defpackage.yc8
    public final void g(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new g9(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new g9(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        in0 in0Var = this.R1;
        return in0Var.b | in0Var.a;
    }

    public CharSequence getTitle() {
        k();
        return ((p9c) this.e).a.getTitle();
    }

    public final void i(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(T1);
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.M1 = new OverScroller(context);
    }

    public final void j(int i) {
        k();
        if (i == 2) {
            ((p9c) this.e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 5) {
            ((p9c) this.e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final void k() {
        lr3 wrapper;
        if (this.c == null) {
            this.c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof lr3) {
                wrapper = (lr3) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    oq3.j("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                    return;
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.e = wrapper;
        }
    }

    public final void l(rv7 rv7Var, sw7 sw7Var) {
        k();
        p9c p9cVar = (p9c) this.e;
        Toolbar toolbar = p9cVar.a;
        ua uaVar = p9cVar.m;
        if (uaVar == null) {
            uaVar = new ua(toolbar.getContext());
            p9cVar.m = uaVar;
        }
        uaVar.e = sw7Var;
        if (rv7Var == null && toolbar.a == null) {
            return;
        }
        toolbar.f();
        rv7 rv7Var2 = toolbar.a.G1;
        if (rv7Var2 == rv7Var) {
            return;
        }
        if (rv7Var2 != null) {
            rv7Var2.r(toolbar.b2);
            rv7Var2.r(toolbar.c2);
        }
        if (toolbar.c2 == null) {
            toolbar.c2 = new j9c(toolbar);
        }
        uaVar.E1 = true;
        Context context = toolbar.A1;
        if (rv7Var != null) {
            rv7Var.b(uaVar, context);
            rv7Var.b(toolbar.c2, toolbar.A1);
        } else {
            uaVar.k(context, null);
            toolbar.c2.k(toolbar.A1, null);
            uaVar.i();
            toolbar.c2.i();
        }
        toolbar.a.setPopupTheme(toolbar.B1);
        toolbar.a.setPresenter(uaVar);
        toolbar.b2 = uaVar;
        toolbar.u();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        n0d n0dVarG = n0d.g(windowInsets, this);
        boolean zA = a(this.d, new Rect(n0dVarG.b(), n0dVarG.d(), n0dVarG.c(), n0dVarG.a()), false);
        WeakHashMap weakHashMap = rsc.a;
        Rect rect = this.D1;
        ksc.b(this, n0dVarG, rect);
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        k0d k0dVar = n0dVarG.a;
        n0d n0dVarR = k0dVar.r(i, i2, i3, i4);
        this.H1 = n0dVarR;
        boolean z = true;
        if (!this.I1.equals(n0dVarR)) {
            this.I1 = this.H1;
            zA = true;
        }
        Rect rect2 = this.E1;
        if (rect2.equals(rect)) {
            z = zA;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return k0dVar.a().a.c().a.b().f();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        WeakHashMap weakHashMap = rsc.a;
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                g9 g9Var = (g9) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) g9Var).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) g9Var).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:24:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00df  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fd  */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        n0d n0dVar;
        int i3;
        b0d vzcVar;
        k();
        measureChildWithMargins(this.d, i, 0, i2, 0);
        g9 g9Var = (g9) this.d.getLayoutParams();
        int iMax = Math.max(0, this.d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) g9Var).leftMargin + ((ViewGroup.MarginLayoutParams) g9Var).rightMargin);
        int iMax2 = Math.max(0, this.d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) g9Var).topMargin + ((ViewGroup.MarginLayoutParams) g9Var).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.d.getMeasuredState());
        WeakHashMap weakHashMap = rsc.a;
        boolean z = (getWindowSystemUiVisibility() & 256) != 0;
        if (z) {
            measuredHeight = this.a;
            if (this.y1 && this.d.getTabContainer() != null) {
                measuredHeight += this.a;
            }
        } else {
            measuredHeight = this.d.getVisibility() != 8 ? this.d.getMeasuredHeight() : 0;
        }
        Rect rect = this.D1;
        Rect rect2 = this.F1;
        rect2.set(rect);
        this.J1 = this.H1;
        if (this.g || z) {
            r96 r96VarC = r96.c(this.J1.b(), this.J1.d() + measuredHeight, this.J1.c(), this.J1.a());
            n0dVar = this.J1;
            i3 = Build.VERSION.SDK_INT;
            if (i3 >= 36) {
                vzcVar = new a0d(n0dVar);
            } else if (i3 >= 35) {
                vzcVar = new zzc(n0dVar);
            } else if (i3 >= 34) {
                vzcVar = new yzc(n0dVar);
            } else if (i3 >= 31) {
                vzcVar = new xzc(n0dVar);
            } else if (i3 >= 30) {
                vzcVar = new wzc(n0dVar);
            } else {
                vzcVar = new vzc(n0dVar);
            }
            vzcVar.h(r96VarC);
            this.J1 = vzcVar.b();
        } else {
            h9 h9Var = this.S1;
            n0d n0dVar2 = U1;
            Rect rect3 = this.G1;
            ksc.b(h9Var, n0dVar2, rect3);
            if (rect3.equals(V1)) {
                r96 r96VarC2 = r96.c(this.J1.b(), this.J1.d() + measuredHeight, this.J1.c(), this.J1.a());
                n0dVar = this.J1;
                i3 = Build.VERSION.SDK_INT;
                if (i3 >= 36) {
                    vzcVar = new a0d(n0dVar);
                } else if (i3 >= 35) {
                    vzcVar = new zzc(n0dVar);
                } else if (i3 >= 34) {
                    vzcVar = new yzc(n0dVar);
                } else if (i3 >= 31) {
                    vzcVar = new xzc(n0dVar);
                } else if (i3 >= 30) {
                    vzcVar = new wzc(n0dVar);
                } else {
                    vzcVar = new vzc(n0dVar);
                }
                vzcVar.h(r96VarC2);
                this.J1 = vzcVar.b();
            } else {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                this.J1 = this.J1.a.r(0, measuredHeight, 0, 0);
            }
        }
        a(this.c, rect2, true);
        if (!this.K1.equals(this.J1)) {
            n0d n0dVar3 = this.J1;
            this.K1 = n0dVar3;
            rsc.b(this.c, n0dVar3);
        }
        measureChildWithMargins(this.c, i, 0, i2, 0);
        g9 g9Var2 = (g9) this.c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) g9Var2).leftMargin + ((ViewGroup.MarginLayoutParams) g9Var2).rightMargin);
        int iMax4 = Math.max(iMax2, this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) g9Var2).topMargin + ((ViewGroup.MarginLayoutParams) g9Var2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.z1 || !z) {
            return false;
        }
        this.M1.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.M1.getFinalY() > this.d.getHeight()) {
            b();
            this.Q1.run();
        } else {
            b();
            this.P1.run();
        }
        this.A1 = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.B1 + i2;
        this.B1 = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        hzc hzcVar;
        duc ducVar;
        this.R1.a = i;
        this.B1 = getActionBarHideOffset();
        b();
        f9 f9Var = this.L1;
        if (f9Var == null || (ducVar = (hzcVar = (hzc) f9Var).t) == null) {
            return;
        }
        ducVar.a();
        hzcVar.t = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.d.getVisibility() != 0) {
            return false;
        }
        return this.z1;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.z1 || this.A1) {
            return;
        }
        if (this.B1 <= this.d.getHeight()) {
            b();
            postDelayed(this.P1, 600L);
        } else {
            b();
            postDelayed(this.Q1, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        k();
        int i2 = this.C1 ^ i;
        this.C1 = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        f9 f9Var = this.L1;
        if (f9Var != null) {
            hzc hzcVar = (hzc) f9Var;
            hzcVar.o = !z2;
            if (z || !z2) {
                if (hzcVar.q) {
                    hzcVar.q = false;
                    hzcVar.f(true);
                }
            } else if (!hzcVar.q) {
                hzcVar.q = true;
                hzcVar.f(true);
            }
        }
        if ((i2 & 256) == 0 || this.L1 == null) {
            return;
        }
        WeakHashMap weakHashMap = rsc.a;
        requestApplyInsets();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.b = i;
        f9 f9Var = this.L1;
        if (f9Var != null) {
            ((hzc) f9Var).n = i;
        }
    }

    public void setActionBarHideOffset(int i) {
        b();
        this.d.setTranslationY(-Math.max(0, Math.min(i, this.d.getHeight())));
    }

    public void setActionBarVisibilityCallback(f9 f9Var) {
        this.L1 = f9Var;
        if (getWindowToken() != null) {
            ((hzc) this.L1).n = this.b;
            int i = this.C1;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = rsc.a;
                requestApplyInsets();
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.y1 = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.z1) {
            this.z1 = z;
            if (z) {
                return;
            }
            b();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        k();
        p9c p9cVar = (p9c) this.e;
        p9cVar.d = i != 0 ? dmd.o(p9cVar.a.getContext(), i) : null;
        p9cVar.c();
    }

    public void setLogo(int i) {
        k();
        p9c p9cVar = (p9c) this.e;
        p9cVar.e = i != 0 ? dmd.o(p9cVar.a.getContext(), i) : null;
        p9cVar.c();
    }

    public void setOverlayMode(boolean z) {
        this.g = z;
    }

    public void setWindowCallback(Window.Callback callback) {
        k();
        ((p9c) this.e).k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        k();
        p9c p9cVar = (p9c) this.e;
        if (p9cVar.g) {
            return;
        }
        Toolbar toolbar = p9cVar.a;
        p9cVar.h = charSequence;
        if ((p9cVar.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (p9cVar.g) {
                rsc.k(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new g9(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        k();
        p9c p9cVar = (p9c) this.e;
        p9cVar.d = drawable;
        p9cVar.c();
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // defpackage.yc8
    public final void h(View view, int i, int i2, int[] iArr, int i3) {
    }
}
