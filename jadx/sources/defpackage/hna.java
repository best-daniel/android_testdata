package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hna extends yof {
    public long[] f;

    public hna(long[] jArr) {
        this.f = jArr;
    }

    @Override // defpackage.yof
    public final yof a(yof yofVar) {
        long[] jArr = this.f;
        long[] jArr2 = ((hna) yofVar).f;
        return new hna(new long[]{jArr[0] ^ jArr2[0], jArr[1] ^ jArr2[1], jArr[2] ^ jArr2[2], jArr2[3] ^ jArr[3]});
    }

    @Override // defpackage.yof
    public final yof b() {
        long[] jArr = this.f;
        return new hna(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3]});
    }

    @Override // defpackage.yof
    public final yof d(yof yofVar) {
        return i(yofVar.f());
    }

    @Override // defpackage.yof
    public final int e() {
        return 239;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hna) {
            return jkf.g(this.f, ((hna) obj).f);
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
        u0e.r(jArr2, jArr3);
        u0e.o(jArr3, jArr2, jArr3);
        u0e.r(jArr3, jArr3);
        u0e.o(jArr3, jArr2, jArr3);
        u0e.s(3, jArr3, jArr4);
        u0e.o(jArr4, jArr3, jArr4);
        u0e.r(jArr4, jArr4);
        u0e.o(jArr4, jArr2, jArr4);
        u0e.s(7, jArr4, jArr3);
        u0e.o(jArr3, jArr4, jArr3);
        u0e.s(14, jArr3, jArr4);
        u0e.o(jArr4, jArr3, jArr4);
        u0e.r(jArr4, jArr4);
        u0e.o(jArr4, jArr2, jArr4);
        u0e.s(29, jArr4, jArr3);
        u0e.o(jArr3, jArr4, jArr3);
        u0e.r(jArr3, jArr3);
        u0e.o(jArr3, jArr2, jArr3);
        u0e.s(59, jArr3, jArr4);
        u0e.o(jArr4, jArr3, jArr4);
        u0e.r(jArr4, jArr4);
        u0e.o(jArr4, jArr2, jArr4);
        u0e.s(119, jArr4, jArr3);
        u0e.o(jArr3, jArr4, jArr3);
        u0e.r(jArr3, jArr);
        return new hna(jArr);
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
        return rqd.d(this.f, 4) ^ 23900158;
    }

    @Override // defpackage.yof
    public final yof i(yof yofVar) {
        long[] jArr = new long[4];
        u0e.o(this.f, ((hna) yofVar).f, jArr);
        return new hna(jArr);
    }

    @Override // defpackage.yof
    public final yof j(yof yofVar, yof yofVar2, yof yofVar3) {
        return k(yofVar, yofVar2, yofVar3);
    }

    @Override // defpackage.yof
    public final yof k(yof yofVar, yof yofVar2, yof yofVar3) {
        long[] jArr = this.f;
        long[] jArr2 = ((hna) yofVar).f;
        long[] jArr3 = ((hna) yofVar2).f;
        long[] jArr4 = ((hna) yofVar3).f;
        long[] jArr5 = new long[8];
        long[] jArr6 = new long[8];
        u0e.l(jArr, jArr2, jArr6);
        u0e.g(jArr5, jArr6, jArr5);
        long[] jArr7 = new long[8];
        u0e.l(jArr3, jArr4, jArr7);
        u0e.g(jArr5, jArr7, jArr5);
        long[] jArr8 = new long[4];
        u0e.p(jArr5, jArr8);
        return new hna(jArr8);
    }

    @Override // defpackage.yof
    public final yof m() {
        long[] jArr = new long[4];
        long[] jArr2 = this.f;
        boolean z = false;
        long jN = twe.n(jArr2[0]);
        boolean z2 = true;
        long jN2 = twe.n(jArr2[1]);
        long j = (jN & 4294967295L) | (jN2 << 32);
        long j2 = (jN >>> 32) | (jN2 & (-4294967296L));
        long jN3 = twe.n(jArr2[2]);
        long jN4 = twe.n(jArr2[3]);
        long j3 = (jN3 & 4294967295L) | (jN4 << 32);
        long j4 = (jN3 >>> 32) | (jN4 & (-4294967296L));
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
        u0e.p(jArr3, jArr);
        jArr[z5 ? 1 : 0] = jArr[z5 ? 1 : 0] ^ j;
        jArr[z6 ? 1 : 0] = jArr[z6 ? 1 : 0] ^ j3;
        return new hna(jArr);
    }

    @Override // defpackage.yof
    public final yof n() {
        long[] jArr = new long[4];
        u0e.r(this.f, jArr);
        return new hna(jArr);
    }

    @Override // defpackage.yof
    public final yof o(yof yofVar, yof yofVar2) {
        long[] jArr = this.f;
        long[] jArr2 = ((hna) yofVar).f;
        long[] jArr3 = ((hna) yofVar2).f;
        long[] jArr4 = new long[8];
        long[] jArr5 = new long[8];
        u0e.n(jArr, jArr5);
        u0e.g(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        u0e.l(jArr2, jArr3, jArr6);
        u0e.g(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[4];
        u0e.p(jArr4, jArr7);
        return new hna(jArr7);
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
}
