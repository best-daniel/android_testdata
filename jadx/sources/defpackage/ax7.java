package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ax7 {
    public static final rib a = uhd.g(0.9f, 1400.0f, null, 4);
    public static final rib b = uhd.g(1.0f, 3800.0f, null, 4);

    public static final void a(Modifier modifier, List list, g9c g9cVar, boolean z, ma5 ma5Var, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1711976275);
        int i2 = i | (qc5Var.g(modifier) ? 4 : 2) | (qc5Var.g(list) ? 32 : 16) | (qc5Var.i(g9cVar) ? 256 : 128) | (qc5Var.h(z) ? 2048 : 1024) | (qc5Var.i(ma5Var) ? 16384 : 8192);
        if (qc5Var.V(i2 & 1, (i2 & 9363) != 9362)) {
            s61 s61VarH = h(g9cVar, z, qc5Var);
            Modifier modifierH = xbf.h(ojf.i(g(m8b.p(modifier, 170.0f), g9cVar, z, qc5Var), ojf.g(qc5Var)), 8.0f);
            int i3 = 14;
            iw2 iw2VarA = hw2.a(new z30(2.0f, true, new oq3(14)), mm5.A1, qc5Var, 6);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierH);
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
            qc5Var.e0(566123186);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                uv7 uv7Var = (uv7) it.next();
                boolean zG = ((57344 & i2) == 16384) | qc5Var.g(uv7Var);
                Object objS = qc5Var.S();
                if (zG || objS == s43.a) {
                    objS = new ge6(i3, ma5Var, uv7Var);
                    qc5Var.o0(objS);
                }
                d(uv7Var, s61VarH, (ma5) objS, qc5Var, 0);
            }
            qc5Var.q(false);
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new lba(modifier, list, g9cVar, z, ma5Var, i);
        }
    }

    public static final void b(z23 z23Var, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1383518364);
        if (qc5Var.V(i & 1, (i & 3) != 2)) {
            Modifier modifierL = m8b.l(r08.b, 26.0f);
            js7 js7VarC = my0.c(mm5.e, false);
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
            bjf.j(l43.f, qc5Var, js7VarC);
            bjf.j(l43.e, qc5Var, gx8VarM);
            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
            bjf.i(qc5Var, l43.h);
            bjf.j(l43.d, qc5Var, modifierF);
            hh3.u(6, z23Var, qc5Var, true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new kf6(z23Var, i, 8);
        }
    }

    public static final void c(final boolean z, final ma5 ma5Var, final List list, final g9c g9cVar, final Modifier modifier, final boolean z2, final boolean z3, Composer composer, final int i) {
        int i2;
        Object obj;
        boolean z4;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1590464065);
        if ((i & 6) == 0) {
            i2 = (qc5Var.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(ma5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? qc5Var.g(list) : qc5Var.i(list) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var.i(g9cVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var.g(modifier) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= qc5Var.h(z2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= qc5Var.h(z3) ? 1048576 : 524288;
        }
        if (qc5Var.V(i2 & 1, (599187 & i2) != 599186)) {
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                obj = objS;
                o5b o5bVar = new o5b();
                o5bVar.a = bn4.a;
                qc5Var.o0(o5bVar);
                obj = o5bVar;
            }
            obj = objS;
            o5b o5bVar2 = (o5b) obj;
            if (list != null) {
                o5bVar2.getClass();
                o5bVar2.a = list;
            }
            Object objS2 = qc5Var.S();
            if (objS2 == j48Var) {
                objS2 = new c78(Boolean.FALSE);
                qc5Var.o0(objS2);
            }
            c78 c78Var = (c78) objS2;
            c78Var.B0(Boolean.valueOf(z));
            js7 js7VarC = my0.c(mm5.g, false);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            int i3 = i2;
            Modifier modifierF = gjf.f(qc5Var, modifier);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            nr nrVar = l43.f;
            bjf.j(nrVar, qc5Var, js7VarC);
            nr nrVar2 = l43.e;
            bjf.j(nrVar2, qc5Var, gx8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            nr nrVar3 = l43.g;
            bjf.j(nrVar3, qc5Var, numValueOf);
            e43 e43Var = l43.h;
            bjf.i(qc5Var, e43Var);
            nr nrVar4 = l43.d;
            bjf.j(nrVar4, qc5Var, modifierF);
            Modifier modifierF2 = z2 ? m8b.f(m8b.d(r08.b, 1.0f), 1.0f) : m8b.c;
            js7 js7VarC2 = my0.c(mm5.a, false);
            int iHashCode2 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM2 = qc5Var.m();
            Modifier modifierF3 = gjf.f(qc5Var, modifierF2);
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(nrVar, qc5Var, js7VarC2);
            bjf.j(nrVar2, qc5Var, gx8VarM2);
            ih1.o(iHashCode2, qc5Var, nrVar3, qc5Var, e43Var);
            bjf.j(nrVar4, qc5Var, modifierF3);
            if (((Boolean) ((tbb) c78Var.b).getValue()).booleanValue() || ((Boolean) ((tbb) c78Var.c).getValue()).booleanValue()) {
                qc5Var.e0(-1574713413);
                Object objS3 = qc5Var.S();
                if (objS3 == j48Var) {
                    objS3 = j.f(new icc(icc.b));
                    qc5Var.o0(objS3);
                }
                y68 y68Var = (y68) objS3;
                int iZ0 = ((p24) qc5Var.k(h63.h)).z0(48.0f);
                boolean zE = qc5Var.e(iZ0);
                Object objS4 = qc5Var.S();
                if (zE || objS4 == j48Var) {
                    objS4 = new rw7(iZ0, new i02(y68Var, 5));
                    qc5Var.o0(objS4);
                }
                z4 = true;
                bp.a((rw7) objS4, ma5Var, new b69(true, 30), xse.k(-232040122, new vn(c78Var, o5bVar2, g9cVar, z3, ma5Var, y68Var), qc5Var), qc5Var, (i3 & 112) | 3456, 0);
                qc5Var.q(false);
            } else {
                qc5Var.e0(-1572935563);
                qc5Var.q(false);
                z4 = true;
            }
            qc5Var.q(z4);
            qc5Var.q(z4);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: zw7
                @Override // defpackage.bb5
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    ax7.c(z, ma5Var, list, g9cVar, modifier, z2, z3, (Composer) obj2, bc3.h(i | 1));
                    return iic.a;
                }
            };
        }
    }

    public static final void d(final uv7 uv7Var, s61 s61Var, ma5 ma5Var, Composer composer, int i) {
        Modifier modifierB;
        boolean z;
        float f;
        float f2;
        final long j;
        uv7Var.getClass();
        ma5Var.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-409941174);
        int i2 = i | (qc5Var.g(uv7Var) ? 4 : 2) | (qc5Var.g(s61Var) ? 32 : 16) | (qc5Var.i(ma5Var) ? 256 : 128);
        if (qc5Var.V(i2 & 1, (i2 & 147) != 146)) {
            boolean z2 = uv7Var.i;
            long j2 = z2 ? s61Var.b : s61Var.a;
            float f3 = z2 ? 1.0f : 0.7f;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = new s58();
                qc5Var.o0(objS);
            }
            r58 r58Var = (r58) objS;
            r08 r08Var = r08.b;
            Modifier modifierD = m8b.d(r08Var, 1.0f);
            if (uv7Var.h) {
                qc5Var.e0(1183535632);
                boolean z3 = (i2 & 14) == 4;
                Object objS2 = qc5Var.S();
                if (z3 || objS2 == j48Var) {
                    objS2 = new yz5(uv7Var, 29);
                    qc5Var.o0(objS2);
                }
                modifierB = sta.b(r08Var, false, (Function1) objS2);
                qc5Var.q(false);
            } else {
                qc5Var.e0(1183537010);
                qc5Var.q(false);
                modifierB = r08Var;
            }
            long j3 = j2;
            Modifier modifierH = m8b.h(xbf.i(n5e.c(modifierD.e(modifierB), r58Var, bx9.a(0.0f, 3, j2, false), false, null, ma5Var, 28), 2.0f, 4.0f), 26.0f, 0.0f, 2);
            z1a z1aVarA = y1a.a(new z30(4.0f, true, new oq3(14)), mm5.y1, qc5Var, 54);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierH);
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
            Modifier modifierL = m8b.l(r08Var, (float) uv7Var.d);
            Float f4 = uv7Var.e;
            final Modifier modifierA = rg6.a(modifierL, f4 != null ? f4.floatValue() : f3);
            if (uv7Var.c.length() > 0) {
                qc5Var.e0(2122219663);
                final int i3 = 0;
                z = true;
                f = f3;
                j = j3;
                f2 = 1.0f;
                b(xse.k(-672677402, new bb5() { // from class: ww7
                    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        qv2 qv2Var;
                        int i4 = i3;
                        iic iicVar = iic.a;
                        uv7 uv7Var2 = uv7Var;
                        switch (i4) {
                            case 0:
                                Composer composer2 = (Composer) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                qc5 qc5Var2 = (qc5) composer2;
                                if (!qc5Var2.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    qc5Var2.Y();
                                } else {
                                    w50.a.c(uv7Var2.c, modifierA, j, qc5Var2, 24576);
                                }
                                break;
                            default:
                                Composer composer3 = (Composer) obj;
                                int iIntValue2 = ((Integer) obj2).intValue();
                                qc5 qc5Var3 = (qc5) composer3;
                                if (!qc5Var3.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    qc5Var3.Y();
                                } else {
                                    w50 w50Var = w50.a;
                                    String str = uv7Var2.b;
                                    if (!uv7Var2.f) {
                                        m50 m50VarE = w50.e(str);
                                        qv2Var = rg6.d(m50VarE != null ? m50VarE.d : null, "template") ? new qv2(j) : null;
                                    }
                                    w50Var.a(str, modifierA, qv2Var, null, null, qc5Var3, 196608, 24);
                                }
                                break;
                        }
                        return iicVar;
                    }
                }, qc5Var), qc5Var, 6);
                qc5Var.q(false);
            } else {
                z = true;
                f = f3;
                f2 = 1.0f;
                if (uv7Var.b.length() > 0) {
                    qc5Var.e0(2122224175);
                    final int i4 = 1;
                    j = j3;
                    b(xse.k(553693725, new bb5() { // from class: ww7
                        /* JADX WARN: Code duplicated, block: B:19:0x0048  */
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            qv2 qv2Var;
                            int i5 = i4;
                            iic iicVar = iic.a;
                            uv7 uv7Var2 = uv7Var;
                            switch (i5) {
                                case 0:
                                    Composer composer2 = (Composer) obj;
                                    int iIntValue = ((Integer) obj2).intValue();
                                    qc5 qc5Var2 = (qc5) composer2;
                                    if (!qc5Var2.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                                        qc5Var2.Y();
                                    } else {
                                        w50.a.c(uv7Var2.c, modifierA, j, qc5Var2, 24576);
                                    }
                                    break;
                                default:
                                    Composer composer3 = (Composer) obj;
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    qc5 qc5Var3 = (qc5) composer3;
                                    if (!qc5Var3.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        qc5Var3.Y();
                                    } else {
                                        w50 w50Var = w50.a;
                                        String str = uv7Var2.b;
                                        if (!uv7Var2.f) {
                                            m50 m50VarE = w50.e(str);
                                            qv2Var = rg6.d(m50VarE != null ? m50VarE.d : null, "template") ? new qv2(j) : null;
                                        }
                                        w50Var.a(str, modifierA, qv2Var, null, null, qc5Var3, 196608, 24);
                                    }
                                    break;
                            }
                            return iicVar;
                        }
                    }, qc5Var), qc5Var, 6);
                    qc5Var.q(false);
                } else {
                    j = j3;
                    qc5Var.e0(1364735324);
                    qc5Var.q(false);
                }
            }
            final float f5 = f;
            yue.b(uv7Var.a, new bx6(f2, z), i6c.a((i6c) s61Var.c, qv2.c(qv2.d(j) * f, j), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), null, 0, false, 0, 0, null, qc5Var, 0, 1016);
            qc5Var = qc5Var;
            if (uv7Var.g) {
                qc5Var.e0(1364900368);
                b(xse.k(669575011, new bb5() { // from class: xw7
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        qc5 qc5Var2 = (qc5) composer2;
                        if (qc5Var2.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                            w50.a.a("android-icon-check", rg6.a(m8b.l(r08.b, 17.0f), f5), new qv2(j), null, null, qc5Var2, 196614, 24);
                        } else {
                            qc5Var2.Y();
                        }
                        return iic.a;
                    }
                }, qc5Var), qc5Var, 6);
                qc5Var.q(false);
            } else {
                qc5Var.e0(1365034908);
                qc5Var.q(false);
            }
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new ig(uv7Var, s61Var, ma5Var, i, 16);
        }
    }

    public static final void e(final boolean z, final ma5 ma5Var, final ArrayList arrayList, final nr4 nr4Var, final g9c g9cVar, final Modifier modifier, final boolean z2, boolean z3, final Function1 function1, Composer composer, final int i, final int i2) {
        boolean z4;
        int i3;
        int i4;
        ArrayList arrayList2;
        String strD;
        String strD2;
        Object obj;
        ma5Var.getClass();
        modifier.getClass();
        function1.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(259635683);
        int i5 = i | (qc5Var.h(z) ? 4 : 2) | (qc5Var.g(arrayList) ? 256 : 128) | (qc5Var.i(nr4Var) ? 2048 : 1024) | (qc5Var.i(g9cVar) ? 16384 : 8192) | (qc5Var.g(modifier) ? 131072 : 65536);
        int i6 = i2 & 128;
        if (i6 != 0) {
            i3 = i5 | 12582912;
            z4 = z3;
        } else {
            z4 = z3;
            i3 = i5 | (qc5Var.h(z4) ? 8388608 : 4194304);
        }
        int i7 = i3 | (qc5Var.i(function1) ? 67108864 : 33554432);
        if (qc5Var.V(i7 & 1, (38347923 & i7) != 38347922)) {
            if (i6 != 0) {
                z4 = false;
            }
            y68 y68VarG = j.g(function1, qc5Var);
            boolean z5 = (i7 & 14) == 4;
            Object objS = qc5Var.S();
            if (z5 || objS == s43.a) {
                if (z) {
                    ArrayList arrayListI = i(arrayList, nr4Var);
                    ArrayList arrayList3 = new ArrayList(kv2.d(arrayListI, 10));
                    int size = arrayListI.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj2 = arrayListI.get(i8);
                        i8++;
                        ez2 ez2Var = (ez2) obj2;
                        int i9 = i7;
                        ge6 ge6Var = new ge6(13, ez2Var, y68VarG);
                        String strD3 = bv4.d(bv4.b(ez2Var.a, nr4Var));
                        az2 az2Var = ez2Var.b;
                        String str = (az2Var == null || (strD2 = bv4.d(bv4.b(az2Var, nr4Var))) == null) ? "" : strD2;
                        az2 az2Var2 = ez2Var.c;
                        String str2 = (az2Var2 == null || (strD = bv4.d(bv4.b(az2Var2, nr4Var))) == null) ? "" : strD;
                        az2 az2Var3 = ez2Var.d;
                        arrayList3.add(new uv7(strD3, str, str2, 0.0d, az2Var3 != null ? bv4.e(bv4.b(az2Var3, nr4Var)) : false, az2Var3 != null, ez2Var.e, ge6Var, 56));
                        i7 = i9;
                    }
                    i4 = i7;
                    arrayList2 = arrayList3;
                } else {
                    i4 = i7;
                    arrayList2 = null;
                }
                qc5Var.o0(arrayList2);
                obj = arrayList2;
            } else {
                i4 = i7;
                obj = objS;
            }
            int i10 = i4 >> 3;
            c(z, ma5Var, (List) obj, g9cVar, modifier, z2, z4, qc5Var, (i4 & 126) | (i10 & 7168) | (57344 & i10) | 196608 | (i10 & 3670016));
        } else {
            qc5Var.Y();
        }
        final boolean z6 = z4;
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5(z, ma5Var, arrayList, nr4Var, g9cVar, modifier, z2, z6, function1, i, i2) { // from class: yw7
                public final /* synthetic */ boolean X;
                public final /* synthetic */ Function1 Y;
                public final /* synthetic */ int Z;
                public final /* synthetic */ boolean a;
                public final /* synthetic */ ma5 b;
                public final /* synthetic */ ArrayList c;
                public final /* synthetic */ nr4 d;
                public final /* synthetic */ g9c e;
                public final /* synthetic */ Modifier f;
                public final /* synthetic */ boolean g;

                {
                    this.Z = i2;
                }

                @Override // defpackage.bb5
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iH = bc3.h(1572913);
                    ax7.e(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.X, this.Y, (Composer) obj3, iH, this.Z);
                    return iic.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00db  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    public static final void f(final boolean z, final ma5 ma5Var, final List list, final g9c g9cVar, final Modifier modifier, boolean z2, Composer composer, final int i, final int i2) {
        int i3;
        ma5 ma5Var2;
        g9c g9cVar2;
        boolean z3;
        boolean z4;
        final boolean z5;
        sm9 sm9VarU;
        boolean z6;
        Object objS;
        ma5Var.getClass();
        list.getClass();
        modifier.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-532948350);
        if ((i & 6) == 0) {
            i3 = (qc5Var.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            ma5Var2 = ma5Var;
            i3 |= qc5Var.i(ma5Var2) ? 32 : 16;
        } else {
            ma5Var2 = ma5Var;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? qc5Var.g(list) : qc5Var.i(list) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            g9cVar2 = g9cVar;
            i3 |= qc5Var.i(g9cVar2) ? 2048 : 1024;
        } else {
            g9cVar2 = g9cVar;
        }
        if ((i & 24576) == 0) {
            i3 |= qc5Var.g(modifier) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= qc5Var.h(false) ? 131072 : 65536;
        }
        int i4 = i2 & 64;
        if (i4 == 0) {
            if ((1572864 & i) == 0) {
                z3 = z2;
                i3 |= qc5Var.h(z3) ? 1048576 : 524288;
            }
            if ((599187 & i3) != 599186) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (qc5Var.V(i3 & 1, z4)) {
                if (i4 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                z6 = (i3 & 14) == 4;
                objS = qc5Var.S();
                if (z6 || objS == s43.a) {
                    if (z) {
                        objS = list;
                    } else {
                        objS = null;
                    }
                    qc5Var.o0(objS);
                }
                c(z, ma5Var2, (List) objS, g9cVar2, modifier, false, z5, qc5Var, 4193406 & i3);
            } else {
                qc5Var.Y();
                z5 = z3;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new bb5() { // from class: vw7
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ax7.f(z, ma5Var, list, g9cVar, modifier, z5, (Composer) obj, bc3.h(i | 1), i2);
                        return iic.a;
                    }
                };
            }
        }
        i3 |= 1572864;
        z3 = z2;
        if ((599187 & i3) != 599186) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (qc5Var.V(i3 & 1, z4)) {
            if (i4 != 0) {
                z5 = false;
            } else {
                z5 = z3;
            }
            if ((i3 & 14) == 4) {
            }
            objS = qc5Var.S();
            if (z6) {
                if (z) {
                    objS = list;
                } else {
                    objS = null;
                }
                qc5Var.o0(objS);
            } else {
                if (z) {
                    objS = list;
                } else {
                    objS = null;
                }
                qc5Var.o0(objS);
            }
            c(z, ma5Var2, (List) objS, g9cVar2, modifier, false, z5, qc5Var, 4193406 & i3);
        } else {
            qc5Var.Y();
            z5 = z3;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: vw7
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ax7.f(z, ma5Var, list, g9cVar, modifier, z5, (Composer) obj, bc3.h(i | 1), i2);
                    return iic.a;
                }
            };
        }
    }

    public static final Modifier g(Modifier modifier, g9c g9cVar, boolean z, Composer composer) {
        Modifier modifierC;
        modifier.getClass();
        long j = ((qv2) ((qc5) composer).k(lf5.a)).a;
        LinkedHashMap linkedHashMap = g9cVar.a;
        c9c c9cVar = (c9c) linkedHashMap.get("textPrimary");
        long jA = c9cVar != null ? lf5.a(c9cVar, j) : qv2.b;
        if (!z) {
            c9c c9cVar2 = (c9c) linkedHashMap.get("surfaceCard");
            jA = c9cVar2 != null ? lf5.a(c9cVar2, j) : qv2.e;
        }
        long j2 = jA;
        qn5 qn5Var = new qn5(16.0d, 16.0d, 16.0d, 16.0d);
        List list = (List) g9cVar.g.get("shadowMenu");
        if (list == null || list.isEmpty()) {
            modifierC = modifier;
        } else {
            modifierC = xye.c(modifier, new w2b(false, jv2.n0(list, 4), qn5Var, j, 1.0f));
        }
        return acf.a(dmd.b(modifierC, j2, qn5Var.a()), qn5Var.a());
    }

    public static final s61 h(g9c g9cVar, boolean z, Composer composer) {
        qc5 qc5Var = (qc5) composer;
        long j = ((qv2) qc5Var.k(lf5.a)).a;
        LinkedHashMap linkedHashMap = g9cVar.a;
        c9c c9cVar = (c9c) linkedHashMap.get("textPrimary");
        long jA = c9cVar != null ? lf5.a(c9cVar, j) : qv2.b;
        c9c c9cVar2 = (c9c) linkedHashMap.get("textInverse");
        long jA2 = z ? c9cVar2 != null ? lf5.a(c9cVar2, j) : qv2.e : jA;
        c9c c9cVar3 = (c9c) linkedHashMap.get("accentDanger");
        long jA3 = c9cVar3 != null ? lf5.a(c9cVar3, j) : jA2;
        tz8 tz8Var = tz8.a;
        long j2 = jA2;
        new s61(j2, jA3, tz8.e(new du9(), j2, 15.0d, null, null, 0, null, qc5Var, 12583296, 120));
        return r14;
    }

    public static final ArrayList i(ArrayList arrayList, nr4 nr4Var) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            az2 az2Var = ((ez2) obj).f;
            if (az2Var != null ? bv4.e(bv4.b(az2Var, nr4Var)) : true) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
