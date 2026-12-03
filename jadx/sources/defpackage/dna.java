package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dna extends yof {
    public final long[] f;

    public dna(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 233) {
            oq3.n("x value invalid for SecT233FieldElement");
            throw null;
        }
        long[] jArrI = jkf.i(bigInteger);
        long j = jArrI[3];
        long j2 = j >>> 41;
        jArrI[0] = jArrI[0] ^ j2;
        jArrI[1] = (j2 << 10) ^ jArrI[1];
        jArrI[3] = j & 2199023255551L;
        this.f = jArrI;
    }

    @Override // defpackage.yof
    public final yof a(yof yofVar) {
        long[] jArr = ((dna) yofVar).f;
        long[] jArr2 = this.f;
        return new dna(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr[3] ^ jArr2[3]});
    }

    @Override // defpackage.yof
    public final yof b() {
        long[] jArr = this.f;
        return new dna(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3]});
    }

    @Override // defpackage.yof
    public final yof d(yof yofVar) {
        return i(yofVar.f());
    }

    @Override // defpackage.yof
    public final int e() {
        return 233;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dna) {
            return jkf.g(this.f, ((dna) obj).f);
        }
        return false;
    }

    @Override // defpackage.yof
    public final yof f() {
        long[] jArr = new long[4];
        long[] jArr2 = this.f;
        if (jkf.p(jArr2)) {
            g8a.p();
            return null;
        }
        long[] jArr3 = new long[4];
        long[] jArr4 = new long[4];
        eyd.k(jArr2, jArr3);
        eyd.i(jArr3, jArr2, jArr3);
        eyd.k(jArr3, jArr3);
        eyd.i(jArr3, jArr2, jArr3);
        eyd.l(3, jArr3, jArr4);
        eyd.i(jArr4, jArr3, jArr4);
        eyd.k(jArr4, jArr4);
        eyd.i(jArr4, jArr2, jArr4);
        eyd.l(7, jArr4, jArr3);
        eyd.i(jArr3, jArr4, jArr3);
        eyd.l(14, jArr3, jArr4);
        eyd.i(jArr4, jArr3, jArr4);
        eyd.k(jArr4, jArr4);
        eyd.i(jArr4, jArr2, jArr4);
        eyd.l(29, jArr4, jArr3);
        eyd.i(jArr3, jArr4, jArr3);
        eyd.l(58, jArr3, jArr4);
        eyd.i(jArr4, jArr3, jArr4);
        eyd.l(116, jArr4, jArr3);
        eyd.i(jArr3, jArr4, jArr3);
        eyd.k(jArr3, jArr);
        return new dna(jArr);
    }

    @Override // defpackage.yof
    public final boolean g() {
        return jkf.n(this.f);
    }

    @Override // defpackage.yof
    public final boolean h() {
        return jkf.p(this.f);
    }

    public final int hashCode() {
        return rqd.d(this.f, 4) ^ 2330074;
    }

    @Override // defpackage.yof
    public final yof i(yof yofVar) {
        long[] jArr = new long[4];
        eyd.i(this.f, ((dna) yofVar).f, jArr);
        return new dna(jArr);
    }

    @Override // defpackage.yof
    public final yof j(yof yofVar, yof yofVar2, yof yofVar3) {
        return k(yofVar, yofVar2, yofVar3);
    }

    @Override // defpackage.yof
    public final yof k(yof yofVar, yof yofVar2, yof yofVar3) {
        long[] jArr = ((dna) yofVar).f;
        long[] jArr2 = ((dna) yofVar2).f;
        long[] jArr3 = ((dna) yofVar3).f;
        long[] jArr4 = new long[8];
        long[] jArr5 = new long[8];
        eyd.f(this.f, jArr, jArr5);
        eyd.c(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        eyd.f(jArr2, jArr3, jArr6);
        eyd.c(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[4];
        eyd.j(jArr4, jArr7);
        return new dna(jArr7);
    }

    @Override // defpackage.yof
    public final yof m() {
        long[] jArr = new long[4];
        long[] jArr2 = this.f;
        long jN = twe.n(jArr2[0]);
        long jN2 = twe.n(jArr2[1]);
        long j = (jN & 4294967295L) | (jN2 << 32);
        long j2 = (jN >>> 32) | (jN2 & (-4294967296L));
        long jN3 = twe.n(jArr2[2]);
        int i = 3;
        long jN4 = twe.n(jArr2[3]);
        long j3 = (4294967295L & jN3) | (jN4 << 32);
        long j4 = (jN3 >>> 32) | (jN4 & (-4294967296L));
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
        eyd.j(jArr3, jArr);
        jArr[0] = jArr[0] ^ j;
        jArr[1] = jArr[1] ^ j3;
        return new dna(jArr);
    }

    @Override // defpackage.yof
    public final yof n() {
        long[] jArr = new long[4];
        eyd.k(this.f, jArr);
        return new dna(jArr);
    }

    @Override // defpackage.yof
    public final yof o(yof yofVar, yof yofVar2) {
        long[] jArr = ((dna) yofVar).f;
        long[] jArr2 = ((dna) yofVar2).f;
        long[] jArr3 = new long[8];
        long[] jArr4 = new long[8];
        eyd.h(this.f, jArr4);
        eyd.c(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        eyd.f(jArr, jArr2, jArr5);
        eyd.c(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[4];
        eyd.j(jArr3, jArr6);
        return new dna(jArr6);
    }

    @Override // defpackage.yof
    public final yof p(yof yofVar) {
        return a(yofVar);
    }

    @Override // defpackage.yof
    public final boolean q() {
        return (this.f[0] & 1) != 0;
    }

    @Override // defpackage.yof
    public final BigInteger r() {
        return jkf.F(this.f);
    }

    @Override // defpackage.yof
    public final yof l() {
        return this;
    }

    public dna(long[] jArr) {
        this.f = jArr;
    }
}
