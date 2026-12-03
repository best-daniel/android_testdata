package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class ina extends rg4 {
    public final long[] d;

    public ina(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 239) {
            oq3.n("x value invalid for SecT239FieldElement");
            throw null;
        }
        this.d = ukf.m(239, bigInteger);
    }

    @Override // defpackage.zof
    public final zof B(zof zofVar) {
        long[] jArr = new long[4];
        n5e.n(this.d, ((ina) zofVar).d, jArr);
        return new ina(jArr);
    }

    @Override // defpackage.zof
    public final zof C(zof zofVar, zof zofVar2, zof zofVar3) {
        return D(zofVar, zofVar2, zofVar3);
    }

    @Override // defpackage.zof
    public final zof D(zof zofVar, zof zofVar2, zof zofVar3) {
        long[] jArr = ((ina) zofVar).d;
        long[] jArr2 = ((ina) zofVar2).d;
        long[] jArr3 = ((ina) zofVar3).d;
        long[] jArr4 = new long[8];
        long[] jArr5 = new long[8];
        n5e.g(this.d, jArr, jArr5);
        n5e.a(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        n5e.g(jArr2, jArr3, jArr6);
        n5e.a(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[4];
        n5e.o(jArr4, jArr7);
        return new ina(jArr7);
    }

    @Override // defpackage.zof
    public final zof L() {
        long[] jArr = new long[4];
        long[] jArr2 = this.d;
        boolean z = false;
        long jI = wwe.i(jArr2[0]);
        boolean z2 = true;
        long jI2 = wwe.i(jArr2[1]);
        long j = (jI & 4294967295L) | (jI2 << 32);
        long j2 = (jI >>> 32) | (jI2 & (-4294967296L));
        long jI3 = wwe.i(jArr2[2]);
        long jI4 = wwe.i(jArr2[3]);
        long j3 = (jI3 & 4294967295L) | (jI4 << 32);
        long j4 = (jI3 >>> 32) | (jI4 & (-4294967296L));
        long j5 = j4 >>> 49;
        long j6 = (j2 >>> 49) | (j4 << 15);
        long j7 = j4 ^ (j2 << 15);
        long[] jArr3 = new long[8];
        int[] iArr = {39, 120};
        int i = 0;
        while (i < 2) {
            int i2 = iArr[i];
            int i3 = i2 >>> 6;
            boolean z3 = z;
            int i4 = i2 & 63;
            jArr3[i3] = jArr3[i3] ^ (j2 << i4);
            int i5 = i3 + 1;
            boolean z4 = z2;
            int i6 = -i4;
            jArr3[i5] = jArr3[i5] ^ ((j7 << i4) | (j2 >>> i6));
            int i7 = i3 + 2;
            jArr3[i7] = jArr3[i7] ^ ((j6 << i4) | (j7 >>> i6));
            int i8 = i3 + 3;
            jArr3[i8] = jArr3[i8] ^ ((j5 << i4) | (j6 >>> i6));
            int i9 = i3 + 4;
            jArr3[i9] = jArr3[i9] ^ (j5 >>> i6);
            i++;
            z = z3;
            z2 = z4;
        }
        boolean z5 = z;
        boolean z6 = z2;
        n5e.o(jArr3, jArr);
        jArr[z5 ? 1 : 0] = jArr[z5 ? 1 : 0] ^ j;
        jArr[z6 ? 1 : 0] = jArr[z6 ? 1 : 0] ^ j3;
        return new ina(jArr);
    }

    @Override // defpackage.zof
    public final zof M() {
        long[] jArr = new long[4];
        n5e.p(this.d, jArr);
        return new ina(jArr);
    }

    @Override // defpackage.zof
    public final zof N(zof zofVar, zof zofVar2) {
        long[] jArr = ((ina) zofVar).d;
        long[] jArr2 = ((ina) zofVar2).d;
        long[] jArr3 = new long[8];
        long[] jArr4 = new long[8];
        wwe.b(4, this.d, jArr4);
        n5e.a(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        n5e.g(jArr, jArr2, jArr5);
        n5e.a(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[4];
        n5e.o(jArr3, jArr6);
        return new ina(jArr6);
    }

    @Override // defpackage.zof
    public final zof O(int i) {
        if (i < 1) {
            return this;
        }
        long[] jArr = new long[4];
        n5e.q(i, this.d, jArr);
        return new ina(jArr);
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
        long[] jArr = ((ina) zofVar).d;
        long[] jArr2 = this.d;
        return new ina(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr[3] ^ jArr2[3]});
    }

    @Override // defpackage.zof
    public final zof c() {
        long[] jArr = this.d;
        return new ina(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3]});
    }

    @Override // defpackage.rg4
    public final zof c0() {
        long[] jArr = new long[4];
        long[] jArr2 = new long[8];
        long[] jArr3 = this.d;
        mkf.l(jArr3, jArr);
        for (int i = 1; i < 239; i += 2) {
            wwe.b(4, jArr, jArr2);
            n5e.o(jArr2, jArr);
            wwe.b(4, jArr, jArr2);
            n5e.o(jArr2, jArr);
            jArr[0] = jArr[0] ^ jArr3[0];
            jArr[1] = jArr[1] ^ jArr3[1];
            jArr[2] = jArr[2] ^ jArr3[2];
            jArr[3] = jArr[3] ^ jArr3[3];
        }
        return new ina(jArr);
    }

    @Override // defpackage.rg4
    public final boolean d0() {
        return true;
    }

    @Override // defpackage.rg4
    public final int e0() {
        long[] jArr = this.d;
        return ((int) ((jArr[0] ^ (jArr[1] >>> 17)) ^ (jArr[2] >>> 34))) & 1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ina) {
            return mkf.o(this.d, ((ina) obj).d);
        }
        return false;
    }

    public final int hashCode() {
        return hrd.p(this.d, 4) ^ 23900158;
    }

    @Override // defpackage.zof
    public final zof m(zof zofVar) {
        return B(zofVar.u());
    }

    @Override // defpackage.zof
    public final int s() {
        return 239;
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
        n5e.p(jArr2, jArr3);
        n5e.n(jArr3, jArr2, jArr3);
        n5e.p(jArr3, jArr3);
        n5e.n(jArr3, jArr2, jArr3);
        n5e.q(3, jArr3, jArr4);
        n5e.n(jArr4, jArr3, jArr4);
        n5e.p(jArr4, jArr4);
        n5e.n(jArr4, jArr2, jArr4);
        n5e.q(7, jArr4, jArr3);
        n5e.n(jArr3, jArr4, jArr3);
        n5e.q(14, jArr3, jArr4);
        n5e.n(jArr4, jArr3, jArr4);
        n5e.p(jArr4, jArr4);
        n5e.n(jArr4, jArr2, jArr4);
        n5e.q(29, jArr4, jArr3);
        n5e.n(jArr3, jArr4, jArr3);
        n5e.p(jArr3, jArr3);
        n5e.n(jArr3, jArr2, jArr3);
        n5e.q(59, jArr3, jArr4);
        n5e.n(jArr4, jArr3, jArr4);
        n5e.p(jArr4, jArr4);
        n5e.n(jArr4, jArr2, jArr4);
        n5e.q(119, jArr4, jArr3);
        n5e.n(jArr3, jArr4, jArr3);
        n5e.p(jArr3, jArr);
        return new ina(jArr);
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

    public ina(long[] jArr) {
        this.d = jArr;
    }
}
