package defpackage;

import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fr8 {
    public static final er8 a;
    public static final vq8 b;

    static {
        er8 er8Var = new er8(0);
        a = er8Var;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        b = new vq8(i, i2, i3, i4, 0, 0, mnf.Y, new jy6(2), qkf.a(ym4.a), er8Var, dd3.b(0, 0, 0, 0, 15));
    }

    public static final long a(vq8 vq8Var, int i) {
        int i2 = vq8Var.c;
        int i3 = vq8Var.b;
        long j = ((long) i) * ((long) (i2 + i3));
        int i4 = -vq8Var.f;
        int i5 = vq8Var.d;
        long j2 = ((j + ((long) i4)) + ((long) i5)) - ((long) i2);
        int iE = (int) (vq8Var.e == an8.b ? vq8Var.e() >> 32 : vq8Var.e() & 4294967295L);
        long jD = j2 - ((long) (iE - pj1.d(vq8Var.n.u(iE, i3, i4, i5), 0, iE)));
        if (jD < 0) {
            return 0L;
        }
        return jD;
    }

    public static final xu3 b(ma5 ma5Var, int i, Composer composer, int i2) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        Object[] objArr = new Object[0];
        z9a z9aVar = xu3.I;
        boolean zE = ((qc5) composer).e(i) | ((qc5) composer).d(0.0f) | ((qc5) composer).g(ma5Var);
        qc5 qc5Var = (qc5) composer;
        Object objS = qc5Var.S();
        if (zE || objS == s43.a) {
            objS = new je2(i, ma5Var);
            qc5Var.o0(objS);
        }
        xu3 xu3Var = (xu3) qr7.l(objArr, z9aVar, (ma5) objS, qc5Var, 0);
        ((tbb) xu3Var.H).setValue(ma5Var);
        return xu3Var;
    }
}
