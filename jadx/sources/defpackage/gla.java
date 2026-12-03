package defpackage;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes2.dex */
public final class gla extends jg4 {
    public static final BigInteger j = ila.e;
    public static final zof[] k = {new ila(fg4.u)};
    public final kl3 i;

    public gla() {
        super(j);
        zof zofVar = null;
        this.i = new kl3(this, zofVar, zofVar, 7);
        this.b = new ila(fg4.t);
        this.c = new ila(BigInteger.valueOf(3L));
        this.d = new BigInteger(1, xm5.a("FFFFFFFFFFFFFFFFFFFFFFFE26F2FC170F69466A74DEFD8D"));
        this.e = BigInteger.valueOf(1L);
        this.f = 2;
    }

    @Override // defpackage.pg4
    public final pg4 a() {
        return new gla();
    }

    @Override // defpackage.pg4
    public final orf b(hh4[] hh4VarArr, int i) {
        int[] iArr = new int[i * 12];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            hh4 hh4Var = hh4VarArr[i3];
            xjf.i(i2, ((ila) hh4Var.b).d, iArr);
            xjf.i(i2 + 6, ((ila) hh4Var.c).d, iArr);
            i2 += 12;
        }
        return new el3(this, i, iArr, 6);
    }

    @Override // defpackage.pg4
    public final hh4 e(zof zofVar, zof zofVar2) {
        return new kl3(this, zofVar, zofVar2, k, 7);
    }

    @Override // defpackage.pg4
    public final hh4 f(zof zofVar, zof zofVar2, zof[] zofVarArr) {
        return new kl3(this, zofVar, zofVar2, zofVarArr, 7);
    }

    @Override // defpackage.pg4
    public final zof j(BigInteger bigInteger) {
        return new ila(bigInteger);
    }

    @Override // defpackage.pg4
    public final int k() {
        return 24;
    }

    @Override // defpackage.pg4
    public final int l() {
        return 192;
    }

    @Override // defpackage.pg4
    public final hh4 m() {
        return this.i;
    }

    @Override // defpackage.jg4, defpackage.pg4
    public final zof r(SecureRandom secureRandom) {
        int[] iArr = new int[6];
        do {
            byte[] bArr = new byte[24];
            do {
                secureRandom.nextBytes(bArr);
                eof.f(0, 6, bArr, iArr);
            } while (ukf.w(6, iArr, xjf.a) == 0);
        } while (ukf.k(iArr, 6) != 0);
        return new ila(iArr);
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
