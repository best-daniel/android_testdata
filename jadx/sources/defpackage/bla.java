package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bla extends hg4 {
    public static final BigInteger i = new BigInteger(1, ym5.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC73"));
    public final jl3 h;

    public bla() {
        super(i);
        this.h = new jl3(this, (yof) null, (yof) null, false);
        this.b = new dla(new BigInteger(1, ym5.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC70")));
        this.c = new dla(new BigInteger(1, ym5.a("B4E134D3FB59EB8BAB57274904664D5AF50388BA")));
        this.d = new BigInteger(1, ym5.a("0100000000000000000000351EE786A818F3A1A16B"));
        this.e = BigInteger.valueOf(1L);
        this.f = 2;
    }

    @Override // defpackage.hg4
    public final hg4 a() {
        return new bla();
    }

    @Override // defpackage.hg4
    public final eh4 c(yof yofVar, yof yofVar2, boolean z) {
        return new jl3(this, yofVar, yofVar2, z);
    }

    @Override // defpackage.hg4
    public final yof f(BigInteger bigInteger) {
        return new dla(bigInteger);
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
