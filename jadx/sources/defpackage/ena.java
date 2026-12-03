package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class ena extends rg4 {
    public final long[] d;

    public ena(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 233) {
            oq3.n("x value invalid for SecT233FieldElement");
            throw null;
        }
        this.d = ukf.m(233, bigInteger);
    }

    @Override // defpackage.zof
    public final zof B(zof zofVar) {
        long[] jArr = new long[4];
        i0e.k(this.d, ((ena) zofVar).d, jArr);
        return new ena(jArr);
    }

    @Override // defpackage.zof
    public final zof C(zof zofVar, zof zofVar2, zof zofVar3) {
        return D(zofVar, zofVar2, zofVar3);
    }

    @Override // defpackage.zof
    public final zof D(zof zofVar, zof zofVar2, zof zofVar3) {
        long[] jArr = ((ena) zofVar).d;
        long[] jArr2 = ((ena) zofVar2).d;
        long[] jArr3 = ((ena) zofVar3).d;
        long[] jArr4 = new long[8];
        long[] jArr5 = new long[8];
        i0e.g(this.d, jArr, jArr5);
        i0e.d(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        i0e.g(jArr2, jArr3, jArr6);
        i0e.d(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[4];
        i0e.m(jArr4, jArr7);
        return new ena(jArr7);
    }

    @Override // defpackage.zof
    public final zof L() {
        long[] jArr = new long[4];
        long[] jArr2 = this.d;
        long jI = wwe.i(jArr2[0]);
        long jI2 = wwe.i(jArr2[1]);
        long j = (jI & 4294967295L) | (jI2 << 32);
        long j2 = (jI >>> 32) | (jI2 & (-4294967296L));
        long jI3 = wwe.i(jArr2[2]);
        int i = 3;
        long jI4 = wwe.i(jArr2[3]);
        long j3 = (4294967295L & jI3) | (jI4 << 32);
        long j4 = (jI3 >>> 32) | (jI4 & (-4294967296L));
        long j5 = j4 >>> 27;
        long j6 = j4 ^ ((j2 >>> 27) | (j4 << 37));
        long j7 = j2 ^ (j2 << 37);
        long[] jArr3 = new long[8];
        int[] iArr = {32, 117, 191};
        int i2 = 0;
        while (i2 < i) {
            int i3 = iArr[i2];
            int i4 = i3 >>> 6;
            int i5 = i3 & 63;
            jArr3[i4] = jArr3[i4] ^ (j7 << i5);
            int i6 = i4 + 1;
            int i7 = i;
            int i8 = -i5;
            jArr3[i6] = jArr3[i6] ^ ((j6 << i5) | (j7 >>> i8));
            int i9 = i4 + 2;
            jArr3[i9] = jArr3[i9] ^ ((j5 << i5) | (j6 >>> i8));
            int i10 = i4 + 3;
            jArr3[i10] = jArr3[i10] ^ (j5 >>> i8);
            i2++;
            i = i7;
        }
        i0e.m(jArr3, jArr);
        jArr[0] = jArr[0] ^ j;
        jArr[1] = jArr[1] ^ j3;
        return new ena(jArr);
    }

    @Override // defpackage.zof
    public final zof M() {
        long[] jArr = new long[4];
        i0e.n(this.d, jArr);
        return new ena(jArr);
    }

    @Override // defpackage.zof
    public final zof N(zof zofVar, zof zofVar2) {
        long[] jArr = ((ena) zofVar).d;
        long[] jArr2 = ((ena) zofVar2).d;
        long[] jArr3 = new long[8];
        long[] jArr4 = new long[8];
        wwe.b(4, this.d, jArr4);
        i0e.d(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        i0e.g(jArr, jArr2, jArr5);
        i0e.d(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[4];
        i0e.m(jArr3, jArr6);
        return new ena(jArr6);
    }

    @Override // defpackage.zof
    public final zof O(int i) {
        if (i < 1) {
            return this;
        }
        long[] jArr = new long[4];
        i0e.o(i, this.d, jArr);
        return new ena(jArr);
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
        long[] jArr = ((ena) zofVar).d;
        long[] jArr2 = this.d;
        return new ena(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr[3] ^ jArr2[3]});
    }

    @Override // defpackage.zof
    public final zof c() {
        long[] jArr = this.d;
        return new ena(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3]});
    }

    @Override // defpackage.rg4
    public final zof c0() {
        long[] jArr = new long[4];
        long[] jArr2 = new long[8];
        long[] jArr3 = this.d;
        mkf.l(jArr3, jArr);
        for (int i = 1; i < 233; i += 2) {
            wwe.b(4, jArr, jArr2);
            i0e.m(jArr2, jArr);
            wwe.b(4, jArr, jArr2);
            i0e.m(jArr2, jArr);
            jArr[0] = jArr[0] ^ jArr3[0];
            jArr[1] = jArr[1] ^ jArr3[1];
            jArr[2] = jArr[2] ^ jArr3[2];
            jArr[3] = jArr[3] ^ jArr3[3];
        }
        return new ena(jArr);
    }

    @Override // defpackage.rg4
    public final boolean d0() {
        return true;
    }

    @Override // defpackage.rg4
    public final int e0() {
        long[] jArr = this.d;
        return ((int) (jArr[0] ^ (jArr[2] >>> 31))) & 1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ena) {
            return mkf.o(this.d, ((ena) obj).d);
        }
        return false;
    }

    public final int hashCode() {
        return hrd.p(this.d, 4) ^ 2330074;
    }

    @Override // defpackage.zof
    public final zof m(zof zofVar) {
        return B(zofVar.u());
    }

    @Override // defpackage.zof
    public final int s() {
        return 233;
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
        i0e.n(jArr2, jArr3);
        i0e.k(jArr3, jArr2, jArr3);
        i0e.n(jArr3, jArr3);
        i0e.k(jArr3, jArr2, jArr3);
        i0e.o(3, jArr3, jArr4);
        i0e.k(jArr4, jArr3, jArr4);
        i0e.n(jArr4, jArr4);
        i0e.k(jArr4, jArr2, jArr4);
        i0e.o(7, jArr4, jArr3);
        i0e.k(jArr3, jArr4, jArr3);
        i0e.o(14, jArr3, jArr4);
        i0e.k(jArr4, jArr3, jArr4);
        i0e.n(jArr4, jArr4);
        i0e.k(jArr4, jArr2, jArr4);
        i0e.o(29, jArr4, jArr3);
        i0e.k(jArr3, jArr4, jArr3);
        i0e.o(58, jArr3, jArr4);
        i0e.k(jArr4, jArr3, jArr4);
        i0e.o(116, jArr4, jArr3);
        i0e.k(jArr3, jArr4, jArr3);
        i0e.n(jArr3, jArr);
        return new ena(jArr);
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

    public ena(long[] jArr) {
        this.d = jArr;
    }
}
