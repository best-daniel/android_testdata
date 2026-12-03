package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f6f {
    public static final tx3 a = new tx3(1);

    /* JADX WARN: Code duplicated, block: B:193:0x02de  */
    /* JADX WARN: Code duplicated, block: B:243:0x036b A[PHI: r12
      0x036b: PHI (r12v36 int) = (r12v31 int), (r12v37 int) binds: [B:242:0x0369, B:238:0x0362] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:248:0x037c  */
    /* JADX WARN: Code duplicated, block: B:263:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:266:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:267:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:270:0x03db  */
    /* JADX WARN: Code duplicated, block: B:271:0x03de  */
    /* JADX WARN: Code duplicated, block: B:277:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:280:0x0412  */
    /* JADX WARN: Code duplicated, block: B:281:0x0415  */
    /* JADX WARN: Code duplicated, block: B:285:0x042c  */
    /* JADX WARN: Code duplicated, block: B:288:0x0441  */
    /* JADX WARN: Code duplicated, block: B:307:0x047e  */
    /* JADX WARN: Code duplicated, block: B:309:0x0494  */
    /* JADX WARN: Code duplicated, block: B:312:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:313:0x04cd  */
    public static final void a(final Modifier modifier, dr8 dr8Var, final eq8 eq8Var, final ozb ozbVar, final boolean z, final gp8 gp8Var, int i, final float f, final mm5 mm5Var, mc8 mc8Var, final Function1 function1, final es0 es0Var, final mnf mnfVar, final z23 z23Var, Composer composer, final int i2, final int i3) {
        int i4;
        int i5;
        mnf mnfVar2;
        final mc8 mc8Var2;
        qc5 qc5Var;
        dr8 dr8Var2;
        int i6;
        boolean z2;
        boolean z3;
        boolean zG;
        Object objS;
        int i7;
        boolean z4;
        dr8 dr8Var3;
        xh3 xh3Var;
        boolean zH;
        Object objS2;
        boolean z5;
        boolean z6;
        boolean z7;
        Object objS3;
        mz0 mz0Var;
        vv6 vv6Var;
        boolean z8;
        boolean zG2;
        Object objS4;
        r08 r08Var;
        an8 an8Var;
        boolean z9;
        Modifier modifierE;
        Modifier modifierC;
        int i8;
        Modifier modifierE2;
        int i9;
        boolean z10;
        Object objS5;
        ds0 ds0Var = mm5.B1;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-572816025);
        if ((i2 & 6) == 0) {
            i4 = i2 | (qc5Var2.g(modifier) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= qc5Var2.g(dr8Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= qc5Var2.g(eq8Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= qc5Var2.h(false) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= qc5Var2.e(1) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= qc5Var2.g(ozbVar) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= qc5Var2.h(z) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= qc5Var2.g(gp8Var) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= qc5Var2.e(i) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= qc5Var2.d(f) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (qc5Var2.g(mm5Var) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= qc5Var2.i(mc8Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= qc5Var2.i(function1) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= qc5Var2.g(ds0Var) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= qc5Var2.g(es0Var) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            mnfVar2 = mnfVar;
            i5 |= qc5Var2.g(mnfVar2) ? 131072 : 65536;
        } else {
            mnfVar2 = mnfVar;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= qc5Var2.i(z23Var) ? 1048576 : 524288;
        }
        int i10 = i5;
        if (qc5Var2.V(i4 & 1, ((i4 & 306783379) == 306783378 && (599187 & i10) == 599186) ? false : true)) {
            if (i < 0) {
                r86.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i);
            }
            int i11 = i4 & 112;
            boolean z11 = i11 == 32;
            Object objS6 = qc5Var2.S();
            j48 j48Var = s43.a;
            if (z11 || objS6 == j48Var) {
                objS6 = new em1(dr8Var, 1);
                qc5Var2.o0(objS6);
            }
            ma5 ma5Var = (ma5) objS6;
            int i12 = i4 >> 3;
            int i13 = i12 & 14;
            int i14 = i10 >> 15;
            int i15 = i13 | (i14 & 112) | (i10 & 896);
            y68 y68VarG = j.g(z23Var, qc5Var2);
            y68 y68VarG2 = j.g(function1, qc5Var2);
            boolean zG3 = ((((i15 & 14) ^ 6) > 4 && qc5Var2.g(dr8Var)) || (i15 & 6) == 4) | qc5Var2.g(y68VarG) | qc5Var2.g(y68VarG2) | qc5Var2.g(ma5Var);
            Object objS7 = qc5Var2.S();
            if (zG3 || objS7 == j48Var) {
                pt2 pt2Var = pt2.Y;
                jl2 jl2Var = new jl2(19, y68VarG, y68VarG2, ma5Var);
                yaa yaaVar = vbb.a;
                objS7 = new sx6(0, 1, ykb.class, new c34(new ge6(9, new c34(jl2Var, pt2Var), dr8Var), pt2Var), "value", "getValue()Ljava/lang/Object;");
                qc5Var2.o0(objS7);
            }
            dq6 dq6Var = (dq6) objS7;
            Object objS8 = qc5Var2.S();
            if (objS8 == j48Var) {
                objS8 = xze.n(qc5Var2);
                qc5Var2.o0(objS8);
            }
            xh3 xh3Var2 = (xh3) objS8;
            boolean z12 = i11 == 32;
            Object objS9 = qc5Var2.S();
            if (z12 || objS9 == j48Var) {
                objS9 = new em1(dr8Var, 2);
                qc5Var2.o0(objS9);
            }
            ma5 ma5Var2 = (ma5) objS9;
            int i16 = i4 >> 9;
            int i17 = (i4 & 65520) | (i16 & 458752) | (i16 & 3670016) | ((i10 << 21) & 29360128);
            int i18 = i10 << 15;
            int i19 = i17 | (i18 & 234881024) | (i18 & 1879048192);
            boolean z13 = ((((i19 & 896) ^ 384) > 256 && qc5Var2.g(eq8Var)) || (i19 & 384) == 256) | ((((i19 & 112) ^ 48) > 32 && qc5Var2.g(dr8Var)) || (i19 & 48) == 32) | ((((i19 & 7168) ^ 3072) > 2048 && qc5Var2.h(false)) || (i19 & 3072) == 2048);
            if (((57344 & i19) ^ 24576) > 16384 && qc5Var2.e(1)) {
                z2 = true;
            } else if ((i19 & 24576) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zG4 = z13 | z2 | ((((i19 & 234881024) ^ 100663296) > 67108864 && qc5Var2.g(ds0Var)) || (i19 & 100663296) == 67108864) | ((((i19 & 1879048192) ^ 805306368) > 536870912 && qc5Var2.g(es0Var)) || (i19 & 805306368) == 536870912) | ((((i19 & 3670016) ^ 1572864) > 1048576 && qc5Var2.d(f)) || (i19 & 1572864) == 1048576) | ((((i19 & 29360128) ^ 12582912) > 8388608 && qc5Var2.g(mm5Var)) || (i19 & 12582912) == 8388608) | ((((i14 & 14) ^ 6) > 4 && qc5Var2.g(mnfVar2)) || (i14 & 6) == 4) | qc5Var2.g(ma5Var2);
            if (((i19 & 458752) ^ 196608) > 131072) {
                i6 = i;
                if (qc5Var2.e(i6)) {
                    z3 = true;
                }
                zG = zG4 | z3 | qc5Var2.g(xh3Var2);
                objS = qc5Var2.S();
                if (!zG || objS == j48Var) {
                    int i20 = i6;
                    i7 = 32;
                    z4 = true;
                    qc5Var = qc5Var2;
                    uq8 uq8Var = new uq8(dr8Var, eq8Var, f, mm5Var, dq6Var, ma5Var2, es0Var, i20, mnfVar2, xh3Var2);
                    dr8Var3 = dr8Var;
                    xh3Var = xh3Var2;
                    i6 = i20;
                    qc5Var.o0(uq8Var);
                    objS = uq8Var;
                } else {
                    dr8Var3 = dr8Var;
                    xh3Var = xh3Var2;
                    qc5Var = qc5Var2;
                    i7 = 32;
                    z4 = true;
                }
                kz6 kz6Var = (kz6) objS;
                zH = ((((i13 ^ 6) > 4 || !qc5Var.g(dr8Var3)) && (i12 & 6) != 4) ? false : z4) | qc5Var.h(false);
                objS2 = qc5Var.S();
                if (zH || objS2 == j48Var) {
                    objS2 = new xz6(dr8Var3, false);
                    qc5Var.o0(objS2);
                }
                wz6 wz6Var = (wz6) objS2;
                if (i11 == i7) {
                    z5 = z4;
                } else {
                    z5 = false;
                }
                if ((i4 & 458752) == 131072) {
                    z6 = z4;
                } else {
                    z6 = false;
                }
                z7 = z5 | z6;
                objS3 = qc5Var.S();
                if (z7 || objS3 == j48Var) {
                    objS3 = new hr8(ozbVar, dr8Var3);
                    qc5Var.o0(objS3);
                }
                hr8 hr8Var = (hr8) objS3;
                mz0Var = (mz0) qc5Var.k(oz0.a);
                vv6Var = (vv6) qc5Var.k(h63.n);
                qc5Var.e0(-853904960);
                if (i11 == i7) {
                    z8 = z4;
                } else {
                    z8 = false;
                }
                zG2 = z8 | qc5Var.g(mz0Var) | qc5Var.e(vv6Var.ordinal());
                objS4 = qc5Var.S();
                if (zG2 || objS4 == j48Var) {
                    objS4 = new mq8(dr8Var3, mz0Var, vv6Var);
                    qc5Var.o0(objS4);
                }
                mq8 mq8Var = (mq8) objS4;
                qc5Var.q(false);
                r08Var = r08.b;
                an8Var = an8.b;
                if (z) {
                    qc5Var.e0(-853484445);
                    i9 = i13 | ((i4 >> 21) & 112);
                    boolean z14 = ((((i9 & 14) ^ 6) > 4 || !qc5Var.g(dr8Var3)) && (i9 & 6) != 4) ? false : z4;
                    if ((((i9 & 112) ^ 48) > i7 || !qc5Var.e(i6)) && (i9 & 48) != i7) {
                    }
                    z10 = z14 | z4;
                    objS5 = qc5Var.S();
                    if (z10 || objS5 == j48Var) {
                        objS5 = new lq8(dr8Var3, i6);
                        qc5Var.o0(objS5);
                    }
                    modifierE = r7f.e((lq8) objS5, dr8Var3.w, false, an8Var);
                    z9 = false;
                    qc5Var.q(false);
                } else {
                    z9 = false;
                    qc5Var.e0(-853054661);
                    qc5Var.q(false);
                    modifierE = r08Var;
                }
                modifierC = z7f.c(modifier.e(dr8Var3.z).e(dr8Var3.x), dq6Var, wz6Var, an8Var, z, false);
                i8 = 5;
                if (z) {
                    modifierE2 = modifierC.e(sta.b(r08Var, z9, new l11(z9, dr8Var3, xh3Var, i8)));
                } else {
                    modifierE2 = modifierC.e(r08Var);
                }
                dr8 dr8Var4 = dr8Var3;
                dr8Var2 = dr8Var4;
                mc8Var2 = mc8Var;
                c6f.a(dq6Var, caf.d(pjf.f(modifierE2.e(modifierE), dr8Var4, an8Var, gp8Var, z, false, hr8Var, dr8Var3.p, mq8Var).e(wtb.a(r08Var, dr8Var2, new om(dr8Var2, i8))), mc8Var2, null), dr8Var2.u, kz6Var, qc5Var, 0, 0);
            } else {
                i6 = i;
            }
            if ((i19 & 196608) == 131072) {
                z3 = true;
            } else {
                z3 = false;
            }
            zG = zG4 | z3 | qc5Var2.g(xh3Var2);
            objS = qc5Var2.S();
            if (zG) {
                int i21 = i6;
                i7 = 32;
                z4 = true;
                qc5Var = qc5Var2;
                uq8 uq8Var2 = new uq8(dr8Var, eq8Var, f, mm5Var, dq6Var, ma5Var2, es0Var, i21, mnfVar2, xh3Var2);
                dr8Var3 = dr8Var;
                xh3Var = xh3Var2;
                i6 = i21;
                qc5Var.o0(uq8Var2);
                objS = uq8Var2;
            } else {
                int i22 = i6;
                i7 = 32;
                z4 = true;
                qc5Var = qc5Var2;
                uq8 uq8Var3 = new uq8(dr8Var, eq8Var, f, mm5Var, dq6Var, ma5Var2, es0Var, i22, mnfVar2, xh3Var2);
                dr8Var3 = dr8Var;
                xh3Var = xh3Var2;
                i6 = i22;
                qc5Var.o0(uq8Var3);
                objS = uq8Var3;
            }
            kz6 kz6Var2 = (kz6) objS;
            zH = ((((i13 ^ 6) > 4 || !qc5Var.g(dr8Var3)) && (i12 & 6) != 4) ? false : z4) | qc5Var.h(false);
            objS2 = qc5Var.S();
            if (zH) {
                objS2 = new xz6(dr8Var3, false);
                qc5Var.o0(objS2);
            } else {
                objS2 = new xz6(dr8Var3, false);
                qc5Var.o0(objS2);
            }
            wz6 wz6Var2 = (wz6) objS2;
            if (i11 == i7) {
                z5 = z4;
            } else {
                z5 = false;
            }
            if ((i4 & 458752) == 131072) {
                z6 = z4;
            } else {
                z6 = false;
            }
            z7 = z5 | z6;
            objS3 = qc5Var.S();
            if (z7) {
                objS3 = new hr8(ozbVar, dr8Var3);
                qc5Var.o0(objS3);
            } else {
                objS3 = new hr8(ozbVar, dr8Var3);
                qc5Var.o0(objS3);
            }
            hr8 hr8Var2 = (hr8) objS3;
            mz0Var = (mz0) qc5Var.k(oz0.a);
            vv6Var = (vv6) qc5Var.k(h63.n);
            qc5Var.e0(-853904960);
            if (i11 == i7) {
                z8 = z4;
            } else {
                z8 = false;
            }
            zG2 = z8 | qc5Var.g(mz0Var) | qc5Var.e(vv6Var.ordinal());
            objS4 = qc5Var.S();
            if (zG2) {
                objS4 = new mq8(dr8Var3, mz0Var, vv6Var);
                qc5Var.o0(objS4);
            } else {
                objS4 = new mq8(dr8Var3, mz0Var, vv6Var);
                qc5Var.o0(objS4);
            }
            mq8 mq8Var2 = (mq8) objS4;
            qc5Var.q(false);
            r08Var = r08.b;
            an8Var = an8.b;
            if (z) {
                qc5Var.e0(-853484445);
                i9 = i13 | ((i4 >> 21) & 112);
                if (((i9 & 14) ^ 6) > 4) {
                }
                z4 = ((i9 & 112) ^ 48) > i7 ? false : false;
                z10 = z14 | z4;
                objS5 = qc5Var.S();
                if (z10) {
                    objS5 = new lq8(dr8Var3, i6);
                    qc5Var.o0(objS5);
                } else {
                    objS5 = new lq8(dr8Var3, i6);
                    qc5Var.o0(objS5);
                }
                modifierE = r7f.e((lq8) objS5, dr8Var3.w, false, an8Var);
                z9 = false;
                qc5Var.q(false);
            } else {
                z9 = false;
                qc5Var.e0(-853054661);
                qc5Var.q(false);
                modifierE = r08Var;
            }
            modifierC = z7f.c(modifier.e(dr8Var3.z).e(dr8Var3.x), dq6Var, wz6Var2, an8Var, z, false);
            i8 = 5;
            if (z) {
                modifierE2 = modifierC.e(sta.b(r08Var, z9, new l11(z9, dr8Var3, xh3Var, i8)));
            } else {
                modifierE2 = modifierC.e(r08Var);
            }
            dr8 dr8Var5 = dr8Var3;
            dr8Var2 = dr8Var5;
            mc8Var2 = mc8Var;
            c6f.a(dq6Var, caf.d(pjf.f(modifierE2.e(modifierE), dr8Var5, an8Var, gp8Var, z, false, hr8Var2, dr8Var3.p, mq8Var2).e(wtb.a(r08Var, dr8Var2, new om(dr8Var2, i8))), mc8Var2, null), dr8Var2.u, kz6Var2, qc5Var, 0, 0);
        } else {
            mc8Var2 = mc8Var;
            qc5Var = qc5Var2;
            dr8Var2 = dr8Var;
            i6 = i;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            final dr8 dr8Var6 = dr8Var2;
            final int i23 = i6;
            sm9VarU.d = new bb5() { // from class: oz6
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iH = bc3.h(i2 | 1);
                    int iH2 = bc3.h(i3);
                    f6f.a(modifier, dr8Var6, eq8Var, ozbVar, z, gp8Var, i23, f, mm5Var, mc8Var2, function1, es0Var, mnfVar, z23Var, (Composer) obj, iH, iH2);
                    return iic.a;
                }
            };
        }
    }

    public static xrb b() {
        return new xrb(null);
    }

    public static f05 c(y28 y28Var) {
        w28 w28Var;
        r28 r28Var = (r28) y28Var.a.get("chat-card-answer");
        if (r28Var == null || (w28Var = (w28) r28Var.b.get("content")) == null) {
            uk3 uk3Var = t18.a;
            return uhd.h(180, 0, t18.f("out"), 2);
        }
        uk3 uk3Var2 = t18.a;
        return t18.b(w28Var, null, 3);
    }

    public static f05 d(y28 y28Var) {
        w28 w28Var;
        r28 r28Var = (r28) y28Var.a.get("chat-card-answer");
        if (r28Var == null || (w28Var = (w28) r28Var.b.get("morph")) == null) {
            return uhd.h(420, 0, new uk3(0.4f, 0.0f, 0.2f, 1.0f), 2);
        }
        uk3 uk3Var = t18.a;
        return t18.b(w28Var, null, 3);
    }
}
