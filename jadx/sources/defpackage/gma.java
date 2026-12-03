package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class gma extends sg4 {
    public static final BigInteger e = new BigInteger(1, xm5.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFF"));
    public final int[] d;

    public gma(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(e) >= 0) {
            oq3.n("x value invalid for SecP384R1FieldElement");
            throw null;
        }
        int[] iArrL = ukf.l(384, bigInteger);
        if (iArrL[11] == -1) {
            int[] iArr = ukf.a;
            if (ukf.p(12, iArrL, iArr)) {
                ukf.G(12, iArr, iArrL);
            }
        }
        this.d = iArrL;
    }

    @Override // defpackage.zof
    public final zof B(zof zofVar) {
        int[] iArr = new int[12];
        int[] iArr2 = new int[24];
        qkf.h(this.d, ((gma) zofVar).d, iArr2);
        ukf.x(iArr2, iArr);
        return new gma(iArr);
    }

    @Override // defpackage.zof
    public final zof E() {
        int[] iArr = new int[12];
        int[] iArr2 = this.d;
        int iK = ukf.k(iArr2, 12);
        int[] iArr3 = ukf.a;
        if (iK != 0) {
            ukf.D(12, iArr3, iArr3, iArr);
        } else {
            ukf.D(12, iArr3, iArr2, iArr);
        }
        return new gma(iArr);
    }

    @Override // defpackage.zof
    public final zof L() {
        int[] iArr = this.d;
        if (ukf.v(iArr, 12) || ukf.u(iArr, 12)) {
            return this;
        }
        int[] iArr2 = new int[24];
        int[] iArr3 = new int[12];
        int[] iArr4 = new int[12];
        int[] iArr5 = new int[12];
        int[] iArr6 = new int[12];
        qkf.k(iArr, iArr2);
        ukf.x(iArr2, iArr3);
        qkf.h(iArr3, iArr, iArr2);
        ukf.x(iArr2, iArr3);
        ukf.C(2, iArr3, iArr4, iArr2);
        qkf.h(iArr4, iArr3, iArr2);
        ukf.x(iArr2, iArr4);
        qkf.k(iArr4, iArr2);
        ukf.x(iArr2, iArr4);
        qkf.h(iArr4, iArr, iArr2);
        ukf.x(iArr2, iArr4);
        ukf.C(5, iArr4, iArr5, iArr2);
        qkf.h(iArr5, iArr4, iArr2);
        ukf.x(iArr2, iArr5);
        ukf.C(5, iArr5, iArr6, iArr2);
        qkf.h(iArr6, iArr4, iArr2);
        ukf.x(iArr2, iArr6);
        ukf.C(15, iArr6, iArr4, iArr2);
        qkf.h(iArr4, iArr6, iArr2);
        ukf.x(iArr2, iArr4);
        ukf.C(2, iArr4, iArr5, iArr2);
        qkf.h(iArr3, iArr5, iArr2);
        ukf.x(iArr2, iArr3);
        ukf.C(28, iArr5, iArr5, iArr2);
        qkf.h(iArr4, iArr5, iArr2);
        ukf.x(iArr2, iArr4);
        ukf.C(60, iArr4, iArr5, iArr2);
        qkf.h(iArr5, iArr4, iArr2);
        ukf.x(iArr2, iArr5);
        ukf.C(120, iArr5, iArr4, iArr2);
        qkf.h(iArr4, iArr5, iArr2);
        ukf.x(iArr2, iArr4);
        ukf.C(15, iArr4, iArr4, iArr2);
        qkf.h(iArr4, iArr6, iArr2);
        ukf.x(iArr2, iArr4);
        ukf.C(33, iArr4, iArr4, iArr2);
        qkf.h(iArr4, iArr3, iArr2);
        ukf.x(iArr2, iArr4);
        ukf.C(64, iArr4, iArr4, iArr2);
        qkf.h(iArr4, iArr, iArr2);
        ukf.x(iArr2, iArr4);
        ukf.C(30, iArr4, iArr3, iArr2);
        qkf.k(iArr3, iArr2);
        ukf.x(iArr2, iArr4);
        if (ukf.j(12, iArr, iArr4)) {
            return new gma(iArr3);
        }
        return null;
    }

    @Override // defpackage.zof
    public final zof M() {
        int[] iArr = new int[12];
        int[] iArr2 = new int[24];
        qkf.k(this.d, iArr2);
        ukf.x(iArr2, iArr);
        return new gma(iArr);
    }

    @Override // defpackage.zof
    public final zof Q(zof zofVar) {
        int[] iArr = new int[12];
        ukf.H(this.d, ((gma) zofVar).d, iArr);
        return new gma(iArr);
    }

    @Override // defpackage.zof
    public final boolean R() {
        return ukf.n(this.d) == 1;
    }

    @Override // defpackage.zof
    public final BigInteger S() {
        return ukf.I(this.d, 12);
    }

    @Override // defpackage.zof
    public final zof a(zof zofVar) {
        int[] iArr = new int[12];
        if (ukf.a(12, this.d, ((gma) zofVar).d, iArr) != 0 || (iArr[11] == -1 && ukf.p(12, iArr, ukf.a))) {
            ukf.d(iArr);
        }
        return new gma(iArr);
    }

    @Override // defpackage.zof
    public final zof c() {
        int[] iArr = new int[12];
        if (ukf.q(12, this.d, iArr) != 0 || (iArr[11] == -1 && ukf.p(12, iArr, ukf.a))) {
            ukf.d(iArr);
        }
        return new gma(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gma) {
            return ukf.j(12, this.d, ((gma) obj).d);
        }
        return false;
    }

    public final int hashCode() {
        return hrd.o(this.d, 12) ^ e.hashCode();
    }

    @Override // defpackage.zof
    public final zof m(zof zofVar) {
        int[] iArr = new int[12];
        ajf.b(ukf.a, ((gma) zofVar).d, iArr);
        int[] iArr2 = new int[24];
        qkf.h(iArr, this.d, iArr2);
        ukf.x(iArr2, iArr);
        return new gma(iArr);
    }

    @Override // defpackage.zof
    public final void q(byte[] bArr, int i) {
        for (int i2 = 11; i2 >= 0; i2--) {
            eof.b(bArr, this.d[i2], ((11 - i2) << 2) + i);
        }
    }

    @Override // defpackage.zof
    public final int r() {
        return 48;
    }

    @Override // defpackage.zof
    public final int s() {
        return 384;
    }

    @Override // defpackage.zof
    public final zof u() {
        int[] iArr = new int[12];
        ajf.b(ukf.a, this.d, iArr);
        return new gma(iArr);
    }

    @Override // defpackage.zof
    public final boolean v() {
        return ukf.u(this.d, 12);
    }

    @Override // defpackage.zof
    public final boolean y() {
        return ukf.v(this.d, 12);
    }

    public gma(int[] iArr) {
        this.d = iArr;
    }
}
