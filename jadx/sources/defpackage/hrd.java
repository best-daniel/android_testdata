package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hrd {
    public static final void a(final lc6 lc6Var, final Modifier modifier, Composer composer, final int i) {
        sm9 sm9VarU;
        bb5 bb5Var;
        q77 q77Var = lc6Var.a;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-21919424);
        int i2 = 2;
        int i3 = 16;
        int i4 = (qc5Var.i(lc6Var) ? 4 : 2) | i | (qc5Var.g(modifier) ? 32 : 16);
        int i5 = 18;
        final int i6 = 0;
        final int i7 = 1;
        if (qc5Var.V(i4 & 1, (i4 & 19) != 18)) {
            y68 y68VarB = m0f.b(q77Var.k, qc5Var, 0);
            y68 y68VarB2 = m0f.b(q77Var.i, qc5Var, 0);
            lg7 lg7Var = (lg7) y68VarB.getValue();
            if (lg7Var == null) {
                sm9VarU = qc5Var.u();
                if (sm9VarU == null) {
                    return;
                } else {
                    bb5Var = new bb5(lc6Var, modifier, i, i6) { // from class: ph1
                        public final /* synthetic */ int a;
                        public final /* synthetic */ lc6 b;
                        public final /* synthetic */ Modifier c;

                        {
                            this.a = i6;
                        }

                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            int i8 = this.a;
                            iic iicVar = iic.a;
                            Modifier modifier2 = this.c;
                            lc6 lc6Var2 = this.b;
                            Composer composer2 = (Composer) obj;
                            ((Integer) obj2).getClass();
                            switch (i8) {
                                case 0:
                                    hrd.a(lc6Var2, modifier2, composer2, bc3.h(9));
                                    break;
                                default:
                                    hrd.a(lc6Var2, modifier2, composer2, bc3.h(9));
                                    break;
                            }
                            return iicVar;
                        }
                    };
                }
            } else {
                Object objS = qc5Var.S();
                j48 j48Var = s43.a;
                if (objS == j48Var) {
                    objS = new s6c[1];
                    qc5Var.o0(objS);
                }
                s6c[] s6cVarArr = (s6c[]) objS;
                Modifier modifierE = modifier.e(m8b.c);
                boolean zI = qc5Var.i(lc6Var) | qc5Var.i(s6cVarArr);
                Object objS2 = qc5Var.S();
                if (zI || objS2 == j48Var) {
                    objS2 = new o1(17, lc6Var, s6cVarArr);
                    qc5Var.o0(objS2);
                }
                Function1 function1 = (Function1) objS2;
                boolean zG = qc5Var.g(y68VarB2);
                Object objS3 = qc5Var.S();
                if (zG || objS3 == j48Var) {
                    objS3 = new cv0(y68VarB2, i2);
                    qc5Var.o0(objS3);
                }
                bc3.a(function1, modifierE, (Function1) objS3, qc5Var, 0, 0);
                boolean zI2 = qc5Var.i(s6cVarArr) | qc5Var.i(lg7Var);
                Object objS4 = qc5Var.S();
                if (zI2 || objS4 == j48Var) {
                    objS4 = new o1(i5, s6cVarArr, lg7Var);
                    qc5Var.o0(objS4);
                }
                xze.c(lg7Var, (Function1) objS4, qc5Var);
                boolean zI3 = qc5Var.i(s6cVarArr);
                Object objS5 = qc5Var.S();
                if (zI3 || objS5 == j48Var) {
                    objS5 = new y1(s6cVarArr, i3);
                    qc5Var.o0(objS5);
                }
                xze.c(iic.a, (Function1) objS5, qc5Var);
            }
            sm9VarU.d = bb5Var;
        }
        qc5Var.Y();
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            bb5Var = new bb5(lc6Var, modifier, i, i7) { // from class: ph1
                public final /* synthetic */ int a;
                public final /* synthetic */ lc6 b;
                public final /* synthetic */ Modifier c;

                {
                    this.a = i7;
                }

                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    int i8 = this.a;
                    iic iicVar = iic.a;
                    Modifier modifier2 = this.c;
                    lc6 lc6Var2 = this.b;
                    Composer composer2 = (Composer) obj;
                    ((Integer) obj2).getClass();
                    switch (i8) {
                        case 0:
                            hrd.a(lc6Var2, modifier2, composer2, bc3.h(9));
                            break;
                        default:
                            hrd.a(lc6Var2, modifier2, composer2, bc3.h(9));
                            break;
                    }
                    return iicVar;
                }
            };
            sm9VarU.d = bb5Var;
        }
    }

    public static final void b(z80 z80Var, Composer composer, int i) {
        int i2;
        int i3;
        String strD;
        String str;
        Map map;
        Double dB;
        Double dB2;
        nr4 nr4Var = z80Var.c;
        iz2 iz2Var = z80Var.a;
        rd6 rd6Var = z80Var.d;
        g9c g9cVar = rd6Var.c;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(716109754);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(z80Var) : qc5Var.i(z80Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = 1;
        if (qc5Var.V(i2 & 1, (i2 & 3) != 2)) {
            boolean zG = qc5Var.g(iz2Var);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (zG || objS == j48Var) {
                objS = new pu5(iz2Var);
                qc5Var.o0(objS);
            }
            pu5 pu5Var = (pu5) objS;
            dt0 dt0Var = rd6Var.a;
            boolean zI = qc5Var.i(rd6Var) | qc5Var.i(iz2Var) | qc5Var.i(nr4Var);
            Object objS2 = qc5Var.S();
            if (zI || objS2 == j48Var) {
                objS2 = new jo5(rd6Var, iz2Var, nr4Var, i4);
                qc5Var.o0(objS2);
            }
            Function1 function1 = (Function1) objS2;
            String strA = pu5Var.i.a(nr4Var);
            pif pifVar = pu5Var.k;
            double dDoubleValue = 0.0d;
            double dDoubleValue2 = (pifVar == null || (dB2 = pifVar.b(nr4Var)) == null) ? 0.0d : dB2.doubleValue();
            pif pifVar2 = pu5Var.d;
            if (pifVar2 != null && (dB = pifVar2.b(nr4Var)) != null) {
                dDoubleValue = dB.doubleValue();
            }
            xz5 xz5Var = new xz5(dDoubleValue);
            c13 c13Var = pu5Var.g;
            if (c13Var == null || (strD = bv4.d(bv4.b(c13Var.a, nr4Var))) == null) {
                strD = "";
            }
            String str2 = strD;
            String str3 = pu5Var.j;
            String str4 = pu5Var.b;
            String str5 = pu5Var.c;
            String str6 = pu5Var.m;
            String str7 = pu5Var.a;
            String str8 = pu5Var.l;
            qc6 qc6Var = rd6Var.r;
            Object obj = (qc6Var == null || (map = qc6Var.e) == null) ? null : map.get("html_artifact");
            rc6 rc6Var = obj instanceof rc6 ? (rc6) obj : null;
            long jD = uof.d(rd6Var.d);
            c9c c9cVar = (c9c) g9cVar.a.get("surfaceScreen");
            long jA = c9cVar != null ? lf5.a(c9cVar, qv2.b) : qv2.e;
            rda rdaVar = (rda) qc5Var.k(pf6.d);
            if (rdaVar == null || (str = rdaVar.j) == null) {
                str = "Loading";
            }
            String str9 = str;
            boolean zG2 = qc5Var.g(function1);
            Object objS3 = qc5Var.S();
            if (zG2 || objS3 == j48Var) {
                objS3 = new xu1(9, function1);
                qc5Var.o0(objS3);
            }
            ma5 ma5Var = (ma5) objS3;
            boolean zI2 = qc5Var.i(pu5Var) | qc5Var.i(dt0Var) | qc5Var.g(function1);
            Object objS4 = qc5Var.S();
            if (zI2 || objS4 == j48Var) {
                objS4 = new ig(11, pu5Var, function1, dt0Var);
                qc5Var.o0(objS4);
            }
            bb5 bb5Var = (bb5) objS4;
            boolean zI3 = qc5Var.i(pu5Var) | qc5Var.i(dt0Var) | qc5Var.g(function1);
            Object objS5 = qc5Var.S();
            if (zI3 || objS5 == j48Var) {
                objS5 = new fc4(3, pu5Var, function1, dt0Var);
                qc5Var.o0(objS5);
            }
            Function1 function2 = (Function1) objS5;
            boolean zG3 = qc5Var.g(function1);
            Object objS6 = qc5Var.S();
            if (zG3 || objS6 == j48Var) {
                objS6 = new xu1(10, function1);
                qc5Var.o0(objS6);
            }
            ma5 ma5Var2 = (ma5) objS6;
            Modifier modifier = z80Var.f;
            r28 r28Var = ipb.a;
            Modifier modifierE = modifier.e(ipb.d(z80Var.b, nr4Var, g9cVar, null, null, null, null, null, null, qc5Var, 0, 1016));
            i3 = 4;
            l3f.a(strA, dDoubleValue2, xz5Var, str2, str3, str4, str5, str6, str7, str8, dt0Var, rc6Var, jD, jA, str9, ma5Var, bb5Var, function2, ma5Var2, modifierE, qc5Var, 0);
            qc5Var = qc5Var;
        } else {
            i3 = 4;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new og5(z80Var, i, i3);
        }
    }

    public static boolean c(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        if (i == i3 - i2) {
            for (int i4 = 0; i4 < i; i4++) {
                if (bArr[i4] == bArr2[i2 + i4]) {
                }
            }
            return true;
        }
        return false;
    }

    public static void d(byte[] bArr) {
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
        }
    }

    public static byte[] e(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return (byte[]) bArr.clone();
    }

    public static byte[] f(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return e(bArr2);
        }
        if (bArr2 == null) {
            return e(bArr);
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static byte[] g(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            return f(bArr2, bArr3);
        }
        if (bArr2 == null) {
            return f(bArr, bArr3);
        }
        if (bArr3 == null) {
            return f(bArr, bArr2);
        }
        byte[] bArr4 = new byte[bArr.length + bArr2.length + bArr3.length];
        System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        int length = bArr.length;
        System.arraycopy(bArr2, 0, bArr4, length, bArr2.length);
        System.arraycopy(bArr3, 0, bArr4, length + bArr2.length, bArr3.length);
        return bArr4;
    }

    public static byte[] h(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        if (bArr == null) {
            return g(bArr2, bArr3, bArr4);
        }
        if (bArr2 == null) {
            return g(bArr, bArr3, bArr4);
        }
        if (bArr3 == null) {
            return g(bArr, bArr2, bArr4);
        }
        if (bArr4 == null) {
            return g(bArr, bArr2, bArr3);
        }
        byte[] bArr5 = new byte[bArr.length + bArr2.length + bArr3.length + bArr4.length];
        System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
        int length = bArr.length;
        System.arraycopy(bArr2, 0, bArr5, length, bArr2.length);
        int length2 = length + bArr2.length;
        System.arraycopy(bArr3, 0, bArr5, length2, bArr3.length);
        System.arraycopy(bArr4, 0, bArr5, length2 + bArr3.length, bArr4.length);
        return bArr5;
    }

    public static byte[] i(byte[][] bArr) {
        int length = 0;
        for (int i = 0; i != bArr.length; i++) {
            length += bArr[i].length;
        }
        byte[] bArr2 = new byte[length];
        int length2 = 0;
        for (int i2 = 0; i2 != bArr.length; i2++) {
            byte[] bArr3 = bArr[i2];
            System.arraycopy(bArr3, 0, bArr2, length2, bArr3.length);
            length2 += bArr[i2].length;
        }
        return bArr2;
    }

    public static boolean j(int i, int i2, byte[] bArr, byte[] bArr2) {
        if (i < 0) {
            oq3.n("'len' cannot be negative");
            return false;
        }
        if (bArr.length - i < 0) {
            rr3.g("'aOff' value invalid for specified length");
            return false;
        }
        if (i2 > bArr2.length - i) {
            rr3.g("'bOff' value invalid for specified length");
            return false;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            i3 |= bArr[i4] ^ bArr2[i2 + i4];
        }
        return i3 == 0;
    }

    public static boolean k(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null) {
            if (bArr == bArr2) {
                return true;
            }
            int length = bArr.length < bArr2.length ? bArr.length : bArr2.length;
            int length2 = bArr.length ^ bArr2.length;
            for (int i = 0; i != length; i++) {
                length2 |= bArr[i] ^ bArr2[i];
            }
            while (length < bArr2.length) {
                byte b = bArr2[length];
                length2 |= b ^ (~b);
                length++;
            }
            if (length2 == 0) {
                return true;
            }
        }
        return false;
    }

    public static byte[] l(byte[] bArr, int i, int i2) {
        int i3 = i2 - i;
        if (i3 >= 0) {
            byte[] bArr2 = new byte[i3];
            System.arraycopy(bArr, i, bArr2, 0, Math.min(bArr.length - i, i3));
            return bArr2;
        }
        throw new IllegalArgumentException(i + " > " + i2);
    }

    public static final boolean m(cy2 cy2Var) {
        cy2Var.getClass();
        return cy2Var.d.containsKey("friends");
    }

    public static int n(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int length = bArr.length;
        int i = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i;
            }
            i = (i * 257) ^ bArr[length];
        }
    }

    public static int o(int[] iArr, int i) {
        if (iArr == null) {
            return 0;
        }
        int i2 = i + 1;
        while (true) {
            i--;
            if (i < 0) {
                return i2;
            }
            i2 = (i2 * 257) ^ iArr[i];
        }
    }

    public static int p(long[] jArr, int i) {
        if (jArr == null) {
            return 0;
        }
        int i2 = i + 1;
        while (true) {
            i--;
            if (i < 0) {
                return i2;
            }
            long j = jArr[i];
            i2 = (((i2 * 257) ^ ((int) j)) * 257) ^ ((int) (j >>> 32));
        }
    }

    public static final boolean q(cy2 cy2Var, String str) {
        cy2Var.getClass();
        return cy2Var.d.containsKey(str) && cy2Var.c(str);
    }

    public static void r(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            s16.u("'buf' cannot be null");
            return;
        }
        int length = bArr.length - i;
        if ((length | i | i2 | (length - i2)) >= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder("buf.length: ");
        px3.t(sb, bArr.length, ", off: ", i, ", len: ");
        lb8.g(i2, sb);
    }
}
