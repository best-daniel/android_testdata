package defpackage;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes2.dex */
public final class ema extends jg4 {
    public static final BigInteger j = gma.e;
    public static final zof[] k = {new gma(fg4.u)};
    public final kl3 i;

    public ema() {
        super(j);
        zof zofVar = null;
        this.i = new kl3(this, zofVar, zofVar, 13);
        this.b = new gma(new BigInteger(1, xm5.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFC")));
        this.c = new gma(new BigInteger(1, xm5.a("B3312FA7E23EE7E4988E056BE3F82D19181D9C6EFE8141120314088F5013875AC656398D8A2ED19D2A85C8EDD3EC2AEF")));
        this.d = new BigInteger(1, xm5.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC7634D81F4372DDF581A0DB248B0A77AECEC196ACCC52973"));
        this.e = BigInteger.valueOf(1L);
        this.f = 2;
    }

    @Override // defpackage.pg4
    public final pg4 a() {
        return new ema();
    }

    @Override // defpackage.pg4
    public final orf b(hh4[] hh4VarArr, int i) {
        int[] iArr = new int[i * 24];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = 12;
            if (i2 >= i) {
                return new el3(this, i, iArr, i4);
            }
            hh4 hh4Var = hh4VarArr[i2];
            System.arraycopy(((gma) hh4Var.b).d, 0, iArr, i3, 12);
            System.arraycopy(((gma) hh4Var.c).d, 0, iArr, i3 + 12, 12);
            i3 += 24;
            i2++;
        }
    }

    @Override // defpackage.pg4
    public final hh4 e(zof zofVar, zof zofVar2) {
        return new kl3(this, zofVar, zofVar2, k, 13);
    }

    @Override // defpackage.pg4
    public final hh4 f(zof zofVar, zof zofVar2, zof[] zofVarArr) {
        return new kl3(this, zofVar, zofVar2, zofVarArr, 13);
    }

    @Override // defpackage.pg4
    public final zof j(BigInteger bigInteger) {
        return new gma(bigInteger);
    }

    @Override // defpackage.pg4
    public final int k() {
        return 48;
    }

    @Override // defpackage.pg4
    public final int l() {
        return 384;
    }

    @Override // defpackage.pg4
    public final hh4 m() {
        return this.i;
    }

    @Override // defpackage.jg4, defpackage.pg4
    public final zof r(SecureRandom secureRandom) {
        int[] iArr = new int[12];
        do {
            byte[] bArr = new byte[48];
            do {
                secureRandom.nextBytes(bArr);
                eof.f(0, 12, bArr, iArr);
            } while (ukf.w(12, iArr, ukf.a) == 0);
        } while (ukf.k(iArr, 12) != 0);
        return new gma(iArr);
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
