package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bma extends yof {
    public static final BigInteger g = zla.i;
    public int[] f;

    public bma(int[] iArr) {
        this.f = iArr;
    }

    @Override // defpackage.yof
    public final yof a(yof yofVar) {
        int[] iArr = new int[8];
        if (jkf.a(this.f, ((bma) yofVar).f, iArr) != 0 || (iArr[7] == -1 && jkf.l(iArr, rkf.a))) {
            rkf.a(iArr);
        }
        return new bma(iArr);
    }

    @Override // defpackage.yof
    public final yof b() {
        int[] iArr = new int[8];
        if (fkf.p(8, this.f, iArr) != 0 || (iArr[7] == -1 && jkf.l(iArr, rkf.a))) {
            rkf.a(iArr);
        }
        return new bma(iArr);
    }

    @Override // defpackage.yof
    public final yof d(yof yofVar) {
        int[] iArr = new int[8];
        zif.e(rkf.a, ((bma) yofVar).f, iArr);
        rkf.d(iArr, this.f, iArr);
        return new bma(iArr);
    }

    @Override // defpackage.yof
    public final int e() {
        return g.bitLength();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bma) {
            return jkf.f(this.f, ((bma) obj).f);
        }
        return false;
    }

    @Override // defpackage.yof
    public final yof f() {
        int[] iArr = new int[8];
        zif.e(rkf.a, this.f, iArr);
        return new bma(iArr);
    }

    @Override // defpackage.yof
    public final boolean g() {
        return jkf.m(this.f);
    }

    @Override // defpackage.yof
    public final boolean h() {
        return jkf.o(this.f);
    }

    public final int hashCode() {
        return rqd.c(this.f, 8) ^ g.hashCode();
    }

    @Override // defpackage.yof
    public final yof i(yof yofVar) {
        int[] iArr = new int[8];
        rkf.d(this.f, ((bma) yofVar).f, iArr);
        return new bma(iArr);
    }

    @Override // defpackage.yof
    public final yof l() {
        int[] iArr = new int[8];
        int[] iArr2 = this.f;
        if (jkf.o(iArr2)) {
            jkf.H(iArr);
        } else {
            jkf.A(rkf.a, iArr2, iArr);
        }
        return new bma(iArr);
    }

    @Override // defpackage.yof
    public final yof m() {
        int[] iArr = this.f;
        if (jkf.o(iArr) || jkf.m(iArr)) {
            return this;
        }
        int[] iArr2 = new int[8];
        int[] iArr3 = new int[8];
        rkf.g(iArr, iArr2);
        rkf.d(iArr2, iArr, iArr2);
        rkf.h(2, iArr2, iArr3);
        rkf.d(iArr3, iArr2, iArr3);
        rkf.h(4, iArr3, iArr2);
        rkf.d(iArr2, iArr3, iArr2);
        rkf.h(8, iArr2, iArr3);
        rkf.d(iArr3, iArr2, iArr3);
        rkf.h(16, iArr3, iArr2);
        rkf.d(iArr2, iArr3, iArr2);
        rkf.h(32, iArr2, iArr2);
        rkf.d(iArr2, iArr, iArr2);
        rkf.h(96, iArr2, iArr2);
        rkf.d(iArr2, iArr, iArr2);
        rkf.h(94, iArr2, iArr2);
        rkf.g(iArr2, iArr3);
        if (jkf.f(iArr, iArr3)) {
            return new bma(iArr2);
        }
        return null;
    }

    @Override // defpackage.yof
    public final yof n() {
        int[] iArr = new int[8];
        rkf.g(this.f, iArr);
        return new bma(iArr);
    }

    @Override // defpackage.yof
    public final yof p(yof yofVar) {
        int[] iArr = new int[8];
        rkf.i(this.f, ((bma) yofVar).f, iArr);
        return new bma(iArr);
    }

    @Override // defpackage.yof
    public final boolean q() {
        return jkf.k(this.f) == 1;
    }

    @Override // defpackage.yof
    public final BigInteger r() {
        return jkf.E(this.f);
    }
}
