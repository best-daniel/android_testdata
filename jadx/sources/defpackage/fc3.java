package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fc3 extends gc3 {
    public final qw9 e;
    public final qw9 f;
    public final float[] g;

    public fc3(qw9 qw9Var, qw9 qw9Var2) {
        float[] fArrI;
        super(qw9Var2, qw9Var, qw9Var2, null);
        this.e = qw9Var;
        this.f = qw9Var2;
        float[] fArr = (float[]) vz9.e.b;
        txc txcVar = qw9Var.d;
        float[] fArr2 = qw9Var.i;
        txc txcVar2 = qw9Var2.d;
        float[] fArr3 = qw9Var2.j;
        if (ycf.c(txcVar, txcVar2)) {
            fArrI = ycf.i(fArr3, fArr2);
        } else {
            float[] fArrA = txcVar.a();
            float[] fArrA2 = txcVar2.a();
            txc txcVar3 = y3f.b;
            fArrI = ycf.i(ycf.c(txcVar2, txcVar3) ? fArr3 : ycf.f(ycf.i(ycf.b(fArr, fArrA2, new float[]{0.964212f, 1.0f, 0.825188f}), qw9Var2.i)), ycf.c(txcVar, txcVar3) ? fArr2 : ycf.i(ycf.b(fArr, fArrA, new float[]{0.964212f, 1.0f, 0.825188f}), fArr2));
        }
        this.g = fArrI;
    }

    @Override // defpackage.gc3
    public final long a(long j) {
        float fH = qv2.h(j);
        float fG = qv2.g(j);
        float fE = qv2.e(j);
        float fD = qv2.d(j);
        mw9 mw9Var = this.e.p;
        float f = (float) mw9Var.f(fH);
        float f2 = (float) mw9Var.f(fG);
        float f3 = (float) mw9Var.f(fE);
        float[] fArr = this.g;
        float f4 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f5 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f6 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        qw9 qw9Var = this.f;
        mw9 mw9Var2 = qw9Var.m;
        return tcf.a((float) mw9Var2.f(f4), (float) mw9Var2.f(f5), (float) mw9Var2.f(f6), fD, qw9Var);
    }
}
