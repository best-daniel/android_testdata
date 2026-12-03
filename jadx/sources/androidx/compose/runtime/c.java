package androidx.compose.runtime;

import defpackage.b63;
import defpackage.bb5;
import defpackage.gx8;
import defpackage.i38;
import defpackage.j38;
import defpackage.ki1;
import defpackage.lh3;
import defpackage.m5b;
import defpackage.pt2;
import defpackage.qc5;
import defpackage.qo;
import defpackage.r68;
import defpackage.sm9;
import defpackage.taa;
import defpackage.tbb;
import defpackage.u53;
import defpackage.v53;
import defpackage.y68;
import defpackage.yn7;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends v53 {
    public final long a;
    public final boolean b;
    public final boolean c;
    public HashSet d;
    public final r68 e;
    public final y68 f;
    public final /* synthetic */ qc5 g;

    public c(qc5 qc5Var, long j, boolean z, boolean z2, yn7 yn7Var) {
        this.g = qc5Var;
        this.a = j;
        this.b = z;
        this.c = z2;
        r68 r68Var = taa.a;
        this.e = new r68();
        this.f = new ParcelableSnapshotMutableState(gx8.d, pt2.Y);
    }

    @Override // defpackage.v53
    public final void a(b63 b63Var, bb5 bb5Var) {
        this.g.b.a(b63Var, bb5Var);
    }

    @Override // defpackage.v53
    public final r68 b(b63 b63Var, m5b m5bVar, bb5 bb5Var) {
        return this.g.b.b(b63Var, m5bVar, bb5Var);
    }

    @Override // defpackage.v53
    public final void c() {
        this.g.A--;
    }

    @Override // defpackage.v53
    public final boolean d() {
        return this.g.b.d();
    }

    @Override // defpackage.v53
    public final boolean e() {
        return this.b;
    }

    @Override // defpackage.v53
    public final boolean f() {
        return this.c;
    }

    @Override // defpackage.v53
    public final long g() {
        return this.a;
    }

    @Override // defpackage.v53
    public final u53 h() {
        return this.g.h;
    }

    @Override // defpackage.v53
    public final gx8 i() {
        return (gx8) ((tbb) this.f).getValue();
    }

    @Override // defpackage.v53
    public final lh3 j() {
        return this.g.b.j();
    }

    @Override // defpackage.v53
    public final boolean k() {
        return this.g.b.k();
    }

    @Override // defpackage.v53
    public final void l(b63 b63Var) {
        qc5 qc5Var = this.g;
        v53 v53Var = qc5Var.b;
        v53Var.l(qc5Var.h);
        v53Var.l(b63Var);
    }

    @Override // defpackage.v53
    public final i38 m(j38 j38Var) {
        return this.g.b.m(j38Var);
    }

    @Override // defpackage.v53
    public final r68 n(b63 b63Var, m5b m5bVar, r68 r68Var) {
        return this.g.b.n(b63Var, m5bVar, r68Var);
    }

    @Override // defpackage.v53
    public final void o(Set set) {
        HashSet hashSet = this.d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // defpackage.v53
    public final void p(qc5 qc5Var) {
        this.e.a(qc5Var);
    }

    @Override // defpackage.v53
    public final void q(sm9 sm9Var) {
        this.g.b.q(sm9Var);
    }

    @Override // defpackage.v53
    public final void r(b63 b63Var) {
        this.g.b.r(b63Var);
    }

    @Override // defpackage.v53
    public final ki1 s(qo qoVar) {
        return this.g.b.s(qoVar);
    }

    @Override // defpackage.v53
    public final void t() {
        this.g.A++;
    }

    @Override // defpackage.v53
    public final void u(qc5 qc5Var) {
        HashSet<Set> hashSet = this.d;
        if (hashSet != null) {
            for (Set set : hashSet) {
                qc5Var.getClass();
                set.remove(qc5Var.A());
            }
        }
        if (qc5Var != null) {
            this.e.l(qc5Var);
        }
    }

    @Override // defpackage.v53
    public final void v(b63 b63Var) {
        this.g.b.v(b63Var);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0063 A[LOOP:0: B:9:0x0017->B:22:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0066 A[EDGE_INSN: B:26:0x0066->B:23:0x0066 BREAK  A[LOOP:0: B:9:0x0017->B:22:0x0063], SYNTHETIC] */
    public final void w() {
        r68 r68Var = this.e;
        if (r68Var.h()) {
            HashSet hashSet = this.d;
            if (hashSet != null) {
                Object[] objArr = r68Var.b;
                long[] jArr = r68Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    qc5 qc5Var = (qc5) objArr[(i << 3) + i3];
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        ((Set) it.next()).remove(qc5Var.A());
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
            }
            r68Var.b();
        }
    }
}
