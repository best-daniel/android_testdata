package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fdc {
    public final aq0 a;
    public final fdc b;
    public final String c;
    public final y68 d;
    public final y68 e;
    public final y58 f = j.d(0);
    public final y58 g = j.d(Long.MIN_VALUE);
    public final y68 h;
    public final SnapshotStateList i;
    public final SnapshotStateList j;
    public final y68 k;
    public final c34 l;

    public fdc(aq0 aq0Var, fdc fdcVar, String str) {
        this.a = aq0Var;
        this.b = fdcVar;
        this.c = str;
        this.d = j.f(aq0Var.u());
        this.e = j.f(new ddc(aq0Var.u(), aq0Var.u()));
        Boolean bool = Boolean.FALSE;
        this.h = j.f(bool);
        this.i = new SnapshotStateList();
        this.j = new SnapshotStateList();
        this.k = j.f(bool);
        this.l = vbb.b(new zcc(this, 1));
        aq0Var.a0(this);
    }

    public final void a(Object obj, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1493585151);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(obj) : qc5Var.i(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.g(this) ? 32 : 16;
        }
        int i3 = 0;
        if (!qc5Var.V(i2 & 1, (i2 & 19) != 18)) {
            qc5Var.Y();
        } else if (g()) {
            qc5Var.e0(467722849);
            qc5Var.q(false);
        } else {
            qc5Var.e0(466062241);
            p(obj);
            int i4 = i2 & 112;
            boolean z = i4 == 32;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (z || objS == j48Var) {
                objS = vbb.b(new zcc(this, i3));
                qc5Var.o0(objS);
            }
            if (((Boolean) ((ykb) objS).getValue()).booleanValue()) {
                qc5Var.e0(466470356);
                Object objS2 = qc5Var.S();
                if (objS2 == j48Var) {
                    objS2 = xze.n(qc5Var);
                    qc5Var.o0(objS2);
                }
                xh3 xh3Var = (xh3) objS2;
                boolean zI = qc5Var.i(xh3Var) | (i4 == 32);
                Object objS3 = qc5Var.S();
                if (zI || objS3 == j48Var) {
                    objS3 = new h4c(6, xh3Var, this);
                    qc5Var.o0(objS3);
                }
                xze.b(xh3Var, this, (Function1) objS3, qc5Var);
                qc5Var.q(false);
            } else {
                qc5Var.e0(467712929);
                qc5Var.q(false);
            }
            qc5Var.q(false);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new sd9(this, obj, i, 12);
        }
    }

    public final long b() {
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            jMax = Math.max(jMax, ((qbb) ((edc) snapshotStateList.get(i)).z1).k());
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            jMax = Math.max(jMax, ((fdc) snapshotStateList2.get(i2)).b());
        }
        return jMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            edc edcVar = (edc) snapshotStateList.get(i);
            edcVar.f = null;
            edcVar.e = null;
            edcVar.Y = false;
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((fdc) snapshotStateList2.get(i2)).c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d() {
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            if (((edc) snapshotStateList.get(i)).e != null) {
                return true;
            }
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((fdc) snapshotStateList2.get(i2)).d()) {
                return true;
            }
        }
        return false;
    }

    public final long e() {
        fdc fdcVar = this.b;
        return fdcVar != null ? fdcVar.e() : ((qbb) this.f).k();
    }

    public final cdc f() {
        return (cdc) ((tbb) this.e).getValue();
    }

    public final boolean g() {
        return ((Boolean) ((tbb) this.k).getValue()).booleanValue();
    }

    public final void h(long j, boolean z) {
        y58 y58Var = this.g;
        long jK = ((qbb) y58Var).k();
        aq0 aq0Var = this.a;
        if (jK == Long.MIN_VALUE) {
            ((qbb) y58Var).m(j);
            ((tbb) ((y68) aq0Var.a)).setValue(Boolean.TRUE);
        } else if (!((Boolean) ((tbb) ((y68) aq0Var.a)).getValue()).booleanValue()) {
            ((tbb) ((y68) aq0Var.a)).setValue(Boolean.TRUE);
        }
        ((tbb) this.h).setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            edc edcVar = (edc) snapshotStateList.get(i);
            y68 y68Var = edcVar.g;
            y68 y68Var2 = edcVar.g;
            if (!((Boolean) ((tbb) y68Var).getValue()).booleanValue()) {
                long jB = z ? edcVar.c().b() : j;
                edcVar.g(edcVar.c().f(jB));
                edcVar.y1 = edcVar.c().d(jB);
                if (edcVar.c().e(jB)) {
                    ((tbb) y68Var2).setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) ((tbb) y68Var2).getValue()).booleanValue()) {
                z2 = false;
            }
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            fdc fdcVar = (fdc) snapshotStateList2.get(i2);
            y68 y68Var3 = fdcVar.d;
            aq0 aq0Var2 = fdcVar.a;
            if (!rg6.d(((tbb) y68Var3).getValue(), aq0Var2.u())) {
                fdcVar.h(j, z);
            }
            if (!rg6.d(((tbb) fdcVar.d).getValue(), aq0Var2.u())) {
                z2 = false;
            }
        }
        if (z2) {
            i();
        }
    }

    public final void i() {
        ((qbb) this.g).m(Long.MIN_VALUE);
        aq0 aq0Var = this.a;
        if (aq0Var instanceof c78) {
            ((c78) aq0Var).Y(((tbb) this.d).getValue());
        }
        n(0L);
        ((tbb) ((y68) aq0Var.a)).setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList = this.j;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            ((fdc) snapshotStateList.get(i)).i();
        }
    }

    public final void j(float f) {
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            edc edcVar = (edc) snapshotStateList.get(i);
            edcVar.getClass();
            if (f == -4.0f || f == -5.0f) {
                lzb lzbVar = edcVar.f;
                if (lzbVar != null) {
                    edcVar.c().h(lzbVar.c);
                    edcVar.e = null;
                    edcVar.f = null;
                }
                Object obj = f == -4.0f ? edcVar.c().d : edcVar.c().c;
                edcVar.c().h(obj);
                edcVar.c().i(obj);
                edcVar.g(obj);
                ((qbb) edcVar.z1).m(edcVar.c().b());
            } else {
                edcVar.X.m(f);
            }
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((fdc) snapshotStateList2.get(i2)).j(f);
        }
    }

    public final void k(Object obj, Object obj2) {
        ((qbb) this.g).m(Long.MIN_VALUE);
        aq0 aq0Var = this.a;
        ((tbb) ((y68) aq0Var.a)).setValue(Boolean.FALSE);
        boolean zG = g();
        y68 y68Var = this.d;
        if (!zG || !rg6.d(aq0Var.u(), obj) || !rg6.d(((tbb) y68Var).getValue(), obj2)) {
            if (!rg6.d(aq0Var.u(), obj) && (aq0Var instanceof c78)) {
                ((c78) aq0Var).Y(obj);
            }
            ((tbb) y68Var).setValue(obj2);
            ((tbb) this.k).setValue(Boolean.TRUE);
            ((tbb) this.e).setValue(new ddc(obj, obj2));
        }
        SnapshotStateList snapshotStateList = this.j;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            fdc fdcVar = (fdc) snapshotStateList.get(i);
            fdcVar.getClass();
            if (fdcVar.g()) {
                fdcVar.k(fdcVar.a.u(), ((tbb) fdcVar.d).getValue());
            }
        }
        SnapshotStateList snapshotStateList2 = this.i;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((edc) snapshotStateList2.get(i2)).f(0L);
        }
    }

    public final void l(long j) {
        y58 y58Var = this.g;
        if (((qbb) y58Var).k() == Long.MIN_VALUE) {
            ((qbb) y58Var).m(j);
        }
        n(j);
        ((tbb) this.h).setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            ((edc) snapshotStateList.get(i)).f(j);
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            fdc fdcVar = (fdc) snapshotStateList2.get(i2);
            if (!rg6.d(((tbb) fdcVar.d).getValue(), fdcVar.a.u())) {
                fdcVar.l(j);
            }
        }
    }

    public final void m(nqa nqaVar) {
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            edc edcVar = (edc) snapshotStateList.get(i);
            y68 y68Var = edcVar.Z;
            if (!rg6.d(edcVar.c().c, edcVar.c().d)) {
                edcVar.f = edcVar.c();
                edcVar.e = nqaVar;
            }
            tbb tbbVar = (tbb) y68Var;
            ((tbb) edcVar.d).setValue(new lzb(edcVar.B1, edcVar.a, tbbVar.getValue(), tbbVar.getValue(), edcVar.y1.c()));
            ((qbb) edcVar.z1).m(edcVar.c().b());
            edcVar.Y = true;
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((fdc) snapshotStateList2.get(i2)).m(nqaVar);
        }
    }

    public final void n(long j) {
        if (this.b == null) {
            ((qbb) this.f).m(j);
        }
    }

    public final void o() {
        lzb lzbVar;
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            edc edcVar = (edc) snapshotStateList.get(i);
            nqa nqaVar = edcVar.e;
            if (nqaVar != null && (lzbVar = edcVar.f) != null) {
                long jP = qr7.p(nqaVar.g * ((double) nqaVar.d));
                Object objF = lzbVar.f(jP);
                if (edcVar.Y) {
                    edcVar.c().i(objF);
                }
                edcVar.c().h(objF);
                ((qbb) edcVar.z1).m(edcVar.c().b());
                if (edcVar.X.k() == -2.0f || edcVar.Y) {
                    edcVar.g(objF);
                } else {
                    edcVar.f(edcVar.C1.e());
                }
                if (jP >= nqaVar.g) {
                    edcVar.e = null;
                    edcVar.f = null;
                } else {
                    nqaVar.c = false;
                }
            }
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((fdc) snapshotStateList2.get(i2)).o();
        }
    }

    public final void p(Object obj) {
        y68 y68Var = this.d;
        tbb tbbVar = (tbb) y68Var;
        if (rg6.d(tbbVar.getValue(), obj)) {
            return;
        }
        ((tbb) this.e).setValue(new ddc(tbbVar.getValue(), obj));
        aq0 aq0Var = this.a;
        if (!rg6.d(aq0Var.u(), tbbVar.getValue())) {
            aq0Var.Y(tbbVar.getValue());
        }
        ((tbb) y68Var).setValue(obj);
        if (((qbb) this.g).k() == Long.MIN_VALUE) {
            ((tbb) this.h).setValue(Boolean.TRUE);
        }
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            ((edc) snapshotStateList.get(i)).X.m(-2.0f);
        }
    }

    public final String toString() {
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        String str = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            str = str + ((edc) snapshotStateList.get(i)) + ", ";
        }
        return str;
    }
}
