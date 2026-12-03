package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.Composer;
import com.pickle.client.R;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d2 extends ViewGroup {
    public WeakReference a;
    public IBinder b;
    public i2d c;
    public v53 d;
    public q43 e;
    public cj3 f;
    public boolean g;
    public boolean y1;
    public boolean z1;

    public d2(Context context) {
        super(context, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        cn cnVar = new cn(this, 4);
        addOnAttachStateChangeListener(cnVar);
        ssc sscVar = new ssc(this);
        lqf.b(this).a.add(sscVar);
        this.f = new cj3(3, this, cnVar, sscVar);
    }

    private final void setParentContext(v53 v53Var) {
        if (this.d != v53Var) {
            this.d = v53Var;
            if (v53Var != null) {
                this.a = null;
            }
            i2d i2dVar = this.c;
            if (i2dVar != null) {
                i2dVar.a();
                this.c = null;
                if (isAttachedToWindow()) {
                    f();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.b != iBinder) {
            this.b = iBinder;
            this.a = null;
        }
    }

    public abstract void a(Composer composer, int i);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        c();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        c();
        return super.addViewInLayout(view, i, layoutParams);
    }

    public final void b() {
        if (isAttachedToWindow()) {
            setPreviousAttachedWindowToken(getWindowToken());
            if (this.e == null) {
                zk zkVar = null;
                if (getChildCount() != 0) {
                    View childAt = getChildAt(0);
                    if (childAt instanceof zk) {
                        zkVar = (zk) childAt;
                    }
                }
                if (zkVar != null) {
                    zkVar.setComposeViewContext(k(fjf.c(this), zkVar.getComposeViewContext()));
                }
            }
            if (getShouldCreateCompositionOnAttachedToWindow()) {
                f();
            }
        }
    }

    public final void c() {
        if (this.y1) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void d() {
        q43 q43Var;
        if (this.d != null || isAttachedToWindow() || ((q43Var = this.e) != null && q43Var.a.isAttachedToWindow())) {
            f();
        } else {
            oq3.j("createComposition requires a previous call to createComposition(ComposeViewContext), a parent reference, or the View to be attached to a window. Attach the View or call setParentCompositionReference.");
        }
    }

    public final void e() {
        View childAt = getChildAt(0);
        zk zkVar = childAt instanceof zk ? (zk) childAt : null;
        if (zkVar != null && zkVar.X2) {
            zkVar.getComposeViewContext().b();
            zkVar.X2 = false;
        }
        i2d i2dVar = this.c;
        if (i2dVar != null) {
            i2dVar.a();
        }
        this.c = null;
        requestLayout();
    }

    public final void f() {
        if (this.c == null) {
            int i = 0;
            try {
                this.y1 = true;
                Trace.beginSection("Compose:initializeView");
                try {
                    q43 q43VarI = this.e;
                    if (q43VarI == null) {
                        q43VarI = i();
                    }
                    this.c = l2d.a(this, q43VarI, new z23(new c2(this, i), true, 1003123809));
                    Trace.endSection();
                    this.y1 = false;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } catch (Throwable th2) {
                this.y1 = false;
                throw th2;
            }
        }
    }

    public void g(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: getAutoClearFocusBehavior-4UtRPd4, reason: not valid java name */
    public final int m116getAutoClearFocusBehavior4UtRPd4() {
        Object tag = getTag(R.id.auto_clear_focus_behavior_tag);
        ah0 ah0Var = tag instanceof ah0 ? (ah0) tag : null;
        if (ah0Var != null) {
            return ah0Var.a;
        }
        return 1;
    }

    public final q43 getComposeViewContext$ui() {
        return this.e;
    }

    public final boolean getHasComposition() {
        return this.c != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.g;
    }

    public void h(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    public final q43 i() {
        q43 composeViewContext;
        ptc ptcVar;
        if (getChildCount() == 0) {
            composeViewContext = null;
        } else {
            View childAt = getChildAt(0);
            zk zkVar = childAt instanceof zk ? (zk) childAt : null;
            if (zkVar != null) {
                composeViewContext = zkVar.getComposeViewContext();
            } else {
                composeViewContext = null;
            }
        }
        View viewC = fjf.c(this);
        q43 q43VarD = fjf.d(viewC);
        if (q43VarD != null) {
            return k(viewC, q43VarD);
        }
        v53 v53VarJ = j();
        a37 a37VarA = okf.a(viewC);
        if (a37VarA == null) {
            a37VarA = composeViewContext != null ? composeViewContext.c : null;
            if (a37VarA == null) {
                oq3.j("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
                return null;
            }
        }
        a37 a37Var = a37VarA;
        v9a v9aVarF = qkf.f(viewC);
        if (v9aVarF == null) {
            v9aVarF = composeViewContext != null ? composeViewContext.d : null;
            if (v9aVarF == null) {
                oq3.j("Composed into the View which doesn't propagate ViewTreeSavedStateRegistryOwner!");
                return null;
            }
        }
        v9a v9aVar = v9aVarF;
        ptc ptcVarC = rkf.c(viewC);
        if (ptcVarC == null) {
            ptcVar = composeViewContext != null ? composeViewContext.e : null;
        } else {
            ptcVar = ptcVarC;
        }
        q43 q43Var = new q43(fjf.d(fjf.c(viewC)), viewC, v53VarJ, a37Var, v9aVar, ptcVar);
        viewC.setTag(R.id.androidx_compose_ui_view_compose_view_context, new WeakReference(q43Var));
        return q43Var;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.z1 || super.isTransitionGroup();
    }

    public final v53 j() {
        ym9 ym9Var;
        lh3 lh3Var;
        uq uqVar;
        Object objD;
        v53 v53VarA = this.d;
        if (v53VarA == null) {
            v53VarA = j1d.a(this);
            if (v53VarA == null) {
                ViewParent parent = getParent();
                while (true) {
                    if (v53VarA != null || !(objD instanceof View)) {
                        objD = parent;
                        break;
                    }
                    objD = parent;
                    View view = (View) objD;
                    v53VarA = j1d.a(view);
                    objD = nkf.d(view);
                }
            }
            boolean z = false;
            if (v53VarA != null) {
                v53 v53Var = (!(v53VarA instanceof ym9) || ((vm9) ((ym9) v53VarA).u.getValue()).compareTo(vm9.b) > 0) ? v53VarA : null;
                if (v53Var != null) {
                    this.a = new WeakReference(v53Var);
                }
            } else {
                v53VarA = null;
            }
            if (v53VarA == null) {
                WeakReference weakReference = this.a;
                if (weakReference == null || (v53VarA = (v53) weakReference.get()) == null || ((v53VarA instanceof ym9) && ((vm9) ((ym9) v53VarA).u.getValue()).compareTo(vm9.b) <= 0)) {
                    v53VarA = null;
                }
                if (v53VarA == null) {
                    if (!isAttachedToWindow()) {
                        o86.b("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                    }
                    View view2 = this;
                    Object parent2 = nkf.d(this);
                    while (parent2 instanceof View) {
                        View view3 = (View) parent2;
                        if (view3.getId() == 16908290) {
                            break;
                        }
                        view2 = view3;
                        parent2 = view3.getParent();
                    }
                    v53 v53VarA2 = j1d.a(view2);
                    if (v53VarA2 == null) {
                        ((e1d) f1d.a.get()).getClass();
                        lh3 lh3Var2 = ym4.a;
                        xub xubVar = sq.A1;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            lh3Var = (lh3) sq.A1.getValue();
                        } else {
                            lh3Var = (lh3) sq.B1.get();
                            if (lh3Var == null) {
                                oq3.j("no AndroidUiDispatcher for this thread");
                                return null;
                            }
                        }
                        lh3 lh3VarPlus = lh3Var.plus(lh3Var2);
                        uq uqVar2 = (uq) lh3VarPlus.get(ike.X);
                        if (uqVar2 != null) {
                            uqVar = new uq(uqVar2);
                            m30 m30Var = (m30) uqVar.c;
                            synchronized (m30Var.c) {
                                m30Var.b = false;
                            }
                        } else {
                            uqVar = null;
                        }
                        oo9 oo9Var = new oo9();
                        lh3 e28Var = (d28) lh3VarPlus.get(uue.f);
                        if (e28Var == null) {
                            e28Var = new e28(view2.getContext().getApplicationContext());
                            oo9Var.a = e28Var;
                        }
                        if (uqVar != null) {
                            lh3Var2 = uqVar;
                        }
                        lh3 lh3VarPlus2 = lh3VarPlus.plus(lh3Var2).plus(e28Var);
                        ym9Var = new ym9(lh3VarPlus2);
                        synchronized (ym9Var.c) {
                            ym9Var.t = true;
                        }
                        cf3 cf3VarA = qkf.a(lh3VarPlus2);
                        a37 a37VarA = okf.a(view2);
                        j27 lifecycle = a37VarA != null ? a37VarA.getLifecycle() : null;
                        if (lifecycle == null) {
                            o86.c("ViewTreeLifecycleOwner not found from " + view2);
                            rr3.d();
                            return null;
                        }
                        view2.addOnAttachStateChangeListener(new f85(4, view2, ym9Var));
                        lifecycle.a(new h1d(cf3VarA, uqVar, ym9Var, oo9Var));
                        view2.setTag(R.id.androidx_compose_ui_view_composition_context, ym9Var);
                        ig5 ig5Var = ig5.a;
                        Handler handler = view2.getHandler();
                        int i = al5.a;
                        view2.addOnAttachStateChangeListener(new cn(wye.e(ig5Var, new yk5(handler, "windowRecomposer cleanup", false).f, null, new s6b(ym9Var, view2, z ? 1 : 0, 13), 2), 5));
                    } else {
                        if (!(v53VarA2 instanceof ym9)) {
                            oq3.j("root viewTreeParentCompositionContext is not a Recomposer");
                            return null;
                        }
                        ym9Var = (ym9) v53VarA2;
                    }
                    ym9 ym9Var2 = ((vm9) ym9Var.u.getValue()).compareTo(vm9.b) > 0 ? ym9Var : null;
                    if (ym9Var2 != null) {
                        this.a = new WeakReference(ym9Var2);
                    }
                    return ym9Var;
                }
            }
        }
        return v53VarA;
    }

    public final q43 k(View view, q43 q43Var) {
        v53 v53VarJ = j();
        a37 a37VarA = okf.a(view);
        ptc ptcVarC = rkf.c(view);
        v9a v9aVarF = qkf.f(view);
        v53 v53Var = q43Var.b;
        v9a v9aVar = q43Var.d;
        a37 a37Var = q43Var.c;
        if (v53VarJ == v53Var && a37VarA == a37Var && ptcVarC == q43Var.e && v9aVarF == v9aVar) {
            return q43Var;
        }
        if (v53VarJ.j() != q43Var.b.j()) {
            e();
        }
        if (a37VarA == null) {
            a37VarA = a37Var;
        }
        q43 q43Var2 = new q43(q43Var, view, v53VarJ, a37VarA, v9aVarF == null ? v9aVar : v9aVarF, ptcVarC);
        view.setTag(R.id.androidx_compose_ui_view_compose_view_context, new WeakReference(q43Var2));
        return q43Var2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        q68 q68Var = j1d.a;
        Object objD = nkf.d(this);
        View view = this;
        while (objD instanceof View) {
            View view2 = (View) objD;
            if (view2.getId() == 16908290) {
                break;
            }
            view = view2;
            objD = view2.getParent();
        }
        if (view.getParent() == null) {
            getHandler().postAtFrontOfQueue(new b2(this, 0));
        } else {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        g(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        f();
        h(i, i2);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i);
        }
    }

    /* JADX INFO: renamed from: setAutoClearFocusBehavior-17tfJxM, reason: not valid java name */
    public final void m117setAutoClearFocusBehavior17tfJxM(int i) {
        setTag(R.id.auto_clear_focus_behavior_tag, new ah0(i));
    }

    public final void setComposeViewContext$ui(q43 q43Var) {
        if (this.e != q43Var) {
            if (q43Var == null) {
                e();
            } else if (getChildCount() != 0) {
                View childAt = getChildAt(0);
                zk zkVar = childAt instanceof zk ? (zk) childAt : null;
                if (zkVar != null) {
                    if (zkVar.getCoroutineContext() != q43Var.b.j()) {
                        e();
                    }
                    zkVar.setComposeViewContext(q43Var);
                }
            }
            this.e = q43Var;
        }
    }

    public final void setParentCompositionContext(v53 v53Var) {
        setParentContext(v53Var);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.g = z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((zk) ((mp8) childAt)).setShowLayoutBounds(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.z1 = true;
    }

    public final void setViewCompositionStrategy(tsc tscVar) {
        cj3 cj3Var = this.f;
        if (cj3Var != null) {
            cj3Var.invoke();
        }
        ((hkf) tscVar).getClass();
        cn cnVar = new cn(this, 4);
        addOnAttachStateChangeListener(cnVar);
        ssc sscVar = new ssc(this);
        lqf.b(this).a.add(sscVar);
        this.f = new cj3(3, this, cnVar, sscVar);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        c();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        c();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        c();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        c();
        super.addView(view, i, layoutParams);
    }

    public static /* synthetic */ void getComposeViewContext$ui$annotations() {
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }
}
