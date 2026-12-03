package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i05 {
    public static final i99 a = new i99(BigInteger.valueOf(2));
    public static final i99 b = new i99(BigInteger.valueOf(3));

    public static sd5 a(int[] iArr) {
        if (iArr[0] != 0) {
            oq3.n("Irreducible polynomials in GF(2) must have constant term");
            return null;
        }
        for (int i = 1; i < iArr.length; i++) {
            if (iArr[i] <= iArr[i - 1]) {
                oq3.n("Polynomial exponents must be montonically increasing");
                return null;
            }
        }
        return new sd5(a, new xb5(iArr));
    }
}
