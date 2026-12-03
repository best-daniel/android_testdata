package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hla extends yof {
    public static final BigInteger g = fla.i;
    public int[] f;

    public hla(int[] iArr) {
        this.f = iArr;
    }

    @Override // defpackage.yof
    public final yof a(yof yofVar) {
        int[] iArr = new int[6];
        if (wjf.g(this.f, ((hla) yofVar).f, iArr) != 0 || (iArr[5] == -1 && wjf.p(iArr, wjf.a))) {
            fkf.b(6, 4553, iArr);
        }
        return new hla(iArr);
    }

    @Override // defpackage.yof
    public final yof b() {
        int[] iArr = new int[6];
        if (fkf.p(6, this.f, iArr) != 0 || (iArr[5] == -1 && wjf.p(iArr, wjf.a))) {
            fkf.b(6, 4553, iArr);
        }
        return new hla(iArr);
    }

    @Override // defpackage.yof
    public final yof d(yof yofVar) {
        int[] iArr = new int[6];
        zif.e(wjf.a, ((hla) yofVar).f, iArr);
        wjf.v(iArr, this.f, iArr);
        return new hla(iArr);
    }

    @Override // defpackage.yof
    public final int e() {
        return g.bitLength();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hla) {
            return wjf.l(this.f, ((hla) obj).f);
        }
        return false;
    }

    @Override // defpackage.yof
    public final yof f() {
        int[] iArr = new int[6];
        zif.e(wjf.a, this.f, iArr);
        return new hla(iArr);
    }

    @Override // defpackage.yof
    public final boolean g() {
        return wjf.q(this.f);
    }

    @Override // defpackage.yof
    public final boolean h() {
        return wjf.r(this.f);
    }

    public final int hashCode() {
        return rqd.c(this.f, 6) ^ g.hashCode();
    }

    @Override // defpackage.yof
    public final yof i(yof yofVar) {
        int[] iArr = new int[6];
        wjf.v(this.f, ((hla) yofVar).f, iArr);
        return new hla(iArr);
    }

    @Override // defpackage.yof
    public final yof l() {
        int[] iArr = new int[6];
        int[] iArr2 = this.f;
        if (wjf.r(iArr2)) {
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            iArr[3] = 0;
            iArr[4] = 0;
            iArr[5] = 0;
        } else {
            wjf.B(wjf.a, iArr2, iArr);
        }
        return new hla(iArr);
    }

    @Override // defpackage.yof
    public final yof m() {
        int[] iArr = this.f;
        if (wjf.r(iArr) || wjf.q(iArr)) {
            return this;
        }
        int[] iArr2 = new int[6];
        wjf.y(iArr, iArr2);
        wjf.v(iArr2, iArr, iArr2);
        int[] iArr3 = new int[6];
        wjf.y(iArr2, iArr3);
        wjf.v(iArr3, iArr, iArr3);
        int[] iArr4 = new int[6];
        wjf.A(3, iArr3, iArr4);
        wjf.v(iArr4, iArr3, iArr4);
        wjf.A(2, iArr4, iArr4);
        wjf.v(iArr4, iArr2, iArr4);
        wjf.A(8, iArr4, iArr2);
        wjf.v(iArr2, iArr4, iArr2);
        wjf.A(3, iArr2, iArr4);
        wjf.v(iArr4, iArr3, iArr4);
        int[] iArr5 = new int[6];
        wjf.A(16, iArr4, iArr5);
        wjf.v(iArr5, iArr2, iArr5);
        wjf.A(35, iArr5, iArr2);
        wjf.v(iArr2, iArr5, iArr2);
        wjf.A(70, iArr2, iArr5);
        wjf.v(iArr5, iArr2, iArr5);
        wjf.A(19, iArr5, iArr2);
        wjf.v(iArr2, iArr4, iArr2);
        wjf.A(20, iArr2, iArr2);
        wjf.v(iArr2, iArr4, iArr2);
        wjf.A(4, iArr2, iArr2);
        wjf.v(iArr2, iArr3, iArr2);
        wjf.A(6, iArr2, iArr2);
        wjf.v(iArr2, iArr3, iArr2);
        wjf.y(iArr2, iArr2);
        wjf.y(iArr2, iArr3);
        if (wjf.l(iArr, iArr3)) {
            return new hla(iArr2);
        }
        return null;
    }

    @Override // defpackage.yof
    public final yof n() {
        int[] iArr = new int[6];
        wjf.y(this.f, iArr);
        return new hla(iArr);
    }

    @Override // defpackage.yof
    public final yof p(yof yofVar) {
        int[] iArr = new int[6];
        wjf.E(this.f, ((hla) yofVar).f, iArr);
        return new hla(iArr);
    }

    @Override // defpackage.yof
    public final boolean q() {
        return wjf.o(this.f) == 1;
    }

    @Override // defpackage.yof
    public final BigInteger r() {
        return wjf.F(this.f);
    }
}
