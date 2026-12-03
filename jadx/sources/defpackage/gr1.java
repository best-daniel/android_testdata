package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gr1 {
    public static final List a = kv2.n(Float.valueOf(1.0f), Float.valueOf(0.78f), Float.valueOf(0.6f), Float.valueOf(0.45f), Float.valueOf(0.32f), Float.valueOf(0.2f));

    public static final void a(List list, List list2, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1973212289);
        int i2 = (qc5Var.g(list) ? 4 : 2) | i | (qc5Var.g(list2) ? 32 : 16);
        int i3 = 0;
        if (qc5Var.V(i2 & 1, (i2 & 19) != 18)) {
            l5c l5cVarE = x9f.e(qc5Var);
            p24 p24Var = (p24) qc5Var.k(h63.h);
            Modifier modifierA = b7d.a(m8b.d(r08.b, 1.0f), 1.8f);
            boolean zG = ((i2 & 112) == 32) | qc5Var.g(l5cVarE) | qc5Var.g(p24Var) | ((i2 & 14) == 4);
            Object objS = qc5Var.S();
            if (zG || objS == s43.a) {
                dr1 dr1Var = new dr1(l5cVarE, p24Var, list2, list, 0);
                qc5Var.o0(dr1Var);
                objS = dr1Var;
            }
            my0.a(xye.c(modifierA, (Function1) objS), qc5Var, 0);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new er1(i, i3, list, list2);
        }
    }

    public static final void b(br1 br1Var, wg wgVar, Composer composer, int i) {
        int i2;
        wg wgVar2;
        boolean z;
        wgVar.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1301697402);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(br1Var) : qc5Var.i(br1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var.g(wgVar) : qc5Var.i(wgVar) ? 32 : 16;
        }
        int i3 = i2;
        if (qc5Var.V(i3 & 1, (i3 & 19) != 18)) {
            qn5 qn5Var = new qn5(28.0d, 28.0d, 28.0d, 28.0d);
            r08 r08Var = r08.b;
            Modifier modifierD = m8b.d(r08Var, 1.0f);
            iw2 iw2VarA = hw2.a(new z30(14.0f, true, new oq3(14)), mm5.A1, qc5Var, 6);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierD);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            nr nrVar = l43.f;
            bjf.j(nrVar, qc5Var, iw2VarA);
            nr nrVar2 = l43.e;
            bjf.j(nrVar2, qc5Var, gx8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            nr nrVar3 = l43.g;
            bjf.j(nrVar3, qc5Var, numValueOf);
            e43 e43Var = l43.h;
            bjf.i(qc5Var, e43Var);
            nr nrVar4 = l43.d;
            bjf.j(nrVar4, qc5Var, modifierF);
            yv0.b(br1Var.b, br1Var.c, br1Var.d, wgVar, null, qc5Var, 4608 | ((i3 << 6) & 7168));
            wgVar2 = wgVar;
            Modifier modifierH = xbf.h(dmd.b(yv0.E(m8b.d(r08Var, 1.0f), qv2.c(0.04f, qv2.b), 6.0d, 1.0d, qn5Var, qv2.d(yv0.x())), yv0.x(), qn5Var.a()), 18.0f);
            iw2 iw2VarA2 = hw2.a(new z30(6.0f, true, new oq3(14)), mm5.C1, qc5Var, 54);
            int iHashCode2 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM2 = qc5Var.m();
            Modifier modifierF2 = gjf.f(qc5Var, modifierH);
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(nrVar, qc5Var, iw2VarA2);
            bjf.j(nrVar2, qc5Var, gx8VarM2);
            ih1.o(iHashCode2, qc5Var, nrVar3, qc5Var, e43Var);
            bjf.j(nrVar4, qc5Var, modifierF2);
            List list = br1Var.e;
            List list2 = bn4.a;
            if (list == null) {
                list = list2;
            }
            List list3 = br1Var.f;
            if (list3 != null) {
                list2 = list3;
            }
            int iOrdinal = br1Var.a.ordinal();
            if (iOrdinal == 0) {
                z = false;
                qc5Var.e0(43478296);
                a(list, list2, qc5Var, 0);
                qc5Var.q(false);
            } else if (iOrdinal == 1) {
                z = false;
                qc5Var.e0(43480569);
                c(list, list2, qc5Var, 0);
                qc5Var.q(false);
            } else if (iOrdinal == 2) {
                z = false;
                qc5Var.e0(43482847);
                e(list, list2, wgVar2, qc5Var, ((i3 << 3) & 896) | 512);
                qc5Var.q(false);
            } else {
                if (iOrdinal != 3) {
                    throw ih1.n(qc5Var, 43476699, false);
                }
                qc5Var.e0(43485427);
                f(br1Var, qc5Var, i3 & 14);
                z = false;
                qc5Var.q(false);
            }
            String str = br1Var.g;
            if (str == null) {
                qc5Var.e0(1348113369);
                qc5Var.q(z);
            } else {
                qc5Var.e0(1348113370);
                yue.b(str, null, yv0.G(wgVar2, 10.0d, 0.0d, yv0.y(), 0.0d, 0, qc5Var, 56 | ((i3 >> 3) & 14), 26), null, 0, false, 0, 0, null, qc5Var, 0, 1018);
                qc5Var = qc5Var;
                qc5Var.q(z);
            }
            qc5Var.q(true);
            qc5Var.q(true);
        } else {
            wgVar2 = wgVar;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new yg(br1Var, wgVar2, i, 5);
        }
    }

    public static final void c(List list, List list2, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1474829662);
        int i2 = (qc5Var.g(list) ? 4 : 2) | i | (qc5Var.g(list2) ? 32 : 16);
        int i3 = 1;
        if (qc5Var.V(i2 & 1, (i2 & 19) != 18)) {
            l5c l5cVarE = x9f.e(qc5Var);
            p24 p24Var = (p24) qc5Var.k(h63.h);
            Modifier modifierA = b7d.a(m8b.d(r08.b, 1.0f), 1.8f);
            boolean zG = ((i2 & 14) == 4) | ((i2 & 112) == 32) | qc5Var.g(l5cVarE) | qc5Var.g(p24Var);
            Object objS = qc5Var.S();
            if (zG || objS == s43.a) {
                dr1 dr1Var = new dr1(l5cVarE, p24Var, list2, list, 1);
                qc5Var.o0(dr1Var);
                objS = dr1Var;
            }
            my0.a(xye.c(modifierA, (Function1) objS), qc5Var, 0);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new er1(i, i3, list, list2);
        }
    }

    public static final long d(double d, List list, double d2, double d3, float f, double d4, int i) {
        double d5;
        double dDoubleValue = d - ((d - 14.0d) * ((((Number) list.get(i)).doubleValue() - d2) / d3));
        if (i == 0) {
            d5 = 3.0d;
        } else {
            d5 = i == list.size() + (-1) ? 303.0d : ((double) i) * d4;
        }
        double d6 = f;
        return (((long) Float.floatToRawIntBits((float) (d5 * d6))) << 32) | (((long) Float.floatToRawIntBits((float) (dDoubleValue * d6))) & 4294967295L);
    }

    public static final void e(List list, List list2, wg wgVar, Composer composer, int i) {
        int i2;
        qc5 qc5Var;
        es0 es0Var = mm5.y1;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-1888768782);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var2.g(list) : qc5Var2.i(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var2.g(list2) : qc5Var2.i(list2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? qc5Var2.g(wgVar) : qc5Var2.i(wgVar) ? 256 : 128;
        }
        if (qc5Var2.V(i2 & 1, (i2 & 147) != 146)) {
            r08 r08Var = r08.b;
            Modifier modifierD = m8b.d(r08Var, 1.0f);
            z1a z1aVarA = y1a.a(new z30(20.0f, true, new oq3(14)), es0Var, qc5Var2, 54);
            int iHashCode = Long.hashCode(qc5Var2.T);
            gx8 gx8VarM = qc5Var2.m();
            Modifier modifierF = gjf.f(qc5Var2, modifierD);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var2.i0();
            if (qc5Var2.S) {
                qc5Var2.l(f63Var);
            } else {
                qc5Var2.r0();
            }
            nr nrVar = l43.f;
            bjf.j(nrVar, qc5Var2, z1aVarA);
            nr nrVar2 = l43.e;
            bjf.j(nrVar2, qc5Var2, gx8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            nr nrVar3 = l43.g;
            bjf.j(nrVar3, qc5Var2, numValueOf);
            e43 e43Var = l43.h;
            bjf.i(qc5Var2, e43Var);
            nr nrVar4 = l43.d;
            bjf.j(nrVar4, qc5Var2, modifierF);
            Modifier modifierL = m8b.l(r08Var, 120.0f);
            boolean z = (i2 & 112) == 32 || ((i2 & 64) != 0 && qc5Var2.i(list2));
            Object objS = qc5Var2.S();
            if (z || objS == s43.a) {
                objS = new t11(list2, 1);
                qc5Var2.o0(objS);
            }
            u2f.a(modifierL, (Function1) objS, qc5Var2, 6);
            bx6 bx6Var = new bx6(1.0f, true);
            int i3 = i2;
            iw2 iw2VarA = hw2.a(new z30(6.0f, true, new oq3(14)), mm5.A1, qc5Var2, 6);
            int iHashCode2 = Long.hashCode(qc5Var2.T);
            gx8 gx8VarM2 = qc5Var2.m();
            Modifier modifierF2 = gjf.f(qc5Var2, bx6Var);
            qc5Var2.i0();
            if (qc5Var2.S) {
                qc5Var2.l(f63Var);
            } else {
                qc5Var2.r0();
            }
            bjf.j(nrVar, qc5Var2, iw2VarA);
            bjf.j(nrVar2, qc5Var2, gx8VarM2);
            ih1.o(iHashCode2, qc5Var2, nrVar3, qc5Var2, e43Var);
            bjf.j(nrVar4, qc5Var2, modifierF2);
            qc5Var2.e0(843568783);
            Iterator it = list.iterator();
            int i4 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    kv2.s();
                    throw null;
                }
                String str = (String) next;
                Modifier modifierD2 = m8b.d(r08Var, 1.0f);
                z1a z1aVarA2 = y1a.a(new z30(8.0f, true, new oq3(14)), es0Var, qc5Var2, 54);
                int iHashCode3 = Long.hashCode(qc5Var2.T);
                gx8 gx8VarM3 = qc5Var2.m();
                Modifier modifierF3 = gjf.f(qc5Var2, modifierD2);
                m43.r.getClass();
                f63 f63Var2 = l43.b;
                qc5Var2.i0();
                if (qc5Var2.S) {
                    qc5Var2.l(f63Var2);
                } else {
                    qc5Var2.r0();
                }
                nr nrVar5 = l43.f;
                bjf.j(nrVar5, qc5Var2, z1aVarA2);
                nr nrVar6 = l43.e;
                bjf.j(nrVar6, qc5Var2, gx8VarM3);
                Integer numValueOf2 = Integer.valueOf(iHashCode3);
                nr nrVar7 = l43.g;
                bjf.j(nrVar7, qc5Var2, numValueOf2);
                e43 e43Var2 = l43.h;
                bjf.i(qc5Var2, e43Var2);
                nr nrVar8 = l43.d;
                bjf.j(nrVar8, qc5Var2, modifierF3);
                Iterator it2 = it;
                bx6 bx6Var2 = new bx6(1.0f, true);
                z1a z1aVarA3 = y1a.a(new z30(6.0f, true, new oq3(14)), es0Var, qc5Var2, 54);
                int iHashCode4 = Long.hashCode(qc5Var2.T);
                gx8 gx8VarM4 = qc5Var2.m();
                Modifier modifierF4 = gjf.f(qc5Var2, bx6Var2);
                qc5Var2.i0();
                if (qc5Var2.S) {
                    qc5Var2.l(f63Var2);
                } else {
                    qc5Var2.r0();
                }
                bjf.j(nrVar5, qc5Var2, z1aVarA3);
                bjf.j(nrVar6, qc5Var2, gx8VarM4);
                ih1.o(iHashCode4, qc5Var2, nrVar7, qc5Var2, e43Var2);
                bjf.j(nrVar8, qc5Var2, modifierF4);
                my0.a(dmd.b(m8b.l(r08Var, 8.0f), j(i4), jn5.b.a()), qc5Var2, 0);
                int i6 = (i3 >> 6) & 14;
                r08 r08Var2 = r08Var;
                qc5 qc5Var3 = qc5Var2;
                yue.b(str, null, yv0.G(wgVar, 13.0d, 0.0d, 0L, 0.0d, 0, qc5Var3, 56 | i6, 30), null, 2, false, 1, 0, null, qc5Var3, 1597440, 938);
                qc5 qc5Var4 = qc5Var3;
                qc5Var4.q(true);
                i1f.a(qc5Var4, m8b.p(r08Var2, 0.0f));
                if (i4 < list2.size()) {
                    qc5Var4.e0(-555775717);
                    yue.b(i(((Number) list2.get(i4)).doubleValue()), null, yv0.G(wgVar, 13.0d, 500.0d, yv0.z(), 0.0d, 0, qc5Var4, 440 | i6, 24), null, 0, false, 0, 0, null, qc5Var4, 0, 1018);
                    qc5Var4 = qc5Var4;
                    qc5Var4.q(false);
                } else {
                    qc5Var4.e0(-555636372);
                    qc5Var4.q(false);
                }
                qc5Var4.q(true);
                r08Var = r08Var2;
                qc5Var2 = qc5Var4;
                it = it2;
                i4 = i5;
            }
            qc5Var = qc5Var2;
            hh3.x(qc5Var, false, true, true);
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new xg(i, 4, list, list2, wgVar, false);
        }
    }

    public static final void f(br1 br1Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1379922299);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(br1Var) : qc5Var.i(br1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        boolean z = true;
        if (qc5Var.V(i2 & 1, (i2 & 3) != 2)) {
            l5c l5cVarE = x9f.e(qc5Var);
            p24 p24Var = (p24) qc5Var.k(h63.h);
            Modifier modifierA = b7d.a(m8b.d(r08.b, 1.0f), 1.0f);
            boolean zG = qc5Var.g(l5cVarE) | qc5Var.g(p24Var);
            int i4 = 8;
            if ((i2 & 14) != 4 && ((i2 & 8) == 0 || !qc5Var.i(br1Var))) {
                z = false;
            }
            boolean z2 = zG | z;
            Object objS = qc5Var.S();
            if (z2 || objS == s43.a) {
                objS = new dz(i4, l5cVarE, p24Var, br1Var);
                qc5Var.o0(objS);
            }
            my0.a(xye.c(modifierA, (Function1) objS), qc5Var, 0);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(br1Var, i, i3);
        }
    }

    public static final t30 g(hr1 hr1Var, String str, int i, double d, boolean z, double d2) {
        double d3 = z ? 9.0d : 10.0d;
        f5c f5cVarC = hr1.c(hr1Var, str, d3, 0L, 12);
        if (z) {
            double d4 = (d2 * 2.0d) - 4.0d;
            String strConcat = str;
            while (hr1Var.d(f5cVarC) > d4 && strConcat.length() > 2) {
                strConcat = sob.C(zob.k(strConcat, "…", false) ? 2 : 1, strConcat).concat("…");
                f5cVarC = hr1.c(hr1Var, strConcat, d3, 0L, 12);
            }
        }
        double d5 = hr1Var.d(f5cVarC) / 2.0d;
        return new t30(f5cVarC, Math.min(Math.max(d, d5 + 1.0d), (306.0d - d5) - 1.0d), 163.0d - ((z && i % 2 == 0) ? 14.0d : 0.0d));
    }

    public static final boolean h(List list, ArrayList arrayList, hr1 hr1Var) {
        int iMin = Math.min(list.size(), arrayList.size());
        if (iMin >= 2) {
            ArrayList arrayList2 = new ArrayList(iMin);
            ArrayList arrayList3 = new ArrayList(iMin);
            for (int i = 0; i < iMin; i++) {
                double d = hr1Var.d(hr1.c(hr1Var, (String) list.get(i), 10.0d, 0L, 12));
                arrayList2.add(Double.valueOf(d));
                double d2 = d / 2.0d;
                arrayList3.add(Double.valueOf(Math.min(Math.max(((Number) arrayList.get(i)).doubleValue(), d2 + 1.0d), (306.0d - d2) - 1.0d)));
            }
            int i2 = iMin - 1;
            int i3 = 0;
            while (i3 < i2) {
                int i4 = i3 + 1;
                double dDoubleValue = ((Number) arrayList3.get(i4)).doubleValue();
                Object obj = arrayList3.get(i3);
                obj.getClass();
                double dDoubleValue2 = dDoubleValue - ((Number) obj).doubleValue();
                double dDoubleValue3 = ((Number) arrayList2.get(i3)).doubleValue();
                Object obj2 = arrayList2.get(i4);
                obj2.getClass();
                if (dDoubleValue2 < ((((Number) obj2).doubleValue() + dDoubleValue3) / 2.0d) + 2.0d) {
                    return true;
                }
                i3 = i4;
            }
        }
        return false;
    }

    public static final String i(double d) {
        return d == Math.rint(d) ? String.valueOf((long) d) : String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
    }

    public static final long j(int i) {
        long jZ = yv0.z();
        List list = a;
        return qv2.c(((Number) list.get(i % list.size())).floatValue(), jZ);
    }
}
