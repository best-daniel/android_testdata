package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c6f {
    public static final ee a = new ee("COMPLETING_ALREADY", 6);
    public static final ee b = new ee("COMPLETING_WAITING_CHILDREN", 6);
    public static final ee c = new ee("COMPLETING_RETRY", 6);
    public static final ee d = new ee("TOO_LATE_TO_CANCEL", 6);
    public static final ee e = new ee("SEALED", 6);
    public static final vm4 f = new vm4(false);
    public static final vm4 g = new vm4(true);

    public static final void a(ma5 ma5Var, Modifier modifier, uz6 uz6Var, kz6 kz6Var, Composer composer, int i, int i2) {
        int i3;
        uz6 uz6Var2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1055276397);
        int i4 = (qc5Var.i(ma5Var) ? 4 : 2) | i | (qc5Var.g(modifier) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
        } else {
            i3 = i4 | (qc5Var.g(uz6Var) ? 256 : 128);
        }
        int i6 = i3 | (qc5Var.g(kz6Var) ? 2048 : 1024);
        if (qc5Var.V(i6 & 1, (i6 & 1171) != 1170)) {
            uz6 uz6Var3 = i5 != 0 ? null : uz6Var;
            t6f.g(xse.k(-933153643, new jz6(uz6Var3, modifier, kz6Var, j.g(ma5Var, qc5Var), 0), qc5Var), qc5Var, 6);
            uz6Var2 = uz6Var3;
        } else {
            qc5Var.Y();
            uz6Var2 = uz6Var;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new gr0(ma5Var, modifier, uz6Var2, kz6Var, i, i2, 8);
        }
    }

    public static uv1 b(y28 y28Var) {
        y28Var.getClass();
        r28 r28Var = (r28) y28Var.a.get("chat-bubble-stagger");
        Map map = r28Var != null ? r28Var.c : cn4.a;
        Double d2 = (Double) map.get("base");
        double dDoubleValue = d2 != null ? d2.doubleValue() : 0.0d;
        Double d3 = (Double) map.get("per_char");
        double dDoubleValue2 = d3 != null ? d3.doubleValue() : 0.0d;
        Double d4 = (Double) map.get("min");
        double dDoubleValue3 = d4 != null ? d4.doubleValue() : 0.0d;
        Double d5 = (Double) map.get("max");
        return new uv1(dDoubleValue, dDoubleValue2, dDoubleValue3, d5 != null ? d5.doubleValue() : 0.0d);
    }

    public static byte[] c(byte[] bArr, int i, int i2) {
        MessageDigest messageDigest = (MessageDigest) gp4.e.a.z(d(i2));
        int digestLength = messageDigest.getDigestLength();
        byte[] bArr2 = new byte[i];
        int length = 0;
        for (int i3 = 0; i3 <= (i - 1) / digestLength; i3++) {
            messageDigest.reset();
            messageDigest.update(bArr);
            messageDigest.update(zve.i(4, BigInteger.valueOf(i3)));
            byte[] bArrDigest = messageDigest.digest();
            System.arraycopy(bArrDigest, 0, bArr2, length, Math.min(bArrDigest.length, i - length));
            length += bArrDigest.length;
        }
        return bArr2;
    }

    public static String d(int i) {
        int iB = hh3.B(i);
        if (iB == 0) {
            return "SHA-1";
        }
        if (iB == 1) {
            return "SHA-224";
        }
        if (iB == 2) {
            return "SHA-256";
        }
        if (iB == 3) {
            return "SHA-384";
        }
        if (iB == 4) {
            return "SHA-512";
        }
        throw new GeneralSecurityException("Unsupported hash ".concat(px3.v(i)));
    }

    public static final Object e(Object obj) {
        c76 c76Var = obj instanceof c76 ? (c76) obj : null;
        return c76Var != null ? c76Var.a : obj;
    }
}
