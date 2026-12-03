package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class gna extends ig4 {
    public static final zof[] k = {new ena(fg4.u)};
    public final gh4 j;

    public gna() {
        super(233, 74, 0, 0);
        this.j = new gh4(this, null, null, 11);
        this.b = new ena(BigInteger.valueOf(1L));
        this.c = new ena(new BigInteger(1, xm5.a("0066647EDE6C332C7F8C0923BB58213B333B20E9CE4281FE115F7D8F90AD")));
        this.d = new BigInteger(1, xm5.a("01000000000000000000000000000013E974E72F8A6922031D2603CFE0D7"));
        this.e = BigInteger.valueOf(2L);
        this.f = 6;
    }

    @Override // defpackage.pg4
    public final pg4 a() {
        return new gna();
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
        return new el3(this, i, jArr, 24);
    }

    @Override // defpackage.pg4
    public final hh4 e(zof zofVar, zof zofVar2) {
        return new gh4(this, zofVar, zofVar2, 11);
    }

    @Override // defpackage.pg4
    public final hh4 f(zof zofVar, zof zofVar2, zof[] zofVarArr) {
        return new gh4(this, zofVar, zofVar2, zofVarArr, 11);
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
        return false;
    }
}
