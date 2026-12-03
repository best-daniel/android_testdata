package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class ela extends sg4 {
    public static final BigInteger e = new BigInteger(1, xm5.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC73"));
    public final int[] d;

    public ela(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(e) >= 0) {
            oq3.n("x value invalid for SecP160R2FieldElement");
            throw null;
        }
        int[] iArrH = vjf.h(bigInteger);
        if (iArrH[4] == -1) {
            int[] iArr = vjf.a;
            if (vjf.j(iArrH, iArr)) {
                vjf.x(iArr, iArrH);
            }
        }
        this.d = iArrH;
    }

    @Override // defpackage.zof
    public final zof B(zof zofVar) {
        int[] iArr = new int[5];
        vjf.o(this.d, ((ela) zofVar).d, iArr);
        return new ela(iArr);
    }

    @Override // defpackage.zof
    public final zof E() {
        int[] iArr = new int[5];
        int[] iArr2 = this.d;
        int iK = ukf.k(iArr2, 5);
        int[] iArr3 = vjf.a;
        if (iK != 0) {
            vjf.w(iArr3, iArr3, iArr);
        } else {
            vjf.w(iArr3, iArr2, iArr);
        }
        return new ela(iArr);
    }

    @Override // defpackage.zof
    public final zof L() {
        int[] iArr = this.d;
        if (vjf.l(iArr) || vjf.k(iArr)) {
            return this;
        }
        int[] iArr2 = new int[5];
        vjf.t(iArr, iArr2);
        vjf.o(iArr2, iArr, iArr2);
        int[] iArr3 = new int[5];
        vjf.t(iArr2, iArr3);
        vjf.o(iArr3, iArr, iArr3);
        int[] iArr4 = new int[5];
        vjf.t(iArr3, iArr4);
        vjf.o(iArr4, iArr, iArr4);
        int[] iArr5 = new int[5];
        vjf.v(3, iArr4, iArr5);
        vjf.o(iArr5, iArr3, iArr5);
        vjf.v(7, iArr5, iArr4);
        vjf.o(iArr4, iArr5, iArr4);
        vjf.v(3, iArr4, iArr5);
        vjf.o(iArr5, iArr3, iArr5);
        int[] iArr6 = new int[5];
        vjf.v(14, iArr5, iArr6);
        vjf.o(iArr6, iArr4, iArr6);
        vjf.v(31, iArr6, iArr4);
        vjf.o(iArr4, iArr6, iArr4);
        vjf.v(62, iArr4, iArr6);
        vjf.o(iArr6, iArr4, iArr6);
        vjf.v(3, iArr6, iArr4);
        vjf.o(iArr4, iArr3, iArr4);
        vjf.v(18, iArr4, iArr4);
        vjf.o(iArr4, iArr5, iArr4);
        vjf.v(2, iArr4, iArr4);
        vjf.o(iArr4, iArr, iArr4);
        vjf.v(3, iArr4, iArr4);
        vjf.o(iArr4, iArr2, iArr4);
        vjf.v(6, iArr4, iArr4);
        vjf.o(iArr4, iArr3, iArr4);
        vjf.v(2, iArr4, iArr4);
        vjf.o(iArr4, iArr, iArr4);
        vjf.t(iArr4, iArr2);
        if (vjf.g(iArr, iArr2)) {
            return new ela(iArr4);
        }
        return null;
    }

    @Override // defpackage.zof
    public final zof M() {
        int[] iArr = new int[5];
        vjf.t(this.d, iArr);
        return new ela(iArr);
    }

    @Override // defpackage.zof
    public final zof Q(zof zofVar) {
        int[] iArr = new int[5];
        vjf.y(this.d, ((ela) zofVar).d, iArr);
        return new ela(iArr);
    }

    @Override // defpackage.zof
    public final boolean R() {
        return vjf.i(this.d) == 1;
    }

    @Override // defpackage.zof
    public final BigInteger S() {
        return vjf.z(this.d);
    }

    @Override // defpackage.zof
    public final zof a(zof zofVar) {
        int[] iArr = new int[5];
        if (vjf.a(this.d, ((ela) zofVar).d, iArr) != 0 || (iArr[4] == -1 && vjf.j(iArr, vjf.a))) {
            ukf.b(5, 21389, iArr);
        }
        return new ela(iArr);
    }

    @Override // defpackage.zof
    public final zof c() {
        int[] iArr = new int[5];
        if (ukf.q(5, this.d, iArr) != 0 || (iArr[4] == -1 && vjf.j(iArr, vjf.a))) {
            ukf.b(5, 21389, iArr);
        }
        return new ela(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ela) {
            return vjf.g(this.d, ((ela) obj).d);
        }
        return false;
    }

    public final int hashCode() {
        return hrd.o(this.d, 5) ^ e.hashCode();
    }

    @Override // defpackage.zof
    public final zof m(zof zofVar) {
        int[] iArr = new int[5];
        ajf.b(vjf.a, ((ela) zofVar).d, iArr);
        vjf.o(iArr, this.d, iArr);
        return new ela(iArr);
    }

    @Override // defpackage.zof
    public final void q(byte[] bArr, int i) {
        for (int i2 = 4; i2 >= 0; i2--) {
            eof.b(bArr, this.d[i2], ((4 - i2) << 2) + i);
        }
    }

    @Override // defpackage.zof
    public final int r() {
        return 20;
    }

    @Override // defpackage.zof
    public final int s() {
        return 160;
    }

    @Override // defpackage.zof
    public final zof u() {
        int[] iArr = new int[5];
        ajf.b(vjf.a, this.d, iArr);
        return new ela(iArr);
    }

    @Override // defpackage.zof
    public final boolean v() {
        return vjf.k(this.d);
    }

    @Override // defpackage.zof
    public final boolean y() {
        return vjf.l(this.d);
    }

    public ela(int[] iArr) {
        this.d = iArr;
    }
}
