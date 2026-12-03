package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fg3 {
    public static final List a = kv2.n("live_video", "caption");

    public static final void a(final v1b v1bVar, final Map map, final tc6 tc6Var, Composer composer, final int i) {
        int i2;
        sm9 sm9VarU;
        bb5 bb5Var;
        v1bVar.getClass();
        tc6Var.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1958779035);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(v1bVar) : qc5Var.i(v1bVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var.g(map) : qc5Var.i(map) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.i(tc6Var) ? 256 : 128;
        }
        if (qc5Var.V(i2 & 1, (i2 & 147) != 146)) {
            p73 p73Var = v1bVar.d;
            w10 w10Var = v1bVar.a;
            lha lhaVar = w10Var.r0;
            boolean zG = qc5Var.g(p73Var);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (zG || objS == j48Var) {
                objS = k1f.b(new j60(p73Var.e, 5));
                qc5Var.o0(objS);
            }
            u25 u25Var = (u25) objS;
            boolean zG2 = qc5Var.g(p73Var);
            Object objS2 = qc5Var.S();
            if (zG2 || objS2 == j48Var) {
                h73 h73Var = (h73) p73Var.e.a.getValue();
                h73Var.getClass();
                boolean z = h73Var.a == d73.c;
                yj3 yj3Var = h73Var.l.j;
                objS2 = new sr2(z, yj3Var != null ? rg6.d(yj3Var.f, Boolean.TRUE) : false);
                qc5Var.o0(objS2);
            }
            y68 y68VarA = m0f.a(u25Var, (sr2) objS2, qc5Var, 0, 2);
            boolean zG3 = qc5Var.g(lhaVar);
            Object objS3 = qc5Var.S();
            if (zG3 || objS3 == j48Var) {
                objS3 = k1f.b(new p93(lhaVar.d, w10Var.o0.j, new cg3(lhaVar, null, 0), 1));
                qc5Var.o0(objS3);
            }
            u25 u25Var2 = (u25) objS3;
            cy2 cy2VarK = lhaVar.k();
            String strT = lhaVar.t();
            cy2VarK.getClass();
            a14 a14Var = (a14) cy2VarK.d.get(strT);
            y68 y68VarA2 = m0f.a(u25Var2, Boolean.valueOf(a14Var != null ? a14Var.i : false), qc5Var, 0, 2);
            if (((sr2) y68VarA.getValue()).a && ((Boolean) y68VarA2.getValue()).booleanValue()) {
                boolean zG4 = qc5Var.g(tc6Var);
                Object objS4 = qc5Var.S();
                if (zG4 || objS4 == j48Var) {
                    Object obj = tc6Var.c;
                    qc6 qc6Var = obj instanceof qc6 ? (qc6) obj : null;
                    if (qc6Var == null) {
                        qc6Var = new qc6(null, null, null, null, null, null, null, null, null, null, 1023);
                    }
                    objS4 = tc6Var.b(qc6Var.a(new lc6(w10Var.l0, w10Var.a0), "camera_tile"));
                    qc5Var.o0(objS4);
                }
                tc6 tc6Var2 = (tc6) objS4;
                p24 p24Var = (p24) qc5Var.k(h63.h);
                boolean z2 = ((sr2) y68VarA.getValue()).b;
                Modifier modifierA = rg6.a(m8b.c, z2 ? 0.4f : 1.0f);
                boolean zI = qc5Var.i(w10Var) | qc5Var.g(p24Var);
                Object objS5 = qc5Var.S();
                if (zI || objS5 == j48Var) {
                    objS5 = new l83(4, w10Var, p24Var);
                    qc5Var.o0(objS5);
                }
                Modifier modifierF = waf.f(modifierA, (Function1) objS5);
                js7 js7VarC = my0.c(mm5.a, false);
                int iHashCode = Long.hashCode(qc5Var.T);
                gx8 gx8VarM = qc5Var.m();
                Modifier modifierF2 = gjf.f(qc5Var, modifierF);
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
                boolean zH = qc5Var.h(z2);
                Object objS6 = qc5Var.S();
                if (zH || objS6 == j48Var) {
                    objS6 = new it1(z2, 12);
                    qc5Var.o0(objS6);
                }
                sd6.a((Function1) objS6, xse.k(676301169, new ag3(map, tc6Var2), qc5Var), qc5Var, 48);
                qc5Var.q(true);
            } else {
                sm9VarU = qc5Var.u();
                if (sm9VarU == null) {
                    return;
                }
                final int i3 = 0;
                bb5Var = new bb5() { // from class: zf3
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj2, Object obj3) {
                        int i4 = i3;
                        iic iicVar = iic.a;
                        int i5 = i;
                        tc6 tc6Var3 = tc6Var;
                        Map map2 = map;
                        v1b v1bVar2 = v1bVar;
                        Composer composer2 = (Composer) obj2;
                        ((Integer) obj3).getClass();
                        switch (i4) {
                            case 0:
                                fg3.a(v1bVar2, map2, tc6Var3, composer2, bc3.h(i5 | 1));
                                break;
                            default:
                                fg3.a(v1bVar2, map2, tc6Var3, composer2, bc3.h(i5 | 1));
                                break;
                        }
                        return iicVar;
                    }
                };
            }
            sm9VarU.d = bb5Var;
        }
        qc5Var.Y();
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            final int i4 = 1;
            bb5Var = new bb5() { // from class: zf3
                @Override // defpackage.bb5
                public final Object invoke(Object obj2, Object obj3) {
                    int i5 = i4;
                    iic iicVar = iic.a;
                    int i6 = i;
                    tc6 tc6Var3 = tc6Var;
                    Map map2 = map;
                    v1b v1bVar2 = v1bVar;
                    Composer composer2 = (Composer) obj2;
                    ((Integer) obj3).getClass();
                    switch (i5) {
                        case 0:
                            fg3.a(v1bVar2, map2, tc6Var3, composer2, bc3.h(i6 | 1));
                            break;
                        default:
                            fg3.a(v1bVar2, map2, tc6Var3, composer2, bc3.h(i6 | 1));
                            break;
                    }
                    return iicVar;
                }
            };
            sm9VarU.d = bb5Var;
        }
    }

    public static final void b(String str, g9c g9cVar, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1153569882);
        int i2 = i | (qc5Var.g(str) ? 4 : 2) | (qc5Var.i(g9cVar) ? 32 : 16);
        if (qc5Var.V(i2 & 1, (i2 & 19) != 18)) {
            y68 y68Var = azc.a;
            long j = qv2.b;
            long jB = azc.b(j, qv2.e);
            c9c c9cVar = (c9c) g9cVar.a.get("textSecondary");
            long jA = c9cVar != null ? lf5.a(c9cVar, jB) : qv2.c(0.5f, j);
            d9c d9cVar = (d9c) g9cVar.h.get("noticePill");
            Modifier modifierL = xbf.l(m8b.c, 0.0f, 77.0f, 0.0f, 0.0f, 13);
            iw2 iw2VarA = hw2.a(kjd.c, mm5.B1, qc5Var, 48);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierL);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, iw2VarA);
            bjf.j(l43.e, qc5Var, gx8VarM);
            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
            bjf.i(qc5Var, l43.h);
            bjf.j(l43.d, qc5Var, modifierF);
            Modifier modifierZ = r08.b;
            if (d9cVar != null) {
                modifierZ = i08.z(modifierZ, d9cVar, g9cVar, new qn5(30.0d, 30.0d, 30.0d, 30.0d), null, jB, (96 & 32) != 0 ? null : null, true);
            }
            Modifier modifier = modifierZ;
            tz8 tz8Var = tz8.a;
            i6c i6cVarE = tz8.e(new du9(), jA, 14.0d, null, null, 0, null, qc5Var, 12583296, 120);
            Modifier modifierI = xbf.i(modifier, 16.0f, 10.0f);
            Object objS = qc5Var.S();
            if (objS == s43.a) {
                objS = new bg3(0);
                qc5Var.o0(objS);
            }
            c5c.d(str, sta.b(modifierI, false, (Function1) objS), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, i6cVarE, qc5Var, i2 & 14, 0, 131068);
            qc5Var = qc5Var;
            i1f.a(qc5Var, m8b.d(new bx6(1.0f, true), 1.0f));
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new yl1(str, g9cVar, i, 28);
        }
    }
}
