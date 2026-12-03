package androidx.fragment.app;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.pickle.client.R;
import defpackage.a37;
import defpackage.a85;
import defpackage.c37;
import defpackage.ee7;
import defpackage.h27;
import defpackage.i48;
import defpackage.i6;
import defpackage.ijf;
import defpackage.j27;
import defpackage.jtc;
import defpackage.ktc;
import defpackage.l58;
import defpackage.nd6;
import defpackage.o85;
import defpackage.oq3;
import defpackage.otc;
import defpackage.ptc;
import defpackage.px3;
import defpackage.ri3;
import defpackage.s9a;
import defpackage.si3;
import defpackage.t58;
import defpackage.t9a;
import defpackage.u9a;
import defpackage.ul5;
import defpackage.v9a;
import defpackage.w9a;
import defpackage.y75;
import defpackage.z75;
import defpackage.z85;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, a37, ptc, ul5, v9a {
    public static final Object j2 = new Object();
    public boolean A1;
    public boolean B1;
    public boolean C1;
    public boolean D1;
    public int E1;
    public j F1;
    public f G1;
    public Fragment I1;
    public int J1;
    public int K1;
    public String L1;
    public boolean M1;
    public boolean N1;
    public boolean O1;
    public boolean P1;
    public boolean R1;
    public ViewGroup S1;
    public View T1;
    public boolean U1;
    public a85 W1;
    public boolean X1;
    public int Y;
    public boolean Y1;
    public String Z1;
    public h27 a2;
    public Bundle b;
    public c37 b2;
    public SparseArray c;
    public z85 c2;
    public Bundle d;
    public final t58 d2;
    public w9a e2;
    public Bundle f;
    public t9a f2;
    public Fragment g;
    public int g2;
    public final ArrayList h2;
    public final y75 i2;
    public boolean y1;
    public boolean z1;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String X = null;
    public Boolean Z = null;
    public o85 H1 = new o85();
    public boolean Q1 = true;
    public boolean V1 = true;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static class InstantiationException extends RuntimeException {
    }

    public Fragment() {
        new i6(this, 11);
        this.a2 = h27.e;
        this.d2 = new t58();
        new AtomicInteger();
        this.h2 = new ArrayList();
        this.i2 = new y75(this);
        n();
    }

    public LayoutInflater A(Bundle bundle) {
        f fVar = this.G1;
        if (fVar == null) {
            oq3.j("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        g gVar = fVar.X;
        LayoutInflater layoutInflaterCloneInContext = gVar.getLayoutInflater().cloneInContext(gVar);
        layoutInflaterCloneInContext.setFactory2(this.H1.f);
        return layoutInflaterCloneInContext;
    }

    public void B() {
        this.R1 = true;
    }

    public void C() {
        this.R1 = true;
    }

    public void E() {
        this.R1 = true;
    }

    public void F() {
        this.R1 = true;
    }

    public void H(Bundle bundle) {
        this.R1 = true;
    }

    public void I(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.H1.P();
        this.D1 = true;
        this.c2 = new z85(this, getViewModelStore());
        View viewW = w(layoutInflater, viewGroup);
        this.T1 = viewW;
        z85 z85Var = this.c2;
        if (viewW == null) {
            if (z85Var.d == null) {
                this.c2 = null;
                return;
            } else {
                oq3.j("Called getViewLifecycleOwner() but onCreateView() returned null");
                return;
            }
        }
        z85Var.b();
        View view = this.T1;
        z85 z85Var2 = this.c2;
        view.getClass();
        view.setTag(R.id.view_tree_lifecycle_owner, z85Var2);
        View view2 = this.T1;
        z85 z85Var3 = this.c2;
        view2.getClass();
        view2.setTag(R.id.view_tree_view_model_store_owner, z85Var3);
        View view3 = this.T1;
        z85 z85Var4 = this.c2;
        view3.getClass();
        view3.setTag(R.id.view_tree_saved_state_registry_owner, z85Var4);
        this.d2.j(this.c2);
    }

    public final g J() {
        g gVarG = g();
        if (gVarG != null) {
            return gVarG;
        }
        oq3.j(px3.i("Fragment ", this, " not attached to an activity."));
        return null;
    }

    public final Bundle K() {
        Bundle bundle = this.f;
        if (bundle != null) {
            return bundle;
        }
        oq3.j(px3.i("Fragment ", this, " does not have any arguments."));
        return null;
    }

    public final Context L() {
        Context contextI = i();
        if (contextI != null) {
            return contextI;
        }
        oq3.j(px3.i("Fragment ", this, " not attached to a context."));
        return null;
    }

    public final View M() {
        View view = this.T1;
        if (view != null) {
            return view;
        }
        oq3.j(px3.i("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
        return null;
    }

    public final void N(int i, int i2, int i3, int i4) {
        if (this.W1 == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        f().b = i;
        f().c = i2;
        f().d = i3;
        f().e = i4;
    }

    public final void O(Bundle bundle) {
        j jVar = this.F1;
        if (jVar != null) {
            if (jVar == null ? false : jVar.N()) {
                oq3.j("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    public final void P(boolean z) {
        if (this.Q1 != z) {
            this.Q1 = z;
            if (this.P1 && p() && !q()) {
                this.G1.X.invalidateMenu();
            }
        }
    }

    public final void Q(Intent intent, int i, Bundle bundle) {
        if (this.G1 == null) {
            oq3.j(px3.i("Fragment ", this, " not attached to Activity"));
            return;
        }
        j jVarK = k();
        if (jVarK.B != null) {
            jVarK.E.addLast(new FragmentManager$LaunchedFragmentInfo(this.e, i));
            if (intent != null && bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            jVarK.B.a(intent, null);
            return;
        }
        f fVar = jVarK.u;
        if (i == -1) {
            fVar.e.startActivity(intent, bundle);
        } else {
            fVar.getClass();
            oq3.j("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    public Activity c() {
        return g();
    }

    public i48 d() {
        return new z75(this);
    }

    public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.J1));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.K1));
        printWriter.print(" mTag=");
        printWriter.println(this.L1);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.a);
        printWriter.print(" mWho=");
        printWriter.print(this.e);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.E1);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.y1);
        printWriter.print(" mRemoving=");
        printWriter.print(this.z1);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.A1);
        printWriter.print(" mInLayout=");
        printWriter.println(this.B1);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.M1);
        printWriter.print(" mDetached=");
        printWriter.print(this.N1);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.Q1);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.P1);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.O1);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.V1);
        if (this.F1 != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.F1);
        }
        if (this.G1 != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.G1);
        }
        if (this.I1 != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.I1);
        }
        if (this.f != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f);
        }
        if (this.b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.b);
        }
        if (this.c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.c);
        }
        if (this.d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.d);
        }
        Fragment fragmentS = this.g;
        if (fragmentS == null) {
            j jVar = this.F1;
            fragmentS = (jVar == null || (str2 = this.X) == null) ? null : jVar.c.s(str2);
        }
        if (fragmentS != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(fragmentS);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.Y);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        a85 a85Var = this.W1;
        printWriter.println(a85Var == null ? false : a85Var.a);
        a85 a85Var2 = this.W1;
        if ((a85Var2 == null ? 0 : a85Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            a85 a85Var3 = this.W1;
            printWriter.println(a85Var3 == null ? 0 : a85Var3.b);
        }
        a85 a85Var4 = this.W1;
        if ((a85Var4 == null ? 0 : a85Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            a85 a85Var5 = this.W1;
            printWriter.println(a85Var5 == null ? 0 : a85Var5.c);
        }
        a85 a85Var6 = this.W1;
        if ((a85Var6 == null ? 0 : a85Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            a85 a85Var7 = this.W1;
            printWriter.println(a85Var7 == null ? 0 : a85Var7.d);
        }
        a85 a85Var8 = this.W1;
        if ((a85Var8 == null ? 0 : a85Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            a85 a85Var9 = this.W1;
            printWriter.println(a85Var9 != null ? a85Var9.e : 0);
        }
        if (this.S1 != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.S1);
        }
        if (this.T1 != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.T1);
        }
        if (i() != null) {
            new ee7(this, getViewModelStore()).a(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.H1 + ":");
        this.H1.v(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final a85 f() {
        a85 a85Var = this.W1;
        if (a85Var != null) {
            return a85Var;
        }
        a85 a85Var2 = new a85();
        Object obj = j2;
        a85Var2.g = obj;
        a85Var2.h = obj;
        a85Var2.i = obj;
        a85Var2.j = 1.0f;
        a85Var2.k = null;
        this.W1 = a85Var2;
        return a85Var2;
    }

    public final g g() {
        f fVar = this.G1;
        if (fVar == null) {
            return null;
        }
        return fVar.d;
    }

    @Override // defpackage.ul5
    public final si3 getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = L().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && j.I(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + L().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        l58 l58Var = new l58(0);
        LinkedHashMap linkedHashMap = l58Var.a;
        if (application != null) {
            ri3 ri3Var = jtc.APPLICATION_KEY;
            ri3Var.getClass();
            linkedHashMap.put(ri3Var, application);
        }
        linkedHashMap.put(ijf.a, this);
        linkedHashMap.put(ijf.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(ijf.c, bundle);
        }
        return l58Var;
    }

    @Override // defpackage.ul5
    public final ktc getDefaultViewModelProviderFactory() {
        Application application = null;
        if (this.F1 == null) {
            oq3.j("Can't access ViewModels from detached fragment");
            return null;
        }
        w9a w9aVar = this.e2;
        if (w9aVar != null) {
            return w9aVar;
        }
        for (Context applicationContext = L().getApplicationContext(); applicationContext instanceof ContextWrapper; applicationContext = ((ContextWrapper) applicationContext).getBaseContext()) {
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
        }
        if (application == null && j.I(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + L().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        w9a w9aVar2 = new w9a(application, this, this.f);
        this.e2 = w9aVar2;
        return w9aVar2;
    }

    @Override // defpackage.a37
    public final j27 getLifecycle() {
        return this.b2;
    }

    @Override // defpackage.v9a
    public final s9a getSavedStateRegistry() {
        return this.f2.b;
    }

    @Override // defpackage.ptc
    public final otc getViewModelStore() {
        if (this.F1 == null) {
            oq3.j("Can't access ViewModels from detached fragment");
            return null;
        }
        if (j() == 1) {
            oq3.j("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap map = this.F1.N.c;
        otc otcVar = (otc) map.get(this.e);
        if (otcVar != null) {
            return otcVar;
        }
        otc otcVar2 = new otc();
        map.put(this.e, otcVar2);
        return otcVar2;
    }

    public final j h() {
        if (this.G1 != null) {
            return this.H1;
        }
        oq3.j(px3.i("Fragment ", this, " has not been attached yet."));
        return null;
    }

    public final Context i() {
        f fVar = this.G1;
        if (fVar == null) {
            return null;
        }
        return fVar.e;
    }

    public final int j() {
        h27 h27Var = this.a2;
        return (h27Var == h27.b || this.I1 == null) ? h27Var.ordinal() : Math.min(h27Var.ordinal(), this.I1.j());
    }

    public final j k() {
        j jVar = this.F1;
        if (jVar != null) {
            return jVar;
        }
        oq3.j(px3.i("Fragment ", this, " not associated with a fragment manager."));
        return null;
    }

    public final Resources l() {
        return L().getResources();
    }

    public final String m(int i) {
        return l().getString(i);
    }

    public final void n() {
        this.b2 = new c37(this, true);
        this.f2 = new t9a(new u9a(this, new nd6(this, 28)));
        this.e2 = null;
        ArrayList arrayList = this.h2;
        y75 y75Var = this.i2;
        if (arrayList.contains(y75Var)) {
            return;
        }
        if (this.a < 0) {
            arrayList.add(y75Var);
            return;
        }
        Fragment fragment = y75Var.a;
        fragment.f2.a.a();
        ijf.e(fragment);
    }

    public final void o() {
        n();
        this.Z1 = this.e;
        this.e = UUID.randomUUID().toString();
        this.y1 = false;
        this.z1 = false;
        this.A1 = false;
        this.B1 = false;
        this.C1 = false;
        this.E1 = 0;
        this.F1 = null;
        this.H1 = new o85();
        this.G1 = null;
        this.J1 = 0;
        this.K1 = 0;
        this.L1 = null;
        this.M1 = false;
        this.N1 = false;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.R1 = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        J().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.R1 = true;
    }

    public final boolean p() {
        return this.G1 != null && this.y1;
    }

    public final boolean q() {
        if (this.M1) {
            return true;
        }
        j jVar = this.F1;
        if (jVar != null) {
            Fragment fragment = this.I1;
            jVar.getClass();
            if (fragment == null ? false : fragment.q()) {
                return true;
            }
        }
        return false;
    }

    public final boolean r() {
        return this.E1 > 0;
    }

    public void s() {
        this.R1 = true;
    }

    public final void startActivityForResult(Intent intent, int i) {
        Q(intent, i, null);
    }

    public void t(int i, int i2, Intent intent) {
        if (j.I(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.e);
        if (this.J1 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.J1));
        }
        if (this.L1 != null) {
            sb.append(" tag=");
            sb.append(this.L1);
        }
        sb.append(")");
        return sb.toString();
    }

    public void u(Context context) {
        this.R1 = true;
        f fVar = this.G1;
        if ((fVar == null ? null : fVar.d) != null) {
            this.R1 = true;
        }
    }

    public void v(Bundle bundle) {
        Parcelable parcelable;
        this.R1 = true;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.H1.V(parcelable);
            o85 o85Var = this.H1;
            o85Var.G = false;
            o85Var.H = false;
            o85Var.N.f = false;
            o85Var.t(1);
        }
        o85 o85Var2 = this.H1;
        if (o85Var2.t >= 1) {
            return;
        }
        o85Var2.G = false;
        o85Var2.H = false;
        o85Var2.N.f = false;
        o85Var2.t(1);
    }

    public View w(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = this.g2;
        if (i != 0) {
            return layoutInflater.inflate(i, viewGroup, false);
        }
        return null;
    }

    public void x() {
        this.R1 = true;
    }

    public void y() {
        this.R1 = true;
    }

    public void z() {
        this.R1 = true;
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new b();
        public final Bundle a;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            Bundle bundle = parcel.readBundle();
            this.a = bundle;
            if (classLoader == null || bundle == null) {
                return;
            }
            bundle.setClassLoader(classLoader);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeBundle(this.a);
        }

        public SavedState(Bundle bundle) {
            this.a = bundle;
        }
    }

    public void D(Bundle bundle) {
    }

    public void G(View view, Bundle bundle) {
    }
}
