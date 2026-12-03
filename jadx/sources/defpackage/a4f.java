package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a4f {
    public static l21 a(int i, d21 d21Var, Function1 function1, int i2) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        int i3 = i2 & 2;
        d21 d21Var2 = d21.a;
        if (i3 != 0) {
            d21Var = d21Var2;
        }
        if ((i2 & 4) != 0) {
            function1 = null;
        }
        if (i == -2) {
            if (d21Var != d21Var2) {
                return new w63(1, d21Var, function1);
            }
            wo1.p.getClass();
            return new l21(vo1.b, function1);
        }
        if (i == -1) {
            if (d21Var == d21Var2) {
                return new w63(1, d21.b, function1);
            }
            oq3.n("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            return null;
        }
        if (i == 0) {
            return d21Var == d21Var2 ? new l21(0, function1) : new w63(1, d21Var, function1);
        }
        if (i != Integer.MAX_VALUE) {
            return d21Var == d21Var2 ? new l21(i, function1) : new w63(i, d21Var, function1);
        }
        return new l21(Integer.MAX_VALUE, function1);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    public static final void b(z80 z80Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var;
        mh8 mh8Var;
        f46 f46Var;
        Modifier modifier;
        String strD;
        List list;
        String strJ;
        Object next;
        z80 z80Var2 = z80Var;
        g9c g9cVar = z80Var2.d.c;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(1085196295);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var2.g(z80Var2) : qc5Var2.i(z80Var2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = 0;
        if (qc5Var2.V(i2 & 1, (i2 & 3) != 2)) {
            iz2 iz2Var = z80Var2.a;
            du9 du9Var = z80Var2.b;
            nr4 nr4Var = z80Var2.c;
            int i4 = i2;
            final ej ejVar = new ej();
            LinkedHashMap linkedHashMap = iz2Var.b;
            r03 r03Var = (r03) linkedHashMap.get("absolute_offset");
            if (r03Var == null) {
                mh8Var = null;
            } else {
                j03 j03Var = r03Var instanceof j03 ? (j03) r03Var : null;
                if (j03Var != null) {
                    mh8Var = j03Var.a;
                } else {
                    mh8Var = null;
                }
            }
            ejVar.a = mh8Var;
            r03 r03Var2 = (r03) linkedHashMap.get("accessibility_label");
            ejVar.b = r03Var2 != null ? r03Var2.k() : null;
            r03 r03Var3 = (r03) linkedHashMap.get("arrive");
            ejVar.c = r03Var3 != null ? r03Var3.f() : null;
            r03 r03Var4 = (r03) linkedHashMap.get("asset");
            ejVar.d = r03Var4 != null ? r03Var4.a() : null;
            r03 r03Var5 = (r03) linkedHashMap.get("failure_system");
            ejVar.e = r03Var5 != null ? r03Var5.k() : null;
            r03 r03Var6 = (r03) linkedHashMap.get("failure_tint");
            ejVar.f = r03Var6 != null ? r03Var6.c() : null;
            r03 r03Var7 = (r03) linkedHashMap.get("fit");
            if (r03Var7 == null || (strJ = r03Var7.j()) == null) {
                f46Var = null;
            } else {
                f46.b.getClass();
                Iterator it = f46.f.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((f46) next).a.equals(strJ));
                f46Var = (f46) next;
            }
            ejVar.g = f46Var;
            r03 r03Var8 = (r03) linkedHashMap.get("mirror_x");
            ejVar.h = r03Var8 != null ? r03Var8.b() : null;
            r03 r03Var9 = (r03) linkedHashMap.get("rotation_deg");
            ejVar.i = r03Var9 != null ? r03Var9.h() : null;
            r03 r03Var10 = (r03) linkedHashMap.get("runtime_path");
            ejVar.j = r03Var10 != null ? r03Var10.k() : null;
            r03 r03Var11 = (r03) linkedHashMap.get("system");
            ejVar.k = r03Var11 != null ? r03Var11.k() : null;
            r03 r03Var12 = (r03) linkedHashMap.get("tint");
            ejVar.l = r03Var12 != null ? r03Var12.c() : null;
            r03 r03Var13 = (r03) linkedHashMap.get("zoom");
            ejVar.m = r03Var13 != null ? r03Var13.h() : null;
            pc6 pc6Var = (pc6) qc5Var2.k(sd6.a);
            long j = ((qv2) qc5Var2.k(lf5.a)).a;
            boolean z = pc6Var.q || rg6.d(du9Var.S, Boolean.TRUE);
            List list2 = (List) iz2Var.i.get("tap");
            Modifier modifierB = r08.b;
            j48 j48Var = s43.a;
            if (z) {
                qc5Var2.e0(-803399697);
                qc5Var2.q(false);
                modifier = modifierB;
            } else if (list2 != null) {
                qc5Var2.e0(-803397355);
                int i5 = rn5.a;
                rn5 rn5VarJ = ood.j(du9Var);
                boolean zI = ((i4 & 14) == 4 || ((i4 & 8) != 0 && qc5Var2.i(z80Var2))) | qc5Var2.i(list2);
                Object objS = qc5Var2.S();
                if (zI || objS == j48Var) {
                    objS = new x26(z80Var2, list2, i3);
                    qc5Var2.o0(objS);
                }
                Modifier modifierF = ppb.f(modifierB, rn5VarJ, true, false, null, 0.0d, null, null, false, (ma5) objS, 480);
                modifier = modifierB;
                qc5Var2.q(false);
                modifierB = modifierF;
            } else {
                modifier = modifierB;
                qc5Var2.e0(-803390986);
                qc5Var2.q(false);
                modifierB = ppb.b(modifier);
            }
            oo9 oo9Var = new oo9();
            Modifier modifier2 = z80Var2.f;
            r28 r28Var = ipb.a;
            Modifier modifierD = ipb.d(du9Var, nr4Var, g9cVar, modifierB, null, null, null, null, null, qc5Var2, 0, 1008);
            qc5Var = qc5Var2;
            oo9Var.a = modifier2.e(modifierD);
            c13 c13Var = (c13) ejVar.b;
            if (c13Var == null || (strD = bv4.d(bv4.b(c13Var.a, nr4Var))) == null || strD.length() <= 0) {
                strD = null;
            }
            if (strD == null) {
                qc5Var.e0(864882851);
                qc5Var.q(false);
            } else {
                qc5Var.e0(864882852);
                Modifier modifier3 = (Modifier) oo9Var.a;
                boolean zG = qc5Var.g(strD);
                Object objS2 = qc5Var.S();
                if (zG || objS2 == j48Var) {
                    objS2 = new ad2(strD, 28);
                    qc5Var.o0(objS2);
                }
                oo9Var.a = sta.b(modifier3, false, (Function1) objS2);
                qc5Var.q(false);
            }
            dy2 dy2Var = (dy2) ejVar.l;
            qv2 qv2Var = dy2Var != null ? new qv2(lf5.a(dy2Var.a, j)) : null;
            boolean zI2 = qc5Var.i(ejVar);
            Object objS3 = qc5Var.S();
            if (zI2 || objS3 == j48Var) {
                final int i6 = 0;
                objS3 = new Function1() { // from class: c36
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i7 = i6;
                        iic iicVar = iic.a;
                        ej ejVar2 = ejVar;
                        fw9 fw9Var = (fw9) obj;
                        fw9Var.getClass();
                        switch (i7) {
                            case 0:
                                Double d = (Double) ejVar2.m;
                                float fDoubleValue = (float) (d != null ? d.doubleValue() : 1.0d);
                                fw9Var.m((rg6.d((Boolean) ejVar2.h, Boolean.TRUE) ? -1.0f : 1.0f) * fDoubleValue);
                                fw9Var.n(fDoubleValue);
                                mh8 mh8Var2 = (mh8) ejVar2.a;
                                if (mh8Var2 != null) {
                                    fw9Var.x((float) (mh8Var2.a * ((double) fw9Var.E1.c())));
                                    fw9Var.z((float) (mh8Var2.b * ((double) fw9Var.E1.c())));
                                }
                                break;
                            default:
                                Double d2 = (Double) ejVar2.i;
                                fw9Var.l((float) (d2 != null ? d2.doubleValue() : 0.0d));
                                break;
                        }
                        return iicVar;
                    }
                };
                qc5Var.o0(objS3);
            }
            Modifier modifierE = w2f.e(modifier, (Function1) objS3);
            boolean zI3 = qc5Var.i(ejVar);
            Object objS4 = qc5Var.S();
            if (zI3 || objS4 == j48Var) {
                final int i7 = 1;
                objS4 = new Function1() { // from class: c36
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i8 = i7;
                        iic iicVar = iic.a;
                        ej ejVar2 = ejVar;
                        fw9 fw9Var = (fw9) obj;
                        fw9Var.getClass();
                        switch (i8) {
                            case 0:
                                Double d = (Double) ejVar2.m;
                                float fDoubleValue = (float) (d != null ? d.doubleValue() : 1.0d);
                                fw9Var.m((rg6.d((Boolean) ejVar2.h, Boolean.TRUE) ? -1.0f : 1.0f) * fDoubleValue);
                                fw9Var.n(fDoubleValue);
                                mh8 mh8Var2 = (mh8) ejVar2.a;
                                if (mh8Var2 != null) {
                                    fw9Var.x((float) (mh8Var2.a * ((double) fw9Var.E1.c())));
                                    fw9Var.z((float) (mh8Var2.b * ((double) fw9Var.E1.c())));
                                }
                                break;
                            default:
                                Double d2 = (Double) ejVar2.i;
                                fw9Var.l((float) (d2 != null ? d2.doubleValue() : 0.0d));
                                break;
                        }
                        return iicVar;
                    }
                };
                qc5Var.o0(objS4);
            }
            Modifier modifierE2 = w2f.e(modifierE, (Function1) objS4);
            Modifier modifierC = (qv2Var == null || (list = du9Var.X) == null || list.isEmpty()) ? modifier : xye.c(w2f.e(modifier, new gh5(14)), new y26(0, j, list));
            z80Var2 = z80Var;
            ppb.a(du9Var, g9cVar, xse.k(330938051, new d36(ejVar, du9Var, oo9Var, z80Var2, nr4Var, qv2Var, modifierE2, modifierC, j), qc5Var), qc5Var, 384);
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new og5(z80Var2, i, 5);
        }
    }

    public static final void c(z80 z80Var, ej ejVar, String str, final qv2 qv2Var, Modifier modifier, final Modifier modifier2, Composer composer, int i) {
        qc5 qc5Var;
        ej ejVar2;
        Double dValueOf;
        f05 f05VarB;
        boolean z;
        Modifier modifier3;
        boolean z2;
        final boolean z3;
        qc6 qc6Var;
        bb5 bb5Var;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(321713479);
        int i2 = i | (qc5Var2.i(z80Var) ? 4 : 2) | (qc5Var2.i(ejVar) ? 32 : 16) | (qc5Var2.g(str) ? 256 : 128) | (qc5Var2.g(qv2Var) ? 2048 : 1024) | (qc5Var2.g(modifier) ? 16384 : 8192) | (qc5Var2.g(modifier2) ? 131072 : 65536);
        if (qc5Var2.V(i2 & 1, (74899 & i2) != 74898)) {
            final du9 du9Var = z80Var.b;
            final nr4 nr4Var = z80Var.c;
            rd6 rd6Var = z80Var.d;
            pc6 pc6Var = (pc6) qc5Var2.k(sd6.a);
            long j = ((qv2) qc5Var2.k(lf5.a)).a;
            float fC = ((p24) qc5Var2.k(h63.h)).c();
            Double d = du9Var.e;
            Double d2 = du9Var.i;
            if (d == null || d2 == null) {
                ejVar2 = ejVar;
                j = j;
                dValueOf = null;
            } else {
                double dMax = Math.max(d.doubleValue(), d2.doubleValue());
                ejVar2 = ejVar;
                Double d3 = (Double) ejVar2.m;
                double dDoubleValue = dMax * (d3 != null ? d3.doubleValue() : 1.0d);
                Double d4 = du9Var.E;
                dValueOf = Double.valueOf(Math.max(d4 != null ? d4.doubleValue() : 1.0d, 1.0d) * dDoubleValue * ((double) fC));
            }
            wd6 wd6Var = (str.length() == 0 || pc6Var.f || (qc6Var = rd6Var.r) == null || (bb5Var = qc6Var.a) == null) ? null : (wd6) bb5Var.invoke(str, dValueOf);
            zd6 zd6Var = rd6Var.k;
            boolean z4 = str.length() > 0 && rg6.d((String) ((tbb) zd6Var.a).getValue(), str);
            gz2 gz2Var = (gz2) ejVar2.c;
            if (gz2Var != null) {
                w28 w28Var = gz2Var.a;
                uk3 uk3Var = t18.a;
                f05VarB = t18.b(w28Var, null, 3);
            } else {
                f05VarB = null;
            }
            int length = str.length();
            j48 j48Var = s43.a;
            if (length > 0) {
                qc5Var2.e0(2095287464);
                int i3 = i2 & 896;
                boolean zI = qc5Var2.i(zd6Var) | (i3 == 256);
                Object objS = qc5Var2.S();
                if (zI || objS == j48Var) {
                    objS = new pk0(zd6Var, str, 1);
                    qc5Var2.o0(objS);
                }
                Modifier modifierE = saf.e(modifier, (Function1) objS);
                boolean zH = qc5Var2.h(z4);
                Object objS2 = qc5Var2.S();
                if (zH || objS2 == j48Var) {
                    objS2 = new it1(z4, 13);
                    qc5Var2.o0(objS2);
                }
                Modifier modifierE2 = w2f.e(modifierE, (Function1) objS2);
                boolean zI2 = (i3 == 256) | qc5Var2.i(zd6Var);
                Object objS3 = qc5Var2.S();
                if (zI2 || objS3 == j48Var) {
                    objS3 = new pk0(zd6Var, str, 2);
                    qc5Var2.o0(objS3);
                }
                xze.c(str, (Function1) objS3, qc5Var2);
                z = false;
                qc5Var2.q(false);
                modifier3 = modifierE2;
            } else {
                z = false;
                qc5Var2.e0(2095551739);
                qc5Var2.q(false);
                modifier3 = modifier;
            }
            xx2 xx2Var = (xx2) ejVar2.d;
            final String strA = xx2Var != null ? xx2Var.a.a(nr4Var) : null;
            if ((d == null || d2 == null) && du9Var.e0 == null && ((f46) ejVar2.g) != f46.Fill) {
                z2 = z;
                z3 = z2;
            } else {
                z2 = z;
                z3 = true;
            }
            boolean z5 = z2;
            final ej ejVar3 = ejVar2;
            final long j2 = j;
            z23 z23VarK = xse.k(1396655777, new Function3() { // from class: e36
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    wd6 wd6Var2 = (wd6) obj;
                    Composer composer2 = (Composer) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= (iIntValue & 8) == 0 ? ((qc5) composer2).g(wd6Var2) : ((qc5) composer2).i(wd6Var2) ? 4 : 2;
                    }
                    qc5 qc5Var3 = (qc5) composer2;
                    if (qc5Var3.V(iIntValue & 1, (iIntValue & 19) != 18)) {
                        ej ejVar4 = ejVar3;
                        c13 c13Var = (c13) ejVar4.e;
                        f46 f46Var = (f46) ejVar4.g;
                        String strA2 = c13Var != null ? c13Var.a(nr4Var) : null;
                        if (wd6Var2 == null || !(wd6Var2 instanceof td6) || strA2 == null || strA2.length() == 0) {
                            qc5Var3.e0(-1870524717);
                            fn fnVarA = wd6Var2 != null ? wd6Var2.a() : null;
                            Modifier modifier4 = modifier2;
                            qv2 qv2Var2 = qv2Var;
                            if (fnVarA != null) {
                                qc5Var3.e0(-1870443497);
                                boolean zG = qc5Var3.g(fnVarA);
                                Object objS4 = qc5Var3.S();
                                if (zG || objS4 == s43.a) {
                                    objS4 = new nu0(fnVarA);
                                    qc5Var3.o0(objS4);
                                }
                                nu0 nu0Var = (nu0) objS4;
                                Bitmap bitmap = fnVarA.a;
                                my0.a(acf.e(a4f.g(f46Var, Float.valueOf(bitmap.getWidth() / bitmap.getHeight())).e(modifier4), nu0Var, null, a4f.d(f46Var), 0.0f, qv2Var2 != null ? new wu0(qv2Var2.a, 5) : null, 22), qc5Var3, 0);
                                qc5Var3.q(false);
                            } else {
                                String str2 = strA;
                                if (str2 != null && str2.length() != 0) {
                                    qc5Var3.e0(-2138529949);
                                    w50.a.a(str2, a4f.g(f46Var, w50.d((Context) qc5Var3.k(AndroidCompositionLocals_androidKt.b), str2)).e(modifier4), qv2Var2, a4f.d(f46Var), null, qc5Var3, 196608, 16);
                                    qc5Var3 = qc5Var3;
                                    qc5Var3.q(false);
                                } else if (z3) {
                                    qc5Var3.e0(-2138519844);
                                    my0.a(m8b.c, qc5Var3, 6);
                                    qc5Var3.q(false);
                                } else {
                                    qc5Var3.e0(-2138518203);
                                    qc5Var3.q(false);
                                }
                            }
                            qc5Var3.q(false);
                        } else {
                            qc5Var3.e0(-1870765618);
                            Double d5 = du9Var.G;
                            double dDoubleValue2 = d5 != null ? d5.doubleValue() : 17.0d;
                            w50 w50Var = w50.a;
                            Modifier modifierL = m8b.l(r08.b, (float) dDoubleValue2);
                            dy2 dy2Var = (dy2) ejVar4.f;
                            long jA = j2;
                            if (dy2Var != null) {
                                jA = lf5.a(dy2Var.a, jA);
                            }
                            w50Var.c(strA2, modifierL, jA, qc5Var3, 24576);
                            qc5Var3.q(false);
                        }
                    } else {
                        qc5Var3.Y();
                    }
                    return iic.a;
                }
            }, qc5Var2);
            if (f05VarB != null) {
                qc5Var2.e0(2097223414);
                o3a o3aVar = new o3a(wd6Var);
                boolean zI3 = qc5Var2.i(f05VarB);
                Object objS4 = qc5Var2.S();
                if (zI3 || objS4 == j48Var) {
                    objS4 = new yz5(f05VarB, 2);
                    qc5Var2.o0(objS4);
                }
                qc5Var = qc5Var2;
                to3.b(o3aVar, modifier3, (Function1) objS4, mm5.e, "image_arrive", null, xse.k(1427774090, new pe2(z23VarK, 1), qc5Var2), qc5Var, 1600512, 32);
                qc5Var.q(z5);
            } else {
                qc5Var = qc5Var2;
                qc5Var.e0(2097574117);
                js7 js7VarC = my0.c(mm5.a, z5);
                int iHashCode = Long.hashCode(qc5Var.T);
                gx8 gx8VarM = qc5Var.m();
                Modifier modifierF = gjf.f(qc5Var, modifier3);
                m43.r.getClass();
                f63 f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                bjf.j(l43.f, qc5Var, js7VarC);
                bjf.j(l43.e, qc5Var, gx8VarM);
                bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
                bjf.i(qc5Var, l43.h);
                bjf.j(l43.d, qc5Var, modifierF);
                z23VarK.invoke(wd6Var, qc5Var, 56);
                qc5Var.q(true);
                qc5Var.q(z5);
            }
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new v60(z80Var, ejVar, str, qv2Var, modifier, modifier2, i, 10);
        }
    }

    public static final se3 d(f46 f46Var) {
        int i = f46Var == null ? -1 : f36.a[f46Var.ordinal()];
        if (i != -1) {
            if (i == 1) {
                return re3.b;
            }
            if (i == 2) {
                return re3.a;
            }
            if (i != 3) {
                x21.d();
                return null;
            }
        }
        return re3.e;
    }

    public static final int e(int i, CharSequence charSequence) {
        int length = charSequence.length();
        while (i < length) {
            if (charSequence.charAt(i) == '\n') {
                return i;
            }
            i++;
        }
        return charSequence.length();
    }

    public static final int f(int i, CharSequence charSequence) {
        while (i > 0) {
            if (charSequence.charAt(i - 1) == '\n') {
                return i;
            }
            i--;
        }
        return 0;
    }

    public static final Modifier g(f46 f46Var, Float f) {
        if (f46Var != f46.Fit || f == null || f.floatValue() <= 0.0f) {
            return m8b.c;
        }
        return b7d.a(r08.b, f.floatValue());
    }

    public static final Object h(fs7 fs7Var) {
        Object objC = fs7Var.C();
        zv6 zv6Var = objC instanceof zv6 ? (zv6) objC : null;
        if (zv6Var != null) {
            return zv6Var.C1;
        }
        return null;
    }

    public static final int i(int i, int i2) {
        if (i == Integer.MAX_VALUE) {
            return i;
        }
        int i3 = i - i2;
        if (i3 < 0) {
            return 0;
        }
        return i3;
    }
}
