package defpackage;

import androidx.compose.runtime.j;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h8b extends lg6 {
    public fu D1;
    public long E1;
    public long F1;
    public boolean G1;
    public final y68 H1;

    public h8b(fu fuVar) {
        super(1);
        this.D1 = fuVar;
        this.E1 = -9223372034707292160L;
        this.F1 = dd3.b(0, 0, 0, 0, 15);
        this.H1 = j.f(null);
    }

    @Override // defpackage.t08
    public final void S0() {
        this.E1 = -9223372034707292160L;
        this.G1 = false;
    }

    @Override // defpackage.t08
    public final void U0() {
        ((tbb) this.H1).setValue(null);
    }

    @Override // defpackage.lg6, defpackage.dw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        p09 p09VarZ;
        f8b f8bVar;
        long jD;
        f8b f8bVar2;
        if (ls7Var.f0()) {
            this.F1 = j;
            this.G1 = true;
            p09VarZ = fs7Var.z(j);
        } else {
            p09VarZ = fs7Var.z(this.G1 ? this.F1 : j);
        }
        p09 p09Var = p09VarZ;
        char c = ' ';
        long j2 = (((long) p09Var.b) & 4294967295L) | (((long) p09Var.a) << 32);
        if (ls7Var.f0()) {
            this.E1 = j2;
            c = ' ';
            jD = j2;
            j2 = jD;
        } else {
            long j3 = !xa6.a(this.E1, -9223372034707292160L) ? this.E1 : j2;
            y68 y68Var = this.H1;
            f8b f8bVar3 = (f8b) ((tbb) y68Var).getValue();
            if (f8bVar3 != null) {
                yr yrVar = f8bVar3.a;
                boolean z = (xa6.a(j3, ((xa6) yrVar.e()).a) || yrVar.f()) ? false : true;
                if (!xa6.a(j3, ((xa6) ((tbb) yrVar.e).getValue()).a) || z) {
                    f8bVar3.b = ((xa6) yrVar.e()).a;
                    f8bVar2 = f8bVar3;
                    wye.e(O0(), null, null, new mf0(f8bVar2, j3, this, (jf3) null, 7), 3);
                } else {
                    f8bVar2 = f8bVar3;
                }
                f8bVar = f8bVar2;
            } else {
                long j4 = j3;
                f8bVar = new f8b(new yr(new xa6(j4), mof.h, new xa6(4294967297L), 8), j4);
            }
            ((tbb) y68Var).setValue(f8bVar);
            jD = dd3.d(j, ((xa6) f8bVar.a.e()).a);
        }
        int i = (int) (jD >> c);
        int i2 = (int) (jD & 4294967295L);
        return ls7Var.w(i, i2, cn4.a, new g8b(this, j2, i, i2, ls7Var, p09Var));
    }
}
