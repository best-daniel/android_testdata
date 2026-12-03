package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ds extends t08 implements dw6 {
    public es C1;
    public ekb D1;

    @Override // defpackage.t08
    public final void T0() {
        this.D1 = null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0129  */
    @Override // defpackage.dw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        char c;
        long j2;
        long j3;
        fs7Var.getClass();
        p09 p09VarZ = fs7Var.z(j);
        es esVar = this.C1;
        xa6 xa6Var = esVar.b;
        ot2 ot2Var = esVar.d;
        long jY = (((long) p09VarZ.Y()) << 32) | (((long) p09VarZ.U()) & 4294967295L);
        esVar.b = new xa6(jY);
        ms msVarB = esVar.a.b();
        int i = 1;
        if (xa6Var != null) {
            long j4 = xa6Var.a;
            if (xa6.a(j4, jY) || msVarB == null) {
                c = ' ';
                j2 = jY;
                j3 = 4294967295L;
            } else {
                c = ' ';
                j2 = jY;
                long j5 = ((pa6) ot2Var.f()).a;
                j3 = 4294967295L;
                long jO = (((long) ((((int) (j4 >> 32)) + ((int) (j5 >> 32))) - ((int) (j2 >> 32)))) << 32) | (((long) ((((int) (j4 & 4294967295L)) + ((int) (j5 & 4294967295L))) - ((int) (j2 & 4294967295L)))) & 4294967295L);
                uk3 uk3Var = t18.a;
                f05 f05Var = msVarB.a;
                f05 f05VarO = t18.o(f05Var);
                gdc gdcVar = esVar.e;
                gdc gdcVar2 = msVarB.c;
                if (gdcVar != gdcVar2) {
                    esVar.e = gdcVar2;
                    ot2Var.e(new pa6(0L), f05VarO, gdcVar2, new pa6(jO));
                } else {
                    roc rocVarA = t18.o(f05Var).a(mof.a);
                    long jC = ot2Var.c(((qbb) ot2Var.e).k());
                    iu iuVar = c28.g;
                    iu iuVar2 = c28.h;
                    float f = ((iu) rocVarA.r(jC, iuVar, iuVar2, iuVar2)).a;
                    float f2 = ((iu) rocVarA.r(jC, iuVar2, iuVar2, iuVar)).a;
                    ju juVar = (ju) ot2Var.g;
                    if (f != 0.0f) {
                        jO = (((long) qr7.o((((int) (jO >> 32)) - ((juVar != null ? juVar.a : 0.0f) * f2)) / f)) << 32) | (((long) qr7.o((((int) (jO & 4294967295L)) - ((juVar != null ? juVar.b : 0.0f) * f2)) / f)) & 4294967295L);
                    }
                    pa6 pa6Var = new pa6(0L);
                    ot2Var.b = new lzb(f05VarO, ot2Var.a, new pa6(jO), pa6Var, ot2Var.g);
                    ot2Var.f = pa6Var;
                }
                ekb ekbVar = this.D1;
                jf3 jf3Var = null;
                if (ekbVar != null) {
                    ekbVar.cancel(null);
                }
                this.D1 = wye.e(O0(), null, null, new db(esVar, jf3Var, i), 3);
            }
        } else {
            c = ' ';
            j2 = jY;
            j3 = 4294967295L;
        }
        long j6 = ((pa6) ot2Var.f()).a;
        int i2 = ((int) (j2 >> c)) + ((int) (j6 >> c));
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = ((int) (j2 & j3)) + ((int) (j6 & j3));
        int i4 = i3 >= 0 ? i3 : 0;
        esVar.c = new xa6((((long) i2) << c) | (((long) i4) & j3));
        return ls7Var.w(i2, i4, cn4.a, new e2(p09VarZ, i));
    }
}
