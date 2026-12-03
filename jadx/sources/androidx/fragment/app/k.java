package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.strictmode.WrongFragmentContainerViolation;
import com.pickle.client.R;
import defpackage.a85;
import defpackage.b85;
import defpackage.be7;
import defpackage.c37;
import defpackage.ch0;
import defpackage.cn;
import defpackage.d85;
import defpackage.de7;
import defpackage.en9;
import defpackage.g27;
import defpackage.h27;
import defpackage.hxa;
import defpackage.ijf;
import defpackage.o85;
import defpackage.oe9;
import defpackage.oq3;
import defpackage.pm7;
import defpackage.px3;
import defpackage.q85;
import defpackage.qhb;
import defpackage.r85;
import defpackage.rsc;
import defpackage.sv3;
import defpackage.uhb;
import defpackage.v85;
import defpackage.w85;
import defpackage.y75;
import defpackage.yo9;
import defpackage.z85;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    public final b85 a;
    public final hxa b;
    public final Fragment c;
    public boolean d = false;
    public int e = -1;

    public k(b85 b85Var, hxa hxaVar, ClassLoader classLoader, h hVar, FragmentState fragmentState) {
        this.a = b85Var;
        this.b = hxaVar;
        Fragment fragmentA = hVar.a(classLoader, fragmentState.a);
        Bundle bundle = fragmentState.Z;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        fragmentA.O(bundle);
        fragmentA.e = fragmentState.b;
        fragmentA.A1 = fragmentState.c;
        fragmentA.C1 = true;
        fragmentA.J1 = fragmentState.d;
        fragmentA.K1 = fragmentState.e;
        fragmentA.L1 = fragmentState.f;
        fragmentA.O1 = fragmentState.g;
        fragmentA.z1 = fragmentState.X;
        fragmentA.N1 = fragmentState.Y;
        fragmentA.M1 = fragmentState.y1;
        fragmentA.a2 = h27.values()[fragmentState.z1];
        Bundle bundle2 = fragmentState.A1;
        if (bundle2 != null) {
            fragmentA.b = bundle2;
        } else {
            fragmentA.b = new Bundle();
        }
        this.c = fragmentA;
        if (j.I(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentA);
        }
    }

    public final void a() {
        boolean zI = j.I(3);
        Fragment fragment = this.c;
        if (zI) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + fragment);
        }
        fragment.H1.P();
        fragment.a = 3;
        fragment.R1 = false;
        fragment.s();
        if (!fragment.R1) {
            throw new SuperNotCalledException(px3.i("Fragment ", fragment, " did not call through to super.onActivityCreated()"));
        }
        if (j.I(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + fragment);
        }
        View view = fragment.T1;
        if (view != null) {
            Bundle bundle = fragment.b;
            SparseArray<Parcelable> sparseArray = fragment.c;
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
                fragment.c = null;
            }
            if (fragment.T1 != null) {
                fragment.c2.e.a(fragment.d);
                fragment.d = null;
            }
            fragment.R1 = false;
            fragment.H(bundle);
            if (!fragment.R1) {
                throw new SuperNotCalledException(px3.i("Fragment ", fragment, " did not call through to super.onViewStateRestored()"));
            }
            if (fragment.T1 != null) {
                fragment.c2.a(g27.ON_CREATE);
            }
        }
        fragment.b = null;
        o85 o85Var = fragment.H1;
        o85Var.G = false;
        o85Var.H = false;
        o85Var.N.f = false;
        o85Var.t(4);
        this.a.j(false);
    }

    public final void b() {
        View view;
        View view2;
        ArrayList arrayList = (ArrayList) this.b.b;
        Fragment fragment = this.c;
        ViewGroup viewGroup = fragment.S1;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = arrayList.indexOf(fragment);
            for (int i = iIndexOf - 1; i >= 0; i--) {
                Fragment fragment2 = (Fragment) arrayList.get(i);
                if (fragment2.S1 == viewGroup && (view2 = fragment2.T1) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                }
            }
            while (true) {
                iIndexOf++;
                if (iIndexOf >= arrayList.size()) {
                    break;
                }
                Fragment fragment3 = (Fragment) arrayList.get(iIndexOf);
                if (fragment3.S1 == viewGroup && (view = fragment3.T1) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view);
                    break;
                }
            }
        }
        fragment.S1.addView(fragment.T1, iIndexOfChild);
    }

    public final void c() {
        boolean zI = j.I(3);
        Fragment fragment = this.c;
        if (zI) {
            Log.d("FragmentManager", "moveto ATTACHED: " + fragment);
        }
        Fragment fragment2 = fragment.g;
        k kVar = null;
        hxa hxaVar = this.b;
        if (fragment2 != null) {
            k kVar2 = (k) ((HashMap) hxaVar.c).get(fragment2.e);
            if (kVar2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(fragment);
                Fragment fragment3 = fragment.g;
                sb.append(" declared target fragment ");
                sb.append(fragment3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            fragment.X = fragment.g.e;
            fragment.g = null;
            kVar = kVar2;
        } else {
            String str = fragment.X;
            if (str != null && (kVar = (k) ((HashMap) hxaVar.c).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(fragment);
                sb2.append(" declared target fragment ");
                oq3.j(ch0.l(sb2, fragment.X, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (kVar != null) {
            kVar.k();
        }
        j jVar = fragment.F1;
        fragment.G1 = jVar.u;
        fragment.I1 = jVar.w;
        b85 b85Var = this.a;
        b85Var.p(false);
        ArrayList arrayList = fragment.h2;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Fragment fragment4 = ((y75) obj).a;
            fragment4.f2.a.a();
            ijf.e(fragment4);
        }
        arrayList.clear();
        fragment.H1.b(fragment.G1, fragment.d(), fragment);
        fragment.a = 0;
        fragment.R1 = false;
        fragment.u(fragment.G1.e);
        if (!fragment.R1) {
            throw new SuperNotCalledException(px3.i("Fragment ", fragment, " did not call through to super.onAttach()"));
        }
        Iterator it = fragment.F1.n.iterator();
        while (it.hasNext()) {
            ((r85) it.next()).a(fragment);
        }
        o85 o85Var = fragment.H1;
        o85Var.G = false;
        o85Var.H = false;
        o85Var.N.f = false;
        o85Var.t(0);
        b85Var.k(false);
    }

    public final int d() {
        uhb uhbVar;
        Fragment fragment = this.c;
        if (fragment.F1 == null) {
            return fragment.a;
        }
        int iMin = this.e;
        int iOrdinal = fragment.a2.ordinal();
        int i = 0;
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (fragment.A1) {
            boolean z = fragment.B1;
            int i2 = this.e;
            if (z) {
                iMin = Math.max(i2, 2);
                View view = fragment.T1;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = i2 < 4 ? Math.min(iMin, fragment.a) : Math.min(iMin, 1);
            }
        }
        if (!fragment.y1) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = fragment.S1;
        if (viewGroup != null) {
            sv3 sv3VarF = sv3.f(viewGroup, fragment.k().G());
            uhb uhbVarD = sv3VarF.d(fragment);
            int i3 = uhbVarD != null ? uhbVarD.b : 0;
            ArrayList arrayList = sv3VarF.c;
            int size = arrayList.size();
            while (true) {
                if (i >= size) {
                    uhbVar = null;
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                uhbVar = (uhb) obj;
                Fragment fragment2 = uhbVar.c;
                fragment2.getClass();
                if (fragment2 == fragment && !uhbVar.f) {
                    break;
                }
            }
            i = (uhbVar == null || !(i3 == 0 || i3 == 1)) ? i3 : uhbVar.b;
        }
        if (i == 2) {
            iMin = Math.min(iMin, 6);
        } else if (i == 3) {
            iMin = Math.max(iMin, 3);
        } else if (fragment.z1) {
            iMin = fragment.r() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (fragment.U1 && fragment.a < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (j.I(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + fragment);
        }
        return iMin;
    }

    public final void e() {
        Parcelable parcelable;
        int i = 3;
        boolean zI = j.I(3);
        Fragment fragment = this.c;
        if (zI) {
            Log.d("FragmentManager", "moveto CREATED: " + fragment);
        }
        boolean z = fragment.Y1;
        Bundle bundle = fragment.b;
        if (z) {
            if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
                fragment.H1.V(parcelable);
                o85 o85Var = fragment.H1;
                o85Var.G = false;
                o85Var.H = false;
                o85Var.N.f = false;
                o85Var.t(1);
            }
            fragment.a = 1;
            return;
        }
        b85 b85Var = this.a;
        b85Var.q(false);
        Bundle bundle2 = fragment.b;
        fragment.H1.P();
        fragment.a = 1;
        fragment.R1 = false;
        fragment.b2.a(new en9(fragment, i));
        fragment.f2.a(bundle2);
        fragment.v(bundle2);
        fragment.Y1 = true;
        if (!fragment.R1) {
            throw new SuperNotCalledException(px3.i("Fragment ", fragment, " did not call through to super.onCreate()"));
        }
        fragment.b2.g(g27.ON_CREATE);
        b85Var.l(false);
    }

    public final void f() {
        String resourceName;
        Fragment fragment = this.c;
        if (fragment.A1) {
            return;
        }
        if (j.I(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
        }
        LayoutInflater layoutInflaterA = fragment.A(fragment.b);
        ViewGroup viewGroup = fragment.S1;
        if (viewGroup == null) {
            int i = fragment.K1;
            if (i == 0) {
                viewGroup = null;
            } else {
                if (i == -1) {
                    oq3.n(px3.i("Cannot create fragment ", fragment, " for a container view with no id"));
                    return;
                }
                viewGroup = (ViewGroup) fragment.F1.v.f(i);
                if (viewGroup == null) {
                    if (!fragment.C1) {
                        try {
                            resourceName = fragment.l().getResourceName(fragment.K1);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.K1) + " (" + resourceName + ") for fragment " + fragment);
                    }
                } else if (!(viewGroup instanceof d85)) {
                    v85 v85Var = w85.a;
                    w85.b(new WrongFragmentContainerViolation(fragment, "Attempting to add fragment " + fragment + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    w85.a(fragment).getClass();
                }
            }
        }
        fragment.S1 = viewGroup;
        fragment.I(layoutInflaterA, viewGroup, fragment.b);
        View view = fragment.T1;
        int i2 = 2;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            fragment.T1.setTag(R.id.fragment_container_view_tag, fragment);
            if (viewGroup != null) {
                b();
            }
            if (fragment.M1) {
                fragment.T1.setVisibility(8);
            }
            View view2 = fragment.T1;
            WeakHashMap weakHashMap = rsc.a;
            boolean zIsAttachedToWindow = view2.isAttachedToWindow();
            View view3 = fragment.T1;
            if (zIsAttachedToWindow) {
                view3.requestApplyInsets();
            } else {
                view3.addOnAttachStateChangeListener(new cn(view3, i2));
            }
            fragment.G(fragment.T1, fragment.b);
            fragment.H1.t(2);
            this.a.w(fragment, fragment.T1, false);
            int visibility = fragment.T1.getVisibility();
            fragment.f().j = fragment.T1.getAlpha();
            if (fragment.S1 != null && visibility == 0) {
                View viewFindFocus = fragment.T1.findFocus();
                if (viewFindFocus != null) {
                    fragment.f().k = viewFindFocus;
                    if (j.I(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragment);
                    }
                }
                fragment.T1.setAlpha(0.0f);
            }
        }
        fragment.a = 2;
    }

    public final void g() {
        Fragment fragmentS;
        boolean zI = j.I(3);
        Fragment fragment = this.c;
        if (zI) {
            Log.d("FragmentManager", "movefrom CREATED: " + fragment);
        }
        boolean zIsChangingConfigurations = true;
        int i = 0;
        boolean z = fragment.z1 && !fragment.r();
        hxa hxaVar = this.b;
        if (z) {
        }
        if (!z) {
            q85 q85Var = (q85) hxaVar.e;
            if (!((q85Var.a.containsKey(fragment.e) && q85Var.d) ? q85Var.e : true)) {
                String str = fragment.X;
                if (str != null && (fragmentS = hxaVar.s(str)) != null && fragmentS.O1) {
                    fragment.g = fragmentS;
                }
                fragment.a = 0;
                return;
            }
        }
        f fVar = fragment.G1;
        if (fVar != null) {
            zIsChangingConfigurations = ((q85) hxaVar.e).e;
        } else {
            Context context = fVar.e;
            if (context instanceof Activity) {
                zIsChangingConfigurations = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || zIsChangingConfigurations) {
            ((q85) hxaVar.e).a(fragment);
        }
        fragment.H1.k();
        fragment.b2.g(g27.ON_DESTROY);
        fragment.a = 0;
        fragment.R1 = false;
        fragment.Y1 = false;
        fragment.x();
        if (!fragment.R1) {
            throw new SuperNotCalledException(px3.i("Fragment ", fragment, " did not call through to super.onDestroy()"));
        }
        this.a.m(false);
        ArrayList arrayListU = hxaVar.u();
        int size = arrayListU.size();
        while (i < size) {
            Object obj = arrayListU.get(i);
            i++;
            k kVar = (k) obj;
            if (kVar != null) {
                Fragment fragment2 = kVar.c;
                if (fragment.e.equals(fragment2.X)) {
                    fragment2.g = fragment;
                    fragment2.X = null;
                }
            }
        }
        String str2 = fragment.X;
        if (str2 != null) {
            fragment.g = hxaVar.s(str2);
        }
        hxaVar.F(this);
    }

    public final void h() {
        View view;
        boolean zI = j.I(3);
        Fragment fragment = this.c;
        if (zI) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + fragment);
        }
        ViewGroup viewGroup = fragment.S1;
        if (viewGroup != null && (view = fragment.T1) != null) {
            viewGroup.removeView(view);
        }
        fragment.H1.t(1);
        if (fragment.T1 != null) {
            z85 z85Var = fragment.c2;
            z85Var.b();
            if (z85Var.d.d.compareTo(h27.c) >= 0) {
                fragment.c2.a(g27.ON_DESTROY);
            }
        }
        fragment.a = 1;
        fragment.R1 = false;
        fragment.y();
        if (!fragment.R1) {
            throw new SuperNotCalledException(px3.i("Fragment ", fragment, " did not call through to super.onDestroyView()"));
        }
        qhb qhbVar = ((de7) new pm7(fragment.getViewModelStore(), de7.c).M(yo9.a(de7.class))).a;
        int iG = qhbVar.g();
        for (int i = 0; i < iG; i++) {
            ((be7) qhbVar.h(i)).l();
        }
        fragment.D1 = false;
        this.a.x(false);
        fragment.S1 = null;
        fragment.T1 = null;
        fragment.c2 = null;
        fragment.d2.j(null);
        fragment.B1 = false;
    }

    public final void i() {
        boolean zI = j.I(3);
        Fragment fragment = this.c;
        if (zI) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + fragment);
        }
        fragment.a = -1;
        fragment.R1 = false;
        fragment.z();
        if (!fragment.R1) {
            throw new SuperNotCalledException(px3.i("Fragment ", fragment, " did not call through to super.onDetach()"));
        }
        o85 o85Var = fragment.H1;
        if (!o85Var.I) {
            o85Var.k();
            fragment.H1 = new o85();
        }
        this.a.n(false);
        fragment.a = -1;
        fragment.G1 = null;
        fragment.I1 = null;
        fragment.F1 = null;
        if (!fragment.z1 || fragment.r()) {
            q85 q85Var = (q85) this.b.e;
            if (!((q85Var.a.containsKey(fragment.e) && q85Var.d) ? q85Var.e : true)) {
                return;
            }
        }
        if (j.I(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + fragment);
        }
        fragment.o();
    }

    public final void j() {
        Fragment fragment = this.c;
        if (fragment.A1 && fragment.B1 && !fragment.D1) {
            if (j.I(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
            }
            fragment.I(fragment.A(fragment.b), null, fragment.b);
            View view = fragment.T1;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                fragment.T1.setTag(R.id.fragment_container_view_tag, fragment);
                if (fragment.M1) {
                    fragment.T1.setVisibility(8);
                }
                fragment.G(fragment.T1, fragment.b);
                fragment.H1.t(2);
                this.a.w(fragment, fragment.T1, false);
                fragment.a = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        hxa hxaVar = this.b;
        boolean z = this.d;
        Fragment fragment = this.c;
        if (z) {
            if (j.I(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + fragment);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int iD = d();
                int i = fragment.a;
                if (iD == i) {
                    if (!z2 && i == -1 && fragment.z1 && !fragment.r()) {
                        if (j.I(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + fragment);
                        }
                        ((q85) hxaVar.e).a(fragment);
                        hxaVar.F(this);
                        if (j.I(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + fragment);
                        }
                        fragment.o();
                    }
                    if (fragment.X1) {
                        if (fragment.T1 != null && (viewGroup = fragment.S1) != null) {
                            sv3 sv3VarF = sv3.f(viewGroup, fragment.k().G());
                            if (fragment.M1) {
                                if (j.I(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + fragment);
                                }
                                sv3VarF.a(3, 1, this);
                            } else {
                                if (j.I(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + fragment);
                                }
                                sv3VarF.a(2, 1, this);
                            }
                        }
                        j jVar = fragment.F1;
                        if (jVar != null && fragment.y1 && j.J(fragment)) {
                            jVar.F = true;
                        }
                        fragment.X1 = false;
                        fragment.H1.n();
                    }
                    return;
                }
                if (iD <= i) {
                    switch (i - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            g();
                            break;
                        case 1:
                            h();
                            fragment.a = 1;
                            break;
                        case 2:
                            fragment.B1 = false;
                            fragment.a = 2;
                            break;
                        case 3:
                            if (j.I(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + fragment);
                            }
                            if (fragment.T1 != null && fragment.c == null) {
                                p();
                            }
                            if (fragment.T1 != null && (viewGroup2 = fragment.S1) != null) {
                                sv3 sv3VarF2 = sv3.f(viewGroup2, fragment.k().G());
                                if (j.I(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + fragment);
                                }
                                sv3VarF2.a(1, 3, this);
                            }
                            fragment.a = 3;
                            break;
                        case 4:
                            r();
                            break;
                        case 5:
                            fragment.a = 5;
                            break;
                        case 6:
                            l();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (fragment.T1 != null && (viewGroup3 = fragment.S1) != null) {
                                sv3 sv3VarF3 = sv3.f(viewGroup3, fragment.k().G());
                                int iB = oe9.b(fragment.T1.getVisibility());
                                if (j.I(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + fragment);
                                }
                                sv3VarF3.a(iB, 2, this);
                            }
                            fragment.a = 4;
                            break;
                        case 5:
                            q();
                            break;
                        case 6:
                            fragment.a = 6;
                            break;
                        case 7:
                            n();
                            break;
                    }
                }
                z2 = true;
            }
        } finally {
            this.d = false;
        }
    }

    public final void l() {
        boolean zI = j.I(3);
        Fragment fragment = this.c;
        if (zI) {
            Log.d("FragmentManager", "movefrom RESUMED: " + fragment);
        }
        fragment.H1.t(5);
        if (fragment.T1 != null) {
            fragment.c2.a(g27.ON_PAUSE);
        }
        fragment.b2.g(g27.ON_PAUSE);
        fragment.a = 6;
        fragment.R1 = false;
        fragment.B();
        if (!fragment.R1) {
            throw new SuperNotCalledException(px3.i("Fragment ", fragment, " did not call through to super.onPause()"));
        }
        this.a.o(false);
    }

    public final void m(ClassLoader classLoader) {
        Fragment fragment = this.c;
        Bundle bundle = fragment.b;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        fragment.c = fragment.b.getSparseParcelableArray("android:view_state");
        fragment.d = fragment.b.getBundle("android:view_registry_state");
        String string = fragment.b.getString("android:target_state");
        fragment.X = string;
        if (string != null) {
            fragment.Y = fragment.b.getInt("android:target_req_state", 0);
        }
        boolean z = fragment.b.getBoolean("android:user_visible_hint", true);
        fragment.V1 = z;
        if (z) {
            return;
        }
        fragment.U1 = true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    public final void n() {
        boolean zRequestFocus;
        String str;
        boolean zI = j.I(3);
        Fragment fragment = this.c;
        if (zI) {
            Log.d("FragmentManager", "moveto RESUMED: " + fragment);
        }
        a85 a85Var = fragment.W1;
        View view = a85Var == null ? null : a85Var.k;
        if (view != null) {
            if (view == fragment.T1) {
                zRequestFocus = view.requestFocus();
                if (j.I(2)) {
                    StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                    sb.append(view);
                    sb.append(" ");
                    if (zRequestFocus) {
                        str = "succeeded";
                    } else {
                        str = "failed";
                    }
                    sb.append(str);
                    sb.append(" on Fragment ");
                    sb.append(fragment);
                    sb.append(" resulting in focused view ");
                    sb.append(fragment.T1.findFocus());
                    Log.v("FragmentManager", sb.toString());
                }
            } else {
                ViewParent parent = view.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent == fragment.T1) {
                            zRequestFocus = view.requestFocus();
                            if (j.I(2)) {
                                StringBuilder sb2 = new StringBuilder("requestFocus: Restoring focused view ");
                                sb2.append(view);
                                sb2.append(" ");
                                if (zRequestFocus) {
                                    str = "succeeded";
                                } else {
                                    str = "failed";
                                }
                                sb2.append(str);
                                sb2.append(" on Fragment ");
                                sb2.append(fragment);
                                sb2.append(" resulting in focused view ");
                                sb2.append(fragment.T1.findFocus());
                                Log.v("FragmentManager", sb2.toString());
                            }
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
            }
        }
        fragment.f().k = null;
        fragment.H1.P();
        fragment.H1.y(true);
        fragment.a = 7;
        fragment.R1 = false;
        fragment.C();
        if (!fragment.R1) {
            throw new SuperNotCalledException(px3.i("Fragment ", fragment, " did not call through to super.onResume()"));
        }
        c37 c37Var = fragment.b2;
        g27 g27Var = g27.ON_RESUME;
        c37Var.g(g27Var);
        if (fragment.T1 != null) {
            fragment.c2.d.g(g27Var);
        }
        o85 o85Var = fragment.H1;
        o85Var.G = false;
        o85Var.H = false;
        o85Var.N.f = false;
        o85Var.t(7);
        this.a.s(false);
        fragment.b = null;
        fragment.c = null;
        fragment.d = null;
    }

    public final Bundle o() {
        Bundle bundle = new Bundle();
        Fragment fragment = this.c;
        fragment.D(bundle);
        fragment.f2.b(bundle);
        bundle.putParcelable("android:support:fragments", fragment.H1.W());
        this.a.t(false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (fragment.T1 != null) {
            p();
        }
        if (fragment.c != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", fragment.c);
        }
        if (fragment.d != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", fragment.d);
        }
        if (!fragment.V1) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", fragment.V1);
        }
        return bundle;
    }

    public final void p() {
        Fragment fragment = this.c;
        if (fragment.T1 == null) {
            return;
        }
        if (j.I(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + fragment + " with view " + fragment.T1);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        fragment.T1.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            fragment.c = sparseArray;
        }
        Bundle bundle = new Bundle();
        fragment.c2.e.b(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        fragment.d = bundle;
    }

    public final void q() {
        boolean zI = j.I(3);
        Fragment fragment = this.c;
        if (zI) {
            Log.d("FragmentManager", "moveto STARTED: " + fragment);
        }
        fragment.H1.P();
        fragment.H1.y(true);
        fragment.a = 5;
        fragment.R1 = false;
        fragment.E();
        if (!fragment.R1) {
            throw new SuperNotCalledException(px3.i("Fragment ", fragment, " did not call through to super.onStart()"));
        }
        c37 c37Var = fragment.b2;
        g27 g27Var = g27.ON_START;
        c37Var.g(g27Var);
        if (fragment.T1 != null) {
            fragment.c2.d.g(g27Var);
        }
        o85 o85Var = fragment.H1;
        o85Var.G = false;
        o85Var.H = false;
        o85Var.N.f = false;
        o85Var.t(5);
        this.a.u(false);
    }

    public final void r() {
        boolean zI = j.I(3);
        Fragment fragment = this.c;
        if (zI) {
            Log.d("FragmentManager", "movefrom STARTED: " + fragment);
        }
        o85 o85Var = fragment.H1;
        o85Var.H = true;
        o85Var.N.f = true;
        o85Var.t(4);
        if (fragment.T1 != null) {
            fragment.c2.a(g27.ON_STOP);
        }
        fragment.b2.g(g27.ON_STOP);
        fragment.a = 4;
        fragment.R1 = false;
        fragment.F();
        if (!fragment.R1) {
            throw new SuperNotCalledException(px3.i("Fragment ", fragment, " did not call through to super.onStop()"));
        }
        this.a.v(false);
    }

    public k(b85 b85Var, hxa hxaVar, Fragment fragment) {
        this.a = b85Var;
        this.b = hxaVar;
        this.c = fragment;
    }

    public k(b85 b85Var, hxa hxaVar, Fragment fragment, FragmentState fragmentState) {
        this.a = b85Var;
        this.b = hxaVar;
        this.c = fragment;
        fragment.c = null;
        fragment.d = null;
        fragment.E1 = 0;
        fragment.B1 = false;
        fragment.y1 = false;
        Fragment fragment2 = fragment.g;
        fragment.X = fragment2 != null ? fragment2.e : null;
        fragment.g = null;
        Bundle bundle = fragmentState.A1;
        if (bundle != null) {
            fragment.b = bundle;
        } else {
            fragment.b = new Bundle();
        }
    }
}
