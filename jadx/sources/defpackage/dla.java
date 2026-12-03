package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dla extends yof {
    public static final BigInteger g = bla.i;
    public final int[] f;

    public dla(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(g) >= 0) {
            oq3.n("x value invalid for SecP160R2FieldElement");
            throw null;
        }
        int[] iArrG = ujf.g(bigInteger);
        if (iArrG[4] == -1) {
            int[] iArr = ujf.a;
            if (ujf.h(iArrG, iArr)) {
                ujf.u(iArr, iArrG);
            }
        }
        this.f = iArrG;
    }

    @Override // defpackage.yof
    public final yof a(yof yofVar) {
        int[] iArr = new int[5];
        if (ujf.d(this.f, ((dla) yofVar).f, iArr) != 0 || (iArr[4] == -1 && ujf.h(iArr, ujf.a))) {
            fkf.b(5, 21389, iArr);
        }
        return new dla(iArr);
    }

    @Override // defpackage.yof
    public final yof b() {
        int[] iArr = new int[5];
        if (fkf.p(5, this.f, iArr) != 0 || (iArr[4] == -1 && ujf.h(iArr, ujf.a))) {
            fkf.b(5, 21389, iArr);
        }
        return new dla(iArr);
    }

    @Override // defpackage.yof
    public final yof d(yof yofVar) {
        int[] iArr = new int[5];
        zif.e(ujf.a, ((dla) yofVar).f, iArr);
        ujf.m(iArr, this.f, iArr);
        return new dla(iArr);
    }

    @Override // defpackage.yof
    public final int e() {
        return g.bitLength();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dla) {
            return ujf.f(this.f, ((dla) obj).f);
        }
        return false;
    }

    @Override // defpackage.yof
    public final yof f() {
        int[] iArr = new int[5];
        zif.e(ujf.a, this.f, iArr);
        return new dla(iArr);
    }

    @Override // defpackage.yof
    public final boolean g() {
        return ujf.i(this.f);
    }

    @Override // defpackage.yof
    public final boolean h() {
        return ujf.j(this.f);
    }

    public final int hashCode() {
        return rqd.c(this.f, 5) ^ g.hashCode();
    }

    @Override // defpackage.yof
    public final yof i(yof yofVar) {
        int[] iArr = new int[5];
        ujf.m(this.f, ((dla) yofVar).f, iArr);
        return new dla(iArr);
    }

    @Override // defpackage.yof
    public final yof l() {
        int[] iArr = new int[5];
        int[] iArr2 = this.f;
        if (ujf.j(iArr2)) {
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            iArr[3] = 0;
            iArr[4] = 0;
        } else {
            ujf.t(ujf.a, iArr2, iArr);
        }
        return new dla(iArr);
    }

    @Override // defpackage.yof
    public final yof m() {
        int[] iArr = this.f;
        if (ujf.j(iArr) || ujf.i(iArr)) {
            return this;
        }
        int[] iArr2 = new int[5];
        ujf.q(iArr, iArr2);
        ujf.m(iArr2, iArr, iArr2);
        int[] iArr3 = new int[5];
        ujf.q(iArr2, iArr3);
        ujf.m(iArr3, iArr, iArr3);
        int[] iArr4 = new int[5];
        ujf.q(iArr3, iArr4);
        ujf.m(iArr4, iArr, iArr4);
        int[] iArr5 = new int[5];
        ujf.s(3, iArr4, iArr5);
        ujf.m(iArr5, iArr3, iArr5);
        ujf.s(7, iArr5, iArr4);
        ujf.m(iArr4, iArr5, iArr4);
        ujf.s(3, iArr4, iArr5);
        ujf.m(iArr5, iArr3, iArr5);
        int[] iArr6 = new int[5];
        ujf.s(14, iArr5, iArr6);
        ujf.m(iArr6, iArr4, iArr6);
        ujf.s(31, iArr6, iArr4);
        ujf.m(iArr4, iArr6, iArr4);
        ujf.s(62, iArr4, iArr6);
        ujf.m(iArr6, iArr4, iArr6);
        ujf.s(3, iArr6, iArr4);
        ujf.m(iArr4, iArr3, iArr4);
        ujf.s(18, iArr4, iArr4);
        ujf.m(iArr4, iArr5, iArr4);
        ujf.s(2, iArr4, iArr4);
        ujf.m(iArr4, iArr, iArr4);
        ujf.s(3, iArr4, iArr4);
        ujf.m(iArr4, iArr2, iArr4);
        ujf.s(6, iArr4, iArr4);
        ujf.m(iArr4, iArr3, iArr4);
        ujf.s(2, iArr4, iArr4);
        ujf.m(iArr4, iArr, iArr4);
        ujf.q(iArr4, iArr2);
        if (ujf.f(iArr, iArr2)) {
            return new dla(iArr4);
        }
        return null;
    }

    @Override // defpackage.yof
    public final yof n() {
        int[] iArr = new int[5];
        ujf.q(this.f, iArr);
        return new dla(iArr);
    }

    @Override // defpackage.yof
    public final yof p(yof yofVar) {
        int[] iArr = new int[5];
        ujf.v(this.f, ((dla) yofVar).f, iArr);
        return new dla(iArr);
    }

    @Override // defpackage.yof
    public final boolean q() {
        return (this.f[0] & 1) == 1;
    }

    @Override // defpackage.yof
    public final BigInteger r() {
        return ujf.w(this.f);
    }

    public dla(int[] iArr) {
        this.f = iArr;
    }
}
