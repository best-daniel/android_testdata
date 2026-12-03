package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a7f {
    public static final void a(boolean z, g9c g9cVar, ma5 ma5Var, Function1 function1, Composer composer, int i) {
        ma5Var.getClass();
        function1.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1425750667);
        int i2 = i | (qc5Var.h(z) ? 4 : 2) | (qc5Var.i(g9cVar) ? 32 : 16) | (qc5Var.i(ma5Var) ? 256 : 128) | (qc5Var.i(function1) ? 2048 : 1024);
        if (qc5Var.V(i2 & 1, (i2 & 1171) != 1170)) {
            y68 y68VarG = j.g(function1, qc5Var);
            boolean z2 = true;
            w4b w4bVarF = a08.f(false, null, qc5Var, 0, 3);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zG = ((i2 & 14) == 4) | qc5Var.g(w4bVarF);
            if ((i2 & 896) != 256) {
                z2 = false;
            }
            boolean z3 = zG | z2;
            Object objS = qc5Var.S();
            if (z3 || objS == s43.a) {
                objS = new vt1(z, w4bVarF, ma5Var, null, 1);
                qc5Var.o0(objS);
            }
            xze.f((bb5) objS, qc5Var, boolValueOf);
            y68 y68Var = azc.a;
            int i3 = i2 << 3;
            nnf.b(w4bVarF, fn8.b, g9cVar, ma5Var, azc.b(tcf.d(4294375158L), tcf.d(4279967010L)), 0L, 0.0f, xse.k(-1723863571, new i02(y68VarG, 0), qc5Var), qc5Var, (i3 & 896) | 12582960 | (i3 & 7168), 96);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new j02(z, g9cVar, ma5Var, function1, i);
        }
    }

    public static final void b(String str, vr6 vr6Var, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1638875425);
        int i2 = (qc5Var.g(str) ? 4 : 2) | i | (qc5Var.g(vr6Var) ? 32 : 16);
        if (qc5Var.V(i2 & 1, (i2 & 19) != 18)) {
            char[] charArray = str.toCharArray();
            charArray.getClass();
            StringBuilder sb = new StringBuilder();
            sb.append((CharSequence) "");
            int i3 = 0;
            for (char c : charArray) {
                i3++;
                if (i3 > 1) {
                    sb.append((CharSequence) " ");
                }
                sb.append(c);
            }
            sb.append((CharSequence) "");
            String string = sb.toString();
            Modifier modifierJ = xbf.j(r08.b, 0.0f, 4.0f, 1);
            boolean zG = qc5Var.g(string);
            Object objS = qc5Var.S();
            if (zG || objS == s43.a) {
                objS = new ie6(string, 4);
                qc5Var.o0(objS);
            }
            Modifier modifierB = sta.b(modifierJ, false, (Function1) objS);
            js7 js7VarC = my0.c(mm5.a, false);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierB);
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
            tz8 tz8Var = tz8.a;
            yue.b(str, null, i6c.a(tz8.e(new du9(), vr6Var.e.d(), 36.0d, null, Double.valueOf(600.0d), 3, Double.valueOf(44.0d), qc5Var, 14183808, 0), 0L, 0L, null, null, null, tz8.a(10.0d, qc5Var), 0, 0L, null, null, 16777087), null, 0, false, 0, 0, null, qc5Var, i2 & 14, 1018);
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new zv3(str, vr6Var, i, 15);
        }
    }

    public static final void c(js6 js6Var, vr6 vr6Var, bb5 bb5Var, Composer composer, int i) {
        int i2;
        r08 r08Var;
        int i3;
        qc5 qc5Var;
        fs0 fs0Var = mm5.e;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-1075012402);
        int i4 = i | (qc5Var2.i(js6Var) ? 4 : 2) | (qc5Var2.g(vr6Var) ? 32 : 16) | (qc5Var2.i(bb5Var) ? 256 : 128);
        if (qc5Var2.V(i4 & 1, (i4 & 147) != 146)) {
            Object objS = qc5Var2.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = j.f("");
                qc5Var2.o0(objS);
            }
            y68 y68Var = (y68) objS;
            Object objS2 = qc5Var2.S();
            if (objS2 == j48Var) {
                objS2 = new d55();
                qc5Var2.o0(objS2);
            }
            d55 d55Var = (d55) objS2;
            Object objS3 = qc5Var2.S();
            if (objS3 == j48Var) {
                objS3 = new lr2(d55Var, null, 1);
                qc5Var2.o0(objS3);
            }
            xze.f((bb5) objS3, qc5Var2, iic.a);
            Object[] objArr = {js6Var.d};
            boolean zI = qc5Var2.i(js6Var);
            Object objS4 = qc5Var2.S();
            if (zI || objS4 == j48Var) {
                objS4 = new ge6(5, js6Var, y68Var);
                qc5Var2.o0(objS4);
            }
            qc5 qc5Var3 = qc5Var2;
            v3f.a(objArr, true, (ma5) objS4, qc5Var3, 48, 0);
            r08 r08Var2 = r08.b;
            Modifier modifierF = m8b.f(m8b.p(r08Var2, 280.0f), 48.0f);
            Object objS5 = qc5Var3.S();
            if (objS5 == j48Var) {
                objS5 = new md6(17);
                qc5Var3.o0(objS5);
            }
            Modifier modifierB = sta.b(modifierF, false, (Function1) objS5);
            js7 js7VarC = my0.c(fs0Var, false);
            int iHashCode = Long.hashCode(qc5Var3.T);
            gx8 gx8VarM = qc5Var3.m();
            Modifier modifierF2 = gjf.f(qc5Var3, modifierB);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var3.i0();
            if (qc5Var3.S) {
                qc5Var3.l(f63Var);
            } else {
                qc5Var3.r0();
            }
            nr nrVar = l43.f;
            bjf.j(nrVar, qc5Var3, js7VarC);
            nr nrVar2 = l43.e;
            bjf.j(nrVar2, qc5Var3, gx8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            nr nrVar3 = l43.g;
            bjf.j(nrVar3, qc5Var3, numValueOf);
            e43 e43Var = l43.h;
            bjf.i(qc5Var3, e43Var);
            nr nrVar4 = l43.d;
            bjf.j(nrVar4, qc5Var3, modifierF2);
            int i5 = i4;
            j48 j48Var2 = j48Var;
            z1a z1aVarA = y1a.a(new z30(8.0f, true, new oq3(14)), mm5.Z, qc5Var3, 6);
            int iHashCode2 = Long.hashCode(qc5Var3.T);
            gx8 gx8VarM2 = qc5Var3.m();
            Modifier modifierF3 = gjf.f(qc5Var3, r08Var2);
            qc5Var3.i0();
            if (qc5Var3.S) {
                qc5Var3.l(f63Var);
            } else {
                qc5Var3.r0();
            }
            bjf.j(nrVar, qc5Var3, z1aVarA);
            bjf.j(nrVar2, qc5Var3, gx8VarM2);
            ih1.o(iHashCode2, qc5Var3, nrVar3, qc5Var3, e43Var);
            bjf.j(nrVar4, qc5Var3, modifierF3);
            qc5Var3.e0(-1302098713);
            int i6 = 0;
            int i7 = 6;
            while (i6 < i7) {
                Modifier modifierB2 = dmd.b(acf.a(m8b.m(r08Var2, 40.0f, 48.0f), q1a.b(16.0f)), vr6Var.i.d(), cjf.a);
                js7 js7VarC2 = my0.c(fs0Var, false);
                int iHashCode3 = Long.hashCode(qc5Var3.T);
                gx8 gx8VarM3 = qc5Var3.m();
                Modifier modifierF4 = gjf.f(qc5Var3, modifierB2);
                m43.r.getClass();
                f63 f63Var2 = l43.b;
                qc5Var3.i0();
                if (qc5Var3.S) {
                    qc5Var3.l(f63Var2);
                } else {
                    qc5Var3.r0();
                }
                bjf.j(l43.f, qc5Var3, js7VarC2);
                bjf.j(l43.e, qc5Var3, gx8VarM3);
                bjf.j(l43.g, qc5Var3, Integer.valueOf(iHashCode3));
                bjf.i(qc5Var3, l43.h);
                bjf.j(l43.d, qc5Var3, modifierF4);
                if (i6 < ((String) y68Var.getValue()).length()) {
                    qc5Var3.e0(1793088970);
                    String strValueOf = String.valueOf(((String) y68Var.getValue()).charAt(i6));
                    tz8 tz8Var = tz8.a;
                    qc5Var = qc5Var3;
                    i2 = i6;
                    r08Var = r08Var2;
                    i3 = i7;
                    yue.b(strValueOf, null, tz8.e(new du9(), vr6Var.e.d(), 20.0d, "medium", null, 0, null, qc5Var, 12610944, 96), null, 0, false, 0, 0, null, qc5Var, 0, 1018);
                    qc5Var.q(false);
                } else {
                    i2 = i6;
                    r08Var = r08Var2;
                    i3 = i7;
                    qc5Var = qc5Var3;
                    qc5Var.e0(1793634818);
                    qc5Var.q(false);
                }
                qc5Var.q(true);
                i6 = i2 + 1;
                qc5Var3 = qc5Var;
                i7 = i3;
                r08Var2 = r08Var;
                fs0Var = fs0Var;
                i5 = i5;
                j48Var2 = j48Var2;
            }
            qc5 qc5Var4 = qc5Var3;
            j48 j48Var3 = j48Var2;
            qc5Var4.q(false);
            qc5Var4.q(true);
            String str = (String) y68Var.getValue();
            Modifier modifierB3 = a2f.b(rg6.a(m8b.c, 0.01f), d55Var);
            boolean z = !js6Var.c;
            dt6 dt6Var = new dt6(0, null, 3, 0, null, 123);
            long j = qv2.i;
            i6c i6cVar = new i6c(j, 0L, null, null, null, 0L, null, 0, 0L, null, null, 0, 16777214);
            rgb rgbVar = new rgb(j);
            boolean z2 = (i5 & 896) == 256;
            Object objS6 = qc5Var4.S();
            if (z2 || objS6 == j48Var3) {
                objS6 = new e86(7, bb5Var, y68Var);
                qc5Var4.o0(objS6);
            }
            vq0.b(str, (Function1) objS6, modifierB3, z, false, i6cVar, dt6Var, null, true, 0, 0, null, null, null, rgbVar, null, qc5Var4, 102432768, 24576, 48784);
            qc5Var2 = qc5Var4;
            qc5Var2.q(true);
        } else {
            qc5Var2.Y();
        }
        sm9 sm9VarU = qc5Var2.u();
        if (sm9VarU != null) {
            sm9VarU.d = new ig(js6Var, vr6Var, bb5Var, i, 14);
        }
    }

    public static final void d(es6 es6Var, boolean z, vr6 vr6Var, bb5 bb5Var, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-306232906);
        int i2 = i | (qc5Var.g(es6Var) ? 4 : 2) | (qc5Var.h(z) ? 32 : 16) | (qc5Var.g(vr6Var) ? 256 : 128) | (qc5Var.i(bb5Var) ? 2048 : 1024);
        if (qc5Var.V(i2 & 1, (i2 & 1171) != 1170)) {
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = new s58();
                qc5Var.o0(objS);
            }
            r58 r58Var = (r58) objS;
            boolean z2 = ((i2 & 7168) == 2048) | ((i2 & 14) == 4);
            Object objS2 = qc5Var.S();
            if (z2 || objS2 == j48Var) {
                objS2 = new ge6(6, es6Var, bb5Var);
                qc5Var.o0(objS2);
            }
            ma5 ma5Var = (ma5) objS2;
            int iOrdinal = es6Var.b.ordinal();
            r08 r08Var = r08.b;
            if (iOrdinal == 0) {
                qc5Var.e0(2062942477);
                Modifier modifierC = n5e.c(dmd.b(acf.a(rg6.a(m8b.f(m8b.d(r08Var, 1.0f), 52.0f), z ? 0.4f : 1.0f), q1a.a), vr6Var.g.d(), cjf.a), r58Var, null, !z, new ex9(0), ma5Var, 8);
                js7 js7VarC = my0.c(mm5.e, false);
                int iHashCode = Long.hashCode(qc5Var.T);
                gx8 gx8VarM = qc5Var.m();
                Modifier modifierF = gjf.f(qc5Var, modifierC);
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
                String str = es6Var.a;
                tz8 tz8Var = tz8.a;
                yue.b(str, null, tz8.e(new du9(), vr6Var.h.d(), 16.0d, "medium", null, 0, null, qc5Var, 12610944, 96), null, 0, false, 1, 0, null, qc5Var, 1572864, 954);
                qc5Var.q(true);
                qc5Var.q(false);
            } else {
                if (iOrdinal != 1) {
                    throw ih1.n(qc5Var, 2062940665, false);
                }
                qc5Var.e0(2062974821);
                Modifier modifierI = xbf.i(n5e.c(rg6.a(r08Var, z ? 0.4f : 1.0f), r58Var, null, !z, new ex9(0), ma5Var, 8), 16.0f, 6.0f);
                js7 js7VarC2 = my0.c(mm5.a, false);
                int iHashCode2 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM2 = qc5Var.m();
                Modifier modifierF2 = gjf.f(qc5Var, modifierI);
                m43.r.getClass();
                f63 f63Var2 = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var2);
                } else {
                    qc5Var.r0();
                }
                bjf.j(l43.f, qc5Var, js7VarC2);
                bjf.j(l43.e, qc5Var, gx8VarM2);
                bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode2));
                bjf.i(qc5Var, l43.h);
                bjf.j(l43.d, qc5Var, modifierF2);
                String str2 = es6Var.a;
                tz8 tz8Var2 = tz8.a;
                du9 du9Var = new du9();
                long jD = vr6Var.e.d();
                yue.b(str2, null, tz8.e(du9Var, qv2.c(qv2.d(jD) * 0.8f, jD), 16.0d, null, Double.valueOf(510.0d), 0, null, qc5Var, 12610944, 96), null, 0, false, 1, 0, null, qc5Var, 1572864, 954);
                qc5Var.q(true);
                qc5Var.q(false);
            }
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new j02(es6Var, z, vr6Var, bb5Var, i, 3);
        }
    }

    public static final void e(final String str, final double d, final Double d2, final double d3, final long j, Composer composer, final int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1262195606);
        int i2 = i | (qc5Var.g(str) ? 4 : 2) | (qc5Var.f(j) ? 16384 : 8192) | 196608;
        if (qc5Var.V(i2 & 1, (74899 & i2) != 74898)) {
            Modifier modifierD = m8b.d(r08.b, 1.0f);
            tz8 tz8Var = tz8.a;
            yue.b(str, modifierD, tz8.e(new du9(), j, d, null, d2, 3, Double.valueOf(d3), qc5Var, ((i2 >> 9) & 112) | 14183808, 0), null, 0, false, 0, 0, null, qc5Var, (i2 & 14) | 48, 1016);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5(str, d, d2, d3, j, i) { // from class: yr6
                public final /* synthetic */ String a;
                public final /* synthetic */ double b;
                public final /* synthetic */ Double c;
                public final /* synthetic */ double d;
                public final /* synthetic */ long e;

                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iH = bc3.h(3505);
                    a7f.e(this.a, this.b, this.c, this.d, this.e, (Composer) obj, iH);
                    return iic.a;
                }
            };
        }
    }

    public static final void f(vr6 vr6Var, fn fnVar, Composer composer, int i) {
        int i2;
        fn fnVar2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1883405092);
        if ((i & 6) == 0) {
            i2 = (qc5Var.g(vr6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var.g(fnVar) : qc5Var.i(fnVar) ? 32 : 16;
        }
        int i3 = 18;
        if (qc5Var.V(i2 & 1, (i2 & 19) != 18)) {
            r08 r08Var = r08.b;
            Modifier modifierB = dmd.b(acf.a(m8b.l(r08Var, 64.0f), q1a.b(22.0f)), vr6Var.c.d(), cjf.a);
            js7 js7VarC = my0.c(mm5.e, false);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierB);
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
            if (fnVar != null) {
                qc5Var.e0(-2069189175);
                fnVar2 = fnVar;
                xse.b(fnVar2, null, m8b.l(r08Var, 29.0f), null, new wu0(vr6Var.d.d(), 5), qc5Var, ((i2 >> 3) & 14) | 432, 184);
                qc5Var.q(false);
            } else {
                fnVar2 = fnVar;
                qc5Var.e0(-2068947964);
                qc5Var.q(false);
            }
            qc5Var.q(true);
        } else {
            fnVar2 = fnVar;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new yg(vr6Var, fnVar2, i, i3);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:106:0x0381  */
    /* JADX WARN: Code duplicated, block: B:113:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:158:0x0503  */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0460, code lost:
    
        if (r2.equals("cancelled") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0468, code lost:
    
        if (r2.equals("taken") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x046c, code lost:
    
        r23 = new defpackage.gs6(r17.a(), r8.a(), r26, null, defpackage.kv2.m(r5));
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x0284. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(defpackage.js6 r34, defpackage.xr6 r35, boolean r36, defpackage.fn r37, defpackage.bb5 r38, androidx.compose.runtime.Composer r39, int r40) {
        /*
            Method dump skipped, instruction units count: 1474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a7f.g(js6, xr6, boolean, fn, bb5, androidx.compose.runtime.Composer, int):void");
    }

    public static final void h(w10 w10Var, Composer composer, int i) {
        int i2;
        w10 w10Var2;
        qc5 qc5Var;
        sm9 sm9VarU;
        xy xyVar;
        boolean z;
        wr6 wr6VarA;
        boolean z2;
        wr6 wr6VarA2;
        w28 w28Var;
        w28 w28Var2;
        w28 w28Var3;
        w28 w28Var4;
        Double d;
        jf3 jf3Var;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(1288028259);
        int i3 = i | (qc5Var2.i(w10Var) ? 4 : 2);
        if (qc5Var2.V(i3 & 1, (i3 & 3) != 2)) {
            apa apaVar = w10Var.u0;
            y68 y68VarB = m0f.b(apaVar.q, qc5Var2, 0);
            y68 y68VarB2 = m0f.b(w10Var.o0.j, qc5Var2, 0);
            boolean zG = qc5Var2.g((cy2) y68VarB2.getValue());
            Object objS = qc5Var2.S();
            j48 j48Var = s43.a;
            if (zG || objS == j48Var) {
                ut2 ut2Var = xr6.k;
                cy2 cy2Var = (cy2) y68VarB2.getValue();
                cy2Var.getClass();
                b bVar = cy2Var.t;
                g9c g9cVar = cy2Var.b;
                y28 y28Var = cy2Var.c;
                Map map = cy2Var.k;
                LinkedHashMap linkedHashMap = g9cVar.a;
                map.getClass();
                c cVar = bVar instanceof c ? (c) bVar : null;
                b bVar2 = cVar != null ? (b) cVar.get("card") : null;
                c cVar2 = bVar2 instanceof c ? (c) bVar2 : null;
                b bVar3 = cVar != null ? (b) cVar.get("icon") : null;
                c cVar3 = bVar3 instanceof c ? (c) bVar3 : null;
                b bVar4 = cVar != null ? (b) cVar.get("colors") : null;
                c cVar4 = bVar4 instanceof c ? (c) bVar4 : null;
                b bVar5 = cVar != null ? (b) cVar.get("motion") : null;
                c cVar5 = bVar5 instanceof c ? (c) bVar5 : null;
                Double dF = a2f.f(cVar2, "width");
                double dDoubleValue = dF != null ? dF.doubleValue() : 300.0d;
                Double dF2 = a2f.f(cVar2, "corner_radius");
                double dDoubleValue2 = dF2 != null ? dF2.doubleValue() : 33.0d;
                String strK = a2f.k(cVar2, "material");
                if (strK == null) {
                    strK = "ultra_thin";
                }
                String strK2 = a2f.k(cVar3, "image");
                String str = strK2 == null ? "encryption-icon-key-large" : strK2;
                String strK3 = a2f.k(cVar2, "background");
                if (strK3 == null) {
                    strK3 = (String) jq7.e("card.background", xr6.n);
                }
                lr8 lr8Var = new lr8("card.background", strK3);
                String strK4 = a2f.k(cVar, "dim");
                if (strK4 == null) {
                    strK4 = (String) jq7.e("dim", xr6.n);
                }
                lr8 lr8Var2 = new lr8("dim", strK4);
                String strK5 = a2f.k(cVar3, "tile");
                lr8 lr8Var3 = new lr8("icon.tile", strK5 == null ? (String) jq7.e("icon.tile", xr6.n) : strK5);
                String strK6 = a2f.k(cVar3, "tint");
                if (strK6 == null) {
                    strK6 = (String) jq7.e("icon.tint", xr6.n);
                }
                lr8 lr8Var4 = new lr8("icon.tint", strK6);
                String strK7 = a2f.k(cVar4, "text_primary");
                if (strK7 == null) {
                    strK7 = (String) jq7.e("colors.text_primary", xr6.n);
                }
                lr8 lr8Var5 = new lr8("colors.text_primary", strK7);
                String strK8 = a2f.k(cVar4, "text_secondary");
                if (strK8 == null) {
                    strK8 = (String) jq7.e("colors.text_secondary", xr6.n);
                }
                lr8 lr8Var6 = new lr8("colors.text_secondary", strK8);
                String strK9 = a2f.k(cVar4, "accent");
                if (strK9 == null) {
                    strK9 = (String) jq7.e("colors.accent", xr6.n);
                }
                lr8 lr8Var7 = new lr8("colors.accent", strK9);
                String strK10 = a2f.k(cVar4, "text_inverse");
                if (strK10 == null) {
                    strK10 = (String) jq7.e("colors.text_inverse", xr6.n);
                }
                lr8 lr8Var8 = new lr8("colors.text_inverse", strK10);
                String strK11 = a2f.k(cVar4, "code_box");
                if (strK11 == null) {
                    strK11 = (String) jq7.e("colors.code_box", xr6.n);
                }
                Map mapG = jq7.g(lr8Var, lr8Var2, lr8Var3, lr8Var4, lr8Var5, lr8Var6, lr8Var7, lr8Var8, new lr8("colors.code_box", strK11));
                r28 r28VarI = a2f.i(y28Var, cVar5, "card");
                r28 r28VarI2 = a2f.i(y28Var, cVar5, "dim");
                c9c c9cVar = (c9c) linkedHashMap.get("surfaceScreen");
                if (c9cVar != null) {
                    z = false;
                    wr6VarA = a2f.a(c9cVar, false);
                } else {
                    z = false;
                    wr6VarA = xr6.s;
                }
                c9c c9cVar2 = (c9c) linkedHashMap.get("surfaceScreen");
                if (c9cVar2 != null) {
                    z2 = true;
                    wr6VarA2 = a2f.a(c9cVar2, true);
                } else {
                    z2 = true;
                    wr6VarA2 = xr6.t;
                }
                vr6 vr6VarG = a2f.g(mapG, g9cVar, z);
                vr6 vr6VarG2 = a2f.g(mapG, g9cVar, z2);
                boolean z3 = vr6VarG != null && a2f.e(vr6VarG, wr6VarA);
                boolean z4 = vr6VarG2 != null && a2f.e(vr6VarG2, wr6VarA2);
                double d2 = xr6.k.a(Double.valueOf(dDoubleValue)) ? dDoubleValue : 300.0d;
                double d3 = xr6.l.a(Double.valueOf(dDoubleValue2)) ? dDoubleValue2 : 33.0d;
                String str2 = xr6.p.contains(strK) ? strK : "ultra_thin";
                String str3 = (map.containsKey(str) || !map.containsKey("encryption-icon-key-large")) ? str : "encryption-icon-key-large";
                if (z3) {
                    vr6VarG.getClass();
                } else {
                    vr6VarG = xr6.q;
                }
                vr6 vr6Var = vr6VarG;
                if (z4) {
                    vr6VarG2.getClass();
                } else {
                    vr6VarG2 = xr6.r;
                }
                vr6 vr6Var2 = vr6VarG2;
                if (r28VarI == null || (w28Var = (w28) r28VarI.b.get("main")) == null) {
                    w28Var = xr6.u;
                }
                w28 w28Var5 = w28Var;
                double dDoubleValue3 = (r28VarI == null || (d = (Double) r28VarI.c.get("from_scale")) == null) ? 0.95d : d.doubleValue();
                if (r28VarI2 == null || (w28Var2 = (w28) r28VarI2.b.get("enter")) == null) {
                    w28Var2 = xr6.v;
                }
                w28 w28Var6 = w28Var2;
                if (r28VarI2 == null || (w28Var3 = (w28) r28VarI2.b.get("exit")) == null) {
                    w28Var3 = xr6.w;
                }
                w28 w28Var7 = w28Var3;
                r28 r28VarI3 = a2f.i(y28Var, cVar5, "crossfade");
                if (r28VarI3 == null || (w28Var4 = (w28) r28VarI3.b.get("main")) == null) {
                    w28Var4 = xr6.x;
                }
                objS = new xr6(d2, d3, str2, str3, vr6Var, vr6Var2, w28Var5, dDoubleValue3, w28Var6, w28Var7, w28Var4);
                qc5Var2.o0(objS);
            }
            xr6 xr6Var = (xr6) objS;
            Object objS2 = qc5Var2.S();
            if (objS2 == j48Var) {
                objS2 = j.f(Boolean.valueOf(((js6) y68VarB.getValue()).b()));
                qc5Var2.o0(objS2);
            }
            y68 y68Var = (y68) objS2;
            Boolean boolValueOf = Boolean.valueOf(((js6) y68VarB.getValue()).b());
            boolean zG2 = qc5Var2.g(y68VarB) | qc5Var2.i(xr6Var);
            Object objS3 = qc5Var2.S();
            if (zG2 || objS3 == j48Var) {
                jf3Var = null;
                ib3 ib3Var = new ib3(xr6Var, y68VarB, y68Var, jf3Var, 24);
                qc5Var2.o0(ib3Var);
                objS3 = ib3Var;
            } else {
                jf3Var = null;
            }
            xze.f((bb5) objS3, qc5Var2, boolValueOf);
            if (((Boolean) y68Var.getValue()).booleanValue()) {
                i2 = i;
                if (hrf.a(jf3Var, qc5Var2, 1)) {
                    w2f.a(qc5Var2, 0);
                    Object objS4 = qc5Var2.S();
                    if (objS4 == j48Var) {
                        objS4 = new md6(18);
                        qc5Var2.o0(objS4);
                    }
                    xze.c(iic.a, (Function1) objS4, qc5Var2);
                    Object objS5 = qc5Var2.S();
                    if (objS5 == j48Var) {
                        objS5 = xze.n(qc5Var2);
                        qc5Var2.o0(objS5);
                    }
                    xh3 xh3Var = (xh3) objS5;
                    boolean zI = qc5Var2.i(apaVar) | qc5Var2.i(xh3Var);
                    Object objS6 = qc5Var2.S();
                    if (zI || objS6 == j48Var) {
                        objS6 = new zv3(16, apaVar, xh3Var);
                        qc5Var2.o0(objS6);
                    }
                    bb5 bb5Var = (bb5) objS6;
                    Object objS7 = qc5Var2.S();
                    if (objS7 == j48Var) {
                        objS7 = new vn6(2);
                        qc5Var2.o0(objS7);
                    }
                    ma5 ma5Var = (ma5) objS7;
                    m44 m44Var = new m44(false, false, false, false, 228);
                    vl1 vl1Var = new vl1(xr6Var, w10Var, bb5Var, y68VarB, y68VarB2, 13);
                    w10Var2 = w10Var;
                    qc5Var = qc5Var2;
                    i48.b(ma5Var, m44Var, xse.k(-252754452, vl1Var, qc5Var2), qc5Var, 438, 0);
                } else {
                    sm9VarU = qc5Var2.u();
                    if (sm9VarU == null) {
                        return;
                    } else {
                        xyVar = new xy(w10Var, i2, 6);
                    }
                }
            } else {
                sm9VarU = qc5Var2.u();
                if (sm9VarU == null) {
                    return;
                } else {
                    xyVar = new xy(w10Var, i, 5);
                }
            }
            sm9VarU.d = xyVar;
        }
        i2 = i;
        w10Var2 = w10Var;
        qc5Var = qc5Var2;
        qc5Var.Y();
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            xyVar = new xy(w10Var2, i2, 7);
            sm9VarU.d = xyVar;
        }
    }

    public static final void i(z80 z80Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-456561635);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var2.g(z80Var) : qc5Var2.i(z80Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (qc5Var2.V(i2 & 1, (i2 & 3) != 2)) {
            Modifier modifier = z80Var.f;
            r28 r28Var = ipb.a;
            qc5Var = qc5Var2;
            Modifier modifierE = modifier.e(ipb.d(z80Var.b, z80Var.c, z80Var.d.c, null, null, null, null, null, null, qc5Var, 0, 1016));
            iw2 iw2VarA = hw2.a(kjd.c, mm5.B1, qc5Var, 48);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierE);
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
            tsf.X.b(z80Var.a.e, null, 384, qc5Var, 2);
            qc5Var.q(true);
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g5b(z80Var, i, 10);
        }
    }

    public static final void j(etc etcVar, s9a s9aVar, j27 j27Var) {
        s9aVar.getClass();
        j27Var.getClass();
        m9a m9aVar = (m9a) etcVar.getCloseable("androidx.lifecycle.savedstate.vm.tag");
        if (m9aVar == null || m9aVar.c) {
            return;
        }
        m9aVar.a(s9aVar, j27Var);
        l(s9aVar, j27Var);
    }

    public static final m9a k(s9a s9aVar, j27 j27Var, String str, Bundle bundle) {
        l9a l9aVar;
        s9aVar.getClass();
        j27Var.getClass();
        Bundle bundleA = s9aVar.a(str);
        if (bundleA != null) {
            bundle = bundleA;
        }
        if (bundle == null) {
            l9aVar = new l9a();
        } else {
            ClassLoader classLoader = l9a.class.getClassLoader();
            classLoader.getClass();
            bundle.setClassLoader(classLoader);
            go7 go7Var = new go7(bundle.size());
            for (String str2 : bundle.keySet()) {
                str2.getClass();
                go7Var.put(str2, bundle.get(str2));
            }
            l9aVar = new l9a(go7Var.b());
        }
        m9a m9aVar = new m9a(str, l9aVar);
        m9aVar.a(s9aVar, j27Var);
        l(s9aVar, j27Var);
        return m9aVar;
    }

    public static void l(s9a s9aVar, j27 j27Var) {
        h27 h27Var = ((c37) j27Var).d;
        if (h27Var == h27.b || h27Var.compareTo(h27.d) >= 0) {
            s9aVar.d();
        } else {
            j27Var.a(new fu3(3, j27Var, s9aVar));
        }
    }

    public static final View m(View view, float f, float f2) {
        if (view.canScrollVertically(1) || view.canScrollVertically(-1)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt.getVisibility() == 0) {
                    float scrollX = (viewGroup.getScrollX() + f) - childAt.getLeft();
                    float scrollY = (viewGroup.getScrollY() + f2) - childAt.getTop();
                    if (scrollX >= 0.0f && scrollY >= 0.0f && scrollX < childAt.getWidth() && scrollY < childAt.getHeight()) {
                        return m(childAt, scrollX, scrollY);
                    }
                }
            }
        }
        return null;
    }
}
