package defpackage;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes2.dex */
public final class ama extends jg4 {
    public static final BigInteger j = cma.e;
    public static final zof[] k = {new cma(fg4.u)};
    public final kl3 i;

    public ama() {
        super(j);
        zof zofVar = null;
        this.i = new kl3(this, zofVar, zofVar, 12);
        this.b = new cma(new BigInteger(1, xm5.a("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFC")));
        this.c = new cma(new BigInteger(1, xm5.a("5AC635D8AA3A93E7B3EBBD55769886BC651D06B0CC53B0F63BCE3C3E27D2604B")));
        this.d = new BigInteger(1, xm5.a("FFFFFFFF00000000FFFFFFFFFFFFFFFFBCE6FAADA7179E84F3B9CAC2FC632551"));
        this.e = BigInteger.valueOf(1L);
        this.f = 2;
    }

    @Override // defpackage.pg4
    public final pg4 a() {
        return new ama();
    }

    @Override // defpackage.pg4
    public final orf b(hh4[] hh4VarArr, int i) {
        int[] iArr = new int[i * 16];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            hh4 hh4Var = hh4VarArr[i3];
            mkf.j(i2, ((cma) hh4Var.b).d, iArr);
            mkf.j(i2 + 8, ((cma) hh4Var.c).d, iArr);
            i2 += 16;
        }
        return new el3(this, i, iArr, 11);
    }

    @Override // defpackage.pg4
    public final hh4 e(zof zofVar, zof zofVar2) {
        return new kl3(this, zofVar, zofVar2, k, 12);
    }

    @Override // defpackage.pg4
    public final hh4 f(zof zofVar, zof zofVar2, zof[] zofVarArr) {
        return new kl3(this, zofVar, zofVar2, zofVarArr, 12);
    }

    @Override // defpackage.pg4
    public final zof j(BigInteger bigInteger) {
        return new cma(bigInteger);
    }

    @Override // defpackage.pg4
    public final int k() {
        return 32;
    }

    @Override // defpackage.pg4
    public final int l() {
        return 256;
    }

    @Override // defpackage.pg4
    public final hh4 m() {
        return this.i;
    }

    @Override // defpackage.jg4, defpackage.pg4
    public final zof r(SecureRandom secureRandom) {
        int[] iArr = new int[8];
        do {
            byte[] bArr = new byte[32];
            do {
                secureRandom.nextBytes(bArr);
                eof.f(0, 8, bArr, iArr);
            } while (ukf.w(8, iArr, skf.a) == 0);
        } while (ukf.k(iArr, 8) != 0);
        return new cma(iArr);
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
