package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class bna extends ig4 {
    public static final zof[] k = {new ana(fg4.u)};
    public final gh4 j;

    public bna() {
        super(193, 15, 0, 0);
        this.j = new gh4(this, null, null, 8);
        this.b = new ana(new BigInteger(1, xm5.a("0017858FEB7A98975169E171F77B4087DE098AC8A911DF7B01")));
        this.c = new ana(new BigInteger(1, xm5.a("00FDFB49BFE6C3A89FACADAA7A1E5BBC7CC1C2E5D831478814")));
        this.d = new BigInteger(1, xm5.a("01000000000000000000000000C7F34A778F443ACC920EBA49"));
        this.e = BigInteger.valueOf(2L);
        this.f = 6;
    }

    @Override // defpackage.pg4
    public final pg4 a() {
        return new bna();
    }

    @Override // defpackage.pg4
    public final orf b(hh4[] hh4VarArr, int i) {
        long[] jArr = new long[i * 8];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            hh4 hh4Var = hh4VarArr[i3];
            mkf.k(i2, ((ana) hh4Var.b).d, jArr);
            mkf.k(i2 + 4, ((ana) hh4Var.c).d, jArr);
            i2 += 8;
        }
        return new el3(this, i, jArr, 21);
    }

    @Override // defpackage.pg4
    public final hh4 e(zof zofVar, zof zofVar2) {
        return new gh4(this, zofVar, zofVar2, 8);
    }

    @Override // defpackage.pg4
    public final hh4 f(zof zofVar, zof zofVar2, zof[] zofVarArr) {
        return new gh4(this, zofVar, zofVar2, zofVarArr, 8);
    }

    @Override // defpackage.pg4
    public final zof j(BigInteger bigInteger) {
        return new ana(bigInteger);
    }

    @Override // defpackage.pg4
    public final int l() {
        return 193;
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
