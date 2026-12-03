package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class iff {
    public static gff a;

    public static final void a(z80 z80Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1748982823);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(z80Var) : qc5Var.i(z80Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (qc5Var.V(i2 & 1, (i2 & 3) != 2)) {
            Modifier modifier = z80Var.f;
            r28 r28Var = ipb.a;
            i1f.a(qc5Var, modifier.e(ipb.d(z80Var.b, z80Var.c, z80Var.d.c, null, null, null, null, null, null, qc5Var, 0, 1016)).e(m8b.c));
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new og5(z80Var, i, 16);
        }
    }

    public static sv b(os8 os8Var) {
        String str;
        int iM = os8Var.m();
        if (os8Var.m() != 1684108385) {
            q8f.B("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iM2 = os8Var.m();
        byte[] bArr = vy0.a;
        int i = iM2 & 16777215;
        if (i == 13) {
            str = "image/jpeg";
        } else {
            str = i == 14 ? "image/png" : null;
        }
        if (str == null) {
            hh3.w(i, "Unrecognized cover art flags: ", "MetadataUtil");
            return null;
        }
        os8Var.N(4);
        int i2 = iM - 16;
        byte[] bArr2 = new byte[i2];
        os8Var.k(bArr2, 0, i2);
        return new sv(3, str, null, bArr2);
    }

    public static y3c c(int i, os8 os8Var, String str) {
        int iM = os8Var.m();
        if (os8Var.m() == 1684108385 && iM >= 22) {
            os8Var.N(10);
            int iG = os8Var.G();
            if (iG > 0) {
                String strJ = oe9.j(iG, "");
                int iG2 = os8Var.G();
                if (iG2 > 0) {
                    strJ = strJ + "/" + iG2;
                }
                return new y3c(str, null, b66.u(strJ));
            }
        }
        q8f.B("MetadataUtil", "Failed to parse index/count attribute: ".concat(a21.f(i)));
        return null;
    }

    public static int d(os8 os8Var) {
        int iM = os8Var.m();
        if (os8Var.m() == 1684108385) {
            os8Var.N(8);
            int i = iM - 16;
            if (i == 1) {
                return os8Var.z();
            }
            if (i == 2) {
                return os8Var.G();
            }
            if (i == 3) {
                return os8Var.C();
            }
            if (i == 4 && (os8Var.j() & 128) == 0) {
                return os8Var.D();
            }
        }
        q8f.B("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static u16 e(int i, String str, os8 os8Var, boolean z, boolean z2) {
        int iD = d(os8Var);
        if (z2) {
            iD = Math.min(1, iD);
        }
        if (iD >= 0) {
            return z ? new y3c(str, null, b66.u(Integer.toString(iD))) : new ax2("und", str, Integer.toString(iD));
        }
        q8f.B("MetadataUtil", "Failed to parse uint8 attribute: ".concat(a21.f(i)));
        return null;
    }

    public static y3c f(int i, os8 os8Var, String str) {
        int iM = os8Var.m();
        if (os8Var.m() == 1684108385) {
            os8Var.N(8);
            return new y3c(str, null, b66.u(os8Var.v(iM - 16)));
        }
        q8f.B("MetadataUtil", "Failed to parse text attribute: ".concat(a21.f(i)));
        return null;
    }

    public static void g(int i, zx7 zx7Var, e75 e75Var, zx7 zx7Var2, zx7... zx7VarArr) {
        if (zx7Var2 == null) {
            zx7Var2 = new zx7(new xx7[0]);
        }
        if (zx7Var != null) {
            x56 x56VarO = b66.o();
            for (xx7 xx7Var : zx7Var.a) {
                if (es7.class.isAssignableFrom(xx7Var.getClass())) {
                    x56VarO.b((xx7) es7.class.cast(xx7Var));
                }
            }
            f45 f45VarListIterator = x56VarO.g().listIterator(0);
            while (f45VarListIterator.hasNext()) {
                es7 es7Var = (es7) f45VarListIterator.next();
                if (!es7Var.a.equals("com.android.capture.fps") || i == 2) {
                    zx7Var2 = zx7Var2.a(es7Var);
                }
            }
        }
        for (zx7 zx7Var3 : zx7VarArr) {
            zx7Var2 = zx7Var2.b(zx7Var3);
        }
        if (zx7Var2.a.length > 0) {
            e75Var.l = zx7Var2;
        }
    }

    public static final igc h(String str) {
        int i;
        g5f.b(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt < '0') {
            i = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i = 0;
        }
        int iDivideUnsigned = 119304647;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i2, iDivideUnsigned) > 0) {
                if (iDivideUnsigned != 119304647) {
                    return null;
                }
                iDivideUnsigned = Integer.divideUnsigned(-1, 10);
                if (Integer.compareUnsigned(i2, iDivideUnsigned) > 0) {
                    return null;
                }
            }
            int i3 = i2 * 10;
            int i4 = iDigit + i3;
            if (Integer.compareUnsigned(i4, i3) < 0) {
                return null;
            }
            i++;
            i2 = i4;
        }
        return new igc(i2);
    }

    public static final ngc i(String str) {
        str.getClass();
        g5f.b(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt < '0') {
            i = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long j = 0;
        long jDivideUnsigned = 512409557603043100L;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Long.compareUnsigned(j, jDivideUnsigned) > 0) {
                if (jDivideUnsigned != 512409557603043100L) {
                    return null;
                }
                jDivideUnsigned = Long.divideUnsigned(-1L, 10L);
                if (Long.compareUnsigned(j, jDivideUnsigned) > 0) {
                    return null;
                }
            }
            long j2 = j * 10;
            long j3 = (((long) iDigit) & 4294967295L) + j2;
            if (Long.compareUnsigned(j3, j2) < 0) {
                return null;
            }
            i++;
            j = j3;
        }
        return new ngc(j);
    }
}
