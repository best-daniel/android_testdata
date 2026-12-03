package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i50 extends t08 implements dw6 {
    public float C1;

    @Override // defpackage.dw6
    public final int A0(nl7 nl7Var, fs7 fs7Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.C1) : fs7Var.n(i);
    }

    public final long a1(long j, boolean z) {
        int iRound;
        int iG = bd3.g(j);
        if (iG == Integer.MAX_VALUE || (iRound = Math.round(iG * this.C1)) <= 0) {
            return 0L;
        }
        if (!z || b7d.c(iRound, j, iG)) {
            return (((long) iRound) << 32) | (((long) iG) & 4294967295L);
        }
        return 0L;
    }

    public final long b1(long j, boolean z) {
        int iRound;
        int iH = bd3.h(j);
        if (iH == Integer.MAX_VALUE || (iRound = Math.round(iH / this.C1)) <= 0) {
            return 0L;
        }
        if (!z || b7d.c(iH, j, iRound)) {
            return (((long) iH) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }

    public final long c1(long j, boolean z) {
        int i = bd3.i(j);
        int iRound = Math.round(i * this.C1);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || b7d.c(iRound, j, i)) {
            return (((long) iRound) << 32) | (((long) i) & 4294967295L);
        }
        return 0L;
    }

    @Override // defpackage.dw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        long jB1 = b1(j, true);
        if (xa6.a(jB1, 0L)) {
            jB1 = a1(j, true);
            if (xa6.a(jB1, 0L)) {
                jB1 = d1(j, true);
                if (xa6.a(jB1, 0L)) {
                    jB1 = c1(j, true);
                    if (xa6.a(jB1, 0L)) {
                        jB1 = b1(j, false);
                        if (xa6.a(jB1, 0L)) {
                            jB1 = a1(j, false);
                            if (xa6.a(jB1, 0L)) {
                                jB1 = d1(j, false);
                                if (xa6.a(jB1, 0L)) {
                                    jB1 = c1(j, false);
                                    if (xa6.a(jB1, 0L)) {
                                        jB1 = 0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!xa6.a(jB1, 0L)) {
            int i = (int) (jB1 >> 32);
            int i2 = (int) (4294967295L & jB1);
            if (!((i >= 0) & (i2 >= 0))) {
                q86.a("width and height must be >= 0");
            }
            j = dd3.h(i, i, i2, i2);
        }
        p09 p09VarZ = fs7Var.z(j);
        return ls7Var.w(p09VarZ.a, p09VarZ.b, cn4.a, new e2(p09VarZ, 2));
    }

    public final long d1(long j, boolean z) {
        int iJ = bd3.j(j);
        int iRound = Math.round(iJ / this.C1);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || b7d.c(iJ, j, iRound)) {
            return (((long) iJ) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }

    @Override // defpackage.dw6
    public final int e0(nl7 nl7Var, fs7 fs7Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.C1) : fs7Var.b(i);
    }

    @Override // defpackage.dw6
    public final int g(nl7 nl7Var, fs7 fs7Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.C1) : fs7Var.u(i);
    }

    @Override // defpackage.dw6
    public final int o0(nl7 nl7Var, fs7 fs7Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.C1) : fs7Var.R(i);
    }
}
