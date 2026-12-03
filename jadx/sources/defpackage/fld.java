package defpackage;

import android.content.Context;
import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPoint;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fld {
    /* JADX WARN: Code duplicated, block: B:98:0x01ab  */
    public static final void a(z80 z80Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var;
        String strA;
        pc6 pc6Var;
        float f;
        uk0 uk0Var;
        Double dB;
        qqe wk0Var;
        rd6 rd6Var = z80Var.d;
        g9c g9cVar = rd6Var.c;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-401420821);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var2.g(z80Var) : qc5Var2.i(z80Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (qc5Var2.V(i2 & 1, (i2 & 3) != 2)) {
            LinkedHashMap linkedHashMap = z80Var.a.b;
            r03 r03Var = (r03) linkedHashMap.get("asset");
            xx2 xx2VarA = r03Var != null ? r03Var.a() : null;
            r03 r03Var2 = (r03) linkedHashMap.get("badge_asset");
            xx2 xx2VarA2 = r03Var2 != null ? r03Var2.a() : null;
            r03 r03Var3 = (r03) linkedHashMap.get("badge_glyph_asset");
            xx2 xx2VarA3 = r03Var3 != null ? r03Var3.a() : null;
            r03 r03Var4 = (r03) linkedHashMap.get("badge_glyph_size");
            pif pifVarE = r03Var4 != null ? r03Var4.e() : null;
            r03 r03Var5 = (r03) linkedHashMap.get("badge_offset");
            Double dH = r03Var5 != null ? r03Var5.h() : null;
            r03 r03Var6 = (r03) linkedHashMap.get("badge_runtime_path");
            c13 c13VarK = r03Var6 != null ? r03Var6.k() : null;
            r03 r03Var7 = (r03) linkedHashMap.get("badge_size");
            pif pifVarE2 = r03Var7 != null ? r03Var7.e() : null;
            r03 r03Var8 = (r03) linkedHashMap.get("ring_opacity");
            Double dH2 = r03Var8 != null ? r03Var8.h() : null;
            r03 r03Var9 = (r03) linkedHashMap.get("runtime_path");
            c13 c13VarK2 = r03Var9 != null ? r03Var9.k() : null;
            Double d = dH;
            double dB2 = hh3.b((r03) jq7.e("size", linkedHashMap));
            nr4 nr4Var = z80Var.c;
            pc6 pc6Var2 = (pc6) qc5Var2.k(sd6.a);
            float fC = ((p24) qc5Var2.k(h63.h)).c();
            zd6 zd6Var = rd6Var.k;
            if (c13VarK2 == null || (strA = c13VarK2.a(nr4Var)) == null || strA.length() <= 0) {
                strA = null;
            }
            boolean z = strA != null && rg6.d((String) ((tbb) zd6Var.a).getValue(), strA);
            if (pifVarE2 == null || (dB = pifVarE2.b(nr4Var)) == null) {
                pc6Var = pc6Var2;
                f = fC;
                uk0Var = null;
            } else {
                if (dB.doubleValue() <= 0.0d) {
                    dB = null;
                }
                if (dB != null) {
                    double dDoubleValue = dB.doubleValue();
                    Double dB3 = pifVarE != null ? pifVarE.b(nr4Var) : null;
                    String strD = xx2VarA3 != null ? bv4.d(bv4.b(xx2VarA3.a.a, nr4Var)) : null;
                    if (dB3 == null || dB3.doubleValue() <= 0.0d || strD == null || strD.length() == 0) {
                        xx2 xx2Var = xx2VarA2;
                        pc6Var = pc6Var2;
                        f = fC;
                        wk0Var = new wk0(b(nr4Var, pc6Var, rd6Var, z80Var, f, xx2Var, c13VarK, dDoubleValue));
                    } else {
                        wk0Var = new vk0(dB3.doubleValue(), strD);
                        pc6Var = pc6Var2;
                        f = fC;
                    }
                    uk0Var = new uk0(dDoubleValue, wk0Var, d != null ? d.doubleValue() : 1.0d);
                } else {
                    pc6Var = pc6Var2;
                    f = fC;
                    uk0Var = null;
                }
            }
            Modifier modifier = z80Var.f;
            r28 r28Var = ipb.a;
            String str = strA;
            c13 c13Var = c13VarK2;
            float f2 = f;
            Modifier modifierE = modifier.e(ipb.d(z80Var.b, nr4Var, g9cVar, null, null, null, null, null, null, qc5Var2, 0, 1016));
            if (!pc6Var.q && !rg6.d(z80Var.b.S, Boolean.TRUE)) {
                modifierE = ppb.b(modifierE);
            }
            if (str != null) {
                qc5Var2.e0(-1536689707);
                boolean zI = qc5Var2.i(zd6Var) | qc5Var2.g(str) | qc5Var2.c(dB2);
                Object objS = qc5Var2.S();
                j48 j48Var = s43.a;
                if (zI || objS == j48Var) {
                    objS = new ok0(zd6Var, str, dB2, 0);
                    qc5Var2.o0(objS);
                }
                modifierE = saf.e(modifierE, (Function1) objS);
                boolean zI2 = qc5Var2.i(zd6Var) | qc5Var2.g(str);
                Object objS2 = qc5Var2.S();
                if (zI2 || objS2 == j48Var) {
                    objS2 = new pk0(zd6Var, str, 0);
                    qc5Var2.o0(objS2);
                }
                xze.c(str, (Function1) objS2, qc5Var2);
                qc5Var2.q(false);
            } else {
                qc5Var2.e0(-1536503273);
                qc5Var2.q(false);
            }
            c(dB2, z ? null : b(nr4Var, pc6Var, rd6Var, z80Var, f2, xx2VarA, c13Var, dB2), g9cVar, dH2 != null ? dH2.doubleValue() : 0.05d, uk0Var, modifierE, qc5Var2, 0, 0);
            qc5Var = qc5Var2;
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new fg(z80Var, i, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    public static final use b(nr4 nr4Var, pc6 pc6Var, rd6 rd6Var, z80 z80Var, float f, xx2 xx2Var, c13 c13Var, double d) {
        fn fnVarA;
        bb5 bb5Var;
        String strA = c13Var != null ? c13Var.a(nr4Var) : null;
        if (!pc6Var.f && strA != null && strA.length() != 0) {
            qc6 qc6Var = rd6Var.r;
            if (qc6Var == null || (bb5Var = qc6Var.a) == null) {
                fnVarA = null;
            } else {
                Double d2 = z80Var.b.E;
                wd6 wd6Var = (wd6) bb5Var.invoke(strA, Double.valueOf(Math.max(d2 != null ? d2.doubleValue() : 1.0d, 1.0d) * d * ((double) f)));
                if (wd6Var != null) {
                    fnVarA = wd6Var.a();
                } else {
                    fnVarA = null;
                }
            }
            if (fnVarA != null) {
                return new yk0(fnVarA);
            }
        }
        String strA2 = xx2Var != null ? xx2Var.a.a(nr4Var) : null;
        if (strA2 == null || strA2.length() == 0) {
            return null;
        }
        return new xk0(strA2);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:103:0x0215  */
    /* JADX WARN: Code duplicated, block: B:105:0x0256  */
    /* JADX WARN: Code duplicated, block: B:107:0x025f  */
    /* JADX WARN: Code duplicated, block: B:109:0x026d  */
    /* JADX WARN: Code duplicated, block: B:112:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:114:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:116:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:119:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092  */
    /* JADX WARN: Code duplicated, block: B:55:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:84:0x0107  */
    /* JADX WARN: Code duplicated, block: B:87:0x0134  */
    /* JADX WARN: Code duplicated, block: B:88:0x0138  */
    /* JADX WARN: Code duplicated, block: B:91:0x0161  */
    /* JADX WARN: Code duplicated, block: B:93:0x0176  */
    /* JADX WARN: Code duplicated, block: B:96:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ef  */
    public static final void c(final double d, final use useVar, final g9c g9cVar, double d2, uk0 uk0Var, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        double d3;
        int i4;
        int i5;
        int i6;
        Modifier modifier2;
        int i7;
        boolean z;
        final double d4;
        final Modifier modifier3;
        final uk0 uk0Var2;
        sm9 sm9VarU;
        double d5;
        uk0 uk0Var3;
        r08 r08Var;
        Modifier modifier4;
        c9c c9cVar;
        long jA;
        c9c c9cVar2;
        long jA2;
        Object objS;
        qc5 qc5Var;
        final long j;
        f63 f63Var;
        nr nrVar;
        nr nrVar2;
        nr nrVar3;
        e43 e43Var;
        nr nrVar4;
        long j2;
        long jB;
        long j3;
        long j4;
        uk0 uk0Var4;
        boolean z2;
        final qqe qqeVar;
        long jB2;
        use useVar2;
        g9cVar.getClass();
        LinkedHashMap linkedHashMap = g9cVar.a;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(786932531);
        if ((i & 6) == 0) {
            i3 = (qc5Var2.c(d) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= qc5Var2.g(useVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= qc5Var2.i(g9cVar) ? 256 : 128;
        }
        int i8 = i2 & 8;
        if (i8 == 0) {
            if ((i & 3072) == 0) {
                d3 = d2;
                i3 |= qc5Var2.c(d3) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    if (qc5Var2.g(uk0Var)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        modifier2 = modifier;
                        if (qc5Var2.g(modifier2)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    if ((74899 & i3) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (qc5Var2.V(i3 & 1, z)) {
                        if (i8 != 0) {
                            d5 = 0.05d;
                        } else {
                            d5 = d3;
                        }
                        if (i4 != 0) {
                            uk0Var3 = null;
                        } else {
                            uk0Var3 = uk0Var;
                        }
                        r08Var = r08.b;
                        if (i6 != 0) {
                            modifier4 = r08Var;
                        } else {
                            modifier4 = modifier2;
                        }
                        c9cVar = (c9c) linkedHashMap.get("surfaceFillSoft");
                        if (c9cVar != null) {
                            jA = lf5.a(c9cVar, qv2.b);
                        } else {
                            jA = qv2.d;
                        }
                        c9cVar2 = (c9c) linkedHashMap.get("textPrimary");
                        if (c9cVar2 != null) {
                            jA2 = lf5.a(c9cVar2, qv2.b);
                        } else {
                            jA2 = qv2.b;
                        }
                        Modifier modifierL = m8b.l(modifier4, (float) d);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new kz(27);
                            qc5Var = qc5Var2;
                            qc5Var.o0(objS);
                        } else {
                            qc5Var = qc5Var2;
                        }
                        Modifier modifierA = sta.a(modifierL, (Function1) objS);
                        js7 js7VarC = my0.c(mm5.Y, false);
                        j = jA2;
                        int iHashCode = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM = qc5Var.m();
                        Modifier modifierF = gjf.f(qc5Var, modifierA);
                        m43.r.getClass();
                        f63Var = l43.b;
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(f63Var);
                        } else {
                            qc5Var.r0();
                        }
                        nrVar = l43.f;
                        bjf.j(nrVar, qc5Var, js7VarC);
                        nrVar2 = l43.e;
                        bjf.j(nrVar2, qc5Var, gx8VarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        nrVar3 = l43.g;
                        bjf.j(nrVar3, qc5Var, numValueOf);
                        e43Var = l43.h;
                        bjf.i(qc5Var, e43Var);
                        nrVar4 = l43.d;
                        bjf.j(nrVar4, qc5Var, modifierF);
                        if (useVar == null) {
                            y68 y68Var = azc.a;
                            j2 = qv2.e;
                            jB = azc.b(j2, tcf.d(4280625198L));
                        } else {
                            j2 = qv2.e;
                            jB = j2;
                        }
                        Modifier modifier5 = modifier4;
                        j3 = j2;
                        j4 = jA;
                        double d6 = d5;
                        qc5Var2 = qc5Var;
                        d(d, useVar, d6, jB, new qv2(jA), xy0.a.a(r08Var, mm5.e), null, qc5Var2, ((i3 >> 3) & 896) | (i3 & 126), 64);
                        if (uk0Var3 != null) {
                            qc5Var2.e0(-373967660);
                            float f = (float) uk0Var3.c;
                            Modifier modifierH = naf.h(r08Var, f, f);
                            js7 js7VarC2 = my0.c(mm5.a, false);
                            int iHashCode2 = Long.hashCode(qc5Var2.T);
                            gx8 gx8VarM2 = qc5Var2.m();
                            Modifier modifierF2 = gjf.f(qc5Var2, modifierH);
                            qc5Var2.i0();
                            if (qc5Var2.S) {
                                qc5Var2.l(f63Var);
                            } else {
                                qc5Var2.r0();
                            }
                            bjf.j(nrVar, qc5Var2, js7VarC2);
                            bjf.j(nrVar2, qc5Var2, gx8VarM2);
                            ih1.o(iHashCode2, qc5Var2, nrVar3, qc5Var2, e43Var);
                            bjf.j(nrVar4, qc5Var2, modifierF2);
                            qqeVar = uk0Var3.b;
                            if (qqeVar instanceof vk0) {
                                qc5Var2.e0(-1542988319);
                                double d7 = uk0Var3.a;
                                y68 y68Var2 = azc.a;
                                uk0Var4 = uk0Var3;
                                d(d7, null, 0.05d, azc.b(j3, tcf.d(4280625198L)), null, r08Var, xse.k(-439850886, new Function3() { // from class: qk0
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        wy0 wy0Var = (wy0) obj;
                                        Composer composer2 = (Composer) obj2;
                                        int iIntValue = ((Integer) obj3).intValue();
                                        wy0Var.getClass();
                                        if ((iIntValue & 6) == 0) {
                                            iIntValue |= ((qc5) composer2).g(wy0Var) ? 4 : 2;
                                        }
                                        qc5 qc5Var3 = (qc5) composer2;
                                        if (qc5Var3.V(iIntValue & 1, (iIntValue & 19) != 18)) {
                                            w50 w50Var = w50.a;
                                            vk0 vk0Var = (vk0) qqeVar;
                                            w50Var.a(vk0Var.a, wy0Var.a(m8b.l(r08.b, (float) vk0Var.b), mm5.e), new qv2(j), re3.b, null, qc5Var3, 199680, 16);
                                        } else {
                                            qc5Var3.Y();
                                        }
                                        return iic.a;
                                    }
                                }, qc5Var2), qc5Var2, 1794480, 0);
                                qc5Var2.q(false);
                            } else {
                                uk0Var4 = uk0Var3;
                                jB2 = j3;
                                if (qqeVar instanceof wk0) {
                                    throw ih1.n(qc5Var2, -1542991362, false);
                                }
                                qc5Var2.e0(-1542972005);
                                double d8 = uk0Var4.a;
                                useVar2 = ((wk0) qqeVar).a;
                                if (useVar2 == null) {
                                    y68 y68Var3 = azc.a;
                                    jB2 = azc.b(jB2, tcf.d(4280625198L));
                                }
                                d(d8, useVar2, 0.05d, jB2, new qv2(j4), r08Var, null, qc5Var2, 196992, 64);
                                qc5Var2.q(false);
                            }
                            z2 = true;
                            qc5Var2.q(true);
                            qc5Var2.q(false);
                        } else {
                            uk0Var4 = uk0Var3;
                            z2 = true;
                            qc5Var2.e0(-372921131);
                            qc5Var2.q(false);
                        }
                        qc5Var2.q(z2);
                        uk0Var2 = uk0Var4;
                        d4 = d6;
                        modifier3 = modifier5;
                    } else {
                        qc5Var2.Y();
                        d4 = d3;
                        modifier3 = modifier2;
                        uk0Var2 = uk0Var;
                    }
                    sm9VarU = qc5Var2.u();
                    if (sm9VarU != null) {
                        sm9VarU.d = new bb5() { // from class: rk0
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                fld.c(d, useVar, g9cVar, d4, uk0Var2, modifier3, (Composer) obj, bc3.h(i | 1), i2);
                                return iic.a;
                            }
                        };
                    }
                }
                i3 |= 196608;
                modifier2 = modifier;
                if ((74899 & i3) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (qc5Var2.V(i3 & 1, z)) {
                    if (i8 != 0) {
                        d5 = 0.05d;
                    } else {
                        d5 = d3;
                    }
                    if (i4 != 0) {
                        uk0Var3 = null;
                    } else {
                        uk0Var3 = uk0Var;
                    }
                    r08Var = r08.b;
                    if (i6 != 0) {
                        modifier4 = r08Var;
                    } else {
                        modifier4 = modifier2;
                    }
                    c9cVar = (c9c) linkedHashMap.get("surfaceFillSoft");
                    if (c9cVar != null) {
                        jA = lf5.a(c9cVar, qv2.b);
                    } else {
                        jA = qv2.d;
                    }
                    c9cVar2 = (c9c) linkedHashMap.get("textPrimary");
                    if (c9cVar2 != null) {
                        jA2 = lf5.a(c9cVar2, qv2.b);
                    } else {
                        jA2 = qv2.b;
                    }
                    Modifier modifierL2 = m8b.l(modifier4, (float) d);
                    objS = qc5Var2.S();
                    if (objS == s43.a) {
                        objS = new kz(27);
                        qc5Var = qc5Var2;
                        qc5Var.o0(objS);
                    } else {
                        qc5Var = qc5Var2;
                    }
                    Modifier modifierA2 = sta.a(modifierL2, (Function1) objS);
                    js7 js7VarC3 = my0.c(mm5.Y, false);
                    j = jA2;
                    int iHashCode3 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM3 = qc5Var.m();
                    Modifier modifierF3 = gjf.f(qc5Var, modifierA2);
                    m43.r.getClass();
                    f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    nrVar = l43.f;
                    bjf.j(nrVar, qc5Var, js7VarC3);
                    nrVar2 = l43.e;
                    bjf.j(nrVar2, qc5Var, gx8VarM3);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    nrVar3 = l43.g;
                    bjf.j(nrVar3, qc5Var, numValueOf2);
                    e43Var = l43.h;
                    bjf.i(qc5Var, e43Var);
                    nrVar4 = l43.d;
                    bjf.j(nrVar4, qc5Var, modifierF3);
                    if (useVar == null) {
                        y68 y68Var4 = azc.a;
                        j2 = qv2.e;
                        jB = azc.b(j2, tcf.d(4280625198L));
                    } else {
                        j2 = qv2.e;
                        jB = j2;
                    }
                    Modifier modifier6 = modifier4;
                    j3 = j2;
                    j4 = jA;
                    double d9 = d5;
                    qc5Var2 = qc5Var;
                    d(d, useVar, d9, jB, new qv2(jA), xy0.a.a(r08Var, mm5.e), null, qc5Var2, ((i3 >> 3) & 896) | (i3 & 126), 64);
                    if (uk0Var3 != null) {
                        qc5Var2.e0(-373967660);
                        float f2 = (float) uk0Var3.c;
                        Modifier modifierH2 = naf.h(r08Var, f2, f2);
                        js7 js7VarC4 = my0.c(mm5.a, false);
                        int iHashCode4 = Long.hashCode(qc5Var2.T);
                        gx8 gx8VarM4 = qc5Var2.m();
                        Modifier modifierF4 = gjf.f(qc5Var2, modifierH2);
                        qc5Var2.i0();
                        if (qc5Var2.S) {
                            qc5Var2.l(f63Var);
                        } else {
                            qc5Var2.r0();
                        }
                        bjf.j(nrVar, qc5Var2, js7VarC4);
                        bjf.j(nrVar2, qc5Var2, gx8VarM4);
                        ih1.o(iHashCode4, qc5Var2, nrVar3, qc5Var2, e43Var);
                        bjf.j(nrVar4, qc5Var2, modifierF4);
                        qqeVar = uk0Var3.b;
                        if (qqeVar instanceof vk0) {
                            qc5Var2.e0(-1542988319);
                            double d10 = uk0Var3.a;
                            y68 y68Var5 = azc.a;
                            uk0Var4 = uk0Var3;
                            d(d10, null, 0.05d, azc.b(j3, tcf.d(4280625198L)), null, r08Var, xse.k(-439850886, new Function3() { // from class: qk0
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    wy0 wy0Var = (wy0) obj;
                                    Composer composer2 = (Composer) obj2;
                                    int iIntValue = ((Integer) obj3).intValue();
                                    wy0Var.getClass();
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= ((qc5) composer2).g(wy0Var) ? 4 : 2;
                                    }
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.V(iIntValue & 1, (iIntValue & 19) != 18)) {
                                        w50 w50Var = w50.a;
                                        vk0 vk0Var = (vk0) qqeVar;
                                        w50Var.a(vk0Var.a, wy0Var.a(m8b.l(r08.b, (float) vk0Var.b), mm5.e), new qv2(j), re3.b, null, qc5Var3, 199680, 16);
                                    } else {
                                        qc5Var3.Y();
                                    }
                                    return iic.a;
                                }
                            }, qc5Var2), qc5Var2, 1794480, 0);
                            qc5Var2.q(false);
                        } else {
                            uk0Var4 = uk0Var3;
                            jB2 = j3;
                            if (qqeVar instanceof wk0) {
                                throw ih1.n(qc5Var2, -1542991362, false);
                            }
                            qc5Var2.e0(-1542972005);
                            double d11 = uk0Var4.a;
                            useVar2 = ((wk0) qqeVar).a;
                            if (useVar2 == null) {
                                y68 y68Var6 = azc.a;
                                jB2 = azc.b(jB2, tcf.d(4280625198L));
                            }
                            d(d11, useVar2, 0.05d, jB2, new qv2(j4), r08Var, null, qc5Var2, 196992, 64);
                            qc5Var2.q(false);
                        }
                        z2 = true;
                        qc5Var2.q(true);
                        qc5Var2.q(false);
                    } else {
                        uk0Var4 = uk0Var3;
                        z2 = true;
                        qc5Var2.e0(-372921131);
                        qc5Var2.q(false);
                    }
                    qc5Var2.q(z2);
                    uk0Var2 = uk0Var4;
                    d4 = d9;
                    modifier3 = modifier6;
                } else {
                    qc5Var2.Y();
                    d4 = d3;
                    modifier3 = modifier2;
                    uk0Var2 = uk0Var;
                }
                sm9VarU = qc5Var2.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new bb5() { // from class: rk0
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            fld.c(d, useVar, g9cVar, d4, uk0Var2, modifier3, (Composer) obj, bc3.h(i | 1), i2);
                            return iic.a;
                        }
                    };
                }
            }
            i3 |= 24576;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    modifier2 = modifier;
                    if (qc5Var2.g(modifier2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((74899 & i3) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (qc5Var2.V(i3 & 1, z)) {
                    if (i8 != 0) {
                        d5 = 0.05d;
                    } else {
                        d5 = d3;
                    }
                    if (i4 != 0) {
                        uk0Var3 = null;
                    } else {
                        uk0Var3 = uk0Var;
                    }
                    r08Var = r08.b;
                    if (i6 != 0) {
                        modifier4 = r08Var;
                    } else {
                        modifier4 = modifier2;
                    }
                    c9cVar = (c9c) linkedHashMap.get("surfaceFillSoft");
                    if (c9cVar != null) {
                        jA = lf5.a(c9cVar, qv2.b);
                    } else {
                        jA = qv2.d;
                    }
                    c9cVar2 = (c9c) linkedHashMap.get("textPrimary");
                    if (c9cVar2 != null) {
                        jA2 = lf5.a(c9cVar2, qv2.b);
                    } else {
                        jA2 = qv2.b;
                    }
                    Modifier modifierL3 = m8b.l(modifier4, (float) d);
                    objS = qc5Var2.S();
                    if (objS == s43.a) {
                        objS = new kz(27);
                        qc5Var = qc5Var2;
                        qc5Var.o0(objS);
                    } else {
                        qc5Var = qc5Var2;
                    }
                    Modifier modifierA3 = sta.a(modifierL3, (Function1) objS);
                    js7 js7VarC5 = my0.c(mm5.Y, false);
                    j = jA2;
                    int iHashCode5 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM5 = qc5Var.m();
                    Modifier modifierF5 = gjf.f(qc5Var, modifierA3);
                    m43.r.getClass();
                    f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    nrVar = l43.f;
                    bjf.j(nrVar, qc5Var, js7VarC5);
                    nrVar2 = l43.e;
                    bjf.j(nrVar2, qc5Var, gx8VarM5);
                    Integer numValueOf3 = Integer.valueOf(iHashCode5);
                    nrVar3 = l43.g;
                    bjf.j(nrVar3, qc5Var, numValueOf3);
                    e43Var = l43.h;
                    bjf.i(qc5Var, e43Var);
                    nrVar4 = l43.d;
                    bjf.j(nrVar4, qc5Var, modifierF5);
                    if (useVar == null) {
                        y68 y68Var7 = azc.a;
                        j2 = qv2.e;
                        jB = azc.b(j2, tcf.d(4280625198L));
                    } else {
                        j2 = qv2.e;
                        jB = j2;
                    }
                    Modifier modifier7 = modifier4;
                    j3 = j2;
                    j4 = jA;
                    double d12 = d5;
                    qc5Var2 = qc5Var;
                    d(d, useVar, d12, jB, new qv2(jA), xy0.a.a(r08Var, mm5.e), null, qc5Var2, ((i3 >> 3) & 896) | (i3 & 126), 64);
                    if (uk0Var3 != null) {
                        qc5Var2.e0(-373967660);
                        float f3 = (float) uk0Var3.c;
                        Modifier modifierH3 = naf.h(r08Var, f3, f3);
                        js7 js7VarC6 = my0.c(mm5.a, false);
                        int iHashCode6 = Long.hashCode(qc5Var2.T);
                        gx8 gx8VarM6 = qc5Var2.m();
                        Modifier modifierF6 = gjf.f(qc5Var2, modifierH3);
                        qc5Var2.i0();
                        if (qc5Var2.S) {
                            qc5Var2.l(f63Var);
                        } else {
                            qc5Var2.r0();
                        }
                        bjf.j(nrVar, qc5Var2, js7VarC6);
                        bjf.j(nrVar2, qc5Var2, gx8VarM6);
                        ih1.o(iHashCode6, qc5Var2, nrVar3, qc5Var2, e43Var);
                        bjf.j(nrVar4, qc5Var2, modifierF6);
                        qqeVar = uk0Var3.b;
                        if (qqeVar instanceof vk0) {
                            qc5Var2.e0(-1542988319);
                            double d13 = uk0Var3.a;
                            y68 y68Var8 = azc.a;
                            uk0Var4 = uk0Var3;
                            d(d13, null, 0.05d, azc.b(j3, tcf.d(4280625198L)), null, r08Var, xse.k(-439850886, new Function3() { // from class: qk0
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    wy0 wy0Var = (wy0) obj;
                                    Composer composer2 = (Composer) obj2;
                                    int iIntValue = ((Integer) obj3).intValue();
                                    wy0Var.getClass();
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= ((qc5) composer2).g(wy0Var) ? 4 : 2;
                                    }
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.V(iIntValue & 1, (iIntValue & 19) != 18)) {
                                        w50 w50Var = w50.a;
                                        vk0 vk0Var = (vk0) qqeVar;
                                        w50Var.a(vk0Var.a, wy0Var.a(m8b.l(r08.b, (float) vk0Var.b), mm5.e), new qv2(j), re3.b, null, qc5Var3, 199680, 16);
                                    } else {
                                        qc5Var3.Y();
                                    }
                                    return iic.a;
                                }
                            }, qc5Var2), qc5Var2, 1794480, 0);
                            qc5Var2.q(false);
                        } else {
                            uk0Var4 = uk0Var3;
                            jB2 = j3;
                            if (qqeVar instanceof wk0) {
                                throw ih1.n(qc5Var2, -1542991362, false);
                            }
                            qc5Var2.e0(-1542972005);
                            double d14 = uk0Var4.a;
                            useVar2 = ((wk0) qqeVar).a;
                            if (useVar2 == null) {
                                y68 y68Var9 = azc.a;
                                jB2 = azc.b(jB2, tcf.d(4280625198L));
                            }
                            d(d14, useVar2, 0.05d, jB2, new qv2(j4), r08Var, null, qc5Var2, 196992, 64);
                            qc5Var2.q(false);
                        }
                        z2 = true;
                        qc5Var2.q(true);
                        qc5Var2.q(false);
                    } else {
                        uk0Var4 = uk0Var3;
                        z2 = true;
                        qc5Var2.e0(-372921131);
                        qc5Var2.q(false);
                    }
                    qc5Var2.q(z2);
                    uk0Var2 = uk0Var4;
                    d4 = d12;
                    modifier3 = modifier7;
                } else {
                    qc5Var2.Y();
                    d4 = d3;
                    modifier3 = modifier2;
                    uk0Var2 = uk0Var;
                }
                sm9VarU = qc5Var2.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new bb5() { // from class: rk0
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            fld.c(d, useVar, g9cVar, d4, uk0Var2, modifier3, (Composer) obj, bc3.h(i | 1), i2);
                            return iic.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            modifier2 = modifier;
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (qc5Var2.V(i3 & 1, z)) {
                if (i8 != 0) {
                    d5 = 0.05d;
                } else {
                    d5 = d3;
                }
                if (i4 != 0) {
                    uk0Var3 = null;
                } else {
                    uk0Var3 = uk0Var;
                }
                r08Var = r08.b;
                if (i6 != 0) {
                    modifier4 = r08Var;
                } else {
                    modifier4 = modifier2;
                }
                c9cVar = (c9c) linkedHashMap.get("surfaceFillSoft");
                if (c9cVar != null) {
                    jA = lf5.a(c9cVar, qv2.b);
                } else {
                    jA = qv2.d;
                }
                c9cVar2 = (c9c) linkedHashMap.get("textPrimary");
                if (c9cVar2 != null) {
                    jA2 = lf5.a(c9cVar2, qv2.b);
                } else {
                    jA2 = qv2.b;
                }
                Modifier modifierL4 = m8b.l(modifier4, (float) d);
                objS = qc5Var2.S();
                if (objS == s43.a) {
                    objS = new kz(27);
                    qc5Var = qc5Var2;
                    qc5Var.o0(objS);
                } else {
                    qc5Var = qc5Var2;
                }
                Modifier modifierA4 = sta.a(modifierL4, (Function1) objS);
                js7 js7VarC7 = my0.c(mm5.Y, false);
                j = jA2;
                int iHashCode7 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM7 = qc5Var.m();
                Modifier modifierF7 = gjf.f(qc5Var, modifierA4);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                nrVar = l43.f;
                bjf.j(nrVar, qc5Var, js7VarC7);
                nrVar2 = l43.e;
                bjf.j(nrVar2, qc5Var, gx8VarM7);
                Integer numValueOf4 = Integer.valueOf(iHashCode7);
                nrVar3 = l43.g;
                bjf.j(nrVar3, qc5Var, numValueOf4);
                e43Var = l43.h;
                bjf.i(qc5Var, e43Var);
                nrVar4 = l43.d;
                bjf.j(nrVar4, qc5Var, modifierF7);
                if (useVar == null) {
                    y68 y68Var10 = azc.a;
                    j2 = qv2.e;
                    jB = azc.b(j2, tcf.d(4280625198L));
                } else {
                    j2 = qv2.e;
                    jB = j2;
                }
                Modifier modifier8 = modifier4;
                j3 = j2;
                j4 = jA;
                double d15 = d5;
                qc5Var2 = qc5Var;
                d(d, useVar, d15, jB, new qv2(jA), xy0.a.a(r08Var, mm5.e), null, qc5Var2, ((i3 >> 3) & 896) | (i3 & 126), 64);
                if (uk0Var3 != null) {
                    qc5Var2.e0(-373967660);
                    float f4 = (float) uk0Var3.c;
                    Modifier modifierH4 = naf.h(r08Var, f4, f4);
                    js7 js7VarC8 = my0.c(mm5.a, false);
                    int iHashCode8 = Long.hashCode(qc5Var2.T);
                    gx8 gx8VarM8 = qc5Var2.m();
                    Modifier modifierF8 = gjf.f(qc5Var2, modifierH4);
                    qc5Var2.i0();
                    if (qc5Var2.S) {
                        qc5Var2.l(f63Var);
                    } else {
                        qc5Var2.r0();
                    }
                    bjf.j(nrVar, qc5Var2, js7VarC8);
                    bjf.j(nrVar2, qc5Var2, gx8VarM8);
                    ih1.o(iHashCode8, qc5Var2, nrVar3, qc5Var2, e43Var);
                    bjf.j(nrVar4, qc5Var2, modifierF8);
                    qqeVar = uk0Var3.b;
                    if (qqeVar instanceof vk0) {
                        qc5Var2.e0(-1542988319);
                        double d16 = uk0Var3.a;
                        y68 y68Var11 = azc.a;
                        uk0Var4 = uk0Var3;
                        d(d16, null, 0.05d, azc.b(j3, tcf.d(4280625198L)), null, r08Var, xse.k(-439850886, new Function3() { // from class: qk0
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                wy0 wy0Var = (wy0) obj;
                                Composer composer2 = (Composer) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                wy0Var.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= ((qc5) composer2).g(wy0Var) ? 4 : 2;
                                }
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.V(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    w50 w50Var = w50.a;
                                    vk0 vk0Var = (vk0) qqeVar;
                                    w50Var.a(vk0Var.a, wy0Var.a(m8b.l(r08.b, (float) vk0Var.b), mm5.e), new qv2(j), re3.b, null, qc5Var3, 199680, 16);
                                } else {
                                    qc5Var3.Y();
                                }
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, 1794480, 0);
                        qc5Var2.q(false);
                    } else {
                        uk0Var4 = uk0Var3;
                        jB2 = j3;
                        if (qqeVar instanceof wk0) {
                            throw ih1.n(qc5Var2, -1542991362, false);
                        }
                        qc5Var2.e0(-1542972005);
                        double d17 = uk0Var4.a;
                        useVar2 = ((wk0) qqeVar).a;
                        if (useVar2 == null) {
                            y68 y68Var12 = azc.a;
                            jB2 = azc.b(jB2, tcf.d(4280625198L));
                        }
                        d(d17, useVar2, 0.05d, jB2, new qv2(j4), r08Var, null, qc5Var2, 196992, 64);
                        qc5Var2.q(false);
                    }
                    z2 = true;
                    qc5Var2.q(true);
                    qc5Var2.q(false);
                } else {
                    uk0Var4 = uk0Var3;
                    z2 = true;
                    qc5Var2.e0(-372921131);
                    qc5Var2.q(false);
                }
                qc5Var2.q(z2);
                uk0Var2 = uk0Var4;
                d4 = d15;
                modifier3 = modifier8;
            } else {
                qc5Var2.Y();
                d4 = d3;
                modifier3 = modifier2;
                uk0Var2 = uk0Var;
            }
            sm9VarU = qc5Var2.u();
            if (sm9VarU != null) {
                sm9VarU.d = new bb5() { // from class: rk0
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        fld.c(d, useVar, g9cVar, d4, uk0Var2, modifier3, (Composer) obj, bc3.h(i | 1), i2);
                        return iic.a;
                    }
                };
            }
        }
        i3 |= 3072;
        d3 = d2;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                if (qc5Var2.g(uk0Var)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    modifier2 = modifier;
                    if (qc5Var2.g(modifier2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((74899 & i3) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (qc5Var2.V(i3 & 1, z)) {
                    if (i8 != 0) {
                        d5 = 0.05d;
                    } else {
                        d5 = d3;
                    }
                    if (i4 != 0) {
                        uk0Var3 = null;
                    } else {
                        uk0Var3 = uk0Var;
                    }
                    r08Var = r08.b;
                    if (i6 != 0) {
                        modifier4 = r08Var;
                    } else {
                        modifier4 = modifier2;
                    }
                    c9cVar = (c9c) linkedHashMap.get("surfaceFillSoft");
                    if (c9cVar != null) {
                        jA = lf5.a(c9cVar, qv2.b);
                    } else {
                        jA = qv2.d;
                    }
                    c9cVar2 = (c9c) linkedHashMap.get("textPrimary");
                    if (c9cVar2 != null) {
                        jA2 = lf5.a(c9cVar2, qv2.b);
                    } else {
                        jA2 = qv2.b;
                    }
                    Modifier modifierL5 = m8b.l(modifier4, (float) d);
                    objS = qc5Var2.S();
                    if (objS == s43.a) {
                        objS = new kz(27);
                        qc5Var = qc5Var2;
                        qc5Var.o0(objS);
                    } else {
                        qc5Var = qc5Var2;
                    }
                    Modifier modifierA5 = sta.a(modifierL5, (Function1) objS);
                    js7 js7VarC9 = my0.c(mm5.Y, false);
                    j = jA2;
                    int iHashCode9 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM9 = qc5Var.m();
                    Modifier modifierF9 = gjf.f(qc5Var, modifierA5);
                    m43.r.getClass();
                    f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    nrVar = l43.f;
                    bjf.j(nrVar, qc5Var, js7VarC9);
                    nrVar2 = l43.e;
                    bjf.j(nrVar2, qc5Var, gx8VarM9);
                    Integer numValueOf5 = Integer.valueOf(iHashCode9);
                    nrVar3 = l43.g;
                    bjf.j(nrVar3, qc5Var, numValueOf5);
                    e43Var = l43.h;
                    bjf.i(qc5Var, e43Var);
                    nrVar4 = l43.d;
                    bjf.j(nrVar4, qc5Var, modifierF9);
                    if (useVar == null) {
                        y68 y68Var13 = azc.a;
                        j2 = qv2.e;
                        jB = azc.b(j2, tcf.d(4280625198L));
                    } else {
                        j2 = qv2.e;
                        jB = j2;
                    }
                    Modifier modifier9 = modifier4;
                    j3 = j2;
                    j4 = jA;
                    double d18 = d5;
                    qc5Var2 = qc5Var;
                    d(d, useVar, d18, jB, new qv2(jA), xy0.a.a(r08Var, mm5.e), null, qc5Var2, ((i3 >> 3) & 896) | (i3 & 126), 64);
                    if (uk0Var3 != null) {
                        qc5Var2.e0(-373967660);
                        float f5 = (float) uk0Var3.c;
                        Modifier modifierH5 = naf.h(r08Var, f5, f5);
                        js7 js7VarC10 = my0.c(mm5.a, false);
                        int iHashCode10 = Long.hashCode(qc5Var2.T);
                        gx8 gx8VarM10 = qc5Var2.m();
                        Modifier modifierF10 = gjf.f(qc5Var2, modifierH5);
                        qc5Var2.i0();
                        if (qc5Var2.S) {
                            qc5Var2.l(f63Var);
                        } else {
                            qc5Var2.r0();
                        }
                        bjf.j(nrVar, qc5Var2, js7VarC10);
                        bjf.j(nrVar2, qc5Var2, gx8VarM10);
                        ih1.o(iHashCode10, qc5Var2, nrVar3, qc5Var2, e43Var);
                        bjf.j(nrVar4, qc5Var2, modifierF10);
                        qqeVar = uk0Var3.b;
                        if (qqeVar instanceof vk0) {
                            qc5Var2.e0(-1542988319);
                            double d19 = uk0Var3.a;
                            y68 y68Var14 = azc.a;
                            uk0Var4 = uk0Var3;
                            d(d19, null, 0.05d, azc.b(j3, tcf.d(4280625198L)), null, r08Var, xse.k(-439850886, new Function3() { // from class: qk0
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    wy0 wy0Var = (wy0) obj;
                                    Composer composer2 = (Composer) obj2;
                                    int iIntValue = ((Integer) obj3).intValue();
                                    wy0Var.getClass();
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= ((qc5) composer2).g(wy0Var) ? 4 : 2;
                                    }
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.V(iIntValue & 1, (iIntValue & 19) != 18)) {
                                        w50 w50Var = w50.a;
                                        vk0 vk0Var = (vk0) qqeVar;
                                        w50Var.a(vk0Var.a, wy0Var.a(m8b.l(r08.b, (float) vk0Var.b), mm5.e), new qv2(j), re3.b, null, qc5Var3, 199680, 16);
                                    } else {
                                        qc5Var3.Y();
                                    }
                                    return iic.a;
                                }
                            }, qc5Var2), qc5Var2, 1794480, 0);
                            qc5Var2.q(false);
                        } else {
                            uk0Var4 = uk0Var3;
                            jB2 = j3;
                            if (qqeVar instanceof wk0) {
                                throw ih1.n(qc5Var2, -1542991362, false);
                            }
                            qc5Var2.e0(-1542972005);
                            double d110 = uk0Var4.a;
                            useVar2 = ((wk0) qqeVar).a;
                            if (useVar2 == null) {
                                y68 y68Var15 = azc.a;
                                jB2 = azc.b(jB2, tcf.d(4280625198L));
                            }
                            d(d110, useVar2, 0.05d, jB2, new qv2(j4), r08Var, null, qc5Var2, 196992, 64);
                            qc5Var2.q(false);
                        }
                        z2 = true;
                        qc5Var2.q(true);
                        qc5Var2.q(false);
                    } else {
                        uk0Var4 = uk0Var3;
                        z2 = true;
                        qc5Var2.e0(-372921131);
                        qc5Var2.q(false);
                    }
                    qc5Var2.q(z2);
                    uk0Var2 = uk0Var4;
                    d4 = d18;
                    modifier3 = modifier9;
                } else {
                    qc5Var2.Y();
                    d4 = d3;
                    modifier3 = modifier2;
                    uk0Var2 = uk0Var;
                }
                sm9VarU = qc5Var2.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new bb5() { // from class: rk0
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            fld.c(d, useVar, g9cVar, d4, uk0Var2, modifier3, (Composer) obj, bc3.h(i | 1), i2);
                            return iic.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            modifier2 = modifier;
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (qc5Var2.V(i3 & 1, z)) {
                if (i8 != 0) {
                    d5 = 0.05d;
                } else {
                    d5 = d3;
                }
                if (i4 != 0) {
                    uk0Var3 = null;
                } else {
                    uk0Var3 = uk0Var;
                }
                r08Var = r08.b;
                if (i6 != 0) {
                    modifier4 = r08Var;
                } else {
                    modifier4 = modifier2;
                }
                c9cVar = (c9c) linkedHashMap.get("surfaceFillSoft");
                if (c9cVar != null) {
                    jA = lf5.a(c9cVar, qv2.b);
                } else {
                    jA = qv2.d;
                }
                c9cVar2 = (c9c) linkedHashMap.get("textPrimary");
                if (c9cVar2 != null) {
                    jA2 = lf5.a(c9cVar2, qv2.b);
                } else {
                    jA2 = qv2.b;
                }
                Modifier modifierL6 = m8b.l(modifier4, (float) d);
                objS = qc5Var2.S();
                if (objS == s43.a) {
                    objS = new kz(27);
                    qc5Var = qc5Var2;
                    qc5Var.o0(objS);
                } else {
                    qc5Var = qc5Var2;
                }
                Modifier modifierA6 = sta.a(modifierL6, (Function1) objS);
                js7 js7VarC11 = my0.c(mm5.Y, false);
                j = jA2;
                int iHashCode11 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM11 = qc5Var.m();
                Modifier modifierF11 = gjf.f(qc5Var, modifierA6);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                nrVar = l43.f;
                bjf.j(nrVar, qc5Var, js7VarC11);
                nrVar2 = l43.e;
                bjf.j(nrVar2, qc5Var, gx8VarM11);
                Integer numValueOf6 = Integer.valueOf(iHashCode11);
                nrVar3 = l43.g;
                bjf.j(nrVar3, qc5Var, numValueOf6);
                e43Var = l43.h;
                bjf.i(qc5Var, e43Var);
                nrVar4 = l43.d;
                bjf.j(nrVar4, qc5Var, modifierF11);
                if (useVar == null) {
                    y68 y68Var16 = azc.a;
                    j2 = qv2.e;
                    jB = azc.b(j2, tcf.d(4280625198L));
                } else {
                    j2 = qv2.e;
                    jB = j2;
                }
                Modifier modifier10 = modifier4;
                j3 = j2;
                j4 = jA;
                double d111 = d5;
                qc5Var2 = qc5Var;
                d(d, useVar, d111, jB, new qv2(jA), xy0.a.a(r08Var, mm5.e), null, qc5Var2, ((i3 >> 3) & 896) | (i3 & 126), 64);
                if (uk0Var3 != null) {
                    qc5Var2.e0(-373967660);
                    float f6 = (float) uk0Var3.c;
                    Modifier modifierH6 = naf.h(r08Var, f6, f6);
                    js7 js7VarC12 = my0.c(mm5.a, false);
                    int iHashCode12 = Long.hashCode(qc5Var2.T);
                    gx8 gx8VarM12 = qc5Var2.m();
                    Modifier modifierF12 = gjf.f(qc5Var2, modifierH6);
                    qc5Var2.i0();
                    if (qc5Var2.S) {
                        qc5Var2.l(f63Var);
                    } else {
                        qc5Var2.r0();
                    }
                    bjf.j(nrVar, qc5Var2, js7VarC12);
                    bjf.j(nrVar2, qc5Var2, gx8VarM12);
                    ih1.o(iHashCode12, qc5Var2, nrVar3, qc5Var2, e43Var);
                    bjf.j(nrVar4, qc5Var2, modifierF12);
                    qqeVar = uk0Var3.b;
                    if (qqeVar instanceof vk0) {
                        qc5Var2.e0(-1542988319);
                        double d112 = uk0Var3.a;
                        y68 y68Var17 = azc.a;
                        uk0Var4 = uk0Var3;
                        d(d112, null, 0.05d, azc.b(j3, tcf.d(4280625198L)), null, r08Var, xse.k(-439850886, new Function3() { // from class: qk0
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                wy0 wy0Var = (wy0) obj;
                                Composer composer2 = (Composer) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                wy0Var.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= ((qc5) composer2).g(wy0Var) ? 4 : 2;
                                }
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.V(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    w50 w50Var = w50.a;
                                    vk0 vk0Var = (vk0) qqeVar;
                                    w50Var.a(vk0Var.a, wy0Var.a(m8b.l(r08.b, (float) vk0Var.b), mm5.e), new qv2(j), re3.b, null, qc5Var3, 199680, 16);
                                } else {
                                    qc5Var3.Y();
                                }
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, 1794480, 0);
                        qc5Var2.q(false);
                    } else {
                        uk0Var4 = uk0Var3;
                        jB2 = j3;
                        if (qqeVar instanceof wk0) {
                            throw ih1.n(qc5Var2, -1542991362, false);
                        }
                        qc5Var2.e0(-1542972005);
                        double d113 = uk0Var4.a;
                        useVar2 = ((wk0) qqeVar).a;
                        if (useVar2 == null) {
                            y68 y68Var18 = azc.a;
                            jB2 = azc.b(jB2, tcf.d(4280625198L));
                        }
                        d(d113, useVar2, 0.05d, jB2, new qv2(j4), r08Var, null, qc5Var2, 196992, 64);
                        qc5Var2.q(false);
                    }
                    z2 = true;
                    qc5Var2.q(true);
                    qc5Var2.q(false);
                } else {
                    uk0Var4 = uk0Var3;
                    z2 = true;
                    qc5Var2.e0(-372921131);
                    qc5Var2.q(false);
                }
                qc5Var2.q(z2);
                uk0Var2 = uk0Var4;
                d4 = d111;
                modifier3 = modifier10;
            } else {
                qc5Var2.Y();
                d4 = d3;
                modifier3 = modifier2;
                uk0Var2 = uk0Var;
            }
            sm9VarU = qc5Var2.u();
            if (sm9VarU != null) {
                sm9VarU.d = new bb5() { // from class: rk0
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        fld.c(d, useVar, g9cVar, d4, uk0Var2, modifier3, (Composer) obj, bc3.h(i | 1), i2);
                        return iic.a;
                    }
                };
            }
        }
        i3 |= 24576;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                modifier2 = modifier;
                if (qc5Var2.g(modifier2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (qc5Var2.V(i3 & 1, z)) {
                if (i8 != 0) {
                    d5 = 0.05d;
                } else {
                    d5 = d3;
                }
                if (i4 != 0) {
                    uk0Var3 = null;
                } else {
                    uk0Var3 = uk0Var;
                }
                r08Var = r08.b;
                if (i6 != 0) {
                    modifier4 = r08Var;
                } else {
                    modifier4 = modifier2;
                }
                c9cVar = (c9c) linkedHashMap.get("surfaceFillSoft");
                if (c9cVar != null) {
                    jA = lf5.a(c9cVar, qv2.b);
                } else {
                    jA = qv2.d;
                }
                c9cVar2 = (c9c) linkedHashMap.get("textPrimary");
                if (c9cVar2 != null) {
                    jA2 = lf5.a(c9cVar2, qv2.b);
                } else {
                    jA2 = qv2.b;
                }
                Modifier modifierL7 = m8b.l(modifier4, (float) d);
                objS = qc5Var2.S();
                if (objS == s43.a) {
                    objS = new kz(27);
                    qc5Var = qc5Var2;
                    qc5Var.o0(objS);
                } else {
                    qc5Var = qc5Var2;
                }
                Modifier modifierA7 = sta.a(modifierL7, (Function1) objS);
                js7 js7VarC13 = my0.c(mm5.Y, false);
                j = jA2;
                int iHashCode13 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM13 = qc5Var.m();
                Modifier modifierF13 = gjf.f(qc5Var, modifierA7);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                nrVar = l43.f;
                bjf.j(nrVar, qc5Var, js7VarC13);
                nrVar2 = l43.e;
                bjf.j(nrVar2, qc5Var, gx8VarM13);
                Integer numValueOf7 = Integer.valueOf(iHashCode13);
                nrVar3 = l43.g;
                bjf.j(nrVar3, qc5Var, numValueOf7);
                e43Var = l43.h;
                bjf.i(qc5Var, e43Var);
                nrVar4 = l43.d;
                bjf.j(nrVar4, qc5Var, modifierF13);
                if (useVar == null) {
                    y68 y68Var19 = azc.a;
                    j2 = qv2.e;
                    jB = azc.b(j2, tcf.d(4280625198L));
                } else {
                    j2 = qv2.e;
                    jB = j2;
                }
                Modifier modifier11 = modifier4;
                j3 = j2;
                j4 = jA;
                double d114 = d5;
                qc5Var2 = qc5Var;
                d(d, useVar, d114, jB, new qv2(jA), xy0.a.a(r08Var, mm5.e), null, qc5Var2, ((i3 >> 3) & 896) | (i3 & 126), 64);
                if (uk0Var3 != null) {
                    qc5Var2.e0(-373967660);
                    float f7 = (float) uk0Var3.c;
                    Modifier modifierH7 = naf.h(r08Var, f7, f7);
                    js7 js7VarC14 = my0.c(mm5.a, false);
                    int iHashCode14 = Long.hashCode(qc5Var2.T);
                    gx8 gx8VarM14 = qc5Var2.m();
                    Modifier modifierF14 = gjf.f(qc5Var2, modifierH7);
                    qc5Var2.i0();
                    if (qc5Var2.S) {
                        qc5Var2.l(f63Var);
                    } else {
                        qc5Var2.r0();
                    }
                    bjf.j(nrVar, qc5Var2, js7VarC14);
                    bjf.j(nrVar2, qc5Var2, gx8VarM14);
                    ih1.o(iHashCode14, qc5Var2, nrVar3, qc5Var2, e43Var);
                    bjf.j(nrVar4, qc5Var2, modifierF14);
                    qqeVar = uk0Var3.b;
                    if (qqeVar instanceof vk0) {
                        qc5Var2.e0(-1542988319);
                        double d115 = uk0Var3.a;
                        y68 y68Var110 = azc.a;
                        uk0Var4 = uk0Var3;
                        d(d115, null, 0.05d, azc.b(j3, tcf.d(4280625198L)), null, r08Var, xse.k(-439850886, new Function3() { // from class: qk0
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                wy0 wy0Var = (wy0) obj;
                                Composer composer2 = (Composer) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                wy0Var.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= ((qc5) composer2).g(wy0Var) ? 4 : 2;
                                }
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.V(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    w50 w50Var = w50.a;
                                    vk0 vk0Var = (vk0) qqeVar;
                                    w50Var.a(vk0Var.a, wy0Var.a(m8b.l(r08.b, (float) vk0Var.b), mm5.e), new qv2(j), re3.b, null, qc5Var3, 199680, 16);
                                } else {
                                    qc5Var3.Y();
                                }
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, 1794480, 0);
                        qc5Var2.q(false);
                    } else {
                        uk0Var4 = uk0Var3;
                        jB2 = j3;
                        if (qqeVar instanceof wk0) {
                            throw ih1.n(qc5Var2, -1542991362, false);
                        }
                        qc5Var2.e0(-1542972005);
                        double d116 = uk0Var4.a;
                        useVar2 = ((wk0) qqeVar).a;
                        if (useVar2 == null) {
                            y68 y68Var111 = azc.a;
                            jB2 = azc.b(jB2, tcf.d(4280625198L));
                        }
                        d(d116, useVar2, 0.05d, jB2, new qv2(j4), r08Var, null, qc5Var2, 196992, 64);
                        qc5Var2.q(false);
                    }
                    z2 = true;
                    qc5Var2.q(true);
                    qc5Var2.q(false);
                } else {
                    uk0Var4 = uk0Var3;
                    z2 = true;
                    qc5Var2.e0(-372921131);
                    qc5Var2.q(false);
                }
                qc5Var2.q(z2);
                uk0Var2 = uk0Var4;
                d4 = d114;
                modifier3 = modifier11;
            } else {
                qc5Var2.Y();
                d4 = d3;
                modifier3 = modifier2;
                uk0Var2 = uk0Var;
            }
            sm9VarU = qc5Var2.u();
            if (sm9VarU != null) {
                sm9VarU.d = new bb5() { // from class: rk0
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        fld.c(d, useVar, g9cVar, d4, uk0Var2, modifier3, (Composer) obj, bc3.h(i | 1), i2);
                        return iic.a;
                    }
                };
            }
        }
        i3 |= 196608;
        modifier2 = modifier;
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (qc5Var2.V(i3 & 1, z)) {
            if (i8 != 0) {
                d5 = 0.05d;
            } else {
                d5 = d3;
            }
            if (i4 != 0) {
                uk0Var3 = null;
            } else {
                uk0Var3 = uk0Var;
            }
            r08Var = r08.b;
            if (i6 != 0) {
                modifier4 = r08Var;
            } else {
                modifier4 = modifier2;
            }
            c9cVar = (c9c) linkedHashMap.get("surfaceFillSoft");
            if (c9cVar != null) {
                jA = lf5.a(c9cVar, qv2.b);
            } else {
                jA = qv2.d;
            }
            c9cVar2 = (c9c) linkedHashMap.get("textPrimary");
            if (c9cVar2 != null) {
                jA2 = lf5.a(c9cVar2, qv2.b);
            } else {
                jA2 = qv2.b;
            }
            Modifier modifierL8 = m8b.l(modifier4, (float) d);
            objS = qc5Var2.S();
            if (objS == s43.a) {
                objS = new kz(27);
                qc5Var = qc5Var2;
                qc5Var.o0(objS);
            } else {
                qc5Var = qc5Var2;
            }
            Modifier modifierA8 = sta.a(modifierL8, (Function1) objS);
            js7 js7VarC15 = my0.c(mm5.Y, false);
            j = jA2;
            int iHashCode15 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM15 = qc5Var.m();
            Modifier modifierF15 = gjf.f(qc5Var, modifierA8);
            m43.r.getClass();
            f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            nrVar = l43.f;
            bjf.j(nrVar, qc5Var, js7VarC15);
            nrVar2 = l43.e;
            bjf.j(nrVar2, qc5Var, gx8VarM15);
            Integer numValueOf8 = Integer.valueOf(iHashCode15);
            nrVar3 = l43.g;
            bjf.j(nrVar3, qc5Var, numValueOf8);
            e43Var = l43.h;
            bjf.i(qc5Var, e43Var);
            nrVar4 = l43.d;
            bjf.j(nrVar4, qc5Var, modifierF15);
            if (useVar == null) {
                y68 y68Var112 = azc.a;
                j2 = qv2.e;
                jB = azc.b(j2, tcf.d(4280625198L));
            } else {
                j2 = qv2.e;
                jB = j2;
            }
            Modifier modifier12 = modifier4;
            j3 = j2;
            j4 = jA;
            double d117 = d5;
            qc5Var2 = qc5Var;
            d(d, useVar, d117, jB, new qv2(jA), xy0.a.a(r08Var, mm5.e), null, qc5Var2, ((i3 >> 3) & 896) | (i3 & 126), 64);
            if (uk0Var3 != null) {
                qc5Var2.e0(-373967660);
                float f8 = (float) uk0Var3.c;
                Modifier modifierH8 = naf.h(r08Var, f8, f8);
                js7 js7VarC16 = my0.c(mm5.a, false);
                int iHashCode16 = Long.hashCode(qc5Var2.T);
                gx8 gx8VarM16 = qc5Var2.m();
                Modifier modifierF16 = gjf.f(qc5Var2, modifierH8);
                qc5Var2.i0();
                if (qc5Var2.S) {
                    qc5Var2.l(f63Var);
                } else {
                    qc5Var2.r0();
                }
                bjf.j(nrVar, qc5Var2, js7VarC16);
                bjf.j(nrVar2, qc5Var2, gx8VarM16);
                ih1.o(iHashCode16, qc5Var2, nrVar3, qc5Var2, e43Var);
                bjf.j(nrVar4, qc5Var2, modifierF16);
                qqeVar = uk0Var3.b;
                if (qqeVar instanceof vk0) {
                    qc5Var2.e0(-1542988319);
                    double d118 = uk0Var3.a;
                    y68 y68Var113 = azc.a;
                    uk0Var4 = uk0Var3;
                    d(d118, null, 0.05d, azc.b(j3, tcf.d(4280625198L)), null, r08Var, xse.k(-439850886, new Function3() { // from class: qk0
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            wy0 wy0Var = (wy0) obj;
                            Composer composer2 = (Composer) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            wy0Var.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((qc5) composer2).g(wy0Var) ? 4 : 2;
                            }
                            qc5 qc5Var3 = (qc5) composer2;
                            if (qc5Var3.V(iIntValue & 1, (iIntValue & 19) != 18)) {
                                w50 w50Var = w50.a;
                                vk0 vk0Var = (vk0) qqeVar;
                                w50Var.a(vk0Var.a, wy0Var.a(m8b.l(r08.b, (float) vk0Var.b), mm5.e), new qv2(j), re3.b, null, qc5Var3, 199680, 16);
                            } else {
                                qc5Var3.Y();
                            }
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, 1794480, 0);
                    qc5Var2.q(false);
                } else {
                    uk0Var4 = uk0Var3;
                    jB2 = j3;
                    if (qqeVar instanceof wk0) {
                        throw ih1.n(qc5Var2, -1542991362, false);
                    }
                    qc5Var2.e0(-1542972005);
                    double d119 = uk0Var4.a;
                    useVar2 = ((wk0) qqeVar).a;
                    if (useVar2 == null) {
                        y68 y68Var114 = azc.a;
                        jB2 = azc.b(jB2, tcf.d(4280625198L));
                    }
                    d(d119, useVar2, 0.05d, jB2, new qv2(j4), r08Var, null, qc5Var2, 196992, 64);
                    qc5Var2.q(false);
                }
                z2 = true;
                qc5Var2.q(true);
                qc5Var2.q(false);
            } else {
                uk0Var4 = uk0Var3;
                z2 = true;
                qc5Var2.e0(-372921131);
                qc5Var2.q(false);
            }
            qc5Var2.q(z2);
            uk0Var2 = uk0Var4;
            d4 = d117;
            modifier3 = modifier12;
        } else {
            qc5Var2.Y();
            d4 = d3;
            modifier3 = modifier2;
            uk0Var2 = uk0Var;
        }
        sm9VarU = qc5Var2.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: rk0
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    fld.c(d, useVar, g9cVar, d4, uk0Var2, modifier3, (Composer) obj, bc3.h(i | 1), i2);
                    return iic.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:74:0x010f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0113  */
    /* JADX WARN: Code duplicated, block: B:78:0x0139  */
    /* JADX WARN: Code duplicated, block: B:79:0x015b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0162  */
    /* JADX WARN: Code duplicated, block: B:82:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0186  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    public static final void d(final double d, final use useVar, final double d2, final long j, final qv2 qv2Var, final Modifier modifier, Function3 function3, Composer composer, final int i, final int i2) {
        int i3;
        boolean z;
        qc5 qc5Var;
        final Function3 function4;
        sm9 sm9VarU;
        Function3 function5;
        p1a p1aVar;
        Modifier modifierB;
        Modifier modifierA;
        f63 f63Var;
        boolean z2;
        uue uueVar;
        Function3 function6;
        boolean z3;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(351337273);
        if ((i & 6) == 0) {
            i3 = (qc5Var2.c(d) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= qc5Var2.g(useVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= qc5Var2.c(d2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= qc5Var2.f(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= qc5Var2.g(qv2Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= qc5Var2.g(modifier) ? 131072 : 65536;
        }
        int i4 = i2 & 64;
        if (i4 == 0) {
            if ((1572864 & i) == 0) {
                i3 |= qc5Var2.i(function3) ? 1048576 : 524288;
            }
            if ((599187 & i3) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (qc5Var2.V(i3 & 1, z)) {
                if (i4 != 0) {
                    function5 = fte.a;
                } else {
                    function5 = function3;
                }
                Modifier modifierL = m8b.l(modifier, (float) d);
                p1aVar = q1a.a;
                modifierB = dmd.b(modifierL, j, p1aVar);
                if (useVar == null && qv2Var != null) {
                    modifierB = dmd.b(modifierB, qv2Var.a, p1aVar);
                }
                modifierA = acf.a(modifierB, p1aVar);
                if (d2 > 0.0d) {
                    y68 y68Var = azc.a;
                    modifierA = pxe.c(modifierA, 1.0f, azc.b(qv2.c((float) d2, qv2.b), qv2.c((float) (d2 * 1.5d), qv2.e)), p1aVar);
                }
                js7 js7VarC = my0.c(mm5.a, false);
                int iHashCode = Long.hashCode(qc5Var2.T);
                gx8 gx8VarM = qc5Var2.m();
                Modifier modifierF = gjf.f(qc5Var2, modifierA);
                m43.r.getClass();
                f63Var = l43.b;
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
                z2 = useVar instanceof yk0;
                uueVar = re3.a;
                if (z2) {
                    qc5Var2.e0(-1978130234);
                    function6 = function5;
                    z3 = true;
                    xse.b(((yk0) useVar).b, null, m8b.c, uueVar, null, qc5Var2, 25008, 232);
                    qc5Var = qc5Var2;
                    qc5Var.q(false);
                } else {
                    qc5Var = qc5Var2;
                    function6 = function5;
                    z3 = true;
                    if (useVar instanceof xk0) {
                        qc5Var.e0(-1978125986);
                        w50.a.a(((xk0) useVar).b, m8b.c, null, uueVar, null, qc5Var, 199728, 20);
                        qc5Var.q(false);
                    } else {
                        if (useVar == null) {
                            throw ih1.n(qc5Var, -1978131686, false);
                        }
                        qc5Var.e0(-1978122985);
                        qc5Var.q(false);
                    }
                }
                function6.invoke(xy0.a, qc5Var, Integer.valueOf(((i3 >> 15) & 112) | 6));
                qc5Var.q(z3);
                function4 = function6;
            } else {
                qc5Var = qc5Var2;
                qc5Var.Y();
                function4 = function3;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new bb5() { // from class: sk0
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        fld.d(d, useVar, d2, j, qv2Var, modifier, function4, (Composer) obj, bc3.h(i | 1), i2);
                        return iic.a;
                    }
                };
            }
        }
        i3 |= 1572864;
        if ((599187 & i3) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (qc5Var2.V(i3 & 1, z)) {
            if (i4 != 0) {
                function5 = fte.a;
            } else {
                function5 = function3;
            }
            Modifier modifierL2 = m8b.l(modifier, (float) d);
            p1aVar = q1a.a;
            modifierB = dmd.b(modifierL2, j, p1aVar);
            if (useVar == null) {
                modifierB = dmd.b(modifierB, qv2Var.a, p1aVar);
            }
            modifierA = acf.a(modifierB, p1aVar);
            if (d2 > 0.0d) {
                y68 y68Var2 = azc.a;
                modifierA = pxe.c(modifierA, 1.0f, azc.b(qv2.c((float) d2, qv2.b), qv2.c((float) (d2 * 1.5d), qv2.e)), p1aVar);
            }
            js7 js7VarC2 = my0.c(mm5.a, false);
            int iHashCode2 = Long.hashCode(qc5Var2.T);
            gx8 gx8VarM2 = qc5Var2.m();
            Modifier modifierF2 = gjf.f(qc5Var2, modifierA);
            m43.r.getClass();
            f63Var = l43.b;
            qc5Var2.i0();
            if (qc5Var2.S) {
                qc5Var2.l(f63Var);
            } else {
                qc5Var2.r0();
            }
            bjf.j(l43.f, qc5Var2, js7VarC2);
            bjf.j(l43.e, qc5Var2, gx8VarM2);
            bjf.j(l43.g, qc5Var2, Integer.valueOf(iHashCode2));
            bjf.i(qc5Var2, l43.h);
            bjf.j(l43.d, qc5Var2, modifierF2);
            z2 = useVar instanceof yk0;
            uueVar = re3.a;
            if (z2) {
                qc5Var2.e0(-1978130234);
                function6 = function5;
                z3 = true;
                xse.b(((yk0) useVar).b, null, m8b.c, uueVar, null, qc5Var2, 25008, 232);
                qc5Var = qc5Var2;
                qc5Var.q(false);
            } else {
                qc5Var = qc5Var2;
                function6 = function5;
                z3 = true;
                if (useVar instanceof xk0) {
                    qc5Var.e0(-1978125986);
                    w50.a.a(((xk0) useVar).b, m8b.c, null, uueVar, null, qc5Var, 199728, 20);
                    qc5Var.q(false);
                } else {
                    if (useVar == null) {
                        throw ih1.n(qc5Var, -1978131686, false);
                    }
                    qc5Var.e0(-1978122985);
                    qc5Var.q(false);
                }
            }
            function6.invoke(xy0.a, qc5Var, Integer.valueOf(((i3 >> 15) & 112) | 6));
            qc5Var.q(z3);
            function4 = function6;
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
            function4 = function3;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: sk0
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    fld.d(d, useVar, d2, j, qv2Var, modifier, function4, (Composer) obj, bc3.h(i | 1), i2);
                    return iic.a;
                }
            };
        }
    }

    public static final void e(ma maVar, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1118190667);
        int i2 = (qc5Var.i(maVar) ? 4 : 2) | i;
        if (qc5Var.V(i2 & 1, (i2 & 3) != 2)) {
            ol5 ol5VarH = h(qc5Var);
            Object[] objArr = {ol5VarH};
            boolean zI = qc5Var.i(maVar) | qc5Var.i(ol5VarH);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new y53(16, maVar, ol5VarH);
                qc5Var.o0(objS);
            }
            v3f.a(objArr, true, (ma5) objS, qc5Var, 48, 0);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new eo(maVar, i, 28);
        }
    }

    public static final void f(j5a j5aVar, String str) {
        j5aVar.getClass();
        str.getClass();
        p5a p5aVarT0 = j5aVar.t0(str);
        try {
            p5aVarT0.p0();
            u0e.i(p5aVarT0, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                u0e.i(p5aVarT0, th);
                throw th2;
            }
        }
    }

    public static ECPoint g(String str) {
        Object ev9Var;
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(str)));
            publicKeyGeneratePublic.getClass();
            ev9Var = ((ECPublicKey) publicKeyGeneratePublic).getW();
        } catch (Throwable th) {
            ev9Var = new ev9(th);
        }
        if (ev9Var instanceof ev9) {
            ev9Var = null;
        }
        return (ECPoint) ev9Var;
    }

    public static final ol5 h(Composer composer) {
        qc5 qc5Var = (qc5) composer;
        Context context = (Context) qc5Var.k(AndroidCompositionLocals_androidKt.b);
        View view = (View) qc5Var.k(AndroidCompositionLocals_androidKt.f);
        boolean zG = qc5Var.g(context) | qc5Var.g(view);
        Object objS = qc5Var.S();
        if (zG || objS == s43.a) {
            objS = new ol5(context, view);
            qc5Var.o0(objS);
        }
        return (ol5) objS;
    }
}
