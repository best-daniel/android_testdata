package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ewc implements jqa {
    public final sv2 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public ewc(sv2 sv2Var, int i, long j, long j2) {
        this.a = sv2Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ((long) sv2Var.c);
        this.d = j3;
        this.e = h(j3);
    }

    @Override // defpackage.jqa
    public final boolean b() {
        return true;
    }

    @Override // defpackage.jqa
    public final iqa e(long j) {
        sv2 sv2Var = this.a;
        long j2 = (((long) sv2Var.b) * j) / (((long) this.b) * 1000000);
        long j3 = this.d - 1;
        long jH = mmc.h(j2, 0L, j3);
        int i = sv2Var.c;
        long j4 = this.c;
        long jH2 = h(jH);
        lqa lqaVar = new lqa(jH2, (((long) i) * jH) + j4);
        if (jH2 >= j || jH == j3) {
            return new iqa(lqaVar, lqaVar);
        }
        long j5 = jH + 1;
        return new iqa(lqaVar, new lqa(h(j5), (((long) i) * j5) + j4));
    }

    @Override // defpackage.jqa
    public final long g() {
        return this.e;
    }

    public final long h(long j) {
        long j2 = j * ((long) this.b);
        long j3 = this.a.b;
        String str = mmc.a;
        return mmc.P(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
