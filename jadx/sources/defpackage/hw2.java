package defpackage;

import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hw2 {
    public static final iw2 a = new iw2(kjd.c, mm5.A1);

    public static final iw2 a(a40 a40Var, ds0 ds0Var, Composer composer, int i) {
        if (a40Var.equals(kjd.c) && ds0Var.equals(mm5.A1)) {
            qc5 qc5Var = (qc5) composer;
            qc5Var.e0(-1446604504);
            qc5Var.q(false);
            return a;
        }
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.e0(-1446550657);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && qc5Var2.g(a40Var)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !qc5Var2.g(ds0Var)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objS = qc5Var2.S();
        if (z3 || objS == s43.a) {
            objS = new iw2(a40Var, ds0Var);
            qc5Var2.o0(objS);
        }
        iw2 iw2Var = (iw2) objS;
        qc5Var2.q(false);
        return iw2Var;
    }
}
