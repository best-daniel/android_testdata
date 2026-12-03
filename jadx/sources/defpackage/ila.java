package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class ila extends sg4 {
    public static final BigInteger e = new BigInteger(1, xm5.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFEE37"));
    public final int[] d;

    public ila(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(e) >= 0) {
            oq3.n("x value invalid for SecP192K1FieldElement");
            throw null;
        }
        int[] iArrN = xjf.n(bigInteger);
        if (iArrN[5] == -1) {
            int[] iArr = xjf.a;
            if (xjf.p(iArrN, iArr)) {
                xjf.G(iArr, iArrN);
            }
        }
        this.d = iArrN;
    }

    @Override // defpackage.zof
    public final zof B(zof zofVar) {
        int[] iArr = new int[6];
        xjf.v(this.d, ((ila) zofVar).d, iArr);
        return new ila(iArr);
    }

    @Override // defpackage.zof
    public final zof E() {
        int[] iArr = new int[6];
        int[] iArr2 = this.d;
        int iK = ukf.k(iArr2, 6);
        int[] iArr3 = xjf.a;
        if (iK != 0) {
            xjf.E(iArr3, iArr3, iArr);
        } else {
            xjf.E(iArr3, iArr2, iArr);
        }
        return new ila(iArr);
    }

    @Override // defpackage.zof
    public final zof L() {
        int[] iArr = this.d;
        if (xjf.r(iArr) || xjf.q(iArr)) {
            return this;
        }
        int[] iArr2 = new int[6];
        xjf.A(iArr, iArr2);
        xjf.v(iArr2, iArr, iArr2);
        int[] iArr3 = new int[6];
        xjf.A(iArr2, iArr3);
        xjf.v(iArr3, iArr, iArr3);
        int[] iArr4 = new int[6];
        xjf.C(3, iArr3, iArr4);
        xjf.v(iArr4, iArr3, iArr4);
        xjf.C(2, iArr4, iArr4);
        xjf.v(iArr4, iArr2, iArr4);
        xjf.C(8, iArr4, iArr2);
        xjf.v(iArr2, iArr4, iArr2);
        xjf.C(3, iArr2, iArr4);
        xjf.v(iArr4, iArr3, iArr4);
        int[] iArr5 = new int[6];
        xjf.C(16, iArr4, iArr5);
        xjf.v(iArr5, iArr2, iArr5);
        xjf.C(35, iArr5, iArr2);
        xjf.v(iArr2, iArr5, iArr2);
        xjf.C(70, iArr2, iArr5);
        xjf.v(iArr5, iArr2, iArr5);
        xjf.C(19, iArr5, iArr2);
        xjf.v(iArr2, iArr4, iArr2);
        xjf.C(20, iArr2, iArr2);
        xjf.v(iArr2, iArr4, iArr2);
        xjf.C(4, iArr2, iArr2);
        xjf.v(iArr2, iArr3, iArr2);
        xjf.C(6, iArr2, iArr2);
        xjf.v(iArr2, iArr3, iArr2);
        xjf.A(iArr2, iArr2);
        xjf.A(iArr2, iArr3);
        if (xjf.m(iArr, iArr3)) {
            return new ila(iArr2);
        }
        return null;
    }

    @Override // defpackage.zof
    public final zof M() {
        int[] iArr = new int[6];
        xjf.A(this.d, iArr);
        return new ila(iArr);
    }

    @Override // defpackage.zof
    public final zof Q(zof zofVar) {
        int[] iArr = new int[6];
        xjf.H(this.d, ((ila) zofVar).d, iArr);
        return new ila(iArr);
    }

    @Override // defpackage.zof
    public final boolean R() {
        return xjf.o(this.d) == 1;
    }

    @Override // defpackage.zof
    public final BigInteger S() {
        return xjf.I(this.d);
    }

    @Override // defpackage.zof
    public final zof a(zof zofVar) {
        int[] iArr = new int[6];
        if (xjf.e(this.d, ((ila) zofVar).d, iArr) != 0 || (iArr[5] == -1 && xjf.p(iArr, xjf.a))) {
            ukf.b(6, 4553, iArr);
        }
        return new ila(iArr);
    }

    @Override // defpackage.zof
    public final zof c() {
        int[] iArr = new int[6];
        if (ukf.q(6, this.d, iArr) != 0 || (iArr[5] == -1 && xjf.p(iArr, xjf.a))) {
            ukf.b(6, 4553, iArr);
        }
        return new ila(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ila) {
            return xjf.m(this.d, ((ila) obj).d);
        }
        return false;
    }

    public final int hashCode() {
        return hrd.o(this.d, 6) ^ e.hashCode();
    }

    @Override // defpackage.zof
    public final zof m(zof zofVar) {
        int[] iArr = new int[6];
        ajf.b(xjf.a, ((ila) zofVar).d, iArr);
        xjf.v(iArr, this.d, iArr);
        return new ila(iArr);
    }

    @Override // defpackage.zof
    public final void q(byte[] bArr, int i) {
        for (int i2 = 5; i2 >= 0; i2--) {
            eof.b(bArr, this.d[i2], ((5 - i2) << 2) + i);
        }
    }

    @Override // defpackage.zof
    public final int r() {
        return 24;
    }

    @Override // defpackage.zof
    public final int s() {
        return 192;
    }

    @Override // defpackage.zof
    public final zof u() {
        int[] iArr = new int[6];
        ajf.b(xjf.a, this.d, iArr);
        return new ila(iArr);
    }

    @Override // defpackage.zof
    public final boolean v() {
        return xjf.q(this.d);
    }

    @Override // defpackage.zof
    public final boolean y() {
        return xjf.r(this.d);
    }

    public ila(int[] iArr) {
        this.d = iArr;
    }
}
