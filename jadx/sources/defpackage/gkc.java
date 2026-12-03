package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import androidx.camera.camera2.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.core.internal.compat.quirk.AeFpsRangeQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gkc {
    public elc f;
    public final elc g;
    public HashSet h;
    public elc i;
    public wj0 j;
    public elc k;
    public Rect l;
    public af1 n;
    public af1 o;
    public txa p;
    public txa q;
    public boolean a = false;
    public final HashSet b = new HashSet();
    public final Object c = new Object();
    public final Object d = new Object();
    public int e = 2;
    public Matrix m = new Matrix();

    public gkc(elc elcVar) {
        new g8a(this);
        this.p = txa.a();
        this.q = txa.a();
        this.g = elcVar;
        this.i = elcVar;
    }

    public void A(Matrix matrix) {
        this.m = new Matrix(matrix);
    }

    public void B(Rect rect) {
        this.l = rect;
    }

    public final void C(af1 af1Var) {
        z();
        synchronized (this.c) {
            try {
                af1 af1Var2 = this.n;
                if (af1Var == af1Var2) {
                    this.b.remove(af1Var2);
                    this.n = null;
                }
                af1 af1Var3 = this.o;
                if (af1Var == af1Var3) {
                    this.b.remove(af1Var3);
                    this.o = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.d) {
        }
        this.j = null;
        this.l = null;
        this.i = this.g;
        this.f = null;
        this.k = null;
    }

    public final void D(List list) {
        if (list.isEmpty()) {
            return;
        }
        this.p = (txa) list.get(0);
        if (list.size() > 1) {
            this.q = (txa) list.get(1);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            for (vx3 vx3Var : ((txa) it.next()).b()) {
                if (vx3Var.j == null) {
                    vx3Var.j = getClass();
                }
            }
        }
    }

    public final void E(wj0 wj0Var, wj0 wj0Var2) {
        this.j = y(wj0Var, wj0Var2);
    }

    public final void a(pxa pxaVar, wj0 wj0Var) {
        Range range = wj0.h;
        if (!range.equals(wj0Var.e)) {
            ((h68) pxaVar.b.d).n(xi1.h, wj0Var.e);
            return;
        }
        synchronized (this.c) {
            try {
                af1 af1Var = this.n;
                af1Var.getClass();
                ArrayList arrayListC = af1Var.q().y().c(AeFpsRangeQuirk.class);
                boolean z = true;
                if (arrayListC.size() > 1) {
                    z = false;
                }
                frf.a("There should not have more than one AeFpsRangeQuirk.", z);
                if (!arrayListC.isEmpty()) {
                    Range range2 = (Range) ((AeFpsRangeLegacyQuirk) ((AeFpsRangeQuirk) arrayListC.get(0))).a.getValue();
                    if (range2 != null) {
                        range = range2;
                    }
                    ((h68) pxaVar.b.d).n(xi1.h, range);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(af1 af1Var, af1 af1Var2, elc elcVar, elc elcVar2) {
        synchronized (this.c) {
            this.n = af1Var;
            this.o = af1Var2;
            this.b.add(af1Var);
            if (af1Var2 != null) {
                this.b.add(af1Var2);
            }
        }
        this.f = elcVar;
        this.k = elcVar2;
        this.i = p(af1Var.q(), this.f, this.k);
        synchronized (this.d) {
        }
        s();
    }

    public final Size c() {
        wj0 wj0Var = this.j;
        if (wj0Var != null) {
            return wj0Var.a;
        }
        return null;
    }

    public final af1 d() {
        af1 af1Var;
        synchronized (this.c) {
            af1Var = this.n;
        }
        return af1Var;
    }

    public final kd1 e() {
        synchronized (this.c) {
            try {
                af1 af1Var = this.n;
                if (af1Var == null) {
                    return kd1.a;
                }
                return af1Var.g();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String f() {
        af1 af1VarD = d();
        frf.d(af1VarD, "No camera attached to use case: " + this);
        return af1VarD.q().g();
    }

    public abstract elc g(boolean z, hlc hlcVar);

    public final String h() {
        String str = (String) this.i.a(mzb.U, "<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(str);
        return str;
    }

    public final int i(af1 af1Var, boolean z) {
        int iV = af1Var.q().v(((a46) this.i).D(0));
        return (af1Var.o() || !z) ? iV : kcc.i(-iV);
    }

    public final af1 j() {
        af1 af1Var;
        synchronized (this.c) {
            af1Var = this.o;
        }
        return af1Var;
    }

    public Set k(ye1 ye1Var) {
        return null;
    }

    public Set l() {
        return Collections.EMPTY_SET;
    }

    public abstract dlc m(s63 s63Var);

    public boolean n() {
        return this instanceof l26;
    }

    public final boolean o(af1 af1Var) {
        int iIntValue = ((Integer) ((a46) this.i).a(a46.H, -1)).intValue();
        if (iIntValue == -1 || iIntValue == 0) {
            return false;
        }
        if (iIntValue == 1) {
            return true;
        }
        if (iIntValue == 2) {
            return af1Var.e();
        }
        oq3.h(oe9.j(iIntValue, "Unknown mirrorMode: "));
        return false;
    }

    public final elc p(ye1 ye1Var, elc elcVar, elc elcVar2) {
        h68 h68VarJ;
        if (elcVar2 != null) {
            h68VarJ = h68.k(elcVar2);
            h68VarJ.q(mzb.U);
        } else {
            h68VarJ = h68.j();
        }
        TreeMap treeMap = h68VarJ.a;
        ai0 ai0Var = a46.E;
        elc elcVar3 = this.g;
        if (elcVar3.h(ai0Var) || elcVar3.h(a46.I)) {
            ai0 ai0Var2 = a46.M;
            if (treeMap.containsKey(ai0Var2)) {
                h68VarJ.q(ai0Var2);
            }
        }
        ai0 ai0Var3 = a46.M;
        if (elcVar3.h(ai0Var3)) {
            ai0 ai0Var4 = a46.K;
            if (treeMap.containsKey(ai0Var4) && ((wt9) elcVar3.d(ai0Var3)).b != null) {
                h68VarJ.q(ai0Var4);
            }
        }
        Iterator it = elcVar3.b().iterator();
        while (it.hasNext()) {
            s63.p(h68VarJ, h68VarJ, elcVar3, (ai0) it.next());
        }
        if (elcVar != null) {
            for (ai0 ai0Var5 : elcVar.b()) {
                if (!ai0Var5.a.equals(mzb.U.a)) {
                    s63.p(h68VarJ, h68VarJ, elcVar, ai0Var5);
                }
            }
        }
        if (treeMap.containsKey(a46.I)) {
            ai0 ai0Var6 = a46.E;
            if (treeMap.containsKey(ai0Var6)) {
                h68VarJ.q(ai0Var6);
            }
        }
        ai0 ai0Var7 = a46.M;
        if (treeMap.containsKey(ai0Var7)) {
            ((wt9) h68VarJ.d(ai0Var7)).getClass();
        }
        s9f.g("UseCase", "applyFeaturesToConfig: mFeatureGroup = " + this.h + ", this = " + this);
        HashSet<lj5> hashSet = this.h;
        if (hashSet != null) {
            int i = qf4.c;
            Range range = wj0.h;
            krc krcVar = lrc.c;
            of4 of4Var = of4.d;
            for (lj5 lj5Var : hashSet) {
                if (lj5Var instanceof qf4) {
                    of4Var = ((qf4) lj5Var).a;
                } else if (lj5Var instanceof x75) {
                    x75 x75Var = (x75) lj5Var;
                    range = new Range(Integer.valueOf(x75Var.a), Integer.valueOf(x75Var.b));
                } else if (lj5Var instanceof lrc) {
                    krcVar = ((lrc) lj5Var).a;
                }
            }
            if ((this instanceof r89) || fjf.f(this)) {
                h68VarJ.n(w36.D, of4Var);
            }
            h68VarJ.n(elc.g0, range);
            int iOrdinal = krcVar.ordinal();
            if (iOrdinal == 0) {
                h68VarJ.n(elc.m0, 0);
                h68VarJ.n(elc.n0, 0);
            } else if (iOrdinal == 1) {
                h68VarJ.n(elc.m0, 1);
                h68VarJ.n(elc.n0, 1);
            } else if (iOrdinal == 2) {
                h68VarJ.n(elc.m0, 0);
                h68VarJ.n(elc.n0, 2);
            } else if (iOrdinal == 3) {
                h68VarJ.n(elc.m0, 2);
                h68VarJ.n(elc.n0, 0);
            }
        }
        return u(ye1Var, m(h68VarJ));
    }

    public final void q() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((fkc) it.next()).d(this);
        }
    }

    public final void r() {
        int iB = hh3.B(this.e);
        HashSet hashSet = this.b;
        if (iB == 0) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((fkc) it.next()).f(this);
            }
        } else {
            if (iB != 1) {
                return;
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                ((fkc) it2.next()).r(this);
            }
        }
    }

    public elc u(ye1 ye1Var, dlc dlcVar) {
        return dlcVar.g();
    }

    public void v() {
        this.a = true;
    }

    public void w() {
        this.a = false;
    }

    public wj0 x(s63 s63Var) {
        wj0 wj0Var = this.j;
        if (wj0Var == null) {
            g8a.r("Attempt to update the implementation options for a use case without attached stream specifications.");
            return null;
        }
        x23 x23VarB = wj0Var.b();
        x23VarB.f = s63Var;
        return x23VarB.e();
    }

    public abstract wj0 y(wj0 wj0Var, wj0 wj0Var2);

    public abstract void z();

    public void s() {
    }

    public void t() {
    }
}
