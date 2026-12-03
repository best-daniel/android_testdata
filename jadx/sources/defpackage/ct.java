package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ct extends lg6 {
    public bdc D1;
    public y68 E1;
    public dt F1;
    public long G1;

    @Override // defpackage.t08
    public final void U0() {
        this.G1 = -9223372034707292160L;
    }

    @Override // defpackage.lg6, defpackage.dw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        long j2;
        p09 p09VarZ = fs7Var.z(j);
        if (ls7Var.f0()) {
            j2 = (((long) p09VarZ.a) << 32) | (((long) p09VarZ.b) & 4294967295L);
        } else {
            bdc bdcVar = this.D1;
            int i = p09VarZ.a;
            if (bdcVar == null) {
                j2 = (((long) i) << 32) | (((long) p09VarZ.b) & 4294967295L);
                this.G1 = j2;
            } else {
                long j3 = (((long) p09VarZ.b) & 4294967295L) | (((long) i) << 32);
                adc adcVarA = bdcVar.a(new bt(this, j3, 0), new bt(this, j3, 1));
                this.F1.getClass();
                j2 = ((xa6) adcVarA.getValue()).a;
                this.G1 = ((xa6) adcVarA.getValue()).a;
            }
        }
        return ls7Var.w((int) (j2 >> 32), (int) (4294967295L & j2), cn4.a, new at(this, p09VarZ, j2));
    }
}
