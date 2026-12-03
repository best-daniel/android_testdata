package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public final class fc5 extends prf {
    public final pg4 a;
    public final gc5 b;

    public fc5(pg4 pg4Var, gc5 gc5Var) {
        if (pg4Var.d == null) {
            oq3.n("Need curve with known group order");
            throw null;
        }
        this.a = pg4Var;
        this.b = gc5Var;
    }

    @Override // defpackage.prf
    public final hh4 d(hh4 hh4Var, BigInteger bigInteger) {
        pg4 pg4Var = hh4Var.a;
        pg4 pg4Var2 = hh4Var.a;
        if (!this.a.i(pg4Var)) {
            g8a.p();
            return null;
        }
        BigInteger bigIntegerMod = bigInteger.mod(pg4Var2.d);
        gc5 gc5Var = this.b;
        BigInteger[] bigIntegerArrA = gc5Var.a(bigIntegerMod);
        BigInteger bigInteger2 = bigIntegerArrA[0];
        BigInteger bigInteger3 = bigIntegerArrA[1];
        boolean z = bigInteger2.signum() < 0;
        boolean z2 = bigInteger3.signum() < 0;
        BigInteger bigIntegerAbs = bigInteger2.abs();
        BigInteger bigIntegerAbs2 = bigInteger3.abs();
        ovc ovcVarG = qof.g(hh4Var, qof.e(Math.max(bigIntegerAbs.bitLength(), bigIntegerAbs2.bitLength()), 8, qof.a));
        hh4 hh4Var2 = ((bo4) pg4Var2.q(hh4Var, "bc_endo", new hs3(23, gc5Var, hh4Var))).b;
        ovc ovcVar = (ovc) hh4Var2.a.q(hh4Var2, "bc_wnaf", new u5c(11, ovcVarG, gc5Var.b));
        int iMin = Math.min(8, ovcVarG.f);
        int iMin2 = Math.min(8, ovcVar.f);
        return xof.c(z ? ovcVarG.d : ovcVarG.c, z ? ovcVarG.c : ovcVarG.d, qof.c(iMin, bigIntegerAbs), z2 ? ovcVar.d : ovcVar.c, z2 ? ovcVar.c : ovcVar.d, qof.c(iMin2, bigIntegerAbs2));
    }
}
