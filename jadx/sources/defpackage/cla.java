package defpackage;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes2.dex */
public final class cla extends jg4 {
    public static final BigInteger j = ela.e;
    public static final zof[] k = {new ela(fg4.u)};
    public final kl3 i;

    public cla() {
        super(j);
        zof zofVar = null;
        this.i = new kl3(this, zofVar, zofVar, 6);
        this.b = new ela(new BigInteger(1, xm5.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC70")));
        this.c = new ela(new BigInteger(1, xm5.a("B4E134D3FB59EB8BAB57274904664D5AF50388BA")));
        this.d = new BigInteger(1, xm5.a("0100000000000000000000351EE786A818F3A1A16B"));
        this.e = BigInteger.valueOf(1L);
        this.f = 2;
    }

    @Override // defpackage.pg4
    public final pg4 a() {
        return new cla();
    }

    @Override // defpackage.pg4
    public final orf b(hh4[] hh4VarArr, int i) {
        int[] iArr = new int[i * 10];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            hh4 hh4Var = hh4VarArr[i3];
            vjf.e(i2, ((ela) hh4Var.b).d, iArr);
            vjf.e(i2 + 5, ((ela) hh4Var.c).d, iArr);
            i2 += 10;
        }
        return new el3(this, i, iArr, 5);
    }

    @Override // defpackage.pg4
    public final hh4 e(zof zofVar, zof zofVar2) {
        return new kl3(this, zofVar, zofVar2, k, 6);
    }

    @Override // defpackage.pg4
    public final hh4 f(zof zofVar, zof zofVar2, zof[] zofVarArr) {
        return new kl3(this, zofVar, zofVar2, zofVarArr, 6);
    }

    @Override // defpackage.pg4
    public final zof j(BigInteger bigInteger) {
        return new ela(bigInteger);
    }

    @Override // defpackage.pg4
    public final int k() {
        return 20;
    }

    @Override // defpackage.pg4
    public final int l() {
        return 160;
    }

    @Override // defpackage.pg4
    public final hh4 m() {
        return this.i;
    }

    @Override // defpackage.jg4, defpackage.pg4
    public final zof r(SecureRandom secureRandom) {
        int[] iArr = new int[5];
        do {
            byte[] bArr = new byte[20];
            do {
                secureRandom.nextBytes(bArr);
                eof.f(0, 5, bArr, iArr);
            } while (ukf.w(5, iArr, vjf.a) == 0);
        } while (ukf.k(iArr, 5) != 0);
        return new ela(iArr);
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
