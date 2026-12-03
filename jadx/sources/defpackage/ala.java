package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class ala extends sg4 {
    public static final BigInteger e = new BigInteger(1, xm5.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFF"));
    public final int[] d;

    public ala(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(e) >= 0) {
            oq3.n("x value invalid for SecP160R1FieldElement");
            throw null;
        }
        int[] iArrH = vjf.h(bigInteger);
        if (iArrH[4] == -1) {
            int[] iArr = tjf.a;
            if (vjf.j(iArrH, iArr)) {
                vjf.x(iArr, iArrH);
            }
        }
        this.d = iArrH;
    }

    @Override // defpackage.zof
    public final zof B(zof zofVar) {
        int[] iArr = new int[5];
        tjf.j(this.d, ((ala) zofVar).d, iArr);
        return new ala(iArr);
    }

    @Override // defpackage.zof
    public final zof E() {
        int[] iArr = new int[5];
        int[] iArr2 = this.d;
        int iK = ukf.k(iArr2, 5);
        int[] iArr3 = tjf.a;
        if (iK != 0) {
            vjf.w(iArr3, iArr3, iArr);
        } else {
            vjf.w(iArr3, iArr2, iArr);
        }
        return new ala(iArr);
    }

    @Override // defpackage.zof
    public final zof L() {
        int[] iArr = this.d;
        if (vjf.l(iArr) || vjf.k(iArr)) {
            return this;
        }
        int[] iArr2 = new int[5];
        tjf.n(iArr, iArr2);
        tjf.j(iArr2, iArr, iArr2);
        int[] iArr3 = new int[5];
        tjf.p(2, iArr2, iArr3);
        tjf.j(iArr3, iArr2, iArr3);
        tjf.p(4, iArr3, iArr2);
        tjf.j(iArr2, iArr3, iArr2);
        tjf.p(8, iArr2, iArr3);
        tjf.j(iArr3, iArr2, iArr3);
        tjf.p(16, iArr3, iArr2);
        tjf.j(iArr2, iArr3, iArr2);
        tjf.p(32, iArr2, iArr3);
        tjf.j(iArr3, iArr2, iArr3);
        tjf.p(64, iArr3, iArr2);
        tjf.j(iArr2, iArr3, iArr2);
        tjf.n(iArr2, iArr3);
        tjf.j(iArr3, iArr, iArr3);
        tjf.p(29, iArr3, iArr3);
        tjf.n(iArr3, iArr2);
        if (vjf.g(iArr, iArr2)) {
            return new ala(iArr3);
        }
        return null;
    }

    @Override // defpackage.zof
    public final zof M() {
        int[] iArr = new int[5];
        tjf.n(this.d, iArr);
        return new ala(iArr);
    }

    @Override // defpackage.zof
    public final zof Q(zof zofVar) {
        int[] iArr = new int[5];
        tjf.r(this.d, ((ala) zofVar).d, iArr);
        return new ala(iArr);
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
        if (vjf.a(this.d, ((ala) zofVar).d, iArr) != 0 || (iArr[4] == -1 && vjf.j(iArr, tjf.a))) {
            ukf.h(5, -2147483647, iArr);
        }
        return new ala(iArr);
    }

    @Override // defpackage.zof
    public final zof c() {
        int[] iArr = new int[5];
        if (ukf.q(5, this.d, iArr) != 0 || (iArr[4] == -1 && vjf.j(iArr, tjf.a))) {
            ukf.h(5, -2147483647, iArr);
        }
        return new ala(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ala) {
            return vjf.g(this.d, ((ala) obj).d);
        }
        return false;
    }

    public final int hashCode() {
        return hrd.o(this.d, 5) ^ e.hashCode();
    }

    @Override // defpackage.zof
    public final zof m(zof zofVar) {
        int[] iArr = new int[5];
        ajf.b(tjf.a, ((ala) zofVar).d, iArr);
        tjf.j(iArr, this.d, iArr);
        return new ala(iArr);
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
        ajf.b(tjf.a, this.d, iArr);
        return new ala(iArr);
    }

    @Override // defpackage.zof
    public final boolean v() {
        return vjf.k(this.d);
    }

    @Override // defpackage.zof
    public final boolean y() {
        return vjf.l(this.d);
    }

    public ala(int[] iArr) {
        this.d = iArr;
    }
}
