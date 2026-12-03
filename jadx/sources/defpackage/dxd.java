package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dxd {
    public static final void a(boolean z, Modifier modifier, z23 z23Var, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1363648021);
        int i2 = (qc5Var.h(z) ? 4 : 2) | i | (qc5Var.g(modifier) ? 32 : 16);
        if (qc5Var.V(i2 & 1, (i2 & 147) != 146)) {
            Modifier modifierJ = xbf.j(m8b.d(modifier, 1.0f), 14.0f, 0.0f, 2);
            z1a z1aVarA = y1a.a(kjd.a, mm5.Z, qc5Var, 0);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierJ);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, z1aVarA);
            bjf.j(l43.e, qc5Var, gx8VarM);
            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
            bjf.i(qc5Var, l43.h);
            bjf.j(l43.d, qc5Var, modifierF);
            if (z) {
                qc5Var.e0(-1402633937);
                if (1.0f <= 0.0d) {
                    m86.a("invalid weight; must be greater than zero");
                }
                i1f.a(qc5Var, new bx6(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            } else {
                qc5Var.e0(-531940645);
            }
            qc5Var.q(false);
            z23Var.invoke(qc5Var, 6);
            if (z) {
                qc5Var.e0(-531861285);
            } else {
                qc5Var.e0(-1402631377);
                if (1.0f <= 0.0d) {
                    m86.a("invalid weight; must be greater than zero");
                }
                i1f.a(qc5Var, new bx6(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            }
            qc5Var.q(false);
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new f02(z, modifier, z23Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0158  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:83:0x020c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0215  */
    public static final void b(z80 z80Var, Composer composer, int i) {
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2;
        Double d;
        double dDoubleValue;
        w28 w28Var;
        fu fuVarF;
        w28 w28Var2;
        fu fuVarF2;
        double d2;
        ArrayList arrayList3;
        dx8 dx8Var;
        whb whbVar;
        nr4 nr4Var = z80Var.c;
        rd6 rd6Var = z80Var.d;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1733066449);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? qc5Var.g(z80Var) : qc5Var.i(z80Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (qc5Var.V(i2 & 1, (i2 & 3) != 2)) {
            LinkedHashMap linkedHashMap = z80Var.a.b;
            r03 r03Var = (r03) jq7.e("levels", linkedHashMap);
            r03Var.getClass();
            i03 i03Var = r03Var instanceof i03 ? (i03) r03Var : null;
            double[] dArr = i03Var != null ? i03Var.a : null;
            dArr.getClass();
            double dB = hh3.b((r03) jq7.e("size", linkedHashMap));
            dy2 dy2VarC = ((r03) jq7.e("tint", linkedHashMap)).c();
            dy2VarC.getClass();
            pif pifVarE = ((r03) jq7.e("trigger", linkedHashMap)).e();
            pifVarE.getClass();
            final long jA = lf5.a(dy2VarC.a, ((qv2) qc5Var.k(lf5.a)).a);
            r28 r28Var = (r28) rd6Var.d.a.get("voice-sample-wave");
            dx8 dx8Var2 = new dx8(((pc6) qc5Var.k(sd6.a)).d, bpf.e(qc5Var), r28Var != null ? r28Var.b() : false);
            ArrayList arrayList4 = new ArrayList(dArr.length);
            int length = dArr.length;
            int i3 = 0;
            while (i3 < length) {
                arrayList4.add(Double.valueOf(pj1.b(dArr[i3], 0.0d, 1.0d) * dB));
                i3++;
                dArr = dArr;
            }
            Double dB2 = pifVarE.b(nr4Var);
            double dDoubleValue2 = dB2 != null ? dB2.doubleValue() : 0.0d;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = new vhb();
                qc5Var.o0(objS);
            }
            vhb vhbVar = (vhb) objS;
            Double dValueOf = Double.valueOf(dDoubleValue2);
            boolean zI = qc5Var.i(vhbVar) | qc5Var.c(dDoubleValue2);
            Object objS2 = qc5Var.S();
            if (zI || objS2 == j48Var) {
                objS2 = new lf0(vhbVar, dDoubleValue2, null);
                qc5Var.o0(objS2);
            }
            xze.f((bb5) objS2, qc5Var, dValueOf);
            int iK = ((obb) vhbVar.b).k();
            boolean zE = qc5Var.e(iK) | qc5Var.g(arrayList4) | qc5Var.c(dB) | qc5Var.g(r28Var);
            Object objS3 = qc5Var.S();
            if (zE || objS3 == j48Var) {
                if (iK == 0) {
                    arrayList3 = arrayList4;
                    d2 = dB;
                    dx8Var = dx8Var2;
                    whbVar = null;
                } else {
                    ArrayList arrayList5 = vhbVar.c;
                    Float fValueOf = Float.valueOf(1.0f);
                    Float fValueOf2 = Float.valueOf(0.0f);
                    if (r28Var != null) {
                        Map map = r28Var.b;
                        Map map2 = r28Var.c;
                        Double d3 = (Double) map2.get("duration");
                        if (d3 != null) {
                            double dDoubleValue3 = d3.doubleValue();
                            Double d4 = (Double) map2.get("step");
                            if (d4 != null) {
                                double dDoubleValue4 = d4.doubleValue();
                                if (dDoubleValue3 <= 0.0d || dDoubleValue4 <= 0.0d) {
                                    arrayList3 = arrayList4;
                                    d2 = dB;
                                    dx8Var = dx8Var2;
                                    whbVar = null;
                                } else {
                                    if (arrayList5 != null) {
                                        ArrayList arrayList6 = arrayList5;
                                        arrayList = arrayList4;
                                        if (arrayList6.size() != arrayList.size()) {
                                            arrayList6 = null;
                                        }
                                        if (arrayList6 != null) {
                                            arrayList2 = arrayList6;
                                        }
                                        d = (Double) map2.get("min_level");
                                        if (d != null) {
                                            dDoubleValue = d.doubleValue();
                                        } else {
                                            dDoubleValue = 0.0d;
                                        }
                                        double d5 = dDoubleValue;
                                        long j = (long) (dDoubleValue4 * 1.0E9d);
                                        long j2 = (long) (dDoubleValue3 * 1.0E9d);
                                        w28Var = (w28) map.get("step");
                                        if (w28Var != null) {
                                            fuVarF = t18.b(w28Var, null, 3);
                                        } else {
                                            uk3 uk3Var = t18.a;
                                            fuVarF = uhd.f();
                                        }
                                        fu fuVar = fuVarF;
                                        xec xecVar = mof.a;
                                        lzb lzbVar = new lzb(fuVar, xecVar, fValueOf2, fValueOf, null);
                                        w28Var2 = (w28) map.get("settle");
                                        if (w28Var2 != null) {
                                            fuVarF2 = t18.b(w28Var2, null, 3);
                                        } else {
                                            fuVarF2 = uhd.f();
                                        }
                                        d2 = dB;
                                        arrayList3 = arrayList;
                                        dx8Var = dx8Var2;
                                        whbVar = new whb(iK, arrayList2, arrayList3, d2, d5, j, j2, lzbVar, new lzb(fuVarF2, xecVar, fValueOf2, fValueOf, null));
                                    } else {
                                        arrayList = arrayList4;
                                    }
                                    arrayList2 = arrayList;
                                    d = (Double) map2.get("min_level");
                                    if (d != null) {
                                        dDoubleValue = d.doubleValue();
                                    } else {
                                        dDoubleValue = 0.0d;
                                    }
                                    double d6 = dDoubleValue;
                                    long j3 = (long) (dDoubleValue4 * 1.0E9d);
                                    long j4 = (long) (dDoubleValue3 * 1.0E9d);
                                    w28Var = (w28) map.get("step");
                                    if (w28Var != null) {
                                        fuVarF = t18.b(w28Var, null, 3);
                                    } else {
                                        uk3 uk3Var2 = t18.a;
                                        fuVarF = uhd.f();
                                    }
                                    fu fuVar2 = fuVarF;
                                    xec xecVar2 = mof.a;
                                    lzb lzbVar2 = new lzb(fuVar2, xecVar2, fValueOf2, fValueOf, null);
                                    w28Var2 = (w28) map.get("settle");
                                    if (w28Var2 != null) {
                                        fuVarF2 = t18.b(w28Var2, null, 3);
                                    } else {
                                        fuVarF2 = uhd.f();
                                    }
                                    d2 = dB;
                                    arrayList3 = arrayList;
                                    dx8Var = dx8Var2;
                                    whbVar = new whb(iK, arrayList2, arrayList3, d2, d6, j3, j4, lzbVar2, new lzb(fuVarF2, xecVar2, fValueOf2, fValueOf, null));
                                }
                            } else {
                                arrayList3 = arrayList4;
                                d2 = dB;
                                dx8Var = dx8Var2;
                                whbVar = null;
                            }
                        } else {
                            arrayList3 = arrayList4;
                            d2 = dB;
                            dx8Var = dx8Var2;
                            whbVar = null;
                        }
                    } else {
                        arrayList3 = arrayList4;
                        d2 = dB;
                        dx8Var = dx8Var2;
                        whbVar = null;
                    }
                }
                qc5Var.o0(whbVar);
                objS3 = whbVar;
            } else {
                arrayList3 = arrayList4;
                d2 = dB;
                dx8Var = dx8Var2;
            }
            final whb whbVar2 = (whb) objS3;
            vhbVar.d = whbVar2;
            Boolean boolValueOf = Boolean.valueOf(dx8Var.b);
            boolean zI2 = qc5Var.i(whbVar2) | qc5Var.i(dx8Var);
            Object objS4 = qc5Var.S();
            if (zI2 || objS4 == j48Var) {
                objS4 = new mf0(whbVar2, dx8Var, (jf3) null, 0);
                qc5Var.o0(objS4);
            }
            xze.g(whbVar2, boolValueOf, (bb5) objS4, qc5Var);
            Modifier modifier = z80Var.f;
            r28 r28Var2 = ipb.a;
            final dx8 dx8Var3 = dx8Var;
            final ArrayList arrayList7 = arrayList3;
            final double d7 = d2;
            Modifier modifierL = m8b.l(modifier.e(ipb.d(z80Var.b, nr4Var, rd6Var.c, null, null, null, null, null, null, qc5Var, 0, 1016)), (float) d7);
            boolean zI3 = qc5Var.i(whbVar2) | qc5Var.i(dx8Var3) | qc5Var.i(arrayList7) | qc5Var.c(d7) | qc5Var.f(jA);
            Object objS5 = qc5Var.S();
            if (zI3 || objS5 == j48Var) {
                Function1 function1 = new Function1() { // from class: kf0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        pc4 pc4Var = (pc4) obj;
                        pc4Var.getClass();
                        whb whbVar3 = whbVar2;
                        ArrayList arrayListA = (whbVar3 == null || dx8Var3.b || whbVar3.l == null) ? arrayList7 : whbVar3.a();
                        float fC = (float) ((d7 / 8.0d) * ((double) pc4Var.c()));
                        float fIntBitsToFloat = (Float.intBitsToFloat((int) (pc4Var.f() >> 32)) - (((arrayListA.size() * 2) - 1) * fC)) / 2.0f;
                        Iterator it = arrayListA.iterator();
                        int i4 = 0;
                        while (it.hasNext()) {
                            int i5 = i4 + 1;
                            float fDoubleValue = (float) (((Number) it.next()).doubleValue() * ((double) pc4Var.c()));
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (pc4Var.f() & 4294967295L)) - fDoubleValue) / 2.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(((i4 * 2) * fC) + fIntBitsToFloat)) << 32);
                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(fDoubleValue)) & 4294967295L);
                            float fMin = Math.min(fC, fDoubleValue) / 2.0f;
                            pc4.D0(pc4Var, jA, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fMin)) & 4294967295L) | (((long) Float.floatToRawIntBits(fMin)) << 32), null, 240);
                            i4 = i5;
                        }
                        return iic.a;
                    }
                };
                qc5Var.o0(function1);
                objS5 = function1;
            }
            i1f.a(qc5Var, xye.b(modifierL, (Function1) objS5));
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new fg(z80Var, i, 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    public static final void c(List list, String str, g9c g9cVar, Composer composer, int i) {
        qc5 qc5Var;
        s61 s61Var;
        boolean z;
        ?? r6;
        qc5 qc5Var2;
        qc5 qc5Var3 = (qc5) composer;
        qc5Var3.g0(-711789479);
        int i2 = i | (qc5Var3.g(list) ? 4 : 2) | (qc5Var3.g(str) ? 32 : 16) | (qc5Var3.i(g9cVar) ? 256 : 128);
        if (qc5Var3.V(i2 & 1, (i2 & 147) != 146)) {
            s61 s61VarH = ax7.h(g9cVar, false, qc5Var3);
            r08 r08Var = r08.b;
            int i3 = i2 >> 3;
            Modifier modifierH = xbf.h(ax7.g(v5f.f(m8b.q(r08Var, 170.0f, 0.0f, 2), kg6.b), g9cVar, false, qc5Var3), 8.0f);
            iw2 iw2VarA = hw2.a(new z30(2.0f, true, new oq3(14)), mm5.A1, qc5Var3, 6);
            int iHashCode = Long.hashCode(qc5Var3.T);
            gx8 gx8VarM = qc5Var3.m();
            Modifier modifierF = gjf.f(qc5Var3, modifierH);
            m43.r.getClass();
            ma5 ma5Var = l43.b;
            qc5Var3.i0();
            if (qc5Var3.S) {
                qc5Var3.l(ma5Var);
            } else {
                qc5Var3.r0();
            }
            nr nrVar = l43.f;
            bjf.j(nrVar, qc5Var3, iw2VarA);
            nr nrVar2 = l43.e;
            bjf.j(nrVar2, qc5Var3, gx8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            nr nrVar3 = l43.g;
            bjf.j(nrVar3, qc5Var3, numValueOf);
            e43 e43Var = l43.h;
            bjf.i(qc5Var3, e43Var);
            nr nrVar4 = l43.d;
            bjf.j(nrVar4, qc5Var3, modifierF);
            if (str != null) {
                qc5Var3.e0(-337388511);
                Modifier modifierJ = xbf.j(m8b.f(r08Var, 17.0f), 2.0f, 0.0f, 2);
                js7 js7VarC = my0.c(mm5.d, false);
                int iHashCode2 = Long.hashCode(qc5Var3.T);
                gx8 gx8VarM2 = qc5Var3.m();
                Modifier modifierF2 = gjf.f(qc5Var3, modifierJ);
                qc5Var3.i0();
                if (qc5Var3.S) {
                    qc5Var3.l(ma5Var);
                } else {
                    qc5Var3.r0();
                }
                bjf.j(nrVar, qc5Var3, js7VarC);
                bjf.j(nrVar2, qc5Var3, gx8VarM2);
                ih1.o(iHashCode2, qc5Var3, nrVar3, qc5Var3, e43Var);
                bjf.j(nrVar4, qc5Var3, modifierF2);
                long j = s61VarH.a;
                s61Var = s61VarH;
                z = true;
                c5c.d(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, e72.G(14.0d, null, qv2.c(qv2.d(j) * 0.7f, j), 0.0d, qc5Var3, 6, 10), qc5Var3, i3 & 14, 24576, 114686);
                qc5 qc5Var4 = qc5Var3;
                qc5Var4.q(true);
                r6 = 0;
                qc5Var4.q(false);
                qc5Var2 = qc5Var4;
            } else {
                s61Var = s61VarH;
                z = true;
                r6 = 0;
                qc5Var3.e0(-336940685);
                qc5Var3.q(false);
                qc5Var2 = qc5Var3;
            }
            qc5Var2.e0(1513151954);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                uv7 uv7Var = (uv7) it.next();
                ax7.d(uv7Var, s61Var, uv7Var.j, qc5Var2, r6);
            }
            qc5Var2.q(r6);
            qc5Var2.q(z);
            qc5Var = qc5Var2;
        } else {
            qc5Var3.Y();
            qc5Var = qc5Var3;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new hg2(list, str, g9cVar, i);
        }
    }

    public static final void d(final String str, final x23 x23Var, final Function1 function1, final y28 y28Var, final ma5 ma5Var, final z23 z23Var, Composer composer, final int i) {
        y28 y28Var2;
        ma5 ma5Var2;
        sm9 sm9VarU;
        bb5 bb5Var;
        Object srVar;
        ma5 ma5Var3;
        f95 f95Var;
        Double d;
        str.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(481636764);
        int i2 = i | (qc5Var.g(str) ? 4 : 2) | (qc5Var.i(x23Var) ? 32 : 16) | (qc5Var.i(function1) ? 256 : 128) | (qc5Var.i(y28Var) ? 2048 : 1024) | (qc5Var.i(ma5Var) ? 16384 : 8192);
        final int i3 = 0;
        if (qc5Var.V(i2 & 1, (74899 & i2) != 74898)) {
            if (function1 == null) {
                qc5Var.e0(-1044658306);
                z23Var.invoke(qc5Var, 6);
                qc5Var.q(false);
                sm9VarU = qc5Var.u();
                if (sm9VarU == null) {
                    return;
                }
                final int i4 = 0;
                bb5Var = new bb5(str, x23Var, function1, y28Var, ma5Var, z23Var, i, i4) { // from class: bg2
                    public final /* synthetic */ int a;
                    public final /* synthetic */ String b;
                    public final /* synthetic */ x23 c;
                    public final /* synthetic */ Function1 d;
                    public final /* synthetic */ y28 e;
                    public final /* synthetic */ ma5 f;
                    public final /* synthetic */ z23 g;

                    {
                        this.a = i4;
                    }

                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        int i5 = this.a;
                        iic iicVar = iic.a;
                        switch (i5) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iH = bc3.h(196673);
                                dxd.d(this.b, this.c, this.d, this.e, this.f, this.g, (Composer) obj, iH);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iH2 = bc3.h(196673);
                                dxd.d(this.b, this.c, this.d, this.e, this.f, this.g, (Composer) obj, iH2);
                                break;
                        }
                        return iicVar;
                    }
                };
            } else {
                y28Var2 = y28Var;
                ma5Var2 = ma5Var;
                qc5Var.e0(-1044619866);
                qc5Var.q(false);
                r28 r28Var = (r28) y28Var2.a.get("chat-bubble-lift");
                double dDoubleValue = (r28Var == null || (d = (Double) r28Var.c.get("hold")) == null) ? 0.35d : d.doubleValue();
                rn2 rn2Var = (rn2) qc5Var.k(p22.a);
                Object objS = qc5Var.S();
                j48 j48Var = s43.a;
                if (objS == j48Var) {
                    objS = new f95();
                    qc5Var.o0(objS);
                }
                f95 f95Var2 = (f95) objS;
                Object objS2 = qc5Var.S();
                if (objS2 == j48Var) {
                    objS2 = xze.n(qc5Var);
                    qc5Var.o0(objS2);
                }
                xh3 xh3Var = (xh3) objS2;
                y68 y68VarG = j.g(ma5Var2, qc5Var);
                int i5 = i2 & 14;
                boolean zI = qc5Var.i(x23Var) | (i5 == 4);
                Object objS3 = qc5Var.S();
                if (zI || objS3 == j48Var) {
                    objS3 = new Function1() { // from class: jg2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i6 = i3;
                            String str2 = str;
                            x23 x23Var2 = x23Var;
                            switch (i6) {
                                case 0:
                                    ((b94) obj).getClass();
                                    return new ip(7, x23Var2, str2);
                                default:
                                    fw9 fw9Var = (fw9) obj;
                                    fw9Var.getClass();
                                    fw9Var.b(rg6.d(x23Var2.u(), str2) ? 0.0f : 1.0f);
                                    return iic.a;
                            }
                        }
                    };
                    qc5Var.o0(objS3);
                }
                xze.c(str, (Function1) objS3, qc5Var);
                boolean zI2 = ((i2 & 896) == 256) | qc5Var.i(f95Var2);
                Object objS4 = qc5Var.S();
                if (zI2 || objS4 == j48Var) {
                    objS4 = new mw1(6, function1, f95Var2);
                    qc5Var.o0(objS4);
                }
                ma5 ma5Var4 = (ma5) objS4;
                boolean zI3 = qc5Var.i(x23Var) | (i5 == 4);
                Object objS5 = qc5Var.S();
                if (zI3 || objS5 == j48Var) {
                    final int i6 = 1;
                    objS5 = new Function1() { // from class: jg2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i7 = i6;
                            String str2 = str;
                            x23 x23Var2 = x23Var;
                            switch (i7) {
                                case 0:
                                    ((b94) obj).getClass();
                                    return new ip(7, x23Var2, str2);
                                default:
                                    fw9 fw9Var = (fw9) obj;
                                    fw9Var.getClass();
                                    fw9Var.b(rg6.d(x23Var2.u(), str2) ? 0.0f : 1.0f);
                                    return iic.a;
                            }
                        }
                    };
                    qc5Var.o0(objS5);
                }
                Modifier modifierE = w2f.e(r08.b, (Function1) objS5);
                boolean zI4 = qc5Var.i(f95Var2);
                Object objS6 = qc5Var.S();
                if (zI4 || objS6 == j48Var) {
                    objS6 = new ze2(f95Var2, 1);
                    qc5Var.o0(objS6);
                }
                Modifier modifierE2 = saf.e(modifierE, (Function1) objS6);
                boolean zI5 = (i5 == 4) | qc5Var.i(x23Var) | qc5Var.i(xh3Var) | qc5Var.g(ma5Var4);
                Object objS7 = qc5Var.S();
                if (zI5 || objS7 == j48Var) {
                    ma5Var3 = ma5Var4;
                    f95Var = f95Var2;
                    srVar = new sr(x23Var, str, xh3Var, ma5Var3, 7);
                    qc5Var.o0(srVar);
                } else {
                    f95Var = f95Var2;
                    ma5Var3 = ma5Var4;
                    srVar = objS7;
                }
                Modifier modifierF = paf.f(modifierE2, (Function1) srVar);
                Double dValueOf = Double.valueOf(dDoubleValue);
                boolean zC = qc5Var.c(dDoubleValue) | qc5Var.g(y68VarG) | qc5Var.i(f95Var) | qc5Var.i(rn2Var) | qc5Var.g(ma5Var3);
                Object objS8 = qc5Var.S();
                if (zC || objS8 == j48Var) {
                    objS8 = new ng2(dDoubleValue, f95Var, rn2Var, ma5Var3, y68VarG);
                    qc5Var.o0(objS8);
                }
                Modifier modifierB = wtb.b(modifierF, dValueOf, rn2Var, (PointerInputEventHandler) objS8);
                js7 js7VarC = my0.c(mm5.a, false);
                int iHashCode = Long.hashCode(qc5Var.T);
                gx8 gx8VarM = qc5Var.m();
                Modifier modifierF2 = gjf.f(qc5Var, modifierB);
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
                bjf.j(l43.d, qc5Var, modifierF2);
                z23Var.invoke(qc5Var, 6);
                qc5Var.q(true);
            }
            sm9VarU.d = bb5Var;
        }
        y28Var2 = y28Var;
        ma5Var2 = ma5Var;
        z23Var = z23Var;
        qc5Var.Y();
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            final int i7 = 1;
            final z23 z23Var2 = z23Var;
            final y28 y28Var3 = y28Var2;
            final ma5 ma5Var5 = ma5Var2;
            bb5Var = new bb5(str, x23Var, function1, y28Var3, ma5Var5, z23Var2, i, i7) { // from class: bg2
                public final /* synthetic */ int a;
                public final /* synthetic */ String b;
                public final /* synthetic */ x23 c;
                public final /* synthetic */ Function1 d;
                public final /* synthetic */ y28 e;
                public final /* synthetic */ ma5 f;
                public final /* synthetic */ z23 g;

                {
                    this.a = i7;
                }

                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    int i8 = this.a;
                    iic iicVar = iic.a;
                    switch (i8) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iH = bc3.h(196673);
                            dxd.d(this.b, this.c, this.d, this.e, this.f, this.g, (Composer) obj, iH);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iH2 = bc3.h(196673);
                            dxd.d(this.b, this.c, this.d, this.e, this.f, this.g, (Composer) obj, iH2);
                            break;
                    }
                    return iicVar;
                }
            };
            sm9VarU.d = bb5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:160:0x0270  */
    /* JADX WARN: Code duplicated, block: B:163:0x027f  */
    /* JADX WARN: Code duplicated, block: B:165:0x0288  */
    /* JADX WARN: Code duplicated, block: B:169:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:171:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:175:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:178:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:183:0x030a  */
    public static final void e(final x23 x23Var, final boolean z, final String str, final double d, final ma5 ma5Var, final g9c g9cVar, final y28 y28Var, final z23 z23Var, final boolean z2, final Function1 function1, final ma5 ma5Var2, final ma5 ma5Var3, final List list, String str2, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        final String str3;
        qc5 qc5Var;
        boolean z3;
        float f;
        boolean zI;
        Object objS;
        final ma5 ma5Var4;
        float f2;
        long jA;
        boolean zG;
        Object objS2;
        r28 r28Var;
        double dDoubleValue;
        Object obj;
        Double d2;
        boolean zI2;
        Object objS3;
        ma5Var.getClass();
        LinkedHashMap linkedHashMap = y28Var.a;
        function1.getClass();
        ma5Var2.getClass();
        ma5Var3.getClass();
        list.getClass();
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(1800366776);
        if ((i & 6) == 0) {
            i4 = (qc5Var2.i(x23Var) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= qc5Var2.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= qc5Var2.g(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= qc5Var2.c(d) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= qc5Var2.i(ma5Var) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i4 |= qc5Var2.i(g9cVar) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i4 |= qc5Var2.i(y28Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= qc5Var2.i(z23Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i4 |= qc5Var2.h(z2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i4 |= qc5Var2.i(function1) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i5 = i2 | (qc5Var2.i(ma5Var2) ? 4 : 2);
        } else {
            i5 = i2;
        }
        int i7 = i5 | (qc5Var2.i(ma5Var3) ? 32 : 16) | (qc5Var2.g(list) ? 256 : 128);
        int i8 = i4;
        int i9 = i3 & 8192;
        if (i9 != 0) {
            i6 = i7 | 3072;
        } else {
            i6 = i7 | (qc5Var2.g(str2) ? 2048 : 1024);
        }
        if (qc5Var2.V(i8 & 1, ((i8 & 306783379) == 306783378 && (i6 & 1171) == 1170) ? false : true)) {
            final String str4 = i9 != 0 ? null : str2;
            List list2 = pg2.a;
            float fC = ((p24) qc5Var2.k(h63.h)).c();
            Object objS4 = qc5Var2.S();
            j48 j48Var = s43.a;
            Object obj2 = objS4;
            if (objS4 == j48Var) {
                qg2 qg2Var = new qg2();
                qg2Var.a = 0L;
                qc5Var2.o0(qg2Var);
                obj2 = qg2Var;
            }
            final qg2 qg2Var2 = (qg2) obj2;
            boolean zI3 = qc5Var2.i(x23Var);
            Object objS5 = qc5Var2.S();
            if (zI3 || objS5 == j48Var) {
                objS5 = new g6(x23Var, null, 11);
                qc5Var2.o0(objS5);
            }
            xze.f((bb5) objS5, qc5Var2, iic.a);
            rg2 rg2Var = (rg2) ((tbb) ((y68) x23Var.e)).getValue();
            final boolean z4 = rg2Var == rg2.b;
            if (z4 || rg2Var == rg2.a) {
                qc5Var2.e0(-719320826);
                boolean z5 = ((pc6) qc5Var2.k(sd6.a)).d;
                qc5Var2.q(false);
                z3 = z5;
            } else {
                qc5Var2.e0(-824107889);
                z3 = false;
                qc5Var2.q(false);
            }
            boolean z6 = (i6 & 112) == 32;
            Object objS6 = qc5Var2.S();
            if (z6 || objS6 == j48Var) {
                objS6 = new ts1(13, ma5Var3);
                qc5Var2.o0(objS6);
            }
            fte.a(z3, (ma5) objS6, qc5Var2, 0, 0);
            int size = list.size();
            final double d3 = (((double) (size - 1)) * 2.0d) + (((double) size) * 34.0d) + (str4 != null ? 19.0d : 0.0d) + 16.0d;
            double d4 = z2 ? 54.0d : 0.0d;
            r28 r28Var2 = (r28) linkedHashMap.get("chat-context-pop");
            if (r28Var2 != null) {
                f = fC;
                Double d5 = (Double) r28Var2.c.get("from_scale");
                double dDoubleValue2 = d5 != null ? d5.doubleValue() : 0.4d;
                final float f3 = (float) dDoubleValue2;
                zI = qc5Var2.i(x23Var);
                objS = qc5Var2.S();
                if (zI || objS == j48Var) {
                    objS = new kg2(x23Var, 0);
                    qc5Var2.o0(objS);
                }
                ma5Var4 = (ma5) objS;
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                jA = icf.a(f2, 0.5f);
                zG = qc5Var2.g(x23Var) | qc5Var2.f(jA) | qc5Var2.g(g9cVar) | qc5Var2.g(y28Var);
                objS2 = qc5Var2.S();
                if (zG || objS2 == j48Var) {
                    ma5Var4.getClass();
                    r28Var = (r28) linkedHashMap.get("chat-bubble-lift");
                    if (r28Var != null || (d2 = (Double) r28Var.c.get("scale")) == null) {
                        dDoubleValue = 1.04d;
                    } else {
                        dDoubleValue = d2.doubleValue();
                    }
                    float f4 = (float) dDoubleValue;
                    obj = (List) g9cVar.g.get("shadowBubbleLift");
                    if (obj == null) {
                        obj = bn4.a;
                    }
                    objS2 = xye.d(w2f.e(r08.b, new ig2(f4, ma5Var4, jA)), new ey1(15, ma5Var4, obj));
                    qc5Var2.o0(objS2);
                }
                final Modifier modifier = (Modifier) objS2;
                uz4 uz4Var = m8b.c;
                zI2 = qc5Var2.i(qg2Var2);
                objS3 = qc5Var2.S();
                if (zI2 || objS3 == j48Var) {
                    objS3 = new ze2(qg2Var2, 2);
                    qc5Var2.o0(objS3);
                }
                Modifier modifierE = saf.e(uz4Var, (Function1) objS3);
                final float f5 = f;
                final double d6 = d4;
                Function3 function3 = new Function3() { // from class: cg2
                    {
                        List list3 = pg2.a;
                    }

                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        final double d7;
                        ma5 ma5Var5;
                        double d8;
                        double d9;
                        ma5 ma5Var6;
                        boolean z7;
                        double d10;
                        double d11;
                        r08 r08Var;
                        float f6;
                        ma5 ma5Var7;
                        Object obj6;
                        lx1 lx1Var;
                        lx1 lx1Var2 = lx1.b;
                        List list3 = pg2.a;
                        zy0 zy0Var = (zy0) obj3;
                        Composer composer2 = (Composer) obj4;
                        int iIntValue = ((Integer) obj5).intValue();
                        zy0Var.getClass();
                        long j = zy0Var.b;
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ((qc5) composer2).g(zy0Var) ? 4 : 2;
                        }
                        qc5 qc5Var3 = (qc5) composer2;
                        boolean zV = qc5Var3.V(iIntValue & 1, (iIntValue & 19) != 18);
                        iic iicVar = iic.a;
                        if (zV) {
                            final double dG = bd3.g(j);
                            double dH = ((double) bd3.h(j)) / ((double) f5);
                            uz4 uz4Var2 = m8b.c;
                            final ma5 ma5Var8 = ma5Var4;
                            boolean zG2 = qc5Var3.g(ma5Var8);
                            Object objS7 = qc5Var3.S();
                            j48 j48Var2 = s43.a;
                            if (zG2 || objS7 == j48Var2) {
                                objS7 = new qv0(7, ma5Var8);
                                qc5Var3.o0(objS7);
                            }
                            Modifier modifierE2 = w2f.e(uz4Var2, (Function1) objS7);
                            y68 y68Var = azc.a;
                            long j2 = qv2.b;
                            my0.a(dmd.b(modifierE2, azc.b(qv2.c(0.1f, j2), qv2.c(0.3f, j2)), cjf.a), qc5Var3, 0);
                            final x23 x23Var2 = x23Var;
                            boolean zI4 = qc5Var3.i(x23Var2);
                            final qg2 qg2Var3 = qg2Var2;
                            boolean zI5 = zI4 | qc5Var3.i(qg2Var3);
                            double d12 = d;
                            boolean zC = zI5 | qc5Var3.c(d12) | qc5Var3.c(dG);
                            final ma5 ma5Var9 = ma5Var;
                            boolean zG3 = zC | qc5Var3.g(ma5Var9);
                            final double d13 = d6;
                            boolean zC2 = zG3 | qc5Var3.c(d13);
                            final double d14 = d3;
                            boolean zC3 = zC2 | qc5Var3.c(d14) | qc5Var3.g(ma5Var8);
                            Object objS8 = qc5Var3.S();
                            if (zC3 || objS8 == j48Var2) {
                                d7 = d12;
                                objS8 = new Function3() { // from class: eg2
                                    {
                                        List list4 = pg2.a;
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj7, Object obj8, Object obj9) {
                                        List list4 = pg2.a;
                                        ls7 ls7Var = (ls7) obj7;
                                        fs7 fs7Var = (fs7) obj8;
                                        ls7Var.getClass();
                                        fs7Var.getClass();
                                        p00 p00VarF = dxd.f(x23Var2, qg2Var3, d7, dG, ma5Var9, d13, d14, ls7Var.c());
                                        int iN = qr7.n(p00VarF.c * ((double) ls7Var.c()));
                                        if (iN < 0) {
                                            iN = 0;
                                        }
                                        int iN2 = qr7.n(p00VarF.d * ((double) ls7Var.c()));
                                        if (iN2 < 0) {
                                            iN2 = 0;
                                        }
                                        if (!((iN2 >= 0) & (iN >= 0))) {
                                            q86.a("width and height must be >= 0");
                                        }
                                        p09 p09VarZ = fs7Var.z(dd3.h(iN, iN, iN2, iN2));
                                        return ls7Var.w(p09VarZ.a, p09VarZ.b, cn4.a, new dz(15, p09VarZ, p00VarF, ma5Var8));
                                    }
                                };
                                ma5Var5 = ma5Var9;
                                d8 = d13;
                                d9 = d14;
                                ma5Var6 = ma5Var8;
                                qc5Var3.o0(objS8);
                            } else {
                                d9 = d14;
                                ma5Var5 = ma5Var9;
                                ma5Var6 = ma5Var8;
                                d8 = d13;
                                d7 = d12;
                            }
                            r08 r08Var2 = r08.b;
                            Modifier modifierC = o7f.c(r08Var2, (Function3) objS8);
                            ma5 ma5Var10 = ma5Var6;
                            lx1 lx1Var3 = lx1Var2;
                            js7 js7VarC = my0.c(mm5.a, false);
                            final ma5 ma5Var11 = ma5Var5;
                            int iHashCode = Long.hashCode(qc5Var3.T);
                            gx8 gx8VarM = qc5Var3.m();
                            Modifier modifierF = gjf.f(qc5Var3, modifierC);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var3.i0();
                            if (qc5Var3.S) {
                                qc5Var3.l(f63Var);
                            } else {
                                qc5Var3.r0();
                            }
                            bjf.j(l43.f, qc5Var3, js7VarC);
                            bjf.j(l43.e, qc5Var3, gx8VarM);
                            bjf.j(l43.g, qc5Var3, Integer.valueOf(iHashCode));
                            bjf.i(qc5Var3, l43.h);
                            bjf.j(l43.d, qc5Var3, modifierF);
                            z23Var.invoke(Double.valueOf(dH), modifier, qc5Var3, 0);
                            qc5Var3.q(true);
                            ma5 ma5Var12 = ma5Var3;
                            boolean zG4 = qc5Var3.g(ma5Var12);
                            Object objS9 = qc5Var3.S();
                            if (zG4 || objS9 == j48Var2) {
                                objS9 = new mv1(2, ma5Var12);
                                qc5Var3.o0(objS9);
                            }
                            my0.a(wtb.a(uz4Var2, ma5Var12, (PointerInputEventHandler) objS9), qc5Var3, 0);
                            boolean z8 = z2;
                            boolean z9 = z;
                            float f7 = f3;
                            boolean z10 = z4;
                            g9c g9cVar2 = g9cVar;
                            if (z8) {
                                qc5Var3.e0(-303089327);
                                final double d15 = d8;
                                boolean zI6 = qc5Var3.i(x23Var2) | qc5Var3.i(qg2Var3) | qc5Var3.c(d7) | qc5Var3.c(dG) | qc5Var3.g(ma5Var11) | qc5Var3.c(d15);
                                final double d16 = d9;
                                boolean zC4 = zI6 | qc5Var3.c(d16);
                                Object objS10 = qc5Var3.S();
                                if (zC4 || objS10 == j48Var2) {
                                    final int i10 = 0;
                                    obj6 = new Function1(x23Var2, qg2Var3, d7, dG, ma5Var11, d15, d16, i10) { // from class: fg2
                                        public final /* synthetic */ double X;
                                        public final /* synthetic */ int a;
                                        public final /* synthetic */ x23 b;
                                        public final /* synthetic */ qg2 c;
                                        public final /* synthetic */ double d;
                                        public final /* synthetic */ double e;
                                        public final /* synthetic */ ma5 f;
                                        public final /* synthetic */ double g;

                                        /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
                                        {
                                            this.a = i10;
                                            switch (i10) {
                                            }
                                            List list4 = pg2.a;
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj7) {
                                            switch (this.a) {
                                                case 0:
                                                    List list4 = pg2.a;
                                                    p24 p24Var = (p24) obj7;
                                                    p24Var.getClass();
                                                    return new pa6(((long) qr7.n(dxd.f(this.b, this.c, this.d, this.e, this.f, this.g, this.X, p24Var.c()).f * ((double) p24Var.c()))) & 4294967295L);
                                                default:
                                                    List list5 = pg2.a;
                                                    p24 p24Var2 = (p24) obj7;
                                                    p24Var2.getClass();
                                                    return new pa6(((long) qr7.n(dxd.f(this.b, this.c, this.d, this.e, this.f, this.g, this.X, p24Var2.c()).g * ((double) p24Var2.c()))) & 4294967295L);
                                            }
                                        }
                                    };
                                    d10 = d15;
                                    d11 = d16;
                                    qc5Var3.o0(obj6);
                                } else {
                                    obj6 = objS10;
                                    d11 = d16;
                                    d10 = d15;
                                }
                                ma5Var7 = ma5Var11;
                                r08Var = r08Var2;
                                f6 = f7;
                                Modifier modifierE3 = w2f.e(naf.g(r08Var2, (Function1) obj6), new ig2(ma5Var10, f7, z9 ? icf.a(1.0f, 1.0f) : icf.a(0.0f, 1.0f), 1));
                                nf4 nf4Var = mx1.a;
                                modifierE3.getClass();
                                if (z10) {
                                    lx1Var = lx1Var3;
                                } else {
                                    lx1Var = lx1Var3;
                                    modifierE3 = wtb.a(modifierE3, iicVar, lx1Var);
                                }
                                lx1Var3 = lx1Var;
                                z7 = z10;
                                dxd.a(z9, modifierE3, xse.k(2062839520, new gg2(z10, str, g9cVar2, y28Var, function1, ma5Var2), qc5Var3), qc5Var3, 384);
                                qc5Var3.q(false);
                            } else {
                                z7 = z10;
                                g9cVar2 = g9cVar2;
                                d10 = d8;
                                d11 = d9;
                                r08Var = r08Var2;
                                f6 = f7;
                                qg2Var3 = qg2Var3;
                                ma5Var7 = ma5Var11;
                                qc5Var3.e0(-302686668);
                                qc5Var3.q(false);
                            }
                            final ma5 ma5Var13 = ma5Var7;
                            boolean zI7 = qc5Var3.i(x23Var2) | qc5Var3.i(qg2Var3) | qc5Var3.c(d7) | qc5Var3.c(dG) | qc5Var3.g(ma5Var13);
                            final double d17 = d10;
                            final qg2 qg2Var4 = qg2Var3;
                            final double d18 = d7;
                            final double d19 = d11;
                            boolean zC5 = qc5Var3.c(d19) | zI7 | qc5Var3.c(d17);
                            Object objS11 = qc5Var3.S();
                            if (zC5 || objS11 == j48Var2) {
                                final int i11 = 1;
                                objS11 = new Function1(x23Var2, qg2Var4, d18, dG, ma5Var13, d17, d19, i11) { // from class: fg2
                                    public final /* synthetic */ double X;
                                    public final /* synthetic */ int a;
                                    public final /* synthetic */ x23 b;
                                    public final /* synthetic */ qg2 c;
                                    public final /* synthetic */ double d;
                                    public final /* synthetic */ double e;
                                    public final /* synthetic */ ma5 f;
                                    public final /* synthetic */ double g;

                                    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
                                    {
                                        this.a = i11;
                                        switch (i11) {
                                        }
                                        List list4 = pg2.a;
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj7) {
                                        switch (this.a) {
                                            case 0:
                                                List list4 = pg2.a;
                                                p24 p24Var = (p24) obj7;
                                                p24Var.getClass();
                                                return new pa6(((long) qr7.n(dxd.f(this.b, this.c, this.d, this.e, this.f, this.g, this.X, p24Var.c()).f * ((double) p24Var.c()))) & 4294967295L);
                                            default:
                                                List list5 = pg2.a;
                                                p24 p24Var2 = (p24) obj7;
                                                p24Var2.getClass();
                                                return new pa6(((long) qr7.n(dxd.f(this.b, this.c, this.d, this.e, this.f, this.g, this.X, p24Var2.c()).g * ((double) p24Var2.c()))) & 4294967295L);
                                        }
                                    }
                                };
                                qc5Var3.o0(objS11);
                            }
                            Modifier modifierE4 = w2f.e(naf.g(r08Var, (Function1) objS11), new ig2(ma5Var10, f6, z9 ? icf.a(1.0f, 0.0f) : icf.a(0.0f, 0.0f), 1));
                            nf4 nf4Var2 = mx1.a;
                            modifierE4.getClass();
                            if (!z7) {
                                modifierE4 = wtb.a(modifierE4, iicVar, lx1Var3);
                            }
                            dxd.a(z9, modifierE4, xse.k(-844359035, new hg2(list, str4, g9cVar2), qc5Var3), qc5Var3, 384);
                        } else {
                            qc5Var3.Y();
                        }
                        return iicVar;
                    }
                };
                qc5 qc5Var3 = qc5Var2;
                yxe.a(modifierE, null, xse.k(-746233970, function3, qc5Var3), qc5Var3, 3072, 6);
                str3 = str4;
                qc5Var = qc5Var3;
            } else {
                f = fC;
            }
            final float f6 = (float) dDoubleValue2;
            zI = qc5Var2.i(x23Var);
            objS = qc5Var2.S();
            if (zI) {
                objS = new kg2(x23Var, 0);
                qc5Var2.o0(objS);
            } else {
                objS = new kg2(x23Var, 0);
                qc5Var2.o0(objS);
            }
            ma5Var4 = (ma5) objS;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            jA = icf.a(f2, 0.5f);
            zG = qc5Var2.g(x23Var) | qc5Var2.f(jA) | qc5Var2.g(g9cVar) | qc5Var2.g(y28Var);
            objS2 = qc5Var2.S();
            if (zG) {
                ma5Var4.getClass();
                r28Var = (r28) linkedHashMap.get("chat-bubble-lift");
                if (r28Var != null) {
                    dDoubleValue = 1.04d;
                } else {
                    dDoubleValue = 1.04d;
                }
                float f7 = (float) dDoubleValue;
                obj = (List) g9cVar.g.get("shadowBubbleLift");
                if (obj == null) {
                    obj = bn4.a;
                }
                objS2 = xye.d(w2f.e(r08.b, new ig2(f7, ma5Var4, jA)), new ey1(15, ma5Var4, obj));
                qc5Var2.o0(objS2);
            } else {
                ma5Var4.getClass();
                r28Var = (r28) linkedHashMap.get("chat-bubble-lift");
                if (r28Var != null) {
                    dDoubleValue = 1.04d;
                } else {
                    dDoubleValue = 1.04d;
                }
                float f8 = (float) dDoubleValue;
                obj = (List) g9cVar.g.get("shadowBubbleLift");
                if (obj == null) {
                    obj = bn4.a;
                }
                objS2 = xye.d(w2f.e(r08.b, new ig2(f8, ma5Var4, jA)), new ey1(15, ma5Var4, obj));
                qc5Var2.o0(objS2);
            }
            final Modifier modifier2 = (Modifier) objS2;
            uz4 uz4Var2 = m8b.c;
            zI2 = qc5Var2.i(qg2Var2);
            objS3 = qc5Var2.S();
            if (zI2) {
                objS3 = new ze2(qg2Var2, 2);
                qc5Var2.o0(objS3);
            } else {
                objS3 = new ze2(qg2Var2, 2);
                qc5Var2.o0(objS3);
            }
            Modifier modifierE2 = saf.e(uz4Var2, (Function1) objS3);
            final float f9 = f;
            final double d7 = d4;
            Function3 function4 = new Function3() { // from class: cg2
                {
                    List list3 = pg2.a;
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    final double d8;
                    ma5 ma5Var5;
                    double d9;
                    double d10;
                    ma5 ma5Var6;
                    boolean z7;
                    double d11;
                    double d12;
                    r08 r08Var;
                    float f10;
                    ma5 ma5Var7;
                    Object obj6;
                    lx1 lx1Var;
                    lx1 lx1Var2 = lx1.b;
                    List list3 = pg2.a;
                    zy0 zy0Var = (zy0) obj3;
                    Composer composer2 = (Composer) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    zy0Var.getClass();
                    long j = zy0Var.b;
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((qc5) composer2).g(zy0Var) ? 4 : 2;
                    }
                    qc5 qc5Var4 = (qc5) composer2;
                    boolean zV = qc5Var4.V(iIntValue & 1, (iIntValue & 19) != 18);
                    iic iicVar = iic.a;
                    if (zV) {
                        final double dG = bd3.g(j);
                        double dH = ((double) bd3.h(j)) / ((double) f9);
                        uz4 uz4Var3 = m8b.c;
                        final ma5 ma5Var8 = ma5Var4;
                        boolean zG2 = qc5Var4.g(ma5Var8);
                        Object objS7 = qc5Var4.S();
                        j48 j48Var2 = s43.a;
                        if (zG2 || objS7 == j48Var2) {
                            objS7 = new qv0(7, ma5Var8);
                            qc5Var4.o0(objS7);
                        }
                        Modifier modifierE3 = w2f.e(uz4Var3, (Function1) objS7);
                        y68 y68Var = azc.a;
                        long j2 = qv2.b;
                        my0.a(dmd.b(modifierE3, azc.b(qv2.c(0.1f, j2), qv2.c(0.3f, j2)), cjf.a), qc5Var4, 0);
                        final x23 x23Var2 = x23Var;
                        boolean zI4 = qc5Var4.i(x23Var2);
                        final qg2 qg2Var3 = qg2Var2;
                        boolean zI5 = zI4 | qc5Var4.i(qg2Var3);
                        double d13 = d;
                        boolean zC = zI5 | qc5Var4.c(d13) | qc5Var4.c(dG);
                        final ma5 ma5Var9 = ma5Var;
                        boolean zG3 = zC | qc5Var4.g(ma5Var9);
                        final double d14 = d7;
                        boolean zC2 = zG3 | qc5Var4.c(d14);
                        final double d15 = d3;
                        boolean zC3 = zC2 | qc5Var4.c(d15) | qc5Var4.g(ma5Var8);
                        Object objS8 = qc5Var4.S();
                        if (zC3 || objS8 == j48Var2) {
                            d8 = d13;
                            objS8 = new Function3() { // from class: eg2
                                {
                                    List list4 = pg2.a;
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj7, Object obj8, Object obj9) {
                                    List list4 = pg2.a;
                                    ls7 ls7Var = (ls7) obj7;
                                    fs7 fs7Var = (fs7) obj8;
                                    ls7Var.getClass();
                                    fs7Var.getClass();
                                    p00 p00VarF = dxd.f(x23Var2, qg2Var3, d8, dG, ma5Var9, d14, d15, ls7Var.c());
                                    int iN = qr7.n(p00VarF.c * ((double) ls7Var.c()));
                                    if (iN < 0) {
                                        iN = 0;
                                    }
                                    int iN2 = qr7.n(p00VarF.d * ((double) ls7Var.c()));
                                    if (iN2 < 0) {
                                        iN2 = 0;
                                    }
                                    if (!((iN2 >= 0) & (iN >= 0))) {
                                        q86.a("width and height must be >= 0");
                                    }
                                    p09 p09VarZ = fs7Var.z(dd3.h(iN, iN, iN2, iN2));
                                    return ls7Var.w(p09VarZ.a, p09VarZ.b, cn4.a, new dz(15, p09VarZ, p00VarF, ma5Var8));
                                }
                            };
                            ma5Var5 = ma5Var9;
                            d9 = d14;
                            d10 = d15;
                            ma5Var6 = ma5Var8;
                            qc5Var4.o0(objS8);
                        } else {
                            d10 = d15;
                            ma5Var5 = ma5Var9;
                            ma5Var6 = ma5Var8;
                            d9 = d14;
                            d8 = d13;
                        }
                        r08 r08Var2 = r08.b;
                        Modifier modifierC = o7f.c(r08Var2, (Function3) objS8);
                        ma5 ma5Var10 = ma5Var6;
                        lx1 lx1Var3 = lx1Var2;
                        js7 js7VarC = my0.c(mm5.a, false);
                        final ma5 ma5Var11 = ma5Var5;
                        int iHashCode = Long.hashCode(qc5Var4.T);
                        gx8 gx8VarM = qc5Var4.m();
                        Modifier modifierF = gjf.f(qc5Var4, modifierC);
                        m43.r.getClass();
                        f63 f63Var = l43.b;
                        qc5Var4.i0();
                        if (qc5Var4.S) {
                            qc5Var4.l(f63Var);
                        } else {
                            qc5Var4.r0();
                        }
                        bjf.j(l43.f, qc5Var4, js7VarC);
                        bjf.j(l43.e, qc5Var4, gx8VarM);
                        bjf.j(l43.g, qc5Var4, Integer.valueOf(iHashCode));
                        bjf.i(qc5Var4, l43.h);
                        bjf.j(l43.d, qc5Var4, modifierF);
                        z23Var.invoke(Double.valueOf(dH), modifier2, qc5Var4, 0);
                        qc5Var4.q(true);
                        ma5 ma5Var12 = ma5Var3;
                        boolean zG4 = qc5Var4.g(ma5Var12);
                        Object objS9 = qc5Var4.S();
                        if (zG4 || objS9 == j48Var2) {
                            objS9 = new mv1(2, ma5Var12);
                            qc5Var4.o0(objS9);
                        }
                        my0.a(wtb.a(uz4Var3, ma5Var12, (PointerInputEventHandler) objS9), qc5Var4, 0);
                        boolean z8 = z2;
                        boolean z9 = z;
                        float f11 = f6;
                        boolean z10 = z4;
                        g9c g9cVar2 = g9cVar;
                        if (z8) {
                            qc5Var4.e0(-303089327);
                            final double d16 = d9;
                            boolean zI6 = qc5Var4.i(x23Var2) | qc5Var4.i(qg2Var3) | qc5Var4.c(d8) | qc5Var4.c(dG) | qc5Var4.g(ma5Var11) | qc5Var4.c(d16);
                            final double d17 = d10;
                            boolean zC4 = zI6 | qc5Var4.c(d17);
                            Object objS10 = qc5Var4.S();
                            if (zC4 || objS10 == j48Var2) {
                                final int i10 = 0;
                                obj6 = new Function1(x23Var2, qg2Var3, d8, dG, ma5Var11, d16, d17, i10) { // from class: fg2
                                    public final /* synthetic */ double X;
                                    public final /* synthetic */ int a;
                                    public final /* synthetic */ x23 b;
                                    public final /* synthetic */ qg2 c;
                                    public final /* synthetic */ double d;
                                    public final /* synthetic */ double e;
                                    public final /* synthetic */ ma5 f;
                                    public final /* synthetic */ double g;

                                    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
                                    {
                                        this.a = i10;
                                        switch (i10) {
                                        }
                                        List list4 = pg2.a;
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj7) {
                                        switch (this.a) {
                                            case 0:
                                                List list4 = pg2.a;
                                                p24 p24Var = (p24) obj7;
                                                p24Var.getClass();
                                                return new pa6(((long) qr7.n(dxd.f(this.b, this.c, this.d, this.e, this.f, this.g, this.X, p24Var.c()).f * ((double) p24Var.c()))) & 4294967295L);
                                            default:
                                                List list5 = pg2.a;
                                                p24 p24Var2 = (p24) obj7;
                                                p24Var2.getClass();
                                                return new pa6(((long) qr7.n(dxd.f(this.b, this.c, this.d, this.e, this.f, this.g, this.X, p24Var2.c()).g * ((double) p24Var2.c()))) & 4294967295L);
                                        }
                                    }
                                };
                                d11 = d16;
                                d12 = d17;
                                qc5Var4.o0(obj6);
                            } else {
                                obj6 = objS10;
                                d12 = d17;
                                d11 = d16;
                            }
                            ma5Var7 = ma5Var11;
                            r08Var = r08Var2;
                            f10 = f11;
                            Modifier modifierE4 = w2f.e(naf.g(r08Var2, (Function1) obj6), new ig2(ma5Var10, f11, z9 ? icf.a(1.0f, 1.0f) : icf.a(0.0f, 1.0f), 1));
                            nf4 nf4Var = mx1.a;
                            modifierE4.getClass();
                            if (z10) {
                                lx1Var = lx1Var3;
                            } else {
                                lx1Var = lx1Var3;
                                modifierE4 = wtb.a(modifierE4, iicVar, lx1Var);
                            }
                            lx1Var3 = lx1Var;
                            z7 = z10;
                            dxd.a(z9, modifierE4, xse.k(2062839520, new gg2(z10, str, g9cVar2, y28Var, function1, ma5Var2), qc5Var4), qc5Var4, 384);
                            qc5Var4.q(false);
                        } else {
                            z7 = z10;
                            g9cVar2 = g9cVar2;
                            d11 = d9;
                            d12 = d10;
                            r08Var = r08Var2;
                            f10 = f11;
                            qg2Var3 = qg2Var3;
                            ma5Var7 = ma5Var11;
                            qc5Var4.e0(-302686668);
                            qc5Var4.q(false);
                        }
                        final ma5 ma5Var13 = ma5Var7;
                        boolean zI7 = qc5Var4.i(x23Var2) | qc5Var4.i(qg2Var3) | qc5Var4.c(d8) | qc5Var4.c(dG) | qc5Var4.g(ma5Var13);
                        final double d18 = d11;
                        final qg2 qg2Var4 = qg2Var3;
                        final double d19 = d8;
                        final double d110 = d12;
                        boolean zC5 = qc5Var4.c(d110) | zI7 | qc5Var4.c(d18);
                        Object objS11 = qc5Var4.S();
                        if (zC5 || objS11 == j48Var2) {
                            final int i11 = 1;
                            objS11 = new Function1(x23Var2, qg2Var4, d19, dG, ma5Var13, d18, d110, i11) { // from class: fg2
                                public final /* synthetic */ double X;
                                public final /* synthetic */ int a;
                                public final /* synthetic */ x23 b;
                                public final /* synthetic */ qg2 c;
                                public final /* synthetic */ double d;
                                public final /* synthetic */ double e;
                                public final /* synthetic */ ma5 f;
                                public final /* synthetic */ double g;

                                /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
                                {
                                    this.a = i11;
                                    switch (i11) {
                                    }
                                    List list4 = pg2.a;
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj7) {
                                    switch (this.a) {
                                        case 0:
                                            List list4 = pg2.a;
                                            p24 p24Var = (p24) obj7;
                                            p24Var.getClass();
                                            return new pa6(((long) qr7.n(dxd.f(this.b, this.c, this.d, this.e, this.f, this.g, this.X, p24Var.c()).f * ((double) p24Var.c()))) & 4294967295L);
                                        default:
                                            List list5 = pg2.a;
                                            p24 p24Var2 = (p24) obj7;
                                            p24Var2.getClass();
                                            return new pa6(((long) qr7.n(dxd.f(this.b, this.c, this.d, this.e, this.f, this.g, this.X, p24Var2.c()).g * ((double) p24Var2.c()))) & 4294967295L);
                                    }
                                }
                            };
                            qc5Var4.o0(objS11);
                        }
                        Modifier modifierE5 = w2f.e(naf.g(r08Var, (Function1) objS11), new ig2(ma5Var10, f10, z9 ? icf.a(1.0f, 0.0f) : icf.a(0.0f, 0.0f), 1));
                        nf4 nf4Var2 = mx1.a;
                        modifierE5.getClass();
                        if (!z7) {
                            modifierE5 = wtb.a(modifierE5, iicVar, lx1Var3);
                        }
                        dxd.a(z9, modifierE5, xse.k(-844359035, new hg2(list, str4, g9cVar2), qc5Var4), qc5Var4, 384);
                    } else {
                        qc5Var4.Y();
                    }
                    return iicVar;
                }
            };
            qc5 qc5Var4 = qc5Var2;
            yxe.a(modifierE2, null, xse.k(-746233970, function4, qc5Var4), qc5Var4, 3072, 6);
            str3 = str4;
            qc5Var = qc5Var4;
        } else {
            qc5 qc5Var5 = qc5Var2;
            qc5Var5.Y();
            str3 = str2;
            qc5Var = qc5Var5;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: dg2
                @Override // defpackage.bb5
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iH = bc3.h(i | 1);
                    int iH2 = bc3.h(i2);
                    dxd.e(x23Var, z, str, d, ma5Var, g9cVar, y28Var, z23Var, z2, function1, ma5Var2, ma5Var3, list, str3, (Composer) obj3, iH, iH2, i3);
                    return iic.a;
                }
            };
        }
    }

    public static final p00 f(x23 x23Var, qg2 qg2Var, double d, double d2, ma5 ma5Var, double d3, double d4, float f) {
        List list = pg2.a;
        fn9 fn9Var = (fn9) ((tbb) ((y68) x23Var.d)).getValue();
        float f2 = fn9Var.b;
        float f3 = fn9Var.a;
        double d5 = f;
        double dIntBitsToFloat = ((double) (f2 - Float.intBitsToFloat((int) (qg2Var.a & 4294967295L)))) / d5;
        float f4 = fn9Var.d;
        double dIntBitsToFloat2 = ((double) (f4 - Float.intBitsToFloat((int) (4294967295L & qg2Var.a)))) / d5;
        double d6 = d + 12.0d;
        double dDoubleValue = ((d2 / d5) - ((Number) ma5Var.invoke()).doubleValue()) - 12.0d;
        double d7 = dIntBitsToFloat - d3;
        double d8 = dIntBitsToFloat2 + 12.0d + d4;
        double d9 = d8 > dDoubleValue ? dDoubleValue - d8 : 0.0d;
        if (d7 + d9 < d6) {
            d9 = d6 - d7;
        }
        double d10 = d9;
        double dIntBitsToFloat3 = ((double) (f3 - Float.intBitsToFloat((int) (qg2Var.a >> 32)))) / d5;
        double d11 = ((double) (fn9Var.c - f3)) / d5;
        double d12 = ((double) (f4 - fn9Var.b)) / d5;
        double dMin = Math.min(dIntBitsToFloat2 + d10 + 12.0d, dDoubleValue - d4);
        p00 p00Var = new p00();
        p00Var.a = dIntBitsToFloat3;
        p00Var.b = dIntBitsToFloat;
        p00Var.c = d11;
        p00Var.d = d12;
        p00Var.e = d10;
        p00Var.f = ((dIntBitsToFloat + d10) - 8.0d) - 46.0d;
        p00Var.g = dMin;
        return p00Var;
    }

    public static final void g(boolean z, String str, g9c g9cVar, y28 y28Var, Function1 function1, ma5 ma5Var, Composer composer, int i) {
        qc5 qc5Var;
        long j;
        Modifier modifierA;
        qc5 qc5Var2;
        long jB;
        Function1 function2;
        char c;
        Function1 function3 = function1;
        fs0 fs0Var = mm5.e;
        qc5 qc5Var3 = (qc5) composer;
        qc5Var3.g0(1916819677);
        int i2 = i | (qc5Var3.h(z) ? 4 : 2) | (qc5Var3.g(str) ? 32 : 16) | (qc5Var3.i(g9cVar) ? 256 : 128) | (qc5Var3.i(y28Var) ? 2048 : 1024) | (qc5Var3.i(function3) ? 16384 : 8192) | (qc5Var3.i(ma5Var) ? 131072 : 65536);
        if (qc5Var3.V(i2 & 1, (74899 & i2) != 74898)) {
            List list = pg2.a;
            r28 r28Var = (r28) y28Var.a.get("press-scale");
            y68 y68Var = azc.a;
            long j2 = qv2.b;
            long jC = qv2.c(0.05f, j2);
            long j3 = qv2.e;
            int i3 = i2;
            long jB2 = azc.b(jC, qv2.c(0.05f, j3));
            d9c d9cVar = (d9c) g9cVar.h.get("surfaceSystem");
            r08 r08Var = r08.b;
            if (d9cVar == null) {
                modifierA = dmd.b(r08Var, j3, q1a.a);
                j = jB2;
            } else {
                j = jB2;
                modifierA = acf.a(i08.z(r08Var, d9cVar, g9cVar, in5.b, null, j2, (96 & 32) != 0 ? null : null, true), q1a.a(50));
            }
            float f = 4.0f;
            Modifier modifierK = xbf.k(modifierA, 4.0f, 4.0f, 8.0f, 4.0f);
            z1a z1aVarA = y1a.a(kjd.a, mm5.y1, qc5Var3, 48);
            int iHashCode = Long.hashCode(qc5Var3.T);
            gx8 gx8VarM = qc5Var3.m();
            Modifier modifierF = gjf.f(qc5Var3, modifierK);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var3.i0();
            if (qc5Var3.S) {
                qc5Var3.l(f63Var);
            } else {
                qc5Var3.r0();
            }
            bjf.j(l43.f, qc5Var3, z1aVarA);
            bjf.j(l43.e, qc5Var3, gx8VarM);
            bjf.j(l43.g, qc5Var3, Integer.valueOf(iHashCode));
            bjf.i(qc5Var3, l43.h);
            bjf.j(l43.d, qc5Var3, modifierF);
            qc5Var3.e0(-486346288);
            Iterator it = pg2.a.iterator();
            int i4 = 0;
            while (true) {
                boolean zHasNext = it.hasNext();
                ep5 ep5Var = cjf.a;
                j48 j48Var = s43.a;
                if (!zHasNext) {
                    r08 r08Var2 = r08Var;
                    float f2 = f;
                    qc5 qc5Var4 = qc5Var3;
                    int i5 = i3;
                    r28 r28Var2 = r28Var;
                    qc5Var4.q(false);
                    long j4 = j;
                    Modifier modifierB = dmd.b(acf.a(m8b.l(n(xbf.l(r08Var2, f2, 0.0f, 0.0f, 0.0f, 14), z, pg2.a.size(), y28Var, qc5Var4, (i5 & 7168) | ((i5 << 3) & 112) | 6), 30.0f), q1a.a), j4, ep5Var);
                    jn5 jn5Var = jn5.b;
                    wz1 wz1VarZ = mx1.z(g9cVar, j4, r28Var2, null, false, 12);
                    boolean z2 = (i5 & 458752) == 131072;
                    Object objS = qc5Var4.S();
                    if (z2 || objS == j48Var) {
                        objS = new ts1(12, ma5Var);
                        qc5Var2 = qc5Var4;
                        qc5Var2.o0(objS);
                    } else {
                        qc5Var2 = qc5Var4;
                    }
                    qc5 qc5Var5 = qc5Var2;
                    Modifier modifierB2 = mx1.B(modifierB, r28Var2, jn5Var, false, null, wz1VarZ, (ma5) objS, qc5Var5, 12);
                    Object objS2 = qc5Var5.S();
                    if (objS2 == j48Var) {
                        objS2 = new sc2(5);
                        qc5Var5.o0(objS2);
                    }
                    Modifier modifierB3 = sta.b(modifierB2, false, (Function1) objS2);
                    js7 js7VarC = my0.c(fs0Var, false);
                    int iHashCode2 = Long.hashCode(qc5Var5.T);
                    gx8 gx8VarM2 = qc5Var5.m();
                    Modifier modifierF2 = gjf.f(qc5Var5, modifierB3);
                    m43.r.getClass();
                    f63 f63Var2 = l43.b;
                    qc5Var5.i0();
                    if (qc5Var5.S) {
                        qc5Var5.l(f63Var2);
                    } else {
                        qc5Var5.r0();
                    }
                    bjf.j(l43.f, qc5Var5, js7VarC);
                    bjf.j(l43.e, qc5Var5, gx8VarM2);
                    bjf.j(l43.g, qc5Var5, Integer.valueOf(iHashCode2));
                    bjf.i(qc5Var5, l43.h);
                    bjf.j(l43.d, qc5Var5, modifierF2);
                    w50 w50Var = w50.a;
                    Modifier modifierL = m8b.l(r08Var2, 22.0f);
                    y68 y68Var2 = azc.a;
                    w50Var.a("chrome-icon-plus", modifierL, new qv2(azc.b(qv2.b, qv2.e)), null, null, qc5Var5, 196662, 24);
                    qc5Var = qc5Var5;
                    qc5Var.q(true);
                    qc5Var.q(true);
                    break;
                }
                Object next = it.next();
                int i6 = i4 + 1;
                if (i4 < 0) {
                    kv2.s();
                    throw null;
                }
                String str2 = (String) next;
                if (rg6.d(str, str2)) {
                    y68 y68Var3 = azc.a;
                    jB = azc.b(qv2.c(0.1f, qv2.b), qv2.c(0.15f, qv2.e));
                } else {
                    jB = qv2.i;
                }
                qc5 qc5Var6 = qc5Var3;
                r08 r08Var3 = r08Var;
                Modifier modifierB4 = dmd.b(acf.a(m8b.l(n(r08Var, z, i4, y28Var, qc5Var6, ((i3 << 3) & 112) | 6 | (i3 & 7168)), 38.0f), q1a.a), jB, ep5Var);
                jn5 jn5Var2 = jn5.b;
                boolean zG = qc5Var6.g(str2) | ((57344 & i3) == 16384);
                Object objS3 = qc5Var6.S();
                if (zG || objS3 == j48Var) {
                    function2 = function1;
                    c = 2;
                    objS3 = new m11(2, function2, str2);
                    qc5Var6.o0(objS3);
                } else {
                    function2 = function1;
                    c = 2;
                }
                ma5 ma5Var2 = (ma5) objS3;
                float f3 = f;
                r28 r28Var3 = r28Var;
                Modifier modifierB5 = mx1.B(modifierB4, r28Var3, jn5Var2, false, null, null, ma5Var2, qc5Var6, 28);
                js7 js7VarC2 = my0.c(fs0Var, false);
                int iHashCode3 = Long.hashCode(qc5Var6.T);
                gx8 gx8VarM3 = qc5Var6.m();
                Modifier modifierF3 = gjf.f(qc5Var6, modifierB5);
                m43.r.getClass();
                f63 f63Var3 = l43.b;
                qc5Var6.i0();
                if (qc5Var6.S) {
                    qc5Var6.l(f63Var3);
                } else {
                    qc5Var6.r0();
                }
                bjf.j(l43.f, qc5Var6, js7VarC2);
                bjf.j(l43.e, qc5Var6, gx8VarM3);
                bjf.j(l43.g, qc5Var6, Integer.valueOf(iHashCode3));
                bjf.i(qc5Var6, l43.h);
                bjf.j(l43.d, qc5Var6, modifierF3);
                c5c.d(str2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, e72.G(24.0d, null, 0L, 0.0d, qc5Var6, 6, 14), qc5Var6, 0, 0, 131070);
                qc5Var6.q(true);
                function3 = function2;
                i3 = i3;
                qc5Var3 = qc5Var6;
                r28Var = r28Var3;
                i4 = i6;
                r08Var = r08Var3;
                f = f3;
            }
        } else {
            qc5Var = qc5Var3;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new gg2(z, str, g9cVar, y28Var, function1, ma5Var, i);
        }
    }

    public static void h(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr2[6] ^ jArr[6];
    }

    public static void i(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        jArr2[0] = j & 562949953421311L;
        jArr2[1] = ((j >>> 49) ^ (j2 << 15)) & 562949953421311L;
        jArr2[2] = ((j2 >>> 34) ^ (j3 << 30)) & 562949953421311L;
        jArr2[3] = (j3 >>> 19) ^ (j4 << 45);
    }

    public static void j(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[4];
        i(jArr, jArr4);
        i(jArr2, jArr5);
        k(jArr4[0], jArr5[0], jArr3, 0);
        k(jArr4[1], jArr5[1], jArr3, 1);
        k(jArr4[2], jArr5[2], jArr3, 2);
        k(jArr4[3], jArr5[3], jArr3, 3);
        for (int i = 5; i > 0; i--) {
            jArr3[i] = jArr3[i] ^ jArr3[i - 1];
        }
        k(jArr4[1] ^ jArr4[0], jArr5[1] ^ jArr5[0], jArr3, 1);
        k(jArr4[3] ^ jArr4[2], jArr5[3] ^ jArr5[2], jArr3, 3);
        for (int i2 = 7; i2 > 1; i2--) {
            jArr3[i2] = jArr3[i2] ^ jArr3[i2 - 2];
        }
        long j = jArr4[0] ^ jArr4[2];
        long j2 = jArr4[1] ^ jArr4[3];
        long j3 = jArr5[0] ^ jArr5[2];
        long j4 = jArr5[3] ^ jArr5[1];
        k(j ^ j2, j3 ^ j4, jArr3, 3);
        long[] jArr6 = new long[3];
        k(j, j3, jArr6, 0);
        k(j2, j4, jArr6, 1);
        long j5 = jArr6[0];
        long j6 = jArr6[1];
        long j7 = jArr6[2];
        long j8 = jArr3[2] ^ j5;
        jArr3[2] = j8;
        long j9 = (j5 ^ j6) ^ jArr3[3];
        jArr3[3] = j9;
        long j10 = (j6 ^ j7) ^ jArr3[4];
        jArr3[4] = j10;
        long j11 = j7 ^ jArr3[5];
        jArr3[5] = j11;
        long j12 = jArr3[0];
        long j13 = jArr3[1];
        long j14 = jArr3[6];
        long j15 = jArr3[7];
        jArr3[0] = j12 ^ (j13 << 49);
        jArr3[1] = (j13 >>> 15) ^ (j8 << 34);
        jArr3[2] = (j8 >>> 30) ^ (j9 << 19);
        jArr3[3] = ((j9 >>> 45) ^ (j10 << 4)) ^ (j11 << 53);
        jArr3[4] = ((j10 >>> 60) ^ (j14 << 38)) ^ (j11 >>> 11);
        jArr3[5] = (j14 >>> 26) ^ (j15 << 23);
        jArr3[6] = j15 >>> 41;
        jArr3[7] = 0;
    }

    public static void k(long j, long j2, long[] jArr, int i) {
        long j3 = j2 << 1;
        long j4 = j3 ^ j2;
        long j5 = j2 << 2;
        long j6 = j4 << 1;
        long[] jArr2 = {0, j2, j3, j4, j5, j5 ^ j2, j6, j6 ^ j2};
        int i2 = (int) j;
        long j7 = (jArr2[(i2 >>> 3) & 7] << 3) ^ jArr2[i2 & 7];
        long j8 = 0;
        int i3 = 36;
        do {
            int i4 = (int) (j >>> i3);
            long j9 = (((jArr2[i4 & 7] ^ (jArr2[(i4 >>> 3) & 7] << 3)) ^ (jArr2[(i4 >>> 6) & 7] << 6)) ^ (jArr2[(i4 >>> 9) & 7] << 9)) ^ (jArr2[(i4 >>> 12) & 7] << 12);
            j7 ^= j9 << i3;
            j8 ^= j9 >>> (-i3);
            i3 -= 15;
        } while (i3 > 0);
        jArr[i] = jArr[i] ^ (562949953421311L & j7);
        int i5 = i + 1;
        jArr[i5] = jArr[i5] ^ ((j7 >>> 49) ^ (j8 << 15));
    }

    public static void l(long[] jArr, long[] jArr2) {
        twe.d(0, jArr[0], jArr2);
        twe.d(2, jArr[1], jArr2);
        twe.d(4, jArr[2], jArr2);
        jArr2[6] = jArr[3] & 1;
    }

    public static void m(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[8];
        j(jArr, jArr2, jArr4);
        o(jArr4, jArr3);
    }

    public static final Modifier n(Modifier modifier, boolean z, int i, y28 y28Var, Composer composer, int i2) {
        Double d;
        r28 r28Var = (r28) y28Var.a.get("chat-palette-wave");
        float fDoubleValue = (float) ((r28Var == null || (d = (Double) r28Var.c.get("from_scale")) == null) ? 0.7d : d.doubleValue());
        qc5 qc5Var = (qc5) composer;
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        if (objS == j48Var) {
            objS = yl3.a(fDoubleValue);
            qc5Var.o0(objS);
        }
        yr yrVar = (yr) objS;
        Boolean boolValueOf = Boolean.valueOf(z);
        boolean zI = ((((i2 & 112) ^ 48) > 32 && qc5Var.h(z)) || (i2 & 48) == 32) | qc5Var.i(yrVar) | qc5Var.i(y28Var) | qc5Var.e(i) | qc5Var.d(fDoubleValue);
        Object objS2 = qc5Var.S();
        if (zI || objS2 == j48Var) {
            objS2 = new og2(z, yrVar, y28Var, i, fDoubleValue, null);
            qc5Var.o0(objS2);
        }
        xze.f((bb5) objS2, qc5Var, boolValueOf);
        boolean zI2 = qc5Var.i(yrVar);
        Object objS3 = qc5Var.S();
        if (zI2 || objS3 == j48Var) {
            objS3 = new ex1(yrVar, 6);
            qc5Var.o0(objS3);
        }
        return w2f.e(modifier, (Function1) objS3);
    }

    public static void o(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        long j6 = jArr[5];
        long j7 = jArr[6];
        long j8 = j5 ^ (j7 >>> 50);
        long j9 = (j4 ^ ((j7 >>> 1) ^ (j7 << 14))) ^ (j6 >>> 50);
        long j10 = j ^ (j8 << 63);
        long j11 = (j2 ^ (j6 << 63)) ^ ((j8 >>> 1) ^ (j8 << 14));
        long j12 = ((j3 ^ (j7 << 63)) ^ ((j6 >>> 1) ^ (j6 << 14))) ^ (j8 >>> 50);
        long j13 = j9 >>> 1;
        jArr2[0] = (j10 ^ j13) ^ (j13 << 15);
        jArr2[1] = (j9 >>> 50) ^ j11;
        jArr2[2] = j12;
        jArr2[3] = 1 & j9;
    }

    public static void p(int i, long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[8];
        l(jArr, jArr3);
        o(jArr3, jArr2);
        while (true) {
            i--;
            if (i <= 0) {
                return;
            }
            l(jArr2, jArr3);
            o(jArr3, jArr2);
        }
    }

    public static final double q(int i, int i2, int i3, double d) {
        long j = ((((long) i2) * (-4658895280553007687L)) ^ (((long) i) * (-7046029254386353131L))) ^ (((long) i3) * (-7723592293110705685L));
        long j2 = (j ^ (j >>> 30)) * (-4658895280553007687L);
        long j3 = (j2 ^ (j2 >>> 27)) * (-7723592293110705685L);
        return ksb.e(1.0d, d, ajf.m((j3 ^ (j3 >>> 31)) >>> 11) / 9.007199254740992E15d, d);
    }
}
