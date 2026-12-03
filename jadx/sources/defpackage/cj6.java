package defpackage;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cj6 {
    public static final nf4 a = new nf4(0, new bm1(10));

    public static final void a(final qi6 qi6Var, final ti6 ti6Var, float f, final lj6 lj6Var, final nj6 nj6Var, final float f2, final boolean z, final boolean z2, final zk6 zk6Var, final String str, final pi6 pi6Var, Composer composer, final int i) {
        int i2;
        boolean z3;
        boolean z4;
        String str2;
        float f3;
        qc5 qc5Var;
        nj6 nj6VarF;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(792654961);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var2.g(qi6Var) : qc5Var2.i(qi6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var2.e(ti6Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var2.d(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? qc5Var2.g(lj6Var) : qc5Var2.i(lj6Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? qc5Var2.g(nj6Var) : qc5Var2.i(nj6Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= qc5Var2.d(f2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            z3 = z;
            i2 |= qc5Var2.h(z3) ? 1048576 : 524288;
        } else {
            z3 = z;
        }
        if ((12582912 & i) == 0) {
            z4 = z2;
            i2 |= qc5Var2.h(z4) ? 8388608 : 4194304;
        } else {
            z4 = z2;
        }
        if ((100663296 & i) == 0) {
            i2 |= qc5Var2.e(zk6Var.ordinal()) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            str2 = str;
            i2 |= qc5Var2.g(str2) ? 536870912 : 268435456;
        } else {
            str2 = str;
        }
        int i3 = (qc5Var2.g(pi6Var) ? 4 : 2) | (qc5Var2.h(false) ? 32 : 16);
        if (qc5Var2.V(i2 & 1, ((306783379 & i2) == 306783378 && (i3 & 19) == 18) ? false : true)) {
            if (nj6Var == null) {
                f25 f25Var = nj6.g;
                nj6VarF = dze.f(qi6Var.a);
            } else {
                nj6VarF = nj6Var;
            }
            nj6 nj6VarC = nj6VarF.c(f2, f);
            int iOrdinal = ti6Var.ordinal();
            if (iOrdinal == 0) {
                f3 = f;
                qc5Var = qc5Var2;
                qc5Var.e0(254285146);
                fn fnVarA = rk6.a((Context) qc5Var.k(AndroidCompositionLocals_androidKt.b), qi6Var, lj6Var, nj6VarC, (int) Math.ceil(((p24) qc5Var.k(h63.h)).c() * f3), str);
                r08 r08Var = r08.b;
                if (fnVarA != null) {
                    qc5Var.e0(254582746);
                    xse.b(fnVarA, null, m8b.l(r08Var, f3), null, null, qc5Var, 48, 120);
                    qc5Var.q(false);
                } else {
                    qc5Var.e0(254827801);
                    my0.a(m8b.l(r08Var, f3), qc5Var, 0);
                    qc5Var.q(false);
                }
                qc5Var.q(false);
            } else {
                if (iOrdinal != 1 && iOrdinal != 2) {
                    throw ih1.n(qc5Var2, 1532222666, false);
                }
                qc5Var2.e0(1532245693);
                sj6 sj6Var = ti6Var == ti6.Interactive ? sj6.b : sj6.a;
                lj6 lj6Var2 = lj6.q;
                int i4 = i2 & 8078;
                f25 f25Var2 = nj6.g;
                int i5 = i2 >> 3;
                int i6 = i4 | (i5 & 458752) | (i5 & 3670016) | (i5 & 29360128);
                boolean z5 = z4;
                qc5Var = qc5Var2;
                c(qi6Var, sj6Var, f, lj6Var, nj6VarC, z3, z5, zk6Var, str2, pi6Var, qc5Var, (i5 & 234881024) | i6 | ((i3 << 27) & 1879048192), (i3 >> 3) & 14);
                f3 = f;
                qc5Var.q(false);
            }
        } else {
            f3 = f;
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            final float f4 = f3;
            sm9VarU.d = new bb5() { // from class: zi6
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    cj6.a(qi6Var, ti6Var, f4, lj6Var, nj6Var, f2, z, z2, zk6Var, str, pi6Var, (Composer) obj, bc3.h(i | 1));
                    return iic.a;
                }
            };
        }
    }

    public static final void b(final qi6 qi6Var, final ti6 ti6Var, final float f, lj6 lj6Var, final nj6 nj6Var, final float f2, final boolean z, final zk6 zk6Var, final String str, final Modifier modifier, Composer composer, final int i) {
        final lj6 lj6Var2;
        qc5 qc5Var;
        lj6 lj6Var3;
        y28 y28Var;
        qc5 qc5Var2;
        Object obj;
        int i2;
        hq4 hq4VarA;
        int i3;
        hq4 hq4VarA2;
        Double d;
        Double d2;
        Double dA;
        Double dA2;
        Double d3;
        Double d4;
        qc5 qc5Var3 = (qc5) composer;
        qc5Var3.g0(-660944203);
        int i4 = i | (qc5Var3.g(qi6Var) ? 4 : 2) | (qc5Var3.e(ti6Var.ordinal()) ? 32 : 16) | (qc5Var3.d(f) ? 256 : 128) | 1024 | (qc5Var3.g(nj6Var) ? 16384 : 8192) | (qc5Var3.d(f2) ? 131072 : 65536) | (qc5Var3.h(z) ? 1048576 : 524288) | (qc5Var3.e(zk6Var.ordinal()) ? 8388608 : 4194304) | (qc5Var3.g(str) ? 67108864 : 33554432) | (qc5Var3.g(modifier) ? 536870912 : 268435456);
        if (qc5Var3.V(i4 & 1, (306783379 & i4) != 306783378)) {
            qc5Var3.a0();
            if ((i & 1) == 0 || qc5Var3.D()) {
                lj6Var3 = lj6.q;
            } else {
                qc5Var3.Y();
                lj6Var3 = lj6Var;
            }
            qc5Var3.r();
            final boolean zE = bpf.e(qc5Var3);
            ((Boolean) qc5Var3.k(a)).getClass();
            rd6 rd6Var = ((pc6) qc5Var3.k(sd6.a)).a;
            if (rd6Var != null) {
                y28Var = rd6Var.d;
            } else {
                cy2 cy2Var = lmf.b;
                if (cy2Var == null) {
                    rg6.l("bundle");
                    throw null;
                }
                y28Var = cy2Var.c;
            }
            LinkedHashMap linkedHashMap = y28Var.a;
            r28 r28Var = (r28) linkedHashMap.get("jaum-reveal");
            f05 f05VarD = d(r28Var, "fade");
            f05 f05VarD2 = d(r28Var, "pop");
            final lj6 lj6Var4 = lj6Var3;
            f05 f05VarD3 = d(r28Var, "appear");
            double dDoubleValue = 1.0d;
            float fDoubleValue = (float) ((r28Var == null || (d4 = (Double) r28Var.c.get("from_scale")) == null) ? 1.0d : d4.doubleValue());
            float fDoubleValue2 = (float) ((r28Var == null || (d3 = (Double) r28Var.c.get("circle_to_scale")) == null) ? 1.0d : d3.doubleValue());
            Map map = r28Var != null ? r28Var.b : null;
            cn4 cn4Var = cn4.a;
            if (map == null) {
                map = cn4Var;
            }
            Map map2 = r28Var != null ? r28Var.c : null;
            if (map2 == null) {
                map2 = cn4Var;
            }
            w28 w28Var = (w28) map.get("pop");
            jjf jjfVar = w28Var != null ? w28Var.a : null;
            u28 u28Var = jjfVar instanceof u28 ? (u28) jjfVar : null;
            float f3 = u28Var != null ? (float) u28Var.b : 0.5f;
            float f4 = u28Var != null ? (float) u28Var.c : 0.62f;
            Double d5 = (Double) map2.get("from_scale");
            float fDoubleValue3 = d5 != null ? (float) d5.doubleValue() : 0.55f;
            w28 w28Var2 = (w28) map.get("appear");
            float fDoubleValue4 = (w28Var2 == null || (dA2 = w28Var2.a()) == null) ? 0.16f : (float) dA2.doubleValue();
            w28 w28Var3 = (w28) map.get("fade");
            float fDoubleValue5 = (w28Var3 == null || (dA = w28Var3.a()) == null) ? 0.24f : (float) dA.doubleValue();
            Double d6 = (Double) map2.get("circle_to_scale");
            final pi6 pi6Var = new pi6(0.22f, f3, f4, fDoubleValue3, fDoubleValue4, fDoubleValue5, d6 != null ? (float) d6.doubleValue() : 0.72f);
            r28 r28Var2 = (r28) linkedHashMap.get("jaum-glyph-swap");
            final f05 f05VarD4 = d(r28Var2, "out");
            final f05 f05VarD5 = d(r28Var2, "in");
            final f05 f05VarD6 = d(r28Var2, "appear");
            final float fDoubleValue6 = (float) ((r28Var2 == null || (d2 = (Double) r28Var2.c.get("to_scale")) == null) ? 1.0d : d2.doubleValue());
            if (r28Var2 != null && (d = (Double) r28Var2.c.get("from_scale")) != null) {
                dDoubleValue = d.doubleValue();
            }
            final float f5 = (float) dDoubleValue;
            Object objS = qc5Var3.S();
            if (objS == s43.a) {
                ov6 ov6Var = new ov6();
                ov6Var.a = qi6Var;
                qc5 qc5Var4 = qc5Var3;
                qc5Var4.o0(ov6Var);
                obj = ov6Var;
                qc5Var2 = qc5Var4;
            } else {
                qc5Var2 = qc5Var3;
                obj = objS;
            }
            ov6 ov6Var2 = (ov6) obj;
            if (qi6Var != null) {
                ov6Var2.a = qi6Var;
            }
            final qi6 qi6Var2 = ov6Var2.a;
            Modifier modifierL = m8b.l(modifier, f);
            js7 js7VarC = my0.c(mm5.e, false);
            int iHashCode = Long.hashCode(qc5Var2.T);
            gx8 gx8VarM = qc5Var2.m();
            Modifier modifierF = gjf.f(qc5Var2, modifierL);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var2.i0();
            if (qc5Var2.S) {
                qc5Var2.l(f63Var);
            } else {
                qc5Var2.r0();
            }
            bjf.j(l43.f, qc5Var2, js7VarC);
            bjf.j(l43.e, qc5Var2, gx8VarM);
            bjf.j(l43.g, qc5Var2, Integer.valueOf(iHashCode));
            bjf.i(qc5Var2, l43.h);
            bjf.j(l43.d, qc5Var2, modifierF);
            boolean z2 = qi6Var == null;
            Modifier modifierB = umf.b(r08.b, qi6Var == null ? 1.0f : 0.0f);
            if (zE) {
                i2 = 2;
                hq4VarA = cq4.b(f05VarD, 2);
            } else {
                i2 = 2;
                hq4VarA = cq4.b(f05VarD, 2).a(cq4.d(f05VarD, fDoubleValue2));
            }
            boolean z3 = z2;
            qc5 qc5Var5 = qc5Var2;
            boolean z4 = false;
            lq3.d(z3, modifierB, hq4VarA, zE ? cq4.c(f05VarD, i2) : cq4.c(f05VarD, i2).a(cq4.e(f05VarD, fDoubleValue2)), null, xse.k(963804947, new Function3() { // from class: ui6
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    Composer composer2 = (Composer) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((yt) obj2).getClass();
                    qc5 qc5Var6 = (qc5) composer2;
                    if (qc5Var6.V(iIntValue & 1, (iIntValue & 17) != 16)) {
                        qze.a(f - (f2 * 2.0f), null, qc5Var6, 0);
                    } else {
                        qc5Var6.Y();
                    }
                    return iic.a;
                }
            }, qc5Var2), qc5Var5, 196608, 16);
            if (qi6Var != null) {
                z4 = true;
            }
            if (zE) {
                i3 = 2;
                hq4VarA2 = cq4.b(f05VarD3, 2);
            } else {
                i3 = 2;
                hq4VarA2 = cq4.b(f05VarD3, 2).a(cq4.d(f05VarD2, fDoubleValue));
            }
            hq4 hq4Var = hq4VarA2;
            ht4 ht4VarC = zE ? cq4.c(f05VarD3, i3) : cq4.c(f05VarD3, i3).a(cq4.e(f05VarD2, fDoubleValue));
            z23 z23VarK = xse.k(1703987658, new Function3() { // from class: vi6
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    Composer composer2 = (Composer) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((yt) obj2).getClass();
                    qc5 qc5Var6 = (qc5) composer2;
                    if (qc5Var6.V(iIntValue & 1, (iIntValue & 17) != 16)) {
                        qi6 qi6Var3 = qi6Var2;
                        if (qi6Var3 == null) {
                            qc5Var6.e0(1277911295);
                            qc5Var6.q(false);
                        } else {
                            qc5Var6.e0(1277911296);
                            final boolean z5 = zE;
                            boolean zH = qc5Var6.h(z5);
                            f05 f05Var = f05VarD6;
                            boolean zI = zH | qc5Var6.i(f05Var);
                            f05 f05Var2 = f05VarD4;
                            boolean zI2 = zI | qc5Var6.i(f05Var2);
                            f05 f05Var3 = f05VarD5;
                            boolean zI3 = zI2 | qc5Var6.i(f05Var3);
                            float f6 = f5;
                            boolean zD = zI3 | qc5Var6.d(f6);
                            float f7 = fDoubleValue6;
                            boolean zD2 = zD | qc5Var6.d(f7);
                            Object objS2 = qc5Var6.S();
                            j48 j48Var = s43.a;
                            if (zD2 || objS2 == j48Var) {
                                xi6 xi6Var = new xi6(z5, f05Var, f05Var2, f05Var3, f6, f7);
                                qc5Var6.o0(xi6Var);
                                objS2 = xi6Var;
                            }
                            Function1 function1 = (Function1) objS2;
                            fs0 fs0Var = mm5.e;
                            Object objS3 = qc5Var6.S();
                            if (objS3 == j48Var) {
                                objS3 = new md6(12);
                                qc5Var6.o0(objS3);
                            }
                            Function1 function2 = (Function1) objS3;
                            final ti6 ti6Var2 = ti6Var;
                            final float f8 = f;
                            final lj6 lj6Var5 = lj6Var4;
                            final nj6 nj6Var2 = nj6Var;
                            final float f9 = f2;
                            final boolean z6 = z;
                            final zk6 zk6Var2 = zk6Var;
                            final String str2 = str;
                            final pi6 pi6Var2 = pi6Var;
                            to3.b(qi6Var3, null, function1, fs0Var, "jaum_glyph_swap", function2, xse.k(-1613613662, new db5() { // from class: yi6
                                @Override // defpackage.db5
                                public final Object invoke(Object obj5, Object obj6, Object obj7, Object obj8) {
                                    qi6 qi6Var4 = (qi6) obj6;
                                    Composer composer3 = (Composer) obj7;
                                    int iIntValue2 = ((Integer) obj8).intValue();
                                    ((ws) obj5).getClass();
                                    qi6Var4.getClass();
                                    if ((iIntValue2 & 48) == 0) {
                                        iIntValue2 |= (iIntValue2 & 64) == 0 ? ((qc5) composer3).g(qi6Var4) : ((qc5) composer3).i(qi6Var4) ? 32 : 16;
                                    }
                                    qc5 qc5Var7 = (qc5) composer3;
                                    if (qc5Var7.V(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                                        lj6 lj6Var6 = lj6.q;
                                        f25 f25Var = nj6.g;
                                        cj6.a(qi6Var4, ti6Var2, f8, lj6Var5, nj6Var2, f9, z6, z5, zk6Var2, str2, pi6Var2, qc5Var7, (iIntValue2 >> 3) & 14);
                                    } else {
                                        qc5Var7.Y();
                                    }
                                    return iic.a;
                                }
                            }, qc5Var6), qc5Var6, 1797120, 2);
                            qc5Var6.q(false);
                        }
                    } else {
                        qc5Var6.Y();
                    }
                    return iic.a;
                }
            }, qc5Var5);
            qc5 qc5Var6 = qc5Var5;
            lq3.d(z4, null, hq4Var, ht4VarC, null, z23VarK, qc5Var6, 196608, 18);
            qc5Var6.q(true);
            lj6Var2 = lj6Var4;
            qc5Var = qc5Var6;
        } else {
            qc5Var3.Y();
            lj6Var2 = lj6Var;
            qc5Var = qc5Var3;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5(ti6Var, f, lj6Var2, nj6Var, f2, z, zk6Var, str, modifier, i) { // from class: wi6
                public final /* synthetic */ zk6 X;
                public final /* synthetic */ String Y;
                public final /* synthetic */ Modifier Z;
                public final /* synthetic */ ti6 b;
                public final /* synthetic */ float c;
                public final /* synthetic */ lj6 d;
                public final /* synthetic */ nj6 e;
                public final /* synthetic */ float f;
                public final /* synthetic */ boolean g;

                @Override // defpackage.bb5
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iH = bc3.h(1);
                    cj6.b(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.X, this.Y, this.Z, (Composer) obj2, iH);
                    return iic.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:209:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:212:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:213:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:216:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:217:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:220:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:221:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:230:0x02db  */
    /* JADX WARN: Code duplicated, block: B:233:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:234:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:237:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:238:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:243:0x02ff  */
    public static final void c(final qi6 qi6Var, final sj6 sj6Var, final float f, final lj6 lj6Var, final nj6 nj6Var, final boolean z, final boolean z2, final zk6 zk6Var, final String str, final pi6 pi6Var, Composer composer, final int i, final int i2) {
        int i3;
        boolean z3;
        boolean z4;
        String str2;
        int i4;
        qc5 qc5Var;
        Object ug3Var;
        final qi6 qi6Var2;
        int i5;
        boolean z5;
        int i6;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        Object objS;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-824043982);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? qc5Var2.g(qi6Var) : qc5Var2.i(qi6Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= qc5Var2.e(sj6Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= qc5Var2.d(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= (i & 4096) == 0 ? qc5Var2.g(lj6Var) : qc5Var2.i(lj6Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= (i & 32768) == 0 ? qc5Var2.g(nj6Var) : qc5Var2.i(nj6Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            z3 = z;
            i3 |= qc5Var2.h(z3) ? 131072 : 65536;
        } else {
            z3 = z;
        }
        if ((1572864 & i) == 0) {
            z4 = z2;
            i3 |= qc5Var2.h(z4) ? 1048576 : 524288;
        } else {
            z4 = z2;
        }
        if ((i & 12582912) == 0) {
            i3 |= qc5Var2.e(zk6Var.ordinal()) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            str2 = str;
            i3 |= qc5Var2.g(str2) ? 67108864 : 33554432;
        } else {
            str2 = str;
        }
        if ((i & 805306368) == 0) {
            i3 |= (i & 1073741824) == 0 ? qc5Var2.g(pi6Var) : qc5Var2.i(pi6Var) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (qc5Var2.h(false) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if (qc5Var2.V(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 3) == 2) ? false : true)) {
            Object objS2 = qc5Var2.S();
            j48 j48Var = s43.a;
            if (objS2 == j48Var) {
                objS2 = j.f(null);
                qc5Var2.o0(objS2);
            }
            y68 y68Var = (y68) objS2;
            sj6 sj6Var2 = sj6.b;
            r08 r08Var = r08.b;
            Modifier modifierE = m8b.l(r08Var, f).e(sj6Var == sj6Var2 ? new tk6(y68Var) : r08Var);
            int i7 = i3 & 14;
            int i8 = i3 & 112;
            int i9 = 57344 & i3;
            int i10 = i3 & 7168;
            int i11 = i3 & 458752;
            int i12 = i3;
            int i13 = i12 & 3670016;
            boolean z15 = (i8 == 32) | (i7 == 4 || ((i3 & 8) != 0 && qc5Var2.i(qi6Var))) | (i9 == 16384 || ((i3 & 32768) != 0 && qc5Var2.i(nj6Var))) | (i10 == 2048 || ((i3 & 4096) != 0 && qc5Var2.i(lj6Var))) | (i11 == 131072) | (i13 == 1048576);
            int i14 = i12 & 29360128;
            boolean z16 = z15 | (i14 == 8388608);
            int i15 = i12 & 1879048192;
            boolean z17 = z16 | (i15 == 536870912 || ((i12 & 1073741824) != 0 && qc5Var2.i(pi6Var)));
            int i16 = i12 & 234881024;
            boolean z18 = z17 | (i16 == 67108864);
            int i17 = i4 & 14;
            boolean z19 = (i17 == 4) | z18;
            Object objS3 = qc5Var2.S();
            if (z19 || objS3 == j48Var) {
                qi6Var2 = qi6Var;
                i5 = 2048;
                z5 = false;
                ug3Var = new ug3(qi6Var2, sj6Var, nj6Var, lj6Var, z3, z4, zk6Var, pi6Var, str2, y68Var);
                qc5Var2.o0(ug3Var);
            } else {
                z5 = false;
                ug3Var = objS3;
                i5 = 2048;
                qi6Var2 = qi6Var;
            }
            Function1 function1 = (Function1) ug3Var;
            boolean z20 = (i8 == 32 ? true : z5) | ((i7 == 4 || ((i12 & 8) != 0 && qc5Var2.i(qi6Var2))) ? true : z5);
            if (i10 != i5) {
                i6 = i12;
                if ((i6 & 4096) == 0 || !qc5Var2.i(lj6Var)) {
                    z6 = z5;
                }
                boolean z21 = z20 | z6;
                if (i9 != 16384 || ((i6 & 32768) != 0 && qc5Var2.i(nj6Var))) {
                    z7 = true;
                } else {
                    z7 = z5;
                }
                boolean z22 = z21 | z7;
                if (i11 == 131072) {
                    z8 = true;
                } else {
                    z8 = z5;
                }
                boolean z23 = z22 | z8;
                if (i13 == 1048576) {
                    z9 = true;
                } else {
                    z9 = z5;
                }
                boolean z24 = z23 | z9;
                if (i14 == 8388608) {
                    z10 = true;
                } else {
                    z10 = z5;
                }
                boolean z25 = z24 | z10;
                if (i15 != 536870912 || ((i6 & 1073741824) != 0 && qc5Var2.i(pi6Var))) {
                    z11 = true;
                } else {
                    z11 = z5;
                }
                boolean z26 = z25 | z11;
                if (i16 == 67108864) {
                    z12 = true;
                } else {
                    z12 = z5;
                }
                boolean z27 = z26 | z12;
                if (i17 == 4) {
                    z13 = true;
                } else {
                    z13 = z5;
                }
                z14 = z27 | z13;
                objS = qc5Var2.S();
                if (z14 || objS == j48Var) {
                    Function1 function2 = new Function1() { // from class: aj6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            tj6 tj6Var = (tj6) obj;
                            tj6Var.getClass();
                            tj6Var.setAppearance(qi6Var2);
                            tj6Var.setMode(sj6Var);
                            tj6Var.setExpression(lj6Var);
                            tj6Var.setFraming(nj6Var);
                            tj6Var.setContentVisible(z);
                            tj6Var.setReduceMotion(z2);
                            tj6Var.setVoice(zk6Var);
                            tj6Var.setActivityTransition(pi6Var);
                            tj6Var.setActivity(str);
                            tj6Var.setFrozen(false);
                            return iic.a;
                        }
                    };
                    qc5Var2.o0(function2);
                    objS = function2;
                }
                qc5Var = qc5Var2;
                bc3.a(function1, modifierE, (Function1) objS, qc5Var, 0, 0);
            } else {
                i6 = i12;
            }
            z6 = true;
            boolean z28 = z20 | z6;
            if (i9 != 16384) {
                z7 = true;
            } else {
                z7 = true;
            }
            boolean z29 = z28 | z7;
            if (i11 == 131072) {
                z8 = true;
            } else {
                z8 = z5;
            }
            boolean z210 = z29 | z8;
            if (i13 == 1048576) {
                z9 = true;
            } else {
                z9 = z5;
            }
            boolean z211 = z210 | z9;
            if (i14 == 8388608) {
                z10 = true;
            } else {
                z10 = z5;
            }
            boolean z212 = z211 | z10;
            if (i15 != 536870912) {
                z11 = true;
            } else {
                z11 = true;
            }
            boolean z213 = z212 | z11;
            if (i16 == 67108864) {
                z12 = true;
            } else {
                z12 = z5;
            }
            boolean z214 = z213 | z12;
            if (i17 == 4) {
                z13 = true;
            } else {
                z13 = z5;
            }
            z14 = z214 | z13;
            objS = qc5Var2.S();
            if (z14) {
                Function1 function3 = new Function1() { // from class: aj6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        tj6 tj6Var = (tj6) obj;
                        tj6Var.getClass();
                        tj6Var.setAppearance(qi6Var2);
                        tj6Var.setMode(sj6Var);
                        tj6Var.setExpression(lj6Var);
                        tj6Var.setFraming(nj6Var);
                        tj6Var.setContentVisible(z);
                        tj6Var.setReduceMotion(z2);
                        tj6Var.setVoice(zk6Var);
                        tj6Var.setActivityTransition(pi6Var);
                        tj6Var.setActivity(str);
                        tj6Var.setFrozen(false);
                        return iic.a;
                    }
                };
                qc5Var2.o0(function3);
                objS = function3;
            } else {
                Function1 function4 = new Function1() { // from class: aj6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        tj6 tj6Var = (tj6) obj;
                        tj6Var.getClass();
                        tj6Var.setAppearance(qi6Var2);
                        tj6Var.setMode(sj6Var);
                        tj6Var.setExpression(lj6Var);
                        tj6Var.setFraming(nj6Var);
                        tj6Var.setContentVisible(z);
                        tj6Var.setReduceMotion(z2);
                        tj6Var.setVoice(zk6Var);
                        tj6Var.setActivityTransition(pi6Var);
                        tj6Var.setActivity(str);
                        tj6Var.setFrozen(false);
                        return iic.a;
                    }
                };
                qc5Var2.o0(function4);
                objS = function4;
            }
            qc5Var = qc5Var2;
            bc3.a(function1, modifierE, (Function1) objS, qc5Var, 0, 0);
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: bj6
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    cj6.c(qi6Var, sj6Var, f, lj6Var, nj6Var, z, z2, zk6Var, str, pi6Var, (Composer) obj, bc3.h(i | 1), bc3.h(i2));
                    return iic.a;
                }
            };
        }
    }

    public static final f05 d(r28 r28Var, String str) {
        w28 w28Var;
        if (r28Var == null || (w28Var = (w28) r28Var.b.get(str)) == null) {
            uk3 uk3Var = t18.a;
            return uhd.f();
        }
        uk3 uk3Var2 = t18.a;
        return t18.b(w28Var, null, 3);
    }
}
