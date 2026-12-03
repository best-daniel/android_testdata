package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g15 extends u75 {
    public final long b;
    public final boolean c;
    public long d;

    public g15(ygb ygbVar, long j, boolean z) {
        super(ygbVar);
        this.b = j;
        this.c = z;
    }

    @Override // defpackage.u75, defpackage.ygb
    public final long H(z11 z11Var, long j) throws IOException {
        z11Var.getClass();
        long j2 = this.d;
        long j3 = this.b;
        if (j2 > j3) {
            j = 0;
        } else if (this.c) {
            long j4 = j3 - j2;
            if (j4 == 0) {
                return -1L;
            }
            j = Math.min(j, j4);
        }
        long jH = this.a.H(z11Var, j);
        if (jH != -1) {
            this.d += jH;
        }
        long j5 = this.d;
        if ((j5 >= j3 || jH != -1) && j5 <= j3) {
            return jH;
        }
        if (jH > 0 && j5 > j3) {
            long j6 = z11Var.b - (j5 - j3);
            z11 z11Var2 = new z11();
            z11Var2.y0(z11Var);
            z11Var.i0(z11Var2, j6);
            z11Var2.h();
        }
        StringBuilder sbP = oe9.p(j3, "expected ", " bytes but got ");
        sbP.append(this.d);
        throw new IOException(sbP.toString());
    }
}
