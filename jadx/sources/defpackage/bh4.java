package defpackage;

import java.math.BigInteger;
import java.security.spec.ECField;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bh4 extends ECParameterSpec {
    public bh4(hg4 hg4Var, eh4 eh4Var, BigInteger bigInteger) {
        int[] iArr;
        ECField eCFieldF2m;
        g05 g05Var = hg4Var.a;
        if (g05Var.a() == 1) {
            eCFieldF2m = new ECFieldFp(g05Var.b());
        } else {
            int[] iArr2 = ((sd5) g05Var).b.a;
            int i = 0;
            if (iArr2 == null) {
                iArr = null;
            } else {
                iArr = new int[iArr2.length];
                System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            }
            int length = iArr.length;
            int i2 = length - 1;
            int i3 = length - 2;
            if (i3 < 0) {
                StringBuffer stringBuffer = new StringBuffer(1);
                stringBuffer.append(" > ");
                stringBuffer.append(i2);
                throw new IllegalArgumentException(stringBuffer.toString());
            }
            int[] iArr3 = new int[i3];
            if (iArr.length - 1 < i3) {
                System.arraycopy(iArr, 1, iArr3, 0, iArr.length - 1);
            } else {
                System.arraycopy(iArr, 1, iArr3, 0, i3);
            }
            int[] iArr4 = new int[i3];
            while (true) {
                i3--;
                if (i3 < 0) {
                    break;
                }
                iArr4[i3] = iArr3[i];
                i++;
            }
            eCFieldF2m = new ECFieldF2m(iArr2[iArr2.length - 1], iArr4);
        }
        EllipticCurve ellipticCurve = new EllipticCurve(eCFieldF2m, hg4Var.b.r(), hg4Var.c.r(), null);
        eh4 eh4VarI = eh4Var.i();
        if (!eh4VarI.g()) {
            oq3.j("point not in normal form");
            throw null;
        }
        BigInteger bigIntegerR = eh4VarI.b.r();
        if (eh4VarI.g()) {
            super(ellipticCurve, new ECPoint(bigIntegerR, eh4VarI.d().r()), bigInteger, 1);
        } else {
            oq3.j("point not in normal form");
            throw null;
        }
    }
}
