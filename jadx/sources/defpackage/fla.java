package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fla extends hg4 {
    public static final BigInteger i = new BigInteger(1, ym5.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFEE37"));
    public final jl3 h;

    public fla() {
        super(i);
        this.h = new jl3(this, (yof) null, (yof) null, false);
        this.b = f(eg4.a);
        this.c = f(BigInteger.valueOf(3L));
        this.d = new BigInteger(1, ym5.a("FFFFFFFFFFFFFFFFFFFFFFFE26F2FC170F69466A74DEFD8D"));
        this.e = BigInteger.valueOf(1L);
        this.f = 2;
    }

    @Override // defpackage.hg4
    public final hg4 a() {
        return new fla();
    }

    @Override // defpackage.hg4
    public final eh4 c(yof yofVar, yof yofVar2, boolean z) {
        return new jl3(this, yofVar, yofVar2, z);
    }

    @Override // defpackage.hg4
    public final yof f(BigInteger bigInteger) {
        hla hlaVar = new hla();
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(hla.g) >= 0) {
            oq3.n("x value invalid for SecP192K1FieldElement");
            return null;
        }
        int[] iArrM = wjf.m(bigInteger);
        if (iArrM[5] == -1) {
            int[] iArr = wjf.a;
            if (wjf.p(iArrM, iArr)) {
                wjf.D(iArr, iArrM);
            }
        }
        hlaVar.f = iArrM;
        return hlaVar;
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
