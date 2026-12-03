package defpackage;

import androidx.compose.runtime.Composer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fl1 {
    public static final long a = tcf.d(4280032286L);
    public static final long b;

    static {
        int i = qv2.k;
        b = qv2.e;
    }

    public static final void a(final a14 a14Var, final cy2 cy2Var, final iha ihaVar, final Function1 function1, final ma5 ma5Var, boolean z, final boolean z2, boolean z3, final ma5 ma5Var2, final z23 z23Var, Composer composer, final int i, final int i2) {
        int i3;
        ma5 ma5Var3;
        boolean z4;
        boolean z5;
        boolean z6;
        cy2 cy2Var2;
        final boolean z7;
        sm9 sm9VarU;
        bb5 bb5Var;
        boolean z8;
        int i4;
        cy2Var.getClass();
        function1.getClass();
        ma5Var.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1658846960);
        if ((i & 6) == 0) {
            i3 = (qc5Var.i(a14Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= qc5Var.i(cy2Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= qc5Var.e(ihaVar == null ? -1 : ihaVar.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= qc5Var.i(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            ma5Var3 = ma5Var;
            i3 |= qc5Var.i(ma5Var3) ? 16384 : 8192;
        } else {
            ma5Var3 = ma5Var;
        }
        if ((i & 196608) == 0) {
            if ((i2 & 32) == 0) {
                z4 = z;
                int i5 = qc5Var.h(z4) ? 131072 : 65536;
                i3 |= i5;
            } else {
                z4 = z;
            }
            i3 |= i5;
        } else {
            z4 = z;
        }
        if ((1572864 & i) == 0) {
            z5 = z2;
            i3 |= qc5Var.h(z5) ? 1048576 : 524288;
        } else {
            z5 = z2;
        }
        int i6 = i2 & 128;
        if (i6 != 0) {
            i3 |= 12582912;
            z6 = z3;
        } else {
            z6 = z3;
            if ((i & 12582912) == 0) {
                i3 |= qc5Var.h(z6) ? 8388608 : 4194304;
            }
        }
        if ((i & 100663296) == 0) {
            i3 |= qc5Var.i(ma5Var2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= qc5Var.i(z23Var) ? 536870912 : 268435456;
        }
        if (qc5Var.V(i3 & 1, (i3 & 306783379) != 306783378)) {
            qc5Var.a0();
            if ((i & 1) == 0 || qc5Var.D()) {
                if ((i2 & 32) != 0) {
                    z8 = a14Var != null && a14Var.e;
                    i3 &= -458753;
                } else {
                    z8 = z4;
                }
                if (i6 != 0) {
                    z6 = true;
                }
                i4 = i3;
                z4 = z8;
            } else {
                qc5Var.Y();
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                }
                i4 = i3;
            }
            final boolean z9 = z6;
            qc5Var.r();
            boolean z10 = a14Var != null && a14Var.d;
            w4b w4bVarF = a08.f(z4, null, qc5Var, (i4 >> 15) & 14, 2);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            Object obj = objS;
            if (objS == j48Var) {
                boolean[] zArr = {false};
                qc5Var.o0(zArr);
                obj = zArr;
            }
            boolean[] zArr2 = (boolean[]) obj;
            if (((Boolean) m0f.b(o79.a, qc5Var, 0).getValue()).booleanValue()) {
                sm9VarU = qc5Var.u();
                if (sm9VarU == null) {
                    return;
                }
                final boolean z11 = z4;
                final int i7 = 0;
                final ma5 ma5Var4 = ma5Var3;
                final boolean z12 = z5;
                bb5Var = new bb5() { // from class: al1
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj2, Object obj3) {
                        int i8 = i7;
                        iic iicVar = iic.a;
                        int i9 = i;
                        switch (i8) {
                            case 0:
                                ((Integer) obj3).getClass();
                                int iH = bc3.h(i9 | 1);
                                fl1.a(a14Var, cy2Var, ihaVar, function1, ma5Var4, z11, z12, z9, ma5Var2, z23Var, (Composer) obj2, iH, i2);
                                break;
                            case 1:
                                ((Integer) obj3).getClass();
                                int iH2 = bc3.h(i9 | 1);
                                fl1.a(a14Var, cy2Var, ihaVar, function1, ma5Var4, z11, z12, z9, ma5Var2, z23Var, (Composer) obj2, iH2, i2);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                int iH3 = bc3.h(i9 | 1);
                                fl1.a(a14Var, cy2Var, ihaVar, function1, ma5Var4, z11, z12, z9, ma5Var2, z23Var, (Composer) obj2, iH3, i2);
                                break;
                        }
                        return iicVar;
                    }
                };
            } else {
                final boolean z13 = z4;
                if (hrf.a(null, qc5Var, 1)) {
                    cy2Var2 = cy2Var;
                    Object[] objArr = {w4bVarF.c()};
                    int i8 = (458752 & i4) ^ 196608;
                    boolean zG = ((i8 > 131072 && qc5Var.h(z13)) || (i4 & 196608) == 131072) | qc5Var.g(w4bVarF) | qc5Var.i(zArr2) | ((i4 & 7168) == 2048);
                    Object objS2 = qc5Var.S();
                    if (zG || objS2 == j48Var) {
                        objS2 = new bl1(w4bVarF, zArr2, z13, function1);
                        qc5Var.o0(objS2);
                    }
                    boolean z14 = z10;
                    v3f.a(objArr, true, (ma5) objS2, qc5Var, 48, 0);
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    boolean zG2 = qc5Var.g(w4bVarF) | ((3670016 & i4) == 1048576) | ((234881024 & i4) == 67108864) | ((i8 > 131072 && qc5Var.h(z13)) || (i4 & 196608) == 131072) | ((i4 & 896) == 256) | qc5Var.i(zArr2);
                    Object objS3 = qc5Var.S();
                    if (zG2 || objS3 == j48Var) {
                        objS3 = new el1(z2, w4bVarF, ma5Var2, z13, ihaVar, zArr2, null);
                        z4 = z13;
                        qc5Var.o0(objS3);
                    } else {
                        z4 = z13;
                    }
                    xze.g(w4bVarF, boolValueOf, (bb5) objS3, qc5Var);
                    nnf.b(w4bVarF, z4 ? fn8.a : fn8.b, cy2Var2.b, ma5Var, z14 ? a : qv2.j, z14 ? b : qv2.j, 0.0f, xse.k(-1736464814, new bf6(z4, z9, w4bVarF, z23Var), qc5Var), qc5Var, ((i4 >> 3) & 7168) | 12582912, 64);
                    qc5Var = qc5Var;
                    z7 = z9;
                } else {
                    sm9VarU = qc5Var.u();
                    if (sm9VarU == null) {
                        return;
                    }
                    final int i9 = 1;
                    bb5Var = new bb5() { // from class: al1
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj2, Object obj3) {
                            int i10 = i9;
                            iic iicVar = iic.a;
                            int i11 = i;
                            switch (i10) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    int iH = bc3.h(i11 | 1);
                                    fl1.a(a14Var, cy2Var, ihaVar, function1, ma5Var, z13, z2, z9, ma5Var2, z23Var, (Composer) obj2, iH, i2);
                                    break;
                                case 1:
                                    ((Integer) obj3).getClass();
                                    int iH2 = bc3.h(i11 | 1);
                                    fl1.a(a14Var, cy2Var, ihaVar, function1, ma5Var, z13, z2, z9, ma5Var2, z23Var, (Composer) obj2, iH2, i2);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int iH3 = bc3.h(i11 | 1);
                                    fl1.a(a14Var, cy2Var, ihaVar, function1, ma5Var, z13, z2, z9, ma5Var2, z23Var, (Composer) obj2, iH3, i2);
                                    break;
                            }
                            return iicVar;
                        }
                    };
                }
            }
            sm9VarU.d = bb5Var;
        }
        cy2Var2 = cy2Var;
        qc5Var.Y();
        z7 = z6;
        final boolean z15 = z4;
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            final int i10 = 2;
            final cy2 cy2Var3 = cy2Var2;
            bb5Var = new bb5() { // from class: al1
                @Override // defpackage.bb5
                public final Object invoke(Object obj2, Object obj3) {
                    int i11 = i10;
                    iic iicVar = iic.a;
                    int i12 = i;
                    switch (i11) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iH = bc3.h(i12 | 1);
                            fl1.a(a14Var, cy2Var3, ihaVar, function1, ma5Var, z15, z2, z7, ma5Var2, z23Var, (Composer) obj2, iH, i2);
                            break;
                        case 1:
                            ((Integer) obj3).getClass();
                            int iH2 = bc3.h(i12 | 1);
                            fl1.a(a14Var, cy2Var3, ihaVar, function1, ma5Var, z15, z2, z7, ma5Var2, z23Var, (Composer) obj2, iH2, i2);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iH3 = bc3.h(i12 | 1);
                            fl1.a(a14Var, cy2Var3, ihaVar, function1, ma5Var, z15, z2, z7, ma5Var2, z23Var, (Composer) obj2, iH3, i2);
                            break;
                    }
                    return iicVar;
                }
            };
            sm9VarU.d = bb5Var;
        }
    }

    public static final void b(fha fhaVar, cy2 cy2Var, lha lhaVar, boolean z, boolean z2, ma5 ma5Var, z23 z23Var, Composer composer, int i) {
        int i2;
        cy2Var.getClass();
        lhaVar.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1884180046);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(fhaVar) : qc5Var.i(fhaVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(cy2Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? qc5Var.g(lhaVar) : qc5Var.i(lhaVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var.h(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var.h(z2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= qc5Var.i(ma5Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= qc5Var.i(z23Var) ? 1048576 : 524288;
        }
        if (qc5Var.V(i2 & 1, (599187 & i2) != 599186)) {
            a14 a14VarC = fhaVar.b.c(cy2Var);
            iha ihaVar = (iha) ((kha) lhaVar.d.a.getValue()).m.get(fhaVar.a);
            int i3 = i2 & 896;
            int i4 = i2 & 14;
            boolean z3 = (i3 == 256 || ((i2 & 512) != 0 && qc5Var.i(lhaVar))) | (i4 == 4 || ((i2 & 8) != 0 && qc5Var.i(fhaVar)));
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (z3 || objS == j48Var) {
                objS = new o1(19, lhaVar, fhaVar);
                qc5Var.o0(objS);
            }
            Function1 function1 = (Function1) objS;
            boolean z4 = (i3 == 256 || ((i2 & 512) != 0 && qc5Var.i(lhaVar))) | (i4 == 4 || ((i2 & 8) != 0 && qc5Var.i(fhaVar)));
            Object objS2 = qc5Var.S();
            if (z4 || objS2 == j48Var) {
                objS2 = new m8(19, lhaVar, fhaVar);
                qc5Var.o0(objS2);
            }
            int i5 = i2 & 112;
            int i6 = i2 << 9;
            a(a14VarC, cy2Var, ihaVar, function1, (ma5) objS2, false, z, z2, ma5Var, z23Var, qc5Var, i5 | (3670016 & i6) | (29360128 & i6) | (234881024 & i6) | (i6 & 1879048192), 32);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new zk1(fhaVar, cy2Var, lhaVar, z, z2, ma5Var, z23Var, i);
        }
    }
}
