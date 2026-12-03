package defpackage;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes2.dex */
public final class fl3 extends jg4 {
    public static final BigInteger j = il3.e;
    public static final BigInteger k;
    public static final BigInteger l;
    public static final zof[] m;
    public final kl3 i;

    static {
        BigInteger bigInteger = new BigInteger(1, xm5.a("2AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA984914A144"));
        k = bigInteger;
        l = new BigInteger(1, xm5.a("7B425ED097B425ED097B425ED097B425ED097B425ED097B4260B5E9C7710C864"));
        m = new zof[]{new il3(fg4.u), new il3(bigInteger)};
    }

    public fl3() {
        super(j);
        zof zofVar = null;
        this.i = new kl3(this, zofVar, zofVar, 0);
        this.b = new il3(k);
        this.c = new il3(l);
        this.d = new BigInteger(1, xm5.a("1000000000000000000000000000000014DEF9DEA2F79CD65812631A5CF5D3ED"));
        this.e = BigInteger.valueOf(8L);
        this.f = 4;
    }

    @Override // defpackage.pg4
    public final pg4 a() {
        return new fl3();
    }

    @Override // defpackage.pg4
    public final orf b(hh4[] hh4VarArr, int i) {
        int[] iArr = new int[i * 16];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            hh4 hh4Var = hh4VarArr[i4];
            mkf.j(i3, ((il3) hh4Var.b).d, iArr);
            mkf.j(i3 + 8, ((il3) hh4Var.c).d, iArr);
            i3 += 16;
        }
        return new el3(this, i, iArr, i2);
    }

    @Override // defpackage.pg4
    public final hh4 e(zof zofVar, zof zofVar2) {
        return new kl3(this, zofVar, zofVar2, 0);
    }

    @Override // defpackage.pg4
    public final hh4 f(zof zofVar, zof zofVar2, zof[] zofVarArr) {
        return new kl3(this, zofVar, zofVar2, zofVarArr, 0);
    }

    @Override // defpackage.pg4
    public final zof j(BigInteger bigInteger) {
        return new il3(bigInteger);
    }

    @Override // defpackage.pg4
    public final int l() {
        return j.bitLength();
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
                iArr[7] = iArr[7] & Integer.MAX_VALUE;
            } while (ukf.w(8, iArr, twe.b) == 0);
        } while (ukf.k(iArr, 8) != 0);
        return new il3(iArr);
    }

    @Override // defpackage.pg4
    public final boolean s(int i) {
        return i == 4;
    }

    @Override // defpackage.jg4
    public final BigInteger u() {
        return j;
    }
}
