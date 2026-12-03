package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dma extends hg4 {
    public static final BigInteger i = new BigInteger(1, ym5.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFF"));
    public final jl3 h;

    public dma() {
        super(i);
        this.h = new jl3(this, (yof) null, (yof) null, false);
        this.b = f(new BigInteger(1, ym5.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFC")));
        this.c = f(new BigInteger(1, ym5.a("B3312FA7E23EE7E4988E056BE3F82D19181D9C6EFE8141120314088F5013875AC656398D8A2ED19D2A85C8EDD3EC2AEF")));
        this.d = new BigInteger(1, ym5.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC7634D81F4372DDF581A0DB248B0A77AECEC196ACCC52973"));
        this.e = BigInteger.valueOf(1L);
        this.f = 2;
    }

    @Override // defpackage.hg4
    public final hg4 a() {
        return new dma();
    }

    @Override // defpackage.hg4
    public final eh4 c(yof yofVar, yof yofVar2, boolean z) {
        return new jl3(this, yofVar, yofVar2, z);
    }

    @Override // defpackage.hg4
    public final yof f(BigInteger bigInteger) {
        fma fmaVar = new fma();
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(fma.g) >= 0) {
            oq3.n("x value invalid for SecP384R1FieldElement");
            return null;
        }
        int[] iArrM = fkf.m(384, bigInteger);
        if (iArrM[11] == -1) {
            int[] iArr = tkf.a;
            if (fkf.o(12, iArrM, iArr)) {
                fkf.G(12, iArr, iArrM);
            }
        }
        fmaVar.f = iArrM;
        return fmaVar;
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
        return i2 == 2;
    }
}
