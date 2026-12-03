package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class fna extends ig4 {
    public static final zof[] k = {new ena(fg4.u)};
    public final gh4 j;

    public fna() {
        super(233, 74, 0, 0);
        this.j = new gh4(this, null, null, 10);
        this.b = new ena(BigInteger.valueOf(0L));
        this.c = new ena(BigInteger.valueOf(1L));
        this.d = new BigInteger(1, xm5.a("8000000000000000000000000000069D5BB915BCD46EFB1AD5F173ABDF"));
        this.e = BigInteger.valueOf(4L);
        this.f = 6;
    }

    @Override // defpackage.pg4
    public final pg4 a() {
        return new fna();
    }

    @Override // defpackage.pg4
    public final orf b(hh4[] hh4VarArr, int i) {
        long[] jArr = new long[i * 8];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            hh4 hh4Var = hh4VarArr[i3];
            mkf.k(i2, ((ena) hh4Var.b).d, jArr);
            mkf.k(i2 + 4, ((ena) hh4Var.c).d, jArr);
            i2 += 8;
        }
        return new el3(this, i, jArr, 23);
    }

    @Override // defpackage.pg4
    public final prf c() {
        return new h15(2);
    }

    @Override // defpackage.pg4
    public final hh4 e(zof zofVar, zof zofVar2) {
        return new gh4(this, zofVar, zofVar2, 10);
    }

    @Override // defpackage.pg4
    public final hh4 f(zof zofVar, zof zofVar2, zof[] zofVarArr) {
        return new gh4(this, zofVar, zofVar2, zofVarArr, 10);
    }

    @Override // defpackage.pg4
    public final zof j(BigInteger bigInteger) {
        return new ena(bigInteger);
    }

    @Override // defpackage.pg4
    public final int l() {
        return 233;
    }

    @Override // defpackage.pg4
    public final hh4 m() {
        return this.j;
    }

    @Override // defpackage.pg4
    public final boolean s(int i) {
        return i == 6;
    }

    @Override // defpackage.ig4
    public final boolean u() {
        return true;
    }
}
