package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hyb {
    public static final gq8 a = new gq8(10.0f, 10.0f, 10.0f, 9.0f);
    public static final float b = 64.0f;
    public static final float c = 32.0f;
    public static final Map d = jq7.g(new lr8("chat", new ja4(27.0f)), new lr8("explore", new ja4(24.0f)), new lr8("contacts", new ja4(24.0f)), new lr8("archive", new ja4(26.0f)), new lr8("profile", new ja4(22.0f)));
    public static final float e = 24.0f;
    public static final float f = 59.0f;
    public static final Set g = x40.O(new sq6[]{new sq6(sq6.s), new sq6(sq6.F), new sq6(sq6.r), new sq6(sq6.i)});
    public static final long h = (((long) Float.floatToRawIntBits(-5.0f)) << 32) | (((long) Float.floatToRawIntBits(5.0f)) & 4294967295L);
    public static final float i = 5.0f;
    public static final float j = 2.0f;
    public static final float k = 24.0f;
    public static final float l = 8.0f;

    public static final void a(final int i2, final long j2, final long j3, final Modifier modifier, Composer composer, final int i3) {
        int i4;
        qc5 qc5Var;
        modifier.getClass();
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(2126947498);
        if ((i3 & 6) == 0) {
            i4 = (qc5Var2.e(i2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= qc5Var2.f(j2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= qc5Var2.f(j3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= qc5Var2.g(modifier) ? 2048 : 1024;
        }
        if (qc5Var2.V(i4 & 1, (i4 & 1171) != 1170)) {
            tz8 tz8Var = tz8.a;
            i6c i6cVarE = tz8.e(new du9(), j3, 12.0d, null, null, 3, null, qc5Var2, ((i4 >> 3) & 112) | 12583296, 88);
            Modifier modifierB = dmd.b(acf.a(modifier, q1a.a), j2, cjf.a);
            float f2 = j;
            float f3 = i;
            Modifier modifierI = xbf.i(modifierB, f3, f2);
            fs0 fs0Var = mm5.e;
            js7 js7VarC = my0.c(fs0Var, false);
            int iHashCode = Long.hashCode(qc5Var2.T);
            gx8 gx8VarM = qc5Var2.m();
            Modifier modifierF = gjf.f(qc5Var2, modifierI);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var2.i0();
            if (qc5Var2.S) {
                qc5Var2.l(f63Var);
            } else {
                qc5Var2.r0();
            }
            nr nrVar = l43.f;
            bjf.j(nrVar, qc5Var2, js7VarC);
            nr nrVar2 = l43.e;
            bjf.j(nrVar2, qc5Var2, gx8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            nr nrVar3 = l43.g;
            bjf.j(nrVar3, qc5Var2, numValueOf);
            e43 e43Var = l43.h;
            bjf.i(qc5Var2, e43Var);
            nr nrVar4 = l43.d;
            bjf.j(nrVar4, qc5Var2, modifierF);
            Modifier modifierF2 = m8b.f(m8b.b(r08.b, 14.4f - (f3 * 2.0f), 0.0f, 2), 14.4f);
            js7 js7VarC2 = my0.c(fs0Var, false);
            int iHashCode2 = Long.hashCode(qc5Var2.T);
            gx8 gx8VarM2 = qc5Var2.m();
            Modifier modifierF3 = gjf.f(qc5Var2, modifierF2);
            qc5Var2.i0();
            if (qc5Var2.S) {
                qc5Var2.l(f63Var);
            } else {
                qc5Var2.r0();
            }
            bjf.j(nrVar, qc5Var2, js7VarC2);
            bjf.j(nrVar2, qc5Var2, gx8VarM2);
            ih1.o(iHashCode2, qc5Var2, nrVar3, qc5Var2, e43Var);
            bjf.j(nrVar4, qc5Var2, modifierF3);
            yue.b(String.valueOf(i2), null, i6cVarE, null, 0, false, 1, 0, null, qc5Var2, 1572864, 954);
            qc5Var = qc5Var2;
            qc5Var.q(true);
            qc5Var.q(true);
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: fyb
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    hyb.a(i2, j2, j3, modifier, (Composer) obj, bc3.h(i3 | 1));
                    return iic.a;
                }
            };
        }
    }

    public static final void b(final c5b c5bVar, final boolean z, final int i2, final boolean z2, final g9c g9cVar, final long j2, final ma5 ma5Var, Composer composer, final int i3) {
        int i4;
        long j3;
        LinkedHashMap linkedHashMap;
        boolean z3;
        boolean z4;
        String str;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1471857560);
        if ((i3 & 6) == 0) {
            i4 = ((i3 & 8) == 0 ? qc5Var.g(c5bVar) : qc5Var.i(c5bVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= qc5Var.h(z) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= qc5Var.e(i2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= qc5Var.h(z2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= qc5Var.i(g9cVar) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= qc5Var.f(j2) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= qc5Var.i(ma5Var) ? 1048576 : 524288;
        }
        if (qc5Var.V(i4 & 1, (599187 & i4) != 599186)) {
            LinkedHashMap linkedHashMap2 = g9cVar.a;
            c9c c9cVar = (c9c) linkedHashMap2.get("textPrimary");
            long jA = c9cVar != null ? lf5.a(c9cVar, j2) : j2;
            ja4 ja4Var = (ja4) d.get(c5bVar.b);
            float f2 = ja4Var != null ? ja4Var.a : e;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = new s58();
                qc5Var.o0(objS);
            }
            r58 r58Var = (r58) objS;
            r08 r08Var = r08.b;
            Modifier modifierF = m8b.f(r08Var, 54.0f);
            int i5 = i4;
            boolean z5 = ((i4 & 112) == 32) | ((i5 & 14) == 4 || ((i5 & 8) != 0 && qc5Var.i(c5bVar)));
            int i6 = i5 & 3670016;
            boolean z6 = z5 | (i6 == 1048576);
            Object objS2 = qc5Var.S();
            if (z6 || objS2 == j48Var) {
                objS2 = new l11(z, c5bVar, ma5Var, 8);
                qc5Var.o0(objS2);
            }
            Modifier modifierB = sta.b(modifierF, true, (Function1) objS2);
            boolean z7 = i6 == 1048576;
            Object objS3 = qc5Var.S();
            if (z7 || objS3 == j48Var) {
                objS3 = new h6(ma5Var, 6);
                qc5Var.o0(objS3);
            }
            Modifier modifierD = d2f.d(p6f.e(modifierB, (Function1) objS3), true, r58Var);
            fs0 fs0Var = mm5.e;
            js7 js7VarC = my0.c(fs0Var, false);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF2 = gjf.f(qc5Var, modifierD);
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
            bjf.j(nrVar4, qc5Var, modifierF2);
            Modifier modifierG = xbf.g(m8b.i(r08Var, 94.0f, 54.0f), a);
            js7 js7VarC2 = my0.c(fs0Var, false);
            int iHashCode2 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM2 = qc5Var.m();
            Modifier modifierF3 = gjf.f(qc5Var, modifierG);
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
            long j4 = jA;
            my0.a(k76.a(acf.a(m8b.m(r08Var, b, c), q1a.a(50)), r58Var, bx9.a(0.0f, 3, j4, false)), qc5Var, 0);
            b5b b5bVar = c5bVar.d;
            qv2 qv2Var = null;
            if (b5bVar instanceof z4b) {
                qc5Var.e0(-1897429167);
                z4b z4bVar = (z4b) b5bVar;
                w50.a.a((!z || (str = z4bVar.b) == null) ? z4bVar.a : str, m8b.l(r08Var, f2), z ? null : new qv2(qv2.c(qv2.d(j4) * 0.3f, j4)), null, null, qc5Var, 196608, 24);
                qc5Var.q(false);
                j3 = j2;
                z3 = false;
                linkedHashMap = linkedHashMap2;
            } else {
                if (!(b5bVar instanceof a5b)) {
                    throw ih1.n(qc5Var, -1897432123, false);
                }
                qc5Var.e0(-1897418900);
                String str2 = ((a5b) b5bVar).a;
                if (z2) {
                    linkedHashMap = linkedHashMap2;
                    c9c c9cVar2 = (c9c) linkedHashMap.get("accentBlue");
                    j3 = j2;
                    qv2Var = new qv2(c9cVar2 != null ? lf5.a(c9cVar2, j3) : j4);
                } else {
                    j3 = j2;
                    linkedHashMap = linkedHashMap2;
                }
                z3 = false;
                d(str2, qv2Var, qc5Var, 0);
                qc5Var.q(false);
            }
            if (i2 > 0) {
                qc5Var.e0(1309798263);
                c9c c9cVar3 = (c9c) linkedHashMap.get("textInverse");
                long jA2 = c9cVar3 != null ? lf5.a(c9cVar3, j3) : qv2.e;
                Modifier modifierA = xy0.a.a(r08Var, fs0Var);
                float f3 = f2 / 2.0f;
                long j5 = h;
                z4 = true;
                a(i2, j4, jA2, umf.b(naf.h(modifierA, Float.intBitsToFloat((int) (j5 >> 32)) + f3, Float.intBitsToFloat((int) (j5 & 4294967295L)) + (-f3)), 1.0f), qc5Var, (i5 >> 6) & 14);
                qc5Var.q(z3);
            } else {
                z4 = true;
                qc5Var.e0(1310289334);
                qc5Var.q(z3);
            }
            qc5Var.q(z4);
            qc5Var.q(z4);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: gyb
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    hyb.b(c5bVar, z, i2, z2, g9cVar, j2, ma5Var, (Composer) obj, bc3.h(i3 | 1));
                    return iic.a;
                }
            };
        }
    }

    public static final void c(ArrayList arrayList, String str, LinkedHashMap linkedHashMap, g9c g9cVar, Function1 function1, Modifier modifier, Composer composer, int i2) {
        Function1 function2 = function1;
        function2.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-234461105);
        int i3 = i2 | (qc5Var.g(arrayList) ? 4 : 2) | (qc5Var.g(str) ? 32 : 16) | (qc5Var.g(linkedHashMap) ? 256 : 128) | (qc5Var.i(g9cVar) ? 2048 : 1024) | (qc5Var.i(function2) ? 16384 : 8192) | (qc5Var.g(modifier) ? 131072 : 65536);
        if (qc5Var.V(i3 & 1, (i3 & 74899) != 74898)) {
            y68 y68Var = azc.a;
            long j2 = qv2.b;
            long jA = qv2.e;
            long jB = azc.b(j2, jA);
            y68 y68VarG = j.g(arrayList, qc5Var);
            y68 y68VarG2 = j.g(function2, qc5Var);
            WeakHashMap weakHashMap = s0d.x;
            rr rrVar = xlf.c(qc5Var).e;
            p24 p24Var = (p24) qc5Var.k(h63.h);
            float fS = p24Var.S(rrVar.c(p24Var));
            Modifier modifierD = m8b.d(modifier, 1.0f);
            d9c d9cVar = (d9c) g9cVar.h.get("surfaceSystem");
            if (d9cVar != null) {
                jA = lf5.a(d9cVar.a, jB);
            }
            Modifier modifierB = dmd.b(modifierD, jA, cjf.a);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = lx1.k;
                qc5Var.o0(objS);
            }
            iic iicVar = iic.a;
            Modifier modifierL = xbf.l(wtb.a(modifierB, iicVar, (PointerInputEventHandler) objS), 0.0f, 0.0f, 0.0f, fS, 7);
            boolean zG = qc5Var.g(y68VarG) | qc5Var.g(y68VarG2);
            Object objS2 = qc5Var.S();
            if (zG || objS2 == j48Var) {
                objS2 = new ry1(y68VarG, y68VarG2);
                qc5Var.o0(objS2);
            }
            Modifier modifierF = m8b.f(wtb.a(modifierL, iicVar, (PointerInputEventHandler) objS2), f);
            js7 js7VarC = my0.c(mm5.b, false);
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
            bjf.j(nrVar4, qc5Var, modifierF2);
            Modifier modifierB2 = sta.b(xbf.l(r08.b, 0.0f, 5.0f, 0.0f, 0.0f, 13), false, new foa(5));
            Object objS3 = qc5Var.S();
            if (objS3 == j48Var) {
                objS3 = im.n;
                qc5Var.o0(objS3);
            }
            js7 js7Var = (js7) objS3;
            int iHashCode2 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM2 = qc5Var.m();
            Modifier modifierF3 = gjf.f(qc5Var, modifierB2);
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(nrVar, qc5Var, js7Var);
            bjf.j(nrVar2, qc5Var, gx8VarM2);
            ih1.o(iHashCode2, qc5Var, nrVar3, qc5Var, e43Var);
            bjf.j(nrVar4, qc5Var, modifierF3);
            qc5Var.e0(941975856);
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                c5b c5bVar = (c5b) arrayList.get(i4);
                String str2 = c5bVar.a;
                qc5Var.c0(1540200573, str2);
                boolean zEquals = str2.equals(str);
                Integer num = (Integer) linkedHashMap.get(str2);
                int iIntValue = num != null ? num.intValue() : 0;
                boolean z = c5bVar.g && !str2.equals(str);
                boolean zI = ((i3 & 57344) == 16384) | qc5Var.i(c5bVar);
                Object objS4 = qc5Var.S();
                if (zI || objS4 == j48Var) {
                    objS4 = new ib8(function2, c5bVar, 1);
                    qc5Var.o0(objS4);
                }
                b(c5bVar, zEquals, iIntValue, z, g9cVar, jB, (ma5) objS4, qc5Var, 8 | (57344 & (i3 << 3)));
                qc5Var.q(false);
                function2 = function1;
                i4 = i5;
            }
            hh3.x(qc5Var, false, true, true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new v60(arrayList, str, linkedHashMap, g9cVar, function1, modifier, i2, 11);
        }
    }

    public static final void d(String str, qv2 qv2Var, Composer composer, int i2) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1497167611);
        int i3 = (qc5Var.g(str) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= qc5Var.g(qv2Var) ? 32 : 16;
        }
        if (qc5Var.V(i3 & 1, (i3 & 19) != 18)) {
            float f2 = k;
            r08 r08Var = r08.b;
            Modifier modifierL = m8b.l(r08Var, f2);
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
            tz8 tz8Var = tz8.a;
            qc5Var = qc5Var;
            yue.b(str, null, tz8.e(new du9(), qv2.b, 20.0d, null, null, 3, null, qc5Var, 12583344, 88), null, 0, false, 1, 0, null, qc5Var, (i3 & 14) | 1572864, 954);
            if (qv2Var != null) {
                qc5Var.e0(-970118846);
                my0.a(dmd.b(acf.a(m8b.l(xy0.a.a(r08Var, mm5.c), l), q1a.a), qv2Var.a, cjf.a), qc5Var, 0);
                qc5Var.q(false);
            } else {
                qc5Var.e0(-969893011);
                qc5Var.q(false);
            }
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new sd9(str, qv2Var, i2, 9);
        }
    }

    public static final float e(p24 p24Var, int i2, float f2, int i3) {
        float f3 = f(p24Var, f2, i3);
        return (f3 * i2) + (p24Var.k0(94.0f) / 2.0f) + ((f2 - (((i3 - 1) * f3) + p24Var.k0(94.0f))) / 2.0f);
    }

    public static final float f(p24 p24Var, float f2, int i2) {
        float fK0 = p24Var.k0(81.0f);
        if (i2 < 2) {
            return fK0;
        }
        return Math.min(fK0, ((f2 - (2.0f * (i2 >= 5 ? p24Var.k0(14.4f) : 0.0f))) - p24Var.k0(94.0f)) / (i2 - 1));
    }
}
