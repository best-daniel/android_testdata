package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fma extends yof {
    public static final BigInteger g = dma.i;
    public int[] f;

    public fma(int[] iArr) {
        this.f = iArr;
    }

    @Override // defpackage.yof
    public final yof a(yof yofVar) {
        int[] iArr = new int[12];
        if (fkf.a(12, this.f, ((fma) yofVar).f, iArr) != 0 || (iArr[11] == -1 && fkf.o(12, iArr, tkf.a))) {
            tkf.a(iArr);
        }
        return new fma(iArr);
    }

    @Override // defpackage.yof
    public final yof b() {
        int[] iArr = new int[12];
        if (fkf.p(12, this.f, iArr) != 0 || (iArr[11] == -1 && fkf.o(12, iArr, tkf.a))) {
            tkf.a(iArr);
        }
        return new fma(iArr);
    }

    @Override // defpackage.yof
    public final yof d(yof yofVar) {
        int[] iArr = new int[12];
        zif.e(tkf.a, ((fma) yofVar).f, iArr);
        tkf.e(iArr, this.f, iArr);
        return new fma(iArr);
    }

    @Override // defpackage.yof
    public final int e() {
        return g.bitLength();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fma) {
            return fkf.j(12, this.f, ((fma) obj).f);
        }
        return false;
    }

    @Override // defpackage.yof
    public final yof f() {
        int[] iArr = new int[12];
        zif.e(tkf.a, this.f, iArr);
        return new fma(iArr);
    }

    @Override // defpackage.yof
    public final boolean g() {
        return fkf.t(this.f, 12);
    }

    @Override // defpackage.yof
    public final boolean h() {
        return fkf.u(this.f, 12);
    }

    public final int hashCode() {
        return rqd.c(this.f, 12) ^ g.hashCode();
    }

    @Override // defpackage.yof
    public final yof i(yof yofVar) {
        int[] iArr = new int[12];
        tkf.e(this.f, ((fma) yofVar).f, iArr);
        return new fma(iArr);
    }

    @Override // defpackage.yof
    public final yof l() {
        int[] iArr = new int[12];
        int[] iArr2 = this.f;
        if (fkf.u(iArr2, 12)) {
            for (int i = 0; i < 12; i++) {
                iArr[i] = 0;
            }
        } else {
            fkf.D(12, tkf.a, iArr2, iArr);
        }
        return new fma(iArr);
    }

    @Override // defpackage.yof
    public final yof m() {
        int[] iArr = this.f;
        if (fkf.u(iArr, 12) || fkf.t(iArr, 12)) {
            return this;
        }
        int[] iArr2 = new int[12];
        int[] iArr3 = new int[12];
        int[] iArr4 = new int[12];
        int[] iArr5 = new int[12];
        tkf.h(iArr, iArr2);
        tkf.e(iArr2, iArr, iArr2);
        tkf.i(2, iArr2, iArr3);
        tkf.e(iArr3, iArr2, iArr3);
        tkf.h(iArr3, iArr3);
        tkf.e(iArr3, iArr, iArr3);
        tkf.i(5, iArr3, iArr4);
        tkf.e(iArr4, iArr3, iArr4);
        tkf.i(5, iArr4, iArr5);
        tkf.e(iArr5, iArr3, iArr5);
        tkf.i(15, iArr5, iArr3);
        tkf.e(iArr3, iArr5, iArr3);
        tkf.i(2, iArr3, iArr4);
        tkf.e(iArr2, iArr4, iArr2);
        tkf.i(28, iArr4, iArr4);
        tkf.e(iArr3, iArr4, iArr3);
        tkf.i(60, iArr3, iArr4);
        tkf.e(iArr4, iArr3, iArr4);
        tkf.i(120, iArr4, iArr3);
        tkf.e(iArr3, iArr4, iArr3);
        tkf.i(15, iArr3, iArr3);
        tkf.e(iArr3, iArr5, iArr3);
        tkf.i(33, iArr3, iArr3);
        tkf.e(iArr3, iArr2, iArr3);
        tkf.i(64, iArr3, iArr3);
        tkf.e(iArr3, iArr, iArr3);
        tkf.i(30, iArr3, iArr2);
        tkf.h(iArr2, iArr3);
        if (fkf.j(12, iArr, iArr3)) {
            return new fma(iArr2);
        }
        return null;
    }

    @Override // defpackage.yof
    public final yof n() {
        int[] iArr = new int[12];
        tkf.h(this.f, iArr);
        return new fma(iArr);
    }

    @Override // defpackage.yof
    public final yof p(yof yofVar) {
        int[] iArr = new int[12];
        tkf.j(this.f, ((fma) yofVar).f, iArr);
        return new fma(iArr);
    }

    @Override // defpackage.yof
    public final boolean q() {
        return fkf.n(this.f) == 1;
    }

    @Override // defpackage.yof
    public final BigInteger r() {
        return fkf.I(this.f, 12);
    }
}
