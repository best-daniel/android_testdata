package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class ana extends rg4 {
    public final long[] d;

    public ana(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 193) {
            oq3.n("x value invalid for SecT193FieldElement");
            throw null;
        }
        this.d = ukf.m(193, bigInteger);
    }

    @Override // defpackage.zof
    public final zof B(zof zofVar) {
        long[] jArr = new long[4];
        sxd.m(this.d, ((ana) zofVar).d, jArr);
        return new ana(jArr);
    }

    @Override // defpackage.zof
    public final zof C(zof zofVar, zof zofVar2, zof zofVar3) {
        return D(zofVar, zofVar2, zofVar3);
    }

    @Override // defpackage.zof
    public final zof D(zof zofVar, zof zofVar2, zof zofVar3) {
        long[] jArr = ((ana) zofVar).d;
        long[] jArr2 = ((ana) zofVar2).d;
        long[] jArr3 = ((ana) zofVar3).d;
        long[] jArr4 = new long[8];
        long[] jArr5 = new long[8];
        sxd.j(this.d, jArr, jArr5);
        sxd.f(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        sxd.j(jArr2, jArr3, jArr6);
        sxd.f(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[4];
        sxd.n(jArr4, jArr7);
        return new ana(jArr7);
    }

    @Override // defpackage.zof
    public final zof L() {
        long[] jArr = this.d;
        long jI = wwe.i(jArr[0]);
        long jI2 = wwe.i(jArr[1]);
        long j = (jI & 4294967295L) | (jI2 << 32);
        long j2 = (jI >>> 32) | (jI2 & (-4294967296L));
        long jI3 = wwe.i(jArr[2]);
        long j3 = jI3 >>> 32;
        return new ana(new long[]{j ^ (j2 << 8), ((((jI3 & 4294967295L) ^ (jArr[3] << 32)) ^ (j3 << 8)) ^ (j2 >>> 56)) ^ (j2 << 33), (j2 >>> 31) ^ (j3 << 33), jI3 >>> 63});
    }

    @Override // defpackage.zof
    public final zof M() {
        long[] jArr = new long[4];
        long[] jArr2 = new long[8];
        sxd.l(this.d, jArr2);
        sxd.n(jArr2, jArr);
        return new ana(jArr);
    }

    @Override // defpackage.zof
    public final zof N(zof zofVar, zof zofVar2) {
        long[] jArr = ((ana) zofVar).d;
        long[] jArr2 = ((ana) zofVar2).d;
        long[] jArr3 = new long[8];
        long[] jArr4 = new long[8];
        sxd.l(this.d, jArr4);
        sxd.f(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        sxd.j(jArr, jArr2, jArr5);
        sxd.f(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[4];
        sxd.n(jArr3, jArr6);
        return new ana(jArr6);
    }

    @Override // defpackage.zof
    public final zof O(int i) {
        if (i < 1) {
            return this;
        }
        long[] jArr = new long[4];
        sxd.o(i, this.d, jArr);
        return new ana(jArr);
    }

    @Override // defpackage.zof
    public final boolean R() {
        return (this.d[0] & 1) != 0;
    }

    @Override // defpackage.zof
    public final BigInteger S() {
        return mkf.J(this.d);
    }

    @Override // defpackage.zof
    public final zof a(zof zofVar) {
        long[] jArr = ((ana) zofVar).d;
        long[] jArr2 = this.d;
        return new ana(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr[3] ^ jArr2[3]});
    }

    @Override // defpackage.zof
    public final zof c() {
        long[] jArr = this.d;
        return new ana(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3]});
    }

    @Override // defpackage.rg4
    public final zof c0() {
        long[] jArr = new long[4];
        long[] jArr2 = new long[8];
        long[] jArr3 = this.d;
        mkf.l(jArr3, jArr);
        for (int i = 1; i < 193; i += 2) {
            sxd.l(jArr, jArr2);
            sxd.n(jArr2, jArr);
            sxd.l(jArr, jArr2);
            sxd.n(jArr2, jArr);
            jArr[0] = jArr[0] ^ jArr3[0];
            jArr[1] = jArr[1] ^ jArr3[1];
            jArr[2] = jArr[2] ^ jArr3[2];
            jArr[3] = jArr[3] ^ jArr3[3];
        }
        return new ana(jArr);
    }

    @Override // defpackage.rg4
    public final boolean d0() {
        return true;
    }

    @Override // defpackage.rg4
    public final int e0() {
        return ((int) this.d[0]) & 1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ana) {
            return mkf.o(this.d, ((ana) obj).d);
        }
        return false;
    }

    public final int hashCode() {
        return hrd.p(this.d, 4) ^ 1930015;
    }

    @Override // defpackage.zof
    public final zof m(zof zofVar) {
        return B(zofVar.u());
    }

    @Override // defpackage.zof
    public final int s() {
        return 193;
    }

    @Override // defpackage.zof
    public final zof u() {
        long[] jArr = new long[4];
        long[] jArr2 = this.d;
        if (mkf.v(jArr2)) {
            g8a.p();
            return null;
        }
        long[] jArr3 = new long[4];
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[8];
        sxd.l(jArr2, jArr5);
        sxd.n(jArr5, jArr3);
        sxd.o(1, jArr3, jArr4);
        sxd.m(jArr3, jArr4, jArr3);
        sxd.o(1, jArr4, jArr4);
        sxd.m(jArr3, jArr4, jArr3);
        sxd.o(3, jArr3, jArr4);
        sxd.m(jArr3, jArr4, jArr3);
        sxd.o(6, jArr3, jArr4);
        sxd.m(jArr3, jArr4, jArr3);
        sxd.o(12, jArr3, jArr4);
        sxd.m(jArr3, jArr4, jArr3);
        sxd.o(24, jArr3, jArr4);
        sxd.m(jArr3, jArr4, jArr3);
        sxd.o(48, jArr3, jArr4);
        sxd.m(jArr3, jArr4, jArr3);
        sxd.o(96, jArr3, jArr4);
        sxd.m(jArr3, jArr4, jArr);
        return new ana(jArr);
    }

    @Override // defpackage.zof
    public final boolean v() {
        return mkf.t(this.d);
    }

    @Override // defpackage.zof
    public final boolean y() {
        return mkf.v(this.d);
    }

    @Override // defpackage.zof
    public final zof E() {
        return this;
    }

    public ana(long[] jArr) {
        this.d = jArr;
    }
}
