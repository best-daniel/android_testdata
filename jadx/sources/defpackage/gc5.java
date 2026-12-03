package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public final class gc5 {
    public final b85 a;
    public final o26 b;

    public gc5(jg4 jg4Var, b85 b85Var) {
        this.a = b85Var;
        this.b = new o26(jg4Var.j((BigInteger) b85Var.b), 19);
    }

    public final BigInteger[] a(BigInteger bigInteger) {
        faa faaVar = (faa) this.a.c;
        int i = faaVar.a;
        BigInteger bigIntegerA = ypf.a(bigInteger, (BigInteger) faaVar.f, i);
        BigInteger bigIntegerA2 = ypf.a(bigInteger, (BigInteger) faaVar.g, i);
        return new BigInteger[]{bigInteger.subtract(bigIntegerA.multiply((BigInteger) faaVar.b).add(bigIntegerA2.multiply((BigInteger) faaVar.d))), bigIntegerA.multiply((BigInteger) faaVar.c).add(bigIntegerA2.multiply((BigInteger) faaVar.e)).negate()};
    }
}
