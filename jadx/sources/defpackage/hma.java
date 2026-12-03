package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hma extends hg4 {
    public static final BigInteger i = new BigInteger(1, ym5.a("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF"));
    public final jl3 h;

    public hma() {
        super(i);
        this.h = new jl3(this, (yof) null, (yof) null, false);
        this.b = f(new BigInteger(1, ym5.a("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC")));
        this.c = f(new BigInteger(1, ym5.a("0051953EB9618E1C9A1F929A21A0B68540EEA2DA725B99B315F3B8B489918EF109E156193951EC7E937B1652C0BD3BB1BF073573DF883D2C34F1EF451FD46B503F00")));
        this.d = new BigInteger(1, ym5.a("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFA51868783BF2F966B7FCC0148F709A5D03BB5C9B8899C47AEBB6FB71E91386409"));
        this.e = BigInteger.valueOf(1L);
        this.f = 2;
    }

    @Override // defpackage.hg4
    public final hg4 a() {
        return new hma();
    }

    @Override // defpackage.hg4
    public final eh4 c(yof yofVar, yof yofVar2, boolean z) {
        return new jl3(this, yofVar, yofVar2, z);
    }

    @Override // defpackage.hg4
    public final yof f(BigInteger bigInteger) {
        jma jmaVar = new jma();
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(jma.g) >= 0) {
            oq3.n("x value invalid for SecP521R1FieldElement");
            return null;
        }
        int[] iArrM = fkf.m(521, bigInteger);
        if (fkf.j(17, iArrM, vkf.a)) {
            for (int i2 = 0; i2 < 17; i2++) {
                iArrM[i2] = 0;
            }
        }
        jmaVar.f = iArrM;
        return jmaVar;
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
