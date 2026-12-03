package defpackage;

import androidx.compose.runtime.j;
import androidx.compose.runtime.snapshots.SnapshotStateList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class edc implements ykb {
    public boolean A1;
    public final rib B1;
    public final /* synthetic */ fdc C1;
    public final mbb X;
    public boolean Y;
    public final y68 Z;
    public final xec a;
    public final y68 b;
    public final y68 c;
    public final y68 d;
    public nqa e;
    public lzb f;
    public final y68 g;
    public mu y1;
    public final y58 z1;

    public edc(fdc fdcVar, Object obj, mu muVar, xec xecVar) {
        this.C1 = fdcVar;
        this.a = xecVar;
        y68 y68VarF = j.f(obj);
        this.b = y68VarF;
        Object objInvoke = null;
        y68 y68VarF2 = j.f(uhd.g(0.0f, 0.0f, null, 7));
        this.c = y68VarF2;
        this.d = j.f(new lzb((f05) ((tbb) y68VarF2).getValue(), xecVar, obj, ((tbb) y68VarF).getValue(), muVar));
        this.g = j.f(Boolean.TRUE);
        this.X = j.b(-1.0f);
        this.Z = j.f(obj);
        this.y1 = muVar;
        this.z1 = j.d(c().b());
        Float f = (Float) vuc.a.get(xecVar);
        if (f != null) {
            float fFloatValue = f.floatValue();
            mu muVar2 = (mu) xecVar.a.invoke(obj);
            int iB = muVar2.b();
            for (int i = 0; i < iB; i++) {
                muVar2.e(i, fFloatValue);
            }
            objInvoke = this.a.b.invoke(muVar2);
        }
        this.B1 = uhd.g(0.0f, 0.0f, objInvoke, 3);
    }

    public final lzb c() {
        return (lzb) ((tbb) this.d).getValue();
    }

    public final void f(long j) {
        if (this.X.k() == -1.0f) {
            this.A1 = true;
            if (rg6.d(c().c, c().d)) {
                g(c().c);
            } else {
                g(c().f(j));
                this.y1 = c().d(j);
            }
        }
    }

    public final void g(Object obj) {
        ((tbb) this.Z).setValue(obj);
    }

    @Override // defpackage.ykb
    public final Object getValue() {
        return ((tbb) this.Z).getValue();
    }

    public final void h(Object obj, boolean z) {
        lzb lzbVar = this.f;
        Object obj2 = lzbVar != null ? lzbVar.c : null;
        tbb tbbVar = (tbb) this.b;
        boolean zD = rg6.d(obj2, tbbVar.getValue());
        y58 y58Var = this.z1;
        y68 y68Var = this.d;
        f05 f05Var = this.B1;
        if (zD) {
            ((tbb) y68Var).setValue(new lzb(f05Var, this.a, obj, obj, this.y1.c()));
            this.Y = true;
            ((qbb) y58Var).m(c().b());
            return;
        }
        y68 y68Var2 = this.c;
        if (!z || this.A1 || (((f05) ((tbb) y68Var2).getValue()) instanceof rib)) {
            f05Var = (f05) ((tbb) y68Var2).getValue();
        }
        fdc fdcVar = this.C1;
        long jE = fdcVar.e();
        y68 y68Var3 = fdcVar.h;
        ((tbb) y68Var).setValue(new lzb(jE <= 0 ? f05Var : new lkb(f05Var, fdcVar.e()), this.a, obj, tbbVar.getValue(), this.y1));
        ((qbb) y58Var).m(c().b());
        this.Y = false;
        ((tbb) y68Var3).setValue(Boolean.TRUE);
        if (fdcVar.g()) {
            SnapshotStateList snapshotStateList = fdcVar.i;
            int size = snapshotStateList.size();
            long jMax = 0;
            for (int i = 0; i < size; i++) {
                edc edcVar = (edc) snapshotStateList.get(i);
                jMax = Math.max(jMax, ((qbb) edcVar.z1).k());
                edcVar.f(0L);
            }
            ((tbb) y68Var3).setValue(Boolean.FALSE);
        }
    }

    public final void i(Object obj, Object obj2, f05 f05Var) {
        ((tbb) this.b).setValue(obj2);
        ((tbb) this.c).setValue(f05Var);
        if (rg6.d(c().d, obj) && rg6.d(c().c, obj2)) {
            return;
        }
        h(obj, false);
    }

    public final void j(Object obj, f05 f05Var) {
        if (this.Y) {
            lzb lzbVar = this.f;
            if (rg6.d(obj, lzbVar != null ? lzbVar.c : null)) {
                return;
            }
        }
        y68 y68Var = this.b;
        boolean zD = rg6.d(((tbb) y68Var).getValue(), obj);
        mbb mbbVar = this.X;
        if (zD && mbbVar.k() == -1.0f) {
            return;
        }
        ((tbb) y68Var).setValue(obj);
        ((tbb) this.c).setValue(f05Var);
        Object value = mbbVar.k() == -3.0f ? obj : ((tbb) this.Z).getValue();
        y68 y68Var2 = this.g;
        h(value, !((Boolean) ((tbb) y68Var2).getValue()).booleanValue());
        ((tbb) y68Var2).setValue(Boolean.valueOf(mbbVar.k() == -3.0f));
        if (mbbVar.k() >= 0.0f) {
            g(c().f((long) (mbbVar.k() * c().b())));
        } else if (mbbVar.k() == -3.0f) {
            g(obj);
        }
        this.Y = false;
        mbbVar.m(-1.0f);
    }

    public final String toString() {
        return "current value: " + ((tbb) this.Z).getValue() + ", target: " + ((tbb) this.b).getValue() + ", spec: " + ((f05) ((tbb) this.c).getValue());
    }
}
