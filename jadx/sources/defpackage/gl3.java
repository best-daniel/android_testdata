package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gl3 extends hg4 {
    public static final BigInteger i = jkf.E(swe.a);
    public final jl3 h;

    public gl3() {
        super(i);
        this.h = new jl3(this, (yof) null, (yof) null, false);
        this.b = f(new BigInteger(1, ym5.a("2AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA984914A144")));
        this.c = f(new BigInteger(1, ym5.a("7B425ED097B425ED097B425ED097B425ED097B425ED097B4260B5E9C7710C864")));
        this.d = new BigInteger(1, ym5.a("1000000000000000000000000000000014DEF9DEA2F79CD65812631A5CF5D3ED"));
        this.e = BigInteger.valueOf(8L);
        this.f = 4;
    }

    @Override // defpackage.hg4
    public final hg4 a() {
        return new gl3();
    }

    @Override // defpackage.hg4
    public final eh4 c(yof yofVar, yof yofVar2, boolean z) {
        return new jl3(this, yofVar, yofVar2, z);
    }

    @Override // defpackage.hg4
    public final yof f(BigInteger bigInteger) {
        hl3 hl3Var = new hl3();
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(hl3.g) >= 0) {
            oq3.n("x value invalid for Curve25519FieldElement");
            return null;
        }
        int[] iArrH = jkf.h(bigInteger);
        while (true) {
            int[] iArr = swe.a;
            if (!jkf.l(iArrH, iArr)) {
                hl3Var.f = iArrH;
                return hl3Var;
            }
            jkf.C(iArr, iArrH);
        }
    }

    @Override // defpackage.hg4
    public final int g() {
        return i.bitLength();
    }

    @Override // defpackage.hg4
    public final eh4 h() {
        return this.h;
    }

    @Override // defpackage.hg4
    public final boolean j(int i2) {
        return i2 == 4;
    }
}
