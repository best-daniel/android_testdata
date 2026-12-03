package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hl3 extends yof {
    public static final BigInteger g = gl3.i;
    public static final int[] h = {1242472624, -991028441, -1389370248, 792926214, 1039914919, 726466713, 1338105611, 730014848};
    public int[] f;

    public hl3(int[] iArr) {
        this.f = iArr;
    }

    @Override // defpackage.yof
    public final yof a(yof yofVar) {
        int[] iArr = new int[8];
        jkf.a(this.f, ((hl3) yofVar).f, iArr);
        if (jkf.l(iArr, swe.a)) {
            swe.k(iArr);
        }
        return new hl3(iArr);
    }

    @Override // defpackage.yof
    public final yof b() {
        int[] iArr = new int[8];
        fkf.p(8, this.f, iArr);
        if (jkf.l(iArr, swe.a)) {
            swe.k(iArr);
        }
        return new hl3(iArr);
    }

    @Override // defpackage.yof
    public final yof d(yof yofVar) {
        int[] iArr = new int[8];
        zif.e(swe.a, ((hl3) yofVar).f, iArr);
        swe.f(iArr, this.f, iArr);
        return new hl3(iArr);
    }

    @Override // defpackage.yof
    public final int e() {
        return g.bitLength();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hl3) {
            return jkf.f(this.f, ((hl3) obj).f);
        }
        return false;
    }

    @Override // defpackage.yof
    public final yof f() {
        int[] iArr = new int[8];
        zif.e(swe.a, this.f, iArr);
        return new hl3(iArr);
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
        swe.f(this.f, ((hl3) yofVar).f, iArr);
        return new hl3(iArr);
    }

    @Override // defpackage.yof
    public final yof l() {
        int[] iArr = new int[8];
        int[] iArr2 = this.f;
        if (jkf.o(iArr2)) {
            jkf.H(iArr);
        } else {
            jkf.A(swe.a, iArr2, iArr);
        }
        return new hl3(iArr);
    }

    @Override // defpackage.yof
    public final yof m() {
        int[] iArr = this.f;
        if (jkf.o(iArr) || jkf.m(iArr)) {
            return this;
        }
        int[] iArr2 = new int[8];
        swe.i(iArr, iArr2);
        swe.f(iArr2, iArr, iArr2);
        swe.i(iArr2, iArr2);
        swe.f(iArr2, iArr, iArr2);
        int[] iArr3 = new int[8];
        swe.i(iArr2, iArr3);
        swe.f(iArr3, iArr, iArr3);
        int[] iArr4 = new int[8];
        swe.j(3, iArr3, iArr4);
        swe.f(iArr4, iArr2, iArr4);
        swe.j(4, iArr4, iArr2);
        swe.f(iArr2, iArr3, iArr2);
        swe.j(4, iArr2, iArr4);
        swe.f(iArr4, iArr3, iArr4);
        swe.j(15, iArr4, iArr3);
        swe.f(iArr3, iArr4, iArr3);
        swe.j(30, iArr3, iArr4);
        swe.f(iArr4, iArr3, iArr4);
        swe.j(60, iArr4, iArr3);
        swe.f(iArr3, iArr4, iArr3);
        swe.j(11, iArr3, iArr4);
        swe.f(iArr4, iArr2, iArr4);
        swe.j(120, iArr4, iArr2);
        swe.f(iArr2, iArr3, iArr2);
        swe.i(iArr2, iArr2);
        swe.i(iArr2, iArr3);
        if (jkf.f(iArr, iArr3)) {
            return new hl3(iArr2);
        }
        swe.f(iArr2, h, iArr2);
        swe.i(iArr2, iArr3);
        if (jkf.f(iArr, iArr3)) {
            return new hl3(iArr2);
        }
        return null;
    }

    @Override // defpackage.yof
    public final yof n() {
        int[] iArr = new int[8];
        swe.i(this.f, iArr);
        return new hl3(iArr);
    }

    @Override // defpackage.yof
    public final yof p(yof yofVar) {
        int[] iArr = new int[8];
        swe.l(this.f, ((hl3) yofVar).f, iArr);
        return new hl3(iArr);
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
