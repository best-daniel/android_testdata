package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.j;
import com.pickle.client.R;
import defpackage.a85;
import defpackage.b85;
import defpackage.cc;
import defpackage.ch0;
import defpackage.d85;
import defpackage.dc;
import defpackage.ei7;
import defpackage.eo0;
import defpackage.g85;
import defpackage.gj4;
import defpackage.h27;
import defpackage.hxa;
import defpackage.i48;
import defpackage.i6;
import defpackage.i85;
import defpackage.j85;
import defpackage.jhf;
import defpackage.k85;
import defpackage.ksb;
import defpackage.l85;
import defpackage.m85;
import defpackage.mb;
import defpackage.mo0;
import defpackage.ms2;
import defpackage.nd3;
import defpackage.ny7;
import defpackage.o85;
import defpackage.oe9;
import defpackage.omc;
import defpackage.oq3;
import defpackage.otc;
import defpackage.px3;
import defpackage.q85;
import defpackage.qi3;
import defpackage.qi8;
import defpackage.s16;
import defpackage.s9a;
import defpackage.sb;
import defpackage.sv3;
import defpackage.uhb;
import defpackage.w85;
import defpackage.x85;
import defpackage.yo9;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public cc B;
    public cc C;
    public cc D;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public ArrayList K;
    public ArrayList L;
    public ArrayList M;
    public q85 N;
    public boolean b;
    public ArrayList d;
    public ArrayList e;
    public qi8 g;
    public final i85 o;
    public final i85 p;
    public final i85 q;
    public final i85 r;
    public f u;
    public i48 v;
    public Fragment w;
    public Fragment x;
    public final ArrayList a = new ArrayList();
    public final hxa c = new hxa(22);
    public final g85 f = new g85(this);
    public final eo0 h = new eo0(this, 1);
    public final AtomicInteger i = new AtomicInteger();
    public final Map j = Collections.synchronizedMap(new HashMap());
    public final Map k = Collections.synchronizedMap(new HashMap());
    public final Map l = Collections.synchronizedMap(new HashMap());
    public final b85 m = new b85(this);
    public final CopyOnWriteArrayList n = new CopyOnWriteArrayList();
    public final j85 s = new j85(this);
    public int t = -1;
    public jhf y = null;
    public final k85 z = new k85(this);
    public final gj4 A = new gj4(27);
    public ArrayDeque E = new ArrayDeque();
    public final i6 O = new i6(this, 12);

    /* JADX WARN: Type inference failed for: r0v13, types: [i85] */
    /* JADX WARN: Type inference failed for: r0v14, types: [i85] */
    /* JADX WARN: Type inference failed for: r0v15, types: [i85] */
    /* JADX WARN: Type inference failed for: r0v16, types: [i85] */
    public j() {
        final int i = 0;
        this.o = new nd3(this) { // from class: i85
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // defpackage.nd3
            public final void accept(Object obj) {
                int i2 = i;
                j jVar = this.b;
                switch (i2) {
                    case 0:
                        if (jVar.K()) {
                            jVar.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (jVar.K() && num.intValue() == 80) {
                            jVar.l(false);
                            break;
                        }
                        break;
                    case 2:
                        y48 y48Var = (y48) obj;
                        if (jVar.K()) {
                            boolean z = y48Var.a;
                            jVar.m(false);
                        }
                        break;
                    default:
                        vz8 vz8Var = (vz8) obj;
                        if (jVar.K()) {
                            boolean z2 = vz8Var.a;
                            jVar.r(false);
                        }
                        break;
                }
            }
        };
        final int i2 = 1;
        this.p = new nd3(this) { // from class: i85
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // defpackage.nd3
            public final void accept(Object obj) {
                int i3 = i2;
                j jVar = this.b;
                switch (i3) {
                    case 0:
                        if (jVar.K()) {
                            jVar.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (jVar.K() && num.intValue() == 80) {
                            jVar.l(false);
                            break;
                        }
                        break;
                    case 2:
                        y48 y48Var = (y48) obj;
                        if (jVar.K()) {
                            boolean z = y48Var.a;
                            jVar.m(false);
                        }
                        break;
                    default:
                        vz8 vz8Var = (vz8) obj;
                        if (jVar.K()) {
                            boolean z2 = vz8Var.a;
                            jVar.r(false);
                        }
                        break;
                }
            }
        };
        final int i3 = 2;
        this.q = new nd3(this) { // from class: i85
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // defpackage.nd3
            public final void accept(Object obj) {
                int i4 = i3;
                j jVar = this.b;
                switch (i4) {
                    case 0:
                        if (jVar.K()) {
                            jVar.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (jVar.K() && num.intValue() == 80) {
                            jVar.l(false);
                            break;
                        }
                        break;
                    case 2:
                        y48 y48Var = (y48) obj;
                        if (jVar.K()) {
                            boolean z = y48Var.a;
                            jVar.m(false);
                        }
                        break;
                    default:
                        vz8 vz8Var = (vz8) obj;
                        if (jVar.K()) {
                            boolean z2 = vz8Var.a;
                            jVar.r(false);
                        }
                        break;
                }
            }
        };
        final int i4 = 3;
        this.r = new nd3(this) { // from class: i85
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // defpackage.nd3
            public final void accept(Object obj) {
                int i5 = i4;
                j jVar = this.b;
                switch (i5) {
                    case 0:
                        if (jVar.K()) {
                            jVar.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (jVar.K() && num.intValue() == 80) {
                            jVar.l(false);
                            break;
                        }
                        break;
                    case 2:
                        y48 y48Var = (y48) obj;
                        if (jVar.K()) {
                            boolean z = y48Var.a;
                            jVar.m(false);
                        }
                        break;
                    default:
                        vz8 vz8Var = (vz8) obj;
                        if (jVar.K()) {
                            boolean z2 = vz8Var.a;
                            jVar.r(false);
                        }
                        break;
                }
            }
        };
    }

    public static boolean I(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean J(Fragment fragment) {
        if (fragment.P1 && fragment.Q1) {
            return true;
        }
        ArrayList arrayListV = fragment.H1.c.v();
        int size = arrayListV.size();
        boolean zJ = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayListV.get(i);
            i++;
            Fragment fragment2 = (Fragment) obj;
            if (fragment2 != null) {
                zJ = J(fragment2);
            }
            if (zJ) {
                return true;
            }
        }
        return false;
    }

    public static boolean L(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        if (fragment.Q1) {
            return fragment.F1 == null || L(fragment.I1);
        }
        return false;
    }

    public static boolean M(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        j jVar = fragment.F1;
        return fragment == jVar.x && M(jVar.w);
    }

    public static void c0(Fragment fragment) {
        if (I(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.M1) {
            fragment.M1 = false;
            fragment.X1 = !fragment.X1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0232 A[PHI: r14
      0x0232: PHI (r14v19 int) = (r14v18 int), (r14v20 int) binds: [B:103:0x0222, B:108:0x022e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x0180  */
    /* JADX WARN: Code duplicated, block: B:65:0x0186  */
    public final void A(int i, int i2, ArrayList arrayList, ArrayList arrayList2) {
        ViewGroup viewGroup;
        boolean z;
        int i3;
        boolean z2;
        int i4;
        int i5;
        boolean z3;
        int i6;
        hxa hxaVar = this.c;
        boolean z4 = ((mo0) arrayList.get(i)).p;
        ArrayList arrayList3 = this.M;
        if (arrayList3 == null) {
            this.M = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.M.addAll(hxaVar.x());
        Fragment fragment = this.x;
        int i7 = i;
        boolean z5 = false;
        while (true) {
            int i8 = 1;
            if (i7 >= i2) {
                boolean z6 = z4;
                this.M.clear();
                if (!z6 && this.t >= 1) {
                    for (int i9 = i; i9 < i2; i9++) {
                        ArrayList arrayList4 = ((mo0) arrayList.get(i9)).a;
                        int size = arrayList4.size();
                        int i10 = 0;
                        while (i10 < size) {
                            Object obj = arrayList4.get(i10);
                            i10++;
                            Fragment fragment2 = ((x85) obj).b;
                            if (fragment2 != null && fragment2.F1 != null) {
                                hxaVar.E(f(fragment2));
                            }
                        }
                    }
                }
                for (int i11 = i; i11 < i2; i11++) {
                    mo0 mo0Var = (mo0) arrayList.get(i11);
                    if (((Boolean) arrayList2.get(i11)).booleanValue()) {
                        mo0Var.c(-1);
                        j jVar = mo0Var.q;
                        ArrayList arrayList5 = mo0Var.a;
                        boolean z7 = true;
                        for (int size2 = arrayList5.size() - 1; size2 >= 0; size2--) {
                            x85 x85Var = (x85) arrayList5.get(size2);
                            Fragment fragment3 = x85Var.b;
                            if (fragment3 != null) {
                                if (fragment3.W1 != null) {
                                    fragment3.f().a = z7;
                                }
                                int i12 = mo0Var.f;
                                int i13 = 8194;
                                int i14 = 4097;
                                if (i12 != 4097) {
                                    if (i12 != 8194) {
                                        i13 = 4100;
                                        i14 = 8197;
                                        if (i12 != 8197) {
                                            if (i12 == 4099) {
                                                i13 = 4099;
                                            } else if (i12 != 4100) {
                                                i13 = 0;
                                            } else {
                                                i13 = i14;
                                            }
                                        }
                                    } else {
                                        i13 = i14;
                                    }
                                }
                                if (fragment3.W1 != null || i13 != 0) {
                                    fragment3.f();
                                    fragment3.W1.f = i13;
                                }
                                fragment3.f();
                                fragment3.W1.getClass();
                            }
                            switch (x85Var.a) {
                                case 1:
                                    fragment3.N(x85Var.d, x85Var.e, x85Var.f, x85Var.g);
                                    z7 = true;
                                    jVar.Y(fragment3, true);
                                    jVar.T(fragment3);
                                    break;
                                case 2:
                                default:
                                    s16.j(x85Var.a, "Unknown cmd: ");
                                    return;
                                case 3:
                                    fragment3.N(x85Var.d, x85Var.e, x85Var.f, x85Var.g);
                                    jVar.a(fragment3);
                                    z7 = true;
                                    break;
                                case 4:
                                    fragment3.N(x85Var.d, x85Var.e, x85Var.f, x85Var.g);
                                    jVar.getClass();
                                    c0(fragment3);
                                    z7 = true;
                                    break;
                                case 5:
                                    fragment3.N(x85Var.d, x85Var.e, x85Var.f, x85Var.g);
                                    jVar.Y(fragment3, true);
                                    jVar.H(fragment3);
                                    z7 = true;
                                    break;
                                case 6:
                                    fragment3.N(x85Var.d, x85Var.e, x85Var.f, x85Var.g);
                                    jVar.c(fragment3);
                                    z7 = true;
                                    break;
                                case 7:
                                    fragment3.N(x85Var.d, x85Var.e, x85Var.f, x85Var.g);
                                    jVar.Y(fragment3, true);
                                    jVar.g(fragment3);
                                    z7 = true;
                                    break;
                                case 8:
                                    jVar.a0(null);
                                    z7 = true;
                                    break;
                                case 9:
                                    jVar.a0(fragment3);
                                    z7 = true;
                                    break;
                                case 10:
                                    jVar.Z(fragment3, x85Var.h);
                                    z7 = true;
                                    break;
                            }
                        }
                    } else {
                        mo0Var.c(1);
                        j jVar2 = mo0Var.q;
                        ArrayList arrayList6 = mo0Var.a;
                        int size3 = arrayList6.size();
                        for (int i15 = 0; i15 < size3; i15++) {
                            x85 x85Var2 = (x85) arrayList6.get(i15);
                            Fragment fragment4 = x85Var2.b;
                            if (fragment4 != null) {
                                if (fragment4.W1 != null) {
                                    fragment4.f().a = false;
                                }
                                int i16 = mo0Var.f;
                                if (fragment4.W1 != null || i16 != 0) {
                                    fragment4.f();
                                    fragment4.W1.f = i16;
                                }
                                fragment4.f();
                                fragment4.W1.getClass();
                            }
                            switch (x85Var2.a) {
                                case 1:
                                    fragment4.N(x85Var2.d, x85Var2.e, x85Var2.f, x85Var2.g);
                                    jVar2.Y(fragment4, false);
                                    jVar2.a(fragment4);
                                    break;
                                case 2:
                                default:
                                    s16.j(x85Var2.a, "Unknown cmd: ");
                                    return;
                                case 3:
                                    fragment4.N(x85Var2.d, x85Var2.e, x85Var2.f, x85Var2.g);
                                    jVar2.T(fragment4);
                                    break;
                                case 4:
                                    fragment4.N(x85Var2.d, x85Var2.e, x85Var2.f, x85Var2.g);
                                    jVar2.H(fragment4);
                                    break;
                                case 5:
                                    fragment4.N(x85Var2.d, x85Var2.e, x85Var2.f, x85Var2.g);
                                    jVar2.Y(fragment4, false);
                                    c0(fragment4);
                                    break;
                                case 6:
                                    fragment4.N(x85Var2.d, x85Var2.e, x85Var2.f, x85Var2.g);
                                    jVar2.g(fragment4);
                                    break;
                                case 7:
                                    fragment4.N(x85Var2.d, x85Var2.e, x85Var2.f, x85Var2.g);
                                    jVar2.Y(fragment4, false);
                                    jVar2.c(fragment4);
                                    break;
                                case 8:
                                    jVar2.a0(fragment4);
                                    break;
                                case 9:
                                    jVar2.a0(null);
                                    break;
                                case 10:
                                    jVar2.Z(fragment4, x85Var2.i);
                                    break;
                            }
                        }
                    }
                }
                boolean zBooleanValue = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
                for (int i17 = i; i17 < i2; i17++) {
                    mo0 mo0Var2 = (mo0) arrayList.get(i17);
                    if (zBooleanValue) {
                        for (int size4 = mo0Var2.a.size() - 1; size4 >= 0; size4--) {
                            Fragment fragment5 = ((x85) mo0Var2.a.get(size4)).b;
                            if (fragment5 != null) {
                                f(fragment5).k();
                            }
                        }
                    } else {
                        ArrayList arrayList7 = mo0Var2.a;
                        int size5 = arrayList7.size();
                        int i18 = 0;
                        while (i18 < size5) {
                            Object obj2 = arrayList7.get(i18);
                            i18++;
                            Fragment fragment6 = ((x85) obj2).b;
                            if (fragment6 != null) {
                                f(fragment6).k();
                            }
                        }
                    }
                }
                O(this.t, true);
                HashSet<sv3> hashSet = new HashSet();
                for (int i19 = i; i19 < i2; i19++) {
                    ArrayList arrayList8 = ((mo0) arrayList.get(i19)).a;
                    int size6 = arrayList8.size();
                    int i20 = 0;
                    while (i20 < size6) {
                        Object obj3 = arrayList8.get(i20);
                        i20++;
                        Fragment fragment7 = ((x85) obj3).b;
                        if (fragment7 != null && (viewGroup = fragment7.S1) != null) {
                            hashSet.add(sv3.f(viewGroup, G()));
                        }
                    }
                }
                for (sv3 sv3Var : hashSet) {
                    sv3Var.d = zBooleanValue;
                    synchronized (sv3Var.b) {
                        try {
                            sv3Var.g();
                            sv3Var.e = false;
                            for (int size7 = sv3Var.b.size() - 1; size7 >= 0; size7--) {
                                uhb uhbVar = (uhb) sv3Var.b.get(size7);
                                int iC = oe9.c(uhbVar.c.T1);
                                if (uhbVar.a == 2 && iC != 2) {
                                    a85 a85Var = uhbVar.c.W1;
                                    sv3Var.e = false;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    sv3Var.c();
                }
                for (int i21 = i; i21 < i2; i21++) {
                    mo0 mo0Var3 = (mo0) arrayList.get(i21);
                    if (((Boolean) arrayList2.get(i21)).booleanValue() && mo0Var3.s >= 0) {
                        mo0Var3.s = -1;
                    }
                    mo0Var3.getClass();
                }
                return;
            }
            mo0 mo0Var4 = (mo0) arrayList.get(i7);
            boolean zBooleanValue2 = ((Boolean) arrayList2.get(i7)).booleanValue();
            ArrayList arrayList9 = this.M;
            if (zBooleanValue2) {
                z = z4;
                i3 = i7;
                z2 = z5;
                int i22 = 1;
                ArrayList arrayList10 = mo0Var4.a;
                int size8 = arrayList10.size() - 1;
                while (size8 >= 0) {
                    x85 x85Var3 = (x85) arrayList10.get(size8);
                    int i23 = x85Var3.a;
                    if (i23 == i22) {
                        arrayList9.remove(x85Var3.b);
                    } else if (i23 != 3) {
                        switch (i23) {
                            case 6:
                                arrayList9.add(x85Var3.b);
                                break;
                            case 7:
                                arrayList9.remove(x85Var3.b);
                                break;
                            case 8:
                                fragment = null;
                                break;
                            case 9:
                                fragment = x85Var3.b;
                                break;
                            case 10:
                                x85Var3.i = x85Var3.h;
                                break;
                        }
                    } else {
                        arrayList9.add(x85Var3.b);
                    }
                    size8--;
                    i22 = 1;
                }
            } else {
                ArrayList arrayList11 = mo0Var4.a;
                int i24 = 0;
                while (i24 < arrayList11.size()) {
                    x85 x85Var4 = (x85) arrayList11.get(i24);
                    int i25 = x85Var4.a;
                    if (i25 != i8) {
                        if (i25 != 2) {
                            if (i25 == 3 || i25 == 6) {
                                z4 = z4;
                                arrayList9.remove(x85Var4.b);
                                Fragment fragment8 = x85Var4.b;
                                if (fragment8 == fragment) {
                                    arrayList11.add(i24, new x85(9, fragment8));
                                    i24++;
                                    i5 = i7;
                                    z3 = z5;
                                    i4 = 1;
                                    fragment = null;
                                }
                            } else if (i25 == 7) {
                                i4 = 1;
                            } else if (i25 != 8) {
                                z4 = z4;
                            } else {
                                z4 = z4;
                                arrayList11.add(i24, new x85(9, fragment, 0));
                                x85Var4.c = true;
                                i24++;
                                fragment = x85Var4.b;
                            }
                            i5 = i7;
                            z3 = z5;
                            i4 = 1;
                        } else {
                            z4 = z4;
                            Fragment fragment9 = x85Var4.b;
                            int i26 = fragment9.K1;
                            int size9 = arrayList9.size() - 1;
                            boolean z8 = false;
                            while (size9 >= 0) {
                                int i27 = i7;
                                Fragment fragment10 = (Fragment) arrayList9.get(size9);
                                boolean z9 = z5;
                                if (fragment10.K1 != i26) {
                                    i26 = i26;
                                } else if (fragment10 == fragment9) {
                                    i26 = i26;
                                    z8 = true;
                                } else {
                                    if (fragment10 == fragment) {
                                        i6 = 0;
                                        arrayList11.add(i24, new x85(9, fragment10, 0));
                                        i24++;
                                        fragment = null;
                                    } else {
                                        i6 = 0;
                                    }
                                    x85 x85Var5 = new x85(3, fragment10, i6);
                                    x85Var5.d = x85Var4.d;
                                    x85Var5.f = x85Var4.f;
                                    x85Var5.e = x85Var4.e;
                                    x85Var5.g = x85Var4.g;
                                    arrayList11.add(i24, x85Var5);
                                    arrayList9.remove(fragment10);
                                    i24++;
                                    fragment = fragment;
                                }
                                size9--;
                                i26 = i26;
                                z5 = z9;
                                i7 = i27;
                            }
                            i5 = i7;
                            z3 = z5;
                            i4 = 1;
                            if (z8) {
                                arrayList11.remove(i24);
                                i24--;
                            } else {
                                x85Var4.a = 1;
                                x85Var4.c = true;
                                arrayList9.add(fragment9);
                            }
                        }
                        i24 += i4;
                        i8 = i4;
                        z4 = z4;
                        z5 = z3;
                        i7 = i5;
                    } else {
                        i4 = i8;
                    }
                    i5 = i7;
                    z3 = z5;
                    arrayList9.add(x85Var4.b);
                    i24 += i4;
                    i8 = i4;
                    z4 = z4;
                    z5 = z3;
                    i7 = i5;
                }
                z = z4;
                i3 = i7;
                z2 = z5;
            }
            z5 = z2 || mo0Var4.g;
            i7 = i3 + 1;
            z4 = z;
        }
    }

    public final Fragment B(int i) {
        hxa hxaVar = this.c;
        ArrayList arrayList = (ArrayList) hxaVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) arrayList.get(size);
            if (fragment != null && fragment.J1 == i) {
                return fragment;
            }
        }
        for (k kVar : ((HashMap) hxaVar.c).values()) {
            if (kVar != null) {
                Fragment fragment2 = kVar.c;
                if (fragment2.J1 == i) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final Fragment C(String str) {
        hxa hxaVar = this.c;
        ArrayList arrayList = (ArrayList) hxaVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) arrayList.get(size);
            if (fragment != null && str.equals(fragment.L1)) {
                return fragment;
            }
        }
        for (k kVar : ((HashMap) hxaVar.c).values()) {
            if (kVar != null) {
                Fragment fragment2 = kVar.c;
                if (str.equals(fragment2.L1)) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final void D() {
        for (sv3 sv3Var : e()) {
            if (sv3Var.e) {
                if (I(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                sv3Var.e = false;
                sv3Var.c();
            }
        }
    }

    public final ViewGroup E(Fragment fragment) {
        ViewGroup viewGroup = fragment.S1;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.K1 <= 0 || !this.v.g()) {
            return null;
        }
        View viewF = this.v.f(fragment.K1);
        if (viewF instanceof ViewGroup) {
            return (ViewGroup) viewF;
        }
        return null;
    }

    public final h F() {
        jhf jhfVar = this.y;
        if (jhfVar != null) {
            return jhfVar;
        }
        Fragment fragment = this.w;
        return fragment != null ? fragment.F1.F() : this.z;
    }

    public final gj4 G() {
        Fragment fragment = this.w;
        return fragment != null ? fragment.F1.G() : this.A;
    }

    public final void H(Fragment fragment) {
        if (I(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.M1) {
            return;
        }
        fragment.M1 = true;
        fragment.X1 = true ^ fragment.X1;
        b0(fragment);
    }

    public final boolean K() {
        Fragment fragment = this.w;
        if (fragment == null) {
            return true;
        }
        return fragment.p() && this.w.k().K();
    }

    public final boolean N() {
        return this.G || this.H;
    }

    public final void O(int i, boolean z) {
        f fVar;
        if (this.u == null && i != -1) {
            oq3.j("No activity");
            return;
        }
        if (z || i != this.t) {
            this.t = i;
            hxa hxaVar = this.c;
            HashMap map = (HashMap) hxaVar.c;
            ArrayList arrayList = (ArrayList) hxaVar.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                k kVar = (k) map.get(((Fragment) obj).e);
                if (kVar != null) {
                    kVar.k();
                }
            }
            for (k kVar2 : map.values()) {
                if (kVar2 != null) {
                    kVar2.k();
                    Fragment fragment = kVar2.c;
                    if (fragment.z1 && !fragment.r()) {
                        hxaVar.F(kVar2);
                    }
                }
            }
            d0();
            if (this.F && (fVar = this.u) != null && this.t == 7) {
                fVar.X.invalidateMenu();
                this.F = false;
            }
        }
    }

    public final void P() {
        if (this.u == null) {
            return;
        }
        this.G = false;
        this.H = false;
        this.N.f = false;
        for (Fragment fragment : this.c.x()) {
            if (fragment != null) {
                fragment.H1.P();
            }
        }
    }

    public final boolean Q() {
        return R(-1, 0);
    }

    public final boolean R(int i, int i2) {
        y(false);
        x(true);
        Fragment fragment = this.x;
        if (fragment != null && i < 0 && fragment.h().Q()) {
            return true;
        }
        boolean zS = S(i, i2, this.K, this.L);
        if (zS) {
            this.b = true;
            try {
                U(this.K, this.L);
                d();
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        f0();
        u();
        ((HashMap) this.c.c).values().removeAll(Collections.singleton(null));
        return zS;
    }

    public final boolean S(int i, int i2, ArrayList arrayList, ArrayList arrayList2) {
        boolean z = (i2 & 1) != 0;
        ArrayList arrayList3 = this.d;
        int size = -1;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            if (i < 0) {
                size = z ? 0 : this.d.size() - 1;
            } else {
                int size2 = this.d.size() - 1;
                while (size2 >= 0) {
                    mo0 mo0Var = (mo0) this.d.get(size2);
                    if (i >= 0 && i == mo0Var.s) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    size = size2;
                } else if (z) {
                    size = size2;
                    while (size > 0) {
                        mo0 mo0Var2 = (mo0) this.d.get(size - 1);
                        if (i < 0 || i != mo0Var2.s) {
                            break;
                        }
                        size--;
                    }
                } else if (size2 != this.d.size() - 1) {
                    size = size2 + 1;
                }
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.d.size() - 1; size3 >= size; size3--) {
            arrayList.add((mo0) this.d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void T(Fragment fragment) {
        if (I(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.E1);
        }
        boolean zR = fragment.r();
        if (fragment.N1 && zR) {
            return;
        }
        hxa hxaVar = this.c;
        synchronized (((ArrayList) hxaVar.b)) {
            ((ArrayList) hxaVar.b).remove(fragment);
        }
        fragment.y1 = false;
        if (J(fragment)) {
            this.F = true;
        }
        fragment.z1 = true;
        b0(fragment);
    }

    public final void U(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            oq3.j("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((mo0) arrayList.get(i)).p) {
                if (i2 != i) {
                    A(i2, i, arrayList, arrayList2);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((mo0) arrayList.get(i2)).p) {
                        i2++;
                    }
                }
                A(i, i2, arrayList, arrayList2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            A(i2, size, arrayList, arrayList2);
        }
    }

    public final void V(Parcelable parcelable) {
        b85 b85Var;
        int i;
        boolean z;
        int i2;
        k kVar;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.u.e.getClassLoader());
                this.k.put(str.substring(7), bundle2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.u.e.getClassLoader());
                arrayList.add((FragmentState) bundle.getParcelable("state"));
            }
        }
        hxa hxaVar = this.c;
        HashMap map = (HashMap) hxaVar.d;
        HashMap map2 = (HashMap) hxaVar.c;
        map.clear();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            FragmentState fragmentState = (FragmentState) obj;
            map.put(fragmentState.b, fragmentState);
        }
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        map2.clear();
        ArrayList arrayList2 = fragmentManagerState.a;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (true) {
            b85Var = this.m;
            i = 2;
            if (i4 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i4);
            i4++;
            FragmentState fragmentState2 = (FragmentState) ((HashMap) hxaVar.d).remove((String) obj2);
            if (fragmentState2 != null) {
                Fragment fragment = (Fragment) this.N.a.get(fragmentState2.b);
                if (fragment != null) {
                    if (I(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragment);
                    }
                    kVar = new k(b85Var, hxaVar, fragment, fragmentState2);
                } else {
                    kVar = new k(this.m, this.c, this.u.e.getClassLoader(), F(), fragmentState2);
                }
                Fragment fragment2 = kVar.c;
                fragment2.F1 = this;
                if (I(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragment2.e + "): " + fragment2);
                }
                kVar.m(this.u.e.getClassLoader());
                hxaVar.E(kVar);
                kVar.e = this.t;
            }
        }
        q85 q85Var = this.N;
        q85Var.getClass();
        ArrayList arrayList3 = new ArrayList(q85Var.a.values());
        int size3 = arrayList3.size();
        int i5 = 0;
        while (true) {
            z = true;
            if (i5 >= size3) {
                break;
            }
            Object obj3 = arrayList3.get(i5);
            i5++;
            Fragment fragment3 = (Fragment) obj3;
            if (map2.get(fragment3.e) == null) {
                if (I(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment3 + " that was not found in the set of active Fragments " + fragmentManagerState.a);
                }
                this.N.c(fragment3);
                fragment3.F1 = this;
                k kVar2 = new k(b85Var, hxaVar, fragment3);
                kVar2.e = 1;
                kVar2.k();
                fragment3.z1 = true;
                kVar2.k();
            }
        }
        ArrayList arrayList4 = fragmentManagerState.b;
        ((ArrayList) hxaVar.b).clear();
        if (arrayList4 != null) {
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                String str3 = (String) obj4;
                Fragment fragmentS = hxaVar.s(str3);
                if (fragmentS == null) {
                    oq3.j(oe9.m("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (I(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + fragmentS);
                }
                hxaVar.d(fragmentS);
            }
        }
        if (fragmentManagerState.c != null) {
            this.d = new ArrayList(fragmentManagerState.c.length);
            int i7 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.c;
                if (i7 >= backStackRecordStateArr.length) {
                    break;
                }
                BackStackRecordState backStackRecordState = backStackRecordStateArr[i7];
                ArrayList arrayList5 = backStackRecordState.b;
                mo0 mo0Var = new mo0(this);
                int[] iArr = backStackRecordState.a;
                int i8 = 0;
                int i9 = 0;
                while (i8 < iArr.length) {
                    x85 x85Var = new x85();
                    int i10 = i8 + 1;
                    int i11 = i;
                    x85Var.a = iArr[i8];
                    if (I(i11)) {
                        Log.v("FragmentManager", "Instantiate " + mo0Var + " op #" + i9 + " base fragment #" + iArr[i10]);
                    }
                    x85Var.h = h27.values()[backStackRecordState.c[i9]];
                    x85Var.i = h27.values()[backStackRecordState.d[i9]];
                    int i12 = i8 + 2;
                    x85Var.c = iArr[i10] != 0 ? z : false;
                    int i13 = iArr[i12];
                    x85Var.d = i13;
                    int i14 = iArr[i8 + 3];
                    x85Var.e = i14;
                    int i15 = i8 + 5;
                    int i16 = iArr[i8 + 4];
                    x85Var.f = i16;
                    i8 += 6;
                    int[] iArr2 = iArr;
                    int i17 = iArr2[i15];
                    x85Var.g = i17;
                    mo0Var.b = i13;
                    mo0Var.c = i14;
                    mo0Var.d = i16;
                    mo0Var.e = i17;
                    mo0Var.b(x85Var);
                    i9++;
                    i = i11;
                    iArr = iArr2;
                    z = true;
                }
                int i18 = i;
                mo0Var.f = backStackRecordState.e;
                mo0Var.i = backStackRecordState.f;
                mo0Var.g = true;
                mo0Var.j = backStackRecordState.X;
                mo0Var.k = backStackRecordState.Y;
                mo0Var.l = backStackRecordState.Z;
                mo0Var.m = backStackRecordState.y1;
                mo0Var.n = backStackRecordState.z1;
                mo0Var.o = backStackRecordState.A1;
                mo0Var.p = backStackRecordState.B1;
                mo0Var.s = backStackRecordState.g;
                for (int i19 = 0; i19 < arrayList5.size(); i19++) {
                    String str4 = (String) arrayList5.get(i19);
                    if (str4 != null) {
                        ((x85) mo0Var.a.get(i19)).b = hxaVar.s(str4);
                    }
                }
                mo0Var.c(1);
                if (I(i18)) {
                    StringBuilder sbM = px3.m(i7, "restoreAllState: back stack #", " (index ");
                    sbM.append(mo0Var.s);
                    sbM.append("): ");
                    sbM.append(mo0Var);
                    Log.v("FragmentManager", sbM.toString());
                    PrintWriter printWriter = new PrintWriter(new ei7());
                    mo0Var.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(mo0Var);
                i7++;
                i = i18;
                z = true;
            }
            i2 = 0;
        } else {
            i2 = 0;
            this.d = null;
        }
        this.i.set(fragmentManagerState.d);
        String str5 = fragmentManagerState.e;
        if (str5 != null) {
            Fragment fragmentS2 = hxaVar.s(str5);
            this.x = fragmentS2;
            q(fragmentS2);
        }
        ArrayList arrayList6 = fragmentManagerState.f;
        if (arrayList6 != null) {
            while (i2 < arrayList6.size()) {
                this.j.put((String) arrayList6.get(i2), (BackStackState) fragmentManagerState.g.get(i2));
                i2++;
            }
        }
        this.E = new ArrayDeque(fragmentManagerState.X);
    }

    public final Bundle W() {
        int i;
        ArrayList arrayList;
        BackStackRecordState[] backStackRecordStateArr;
        int size;
        Bundle bundle = new Bundle();
        D();
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((sv3) it.next()).e();
        }
        y(true);
        this.G = true;
        this.N.f = true;
        hxa hxaVar = this.c;
        hxaVar.getClass();
        HashMap map = (HashMap) hxaVar.c;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (k kVar : map.values()) {
            if (kVar != null) {
                Fragment fragment = kVar.c;
                FragmentState fragmentState = new FragmentState(fragment);
                if (fragment.a <= -1 || fragmentState.A1 != null) {
                    fragmentState.A1 = fragment.b;
                } else {
                    Bundle bundleO = kVar.o();
                    fragmentState.A1 = bundleO;
                    if (fragment.X != null) {
                        if (bundleO == null) {
                            bundleO = new Bundle();
                            fragmentState.A1 = bundleO;
                        }
                        bundleO.putString("android:target_state", fragment.X);
                        int i2 = fragment.Y;
                        if (i2 != 0) {
                            fragmentState.A1.putInt("android:target_req_state", i2);
                        }
                    }
                }
                arrayList2.add(fragment.e);
                if (I(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragment + ": " + fragment.b);
                }
            }
        }
        hxa hxaVar2 = this.c;
        hxaVar2.getClass();
        ArrayList arrayList3 = new ArrayList(((HashMap) hxaVar2.d).values());
        if (!arrayList3.isEmpty()) {
            hxa hxaVar3 = this.c;
            synchronized (((ArrayList) hxaVar3.b)) {
                try {
                    i = 0;
                    if (((ArrayList) hxaVar3.b).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) hxaVar3.b).size());
                        ArrayList arrayList4 = (ArrayList) hxaVar3.b;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj = arrayList4.get(i3);
                            i3++;
                            Fragment fragment2 = (Fragment) obj;
                            arrayList.add(fragment2.e);
                            if (I(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment2.e + "): " + fragment2);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ArrayList arrayList5 = this.d;
            if (arrayList5 == null || (size = arrayList5.size()) <= 0) {
                backStackRecordStateArr = null;
            } else {
                backStackRecordStateArr = new BackStackRecordState[size];
                for (int i4 = 0; i4 < size; i4++) {
                    backStackRecordStateArr[i4] = new BackStackRecordState((mo0) this.d.get(i4));
                    if (I(2)) {
                        StringBuilder sbM = px3.m(i4, "saveAllState: adding back stack #", ": ");
                        sbM.append(this.d.get(i4));
                        Log.v("FragmentManager", sbM.toString());
                    }
                }
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.e = null;
            ArrayList arrayList6 = new ArrayList();
            fragmentManagerState.f = arrayList6;
            ArrayList arrayList7 = new ArrayList();
            fragmentManagerState.g = arrayList7;
            fragmentManagerState.a = arrayList2;
            fragmentManagerState.b = arrayList;
            fragmentManagerState.c = backStackRecordStateArr;
            fragmentManagerState.d = this.i.get();
            Fragment fragment3 = this.x;
            if (fragment3 != null) {
                fragmentManagerState.e = fragment3.e;
            }
            arrayList6.addAll(this.j.keySet());
            arrayList7.addAll(this.j.values());
            fragmentManagerState.X = new ArrayList(this.E);
            bundle.putParcelable("state", fragmentManagerState);
            for (String str : this.k.keySet()) {
                bundle.putBundle(ch0.i("result_", str), (Bundle) this.k.get(str));
            }
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj2 = arrayList3.get(i);
                i++;
                FragmentState fragmentState2 = (FragmentState) obj2;
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("state", fragmentState2);
                bundle.putBundle("fragment_" + fragmentState2.b, bundle2);
            }
        } else if (I(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public final void X() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.u.f.removeCallbacks(this.O);
                    this.u.f.post(this.O);
                    f0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Y(Fragment fragment, boolean z) {
        ViewGroup viewGroupE = E(fragment);
        if (viewGroupE == null || !(viewGroupE instanceof d85)) {
            return;
        }
        ((d85) viewGroupE).setDrawDisappearingViewsLast(!z);
    }

    public final void Z(Fragment fragment, h27 h27Var) {
        if (fragment == this.c.s(fragment.e) && (fragment.G1 == null || fragment.F1 == this)) {
            fragment.a2 = h27Var;
        } else {
            omc.j("Fragment ", fragment, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final k a(Fragment fragment) {
        String str = fragment.Z1;
        if (str != null) {
            w85.c(fragment, str);
        }
        if (I(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        k kVarF = f(fragment);
        fragment.F1 = this;
        hxa hxaVar = this.c;
        hxaVar.E(kVarF);
        if (!fragment.N1) {
            hxaVar.d(fragment);
            fragment.z1 = false;
            if (fragment.T1 == null) {
                fragment.X1 = false;
            }
            if (J(fragment)) {
                this.F = true;
            }
        }
        return kVarF;
    }

    public final void a0(Fragment fragment) {
        if (fragment != null) {
            if (fragment != this.c.s(fragment.e) || (fragment.G1 != null && fragment.F1 != this)) {
                omc.j("Fragment ", fragment, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        Fragment fragment2 = this.x;
        this.x = fragment;
        q(fragment2);
        q(this.x);
    }

    public final void b(f fVar, i48 i48Var, Fragment fragment) {
        q85 q85Var;
        if (this.u != null) {
            oq3.j("Already attached");
            return;
        }
        this.u = fVar;
        this.v = i48Var;
        this.w = fragment;
        CopyOnWriteArrayList copyOnWriteArrayList = this.n;
        if (fragment != null) {
            copyOnWriteArrayList.add(new l85(fragment));
        } else if (fVar != null) {
            copyOnWriteArrayList.add(fVar);
        }
        if (this.w != null) {
            f0();
        }
        if (fVar != null) {
            qi8 onBackPressedDispatcher = fVar.X.getOnBackPressedDispatcher();
            this.g = onBackPressedDispatcher;
            onBackPressedDispatcher.a(fragment != null ? fragment : fVar, this.h);
        }
        int i = 0;
        if (fragment != null) {
            q85 q85Var2 = fragment.F1.N;
            HashMap map = q85Var2.b;
            q85Var = (q85) map.get(fragment.e);
            if (q85Var == null) {
                q85Var = new q85(q85Var2.d);
                map.put(fragment.e, q85Var);
            }
            this.N = q85Var;
        } else if (fVar != null) {
            otc viewModelStore = fVar.X.getViewModelStore();
            viewModelStore.getClass();
            qi3 qi3Var = qi3.b;
            qi3Var.getClass();
            ny7 ny7Var = new ny7(viewModelStore, q85.g, qi3Var);
            ms2 ms2VarA = yo9.a(q85.class);
            String strF = ms2VarA.f();
            if (strF == null) {
                oq3.n("Local and anonymous classes can not be ViewModels");
                return;
            } else {
                q85Var = (q85) ny7Var.x(ms2VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strF));
                this.N = q85Var;
            }
        } else {
            q85Var = new q85(false);
            this.N = q85Var;
        }
        q85Var.f = N();
        this.c.e = this.N;
        f fVar2 = this.u;
        int i2 = 3;
        if (fVar2 != null && fragment == null) {
            s9a savedStateRegistry = fVar2.X.getSavedStateRegistry();
            savedStateRegistry.c("android:support:fragments", new mb((o85) this, i2));
            Bundle bundleA = savedStateRegistry.a("android:support:fragments");
            if (bundleA != null) {
                V(bundleA);
            }
        }
        f fVar3 = this.u;
        if (fVar3 != null) {
            dc activityResultRegistry = fVar3.X.getActivityResultRegistry();
            String strConcat = "FragmentManager:".concat(fragment != null ? ch0.l(new StringBuilder(), fragment.e, ":") : "");
            o85 o85Var = (o85) this;
            this.B = activityResultRegistry.c(strConcat.concat("StartActivityForResult"), new sb(4), new i(o85Var, 1));
            this.C = activityResultRegistry.c(strConcat.concat("StartIntentSenderForResult"), new sb(7), new i(o85Var, 2));
            this.D = activityResultRegistry.c(strConcat.concat("RequestPermissions"), new sb(i2), new i(o85Var, i));
        }
        f fVar4 = this.u;
        if (fVar4 != null) {
            fVar4.addOnConfigurationChangedListener(this.o);
        }
        f fVar5 = this.u;
        if (fVar5 != null) {
            fVar5.X.addOnTrimMemoryListener(this.p);
        }
        f fVar6 = this.u;
        if (fVar6 != null) {
            fVar6.X.addOnMultiWindowModeChangedListener(this.q);
        }
        f fVar7 = this.u;
        if (fVar7 != null) {
            fVar7.X.addOnPictureInPictureModeChangedListener(this.r);
        }
        f fVar8 = this.u;
        if (fVar8 == null || fragment != null) {
            return;
        }
        fVar8.X.addMenuProvider(this.s);
    }

    public final void b0(Fragment fragment) {
        ViewGroup viewGroupE = E(fragment);
        if (viewGroupE != null) {
            a85 a85Var = fragment.W1;
            if ((a85Var == null ? 0 : a85Var.e) + (a85Var == null ? 0 : a85Var.d) + (a85Var == null ? 0 : a85Var.c) + (a85Var == null ? 0 : a85Var.b) > 0) {
                if (viewGroupE.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupE.setTag(R.id.visible_removing_fragment_view_tag, fragment);
                }
                Fragment fragment2 = (Fragment) viewGroupE.getTag(R.id.visible_removing_fragment_view_tag);
                a85 a85Var2 = fragment.W1;
                boolean z = a85Var2 != null ? a85Var2.a : false;
                if (fragment2.W1 == null) {
                    return;
                }
                fragment2.f().a = z;
            }
        }
    }

    public final void c(Fragment fragment) {
        if (I(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.N1) {
            fragment.N1 = false;
            if (fragment.y1) {
                return;
            }
            this.c.d(fragment);
            if (I(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (J(fragment)) {
                this.F = true;
            }
        }
    }

    public final void d() {
        this.b = false;
        this.L.clear();
        this.K.clear();
    }

    public final void d0() {
        ArrayList arrayListU = this.c.u();
        int size = arrayListU.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListU.get(i);
            i++;
            k kVar = (k) obj;
            Fragment fragment = kVar.c;
            if (fragment.U1) {
                if (this.b) {
                    this.J = true;
                } else {
                    fragment.U1 = false;
                    kVar.k();
                }
            }
        }
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        ArrayList arrayListU = this.c.u();
        int size = arrayListU.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListU.get(i);
            i++;
            ViewGroup viewGroup = ((k) obj).c.S1;
            if (viewGroup != null) {
                hashSet.add(sv3.f(viewGroup, G()));
            }
        }
        return hashSet;
    }

    public final void e0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new ei7());
        f fVar = this.u;
        if (fVar == null) {
            try {
                v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            fVar.X.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    public final k f(Fragment fragment) {
        String str = fragment.e;
        hxa hxaVar = this.c;
        k kVar = (k) ((HashMap) hxaVar.c).get(str);
        if (kVar != null) {
            return kVar;
        }
        k kVar2 = new k(this.m, hxaVar, fragment);
        kVar2.m(this.u.e.getClassLoader());
        kVar2.e = this.t;
        return kVar2;
    }

    public final void f0() {
        synchronized (this.a) {
            try {
                if (!this.a.isEmpty()) {
                    this.h.f(true);
                    return;
                }
                eo0 eo0Var = this.h;
                ArrayList arrayList = this.d;
                eo0Var.f((arrayList != null ? arrayList.size() : 0) > 0 && M(this.w));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(Fragment fragment) {
        if (I(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.N1) {
            return;
        }
        fragment.N1 = true;
        if (fragment.y1) {
            if (I(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            hxa hxaVar = this.c;
            synchronized (((ArrayList) hxaVar.b)) {
                ((ArrayList) hxaVar.b).remove(fragment);
            }
            fragment.y1 = false;
            if (J(fragment)) {
                this.F = true;
            }
            b0(fragment);
        }
    }

    public final void h(boolean z) {
        if (z && this.u != null) {
            e0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.c.x()) {
            if (fragment != null) {
                fragment.R1 = true;
                if (z) {
                    fragment.H1.h(true);
                }
            }
        }
    }

    public final boolean i() {
        if (this.t >= 1) {
            for (Fragment fragment : this.c.x()) {
                if (fragment != null) {
                    if (!fragment.M1 ? fragment.H1.i() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean j() {
        if (this.t < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.c.x()) {
            if (fragment != null && L(fragment)) {
                if (fragment.M1 ? false : (fragment.P1 && fragment.Q1) | fragment.H1.j()) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(fragment);
                    z = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                Fragment fragment2 = (Fragment) this.e.get(i);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    public final void k() {
        boolean zIsChangingConfigurations = true;
        this.I = true;
        y(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((sv3) it.next()).e();
        }
        f fVar = this.u;
        hxa hxaVar = this.c;
        if (fVar != null) {
            zIsChangingConfigurations = ((q85) hxaVar.e).e;
        } else {
            Context context = fVar.e;
            if (context instanceof Activity) {
                zIsChangingConfigurations = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it2 = this.j.values().iterator();
            while (it2.hasNext()) {
                ArrayList arrayList = ((BackStackState) it2.next()).a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    String str = (String) obj;
                    q85 q85Var = (q85) hxaVar.e;
                    q85Var.getClass();
                    if (I(3)) {
                        Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
                    }
                    q85Var.b(str);
                }
            }
        }
        t(-1);
        f fVar2 = this.u;
        if (fVar2 != null) {
            fVar2.X.removeOnTrimMemoryListener(this.p);
        }
        f fVar3 = this.u;
        if (fVar3 != null) {
            fVar3.removeOnConfigurationChangedListener(this.o);
        }
        f fVar4 = this.u;
        if (fVar4 != null) {
            fVar4.X.removeOnMultiWindowModeChangedListener(this.q);
        }
        f fVar5 = this.u;
        if (fVar5 != null) {
            fVar5.X.removeOnPictureInPictureModeChangedListener(this.r);
        }
        f fVar6 = this.u;
        if (fVar6 != null && this.w == null) {
            fVar6.X.removeMenuProvider(this.s);
        }
        this.u = null;
        this.v = null;
        this.w = null;
        if (this.g != null) {
            this.h.e();
            this.g = null;
        }
        cc ccVar = this.B;
        if (ccVar != null) {
            ccVar.b();
            this.C.b();
            this.D.b();
        }
    }

    public final void l(boolean z) {
        if (z && this.u != null) {
            e0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (Fragment fragment : this.c.x()) {
            if (fragment != null) {
                fragment.R1 = true;
                if (z) {
                    fragment.H1.l(true);
                }
            }
        }
    }

    public final void m(boolean z) {
        if (z && this.u != null) {
            e0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.c.x()) {
            if (fragment != null && z) {
                fragment.H1.m(true);
            }
        }
    }

    public final void n() {
        ArrayList arrayListV = this.c.v();
        int size = arrayListV.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListV.get(i);
            i++;
            Fragment fragment = (Fragment) obj;
            if (fragment != null) {
                fragment.q();
                fragment.H1.n();
            }
        }
    }

    public final boolean o() {
        if (this.t >= 1) {
            for (Fragment fragment : this.c.x()) {
                if (fragment != null) {
                    if (!fragment.M1 ? fragment.H1.o() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void p() {
        if (this.t < 1) {
            return;
        }
        for (Fragment fragment : this.c.x()) {
            if (fragment != null && !fragment.M1) {
                fragment.H1.p();
            }
        }
    }

    public final void q(Fragment fragment) {
        if (fragment != null) {
            if (fragment != this.c.s(fragment.e)) {
                return;
            }
            fragment.F1.getClass();
            boolean zM = M(fragment);
            Boolean bool = fragment.Z;
            if (bool == null || bool.booleanValue() != zM) {
                fragment.Z = Boolean.valueOf(zM);
                o85 o85Var = fragment.H1;
                o85Var.f0();
                o85Var.q(o85Var.x);
            }
        }
    }

    public final void r(boolean z) {
        if (z && this.u != null) {
            e0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.c.x()) {
            if (fragment != null && z) {
                fragment.H1.r(true);
            }
        }
    }

    public final boolean s() {
        if (this.t < 1) {
            return false;
        }
        boolean z = false;
        for (Fragment fragment : this.c.x()) {
            if (fragment != null && L(fragment)) {
                if (fragment.M1 ? false : fragment.H1.s() | (fragment.P1 && fragment.Q1)) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final void t(int i) {
        try {
            this.b = true;
            for (k kVar : ((HashMap) this.c.c).values()) {
                if (kVar != null) {
                    kVar.e = i;
                }
            }
            O(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((sv3) it.next()).e();
            }
            this.b = false;
            y(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.w;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.w)));
            sb.append("}");
        } else {
            f fVar = this.u;
            if (fVar != null) {
                sb.append(fVar.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.u)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u() {
        if (this.J) {
            this.J = false;
            d0();
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String strP = ksb.p(str, "    ");
        hxa hxaVar = this.c;
        ArrayList arrayList = (ArrayList) hxaVar.b;
        String strP2 = ksb.p(str, "    ");
        HashMap map = (HashMap) hxaVar.c;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (k kVar : map.values()) {
                printWriter.print(str);
                if (kVar != null) {
                    Fragment fragment = kVar.c;
                    printWriter.println(fragment);
                    fragment.e(strP2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size3; i++) {
                Fragment fragment2 = (Fragment) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                Fragment fragment3 = (Fragment) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
            }
        }
        ArrayList arrayList3 = this.d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                mo0 mo0Var = (mo0) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(mo0Var.toString());
                mo0Var.g(strP, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.a) {
            try {
                int size4 = this.a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (m85) this.a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.u);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.v);
        if (this.w != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.w);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.t);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.G);
        printWriter.print(" mStopped=");
        printWriter.print(this.H);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.I);
        if (this.F) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.F);
        }
    }

    public final void w(m85 m85Var, boolean z) {
        if (!z) {
            if (this.u == null) {
                if (this.I) {
                    oq3.j("FragmentManager has been destroyed");
                    return;
                } else {
                    oq3.j("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (N()) {
                oq3.j("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.a) {
            try {
                if (this.u == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(m85Var);
                    X();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x(boolean z) {
        if (this.b) {
            oq3.j("FragmentManager is already executing transactions");
            return;
        }
        if (this.u == null) {
            if (this.I) {
                oq3.j("FragmentManager has been destroyed");
                return;
            } else {
                oq3.j("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.u.f.getLooper()) {
            oq3.j("Must be called from main thread of fragment host");
            return;
        }
        if (!z && N()) {
            oq3.j("Can not perform this action after onSaveInstanceState");
        } else if (this.K == null) {
            this.K = new ArrayList();
            this.L = new ArrayList();
        }
    }

    public final boolean y(boolean z) {
        boolean zA;
        ArrayList arrayList;
        x(z);
        boolean z2 = false;
        while (true) {
            ArrayList arrayList2 = this.K;
            ArrayList arrayList3 = this.L;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.a.size();
                        int i = 0;
                        zA = false;
                        while (true) {
                            arrayList = this.a;
                            if (i >= size) {
                                break;
                            }
                            zA |= ((m85) arrayList.get(i)).a(arrayList2, arrayList3);
                            i++;
                            throw th;
                        }
                        arrayList.clear();
                        this.u.f.removeCallbacks(this.O);
                    } catch (Throwable th) {
                        this.a.clear();
                        this.u.f.removeCallbacks(this.O);
                        throw th;
                    }
                }
            }
            if (!zA) {
                f0();
                u();
                ((HashMap) this.c.c).values().removeAll(Collections.singleton(null));
                return z2;
            }
            z2 = true;
            this.b = true;
            try {
                U(this.K, this.L);
                d();
            } catch (Throwable th2) {
                d();
                throw th2;
            }
        }
    }

    public final void z(mo0 mo0Var, boolean z) {
        if (z && (this.u == null || this.I)) {
            return;
        }
        x(z);
        mo0Var.a(this.K, this.L);
        this.b = true;
        try {
            U(this.K, this.L);
            d();
            f0();
            u();
            ((HashMap) this.c.c).values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            d();
            throw th;
        }
    }
}
