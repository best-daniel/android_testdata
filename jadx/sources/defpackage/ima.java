package defpackage;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes2.dex */
public final class ima extends jg4 {
    public static final BigInteger j = kma.e;
    public static final zof[] k = {new kma(fg4.u)};
    public final kl3 i;

    public ima() {
        super(j);
        zof zofVar = null;
        this.i = new kl3(this, zofVar, zofVar, 14);
        this.b = new kma(new BigInteger(1, xm5.a("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC")));
        this.c = new kma(new BigInteger(1, xm5.a("0051953EB9618E1C9A1F929A21A0B68540EEA2DA725B99B315F3B8B489918EF109E156193951EC7E937B1652C0BD3BB1BF073573DF883D2C34F1EF451FD46B503F00")));
        this.d = new BigInteger(1, xm5.a("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFA51868783BF2F966B7FCC0148F709A5D03BB5C9B8899C47AEBB6FB71E91386409"));
        this.e = BigInteger.valueOf(1L);
        this.f = 2;
    }

    @Override // defpackage.pg4
    public final pg4 a() {
        return new ima();
    }

    @Override // defpackage.pg4
    public final orf b(hh4[] hh4VarArr, int i) {
        int[] iArr = new int[i * 34];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            hh4 hh4Var = hh4VarArr[i3];
            System.arraycopy(((kma) hh4Var.b).d, 0, iArr, i2, 17);
            System.arraycopy(((kma) hh4Var.c).d, 0, iArr, i2 + 17, 17);
            i2 += 34;
        }
        return new el3(this, i, iArr, 13);
    }

    @Override // defpackage.pg4
    public final hh4 e(zof zofVar, zof zofVar2) {
        return new kl3(this, zofVar, zofVar2, k, 14);
    }

    @Override // defpackage.pg4
    public final hh4 f(zof zofVar, zof zofVar2, zof[] zofVarArr) {
        return new kl3(this, zofVar, zofVar2, zofVarArr, 14);
    }

    @Override // defpackage.pg4
    public final zof j(BigInteger bigInteger) {
        return new kma(bigInteger);
    }

    @Override // defpackage.pg4
    public final int k() {
        return 66;
    }

    @Override // defpackage.pg4
    public final int l() {
        return 521;
    }

    @Override // defpackage.pg4
    public final hh4 m() {
        return this.i;
    }

    @Override // defpackage.jg4, defpackage.pg4
    public final zof r(SecureRandom secureRandom) {
        int[] iArr = new int[17];
        do {
            byte[] bArr = new byte[68];
            do {
                secureRandom.nextBytes(bArr);
                eof.f(0, 17, bArr, iArr);
                iArr[16] = iArr[16] & 511;
            } while (ukf.w(17, iArr, wkf.a) == 0);
        } while (ukf.k(iArr, 17) != 0);
        return new kma(iArr);
    }

    @Override // defpackage.pg4
    public final boolean s(int i) {
        return i == 2;
    }

    @Override // defpackage.jg4
    public final BigInteger u() {
        return j;
    }
}
