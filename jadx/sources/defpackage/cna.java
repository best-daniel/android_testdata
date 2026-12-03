package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class cna extends ig4 {
    public static final zof[] k = {new ana(fg4.u)};
    public final gh4 j;

    public cna() {
        super(193, 15, 0, 0);
        this.j = new gh4(this, null, null, 9);
        this.b = new ana(new BigInteger(1, xm5.a("0163F35A5137C2CE3EA6ED8667190B0BC43ECD69977702709B")));
        this.c = new ana(new BigInteger(1, xm5.a("00C9BB9E8927D4D64C377E2AB2856A5B16E3EFB7F61D4316AE")));
        this.d = new BigInteger(1, xm5.a("010000000000000000000000015AAB561B005413CCD4EE99D5"));
        this.e = BigInteger.valueOf(2L);
        this.f = 6;
    }

    @Override // defpackage.pg4
    public final pg4 a() {
        return new cna();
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
        return new el3(this, i, jArr, 22);
    }

    @Override // defpackage.pg4
    public final hh4 e(zof zofVar, zof zofVar2) {
        return new gh4(this, zofVar, zofVar2, 9);
    }

    @Override // defpackage.pg4
    public final hh4 f(zof zofVar, zof zofVar2, zof[] zofVarArr) {
        return new gh4(this, zofVar, zofVar2, zofVarArr, 9);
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
