package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class gc3 {
    public final bw2 a;
    public final bw2 b;
    public final bw2 c;
    public final float[] d;

    /* JADX WARN: Illegal instructions before constructor call */
    public gc3(bw2 bw2Var, bw2 bw2Var2, int i) {
        bw2 bw2VarA = vcf.b(bw2Var.b, 12884901888L) ? ycf.a(bw2Var) : bw2Var;
        bw2 bw2VarA2 = vcf.b(bw2Var2.b, 12884901888L) ? ycf.a(bw2Var2) : bw2Var2;
        float[] fArr = null;
        if (i == 3) {
            boolean zB = vcf.b(bw2Var.b, 12884901888L);
            boolean zB2 = vcf.b(bw2Var2.b, 12884901888L);
            if ((!zB || !zB2) && (zB || zB2)) {
                txc txcVar = ((qw9) (zB ? bw2Var : bw2Var2)).d;
                float[] fArrA = y3f.e;
                float[] fArrA2 = zB ? txcVar.a() : fArrA;
                fArrA = zB2 ? txcVar.a() : fArrA;
                fArr = new float[]{fArrA2[0] / fArrA[0], fArrA2[1] / fArrA[1], fArrA2[2] / fArrA[2]};
            }
        }
        this(bw2Var2, bw2VarA, bw2VarA2, fArr);
    }

    public long a(long j) {
        float fH = qv2.h(j);
        float fG = qv2.g(j);
        float fE = qv2.e(j);
        float fD = qv2.d(j);
        bw2 bw2Var = this.b;
        long jD = bw2Var.d(fH, fG, fE);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE2 = bw2Var.e(fH, fG, fE);
        float[] fArr = this.d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE2 *= fArr[2];
        }
        float f = fIntBitsToFloat;
        float f2 = fIntBitsToFloat2;
        return this.c.f(f, f2, fE2, fD, this.a);
    }

    public gc3(bw2 bw2Var, bw2 bw2Var2, bw2 bw2Var3, float[] fArr) {
        this.a = bw2Var;
        this.b = bw2Var2;
        this.c = bw2Var3;
        this.d = fArr;
    }
}
