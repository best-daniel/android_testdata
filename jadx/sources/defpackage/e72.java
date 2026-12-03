package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e72 {
    public static final nf4 a;
    public static final nf4 b;

    static {
        int i = 0;
        a = new nf4(i, new bm1(25));
        b = new nf4(i, new bm1(26));
    }

    public static final f05 A(y28 y28Var) {
        r28 r28Var;
        w28 w28Var;
        if (y28Var == null || (r28Var = (r28) y28Var.a.get("chat-card-answer")) == null || (w28Var = (w28) r28Var.b.get("content")) == null) {
            uk3 uk3Var = t18.a;
            return t18.e();
        }
        uk3 uk3Var2 = t18.a;
        return t18.b(w28Var, null, 3);
    }

    public static final long B(boolean z, long j, g9c g9cVar, boolean z2, y28 y28Var, Composer composer, int i) {
        return D(j, E(g9cVar, "surfaceRaised", tcf.d(4294243572L), z2), C(z, y28Var, composer, ((i >> 9) & 112) | (i & 14)));
    }

    public static final float C(boolean z, y28 y28Var, Composer composer, int i) {
        return ((Number) as.b(z ? 1.0f : 0.0f, A(y28Var), "card-elevation", composer, 3072, 20).getValue()).floatValue();
    }

    public static final long D(long j, long j2, float f) {
        if (f == 0.0f) {
            return j;
        }
        if (f == 1.0f) {
            return j2;
        }
        xec xecVar = c28.b;
        lu luVar = (lu) xecVar.a.invoke(new qv2(j));
        lu luVar2 = (lu) xecVar.a.invoke(new qv2(j2));
        return ((qv2) xecVar.b.invoke(new lu(dcf.c(luVar.a, luVar2.a, f), dcf.c(luVar.b, luVar2.b, f), dcf.c(luVar.c, luVar2.c, f), dcf.c(luVar.d, luVar2.d, f)))).a;
    }

    public static final long E(g9c g9cVar, String str, long j, boolean z) {
        g9cVar.getClass();
        c9c c9cVar = (c9c) g9cVar.a.get(str);
        if (c9cVar == null) {
            return j;
        }
        if (!(c9cVar instanceof b9c)) {
            return lf5.a(c9cVar, qv2.b);
        }
        b9c b9cVar = (b9c) c9cVar;
        b9c b9cVar2 = b9cVar.e;
        if (b9cVar2 != null) {
            if (!z) {
                b9cVar2 = null;
            }
            if (b9cVar2 != null) {
                b9cVar = b9cVar2;
            }
        }
        return tcf.a((float) b9cVar.a, (float) b9cVar.b, (float) b9cVar.c, (float) b9cVar.d, dw2.e);
    }

    public static /* synthetic */ long F(g9c g9cVar, String str, long j) {
        return E(g9cVar, str, j, azc.a());
    }

    public static final i6c G(double d, w65 w65Var, long j, double d2, Composer composer, int i, int i2) {
        double d3;
        w65 w65Var2 = (i2 & 2) != 0 ? w65.b : w65Var;
        long j2 = (i2 & 4) != 0 ? qv2.b : j;
        if ((i2 & 8) != 0) {
            tz8 tz8Var = tz8.a;
            d3 = 1.2d * d;
        } else {
            d3 = d2;
        }
        tz8 tz8Var2 = tz8.a;
        return new i6c(j2, tz8.a(d, composer), w65Var2, tz8.b(), null, paf.g(0.0f, 4294967296L), null, 0, tz8.a(d3, composer), new w19(), tz8.d(d, d3), 0, 15073112);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    public static final ArrayList H(List list) {
        int I;
        lr8 lr8Var;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g72 g72Var = (g72) it.next();
            if (g72Var.b == null && g72Var.c == null && g72Var.a == 0) {
                String string = sob.k0(g72Var.d).toString();
                if (zob.t(string, "**", false) && (I = sob.I(string, "**", 2, false, 4)) >= 0) {
                    String string2 = sob.k0(string.substring(2, I)).toString();
                    String string3 = sob.k0(string.substring(I + 2)).toString();
                    if (zob.k(string2, ":", false)) {
                        string2 = sob.k0(sob.C(1, string2)).toString();
                    }
                    if (zob.t(string3, ":", false)) {
                        string3 = sob.k0(sob.B(1, string3)).toString();
                    }
                    if (string2.length() == 0 || string3.length() == 0) {
                        lr8Var = null;
                    } else {
                        lr8Var = new lr8(string2, string3);
                    }
                } else {
                    lr8Var = null;
                }
                if (lr8Var != null) {
                    arrayList.add(lr8Var);
                }
            }
            return null;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static final boolean I(n52 n52Var, n52 n52Var2) {
        return (n52Var instanceof e52) && ((e52) n52Var).a >= 3 && (n52Var2 instanceof e52) && ((e52) n52Var2).a <= 2;
    }

    public static final boolean J(Composer composer) {
        Boolean bool = (Boolean) ((qc5) composer).k(b);
        return bool != null ? bool.booleanValue() : azc.a();
    }

    public static final f05 K(y28 y28Var, Composer composer) {
        f05 f05VarS;
        qc5 qc5Var = (qc5) composer;
        if (y28Var == null) {
            qc5Var.e0(108850746);
            qc5Var.q(false);
            f05VarS = null;
        } else {
            qc5Var.e0(108850747);
            f05VarS = sv1.s(y28Var);
            qc5Var.q(false);
        }
        if (f05VarS != null) {
            return f05VarS;
        }
        uk3 uk3Var = t18.a;
        return t18.e();
    }

    public static final long L(long j, long j2, Composer composer) {
        return J(composer) ? j2 : j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v39, types: [eb5] */
    /* JADX WARN: Type inference failed for: r2v49, types: [ug2] */
    /* JADX WARN: Type inference failed for: r2v70, types: [java.util.List] */
    public static final void a(n52 n52Var, n52 n52Var2, List list, m72 m72Var, g9c g9cVar, String str, id0 id0Var, Function1 function1, ol5 ol5Var, y28 y28Var, Composer composer, int i) {
        n52 n52Var3;
        boolean z;
        r08 r08Var;
        m72 m72VarA;
        long jE;
        qc5 qc5Var;
        boolean z2;
        m72 m72Var2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        m72 m72Var3 = m72Var;
        es0 es0Var = mm5.Z;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-1139950139);
        int i2 = i | (qc5Var2.g(n52Var) ? 4 : 2) | (qc5Var2.g(n52Var2) ? 32 : 16) | (qc5Var2.g(list) ? 256 : 128) | (qc5Var2.g(m72Var3) ? 2048 : 1024) | (qc5Var2.i(g9cVar) ? 16384 : 8192) | (qc5Var2.g(str) ? 131072 : 65536) | (qc5Var2.i(id0Var) ? 1048576 : 524288) | (qc5Var2.i(function1) ? 8388608 : 4194304) | (qc5Var2.i(ol5Var) ? 67108864 : 33554432) | (qc5Var2.i(y28Var) ? 536870912 : 268435456);
        if (qc5Var2.V(i2 & 1, (306783379 & i2) != 306783378)) {
            boolean zJ = J(qc5Var2);
            long j = qv2.b;
            long jE2 = E(g9cVar, "textPrimary", j, zJ);
            long jE3 = E(g9cVar, "textSecondary", qv2.c(0.5f, j), zJ);
            long jE4 = E(g9cVar, "borderHairline", qv2.c(0.1f, j), zJ);
            Set set = v42.a;
            long jC = v42.c(g9cVar, zJ);
            double d = m72Var3.c;
            l72 l72Var = m72Var3.a;
            w65 w65Var = w65.b;
            w65 w65Var2 = m72Var3.d;
            qv2 qv2Var = new qv2(jC);
            n32 n32Var = new n32(d, w65Var, w65Var2, jE2, qv2Var);
            n52 n52Var4 = n52Var;
            if (n52Var4 instanceof i52) {
                qc5Var2.e0(-275396102);
                q(((i52) n52Var4).a, n32Var, str, function1, 0, 0, false, qc5Var2, ((i2 >> 9) & 896) | ((i2 >> 12) & 7168), 112);
                qc5Var2.q(false);
            } else {
                boolean z8 = n52Var4 instanceof e52;
                int i3 = 14;
                l72 l72Var2 = l72.c;
                r08 r08Var2 = r08.b;
                if (z8) {
                    qc5Var2.e0(52773201);
                    if (l72Var == l72Var2) {
                        qc5Var2.e0(52817562);
                        e52 e52Var = (e52) n52Var4;
                        c(e52Var.a, e52Var.b, I(n52Var, n52Var2), m72Var, g9cVar, str, function1, qc5Var2, (i2 & 523264) | ((i2 >> 3) & 3670016));
                        m72Var3 = m72Var;
                        qc5Var2 = qc5Var2;
                        z7 = false;
                        qc5Var2.q(false);
                    } else {
                        m72Var3 = m72Var;
                        qc5Var2.e0(52968935);
                        e52 e52Var2 = (e52) n52Var;
                        int i4 = e52Var2.a;
                        List list2 = m72Var3.e;
                        double dDoubleValue = ((Number) list2.get(pj1.d(i4, 1, list2.size()) - 1)).doubleValue();
                        kp9 kp9Var = p72.a;
                        o72 o72VarA = p72.a(e52Var2.b);
                        String str2 = o72VarA.a;
                        String str3 = o72VarA.b;
                        z1a z1aVarA = y1a.a(new z30(6.0f, true, new oq3(i3)), es0Var, qc5Var2, 54);
                        int iHashCode = Long.hashCode(qc5Var2.T);
                        gx8 gx8VarM = qc5Var2.m();
                        Modifier modifierF = gjf.f(qc5Var2, r08Var2);
                        m43.r.getClass();
                        f63 f63Var = l43.b;
                        qc5Var2.i0();
                        if (qc5Var2.S) {
                            qc5Var2.l(f63Var);
                        } else {
                            qc5Var2.r0();
                        }
                        bjf.j(l43.f, qc5Var2, z1aVarA);
                        bjf.j(l43.e, qc5Var2, gx8VarM);
                        bjf.j(l43.g, qc5Var2, Integer.valueOf(iHashCode));
                        bjf.i(qc5Var2, l43.h);
                        bjf.j(l43.d, qc5Var2, modifierF);
                        l(str2, dDoubleValue, dDoubleValue, jE2, qc5Var2, 0);
                        q(str3, new n32(dDoubleValue, w65.d, w65.e, jE2, new qv2(jC)), str, function1, 0, 0, false, qc5Var2, ((i2 >> 9) & 896) | ((i2 >> 12) & 7168), 112);
                        qc5Var2.q(true);
                        z7 = false;
                        qc5Var2.q(false);
                    }
                    qc5Var2.q(z7);
                } else {
                    Object objG = null;
                    if (n52Var4 instanceof h52) {
                        qc5Var2.e0(53653756);
                        objG = l72Var == l72Var2 ? H(((h52) n52Var4).a) : null;
                        if (objG != null) {
                            qc5Var2.e0(53767371);
                            k(objG, m72Var, g9cVar, str, function1, qc5Var2, ((i2 >> 6) & 8176) | ((i2 >> 9) & 57344));
                            qc5Var2.q(false);
                            z6 = false;
                        } else {
                            qc5Var2.e0(53871593);
                            iw2 iw2VarA = hw2.a(new z30(6.0f, true, new oq3(i3)), mm5.A1, qc5Var2, 6);
                            int iHashCode2 = Long.hashCode(qc5Var2.T);
                            gx8 gx8VarM2 = qc5Var2.m();
                            Modifier modifierF2 = gjf.f(qc5Var2, r08Var2);
                            m43.r.getClass();
                            f63 f63Var2 = l43.b;
                            qc5Var2.i0();
                            if (qc5Var2.S) {
                                qc5Var2.l(f63Var2);
                            } else {
                                qc5Var2.r0();
                            }
                            bjf.j(l43.f, qc5Var2, iw2VarA);
                            bjf.j(l43.e, qc5Var2, gx8VarM2);
                            bjf.j(l43.g, qc5Var2, Integer.valueOf(iHashCode2));
                            bjf.i(qc5Var2, l43.h);
                            bjf.j(l43.d, qc5Var2, modifierF2);
                            qc5Var2.e0(1624175250);
                            for (g72 g72Var : ((h52) n52Var).a) {
                                r08 r08Var3 = r08Var2;
                                Modifier modifierL = xbf.l(r08Var3, g72Var.a * 18, 0.0f, 0.0f, 0.0f, 14);
                                z1a z1aVarA2 = y1a.a(new z30(8.0f, true, new oq3(i3)), es0Var, qc5Var2, 54);
                                int iHashCode3 = Long.hashCode(qc5Var2.T);
                                gx8 gx8VarM3 = qc5Var2.m();
                                Modifier modifierF3 = gjf.f(qc5Var2, modifierL);
                                m43.r.getClass();
                                f63 f63Var3 = l43.b;
                                qc5Var2.i0();
                                if (qc5Var2.S) {
                                    qc5Var2.l(f63Var3);
                                } else {
                                    qc5Var2.r0();
                                }
                                bjf.j(l43.f, qc5Var2, z1aVarA2);
                                bjf.j(l43.e, qc5Var2, gx8VarM3);
                                bjf.j(l43.g, qc5Var2, Integer.valueOf(iHashCode3));
                                bjf.i(qc5Var2, l43.h);
                                bjf.j(l43.d, qc5Var2, modifierF3);
                                qc5 qc5Var3 = qc5Var2;
                                r(g72Var, m72Var, jE3, qc5Var3, (i2 >> 6) & 112);
                                qc5Var2 = qc5Var3;
                                q(g72Var.d, n32Var, str, function1, 0, 0, false, qc5Var2, ((i2 >> 9) & 896) | ((i2 >> 12) & 7168), 112);
                                qc5Var2.q(true);
                                i3 = i3;
                                r08Var2 = r08Var3;
                            }
                            z6 = false;
                            hh3.x(qc5Var2, false, true, false);
                        }
                        qc5Var2.q(z6);
                    } else {
                        n52Var4 = n52Var4;
                        if (n52Var4 instanceof k52) {
                            qc5Var2.e0(54555019);
                            if (l72Var == l72Var2) {
                                qc5Var2.e0(54592870);
                                d(((k52) n52Var4).a, m72Var, g9cVar, str, function1, qc5Var2, ((i2 >> 6) & 8176) | ((i2 >> 9) & 57344));
                                z5 = false;
                                qc5Var2.q(false);
                            } else {
                                qc5Var2.e0(54708469);
                                Modifier modifierE = v5f.e(r08Var2);
                                z1a z1aVarA3 = y1a.a(new z30(10.0f, true, new oq3(i3)), es0Var, qc5Var2, 6);
                                int iHashCode4 = Long.hashCode(qc5Var2.T);
                                gx8 gx8VarM4 = qc5Var2.m();
                                Modifier modifierF4 = gjf.f(qc5Var2, modifierE);
                                m43.r.getClass();
                                f63 f63Var4 = l43.b;
                                qc5Var2.i0();
                                if (qc5Var2.S) {
                                    qc5Var2.l(f63Var4);
                                } else {
                                    qc5Var2.r0();
                                }
                                bjf.j(l43.f, qc5Var2, z1aVarA3);
                                bjf.j(l43.e, qc5Var2, gx8VarM4);
                                bjf.j(l43.g, qc5Var2, Integer.valueOf(iHashCode4));
                                bjf.i(qc5Var2, l43.h);
                                bjf.j(l43.d, qc5Var2, modifierF4);
                                Modifier modifierE2 = m8b.p(r08Var2, 3.0f).e(m8b.b);
                                long jC2 = qv2.c(0.15f, j);
                                long j2 = qv2.e;
                                my0.a(dmd.b(modifierE2, L(jC2, qv2.c(0.22f, j2), qc5Var2), q1a.b(1.0f)), qc5Var2, 0);
                                String str4 = ((k52) n52Var4).a;
                                long jL = L(qv2.c(0.6f, j), qv2.c(0.8f, j2), qc5Var2);
                                w65Var.getClass();
                                w65Var2.getClass();
                                q(str4, new n32(d, w65Var, w65Var2, jL, qv2Var), str, function1, 0, 0, false, qc5Var2, ((i2 >> 9) & 896) | ((i2 >> 12) & 7168), 112);
                                qc5Var2.q(true);
                                z5 = false;
                                qc5Var2.q(false);
                            }
                            qc5Var2.q(z5);
                        } else {
                            if (n52Var4 instanceof c52) {
                                qc5Var2.e0(-275302066);
                                c52 c52Var = (c52) n52Var4;
                                int i5 = i2 >> 12;
                                n52Var3 = n52Var;
                                i(c52Var.a, c52Var.b, m72Var, g9cVar, ol5Var, y28Var, qc5Var2, ((i2 >> 3) & 8064) | 32768 | (i5 & 57344) | (i5 & 458752));
                                qc5Var2 = qc5Var2;
                                qc5Var2.q(false);
                            } else {
                                boolean zD = rg6.d(n52Var3, l52.a);
                                ep5 ep5Var = cjf.a;
                                if (zD) {
                                    n52Var3 = n52Var4;
                                    qc5Var2.e0(-275298097);
                                    my0.a(dmd.b(m8b.f(xbf.j(m8b.d(r08Var2, 1.0f), 0.0f, 6.0f, 1), 1.0f), jE4, ep5Var), qc5Var2, 0);
                                    qc5Var2.q(false);
                                } else {
                                    boolean z9 = n52Var3 instanceof m52;
                                    j48 j48Var = s43.a;
                                    if (z9) {
                                        qc5Var2.e0(55961241);
                                        r72 r72Var = ((m52) n52Var3).a;
                                        ArrayList arrayList = r72Var.c;
                                        Function1 function2 = id0Var != null ? (Function1) id0Var.k : null;
                                        if (l72Var == l72Var2 && function2 != null) {
                                            List list3 = ug2.d;
                                            objG = e9f.g(r72Var);
                                        }
                                        if (objG != null && function2 != null) {
                                            qc5Var2.e0(-275280259);
                                            boolean zG = qc5Var2.g(function2) | qc5Var2.i(r72Var);
                                            Object objS = qc5Var2.S();
                                            if (zG || objS == j48Var) {
                                                objS = new mw1(2, function2, r72Var);
                                                qc5Var2.o0(objS);
                                            }
                                            int i6 = i2 >> 12;
                                            m(objG, m72Var, g9cVar, str, ol5Var, y28Var, (ma5) objS, qc5Var2, ((i2 >> 6) & 8176) | 32768 | (i6 & 57344) | (i6 & 458752));
                                            qc5Var2 = qc5Var2;
                                            z4 = false;
                                            qc5Var2.q(false);
                                        } else if (l72Var == l72Var2 && arrayList.size() == 2) {
                                            qc5Var2.e0(-275273688);
                                            u(r72Var, m72Var, g9cVar, str, function1, qc5Var2, ((i2 >> 6) & 8176) | ((i2 >> 9) & 57344));
                                            z4 = false;
                                            qc5Var2.q(false);
                                        } else if (l72Var != l72Var2 || arrayList.size() <= 2) {
                                            qc5Var2.e0(-275256937);
                                            z(r72Var, m72Var, g9cVar, str, function1, qc5Var2, ((i2 >> 6) & 8176) | ((i2 >> 9) & 57344));
                                            z4 = false;
                                            qc5Var2.q(false);
                                        } else {
                                            qc5Var2.e0(-275263832);
                                            v(r72Var, m72Var, g9cVar, str, function1, qc5Var2, ((i2 >> 6) & 8176) | ((i2 >> 9) & 57344));
                                            z4 = false;
                                            qc5Var2.q(false);
                                        }
                                        qc5Var2.q(z4);
                                    } else if (n52Var3 instanceof f52) {
                                        n52Var3 = n52Var4;
                                        qc5Var2.e0(-275253291);
                                        o(((f52) n52Var3).a, list, m72Var, g9cVar, str, id0Var, function1, y28Var, qc5Var2, ((i2 >> 3) & 4194288) | ((i2 >> 6) & 29360128));
                                        qc5Var2 = qc5Var2;
                                        qc5Var2.q(false);
                                    } else if (n52Var3 instanceof a52) {
                                        n52Var3 = n52Var4;
                                        qc5Var2.e0(-275249413);
                                        b(((a52) n52Var3).a, false, n52Var2, m72Var, g9cVar, id0Var, y28Var, qc5Var2, ((i2 << 3) & 896) | 48 | (i2 & 7168) | (i2 & 57344) | ((i2 >> 3) & 458752) | ((i2 >> 9) & 3670016));
                                        qc5Var2 = qc5Var2;
                                        qc5Var2.q(false);
                                    } else if (n52Var3 instanceof z42) {
                                        n52Var3 = n52Var4;
                                        qc5Var2.e0(-275245286);
                                        b(((z42) n52Var3).a, true, n52Var2, m72Var, g9cVar, id0Var, y28Var, qc5Var2, ((i2 << 3) & 896) | 48 | (i2 & 7168) | (i2 & 57344) | ((i2 >> 3) & 458752) | ((i2 >> 9) & 3670016));
                                        qc5Var2 = qc5Var2;
                                        qc5Var2.q(false);
                                    } else if (n52Var3 instanceof d52) {
                                        qc5Var2.e0(57461083);
                                        if (id0Var != null) {
                                            n52Var3 = n52Var4;
                                            qc5Var2.e0(57488518);
                                            int i7 = i2 >> 15;
                                            int i8 = i2 >> 3;
                                            int i9 = (i7 & 112) | (i8 & 896) | (i8 & 7168) | (i7 & 57344);
                                            m72Var2 = m72Var;
                                            n(((d52) n52Var3).a, id0Var, m72Var2, g9cVar, y28Var, qc5Var2, i9);
                                            z3 = false;
                                            qc5Var2.q(false);
                                        } else {
                                            m72Var2 = m72Var;
                                            qc5Var2.e0(57581859);
                                            ArrayList arrayList2 = ((d52) n52Var3).a;
                                            Object objS2 = qc5Var2.S();
                                            if (objS2 == j48Var) {
                                                n52Var3 = n52Var4;
                                                objS2 = new aw1(29);
                                                qc5Var2.o0(objS2);
                                            }
                                            n52Var3 = n52Var4;
                                            q(jv2.V(arrayList2, " / ", null, null, (Function1) objS2, 30), n32Var, str, function1, 0, 0, false, qc5Var2, ((i2 >> 9) & 896) | ((i2 >> 12) & 7168), 112);
                                            z3 = false;
                                            qc5Var2.q(false);
                                        }
                                        qc5Var2.q(z3);
                                        m72Var3 = m72Var2;
                                    } else if (n52Var3 instanceof x42) {
                                        qc5Var2.e0(57762837);
                                        if (id0Var != null) {
                                            n52Var3 = n52Var4;
                                            objG = (eb5) id0Var.h;
                                        }
                                        if (objG != null) {
                                            qc5Var2.e0(57835594);
                                            x42 x42Var = (x42) n52Var3;
                                            objG.m(x42Var.a, x42Var.b, Double.valueOf(m72Var.b), qc5Var2, 0);
                                            qc5Var2.q(false);
                                            qc5Var = qc5Var2;
                                            z2 = false;
                                        } else {
                                            qc5Var2.e0(57923975);
                                            q(((x42) n52Var3).b, n32Var, str, function1, 0, 0, false, qc5Var2, ((i2 >> 9) & 896) | ((i2 >> 12) & 7168), 112);
                                            qc5Var = qc5Var2;
                                            z2 = false;
                                            qc5Var.q(false);
                                        }
                                        qc5Var.q(z2);
                                        m72Var3 = m72Var;
                                        qc5Var2 = qc5Var;
                                    } else {
                                        g9c g9cVar2 = g9cVar;
                                        if (n52Var3 instanceof b52) {
                                            qc5Var2.e0(58087252);
                                            l72 l72Var3 = l72.a;
                                            if (l72Var == l72Var3) {
                                                n52Var3 = n52Var4;
                                                qc5Var2.e0(58195504);
                                                m72VarA = j48.b(m72.k, E(g9cVar2, "surfaceRaised", tcf.d(4294243572L), J(qc5Var2)), m72Var.b, null, null, false, 60);
                                                z = false;
                                                qc5Var2.q(false);
                                                r08Var = r08Var2;
                                            } else {
                                                n52Var3 = n52Var4;
                                                z = false;
                                                qc5Var2.e0(58309398);
                                                r08Var = r08Var2;
                                                m72VarA = j48.a(g9cVar, m72Var.b, J(qc5Var2), false, 8);
                                                g9cVar2 = g9cVar;
                                                qc5Var2.q(false);
                                            }
                                            m72 m72Var4 = m72VarA;
                                            if (l72Var == l72Var3) {
                                                qc5Var2.e0(58542425);
                                                jE = E(g9cVar2, "surfaceCard", qv2.e, J(qc5Var2));
                                                qc5Var2.q(z);
                                            } else {
                                                qc5Var2.e0(58647205);
                                                jE = E(g9cVar2, "surfaceRaised", tcf.d(4294243572L), J(qc5Var2));
                                                qc5Var2.q(z);
                                            }
                                            Modifier modifierH = xbf.h(dmd.b(acf.a(m8b.d(r08Var, 1.0f), q1a.b(18.0f)), jE, ep5Var), 18.0f);
                                            js7 js7VarC = my0.c(mm5.a, z);
                                            int iHashCode5 = Long.hashCode(qc5Var2.T);
                                            gx8 gx8VarM5 = qc5Var2.m();
                                            Modifier modifierF5 = gjf.f(qc5Var2, modifierH);
                                            m43.r.getClass();
                                            f63 f63Var5 = l43.b;
                                            qc5Var2.i0();
                                            if (qc5Var2.S) {
                                                qc5Var2.l(f63Var5);
                                            } else {
                                                qc5Var2.r0();
                                            }
                                            bjf.j(l43.f, qc5Var2, js7VarC);
                                            bjf.j(l43.e, qc5Var2, gx8VarM5);
                                            bjf.j(l43.g, qc5Var2, Integer.valueOf(iHashCode5));
                                            bjf.i(qc5Var2, l43.h);
                                            bjf.j(l43.d, qc5Var2, modifierF5);
                                            int i10 = i2 >> 6;
                                            e(((b52) n52Var3).a, m72Var4, g9cVar2, str, id0Var != 0 ? ((Function1) id0Var.k) == null ? id0Var : id0.l(id0Var, 3) : null, function1, ol5Var, y28Var, qc5Var2, (i10 & 29360128) | (466816 & i10) | 2097152 | (i10 & 3670016), 0);
                                            qc5Var2 = qc5Var2;
                                            qc5Var2.q(true);
                                            qc5Var2.q(false);
                                        } else {
                                            int i11 = 0;
                                            if (n52Var3 instanceof y42) {
                                                qc5Var2.e0(-275186333);
                                                List list4 = ((y42) n52Var3).a;
                                                Object objS3 = qc5Var2.S();
                                                if (objS3 == j48Var) {
                                                    n52Var3 = n52Var4;
                                                    qc5Var2 = qc5Var2;
                                                    objS3 = new i62(i11);
                                                    qc5Var2.o0(objS3);
                                                }
                                                n52Var3 = n52Var4;
                                                qc5Var2 = qc5Var2;
                                                m72Var3 = m72Var;
                                                q(jv2.V(list4, " / ", null, null, (Function1) objS3, 30), n32Var, str, function1, 0, 0, false, qc5Var2, ((i2 >> 9) & 896) | ((i2 >> 12) & 7168), 112);
                                                qc5Var2.q(false);
                                            } else {
                                                m72Var3 = m72Var;
                                                if (!rg6.d(n52Var3, j52.a)) {
                                                    n52Var3 = n52Var4;
                                                    qc5Var2 = qc5Var2;
                                                    throw ih1.n(qc5Var2, -275391095, false);
                                                }
                                                n52Var3 = n52Var4;
                                                qc5Var2 = qc5Var2;
                                                qc5Var2.e0(-275181479);
                                                i1f.a(qc5Var2, m8b.f(r08Var2, (float) Math.max(0.0d, (m72Var3.c * 1.25d) - (2.0d * m72Var3.f))));
                                                qc5Var2.q(false);
                                            }
                                        }
                                    }
                                }
                            }
                            m72Var3 = m72Var;
                        }
                    }
                    m72Var3 = m72Var;
                }
            }
            m72Var3 = m72Var;
        } else {
            qc5Var2.Y();
        }
        sm9 sm9VarU = qc5Var2.u();
        if (sm9VarU != null) {
            sm9VarU.d = new fh5(n52Var, n52Var2, list, m72Var3, g9cVar, str, id0Var, function1, ol5Var, y28Var, i, 2);
        }
    }

    public static final void b(List list, boolean z, n52 n52Var, m72 m72Var, g9c g9cVar, id0 id0Var, y28 y28Var, Composer composer, int i) {
        float f;
        p52 p52VarA;
        nx1 nx1Var;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(136881698);
        int i2 = (qc5Var.g(list) ? 4 : 2) | i;
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? qc5Var.g(n52Var) : qc5Var.i(n52Var) ? 256 : 128;
        }
        int i3 = i2 | (qc5Var.g(m72Var) ? 2048 : 1024) | (qc5Var.i(g9cVar) ? 16384 : 8192);
        if ((196608 & i) == 0) {
            i3 |= qc5Var.i(id0Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= qc5Var.i(y28Var) ? 1048576 : 524288;
        }
        if (qc5Var.V(i3 & 1, (599187 & i3) != 599186)) {
            boolean z2 = m72Var.a == l72.a;
            if ((!z2 || n52Var == null || n52Var.equals(j52.a)) ? false : true) {
                double d = 16.0d - m72Var.f;
                if (d < 0.0d) {
                    d = 0.0d;
                }
                f = (float) d;
            } else {
                f = 0.0f;
            }
            Modifier modifierL = xbf.l(r08.b, 0.0f, f, 0.0f, 0.0f, 13);
            js7 js7VarC = my0.c(mm5.a, false);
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
            Set set = null;
            Function1 function1 = id0Var != null ? (Function1) id0Var.e : null;
            nx1 nx1Var2 = (id0Var == null || (nx1Var = (nx1) id0Var.f) == null) ? new nx1(set, false, set, 15) : nx1Var.a(list);
            if (z2) {
                p52VarA = p52.l;
            } else {
                Boolean bool = m72Var.i;
                p52 p52Var = p52.k;
                p52VarA = bool != null ? p52.a(p52Var, 0.0d, 0.0d, true, bool.booleanValue(), 255) : p52.a(p52Var, 0.0d, 0.0d, m72Var.j, false, 767);
            }
            p52 p52Var2 = p52VarA;
            double d2 = m72Var.b;
            int i4 = i3;
            f(list, function1, nx1Var2, z, p52.a(p52Var2, p52Var2.c * d2, p52Var2.f * d2, false, false, 987), g9cVar, y28Var, qc5Var, (i4 & 14) | 3072 | ((i4 << 3) & 458752) | (i4 & 3670016));
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new gv1(list, z, n52Var, m72Var, g9cVar, id0Var, y28Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:65:0x0167  */
    /* JADX WARN: Code duplicated, block: B:67:0x016b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0192  */
    /* JADX WARN: Code duplicated, block: B:70:0x0196  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ea  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v17 */
    public static final void c(int i, String str, boolean z, m72 m72Var, g9c g9cVar, String str2, Function1 function1, Composer composer, int i2) {
        qc5 qc5Var;
        sm9 sm9VarU;
        n62 n62Var;
        String str3;
        ?? r6;
        boolean z2;
        long j;
        qc5 qc5Var2;
        m72 m72Var2 = m72Var;
        double d = m72Var2.b;
        es0 es0Var = mm5.y1;
        qc5 qc5Var3 = (qc5) composer;
        qc5Var3.g0(2013071210);
        int i3 = i2 | (qc5Var3.e(i) ? 4 : 2) | (qc5Var3.g(str) ? 32 : 16) | (qc5Var3.h(z) ? 256 : 128) | (qc5Var3.g(m72Var2) ? 2048 : 1024) | (qc5Var3.i(g9cVar) ? 16384 : 8192) | (qc5Var3.g(str2) ? 131072 : 65536);
        if ((i2 & 1572864) == 0) {
            i3 |= qc5Var3.i(function1) ? 1048576 : 524288;
        }
        if (qc5Var3.V(i3 & 1, (599187 & i3) != 599186)) {
            long j2 = qv2.b;
            long jE = E(g9cVar, "textPrimary", j2, J(qc5Var3));
            o72 o72VarA = p72.a(str);
            String str4 = o72VarA.b;
            Set set = v42.a;
            int i4 = i3;
            long jC = v42.c(g9cVar, J(qc5Var3));
            r08 r08Var = r08.b;
            if (i <= 2) {
                qc5Var3.e0(776503202);
                String str5 = o72VarA.a;
                n72 n72VarB = str5 == null ? p72.b(str4) : null;
                String str6 = n72VarB != null ? n72VarB.a : null;
                if (n72VarB == null) {
                    str3 = str4;
                } else {
                    String str7 = str6 != null ? n72VarB.b : str4;
                    if (str7 == null) {
                        str3 = str4;
                    } else {
                        str3 = str7;
                    }
                }
                double d2 = 20.0d * d;
                double d3 = d * 24.0d;
                String str8 = str6;
                z1a z1aVarA = y1a.a(new z30(5.0f, true, new oq3(14)), es0Var, qc5Var3, 54);
                int iHashCode = Long.hashCode(qc5Var3.T);
                gx8 gx8VarM = qc5Var3.m();
                Modifier modifierF = gjf.f(qc5Var3, r08Var);
                m43.r.getClass();
                f63 f63Var = l43.b;
                qc5Var3.i0();
                if (qc5Var3.S) {
                    qc5Var3.l(f63Var);
                } else {
                    qc5Var3.r0();
                }
                nr nrVar = l43.f;
                bjf.j(nrVar, qc5Var3, z1aVarA);
                nr nrVar2 = l43.e;
                bjf.j(nrVar2, qc5Var3, gx8VarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                nr nrVar3 = l43.g;
                bjf.j(nrVar3, qc5Var3, numValueOf);
                e43 e43Var = l43.h;
                bjf.i(qc5Var3, e43Var);
                nr nrVar4 = l43.d;
                bjf.j(nrVar4, qc5Var3, modifierF);
                if (str5 != null) {
                    w50 w50Var = w50.a;
                    if (w50.g(str5) != null) {
                        qc5Var3.e0(-1764169894);
                        w(str5, d2, jE, Double.valueOf(d3), qc5Var3, 0, 0);
                        qc5 qc5Var4 = qc5Var3;
                        qc5Var4.q(false);
                        r6 = 1;
                        z2 = false;
                        j = jE;
                        qc5Var2 = qc5Var4;
                    } else if (str8 != null) {
                        qc5Var3.e0(-1764048405);
                        Modifier modifierL = m8b.l(r08Var, (float) d3);
                        js7 js7VarC = my0.c(mm5.e, false);
                        int iHashCode2 = Long.hashCode(qc5Var3.T);
                        gx8 gx8VarM2 = qc5Var3.m();
                        Modifier modifierF2 = gjf.f(qc5Var3, modifierL);
                        qc5Var3.i0();
                        if (qc5Var3.S) {
                            qc5Var3.l(f63Var);
                        } else {
                            qc5Var3.r0();
                        }
                        bjf.j(nrVar, qc5Var3, js7VarC);
                        bjf.j(nrVar2, qc5Var3, gx8VarM2);
                        ih1.o(iHashCode2, qc5Var3, nrVar3, qc5Var3, e43Var);
                        bjf.j(nrVar4, qc5Var3, modifierF2);
                        z2 = false;
                        r6 = 1;
                        j = jE;
                        c5c.d(str8, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, G(d2 - 1.0d, null, jE, 0.0d, qc5Var3, 0, 10), qc5Var3, 0, 0, 131070);
                        qc5 qc5Var5 = qc5Var3;
                        qc5Var5.q(true);
                        qc5Var5.q(false);
                        qc5Var2 = qc5Var5;
                    } else {
                        r6 = 1;
                        z2 = false;
                        j = jE;
                        qc5Var3.e0(-1763821609);
                        qc5Var3.q(false);
                        qc5Var2 = qc5Var3;
                    }
                } else if (str8 != null) {
                    qc5Var3.e0(-1764048405);
                    Modifier modifierL2 = m8b.l(r08Var, (float) d3);
                    js7 js7VarC2 = my0.c(mm5.e, false);
                    int iHashCode3 = Long.hashCode(qc5Var3.T);
                    gx8 gx8VarM3 = qc5Var3.m();
                    Modifier modifierF3 = gjf.f(qc5Var3, modifierL2);
                    qc5Var3.i0();
                    if (qc5Var3.S) {
                        qc5Var3.l(f63Var);
                    } else {
                        qc5Var3.r0();
                    }
                    bjf.j(nrVar, qc5Var3, js7VarC2);
                    bjf.j(nrVar2, qc5Var3, gx8VarM3);
                    ih1.o(iHashCode3, qc5Var3, nrVar3, qc5Var3, e43Var);
                    bjf.j(nrVar4, qc5Var3, modifierF3);
                    z2 = false;
                    r6 = 1;
                    j = jE;
                    c5c.d(str8, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, G(d2 - 1.0d, null, jE, 0.0d, qc5Var3, 0, 10), qc5Var3, 0, 0, 131070);
                    qc5 qc5Var6 = qc5Var3;
                    qc5Var6.q(true);
                    qc5Var6.q(false);
                    qc5Var2 = qc5Var6;
                } else {
                    r6 = 1;
                    z2 = false;
                    j = jE;
                    qc5Var3.e0(-1763821609);
                    qc5Var3.q(false);
                    qc5Var2 = qc5Var3;
                }
                List list = m72Var2.e;
                q(str3, new n32(((Number) list.get(pj1.d(i, r6, list.size()) - r6)).doubleValue(), w65.c, w65.e, j, new qv2(jC)), str2, function1, 0, 0, false, qc5Var2, (i4 >> 9) & 8064, 112);
                qc5Var2.q(r6);
                qc5Var2.q(z2);
                sm9VarU = qc5Var2.u();
                if (sm9VarU == null) {
                    return;
                } else {
                    n62Var = new n62(i, str, z, m72Var2, g9cVar, str2, function1, i2, 0);
                }
            } else {
                qc5Var3.e0(777631416);
                qc5Var3.q(false);
                if (z) {
                    qc5Var3.e0(777666911);
                    long jE2 = E(g9cVar, "textSecondary", qv2.c(0.5f, j2), J(qc5Var3));
                    z1a z1aVarA2 = y1a.a(new z30(5.0f, true, new oq3(14)), es0Var, qc5Var3, 54);
                    int iHashCode4 = Long.hashCode(qc5Var3.T);
                    gx8 gx8VarM4 = qc5Var3.m();
                    Modifier modifierF4 = gjf.f(qc5Var3, r08Var);
                    m43.r.getClass();
                    f63 f63Var2 = l43.b;
                    qc5Var3.i0();
                    if (qc5Var3.S) {
                        qc5Var3.l(f63Var2);
                    } else {
                        qc5Var3.r0();
                    }
                    bjf.j(l43.f, qc5Var3, z1aVarA2);
                    bjf.j(l43.e, qc5Var3, gx8VarM4);
                    bjf.j(l43.g, qc5Var3, Integer.valueOf(iHashCode4));
                    bjf.i(qc5Var3, l43.h);
                    bjf.j(l43.d, qc5Var3, modifierF4);
                    w(o72VarA.a, d * 13.0d, jE2, null, qc5Var3, 0, 8);
                    q(o72VarA.b, new n32(d * 13.0d, w65.b, w65.c, jE2, new qv2(jC)), str2, function1, 0, 0, false, qc5Var3, (i4 >> 9) & 8064, 112);
                    qc5Var3.q(true);
                    qc5Var3.q(false);
                    sm9VarU = qc5Var3.u();
                    if (sm9VarU == null) {
                        return;
                    } else {
                        n62Var = new n62(i, str, z, m72Var, g9cVar, str2, function1, i2, 1);
                    }
                } else {
                    m72Var2 = m72Var;
                    qc5Var3.e0(778182968);
                    qc5Var3.q(false);
                    long jL = L(qv2.c(0.3f, j2), tcf.d(4287731619L), qc5Var3);
                    z1a z1aVarA3 = y1a.a(new z30(5.0f, true, new oq3(14)), es0Var, qc5Var3, 54);
                    int iHashCode5 = Long.hashCode(qc5Var3.T);
                    gx8 gx8VarM5 = qc5Var3.m();
                    Modifier modifierF5 = gjf.f(qc5Var3, r08Var);
                    m43.r.getClass();
                    f63 f63Var3 = l43.b;
                    qc5Var3.i0();
                    if (qc5Var3.S) {
                        qc5Var3.l(f63Var3);
                    } else {
                        qc5Var3.r0();
                    }
                    bjf.j(l43.f, qc5Var3, z1aVarA3);
                    bjf.j(l43.e, qc5Var3, gx8VarM5);
                    bjf.j(l43.g, qc5Var3, Integer.valueOf(iHashCode5));
                    bjf.i(qc5Var3, l43.h);
                    bjf.j(l43.d, qc5Var3, modifierF5);
                    w(o72VarA.a, m72Var2.c, jL, null, qc5Var3, 0, 8);
                    qc5 qc5Var7 = qc5Var3;
                    q(o72VarA.b, new n32(m72Var2.c, w65.c, w65.e, jL, new qv2(jC)), str2, function1, 0, 0, false, qc5Var7, (i4 >> 9) & 8064, 112);
                    qc5Var7.q(true);
                    qc5Var = qc5Var7;
                }
            }
            sm9VarU.d = n62Var;
        }
        qc5Var3.Y();
        qc5Var = qc5Var3;
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            n62Var = new n62(i, str, z, m72Var2, g9cVar, str2, function1, i2, 2);
            sm9VarU.d = n62Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0106  */
    /* JADX WARN: Code duplicated, block: B:67:0x0177  */
    /* JADX WARN: Code duplicated, block: B:68:0x017b  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:75:0x022b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0272  */
    /* JADX WARN: Code duplicated, block: B:78:0x0283  */
    /* JADX WARN: Code duplicated, block: B:80:0x02de  */
    /* JADX WARN: Code duplicated, block: B:81:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x0358  */
    /* JADX WARN: Code duplicated, block: B:85:0x035c  */
    public static final void d(String str, m72 m72Var, g9c g9cVar, String str2, Function1 function1, Composer composer, int i) {
        String str3;
        int i2;
        double d;
        lr8 lr8Var;
        r08 r08Var;
        f63 f63Var;
        Object obj;
        f63 f63Var2;
        int i3;
        m72 m72Var2 = m72Var;
        double d2 = m72Var2.b;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-134788201);
        if ((i & 6) == 0) {
            str3 = str;
            i2 = (qc5Var.g(str3) ? 4 : 2) | i;
        } else {
            str3 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var.g(m72Var2) : qc5Var.i(m72Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.i(g9cVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var.g(str2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var.i(function1) ? 16384 : 8192;
        }
        if (qc5Var.V(i2 & 1, (i2 & 9363) != 9362)) {
            long j = qv2.b;
            long jE = E(g9cVar, "textPrimary", j, J(qc5Var));
            Set set = v42.a;
            int i4 = i2;
            long jC = v42.c(g9cVar, J(qc5Var));
            String string = sob.k0(str3).toString();
            if (zob.t(string, "**", false)) {
                d = d2;
                int I = sob.I(string, "**", 2, false, 4);
                if (I >= 0) {
                    String string2 = sob.k0(string.substring(2, I)).toString();
                    if (zob.k(string2, ":", false)) {
                        string2 = sob.k0(sob.C(1, string2)).toString();
                    }
                    if (string2.length() != 0) {
                        lr8Var = new lr8(string2, sob.k0(string.substring(I + 2)).toString());
                    }
                }
                r08Var = r08.b;
                if (lr8Var != null) {
                    obj = lr8Var.b;
                    qc5Var.e0(319528089);
                    kp9 kp9Var = p72.a;
                    o72 o72VarA = p72.a((String) lr8Var.a);
                    Modifier modifierH = xbf.h(dmd.b(acf.a(m8b.d(r08Var, 1.0f), q1a.b(12.0f)), E(g9cVar, "surfaceFillFaint", qv2.c(0.03f, j), J(qc5Var)), cjf.a), 12.0f);
                    iw2 iw2VarA = hw2.a(new z30(3.0f, true, new oq3(14)), mm5.A1, qc5Var, 6);
                    int iHashCode = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM = qc5Var.m();
                    Modifier modifierF = gjf.f(qc5Var, modifierH);
                    m43.r.getClass();
                    f63Var2 = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var2);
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
                    z1a z1aVarA = y1a.a(new z30(5.0f, true, new oq3(14)), mm5.y1, qc5Var, 54);
                    int iHashCode2 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM2 = qc5Var.m();
                    Modifier modifierF2 = gjf.f(qc5Var, r08Var);
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var2);
                    } else {
                        qc5Var.r0();
                    }
                    bjf.j(nrVar, qc5Var, z1aVarA);
                    bjf.j(nrVar2, qc5Var, gx8VarM2);
                    ih1.o(iHashCode2, qc5Var, nrVar3, qc5Var, e43Var);
                    bjf.j(nrVar4, qc5Var, modifierF2);
                    w(o72VarA.a, d * 15.0d, jE, null, qc5Var, 0, 8);
                    qc5Var = qc5Var;
                    i3 = (i4 >> 3) & 8064;
                    q(o72VarA.b, new n32(m72Var2.c, w65.c, w65.e, jE, new qv2(jC)), str2, function1, 0, 0, false, qc5Var, i3, 112);
                    qc5Var.q(true);
                    if (((CharSequence) obj).length() > 0) {
                        qc5Var.e0(-287835270);
                        q((String) obj, new n32(m72Var2.c, w65.b, m72Var2.d, L(qv2.c(0.7f, j), qv2.c(0.9f, qv2.e), qc5Var), new qv2(jC)), str2, function1, 0, 0, false, qc5Var, i3, 112);
                        qc5Var.q(false);
                    } else {
                        qc5Var.e0(-287372068);
                        qc5Var.q(false);
                    }
                    qc5Var.q(true);
                    qc5Var.q(false);
                } else {
                    qc5Var.e0(320937504);
                    o72 o72VarA2 = p72.a(str);
                    long jC2 = qv2.c(0.6f, j);
                    long j2 = qv2.e;
                    long jL = L(jC2, qv2.c(0.8f, j2), qc5Var);
                    Modifier modifierE = v5f.e(r08Var);
                    z30 z30Var = new z30(10.0f, true, new oq3(14));
                    es0 es0Var = mm5.Z;
                    z1a z1aVarA2 = y1a.a(z30Var, es0Var, qc5Var, 6);
                    int iHashCode3 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM3 = qc5Var.m();
                    Modifier modifierF3 = gjf.f(qc5Var, modifierE);
                    m43.r.getClass();
                    f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    nr nrVar5 = l43.f;
                    bjf.j(nrVar5, qc5Var, z1aVarA2);
                    nr nrVar6 = l43.e;
                    bjf.j(nrVar6, qc5Var, gx8VarM3);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    nr nrVar7 = l43.g;
                    bjf.j(nrVar7, qc5Var, numValueOf2);
                    e43 e43Var2 = l43.h;
                    bjf.i(qc5Var, e43Var2);
                    nr nrVar8 = l43.d;
                    bjf.j(nrVar8, qc5Var, modifierF3);
                    my0.a(dmd.b(m8b.p(r08Var, 3.0f).e(m8b.b), L(qv2.c(0.15f, j), qv2.c(0.22f, j2), qc5Var), q1a.b(1.0f)), qc5Var, 0);
                    z1a z1aVarA3 = y1a.a(new z30(5.0f, true, new oq3(14)), es0Var, qc5Var, 54);
                    int iHashCode4 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM4 = qc5Var.m();
                    Modifier modifierF4 = gjf.f(qc5Var, r08Var);
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    bjf.j(nrVar5, qc5Var, z1aVarA3);
                    bjf.j(nrVar6, qc5Var, gx8VarM4);
                    ih1.o(iHashCode4, qc5Var, nrVar7, qc5Var, e43Var2);
                    bjf.j(nrVar8, qc5Var, modifierF4);
                    m72Var2 = m72Var;
                    l(o72VarA2.a, d * 14.0d, m72Var2.c, jL, qc5Var, 0);
                    q(o72VarA2.b, new n32(m72Var2.c, w65.b, m72Var2.d, jL, new qv2(jC)), str2, function1, 0, 0, false, qc5Var, (i4 >> 3) & 8064, 112);
                    hh3.x(qc5Var, true, true, false);
                }
            } else {
                d = d2;
            }
            lr8Var = null;
            r08Var = r08.b;
            if (lr8Var != null) {
                obj = lr8Var.b;
                qc5Var.e0(319528089);
                kp9 kp9Var2 = p72.a;
                o72 o72VarA3 = p72.a((String) lr8Var.a);
                Modifier modifierH2 = xbf.h(dmd.b(acf.a(m8b.d(r08Var, 1.0f), q1a.b(12.0f)), E(g9cVar, "surfaceFillFaint", qv2.c(0.03f, j), J(qc5Var)), cjf.a), 12.0f);
                iw2 iw2VarA2 = hw2.a(new z30(3.0f, true, new oq3(14)), mm5.A1, qc5Var, 6);
                int iHashCode5 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM5 = qc5Var.m();
                Modifier modifierF5 = gjf.f(qc5Var, modifierH2);
                m43.r.getClass();
                f63Var2 = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var2);
                } else {
                    qc5Var.r0();
                }
                nr nrVar9 = l43.f;
                bjf.j(nrVar9, qc5Var, iw2VarA2);
                nr nrVar10 = l43.e;
                bjf.j(nrVar10, qc5Var, gx8VarM5);
                Integer numValueOf3 = Integer.valueOf(iHashCode5);
                nr nrVar11 = l43.g;
                bjf.j(nrVar11, qc5Var, numValueOf3);
                e43 e43Var3 = l43.h;
                bjf.i(qc5Var, e43Var3);
                nr nrVar12 = l43.d;
                bjf.j(nrVar12, qc5Var, modifierF5);
                z1a z1aVarA4 = y1a.a(new z30(5.0f, true, new oq3(14)), mm5.y1, qc5Var, 54);
                int iHashCode6 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM6 = qc5Var.m();
                Modifier modifierF6 = gjf.f(qc5Var, r08Var);
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var2);
                } else {
                    qc5Var.r0();
                }
                bjf.j(nrVar9, qc5Var, z1aVarA4);
                bjf.j(nrVar10, qc5Var, gx8VarM6);
                ih1.o(iHashCode6, qc5Var, nrVar11, qc5Var, e43Var3);
                bjf.j(nrVar12, qc5Var, modifierF6);
                w(o72VarA3.a, d * 15.0d, jE, null, qc5Var, 0, 8);
                qc5Var = qc5Var;
                i3 = (i4 >> 3) & 8064;
                q(o72VarA3.b, new n32(m72Var2.c, w65.c, w65.e, jE, new qv2(jC)), str2, function1, 0, 0, false, qc5Var, i3, 112);
                qc5Var.q(true);
                if (((CharSequence) obj).length() > 0) {
                    qc5Var.e0(-287835270);
                    q((String) obj, new n32(m72Var2.c, w65.b, m72Var2.d, L(qv2.c(0.7f, j), qv2.c(0.9f, qv2.e), qc5Var), new qv2(jC)), str2, function1, 0, 0, false, qc5Var, i3, 112);
                    qc5Var.q(false);
                } else {
                    qc5Var.e0(-287372068);
                    qc5Var.q(false);
                }
                qc5Var.q(true);
                qc5Var.q(false);
            } else {
                qc5Var.e0(320937504);
                o72 o72VarA4 = p72.a(str);
                long jC3 = qv2.c(0.6f, j);
                long j3 = qv2.e;
                long jL2 = L(jC3, qv2.c(0.8f, j3), qc5Var);
                Modifier modifierE2 = v5f.e(r08Var);
                z30 z30Var2 = new z30(10.0f, true, new oq3(14));
                es0 es0Var2 = mm5.Z;
                z1a z1aVarA5 = y1a.a(z30Var2, es0Var2, qc5Var, 6);
                int iHashCode7 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM7 = qc5Var.m();
                Modifier modifierF7 = gjf.f(qc5Var, modifierE2);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                nr nrVar13 = l43.f;
                bjf.j(nrVar13, qc5Var, z1aVarA5);
                nr nrVar14 = l43.e;
                bjf.j(nrVar14, qc5Var, gx8VarM7);
                Integer numValueOf4 = Integer.valueOf(iHashCode7);
                nr nrVar15 = l43.g;
                bjf.j(nrVar15, qc5Var, numValueOf4);
                e43 e43Var4 = l43.h;
                bjf.i(qc5Var, e43Var4);
                nr nrVar16 = l43.d;
                bjf.j(nrVar16, qc5Var, modifierF7);
                my0.a(dmd.b(m8b.p(r08Var, 3.0f).e(m8b.b), L(qv2.c(0.15f, j), qv2.c(0.22f, j3), qc5Var), q1a.b(1.0f)), qc5Var, 0);
                z1a z1aVarA6 = y1a.a(new z30(5.0f, true, new oq3(14)), es0Var2, qc5Var, 54);
                int iHashCode8 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM8 = qc5Var.m();
                Modifier modifierF8 = gjf.f(qc5Var, r08Var);
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                bjf.j(nrVar13, qc5Var, z1aVarA6);
                bjf.j(nrVar14, qc5Var, gx8VarM8);
                ih1.o(iHashCode8, qc5Var, nrVar15, qc5Var, e43Var4);
                bjf.j(nrVar16, qc5Var, modifierF8);
                m72Var2 = m72Var;
                l(o72VarA4.a, d * 14.0d, m72Var2.c, jL2, qc5Var, 0);
                q(o72VarA4.b, new n32(m72Var2.c, w65.b, m72Var2.d, jL2, new qv2(jC)), str2, function1, 0, 0, false, qc5Var, (i4 >> 3) & 8064, 112);
                hh3.x(qc5Var, true, true, false);
            }
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new lv0(str, m72Var2, g9cVar, str2, function1, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0120  */
    /* JADX WARN: Code duplicated, block: B:102:0x0123  */
    /* JADX WARN: Code duplicated, block: B:103:0x0125  */
    /* JADX WARN: Code duplicated, block: B:105:0x0129  */
    /* JADX WARN: Code duplicated, block: B:106:0x012b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0132  */
    /* JADX WARN: Code duplicated, block: B:117:0x0151  */
    /* JADX WARN: Code duplicated, block: B:119:0x0155  */
    /* JADX WARN: Code duplicated, block: B:122:0x0162  */
    /* JADX WARN: Code duplicated, block: B:124:0x0178  */
    /* JADX WARN: Code duplicated, block: B:125:0x017b  */
    /* JADX WARN: Code duplicated, block: B:127:0x017e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0185  */
    /* JADX WARN: Code duplicated, block: B:130:0x0188  */
    /* JADX WARN: Code duplicated, block: B:138:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:139:0x01c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:141:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:143:0x0201  */
    /* JADX WARN: Code duplicated, block: B:146:0x0211  */
    /* JADX WARN: Code duplicated, block: B:148:0x019b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0082  */
    /* JADX WARN: Code duplicated, block: B:46:0x0087  */
    /* JADX WARN: Code duplicated, block: B:48:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x009f  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb A[PHI: r17
      0x00bb: PHI (r17v17 int) = (r17v0 int), (r17v6 int), (r17v7 int) binds: [B:65:0x00b9, B:75:0x00d6, B:74:0x00d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x00be  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00df  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:88:0x0105  */
    /* JADX WARN: Code duplicated, block: B:89:0x0108  */
    /* JADX WARN: Code duplicated, block: B:92:0x0112 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0114  */
    /* JADX WARN: Code duplicated, block: B:94:0x0116  */
    /* JADX WARN: Code duplicated, block: B:96:0x0119  */
    /* JADX WARN: Code duplicated, block: B:97:0x011b  */
    /* JADX WARN: Code duplicated, block: B:99:0x011e  */
    public static final void e(List list, m72 m72Var, g9c g9cVar, String str, id0 id0Var, Function1 function1, ol5 ol5Var, y28 y28Var, Composer composer, int i, int i2) {
        int i3;
        g9c g9cVar2;
        String str2;
        int i4;
        id0 id0Var2;
        int i5;
        int i6;
        Function1 function2;
        int i7;
        int i8;
        int i9;
        boolean zI;
        int i10;
        int i11;
        boolean z;
        boolean z2;
        y28 y28Var2;
        String str3;
        id0 id0Var3;
        Function1 function3;
        ol5 ol5Var2;
        sm9 sm9VarU;
        String str4;
        id0 id0Var4;
        Function1 function4;
        ol5 ol5Var3;
        y28 y28Var3;
        boolean zE;
        Object objS;
        l72 l72Var;
        ArrayList arrayList;
        int i12;
        n52 n52Var;
        n52 n52Var2;
        h52 h52Var;
        ArrayList arrayListH;
        Object obj;
        Double d;
        double dDoubleValue;
        list = list;
        list.getClass();
        l72 l72Var2 = m72Var.a;
        g9cVar.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-112369043);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? qc5Var.g(list) : qc5Var.i(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? qc5Var.g(m72Var) : qc5Var.i(m72Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            g9cVar2 = g9cVar;
            i3 |= qc5Var.i(g9cVar2) ? 256 : 128;
        } else {
            g9cVar2 = g9cVar;
        }
        int i13 = i2 & 8;
        if (i13 == 0) {
            if ((i & 3072) == 0) {
                str2 = str;
                i3 |= qc5Var.g(str2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    id0Var2 = id0Var;
                    if (qc5Var.i(id0Var2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        function2 = function1;
                        if (qc5Var.i(function2)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 64;
                    i9 = 1572864;
                    if (i8 == 0) {
                        i3 |= i9;
                    } else if ((i & 1572864) == 0) {
                        if ((i & 2097152) == 0) {
                            zI = qc5Var.g(ol5Var);
                        } else {
                            zI = qc5Var.i(ol5Var);
                        }
                        if (zI) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 128;
                    if (i10 != 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (qc5Var.i(y28Var)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                        i3 |= i11;
                    }
                    z = true;
                    if ((i3 & 4793491) != 4793490) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (qc5Var.V(i3 & 1, z2)) {
                        if (i13 != 0) {
                            str4 = null;
                        } else {
                            str4 = str2;
                        }
                        if (i4 != 0) {
                            id0Var4 = null;
                        } else {
                            id0Var4 = id0Var2;
                        }
                        if (i6 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i8 != 0) {
                            ol5Var3 = null;
                        } else {
                            ol5Var3 = ol5Var;
                        }
                        if (i10 != 0) {
                            y28Var3 = null;
                        } else {
                            y28Var3 = y28Var;
                        }
                        if ((i3 & 14) != 4 && ((i3 & 8) == 0 || !qc5Var.g(list))) {
                            z = false;
                        }
                        zE = z | qc5Var.e(l72Var2.ordinal());
                        objS = qc5Var.S();
                        l72Var = l72.c;
                        if (zE || objS == s43.a) {
                            obj = objS;
                            arrayList = new ArrayList();
                            i12 = 0;
                            while (i12 < list.size()) {
                                n52Var = (n52) list.get(i12);
                                int i14 = i12 + 1;
                                n52Var2 = (n52) jv2.Q(i14, list);
                                if (n52Var2 instanceof h52) {
                                    h52Var = (h52) n52Var2;
                                } else {
                                    h52Var = null;
                                }
                                if (h52Var != null) {
                                    arrayListH = H(h52Var.a);
                                } else {
                                    arrayListH = null;
                                }
                                if (l72Var2 == l72Var || !(n52Var instanceof f52) || arrayListH == null) {
                                    arrayList.add(new rr9(n52Var, null));
                                    i12 = i14;
                                } else {
                                    arrayList.add(new rr9(n52Var, arrayListH));
                                    i12 += 2;
                                }
                            }
                            qc5Var.o0(arrayList);
                            obj = arrayList;
                        }
                        obj = objS;
                        List list2 = (List) obj;
                        z23 z23VarK = xse.k(-1644728966, new oz1(list2, m72Var, g9cVar2, str4, id0Var4, function4, ol5Var3, y28Var3), qc5Var);
                        d = m72Var.h;
                        if (d != null) {
                            dDoubleValue = d.doubleValue();
                        } else if (l72Var2 == l72Var) {
                            dDoubleValue = 1.2d;
                        } else {
                            dDoubleValue = 1.25d;
                        }
                        jjf.a(a.a(Double.valueOf(dDoubleValue)), xse.k(-20154963, new gg(m72Var, list, list2, z23VarK, 5), qc5Var), qc5Var, 56);
                        str3 = str4;
                        id0Var3 = id0Var4;
                        function3 = function4;
                        ol5Var2 = ol5Var3;
                        y28Var2 = y28Var3;
                    } else {
                        qc5Var.Y();
                        y28Var2 = y28Var;
                        str3 = str2;
                        id0Var3 = id0Var2;
                        function3 = function2;
                        ol5Var2 = ol5Var;
                    }
                    sm9VarU = qc5Var.u();
                    if (sm9VarU != null) {
                        sm9VarU.d = new h62(list, m72Var, g9cVar, str3, id0Var3, function3, ol5Var2, y28Var2, i, i2);
                    }
                }
                i3 |= 196608;
                function2 = function1;
                i8 = i2 & 64;
                i9 = 1572864;
                if (i8 == 0) {
                    i3 |= i9;
                } else if ((i & 1572864) == 0) {
                    if ((i & 2097152) == 0) {
                        zI = qc5Var.g(ol5Var);
                    } else {
                        zI = qc5Var.i(ol5Var);
                    }
                    if (zI) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 128;
                if (i10 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (qc5Var.i(y28Var)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                z = true;
                if ((i3 & 4793491) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (qc5Var.V(i3 & 1, z2)) {
                    if (i13 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i4 != 0) {
                        id0Var4 = null;
                    } else {
                        id0Var4 = id0Var2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i8 != 0) {
                        ol5Var3 = null;
                    } else {
                        ol5Var3 = ol5Var;
                    }
                    if (i10 != 0) {
                        y28Var3 = null;
                    } else {
                        y28Var3 = y28Var;
                    }
                    if ((i3 & 14) != 4) {
                        z = false;
                    }
                    zE = z | qc5Var.e(l72Var2.ordinal());
                    objS = qc5Var.S();
                    l72Var = l72.c;
                    if (zE) {
                        obj = objS;
                        arrayList = new ArrayList();
                        i12 = 0;
                        while (i12 < list.size()) {
                            n52Var = (n52) list.get(i12);
                            int i15 = i12 + 1;
                            n52Var2 = (n52) jv2.Q(i15, list);
                            if (n52Var2 instanceof h52) {
                                h52Var = (h52) n52Var2;
                            } else {
                                h52Var = null;
                            }
                            if (h52Var != null) {
                                arrayListH = H(h52Var.a);
                            } else {
                                arrayListH = null;
                            }
                            if (l72Var2 == l72Var) {
                            }
                            arrayList.add(new rr9(n52Var, null));
                            i12 = i15;
                        }
                        qc5Var.o0(arrayList);
                        obj = arrayList;
                    } else {
                        obj = objS;
                        arrayList = new ArrayList();
                        i12 = 0;
                        while (i12 < list.size()) {
                            n52Var = (n52) list.get(i12);
                            int i16 = i12 + 1;
                            n52Var2 = (n52) jv2.Q(i16, list);
                            if (n52Var2 instanceof h52) {
                                h52Var = (h52) n52Var2;
                            } else {
                                h52Var = null;
                            }
                            if (h52Var != null) {
                                arrayListH = H(h52Var.a);
                            } else {
                                arrayListH = null;
                            }
                            if (l72Var2 == l72Var) {
                            }
                            arrayList.add(new rr9(n52Var, null));
                            i12 = i16;
                        }
                        qc5Var.o0(arrayList);
                        obj = arrayList;
                    }
                    obj = objS;
                    List list3 = (List) obj;
                    z23 z23VarK2 = xse.k(-1644728966, new oz1(list3, m72Var, g9cVar2, str4, id0Var4, function4, ol5Var3, y28Var3), qc5Var);
                    d = m72Var.h;
                    if (d != null) {
                        dDoubleValue = d.doubleValue();
                    } else if (l72Var2 == l72Var) {
                        dDoubleValue = 1.2d;
                    } else {
                        dDoubleValue = 1.25d;
                    }
                    jjf.a(a.a(Double.valueOf(dDoubleValue)), xse.k(-20154963, new gg(m72Var, list, list3, z23VarK2, 5), qc5Var), qc5Var, 56);
                    str3 = str4;
                    id0Var3 = id0Var4;
                    function3 = function4;
                    ol5Var2 = ol5Var3;
                    y28Var2 = y28Var3;
                } else {
                    qc5Var.Y();
                    y28Var2 = y28Var;
                    str3 = str2;
                    id0Var3 = id0Var2;
                    function3 = function2;
                    ol5Var2 = ol5Var;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new h62(list, m72Var, g9cVar, str3, id0Var3, function3, ol5Var2, y28Var2, i, i2);
                }
            }
            i3 |= 24576;
            id0Var2 = id0Var;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    function2 = function1;
                    if (qc5Var.i(function2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                i9 = 1572864;
                if (i8 == 0) {
                    i3 |= i9;
                } else if ((i & 1572864) == 0) {
                    if ((i & 2097152) == 0) {
                        zI = qc5Var.g(ol5Var);
                    } else {
                        zI = qc5Var.i(ol5Var);
                    }
                    if (zI) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 128;
                if (i10 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (qc5Var.i(y28Var)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                z = true;
                if ((i3 & 4793491) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (qc5Var.V(i3 & 1, z2)) {
                    if (i13 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i4 != 0) {
                        id0Var4 = null;
                    } else {
                        id0Var4 = id0Var2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i8 != 0) {
                        ol5Var3 = null;
                    } else {
                        ol5Var3 = ol5Var;
                    }
                    if (i10 != 0) {
                        y28Var3 = null;
                    } else {
                        y28Var3 = y28Var;
                    }
                    if ((i3 & 14) != 4) {
                        z = false;
                    }
                    zE = z | qc5Var.e(l72Var2.ordinal());
                    objS = qc5Var.S();
                    l72Var = l72.c;
                    if (zE) {
                        obj = objS;
                        arrayList = new ArrayList();
                        i12 = 0;
                        while (i12 < list.size()) {
                            n52Var = (n52) list.get(i12);
                            int i17 = i12 + 1;
                            n52Var2 = (n52) jv2.Q(i17, list);
                            if (n52Var2 instanceof h52) {
                                h52Var = (h52) n52Var2;
                            } else {
                                h52Var = null;
                            }
                            if (h52Var != null) {
                                arrayListH = H(h52Var.a);
                            } else {
                                arrayListH = null;
                            }
                            if (l72Var2 == l72Var) {
                            }
                            arrayList.add(new rr9(n52Var, null));
                            i12 = i17;
                        }
                        qc5Var.o0(arrayList);
                        obj = arrayList;
                    } else {
                        obj = objS;
                        arrayList = new ArrayList();
                        i12 = 0;
                        while (i12 < list.size()) {
                            n52Var = (n52) list.get(i12);
                            int i18 = i12 + 1;
                            n52Var2 = (n52) jv2.Q(i18, list);
                            if (n52Var2 instanceof h52) {
                                h52Var = (h52) n52Var2;
                            } else {
                                h52Var = null;
                            }
                            if (h52Var != null) {
                                arrayListH = H(h52Var.a);
                            } else {
                                arrayListH = null;
                            }
                            if (l72Var2 == l72Var) {
                            }
                            arrayList.add(new rr9(n52Var, null));
                            i12 = i18;
                        }
                        qc5Var.o0(arrayList);
                        obj = arrayList;
                    }
                    obj = objS;
                    List list4 = (List) obj;
                    z23 z23VarK3 = xse.k(-1644728966, new oz1(list4, m72Var, g9cVar2, str4, id0Var4, function4, ol5Var3, y28Var3), qc5Var);
                    d = m72Var.h;
                    if (d != null) {
                        dDoubleValue = d.doubleValue();
                    } else if (l72Var2 == l72Var) {
                        dDoubleValue = 1.2d;
                    } else {
                        dDoubleValue = 1.25d;
                    }
                    jjf.a(a.a(Double.valueOf(dDoubleValue)), xse.k(-20154963, new gg(m72Var, list, list4, z23VarK3, 5), qc5Var), qc5Var, 56);
                    str3 = str4;
                    id0Var3 = id0Var4;
                    function3 = function4;
                    ol5Var2 = ol5Var3;
                    y28Var2 = y28Var3;
                } else {
                    qc5Var.Y();
                    y28Var2 = y28Var;
                    str3 = str2;
                    id0Var3 = id0Var2;
                    function3 = function2;
                    ol5Var2 = ol5Var;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new h62(list, m72Var, g9cVar, str3, id0Var3, function3, ol5Var2, y28Var2, i, i2);
                }
            }
            i3 |= 196608;
            function2 = function1;
            i8 = i2 & 64;
            i9 = 1572864;
            if (i8 == 0) {
                i3 |= i9;
            } else if ((i & 1572864) == 0) {
                if ((i & 2097152) == 0) {
                    zI = qc5Var.g(ol5Var);
                } else {
                    zI = qc5Var.i(ol5Var);
                }
                if (zI) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
            i10 = i2 & 128;
            if (i10 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (qc5Var.i(y28Var)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            z = true;
            if ((i3 & 4793491) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (qc5Var.V(i3 & 1, z2)) {
                if (i13 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i4 != 0) {
                    id0Var4 = null;
                } else {
                    id0Var4 = id0Var2;
                }
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i8 != 0) {
                    ol5Var3 = null;
                } else {
                    ol5Var3 = ol5Var;
                }
                if (i10 != 0) {
                    y28Var3 = null;
                } else {
                    y28Var3 = y28Var;
                }
                if ((i3 & 14) != 4) {
                    z = false;
                }
                zE = z | qc5Var.e(l72Var2.ordinal());
                objS = qc5Var.S();
                l72Var = l72.c;
                if (zE) {
                    obj = objS;
                    arrayList = new ArrayList();
                    i12 = 0;
                    while (i12 < list.size()) {
                        n52Var = (n52) list.get(i12);
                        int i19 = i12 + 1;
                        n52Var2 = (n52) jv2.Q(i19, list);
                        if (n52Var2 instanceof h52) {
                            h52Var = (h52) n52Var2;
                        } else {
                            h52Var = null;
                        }
                        if (h52Var != null) {
                            arrayListH = H(h52Var.a);
                        } else {
                            arrayListH = null;
                        }
                        if (l72Var2 == l72Var) {
                        }
                        arrayList.add(new rr9(n52Var, null));
                        i12 = i19;
                    }
                    qc5Var.o0(arrayList);
                    obj = arrayList;
                } else {
                    obj = objS;
                    arrayList = new ArrayList();
                    i12 = 0;
                    while (i12 < list.size()) {
                        n52Var = (n52) list.get(i12);
                        int i110 = i12 + 1;
                        n52Var2 = (n52) jv2.Q(i110, list);
                        if (n52Var2 instanceof h52) {
                            h52Var = (h52) n52Var2;
                        } else {
                            h52Var = null;
                        }
                        if (h52Var != null) {
                            arrayListH = H(h52Var.a);
                        } else {
                            arrayListH = null;
                        }
                        if (l72Var2 == l72Var) {
                        }
                        arrayList.add(new rr9(n52Var, null));
                        i12 = i110;
                    }
                    qc5Var.o0(arrayList);
                    obj = arrayList;
                }
                obj = objS;
                List list5 = (List) obj;
                z23 z23VarK4 = xse.k(-1644728966, new oz1(list5, m72Var, g9cVar2, str4, id0Var4, function4, ol5Var3, y28Var3), qc5Var);
                d = m72Var.h;
                if (d != null) {
                    dDoubleValue = d.doubleValue();
                } else if (l72Var2 == l72Var) {
                    dDoubleValue = 1.2d;
                } else {
                    dDoubleValue = 1.25d;
                }
                jjf.a(a.a(Double.valueOf(dDoubleValue)), xse.k(-20154963, new gg(m72Var, list, list5, z23VarK4, 5), qc5Var), qc5Var, 56);
                str3 = str4;
                id0Var3 = id0Var4;
                function3 = function4;
                ol5Var2 = ol5Var3;
                y28Var2 = y28Var3;
            } else {
                qc5Var.Y();
                y28Var2 = y28Var;
                str3 = str2;
                id0Var3 = id0Var2;
                function3 = function2;
                ol5Var2 = ol5Var;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new h62(list, m72Var, g9cVar, str3, id0Var3, function3, ol5Var2, y28Var2, i, i2);
            }
        }
        i3 |= 3072;
        str2 = str;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                id0Var2 = id0Var;
                if (qc5Var.i(id0Var2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    function2 = function1;
                    if (qc5Var.i(function2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                i9 = 1572864;
                if (i8 == 0) {
                    i3 |= i9;
                } else if ((i & 1572864) == 0) {
                    if ((i & 2097152) == 0) {
                        zI = qc5Var.g(ol5Var);
                    } else {
                        zI = qc5Var.i(ol5Var);
                    }
                    if (zI) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 128;
                if (i10 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (qc5Var.i(y28Var)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                z = true;
                if ((i3 & 4793491) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (qc5Var.V(i3 & 1, z2)) {
                    if (i13 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i4 != 0) {
                        id0Var4 = null;
                    } else {
                        id0Var4 = id0Var2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i8 != 0) {
                        ol5Var3 = null;
                    } else {
                        ol5Var3 = ol5Var;
                    }
                    if (i10 != 0) {
                        y28Var3 = null;
                    } else {
                        y28Var3 = y28Var;
                    }
                    if ((i3 & 14) != 4) {
                        z = false;
                    }
                    zE = z | qc5Var.e(l72Var2.ordinal());
                    objS = qc5Var.S();
                    l72Var = l72.c;
                    if (zE) {
                        obj = objS;
                        arrayList = new ArrayList();
                        i12 = 0;
                        while (i12 < list.size()) {
                            n52Var = (n52) list.get(i12);
                            int i111 = i12 + 1;
                            n52Var2 = (n52) jv2.Q(i111, list);
                            if (n52Var2 instanceof h52) {
                                h52Var = (h52) n52Var2;
                            } else {
                                h52Var = null;
                            }
                            if (h52Var != null) {
                                arrayListH = H(h52Var.a);
                            } else {
                                arrayListH = null;
                            }
                            if (l72Var2 == l72Var) {
                            }
                            arrayList.add(new rr9(n52Var, null));
                            i12 = i111;
                        }
                        qc5Var.o0(arrayList);
                        obj = arrayList;
                    } else {
                        obj = objS;
                        arrayList = new ArrayList();
                        i12 = 0;
                        while (i12 < list.size()) {
                            n52Var = (n52) list.get(i12);
                            int i112 = i12 + 1;
                            n52Var2 = (n52) jv2.Q(i112, list);
                            if (n52Var2 instanceof h52) {
                                h52Var = (h52) n52Var2;
                            } else {
                                h52Var = null;
                            }
                            if (h52Var != null) {
                                arrayListH = H(h52Var.a);
                            } else {
                                arrayListH = null;
                            }
                            if (l72Var2 == l72Var) {
                            }
                            arrayList.add(new rr9(n52Var, null));
                            i12 = i112;
                        }
                        qc5Var.o0(arrayList);
                        obj = arrayList;
                    }
                    obj = objS;
                    List list6 = (List) obj;
                    z23 z23VarK5 = xse.k(-1644728966, new oz1(list6, m72Var, g9cVar2, str4, id0Var4, function4, ol5Var3, y28Var3), qc5Var);
                    d = m72Var.h;
                    if (d != null) {
                        dDoubleValue = d.doubleValue();
                    } else if (l72Var2 == l72Var) {
                        dDoubleValue = 1.2d;
                    } else {
                        dDoubleValue = 1.25d;
                    }
                    jjf.a(a.a(Double.valueOf(dDoubleValue)), xse.k(-20154963, new gg(m72Var, list, list6, z23VarK5, 5), qc5Var), qc5Var, 56);
                    str3 = str4;
                    id0Var3 = id0Var4;
                    function3 = function4;
                    ol5Var2 = ol5Var3;
                    y28Var2 = y28Var3;
                } else {
                    qc5Var.Y();
                    y28Var2 = y28Var;
                    str3 = str2;
                    id0Var3 = id0Var2;
                    function3 = function2;
                    ol5Var2 = ol5Var;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new h62(list, m72Var, g9cVar, str3, id0Var3, function3, ol5Var2, y28Var2, i, i2);
                }
            }
            i3 |= 196608;
            function2 = function1;
            i8 = i2 & 64;
            i9 = 1572864;
            if (i8 == 0) {
                i3 |= i9;
            } else if ((i & 1572864) == 0) {
                if ((i & 2097152) == 0) {
                    zI = qc5Var.g(ol5Var);
                } else {
                    zI = qc5Var.i(ol5Var);
                }
                if (zI) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
            i10 = i2 & 128;
            if (i10 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (qc5Var.i(y28Var)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            z = true;
            if ((i3 & 4793491) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (qc5Var.V(i3 & 1, z2)) {
                if (i13 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i4 != 0) {
                    id0Var4 = null;
                } else {
                    id0Var4 = id0Var2;
                }
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i8 != 0) {
                    ol5Var3 = null;
                } else {
                    ol5Var3 = ol5Var;
                }
                if (i10 != 0) {
                    y28Var3 = null;
                } else {
                    y28Var3 = y28Var;
                }
                if ((i3 & 14) != 4) {
                    z = false;
                }
                zE = z | qc5Var.e(l72Var2.ordinal());
                objS = qc5Var.S();
                l72Var = l72.c;
                if (zE) {
                    obj = objS;
                    arrayList = new ArrayList();
                    i12 = 0;
                    while (i12 < list.size()) {
                        n52Var = (n52) list.get(i12);
                        int i113 = i12 + 1;
                        n52Var2 = (n52) jv2.Q(i113, list);
                        if (n52Var2 instanceof h52) {
                            h52Var = (h52) n52Var2;
                        } else {
                            h52Var = null;
                        }
                        if (h52Var != null) {
                            arrayListH = H(h52Var.a);
                        } else {
                            arrayListH = null;
                        }
                        if (l72Var2 == l72Var) {
                        }
                        arrayList.add(new rr9(n52Var, null));
                        i12 = i113;
                    }
                    qc5Var.o0(arrayList);
                    obj = arrayList;
                } else {
                    obj = objS;
                    arrayList = new ArrayList();
                    i12 = 0;
                    while (i12 < list.size()) {
                        n52Var = (n52) list.get(i12);
                        int i114 = i12 + 1;
                        n52Var2 = (n52) jv2.Q(i114, list);
                        if (n52Var2 instanceof h52) {
                            h52Var = (h52) n52Var2;
                        } else {
                            h52Var = null;
                        }
                        if (h52Var != null) {
                            arrayListH = H(h52Var.a);
                        } else {
                            arrayListH = null;
                        }
                        if (l72Var2 == l72Var) {
                        }
                        arrayList.add(new rr9(n52Var, null));
                        i12 = i114;
                    }
                    qc5Var.o0(arrayList);
                    obj = arrayList;
                }
                obj = objS;
                List list7 = (List) obj;
                z23 z23VarK6 = xse.k(-1644728966, new oz1(list7, m72Var, g9cVar2, str4, id0Var4, function4, ol5Var3, y28Var3), qc5Var);
                d = m72Var.h;
                if (d != null) {
                    dDoubleValue = d.doubleValue();
                } else if (l72Var2 == l72Var) {
                    dDoubleValue = 1.2d;
                } else {
                    dDoubleValue = 1.25d;
                }
                jjf.a(a.a(Double.valueOf(dDoubleValue)), xse.k(-20154963, new gg(m72Var, list, list7, z23VarK6, 5), qc5Var), qc5Var, 56);
                str3 = str4;
                id0Var3 = id0Var4;
                function3 = function4;
                ol5Var2 = ol5Var3;
                y28Var2 = y28Var3;
            } else {
                qc5Var.Y();
                y28Var2 = y28Var;
                str3 = str2;
                id0Var3 = id0Var2;
                function3 = function2;
                ol5Var2 = ol5Var;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new h62(list, m72Var, g9cVar, str3, id0Var3, function3, ol5Var2, y28Var2, i, i2);
            }
        }
        i3 |= 24576;
        id0Var2 = id0Var;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                function2 = function1;
                if (qc5Var.i(function2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            i8 = i2 & 64;
            i9 = 1572864;
            if (i8 == 0) {
                i3 |= i9;
            } else if ((i & 1572864) == 0) {
                if ((i & 2097152) == 0) {
                    zI = qc5Var.g(ol5Var);
                } else {
                    zI = qc5Var.i(ol5Var);
                }
                if (zI) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
            i10 = i2 & 128;
            if (i10 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (qc5Var.i(y28Var)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            z = true;
            if ((i3 & 4793491) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (qc5Var.V(i3 & 1, z2)) {
                if (i13 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i4 != 0) {
                    id0Var4 = null;
                } else {
                    id0Var4 = id0Var2;
                }
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i8 != 0) {
                    ol5Var3 = null;
                } else {
                    ol5Var3 = ol5Var;
                }
                if (i10 != 0) {
                    y28Var3 = null;
                } else {
                    y28Var3 = y28Var;
                }
                if ((i3 & 14) != 4) {
                    z = false;
                }
                zE = z | qc5Var.e(l72Var2.ordinal());
                objS = qc5Var.S();
                l72Var = l72.c;
                if (zE) {
                    obj = objS;
                    arrayList = new ArrayList();
                    i12 = 0;
                    while (i12 < list.size()) {
                        n52Var = (n52) list.get(i12);
                        int i115 = i12 + 1;
                        n52Var2 = (n52) jv2.Q(i115, list);
                        if (n52Var2 instanceof h52) {
                            h52Var = (h52) n52Var2;
                        } else {
                            h52Var = null;
                        }
                        if (h52Var != null) {
                            arrayListH = H(h52Var.a);
                        } else {
                            arrayListH = null;
                        }
                        if (l72Var2 == l72Var) {
                        }
                        arrayList.add(new rr9(n52Var, null));
                        i12 = i115;
                    }
                    qc5Var.o0(arrayList);
                    obj = arrayList;
                } else {
                    obj = objS;
                    arrayList = new ArrayList();
                    i12 = 0;
                    while (i12 < list.size()) {
                        n52Var = (n52) list.get(i12);
                        int i116 = i12 + 1;
                        n52Var2 = (n52) jv2.Q(i116, list);
                        if (n52Var2 instanceof h52) {
                            h52Var = (h52) n52Var2;
                        } else {
                            h52Var = null;
                        }
                        if (h52Var != null) {
                            arrayListH = H(h52Var.a);
                        } else {
                            arrayListH = null;
                        }
                        if (l72Var2 == l72Var) {
                        }
                        arrayList.add(new rr9(n52Var, null));
                        i12 = i116;
                    }
                    qc5Var.o0(arrayList);
                    obj = arrayList;
                }
                obj = objS;
                List list8 = (List) obj;
                z23 z23VarK7 = xse.k(-1644728966, new oz1(list8, m72Var, g9cVar2, str4, id0Var4, function4, ol5Var3, y28Var3), qc5Var);
                d = m72Var.h;
                if (d != null) {
                    dDoubleValue = d.doubleValue();
                } else if (l72Var2 == l72Var) {
                    dDoubleValue = 1.2d;
                } else {
                    dDoubleValue = 1.25d;
                }
                jjf.a(a.a(Double.valueOf(dDoubleValue)), xse.k(-20154963, new gg(m72Var, list, list8, z23VarK7, 5), qc5Var), qc5Var, 56);
                str3 = str4;
                id0Var3 = id0Var4;
                function3 = function4;
                ol5Var2 = ol5Var3;
                y28Var2 = y28Var3;
            } else {
                qc5Var.Y();
                y28Var2 = y28Var;
                str3 = str2;
                id0Var3 = id0Var2;
                function3 = function2;
                ol5Var2 = ol5Var;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new h62(list, m72Var, g9cVar, str3, id0Var3, function3, ol5Var2, y28Var2, i, i2);
            }
        }
        i3 |= 196608;
        function2 = function1;
        i8 = i2 & 64;
        i9 = 1572864;
        if (i8 == 0) {
            i3 |= i9;
        } else if ((i & 1572864) == 0) {
            if ((i & 2097152) == 0) {
                zI = qc5Var.g(ol5Var);
            } else {
                zI = qc5Var.i(ol5Var);
            }
            if (zI) {
                i9 = 1048576;
            } else {
                i9 = 524288;
            }
            i3 |= i9;
        }
        i10 = i2 & 128;
        if (i10 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (qc5Var.i(y28Var)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i3 |= i11;
        }
        z = true;
        if ((i3 & 4793491) != 4793490) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (qc5Var.V(i3 & 1, z2)) {
            if (i13 != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            if (i4 != 0) {
                id0Var4 = null;
            } else {
                id0Var4 = id0Var2;
            }
            if (i6 != 0) {
                function4 = null;
            } else {
                function4 = function2;
            }
            if (i8 != 0) {
                ol5Var3 = null;
            } else {
                ol5Var3 = ol5Var;
            }
            if (i10 != 0) {
                y28Var3 = null;
            } else {
                y28Var3 = y28Var;
            }
            if ((i3 & 14) != 4) {
                z = false;
            }
            zE = z | qc5Var.e(l72Var2.ordinal());
            objS = qc5Var.S();
            l72Var = l72.c;
            if (zE) {
                obj = objS;
                arrayList = new ArrayList();
                i12 = 0;
                while (i12 < list.size()) {
                    n52Var = (n52) list.get(i12);
                    int i117 = i12 + 1;
                    n52Var2 = (n52) jv2.Q(i117, list);
                    if (n52Var2 instanceof h52) {
                        h52Var = (h52) n52Var2;
                    } else {
                        h52Var = null;
                    }
                    if (h52Var != null) {
                        arrayListH = H(h52Var.a);
                    } else {
                        arrayListH = null;
                    }
                    if (l72Var2 == l72Var) {
                    }
                    arrayList.add(new rr9(n52Var, null));
                    i12 = i117;
                }
                qc5Var.o0(arrayList);
                obj = arrayList;
            } else {
                obj = objS;
                arrayList = new ArrayList();
                i12 = 0;
                while (i12 < list.size()) {
                    n52Var = (n52) list.get(i12);
                    int i118 = i12 + 1;
                    n52Var2 = (n52) jv2.Q(i118, list);
                    if (n52Var2 instanceof h52) {
                        h52Var = (h52) n52Var2;
                    } else {
                        h52Var = null;
                    }
                    if (h52Var != null) {
                        arrayListH = H(h52Var.a);
                    } else {
                        arrayListH = null;
                    }
                    if (l72Var2 == l72Var) {
                    }
                    arrayList.add(new rr9(n52Var, null));
                    i12 = i118;
                }
                qc5Var.o0(arrayList);
                obj = arrayList;
            }
            obj = objS;
            List list9 = (List) obj;
            z23 z23VarK8 = xse.k(-1644728966, new oz1(list9, m72Var, g9cVar2, str4, id0Var4, function4, ol5Var3, y28Var3), qc5Var);
            d = m72Var.h;
            if (d != null) {
                dDoubleValue = d.doubleValue();
            } else if (l72Var2 == l72Var) {
                dDoubleValue = 1.2d;
            } else {
                dDoubleValue = 1.25d;
            }
            jjf.a(a.a(Double.valueOf(dDoubleValue)), xse.k(-20154963, new gg(m72Var, list, list9, z23VarK8, 5), qc5Var), qc5Var, 56);
            str3 = str4;
            id0Var3 = id0Var4;
            function3 = function4;
            ol5Var2 = ol5Var3;
            y28Var2 = y28Var3;
        } else {
            qc5Var.Y();
            y28Var2 = y28Var;
            str3 = str2;
            id0Var3 = id0Var2;
            function3 = function2;
            ol5Var2 = ol5Var;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new h62(list, m72Var, g9cVar, str3, id0Var3, function3, ol5Var2, y28Var2, i, i2);
        }
    }

    public static final void f(List list, Function1 function1, nx1 nx1Var, boolean z, p52 p52Var, g9c g9cVar, y28 y28Var, Composer composer, int i) {
        List list2;
        boolean z2;
        List listV0;
        Integer num;
        Set set = nx1Var.a;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(796617970);
        int i2 = (qc5Var.g(list) ? 4 : 2) | i | (qc5Var.i(function1) ? 32 : 16) | (qc5Var.g(nx1Var) ? 256 : 128);
        if ((i & 3072) == 0) {
            i2 |= qc5Var.h(z) ? 2048 : 1024;
        }
        int i3 = i2 | (qc5Var.g(p52Var) ? 16384 : 8192);
        if ((196608 & i) == 0) {
            i3 |= qc5Var.i(g9cVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= qc5Var.i(y28Var) ? 1048576 : 524288;
        }
        if (qc5Var.V(i3 & 1, (599187 & i3) != 599186)) {
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = j.f(fn4.a);
                qc5Var.o0(objS);
            }
            y68 y68Var = (y68) objS;
            Set setE = q2b.e((Set) y68Var.getValue(), set);
            int iNextIndex = -1;
            if (p52Var.j) {
                if (z) {
                    ListIterator listIterator = list.listIterator(list.size());
                    while (listIterator.hasPrevious()) {
                        if (!((o52) listIterator.previous()).d) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    }
                } else {
                    Iterator it = list.iterator();
                    int i4 = 0;
                    while (it.hasNext()) {
                        if (!((o52) it.next()).d) {
                            iNextIndex = i4;
                            break;
                        }
                        i4++;
                    }
                }
            }
            boolean z3 = (!nx1Var.b && set.isEmpty() && setE.isEmpty()) ? false : true;
            if (nx1Var.c.isEmpty()) {
                if (!list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            o52 o52Var = (o52) it2.next();
                            Iterator it3 = it2;
                            if (o52Var.d && o52Var.e == null && (num = o52Var.f) != null && (set.contains(num) || setE.contains(num))) {
                                z2 = true;
                            } else {
                                it2 = it3;
                            }
                        }
                    }
                }
                z2 = false;
            } else {
                z2 = true;
            }
            int i5 = i3;
            int i6 = iNextIndex;
            s62 s62Var = new s62(list, z2, z3, i6, function1, p52Var, g9cVar, y28Var, nx1Var, setE, y68Var);
            list2 = list;
            z23 z23VarK = xse.k(1023581370, s62Var, qc5Var);
            if (z) {
                Integer numValueOf = Integer.valueOf(i6);
                if (i6 < 0) {
                    numValueOf = null;
                }
                List listO = kv2.o(numValueOf);
                sa6 sa6VarJ = kv2.j(list2);
                ArrayList arrayList = new ArrayList();
                Iterator it4 = sa6VarJ.iterator();
                while (((ra6) it4).d) {
                    Object next = ((xp1) it4).next();
                    int iIntValue = ((Number) next).intValue();
                    if (iIntValue != i6 && !((o52) list2.get(iIntValue)).d) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayListE0 = jv2.e0(listO, arrayList);
                sa6 sa6VarJ2 = kv2.j(list2);
                ArrayList arrayList2 = new ArrayList();
                Iterator it5 = sa6VarJ2.iterator();
                while (((ra6) it5).d) {
                    Object next2 = ((xp1) it5).next();
                    if (((o52) list2.get(((Number) next2).intValue())).d) {
                        arrayList2.add(next2);
                    }
                }
                listV0 = jv2.e0(arrayListE0, arrayList2);
            } else {
                listV0 = jv2.v0(kv2.j(list2));
            }
            List list3 = listV0;
            double d = p52Var.a;
            boolean zC = qc5Var.c(d) | ((i5 & 7168) == 2048) | ((57344 & i5) == 16384) | qc5Var.i(list3);
            Object objS2 = qc5Var.S();
            if (zC || objS2 == j48Var) {
                a72 a72Var = new a72(d, z, p52Var, list3);
                qc5Var.o0(a72Var);
                objS2 = a72Var;
            }
            js7 js7Var = (js7) objS2;
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, r08.b);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, js7Var);
            bjf.j(l43.e, qc5Var, gx8VarM);
            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
            bjf.i(qc5Var, l43.h);
            bjf.j(l43.d, qc5Var, modifierF);
            hh3.u(6, z23VarK, qc5Var, true);
        } else {
            list2 = list;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new gv1(list2, function1, nx1Var, z, p52Var, g9cVar, y28Var, i);
        }
    }

    public static final void g(String str, double d, boolean z, g9c g9cVar, ol5 ol5Var, y28 y28Var, ma5 ma5Var, Composer composer, int i) {
        int i2;
        boolean z2;
        g9c g9cVar2;
        qc5 qc5Var;
        str.getClass();
        ol5Var.getClass();
        ma5Var.getClass();
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-830753387);
        if ((i & 6) == 0) {
            i2 = (qc5Var2.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var2.c(d) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            z2 = z;
            i2 |= qc5Var2.h(z2) ? 256 : 128;
        } else {
            z2 = z;
        }
        if ((i & 3072) == 0) {
            g9cVar2 = g9cVar;
            i2 |= qc5Var2.i(g9cVar2) ? 2048 : 1024;
        } else {
            g9cVar2 = g9cVar;
        }
        if ((i & 24576) == 0) {
            i2 |= (i & 32768) == 0 ? qc5Var2.g(ol5Var) : qc5Var2.i(ol5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= qc5Var2.i(y28Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= qc5Var2.i(ma5Var) ? 1048576 : 524288;
        }
        if (qc5Var2.V(i2 & 1, (599187 & i2) != 599186)) {
            o52 o52Var = new o52((String) null, str, str, false, (ks1) null, 48);
            p52 p52VarA = p52.a(p52.k, 0.0d, 0.0d, z2, false, 767);
            p52 p52VarA2 = p52.a(p52VarA, p52VarA.c * d, p52VarA.f * d, false, false, 987);
            boolean z3 = ((57344 & i2) == 16384 || ((i2 & 32768) != 0 && qc5Var2.i(ol5Var))) | ((i2 & 3670016) == 1048576);
            Object objS = qc5Var2.S();
            if (z3 || objS == s43.a) {
                objS = new cy1(ol5Var, ma5Var, 2);
                qc5Var2.o0(objS);
            }
            qc5Var = qc5Var2;
            s(o52Var, false, false, false, true, p52VarA2, g9cVar2, y28Var, (ma5) objS, m8b.d(r08.b, 1.0f), qc5Var, ((i2 << 9) & 3670016) | 805334448 | ((i2 << 6) & 29360128), 0);
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new be2(str, d, z, g9cVar, ol5Var, y28Var, ma5Var, i);
        }
    }

    public static final void h(final double d, final int i, long j, Composer composer) {
        int i2;
        long j2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-188029394);
        if ((i & 6) == 0) {
            i2 = (qc5Var.c(d) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | (qc5Var.f(j) ? 32 : 16);
        if (qc5Var.V(i3 & 1, (i3 & 19) != 18)) {
            j2 = j;
            w50.a.c("checkmark", m8b.l(r08.b, (float) d), j2, qc5Var, ((i3 << 3) & 896) | 24582);
        } else {
            j2 = j;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            final long j3 = j2;
            sm9VarU.d = new bb5() { // from class: v62
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iH = bc3.h(i | 1);
                    e72.h(d, iH, j3, (Composer) obj);
                    return iic.a;
                }
            };
        }
    }

    public static final void i(String str, String str2, m72 m72Var, g9c g9cVar, ol5 ol5Var, y28 y28Var, Composer composer, int i) {
        int i2;
        y68 y68Var;
        y68 y68Var2;
        i6c i6cVarA;
        m72 m72Var2 = m72Var;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(952313357);
        if ((i & 6) == 0) {
            i2 = (qc5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.g(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? qc5Var.g(m72Var2) : qc5Var.i(m72Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var.i(g9cVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (i & 32768) == 0 ? qc5Var.g(ol5Var) : qc5Var.i(ol5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= qc5Var.i(y28Var) ? 131072 : 65536;
        }
        int i3 = i2;
        if (qc5Var.V(i3 & 1, (i3 & 74899) != 74898)) {
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = j.f(Boolean.FALSE);
                qc5Var.o0(objS);
            }
            y68 y68Var3 = (y68) objS;
            Object objS2 = qc5Var.S();
            if (objS2 == j48Var) {
                objS2 = j.f(0);
                qc5Var.o0(objS2);
            }
            y68 y68Var4 = (y68) objS2;
            f05 f05VarA = A(y28Var);
            Integer numValueOf = Integer.valueOf(((Number) y68Var4.getValue()).intValue());
            Object objS3 = qc5Var.S();
            jf3 jf3Var = null;
            if (objS3 == j48Var) {
                objS3 = new gk1(y68Var4, y68Var3, jf3Var, 11);
                qc5Var.o0(objS3);
            }
            xze.f((bb5) objS3, qc5Var, numValueOf);
            gt2 gt2Var = (gt2) qc5Var.k(h63.e);
            long jE = E(g9cVar, "textSecondary", qv2.c, J(qc5Var));
            Set set = v42.a;
            boolean z = str2 == null || v42.a.contains(str2);
            r08 r08Var = r08.b;
            Modifier modifierA = acf.a(m8b.d(r08Var, 1.0f), q1a.b(12.0f));
            boolean z2 = m72Var2.j;
            double d = m72Var2.c;
            Modifier modifierK = xbf.k(dmd.b(modifierA, B(z2, m72Var2.g, g9cVar, J(qc5Var), y28Var, qc5Var, (i3 >> 3) & 58240), cjf.a), 12.0f, 10.0f, 12.0f, 12.0f);
            iw2 iw2VarA = hw2.a(new z30(8.0f, true, new oq3(14)), mm5.A1, qc5Var, 6);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierK);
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
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            nr nrVar3 = l43.g;
            bjf.j(nrVar3, qc5Var, numValueOf2);
            e43 e43Var = l43.h;
            bjf.i(qc5Var, e43Var);
            nr nrVar4 = l43.d;
            bjf.j(nrVar4, qc5Var, modifierF);
            Modifier modifierD = m8b.d(r08Var, 1.0f);
            z1a z1aVarA = y1a.a(kjd.a, mm5.y1, qc5Var, 48);
            int iHashCode2 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM2 = qc5Var.m();
            Modifier modifierF2 = gjf.f(qc5Var, modifierD);
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(nrVar, qc5Var, z1aVarA);
            bjf.j(nrVar2, qc5Var, gx8VarM2);
            ih1.o(iHashCode2, qc5Var, nrVar3, qc5Var, e43Var);
            bjf.j(nrVar4, qc5Var, modifierF2);
            c5c.d(str2 == null ? "text" : str2, xbf.l(new bx6(1.0f, true), 0.0f, 0.0f, 12.0f, 0.0f, 11), 0L, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, G(m72Var2.b * 13.0d, null, jE, 0.0d, qc5Var, 0, 10), qc5Var, 0, 24960, 110588);
            Modifier modifierL = m8b.l(r08Var, 14.0f);
            fs0 fs0Var = mm5.a;
            js7 js7VarC = my0.c(fs0Var, false);
            int iHashCode3 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM3 = qc5Var.m();
            Modifier modifierF3 = gjf.f(qc5Var, modifierL);
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(nrVar, qc5Var, js7VarC);
            bjf.j(nrVar2, qc5Var, gx8VarM3);
            ih1.o(iHashCode3, qc5Var, nrVar3, qc5Var, e43Var);
            bjf.j(nrVar4, qc5Var, modifierF3);
            Modifier modifierH = naf.h(new l8b(44.0f, 44.0f, 44.0f, 44.0f, false), -3.0f, 5.0f);
            Object objS4 = qc5Var.S();
            if (objS4 == j48Var) {
                y68Var = y68Var3;
                objS4 = new gq(y68Var, 13);
                qc5Var.o0(objS4);
            } else {
                y68Var = y68Var3;
            }
            Modifier modifierB = sta.b(modifierH, false, (Function1) objS4);
            r28 r28Var = y28Var != null ? (r28) y28Var.a.get("press-scale") : null;
            pn5 pn5Var = pn5.b;
            int i4 = i3 & 14;
            boolean zI = (i4 == 4) | qc5Var.i(gt2Var) | ((i3 & 57344) == 16384 || ((i3 & 32768) != 0 && qc5Var.i(ol5Var)));
            Object objS5 = qc5Var.S();
            if (zI || objS5 == j48Var) {
                y68 y68Var5 = y68Var;
                vs0 vs0Var = new vs0(gt2Var, str, ol5Var, y68Var5, y68Var4);
                y68Var2 = y68Var5;
                qc5Var.o0(vs0Var);
                objS5 = vs0Var;
            } else {
                y68Var2 = y68Var;
            }
            Modifier modifierB2 = mx1.B(modifierB, r28Var, pn5Var, false, null, null, (ma5) objS5, qc5Var, 28);
            js7 js7VarC2 = my0.c(fs0Var, false);
            int iHashCode4 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM4 = qc5Var.m();
            Modifier modifierF4 = gjf.f(qc5Var, modifierB2);
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(nrVar, qc5Var, js7VarC2);
            bjf.j(nrVar2, qc5Var, gx8VarM4);
            ih1.o(iHashCode4, qc5Var, r5, qc5Var, r7);
            bjf.j(r6, qc5Var, modifierF4);
            Modifier modifierL2 = m8b.l(xbf.l(r08Var, 18.0f, 10.0f, 0.0f, 0.0f, 12), 14.0f);
            js7 js7VarC3 = my0.c(mm5.e, false);
            int iHashCode5 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM5 = qc5Var.m();
            Modifier modifierF5 = gjf.f(qc5Var, modifierL2);
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(nrVar, qc5Var, js7VarC3);
            bjf.j(nrVar2, qc5Var, gx8VarM5);
            ih1.o(iHashCode5, qc5Var, nrVar3, qc5Var, e43Var);
            bjf.j(nrVar4, qc5Var, modifierF5);
            Boolean bool = (Boolean) y68Var2.getValue();
            bool.getClass();
            llf.b(bool, null, f05VarA, "copy-state", xse.k(175525560, new u42(jE, 3), qc5Var), qc5Var, 27648, 2);
            qc5Var.q(true);
            qc5Var.q(true);
            qc5Var.q(true);
            qc5Var.q(true);
            if (z) {
                qc5Var.e0(-1940976173);
                m72Var2 = m72Var;
                i6cVarA = G(m72Var2.c, null, E(g9cVar, "textPrimary", qv2.b, J(qc5Var)), ((Number) qc5Var.k(a)).doubleValue() * d, qc5Var, 0, 2);
                qc5Var.q(false);
            } else {
                m72Var2 = m72Var;
                qc5Var.e0(-1940668002);
                double d2 = (13.5d * d) / 16.0d;
                long jE2 = E(g9cVar, "textPrimary", qv2.b, J(qc5Var));
                tz8 tz8Var = tz8.a;
                i6cVarA = i6c.a(G(d2, null, jE2, 3.0d + (1.2d * d2), qc5Var, 0, 2), 0L, 0L, null, w55.c, null, 0L, 0, 0L, null, null, 16777183);
                qc5Var.q(false);
            }
            c5c.d(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, i6cVarA, qc5Var, i4, 0, 131070);
            qc5Var = qc5Var;
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new v50(str, str2, m72Var2, g9cVar, ol5Var, y28Var, i);
        }
    }

    public static final void j(ArrayList arrayList, z23 z23Var, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1908336709);
        int i2 = (qc5Var.g(arrayList) ? 4 : 2) | i;
        int i3 = 1;
        if (qc5Var.V(i2 & 1, (i2 & 19) != 18)) {
            boolean z = (i2 & 14) == 4;
            Object objS = qc5Var.S();
            if (z || objS == s43.a) {
                objS = new im1(arrayList, i3);
                qc5Var.o0(objS);
            }
            js7 js7Var = (js7) objS;
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, r08.b);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, js7Var);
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
            sm9VarU.d = new yl1(arrayList, z23Var, i, 16);
        }
    }

    public static final void k(List list, m72 m72Var, g9c g9cVar, String str, Function1 function1, Composer composer, int i) {
        int i2;
        ds0 ds0Var = mm5.A1;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1133925788);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(list) : qc5Var.i(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var.g(m72Var) : qc5Var.i(m72Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.i(g9cVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var.g(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var.i(function1) ? 16384 : 8192;
        }
        if (qc5Var.V(i2 & 1, (i2 & 9363) != 9362)) {
            double d = m72Var.b * 13.0d;
            w65 w65Var = w65.b;
            w65 w65Var2 = w65.c;
            long jE = E(g9cVar, "textSecondary", qv2.c, J(qc5Var));
            Set set = v42.a;
            n32 n32Var = new n32(d, w65Var, w65Var2, jE, new qv2(v42.c(g9cVar, J(qc5Var))));
            n32 n32Var2 = new n32(m72Var.c, w65Var, m72Var.d, E(g9cVar, "textPrimary", qv2.b, J(qc5Var)), new qv2(v42.c(g9cVar, J(qc5Var))));
            iw2 iw2VarA = hw2.a(new z30(10.0f, true, new oq3(14)), ds0Var, qc5Var, 6);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            r08 r08Var = r08.b;
            Modifier modifierF = gjf.f(qc5Var, r08Var);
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
            qc5Var.e0(-2106607890);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                lr8 lr8Var = (lr8) it.next();
                String str2 = (String) lr8Var.a;
                String str3 = (String) lr8Var.b;
                iw2 iw2VarA2 = hw2.a(new z30(2.0f, true, new oq3(14)), ds0Var, qc5Var, 6);
                int iHashCode2 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM2 = qc5Var.m();
                Modifier modifierF2 = gjf.f(qc5Var, r08Var);
                m43.r.getClass();
                f63 f63Var2 = l43.b;
                qc5Var.i0();
                ds0 ds0Var2 = ds0Var;
                if (qc5Var.S) {
                    qc5Var.l(f63Var2);
                } else {
                    qc5Var.r0();
                }
                bjf.j(l43.f, qc5Var, iw2VarA2);
                bjf.j(l43.e, qc5Var, gx8VarM2);
                bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode2));
                bjf.i(qc5Var, l43.h);
                bjf.j(l43.d, qc5Var, modifierF2);
                int i3 = (i2 >> 3) & 8064;
                n32 n32Var3 = n32Var;
                q(str2, n32Var3, str, function1, 0, 0, false, qc5Var, i3, 112);
                q(str3, n32Var2, str, function1, 0, 0, false, qc5Var, i3, 112);
                qc5Var.q(true);
                r08Var = r08Var;
                ds0Var = ds0Var2;
                n32Var = n32Var3;
            }
            qc5Var.q(false);
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new lv0(list, m72Var, g9cVar, str, function1, i);
        }
    }

    public static final void l(final String str, final double d, final double d2, final long j, Composer composer, final int i) {
        sm9 sm9VarU;
        bb5 bb5Var;
        String strG;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-242840873);
        int i2 = i | (qc5Var.g(str) ? 4 : 2) | (qc5Var.c(d) ? 32 : 16) | (qc5Var.c(d2) ? 256 : 128) | (qc5Var.f(j) ? 2048 : 1024);
        if (qc5Var.V(i2 & 1, (i2 & 1171) != 1170)) {
            if (str != null) {
                w50 w50Var = w50.a;
                strG = w50.g(str);
            } else {
                strG = null;
            }
            if (strG == null) {
                sm9VarU = qc5Var.u();
                if (sm9VarU == null) {
                    return;
                }
                final int i3 = 0;
                bb5Var = new bb5(str, d, d2, j, i, i3) { // from class: r62
                    public final /* synthetic */ int a;
                    public final /* synthetic */ String b;
                    public final /* synthetic */ double c;
                    public final /* synthetic */ double d;
                    public final /* synthetic */ long e;

                    {
                        this.a = i3;
                    }

                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        int i4 = this.a;
                        iic iicVar = iic.a;
                        switch (i4) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iH = bc3.h(1);
                                e72.l(this.b, this.c, this.d, this.e, (Composer) obj, iH);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iH2 = bc3.h(1);
                                e72.l(this.b, this.c, this.d, this.e, (Composer) obj, iH2);
                                break;
                        }
                        return iicVar;
                    }
                };
            } else {
                Modifier modifierF = m8b.f(r08.b, (float) (((Number) qc5Var.k(a)).doubleValue() * d2));
                js7 js7VarC = my0.c(mm5.e, false);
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
                w(str, d, j, null, qc5Var, (i2 & 126) | ((i2 >> 3) & 896), 8);
                qc5Var.q(true);
            }
            sm9VarU.d = bb5Var;
        }
        qc5Var.Y();
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            final int i4 = 1;
            bb5Var = new bb5(str, d, d2, j, i, i4) { // from class: r62
                public final /* synthetic */ int a;
                public final /* synthetic */ String b;
                public final /* synthetic */ double c;
                public final /* synthetic */ double d;
                public final /* synthetic */ long e;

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
                            int iH = bc3.h(1);
                            e72.l(this.b, this.c, this.d, this.e, (Composer) obj, iH);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iH2 = bc3.h(1);
                            e72.l(this.b, this.c, this.d, this.e, (Composer) obj, iH2);
                            break;
                    }
                    return iicVar;
                }
            };
            sm9VarU.d = bb5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:90:0x01af  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x01bb  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void m(final ug2 ug2Var, final m72 m72Var, final g9c g9cVar, final String str, ol5 ol5Var, y28 y28Var, ma5 ma5Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var;
        boolean z;
        ol5 ol5Var2;
        boolean z2;
        boolean z3;
        Object objS;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(1016514848);
        if ((i & 6) == 0) {
            i2 = (qc5Var2.i(ug2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var2.g(m72Var) : qc5Var2.i(m72Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var2.i(g9cVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var2.g(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (i & 32768) == 0 ? qc5Var2.g(ol5Var) : qc5Var2.i(ol5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= qc5Var2.i(y28Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= qc5Var2.i(ma5Var) ? 1048576 : 524288;
        }
        if (qc5Var2.V(i2 & 1, (599187 & i2) != 599186)) {
            final boolean zJ = J(qc5Var2);
            Set set = v42.a;
            final long jC = v42.c(g9cVar, zJ);
            final long jE = E(g9cVar, "textPrimary", qv2.b, zJ);
            final long jE2 = E(g9cVar, "textSecondary", qv2.c, zJ);
            kp9 kp9Var = g62.d;
            String strG = x7f.g(ug2Var.b);
            String str2 = x7f.f(ug2Var.c).a;
            int i3 = i2;
            long jB = B(m72Var.j, E(g9cVar, "surfaceCard", qv2.e, zJ), g9cVar, zJ, y28Var, qc5Var2, (i2 & 896) | ((i2 >> 3) & 57344));
            es0 es0Var = mm5.y1;
            Modifier modifierB = dmd.b(acf.a(m8b.b(m8b.d(r08.b, 1.0f), 0.0f, 45.0f, 1), q1a.b(14.0f)), jB, cjf.a);
            boolean zG = qc5Var2.g(strG) | qc5Var2.g(str2);
            Object objS2 = qc5Var2.S();
            j48 j48Var = s43.a;
            if (zG || objS2 == j48Var) {
                z = false;
                objS2 = new o62(strG, str2, 0 == true ? 1 : 0);
                qc5Var2.o0(objS2);
            } else {
                z = false;
            }
            Modifier modifierB2 = sta.b(modifierB, z, (Function1) objS2);
            r28 r28Var = y28Var != null ? (r28) y28Var.a.get("press-dim") : null;
            qn5 qn5Var = new qn5(14.0d, 14.0d, 14.0d, 14.0d);
            boolean z4 = z;
            wz1 wz1VarZ = mx1.z(g9cVar, jB, y28Var != null ? (r28) y28Var.a.get("press-scale") : null, null, zJ, 4);
            if ((i3 & 57344) != 16384) {
                if ((i3 & 32768) != 0) {
                    ol5Var2 = ol5Var;
                    if (qc5Var2.i(ol5Var2)) {
                    }
                    if ((i3 & 3670016) == 1048576) {
                        z4 = true;
                    }
                    z3 = z2 | z4;
                    objS = qc5Var2.S();
                    if (z3 == 0 || objS == j48Var) {
                        objS = new cy1(ol5Var2, ma5Var, 1);
                        qc5Var2.o0(objS);
                    }
                    qc5Var = qc5Var2;
                    t(es0Var, xbf.i(mx1.B(modifierB2, r28Var, qn5Var, false, null, wz1VarZ, (ma5) objS, qc5Var2, 12), 13.0f, 4.0f), xse.k(-892753220, new bb5() { // from class: p62
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            double d = m72Var.b;
                            Composer composer2 = (Composer) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            qc5 qc5Var3 = (qc5) composer2;
                            if (qc5Var3.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                                ug2 ug2Var2 = ug2Var;
                                String str3 = ug2Var2.b;
                                w65 w65Var = w65.b;
                                w65 w65Var2 = w65.c;
                                long j = jC;
                                n32 n32Var = new n32(d * 15.0d, w65Var, w65Var2, jE2, new qv2(j));
                                String str4 = str;
                                e72.q(str3, n32Var, str4, null, 0, 1, false, qc5Var3, 199680, 80);
                                z1a z1aVarA = y1a.a(new z30(4.0f, true, new oq3(14)), mm5.y1, qc5Var3, 54);
                                int iHashCode = Long.hashCode(qc5Var3.T);
                                gx8 gx8VarM = qc5Var3.m();
                                r08 r08Var = r08.b;
                                Modifier modifierF = gjf.f(qc5Var3, r08Var);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var3.i0();
                                if (qc5Var3.S) {
                                    qc5Var3.l(f63Var);
                                } else {
                                    qc5Var3.r0();
                                }
                                nr nrVar = l43.f;
                                bjf.j(nrVar, qc5Var3, z1aVarA);
                                nr nrVar2 = l43.e;
                                bjf.j(nrVar2, qc5Var3, gx8VarM);
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                nr nrVar3 = l43.g;
                                bjf.j(nrVar3, qc5Var3, numValueOf);
                                e43 e43Var = l43.h;
                                bjf.i(qc5Var3, e43Var);
                                nr nrVar4 = l43.d;
                                bjf.j(nrVar4, qc5Var3, modifierF);
                                bx6 bx6Var = new bx6(1.0f, false);
                                js7 js7VarC = my0.c(mm5.a, false);
                                int iHashCode2 = Long.hashCode(qc5Var3.T);
                                gx8 gx8VarM2 = qc5Var3.m();
                                Modifier modifierF2 = gjf.f(qc5Var3, bx6Var);
                                qc5Var3.i0();
                                if (qc5Var3.S) {
                                    qc5Var3.l(f63Var);
                                } else {
                                    qc5Var3.r0();
                                }
                                bjf.j(nrVar, qc5Var3, js7VarC);
                                bjf.j(nrVar2, qc5Var3, gx8VarM2);
                                ih1.o(iHashCode2, qc5Var3, nrVar3, qc5Var3, e43Var);
                                bjf.j(nrVar4, qc5Var3, modifierF2);
                                e72.q(ug2Var2.c, new n32(d * 15.0d, w65Var2, w65.e, jE, new qv2(j)), str4, null, 0, 1, true, qc5Var3, 1772544, 16);
                                qc5Var3.q(true);
                                w50.a.a("log-icon-chevron-right", m8b.l(r08Var, 17.0f), new qv2(e72.E(g9cVar, "textTertiary", qv2.c(0.3f, qv2.b), zJ)), null, null, qc5Var3, 196662, 24);
                                qc5Var3.q(true);
                            } else {
                                qc5Var3.Y();
                            }
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var, 3126, 0);
                } else {
                    ol5Var2 = ol5Var;
                }
                z2 = z4;
                if ((i3 & 3670016) == 1048576) {
                    z4 = true;
                }
                z3 = z2 | z4;
                objS = qc5Var2.S();
                if (z3 == 0) {
                    objS = new cy1(ol5Var2, ma5Var, 1);
                    qc5Var2.o0(objS);
                } else {
                    objS = new cy1(ol5Var2, ma5Var, 1);
                    qc5Var2.o0(objS);
                }
                qc5Var = qc5Var2;
                t(es0Var, xbf.i(mx1.B(modifierB2, r28Var, qn5Var, false, null, wz1VarZ, (ma5) objS, qc5Var2, 12), 13.0f, 4.0f), xse.k(-892753220, new bb5() { // from class: p62
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        double d = m72Var.b;
                        Composer composer2 = (Composer) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        qc5 qc5Var3 = (qc5) composer2;
                        if (qc5Var3.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                            ug2 ug2Var2 = ug2Var;
                            String str3 = ug2Var2.b;
                            w65 w65Var = w65.b;
                            w65 w65Var2 = w65.c;
                            long j = jC;
                            n32 n32Var = new n32(d * 15.0d, w65Var, w65Var2, jE2, new qv2(j));
                            String str4 = str;
                            e72.q(str3, n32Var, str4, null, 0, 1, false, qc5Var3, 199680, 80);
                            z1a z1aVarA = y1a.a(new z30(4.0f, true, new oq3(14)), mm5.y1, qc5Var3, 54);
                            int iHashCode = Long.hashCode(qc5Var3.T);
                            gx8 gx8VarM = qc5Var3.m();
                            r08 r08Var = r08.b;
                            Modifier modifierF = gjf.f(qc5Var3, r08Var);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var3.i0();
                            if (qc5Var3.S) {
                                qc5Var3.l(f63Var);
                            } else {
                                qc5Var3.r0();
                            }
                            nr nrVar = l43.f;
                            bjf.j(nrVar, qc5Var3, z1aVarA);
                            nr nrVar2 = l43.e;
                            bjf.j(nrVar2, qc5Var3, gx8VarM);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            nr nrVar3 = l43.g;
                            bjf.j(nrVar3, qc5Var3, numValueOf);
                            e43 e43Var = l43.h;
                            bjf.i(qc5Var3, e43Var);
                            nr nrVar4 = l43.d;
                            bjf.j(nrVar4, qc5Var3, modifierF);
                            bx6 bx6Var = new bx6(1.0f, false);
                            js7 js7VarC = my0.c(mm5.a, false);
                            int iHashCode2 = Long.hashCode(qc5Var3.T);
                            gx8 gx8VarM2 = qc5Var3.m();
                            Modifier modifierF2 = gjf.f(qc5Var3, bx6Var);
                            qc5Var3.i0();
                            if (qc5Var3.S) {
                                qc5Var3.l(f63Var);
                            } else {
                                qc5Var3.r0();
                            }
                            bjf.j(nrVar, qc5Var3, js7VarC);
                            bjf.j(nrVar2, qc5Var3, gx8VarM2);
                            ih1.o(iHashCode2, qc5Var3, nrVar3, qc5Var3, e43Var);
                            bjf.j(nrVar4, qc5Var3, modifierF2);
                            e72.q(ug2Var2.c, new n32(d * 15.0d, w65Var2, w65.e, jE, new qv2(j)), str4, null, 0, 1, true, qc5Var3, 1772544, 16);
                            qc5Var3.q(true);
                            w50.a.a("log-icon-chevron-right", m8b.l(r08Var, 17.0f), new qv2(e72.E(g9cVar, "textTertiary", qv2.c(0.3f, qv2.b), zJ)), null, null, qc5Var3, 196662, 24);
                            qc5Var3.q(true);
                        } else {
                            qc5Var3.Y();
                        }
                        return iic.a;
                    }
                }, qc5Var2), qc5Var, 3126, 0);
            } else {
                ol5Var2 = ol5Var;
            }
            z2 = true;
            if ((i3 & 3670016) == 1048576) {
                z4 = true;
            }
            z3 = z2 | z4;
            objS = qc5Var2.S();
            if (z3 == 0) {
                objS = new cy1(ol5Var2, ma5Var, 1);
                qc5Var2.o0(objS);
            } else {
                objS = new cy1(ol5Var2, ma5Var, 1);
                qc5Var2.o0(objS);
            }
            qc5Var = qc5Var2;
            t(es0Var, xbf.i(mx1.B(modifierB2, r28Var, qn5Var, false, null, wz1VarZ, (ma5) objS, qc5Var2, 12), 13.0f, 4.0f), xse.k(-892753220, new bb5() { // from class: p62
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    double d = m72Var.b;
                    Composer composer2 = (Composer) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    qc5 qc5Var3 = (qc5) composer2;
                    if (qc5Var3.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                        ug2 ug2Var2 = ug2Var;
                        String str3 = ug2Var2.b;
                        w65 w65Var = w65.b;
                        w65 w65Var2 = w65.c;
                        long j = jC;
                        n32 n32Var = new n32(d * 15.0d, w65Var, w65Var2, jE2, new qv2(j));
                        String str4 = str;
                        e72.q(str3, n32Var, str4, null, 0, 1, false, qc5Var3, 199680, 80);
                        z1a z1aVarA = y1a.a(new z30(4.0f, true, new oq3(14)), mm5.y1, qc5Var3, 54);
                        int iHashCode = Long.hashCode(qc5Var3.T);
                        gx8 gx8VarM = qc5Var3.m();
                        r08 r08Var = r08.b;
                        Modifier modifierF = gjf.f(qc5Var3, r08Var);
                        m43.r.getClass();
                        f63 f63Var = l43.b;
                        qc5Var3.i0();
                        if (qc5Var3.S) {
                            qc5Var3.l(f63Var);
                        } else {
                            qc5Var3.r0();
                        }
                        nr nrVar = l43.f;
                        bjf.j(nrVar, qc5Var3, z1aVarA);
                        nr nrVar2 = l43.e;
                        bjf.j(nrVar2, qc5Var3, gx8VarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        nr nrVar3 = l43.g;
                        bjf.j(nrVar3, qc5Var3, numValueOf);
                        e43 e43Var = l43.h;
                        bjf.i(qc5Var3, e43Var);
                        nr nrVar4 = l43.d;
                        bjf.j(nrVar4, qc5Var3, modifierF);
                        bx6 bx6Var = new bx6(1.0f, false);
                        js7 js7VarC = my0.c(mm5.a, false);
                        int iHashCode2 = Long.hashCode(qc5Var3.T);
                        gx8 gx8VarM2 = qc5Var3.m();
                        Modifier modifierF2 = gjf.f(qc5Var3, bx6Var);
                        qc5Var3.i0();
                        if (qc5Var3.S) {
                            qc5Var3.l(f63Var);
                        } else {
                            qc5Var3.r0();
                        }
                        bjf.j(nrVar, qc5Var3, js7VarC);
                        bjf.j(nrVar2, qc5Var3, gx8VarM2);
                        ih1.o(iHashCode2, qc5Var3, nrVar3, qc5Var3, e43Var);
                        bjf.j(nrVar4, qc5Var3, modifierF2);
                        e72.q(ug2Var2.c, new n32(d * 15.0d, w65Var2, w65.e, jE, new qv2(j)), str4, null, 0, 1, true, qc5Var3, 1772544, 16);
                        qc5Var3.q(true);
                        w50.a.a("log-icon-chevron-right", m8b.l(r08Var, 17.0f), new qv2(e72.E(g9cVar, "textTertiary", qv2.c(0.3f, qv2.b), zJ)), null, null, qc5Var3, 196662, 24);
                        qc5Var3.q(true);
                    } else {
                        qc5Var3.Y();
                    }
                    return iic.a;
                }
            }, qc5Var2), qc5Var, 3126, 0);
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new ay1(ug2Var, m72Var, g9cVar, str, ol5Var, y28Var, ma5Var, i);
        }
    }

    public static final void n(final ArrayList arrayList, final id0 id0Var, final m72 m72Var, final g9c g9cVar, final y28 y28Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var;
        uc2 uc2VarJ;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(1530036176);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var2.g(arrayList) : qc5Var2.i(arrayList) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var2.i(id0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? qc5Var2.g(m72Var) : qc5Var2.i(m72Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var2.i(g9cVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var2.i(y28Var) ? 16384 : 8192;
        }
        if (qc5Var2.V(i2 & 1, (i2 & 9363) != 9362)) {
            int i4 = i2 & 14;
            boolean z = i4 == 4 || ((i2 & 8) != 0 && qc5Var2.i(arrayList));
            Object objS = qc5Var2.S();
            j48 j48Var = s43.a;
            if (z || objS == j48Var) {
                objS = new ul1(i3, arrayList);
                qc5Var2.o0(objS);
            }
            xu3 xu3VarB = fr8.b((ma5) objS, 0, qc5Var2, 3);
            double d = m72Var.c;
            w65 w65Var = w65.b;
            w65 w65Var2 = m72Var.d;
            int i5 = i2;
            long jE = E(g9cVar, "textPrimary", qv2.b, J(qc5Var2));
            Set set = v42.a;
            final n32 n32Var = new n32(d, w65Var, w65Var2, jE, new qv2(v42.c(g9cVar, J(qc5Var2))));
            Modifier modifierF = m8b.f(m8b.d(r08.b, 1.0f), 220.0f);
            Object objS2 = qc5Var2.S();
            if (objS2 == j48Var) {
                objS2 = lx1.e;
                qc5Var2.o0(objS2);
            }
            Modifier modifierA = wtb.a(modifierF, iic.a, (PointerInputEventHandler) objS2);
            js7 js7VarC = my0.c(mm5.a, false);
            int iHashCode = Long.hashCode(qc5Var2.T);
            gx8 gx8VarM = qc5Var2.m();
            Modifier modifierF2 = gjf.f(qc5Var2, modifierA);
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
            bjf.j(l43.d, qc5Var2, modifierF2);
            uz4 uz4Var = m8b.c;
            boolean z2 = i4 == 4 || ((i5 & 8) != 0 && qc5Var2.i(arrayList));
            Object objS3 = qc5Var2.S();
            if (z2 || objS3 == j48Var) {
                objS3 = new uu(4, arrayList);
                qc5Var2.o0(objS3);
            }
            jof.a(xu3VarB, uz4Var, null, null, 0, 0.0f, null, null, false, (Function1) objS3, null, null, null, xse.k(-2047627735, new db5() { // from class: m62
                @Override // defpackage.db5
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    id0 id0Var2;
                    j48 j48Var2;
                    qc5 qc5Var3;
                    qc5 qc5Var4;
                    int iIntValue = ((Integer) obj2).intValue();
                    Composer composer2 = (Composer) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    ((wq8) obj).getClass();
                    if ((iIntValue2 & 48) == 0) {
                        iIntValue2 |= ((qc5) composer2).e(iIntValue) ? 32 : 16;
                    }
                    qc5 qc5Var5 = (qc5) composer2;
                    if (qc5Var5.V(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                        ArrayList arrayList2 = arrayList;
                        z52 z52Var = (z52) arrayList2.get(iIntValue);
                        String str = z52Var.b;
                        id0 id0Var3 = id0Var;
                        uc2 uc2VarJ2 = id0Var3.j(str);
                        String strA = z52Var.a;
                        if (strA.length() == 0) {
                            strA = ou6.V.a();
                        }
                        String str2 = strA;
                        bb5 bb5Var = (bb5) id0Var3.g;
                        Modifier modifierB = r08.b;
                        j48 j48Var3 = s43.a;
                        if (bb5Var == null) {
                            qc5Var5.e0(542954761);
                            qc5Var5.q(false);
                            qc5Var3 = qc5Var5;
                            id0Var2 = id0Var3;
                            j48Var2 = j48Var3;
                        } else {
                            qc5Var5.e0(543016389);
                            y28 y28Var2 = y28Var;
                            r28 r28VarL = y28Var2 != null ? ipb.l(new oz2("plain"), y28Var2) : null;
                            boolean zI = qc5Var5.i(arrayList2) | qc5Var5.i(id0Var3) | qc5Var5.g(bb5Var) | ((iIntValue2 & 112) == 32);
                            Object objS4 = qc5Var5.S();
                            if (zI || objS4 == j48Var3) {
                                objS4 = new x62(arrayList2, bb5Var, iIntValue, id0Var3);
                                qc5Var5.o0(objS4);
                            }
                            id0Var2 = id0Var3;
                            j48Var2 = j48Var3;
                            modifierB = mx1.B(modifierB, r28VarL, null, false, null, null, (ma5) objS4, qc5Var5, 30);
                            qc5Var3 = qc5Var5;
                            qc5Var3.q(false);
                        }
                        uz4 uz4Var2 = m8b.c;
                        boolean zI2 = ((iIntValue2 & 112) == 32) | qc5Var3.i(arrayList2) | qc5Var3.i(z52Var);
                        Object objS5 = qc5Var3.S();
                        if (zI2 || objS5 == j48Var2) {
                            objS5 = new lv1(iIntValue, arrayList2, z52Var);
                            qc5Var3.o0(objS5);
                        }
                        Modifier modifierE = sta.b(uz4Var2, false, (Function1) objS5).e(modifierB);
                        js7 js7VarC2 = my0.c(mm5.a, false);
                        int iHashCode2 = Long.hashCode(qc5Var3.T);
                        gx8 gx8VarM2 = qc5Var3.m();
                        Modifier modifierF3 = gjf.f(qc5Var3, modifierE);
                        m43.r.getClass();
                        f63 f63Var2 = l43.b;
                        qc5Var3.i0();
                        if (qc5Var3.S) {
                            qc5Var3.l(f63Var2);
                        } else {
                            qc5Var3.r0();
                        }
                        bjf.j(l43.f, qc5Var3, js7VarC2);
                        bjf.j(l43.e, qc5Var3, gx8VarM2);
                        bjf.j(l43.g, qc5Var3, Integer.valueOf(iHashCode2));
                        bjf.i(qc5Var3, l43.h);
                        bjf.j(l43.d, qc5Var3, modifierF3);
                        m72 m72Var2 = m72Var;
                        if (uc2VarJ2 != null) {
                            qc5Var3.e0(1828779062);
                            qc5 qc5Var6 = qc5Var3;
                            e72.p(uc2VarJ2, id0Var2, str2, m72Var2, n32Var, null, null, null, Double.valueOf(220.0d), null, null, null, qc5Var6, 102432768, 0, 3712);
                            qc5Var4 = qc5Var6;
                            qc5Var4.q(false);
                        } else {
                            qc5Var3.e0(1828923336);
                            qc5 qc5Var7 = qc5Var3;
                            c5c.d(str2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, e72.G(m72Var2.c, null, e72.E(g9cVar, "textSecondary", qv2.c, e72.J(qc5Var3)), 0.0d, qc5Var7, 0, 10), qc5Var7, 0, 0, 131070);
                            qc5Var4 = qc5Var7;
                            qc5Var4.q(false);
                        }
                        qc5Var4.q(true);
                    } else {
                        qc5Var5.Y();
                    }
                    return iic.a;
                }
            }, qc5Var2), qc5Var2, 48, 24576, 15356);
            ud2 ud2Var = (ud2) id0Var.j;
            float fC = ((p24) qc5Var2.k(h63.h)).c();
            z52 z52Var = (z52) jv2.Q(xu3VarB.d.c(), arrayList);
            Uri uriH = null;
            if (z52Var != null && (uc2VarJ = id0Var.j(z52Var.b)) != null) {
                String str = uc2VarJ.a;
                Object objInvoke = ((a73) id0Var.d).invoke(str, Double.valueOf(((double) fC) * 320.0d));
                su1 su1Var = objInvoke instanceof su1 ? (su1) objInvoke : null;
                if (su1Var != null) {
                    uriH = ud2Var.a.H(str, q78.b(su1Var.a), iz8.a);
                }
            }
            qc5Var = qc5Var2;
            sv1.k(10.0d, 432, 1, xse.k(-739404156, new vl1(ud2Var, uriH, y28Var, xu3VarB, arrayList, 4), qc5Var2), qc5Var, null);
            qc5Var.q(true);
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new lv0(arrayList, id0Var, m72Var, g9cVar, y28Var, i, 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:101:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:104:0x031b  */
    /* JADX WARN: Code duplicated, block: B:92:0x023d  */
    /* JADX WARN: Code duplicated, block: B:94:0x026b  */
    /* JADX WARN: Code duplicated, block: B:95:0x026f  */
    /* JADX WARN: Code duplicated, block: B:98:0x02b6  */
    public static final void o(z52 z52Var, List list, m72 m72Var, g9c g9cVar, String str, id0 id0Var, Function1 function1, y28 y28Var, Composer composer, int i) {
        int i2;
        String str2;
        Function1 function2;
        f63 f63Var;
        nr nrVar;
        nr nrVar2;
        nr nrVar3;
        e43 e43Var;
        nr nrVar4;
        int i3;
        boolean z;
        boolean z2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1455642309);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(z52Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var.g(list) : qc5Var.i(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? qc5Var.g(m72Var) : qc5Var.i(m72Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var.i(g9cVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            str2 = str;
            i2 |= qc5Var.g(str2) ? 16384 : 8192;
        } else {
            str2 = str;
        }
        if ((196608 & i) == 0) {
            i2 |= qc5Var.i(id0Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            function2 = function1;
            i2 |= qc5Var.i(function2) ? 1048576 : 524288;
        } else {
            function2 = function1;
        }
        if ((i & 12582912) == 0) {
            i2 |= qc5Var.i(y28Var) ? 8388608 : 4194304;
        }
        int i4 = i2;
        if (qc5Var.V(i4 & 1, (i4 & 4793491) != 4793490)) {
            String strA = z52Var.a;
            if (strA.length() == 0) {
                strA = on7.u.a();
            }
            uc2 uc2VarJ = id0Var != null ? id0Var.j(z52Var.b) : null;
            double d = m72Var.c;
            w65 w65Var = w65.b;
            w65 w65Var2 = m72Var.d;
            long jE = E(g9cVar, "textPrimary", qv2.b, J(qc5Var));
            Set set = v42.a;
            n32 n32Var = new n32(d, w65Var, w65Var2, jE, new qv2(v42.c(g9cVar, J(qc5Var))));
            r08 r08Var = r08.b;
            if (id0Var != null) {
                ud2 ud2Var = (ud2) id0Var.j;
                if (uc2VarJ != null) {
                    qc5Var.e0(-1244038363);
                    int i5 = 14;
                    if (list != null) {
                        qc5Var.e0(-1244020693);
                        z1a z1aVarA = y1a.a(new z30(16.0f, true, new oq3(i5)), mm5.Z, qc5Var, 54);
                        int iHashCode = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM = qc5Var.m();
                        Modifier modifierF = gjf.f(qc5Var, r08Var);
                        m43.r.getClass();
                        f63 f63Var2 = l43.b;
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(f63Var2);
                        } else {
                            qc5Var.r0();
                        }
                        bjf.j(l43.f, qc5Var, z1aVarA);
                        bjf.j(l43.e, qc5Var, gx8VarM);
                        bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
                        bjf.i(qc5Var, l43.h);
                        bjf.j(l43.d, qc5Var, modifierF);
                        int i6 = i4 << 3;
                        z2 = false;
                        p(uc2VarJ, id0Var, strA, m72Var, n32Var, str2, function2, Double.valueOf(94.0d), null, ud2Var, y28Var, (bb5) id0Var.g, qc5Var, ((i4 >> 12) & 112) | 12582912 | (i6 & 7168) | (i6 & 458752) | (i4 & 3670016) | 1073741824, (i4 >> 21) & 14, 256);
                        qc5Var = qc5Var;
                        k(list, m72Var, g9cVar, str, function1, qc5Var, ((i4 >> 3) & 8190) | ((i4 >> 6) & 57344));
                        qc5Var.q(true);
                        qc5Var.q(false);
                    } else {
                        z2 = false;
                        qc5Var.e0(-1243402367);
                        int i7 = i4 << 3;
                        p(uc2VarJ, id0Var, strA, m72Var, n32Var, str, function1, null, null, ud2Var, y28Var, (bb5) id0Var.g, qc5Var, ((i4 >> 12) & 112) | (i7 & 7168) | (i7 & 458752) | (i4 & 3670016) | 1073741824, (i4 >> 21) & 14, 384);
                        qc5Var = qc5Var;
                        qc5Var.q(false);
                    }
                    qc5Var.q(z2);
                } else {
                    String str3 = strA;
                    qc5Var.e0(-1243048719);
                    iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
                    int iHashCode2 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM2 = qc5Var.m();
                    Modifier modifierF2 = gjf.f(qc5Var, r08Var);
                    m43.r.getClass();
                    f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    nrVar = l43.f;
                    bjf.j(nrVar, qc5Var, iw2VarA);
                    nrVar2 = l43.e;
                    bjf.j(nrVar2, qc5Var, gx8VarM2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    nrVar3 = l43.g;
                    bjf.j(nrVar3, qc5Var, numValueOf);
                    e43Var = l43.h;
                    bjf.i(qc5Var, e43Var);
                    nrVar4 = l43.d;
                    bjf.j(nrVar4, qc5Var, modifierF2);
                    i3 = i4 >> 6;
                    q(str3, n32Var, str, function1, 0, 0, false, qc5Var, ((i4 >> 9) & 7168) | (i3 & 896), 112);
                    qc5Var = qc5Var;
                    if (list != null) {
                        qc5Var.e0(1311461301);
                        Modifier modifierL = xbf.l(r08Var, 0.0f, (float) m72Var.f, 0.0f, 0.0f, 13);
                        js7 js7VarC = my0.c(mm5.a, false);
                        int iHashCode3 = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM3 = qc5Var.m();
                        Modifier modifierF3 = gjf.f(qc5Var, modifierL);
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(f63Var);
                        } else {
                            qc5Var.r0();
                        }
                        bjf.j(nrVar, qc5Var, js7VarC);
                        bjf.j(nrVar2, qc5Var, gx8VarM3);
                        ih1.o(iHashCode3, qc5Var, nrVar3, qc5Var, e43Var);
                        bjf.j(nrVar4, qc5Var, modifierF3);
                        k(list, m72Var, g9cVar, str, function1, qc5Var, ((i4 >> 3) & 8190) | (i3 & 57344));
                        z = true;
                        qc5Var.q(true);
                    } else {
                        z = true;
                        qc5Var.e0(2000696535);
                    }
                    qc5Var.q(false);
                    qc5Var.q(z);
                    qc5Var.q(false);
                }
            } else {
                String str4 = strA;
                qc5Var.e0(-1243048719);
                iw2 iw2VarA2 = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
                int iHashCode4 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM4 = qc5Var.m();
                Modifier modifierF4 = gjf.f(qc5Var, r08Var);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                nrVar = l43.f;
                bjf.j(nrVar, qc5Var, iw2VarA2);
                nrVar2 = l43.e;
                bjf.j(nrVar2, qc5Var, gx8VarM4);
                Integer numValueOf2 = Integer.valueOf(iHashCode4);
                nrVar3 = l43.g;
                bjf.j(nrVar3, qc5Var, numValueOf2);
                e43Var = l43.h;
                bjf.i(qc5Var, e43Var);
                nrVar4 = l43.d;
                bjf.j(nrVar4, qc5Var, modifierF4);
                i3 = i4 >> 6;
                q(str4, n32Var, str, function1, 0, 0, false, qc5Var, ((i4 >> 9) & 7168) | (i3 & 896), 112);
                qc5Var = qc5Var;
                if (list != null) {
                    qc5Var.e0(1311461301);
                    Modifier modifierL2 = xbf.l(r08Var, 0.0f, (float) m72Var.f, 0.0f, 0.0f, 13);
                    js7 js7VarC2 = my0.c(mm5.a, false);
                    int iHashCode5 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM5 = qc5Var.m();
                    Modifier modifierF5 = gjf.f(qc5Var, modifierL2);
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    bjf.j(nrVar, qc5Var, js7VarC2);
                    bjf.j(nrVar2, qc5Var, gx8VarM5);
                    ih1.o(iHashCode5, qc5Var, nrVar3, qc5Var, e43Var);
                    bjf.j(nrVar4, qc5Var, modifierF5);
                    k(list, m72Var, g9cVar, str, function1, qc5Var, ((i4 >> 3) & 8190) | (i3 & 57344));
                    z = true;
                    qc5Var.q(true);
                } else {
                    z = true;
                    qc5Var.e0(2000696535);
                }
                qc5Var.q(false);
                qc5Var.q(z);
                qc5Var.q(false);
            }
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new dv1(z52Var, list, m72Var, g9cVar, str, id0Var, function1, y28Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012b  */
    /* JADX WARN: Code duplicated, block: B:102:0x0130  */
    /* JADX WARN: Code duplicated, block: B:105:0x013a  */
    /* JADX WARN: Code duplicated, block: B:107:0x0141  */
    /* JADX WARN: Code duplicated, block: B:109:0x0145  */
    /* JADX WARN: Code duplicated, block: B:111:0x014f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0152  */
    /* JADX WARN: Code duplicated, block: B:116:0x0164  */
    /* JADX WARN: Code duplicated, block: B:120:0x016d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0178  */
    /* JADX WARN: Code duplicated, block: B:126:0x017b  */
    /* JADX WARN: Code duplicated, block: B:127:0x017e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0182  */
    /* JADX WARN: Code duplicated, block: B:130:0x0184  */
    /* JADX WARN: Code duplicated, block: B:132:0x0188  */
    /* JADX WARN: Code duplicated, block: B:133:0x018a  */
    /* JADX WARN: Code duplicated, block: B:135:0x018e  */
    /* JADX WARN: Code duplicated, block: B:136:0x0190  */
    /* JADX WARN: Code duplicated, block: B:139:0x0198  */
    /* JADX WARN: Code duplicated, block: B:140:0x019b  */
    /* JADX WARN: Code duplicated, block: B:143:0x01af  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:148:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:149:0x020f  */
    /* JADX WARN: Code duplicated, block: B:151:0x0217  */
    /* JADX WARN: Code duplicated, block: B:155:0x0224  */
    /* JADX WARN: Code duplicated, block: B:161:0x0242  */
    /* JADX WARN: Code duplicated, block: B:162:0x024e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x0250  */
    /* JADX WARN: Code duplicated, block: B:164:0x0260  */
    /* JADX WARN: Code duplicated, block: B:166:0x026d  */
    /* JADX WARN: Code duplicated, block: B:167:0x027b  */
    /* JADX WARN: Code duplicated, block: B:169:0x0283  */
    /* JADX WARN: Code duplicated, block: B:170:0x0291  */
    /* JADX WARN: Code duplicated, block: B:173:0x029a  */
    /* JADX WARN: Code duplicated, block: B:174:0x029c  */
    /* JADX WARN: Code duplicated, block: B:177:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:179:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:183:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:184:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:187:0x0367  */
    /* JADX WARN: Code duplicated, block: B:188:0x036b  */
    /* JADX WARN: Code duplicated, block: B:191:0x0380  */
    /* JADX WARN: Code duplicated, block: B:193:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:195:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:196:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:198:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:199:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:203:0x041e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:206:0x0457  */
    /* JADX WARN: Code duplicated, block: B:209:0x0472  */
    /* JADX WARN: Code duplicated, block: B:212:0x0487  */
    /* JADX WARN: Code duplicated, block: B:214:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00ed A[PHI: r19
      0x00ed: PHI (r19v30 int) = (r19v4 int), (r19v10 int), (r19v11 int) binds: [B:80:0x00eb, B:91:0x010a, B:90:0x0107] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:88:0x0101  */
    /* JADX WARN: Code duplicated, block: B:90:0x0107  */
    /* JADX WARN: Code duplicated, block: B:91:0x010a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0111  */
    /* JADX WARN: Code duplicated, block: B:95:0x011a  */
    /* JADX WARN: Code duplicated, block: B:97:0x011e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0128  */
    public static final void p(uc2 uc2Var, final id0 id0Var, final String str, final m72 m72Var, final n32 n32Var, final String str2, final Function1 function1, Double d, Double d2, ud2 ud2Var, y28 y28Var, bb5 bb5Var, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        String str3;
        n32 n32Var2;
        String str4;
        Double d3;
        int i5;
        int i6;
        int i7;
        boolean zI;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z;
        uc2 uc2Var2;
        final Double d4;
        final y28 y28Var2;
        final bb5 bb5Var2;
        final Double d5;
        final ud2 ud2Var2;
        sm9 sm9VarU;
        Double d6;
        ud2 ud2Var3;
        y28 y28Var3;
        bb5 bb5Var3;
        float f;
        p1a p1aVarB;
        double dDoubleValue;
        ud2 ud2Var4;
        yc0 yc0Var;
        uu1 uu1Var;
        Double dA;
        double dB;
        Modifier modifierB;
        Modifier modifierA;
        y28 y28Var4;
        r28 r28VarL;
        boolean z2;
        boolean zI2;
        Object objS;
        Modifier modifier;
        boolean z3;
        f63 f63Var;
        y28 y28Var5;
        Modifier modifier2;
        boolean z4;
        uue uueVar;
        boolean z5;
        Bitmap bitmapK;
        String str5 = uc2Var.a;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1122962682);
        if ((i & 6) == 0) {
            i4 = (qc5Var.i(uc2Var) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= qc5Var.i(id0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            str3 = str;
            i4 |= qc5Var.g(str3) ? 256 : 128;
        } else {
            str3 = str;
        }
        if ((i & 3072) == 0) {
            i4 |= (i & 4096) == 0 ? qc5Var.g(m72Var) : qc5Var.i(m72Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            n32Var2 = n32Var;
            i4 |= qc5Var.g(n32Var2) ? 16384 : 8192;
        } else {
            n32Var2 = n32Var;
        }
        if ((196608 & i) == 0) {
            str4 = str2;
            i4 |= qc5Var.g(str4) ? 131072 : 65536;
        } else {
            str4 = str2;
        }
        if ((i & 1572864) == 0) {
            i4 |= qc5Var.i(function1) ? 1048576 : 524288;
        }
        int i14 = i3 & 128;
        if (i14 != 0) {
            i4 |= 12582912;
            d3 = d;
        } else {
            d3 = d;
            if ((i & 12582912) == 0) {
                i4 |= qc5Var.g(d3) ? 8388608 : 4194304;
            }
        }
        int i15 = i3 & 256;
        if (i15 == 0) {
            if ((i & 100663296) == 0) {
                i5 = i4 | (qc5Var.g(d2) ? 67108864 : 33554432);
            }
            i6 = i3 & 512;
            i7 = 805306368;
            if (i6 == 0) {
                i5 |= i7;
            } else if ((i & 805306368) == 0) {
                if ((i & 1073741824) == 0) {
                    zI = qc5Var.g(ud2Var);
                } else {
                    zI = qc5Var.i(ud2Var);
                }
                if (zI) {
                    i7 = 536870912;
                } else {
                    i7 = 268435456;
                }
                i5 |= i7;
            }
            i8 = i5;
            i9 = i3 & 1024;
            if (i9 != 0) {
                i10 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (qc5Var.i(y28Var)) {
                    i11 = 4;
                } else {
                    i11 = 2;
                }
                i10 = i2 | i11;
            } else {
                i10 = i2;
            }
            i12 = i3 & 2048;
            if (i12 != 0) {
                if ((i2 & 48) == 0) {
                    if (qc5Var.i(bb5Var)) {
                        i13 = 32;
                    } else {
                        i13 = 16;
                    }
                    i10 |= i13;
                }
                if ((i8 & 306783379) == 306783378 || (i10 & 19) != 18) {
                    z = true;
                } else {
                    z = false;
                }
                if (qc5Var.V(i8 & 1, z)) {
                    if (i14 != 0) {
                        d3 = null;
                    }
                    if (i15 != 0) {
                        d6 = null;
                    } else {
                        d6 = d2;
                    }
                    if (i6 != 0) {
                        ud2Var3 = null;
                    } else {
                        ud2Var3 = ud2Var;
                    }
                    if (i9 != 0) {
                        y28Var3 = null;
                    } else {
                        y28Var3 = y28Var;
                    }
                    if (i12 != 0) {
                        bb5Var3 = null;
                    } else {
                        bb5Var3 = bb5Var;
                    }
                    if (m72Var.a == l72.c) {
                        f = 16.0f;
                    } else {
                        f = 10.0f;
                    }
                    p1aVarB = q1a.b(f);
                    float fC = ((p24) qc5Var.k(h63.h)).c();
                    if (d3 != null) {
                        dDoubleValue = d3.doubleValue();
                    } else {
                        dDoubleValue = 320.0d;
                    }
                    ud2Var4 = ud2Var3;
                    a73 a73Var = (a73) id0Var.d;
                    yc0Var = (yc0) id0Var.i;
                    uu1Var = (uu1) a73Var.invoke(str5, Double.valueOf(dDoubleValue * ((double) fC)));
                    if (uu1Var.equals(ru1.a)) {
                        qc5Var.e0(1130370542);
                        int i16 = i8 >> 9;
                        q(str3, n32Var2, str4, function1, 0, 0, false, qc5Var, ((i8 >> 6) & 14) | (i16 & 112) | (i16 & 896) | (i16 & 7168), 112);
                        qc5Var.q(false);
                        uc2Var2 = uc2Var;
                        y28Var5 = y28Var3;
                        ud2Var4 = ud2Var4;
                    } else {
                        qc5Var.e0(681901080);
                        dB = pj1.b(((yc0Var != null || (dA = yc0Var.b(uc2Var)) == null) && (dA = uc2Var.a()) == null) ? 1.3333333333333333d : dA.doubleValue(), 0.8d, 2.0d);
                        modifierB = r08.b;
                        if (d3 != null) {
                            modifierA = m8b.l(modifierB, (float) d3.doubleValue());
                        } else if (d6 != null) {
                            modifierA = m8b.f(m8b.d(modifierB, 1.0f), (float) d6.doubleValue());
                        } else {
                            modifierA = b7d.a(m8b.d(modifierB, 1.0f), (float) dB);
                        }
                        if (bb5Var3 == null) {
                            qc5Var.e0(682310776);
                            z3 = false;
                            qc5Var.q(false);
                            y28Var4 = y28Var3;
                            modifier = modifierB;
                        } else {
                            qc5Var.e0(682369552);
                            if (y28Var3 != 0) {
                                y28Var4 = y28Var3;
                                r28VarL = ipb.l(new oz2("plain"), y28Var4);
                            } else {
                                y28Var4 = y28Var3;
                                r28VarL = null;
                            }
                            if ((i10 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            zI2 = z2 | qc5Var.i(uc2Var);
                            objS = qc5Var.S();
                            if (zI2 || objS == s43.a) {
                                objS = new mw1(3, bb5Var3, uc2Var);
                                qc5Var.o0(objS);
                            }
                            modifierB = mx1.B(modifierB, r28VarL, null, false, null, null, (ma5) objS, qc5Var, 30);
                            modifier = modifierB;
                            z3 = false;
                            qc5Var.q(false);
                        }
                        js7 js7VarC = my0.c(mm5.a, z3);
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
                        nr nrVar = l43.f;
                        bjf.j(nrVar, qc5Var, js7VarC);
                        nr nrVar2 = l43.e;
                        bjf.j(nrVar2, qc5Var, gx8VarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        y28Var5 = y28Var4;
                        nr nrVar3 = l43.g;
                        bjf.j(nrVar3, qc5Var, numValueOf);
                        e43 e43Var = l43.h;
                        bjf.i(qc5Var, e43Var);
                        nr nrVar4 = l43.d;
                        bjf.j(nrVar4, qc5Var, modifierF);
                        modifier2 = modifier;
                        Modifier modifierE = dmd.b(acf.a(m8b.c, p1aVarB), L(tcf.d(4293519849L), tcf.d(4281743939L), qc5Var), cjf.a).e(modifierB);
                        js7 js7VarC2 = my0.c(mm5.e, false);
                        int iHashCode2 = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM2 = qc5Var.m();
                        Modifier modifierF2 = gjf.f(qc5Var, modifierE);
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(f63Var);
                        } else {
                            qc5Var.r0();
                        }
                        bjf.j(nrVar, qc5Var, js7VarC2);
                        bjf.j(nrVar2, qc5Var, gx8VarM2);
                        ih1.o(iHashCode2, qc5Var, nrVar3, qc5Var, e43Var);
                        bjf.j(nrVar4, qc5Var, modifierF2);
                        z4 = uu1Var instanceof su1;
                        uueVar = re3.a;
                        if (z4) {
                            qc5Var.e0(1971194924);
                            fn fnVar = ((su1) uu1Var).a;
                            Modifier modifierD = m8b.d(modifier2, 1.0f);
                            uz4 uz4Var = m8b.b;
                            z5 = false;
                            xse.b(fnVar, str, modifierD.e(uz4Var), uueVar, null, qc5Var, ((i8 >> 3) & 112) | 24960, 232);
                            uc2Var2 = uc2Var;
                            wsd.g(uc2Var2, yc0Var, m8b.d(modifier2, 1.0f).e(uz4Var), qc5Var, (i8 & 14) | 384);
                            qc5Var.q(false);
                        } else {
                            uc2Var2 = uc2Var;
                            z5 = false;
                            qc5Var.e0(1971716065);
                            if (yc0Var != null) {
                                bitmapK = yc0Var.k(uc2Var2);
                            } else {
                                bitmapK = null;
                            }
                            if (bitmapK == null) {
                                qc5Var.e0(1971716064);
                                qc5Var.q(false);
                            } else {
                                qc5Var.e0(1971716065);
                                xse.b(new fn(bitmapK), null, m8b.d(modifier2, 1.0f).e(m8b.b), uueVar, null, qc5Var, 25008, 232);
                                qc5Var.q(false);
                            }
                            qc5Var.q(false);
                        }
                        qc5Var.q(true);
                        if (ud2Var4 == 0 && z4) {
                            qc5Var.e0(-1367989602);
                            llf.b(ud2Var4.a.H(str5, q78.b(((su1) uu1Var).a), iz8.a), null, K(y28Var5, qc5Var), "qr-link", xse.k(-13094539, new ev1(ud2Var4, y28Var5, 2), qc5Var), qc5Var, 27648, 2);
                            qc5Var.q(z5);
                        } else {
                            qc5Var.e0(-1367511985);
                            qc5Var.q(z5);
                        }
                        qc5Var.q(true);
                        qc5Var.q(z5);
                    }
                    bb5Var2 = bb5Var3;
                    y28Var2 = y28Var5;
                    d5 = d3;
                    d4 = d6;
                    ud2Var2 = ud2Var4;
                } else {
                    uc2Var2 = uc2Var;
                    qc5Var.Y();
                    d4 = d2;
                    y28Var2 = y28Var;
                    bb5Var2 = bb5Var;
                    d5 = d3;
                    ud2Var2 = ud2Var;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    final uc2 uc2Var3 = uc2Var2;
                    sm9VarU.d = new bb5() { // from class: u62
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iH = bc3.h(i | 1);
                            int iH2 = bc3.h(i2);
                            e72.p(uc2Var3, id0Var, str, m72Var, n32Var, str2, function1, d5, d4, ud2Var2, y28Var2, bb5Var2, (Composer) obj, iH, iH2, i3);
                            return iic.a;
                        }
                    };
                }
            }
            i10 |= 48;
            if ((i8 & 306783379) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (qc5Var.V(i8 & 1, z)) {
                if (i14 != 0) {
                    d3 = null;
                }
                if (i15 != 0) {
                    d6 = null;
                } else {
                    d6 = d2;
                }
                if (i6 != 0) {
                    ud2Var3 = null;
                } else {
                    ud2Var3 = ud2Var;
                }
                if (i9 != 0) {
                    y28Var3 = null;
                } else {
                    y28Var3 = y28Var;
                }
                if (i12 != 0) {
                    bb5Var3 = null;
                } else {
                    bb5Var3 = bb5Var;
                }
                if (m72Var.a == l72.c) {
                    f = 16.0f;
                } else {
                    f = 10.0f;
                }
                p1aVarB = q1a.b(f);
                float fC2 = ((p24) qc5Var.k(h63.h)).c();
                if (d3 != null) {
                    dDoubleValue = d3.doubleValue();
                } else {
                    dDoubleValue = 320.0d;
                }
                ud2Var4 = ud2Var3;
                a73 a73Var2 = (a73) id0Var.d;
                yc0Var = (yc0) id0Var.i;
                uu1Var = (uu1) a73Var2.invoke(str5, Double.valueOf(dDoubleValue * ((double) fC2)));
                if (uu1Var.equals(ru1.a)) {
                    qc5Var.e0(1130370542);
                    int i17 = i8 >> 9;
                    q(str3, n32Var2, str4, function1, 0, 0, false, qc5Var, ((i8 >> 6) & 14) | (i17 & 112) | (i17 & 896) | (i17 & 7168), 112);
                    qc5Var.q(false);
                    uc2Var2 = uc2Var;
                    y28Var5 = y28Var3;
                    ud2Var4 = ud2Var4;
                } else {
                    qc5Var.e0(681901080);
                    dB = pj1.b(((yc0Var != null || (dA = yc0Var.b(uc2Var)) == null) && (dA = uc2Var.a()) == null) ? 1.3333333333333333d : dA.doubleValue(), 0.8d, 2.0d);
                    modifierB = r08.b;
                    if (d3 != null) {
                        modifierA = m8b.l(modifierB, (float) d3.doubleValue());
                    } else if (d6 != null) {
                        modifierA = m8b.f(m8b.d(modifierB, 1.0f), (float) d6.doubleValue());
                    } else {
                        modifierA = b7d.a(m8b.d(modifierB, 1.0f), (float) dB);
                    }
                    if (bb5Var3 == null) {
                        qc5Var.e0(682310776);
                        z3 = false;
                        qc5Var.q(false);
                        y28Var4 = y28Var3;
                        modifier = modifierB;
                    } else {
                        qc5Var.e0(682369552);
                        if (y28Var3 != 0) {
                            y28Var4 = y28Var3;
                            r28VarL = ipb.l(new oz2("plain"), y28Var4);
                        } else {
                            y28Var4 = y28Var3;
                            r28VarL = null;
                        }
                        if ((i10 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zI2 = z2 | qc5Var.i(uc2Var);
                        objS = qc5Var.S();
                        if (zI2) {
                            objS = new mw1(3, bb5Var3, uc2Var);
                            qc5Var.o0(objS);
                        } else {
                            objS = new mw1(3, bb5Var3, uc2Var);
                            qc5Var.o0(objS);
                        }
                        modifierB = mx1.B(modifierB, r28VarL, null, false, null, null, (ma5) objS, qc5Var, 30);
                        modifier = modifierB;
                        z3 = false;
                        qc5Var.q(false);
                    }
                    js7 js7VarC3 = my0.c(mm5.a, z3);
                    int iHashCode3 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM3 = qc5Var.m();
                    Modifier modifierF3 = gjf.f(qc5Var, modifierA);
                    m43.r.getClass();
                    f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    nr nrVar5 = l43.f;
                    bjf.j(nrVar5, qc5Var, js7VarC3);
                    nr nrVar6 = l43.e;
                    bjf.j(nrVar6, qc5Var, gx8VarM3);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    y28Var5 = y28Var4;
                    nr nrVar7 = l43.g;
                    bjf.j(nrVar7, qc5Var, numValueOf2);
                    e43 e43Var2 = l43.h;
                    bjf.i(qc5Var, e43Var2);
                    nr nrVar8 = l43.d;
                    bjf.j(nrVar8, qc5Var, modifierF3);
                    modifier2 = modifier;
                    Modifier modifierE2 = dmd.b(acf.a(m8b.c, p1aVarB), L(tcf.d(4293519849L), tcf.d(4281743939L), qc5Var), cjf.a).e(modifierB);
                    js7 js7VarC4 = my0.c(mm5.e, false);
                    int iHashCode4 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM4 = qc5Var.m();
                    Modifier modifierF4 = gjf.f(qc5Var, modifierE2);
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    bjf.j(nrVar5, qc5Var, js7VarC4);
                    bjf.j(nrVar6, qc5Var, gx8VarM4);
                    ih1.o(iHashCode4, qc5Var, nrVar7, qc5Var, e43Var2);
                    bjf.j(nrVar8, qc5Var, modifierF4);
                    z4 = uu1Var instanceof su1;
                    uueVar = re3.a;
                    if (z4) {
                        qc5Var.e0(1971194924);
                        fn fnVar2 = ((su1) uu1Var).a;
                        Modifier modifierD2 = m8b.d(modifier2, 1.0f);
                        uz4 uz4Var2 = m8b.b;
                        z5 = false;
                        xse.b(fnVar2, str, modifierD2.e(uz4Var2), uueVar, null, qc5Var, ((i8 >> 3) & 112) | 24960, 232);
                        uc2Var2 = uc2Var;
                        wsd.g(uc2Var2, yc0Var, m8b.d(modifier2, 1.0f).e(uz4Var2), qc5Var, (i8 & 14) | 384);
                        qc5Var.q(false);
                    } else {
                        uc2Var2 = uc2Var;
                        z5 = false;
                        qc5Var.e0(1971716065);
                        if (yc0Var != null) {
                            bitmapK = yc0Var.k(uc2Var2);
                        } else {
                            bitmapK = null;
                        }
                        if (bitmapK == null) {
                            qc5Var.e0(1971716064);
                            qc5Var.q(false);
                        } else {
                            qc5Var.e0(1971716065);
                            xse.b(new fn(bitmapK), null, m8b.d(modifier2, 1.0f).e(m8b.b), uueVar, null, qc5Var, 25008, 232);
                            qc5Var.q(false);
                        }
                        qc5Var.q(false);
                    }
                    qc5Var.q(true);
                    if (ud2Var4 == 0) {
                        qc5Var.e0(-1367511985);
                        qc5Var.q(z5);
                    } else {
                        qc5Var.e0(-1367511985);
                        qc5Var.q(z5);
                    }
                    qc5Var.q(true);
                    qc5Var.q(z5);
                }
                bb5Var2 = bb5Var3;
                y28Var2 = y28Var5;
                d5 = d3;
                d4 = d6;
                ud2Var2 = ud2Var4;
            } else {
                uc2Var2 = uc2Var;
                qc5Var.Y();
                d4 = d2;
                y28Var2 = y28Var;
                bb5Var2 = bb5Var;
                d5 = d3;
                ud2Var2 = ud2Var;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                final uc2 uc2Var4 = uc2Var2;
                sm9VarU.d = new bb5() { // from class: u62
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iH = bc3.h(i | 1);
                        int iH2 = bc3.h(i2);
                        e72.p(uc2Var4, id0Var, str, m72Var, n32Var, str2, function1, d5, d4, ud2Var2, y28Var2, bb5Var2, (Composer) obj, iH, iH2, i3);
                        return iic.a;
                    }
                };
            }
        }
        i4 |= 100663296;
        i5 = i4;
        i6 = i3 & 512;
        i7 = 805306368;
        if (i6 == 0) {
            i5 |= i7;
        } else if ((i & 805306368) == 0) {
            if ((i & 1073741824) == 0) {
                zI = qc5Var.g(ud2Var);
            } else {
                zI = qc5Var.i(ud2Var);
            }
            if (zI) {
                i7 = 536870912;
            } else {
                i7 = 268435456;
            }
            i5 |= i7;
        }
        i8 = i5;
        i9 = i3 & 1024;
        if (i9 != 0) {
            i10 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (qc5Var.i(y28Var)) {
                i11 = 4;
            } else {
                i11 = 2;
            }
            i10 = i2 | i11;
        } else {
            i10 = i2;
        }
        i12 = i3 & 2048;
        if (i12 != 0) {
            if ((i2 & 48) == 0) {
                if (qc5Var.i(bb5Var)) {
                    i13 = 32;
                } else {
                    i13 = 16;
                }
                i10 |= i13;
            }
            if ((i8 & 306783379) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (qc5Var.V(i8 & 1, z)) {
                if (i14 != 0) {
                    d3 = null;
                }
                if (i15 != 0) {
                    d6 = null;
                } else {
                    d6 = d2;
                }
                if (i6 != 0) {
                    ud2Var3 = null;
                } else {
                    ud2Var3 = ud2Var;
                }
                if (i9 != 0) {
                    y28Var3 = null;
                } else {
                    y28Var3 = y28Var;
                }
                if (i12 != 0) {
                    bb5Var3 = null;
                } else {
                    bb5Var3 = bb5Var;
                }
                if (m72Var.a == l72.c) {
                    f = 16.0f;
                } else {
                    f = 10.0f;
                }
                p1aVarB = q1a.b(f);
                float fC3 = ((p24) qc5Var.k(h63.h)).c();
                if (d3 != null) {
                    dDoubleValue = d3.doubleValue();
                } else {
                    dDoubleValue = 320.0d;
                }
                ud2Var4 = ud2Var3;
                a73 a73Var3 = (a73) id0Var.d;
                yc0Var = (yc0) id0Var.i;
                uu1Var = (uu1) a73Var3.invoke(str5, Double.valueOf(dDoubleValue * ((double) fC3)));
                if (uu1Var.equals(ru1.a)) {
                    qc5Var.e0(1130370542);
                    int i18 = i8 >> 9;
                    q(str3, n32Var2, str4, function1, 0, 0, false, qc5Var, ((i8 >> 6) & 14) | (i18 & 112) | (i18 & 896) | (i18 & 7168), 112);
                    qc5Var.q(false);
                    uc2Var2 = uc2Var;
                    y28Var5 = y28Var3;
                    ud2Var4 = ud2Var4;
                } else {
                    qc5Var.e0(681901080);
                    dB = pj1.b(((yc0Var != null || (dA = yc0Var.b(uc2Var)) == null) && (dA = uc2Var.a()) == null) ? 1.3333333333333333d : dA.doubleValue(), 0.8d, 2.0d);
                    modifierB = r08.b;
                    if (d3 != null) {
                        modifierA = m8b.l(modifierB, (float) d3.doubleValue());
                    } else if (d6 != null) {
                        modifierA = m8b.f(m8b.d(modifierB, 1.0f), (float) d6.doubleValue());
                    } else {
                        modifierA = b7d.a(m8b.d(modifierB, 1.0f), (float) dB);
                    }
                    if (bb5Var3 == null) {
                        qc5Var.e0(682310776);
                        z3 = false;
                        qc5Var.q(false);
                        y28Var4 = y28Var3;
                        modifier = modifierB;
                    } else {
                        qc5Var.e0(682369552);
                        if (y28Var3 != 0) {
                            y28Var4 = y28Var3;
                            r28VarL = ipb.l(new oz2("plain"), y28Var4);
                        } else {
                            y28Var4 = y28Var3;
                            r28VarL = null;
                        }
                        if ((i10 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zI2 = z2 | qc5Var.i(uc2Var);
                        objS = qc5Var.S();
                        if (zI2) {
                            objS = new mw1(3, bb5Var3, uc2Var);
                            qc5Var.o0(objS);
                        } else {
                            objS = new mw1(3, bb5Var3, uc2Var);
                            qc5Var.o0(objS);
                        }
                        modifierB = mx1.B(modifierB, r28VarL, null, false, null, null, (ma5) objS, qc5Var, 30);
                        modifier = modifierB;
                        z3 = false;
                        qc5Var.q(false);
                    }
                    js7 js7VarC5 = my0.c(mm5.a, z3);
                    int iHashCode5 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM5 = qc5Var.m();
                    Modifier modifierF5 = gjf.f(qc5Var, modifierA);
                    m43.r.getClass();
                    f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    nr nrVar9 = l43.f;
                    bjf.j(nrVar9, qc5Var, js7VarC5);
                    nr nrVar10 = l43.e;
                    bjf.j(nrVar10, qc5Var, gx8VarM5);
                    Integer numValueOf3 = Integer.valueOf(iHashCode5);
                    y28Var5 = y28Var4;
                    nr nrVar11 = l43.g;
                    bjf.j(nrVar11, qc5Var, numValueOf3);
                    e43 e43Var3 = l43.h;
                    bjf.i(qc5Var, e43Var3);
                    nr nrVar12 = l43.d;
                    bjf.j(nrVar12, qc5Var, modifierF5);
                    modifier2 = modifier;
                    Modifier modifierE3 = dmd.b(acf.a(m8b.c, p1aVarB), L(tcf.d(4293519849L), tcf.d(4281743939L), qc5Var), cjf.a).e(modifierB);
                    js7 js7VarC6 = my0.c(mm5.e, false);
                    int iHashCode6 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM6 = qc5Var.m();
                    Modifier modifierF6 = gjf.f(qc5Var, modifierE3);
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    bjf.j(nrVar9, qc5Var, js7VarC6);
                    bjf.j(nrVar10, qc5Var, gx8VarM6);
                    ih1.o(iHashCode6, qc5Var, nrVar11, qc5Var, e43Var3);
                    bjf.j(nrVar12, qc5Var, modifierF6);
                    z4 = uu1Var instanceof su1;
                    uueVar = re3.a;
                    if (z4) {
                        qc5Var.e0(1971194924);
                        fn fnVar3 = ((su1) uu1Var).a;
                        Modifier modifierD3 = m8b.d(modifier2, 1.0f);
                        uz4 uz4Var3 = m8b.b;
                        z5 = false;
                        xse.b(fnVar3, str, modifierD3.e(uz4Var3), uueVar, null, qc5Var, ((i8 >> 3) & 112) | 24960, 232);
                        uc2Var2 = uc2Var;
                        wsd.g(uc2Var2, yc0Var, m8b.d(modifier2, 1.0f).e(uz4Var3), qc5Var, (i8 & 14) | 384);
                        qc5Var.q(false);
                    } else {
                        uc2Var2 = uc2Var;
                        z5 = false;
                        qc5Var.e0(1971716065);
                        if (yc0Var != null) {
                            bitmapK = yc0Var.k(uc2Var2);
                        } else {
                            bitmapK = null;
                        }
                        if (bitmapK == null) {
                            qc5Var.e0(1971716064);
                            qc5Var.q(false);
                        } else {
                            qc5Var.e0(1971716065);
                            xse.b(new fn(bitmapK), null, m8b.d(modifier2, 1.0f).e(m8b.b), uueVar, null, qc5Var, 25008, 232);
                            qc5Var.q(false);
                        }
                        qc5Var.q(false);
                    }
                    qc5Var.q(true);
                    if (ud2Var4 == 0) {
                        qc5Var.e0(-1367511985);
                        qc5Var.q(z5);
                    } else {
                        qc5Var.e0(-1367511985);
                        qc5Var.q(z5);
                    }
                    qc5Var.q(true);
                    qc5Var.q(z5);
                }
                bb5Var2 = bb5Var3;
                y28Var2 = y28Var5;
                d5 = d3;
                d4 = d6;
                ud2Var2 = ud2Var4;
            } else {
                uc2Var2 = uc2Var;
                qc5Var.Y();
                d4 = d2;
                y28Var2 = y28Var;
                bb5Var2 = bb5Var;
                d5 = d3;
                ud2Var2 = ud2Var;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                final uc2 uc2Var5 = uc2Var2;
                sm9VarU.d = new bb5() { // from class: u62
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iH = bc3.h(i | 1);
                        int iH2 = bc3.h(i2);
                        e72.p(uc2Var5, id0Var, str, m72Var, n32Var, str2, function1, d5, d4, ud2Var2, y28Var2, bb5Var2, (Composer) obj, iH, iH2, i3);
                        return iic.a;
                    }
                };
            }
        }
        i10 |= 48;
        if ((i8 & 306783379) == 306783378) {
            z = true;
        } else {
            z = true;
        }
        if (qc5Var.V(i8 & 1, z)) {
            if (i14 != 0) {
                d3 = null;
            }
            if (i15 != 0) {
                d6 = null;
            } else {
                d6 = d2;
            }
            if (i6 != 0) {
                ud2Var3 = null;
            } else {
                ud2Var3 = ud2Var;
            }
            if (i9 != 0) {
                y28Var3 = null;
            } else {
                y28Var3 = y28Var;
            }
            if (i12 != 0) {
                bb5Var3 = null;
            } else {
                bb5Var3 = bb5Var;
            }
            if (m72Var.a == l72.c) {
                f = 16.0f;
            } else {
                f = 10.0f;
            }
            p1aVarB = q1a.b(f);
            float fC4 = ((p24) qc5Var.k(h63.h)).c();
            if (d3 != null) {
                dDoubleValue = d3.doubleValue();
            } else {
                dDoubleValue = 320.0d;
            }
            ud2Var4 = ud2Var3;
            a73 a73Var4 = (a73) id0Var.d;
            yc0Var = (yc0) id0Var.i;
            uu1Var = (uu1) a73Var4.invoke(str5, Double.valueOf(dDoubleValue * ((double) fC4)));
            if (uu1Var.equals(ru1.a)) {
                qc5Var.e0(1130370542);
                int i19 = i8 >> 9;
                q(str3, n32Var2, str4, function1, 0, 0, false, qc5Var, ((i8 >> 6) & 14) | (i19 & 112) | (i19 & 896) | (i19 & 7168), 112);
                qc5Var.q(false);
                uc2Var2 = uc2Var;
                y28Var5 = y28Var3;
                ud2Var4 = ud2Var4;
            } else {
                qc5Var.e0(681901080);
                dB = pj1.b(((yc0Var != null || (dA = yc0Var.b(uc2Var)) == null) && (dA = uc2Var.a()) == null) ? 1.3333333333333333d : dA.doubleValue(), 0.8d, 2.0d);
                modifierB = r08.b;
                if (d3 != null) {
                    modifierA = m8b.l(modifierB, (float) d3.doubleValue());
                } else if (d6 != null) {
                    modifierA = m8b.f(m8b.d(modifierB, 1.0f), (float) d6.doubleValue());
                } else {
                    modifierA = b7d.a(m8b.d(modifierB, 1.0f), (float) dB);
                }
                if (bb5Var3 == null) {
                    qc5Var.e0(682310776);
                    z3 = false;
                    qc5Var.q(false);
                    y28Var4 = y28Var3;
                    modifier = modifierB;
                } else {
                    qc5Var.e0(682369552);
                    if (y28Var3 != 0) {
                        y28Var4 = y28Var3;
                        r28VarL = ipb.l(new oz2("plain"), y28Var4);
                    } else {
                        y28Var4 = y28Var3;
                        r28VarL = null;
                    }
                    if ((i10 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zI2 = z2 | qc5Var.i(uc2Var);
                    objS = qc5Var.S();
                    if (zI2) {
                        objS = new mw1(3, bb5Var3, uc2Var);
                        qc5Var.o0(objS);
                    } else {
                        objS = new mw1(3, bb5Var3, uc2Var);
                        qc5Var.o0(objS);
                    }
                    modifierB = mx1.B(modifierB, r28VarL, null, false, null, null, (ma5) objS, qc5Var, 30);
                    modifier = modifierB;
                    z3 = false;
                    qc5Var.q(false);
                }
                js7 js7VarC7 = my0.c(mm5.a, z3);
                int iHashCode7 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM7 = qc5Var.m();
                Modifier modifierF7 = gjf.f(qc5Var, modifierA);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                nr nrVar13 = l43.f;
                bjf.j(nrVar13, qc5Var, js7VarC7);
                nr nrVar14 = l43.e;
                bjf.j(nrVar14, qc5Var, gx8VarM7);
                Integer numValueOf4 = Integer.valueOf(iHashCode7);
                y28Var5 = y28Var4;
                nr nrVar15 = l43.g;
                bjf.j(nrVar15, qc5Var, numValueOf4);
                e43 e43Var4 = l43.h;
                bjf.i(qc5Var, e43Var4);
                nr nrVar16 = l43.d;
                bjf.j(nrVar16, qc5Var, modifierF7);
                modifier2 = modifier;
                Modifier modifierE4 = dmd.b(acf.a(m8b.c, p1aVarB), L(tcf.d(4293519849L), tcf.d(4281743939L), qc5Var), cjf.a).e(modifierB);
                js7 js7VarC8 = my0.c(mm5.e, false);
                int iHashCode8 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM8 = qc5Var.m();
                Modifier modifierF8 = gjf.f(qc5Var, modifierE4);
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                bjf.j(nrVar13, qc5Var, js7VarC8);
                bjf.j(nrVar14, qc5Var, gx8VarM8);
                ih1.o(iHashCode8, qc5Var, nrVar15, qc5Var, e43Var4);
                bjf.j(nrVar16, qc5Var, modifierF8);
                z4 = uu1Var instanceof su1;
                uueVar = re3.a;
                if (z4) {
                    qc5Var.e0(1971194924);
                    fn fnVar4 = ((su1) uu1Var).a;
                    Modifier modifierD4 = m8b.d(modifier2, 1.0f);
                    uz4 uz4Var4 = m8b.b;
                    z5 = false;
                    xse.b(fnVar4, str, modifierD4.e(uz4Var4), uueVar, null, qc5Var, ((i8 >> 3) & 112) | 24960, 232);
                    uc2Var2 = uc2Var;
                    wsd.g(uc2Var2, yc0Var, m8b.d(modifier2, 1.0f).e(uz4Var4), qc5Var, (i8 & 14) | 384);
                    qc5Var.q(false);
                } else {
                    uc2Var2 = uc2Var;
                    z5 = false;
                    qc5Var.e0(1971716065);
                    if (yc0Var != null) {
                        bitmapK = yc0Var.k(uc2Var2);
                    } else {
                        bitmapK = null;
                    }
                    if (bitmapK == null) {
                        qc5Var.e0(1971716064);
                        qc5Var.q(false);
                    } else {
                        qc5Var.e0(1971716065);
                        xse.b(new fn(bitmapK), null, m8b.d(modifier2, 1.0f).e(m8b.b), uueVar, null, qc5Var, 25008, 232);
                        qc5Var.q(false);
                    }
                    qc5Var.q(false);
                }
                qc5Var.q(true);
                if (ud2Var4 == 0) {
                    qc5Var.e0(-1367511985);
                    qc5Var.q(z5);
                } else {
                    qc5Var.e0(-1367511985);
                    qc5Var.q(z5);
                }
                qc5Var.q(true);
                qc5Var.q(z5);
            }
            bb5Var2 = bb5Var3;
            y28Var2 = y28Var5;
            d5 = d3;
            d4 = d6;
            ud2Var2 = ud2Var4;
        } else {
            uc2Var2 = uc2Var;
            qc5Var.Y();
            d4 = d2;
            y28Var2 = y28Var;
            bb5Var2 = bb5Var;
            d5 = d3;
            ud2Var2 = ud2Var;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            final uc2 uc2Var6 = uc2Var2;
            sm9VarU.d = new bb5() { // from class: u62
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iH = bc3.h(i | 1);
                    int iH2 = bc3.h(i2);
                    e72.p(uc2Var6, id0Var, str, m72Var, n32Var, str2, function1, d5, d4, ud2Var2, y28Var2, bb5Var2, (Composer) obj, iH, iH2, i3);
                    return iic.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0131  */
    /* JADX WARN: Code duplicated, block: B:101:0x0133  */
    /* JADX WARN: Code duplicated, block: B:104:0x013d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x013f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0147  */
    /* JADX WARN: Code duplicated, block: B:114:0x0192  */
    /* JADX WARN: Code duplicated, block: B:116:0x0197  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:123:0x01be  */
    /* JADX WARN: Code duplicated, block: B:124:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:127:0x01c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:131:0x020e A[LOOP:0: B:129:0x0208->B:131:0x020e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:134:0x028d  */
    /* JADX WARN: Code duplicated, block: B:137:0x029b  */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d7 A[PHI: r5 r9 r14
      0x00d7: PHI (r5v19 int) = (r5v14 int), (r5v11 int), (r5v20 int) binds: [B:84:0x00e8, B:75:0x00d3, B:76:0x00d5] A[DONT_GENERATE, DONT_INLINE]
      0x00d7: PHI (r9v13 int) = (r9v7 int), (r9v5 int), (r9v5 int) binds: [B:84:0x00e8, B:75:0x00d3, B:76:0x00d5] A[DONT_GENERATE, DONT_INLINE]
      0x00d7: PHI (r14v18 int) = (r14v4 int), (r14v3 int), (r14v3 int) binds: [B:84:0x00e8, B:75:0x00d3, B:76:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:88:0x0106  */
    /* JADX WARN: Code duplicated, block: B:89:0x0108  */
    /* JADX WARN: Code duplicated, block: B:92:0x010f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0112  */
    /* JADX WARN: Code duplicated, block: B:96:0x0122  */
    /* JADX WARN: Code duplicated, block: B:97:0x0124  */
    public static final void q(final String str, final n32 n32Var, final String str2, final Function1 function1, int i, int i2, boolean z, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        boolean z2;
        int i8;
        boolean z3;
        final boolean z4;
        final int i9;
        final int i10;
        qc5 qc5Var;
        sm9 sm9VarU;
        int i11;
        int i12;
        int i13;
        boolean zJ;
        float fD0;
        boolean z5;
        int i14;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        Object objS;
        su suVarB;
        String str3;
        int i15;
        boolean z10;
        LinkedHashMap linkedHashMap;
        Iterator it;
        Object obj;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-1876164963);
        int i16 = (i3 & 6) == 0 ? (qc5Var2.g(str) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i16 |= qc5Var2.g(n32Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i16 |= qc5Var2.g(str2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i16 |= qc5Var2.i(function1) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                i5 = i;
                int i17 = qc5Var2.e(i5) ? 16384 : 8192;
                i16 |= i17;
            } else {
                i5 = i;
            }
            i16 |= i17;
        } else {
            i5 = i;
        }
        int i18 = i4 & 32;
        if (i18 == 0) {
            if ((196608 & i3) == 0) {
                i6 = i2;
                i16 |= qc5Var2.e(i6) ? 131072 : 65536;
            }
            i7 = i4 & 64;
            if (i7 != 0) {
                i16 |= 1572864;
                z2 = z;
            } else {
                z2 = z;
                if ((i3 & 1572864) == 0) {
                    if (qc5Var2.h(z2)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i16 |= i8;
                }
            }
            if ((i16 & 599187) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (qc5Var2.V(i16 & 1, z3)) {
                qc5Var2.a0();
                if ((i3 & 1) != 0 || qc5Var2.D()) {
                    if ((i4 & 16) != 0) {
                        i16 &= -57345;
                        i5 = 5;
                    }
                    if (i18 != 0) {
                        i6 = Integer.MAX_VALUE;
                    }
                    if (i7 != 0) {
                        i11 = i5;
                        z2 = false;
                    }
                    i12 = i16;
                    i13 = i6;
                    qc5Var2.r();
                    zJ = J(qc5Var2);
                    fD0 = ((p24) qc5Var2.k(h63.h)).d0();
                    if ((i12 & 14) == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    i14 = i12 & 112;
                    if (i14 == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean zD = z5 | z6 | qc5Var2.d(fD0);
                    if ((i12 & 896) == 256) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean zH = z7 | zD | qc5Var2.h(zJ);
                    if ((i12 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = zH | z8;
                    objS = qc5Var2.S();
                    j48 j48Var = s43.a;
                    if (z9 || objS == j48Var) {
                        Set set = v42.a;
                        suVarB = v42.b(str, n32Var, fD0, function1, zJ);
                        if (str2 != null && str2.length() != 0) {
                            suVarB = v42.a(suVarB, str2, zJ);
                        }
                        objS = suVarB;
                        qc5Var2.o0(objS);
                    }
                    su suVar = (su) objS;
                    i6c i6cVarG = G(n32Var.a, n32Var.b, n32Var.d, ((Number) qc5Var2.k(a)).doubleValue() * n32Var.a, qc5Var2, 0, 0);
                    if (z2) {
                        str3 = "tnum";
                    } else {
                        str3 = null;
                    }
                    i6c i6cVarA = i6c.a(i6cVarG, 0L, 0L, null, null, str3, 0L, i11, 0L, null, null, 16744383);
                    int i19 = i11;
                    if (i13 == Integer.MAX_VALUE) {
                        i15 = 1;
                    } else {
                        i15 = 2;
                    }
                    if (i14 == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    Object objS2 = qc5Var2.S();
                    obj = objS2;
                    if (z10 || objS2 == j48Var) {
                        Set set2 = v42.a;
                        Map mapG = jq7.g(new lr8("apple-logo-text", new qv2(n32Var.d)), new lr8("apple-logo-link", new qv2(n32Var.e.a)));
                        linkedHashMap = new LinkedHashMap(kq7.d(mapG.size()));
                        for (it = mapG.entrySet().iterator(); it.hasNext(); it = it) {
                            Map.Entry entry = (Map.Entry) it.next();
                            linkedHashMap.put(entry.getKey(), new t86(new t09(paf.g(0.6557143f, 8589934592L), 1, paf.g(0.81f, 8589934592L)), new z23(new u42(((qv2) entry.getValue()).a, 0), true, -1695122297)));
                        }
                        qc5Var2.o0(linkedHashMap);
                        obj = linkedHashMap;
                    }
                    qc5 qc5Var3 = qc5Var2;
                    c5c.e(suVar, null, 0L, 0L, 0L, null, 0L, i15, false, i13, 0, (Map) obj, null, i6cVarA, qc5Var3, 0, (i12 >> 3) & 57344, 176126);
                    z4 = z2;
                    i10 = i13;
                    i9 = i19;
                    qc5Var = qc5Var3;
                } else {
                    qc5Var2.Y();
                    if ((i4 & 16) != 0) {
                        i16 &= -57345;
                    }
                }
                i11 = i5;
                i12 = i16;
                i13 = i6;
                qc5Var2.r();
                zJ = J(qc5Var2);
                fD0 = ((p24) qc5Var2.k(h63.h)).d0();
                if ((i12 & 14) == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                i14 = i12 & 112;
                if (i14 == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean zD2 = z5 | z6 | qc5Var2.d(fD0);
                if ((i12 & 896) == 256) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean zH2 = z7 | zD2 | qc5Var2.h(zJ);
                if ((i12 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = zH2 | z8;
                objS = qc5Var2.S();
                j48 j48Var2 = s43.a;
                if (z9) {
                    Set set3 = v42.a;
                    suVarB = v42.b(str, n32Var, fD0, function1, zJ);
                    if (str2 != null) {
                        suVarB = v42.a(suVarB, str2, zJ);
                    }
                    objS = suVarB;
                    qc5Var2.o0(objS);
                } else {
                    Set set4 = v42.a;
                    suVarB = v42.b(str, n32Var, fD0, function1, zJ);
                    if (str2 != null) {
                        suVarB = v42.a(suVarB, str2, zJ);
                    }
                    objS = suVarB;
                    qc5Var2.o0(objS);
                }
                su suVar2 = (su) objS;
                i6c i6cVarG2 = G(n32Var.a, n32Var.b, n32Var.d, ((Number) qc5Var2.k(a)).doubleValue() * n32Var.a, qc5Var2, 0, 0);
                if (z2) {
                    str3 = "tnum";
                } else {
                    str3 = null;
                }
                i6c i6cVarA2 = i6c.a(i6cVarG2, 0L, 0L, null, null, str3, 0L, i11, 0L, null, null, 16744383);
                int i110 = i11;
                if (i13 == Integer.MAX_VALUE) {
                    i15 = 1;
                } else {
                    i15 = 2;
                }
                if (i14 == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                Object objS3 = qc5Var2.S();
                obj = objS3;
                if (z10) {
                    Set set5 = v42.a;
                    Map mapG2 = jq7.g(new lr8("apple-logo-text", new qv2(n32Var.d)), new lr8("apple-logo-link", new qv2(n32Var.e.a)));
                    linkedHashMap = new LinkedHashMap(kq7.d(mapG2.size()));
                    while (it.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it.next();
                        linkedHashMap.put(entry2.getKey(), new t86(new t09(paf.g(0.6557143f, 8589934592L), 1, paf.g(0.81f, 8589934592L)), new z23(new u42(((qv2) entry2.getValue()).a, 0), true, -1695122297)));
                    }
                    qc5Var2.o0(linkedHashMap);
                    obj = linkedHashMap;
                } else {
                    Set set6 = v42.a;
                    Map mapG3 = jq7.g(new lr8("apple-logo-text", new qv2(n32Var.d)), new lr8("apple-logo-link", new qv2(n32Var.e.a)));
                    linkedHashMap = new LinkedHashMap(kq7.d(mapG3.size()));
                    while (it.hasNext()) {
                        Map.Entry entry3 = (Map.Entry) it.next();
                        linkedHashMap.put(entry3.getKey(), new t86(new t09(paf.g(0.6557143f, 8589934592L), 1, paf.g(0.81f, 8589934592L)), new z23(new u42(((qv2) entry3.getValue()).a, 0), true, -1695122297)));
                    }
                    qc5Var2.o0(linkedHashMap);
                    obj = linkedHashMap;
                }
                qc5 qc5Var4 = qc5Var2;
                c5c.e(suVar2, null, 0L, 0L, 0L, null, 0L, i15, false, i13, 0, (Map) obj, null, i6cVarA2, qc5Var4, 0, (i12 >> 3) & 57344, 176126);
                z4 = z2;
                i10 = i13;
                i9 = i110;
                qc5Var = qc5Var4;
            } else {
                qc5 qc5Var5 = qc5Var2;
                qc5Var5.Y();
                z4 = z2;
                i9 = i5;
                i10 = i6;
                qc5Var = qc5Var5;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new bb5() { // from class: k62
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        e72.q(str, n32Var, str2, function1, i9, i10, z4, (Composer) obj2, bc3.h(i3 | 1), i4);
                        return iic.a;
                    }
                };
            }
        }
        i16 |= 196608;
        i6 = i2;
        i7 = i4 & 64;
        if (i7 != 0) {
            i16 |= 1572864;
            z2 = z;
        } else {
            z2 = z;
            if ((i3 & 1572864) == 0) {
                if (qc5Var2.h(z2)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i16 |= i8;
            }
        }
        if ((i16 & 599187) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (qc5Var2.V(i16 & 1, z3)) {
            qc5Var2.a0();
            if ((i3 & 1) != 0) {
                if ((i4 & 16) != 0) {
                    i16 &= -57345;
                    i5 = 5;
                }
                if (i18 != 0) {
                    i6 = Integer.MAX_VALUE;
                }
                if (i7 != 0) {
                    i11 = i5;
                    z2 = false;
                } else {
                    i11 = i5;
                }
            } else {
                if ((i4 & 16) != 0) {
                    i16 &= -57345;
                    i5 = 5;
                }
                if (i18 != 0) {
                    i6 = Integer.MAX_VALUE;
                }
                if (i7 != 0) {
                    i11 = i5;
                    z2 = false;
                } else {
                    i11 = i5;
                }
            }
            i12 = i16;
            i13 = i6;
            qc5Var2.r();
            zJ = J(qc5Var2);
            fD0 = ((p24) qc5Var2.k(h63.h)).d0();
            if ((i12 & 14) == 4) {
                z5 = true;
            } else {
                z5 = false;
            }
            i14 = i12 & 112;
            if (i14 == 32) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean zD3 = z5 | z6 | qc5Var2.d(fD0);
            if ((i12 & 896) == 256) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean zH3 = z7 | zD3 | qc5Var2.h(zJ);
            if ((i12 & 7168) == 2048) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = zH3 | z8;
            objS = qc5Var2.S();
            j48 j48Var3 = s43.a;
            if (z9) {
                Set set7 = v42.a;
                suVarB = v42.b(str, n32Var, fD0, function1, zJ);
                if (str2 != null) {
                    suVarB = v42.a(suVarB, str2, zJ);
                }
                objS = suVarB;
                qc5Var2.o0(objS);
            } else {
                Set set8 = v42.a;
                suVarB = v42.b(str, n32Var, fD0, function1, zJ);
                if (str2 != null) {
                    suVarB = v42.a(suVarB, str2, zJ);
                }
                objS = suVarB;
                qc5Var2.o0(objS);
            }
            su suVar3 = (su) objS;
            i6c i6cVarG3 = G(n32Var.a, n32Var.b, n32Var.d, ((Number) qc5Var2.k(a)).doubleValue() * n32Var.a, qc5Var2, 0, 0);
            if (z2) {
                str3 = "tnum";
            } else {
                str3 = null;
            }
            i6c i6cVarA3 = i6c.a(i6cVarG3, 0L, 0L, null, null, str3, 0L, i11, 0L, null, null, 16744383);
            int i111 = i11;
            if (i13 == Integer.MAX_VALUE) {
                i15 = 1;
            } else {
                i15 = 2;
            }
            if (i14 == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            Object objS4 = qc5Var2.S();
            obj = objS4;
            if (z10) {
                Set set9 = v42.a;
                Map mapG4 = jq7.g(new lr8("apple-logo-text", new qv2(n32Var.d)), new lr8("apple-logo-link", new qv2(n32Var.e.a)));
                linkedHashMap = new LinkedHashMap(kq7.d(mapG4.size()));
                while (it.hasNext()) {
                    Map.Entry entry4 = (Map.Entry) it.next();
                    linkedHashMap.put(entry4.getKey(), new t86(new t09(paf.g(0.6557143f, 8589934592L), 1, paf.g(0.81f, 8589934592L)), new z23(new u42(((qv2) entry4.getValue()).a, 0), true, -1695122297)));
                }
                qc5Var2.o0(linkedHashMap);
                obj = linkedHashMap;
            } else {
                Set set10 = v42.a;
                Map mapG5 = jq7.g(new lr8("apple-logo-text", new qv2(n32Var.d)), new lr8("apple-logo-link", new qv2(n32Var.e.a)));
                linkedHashMap = new LinkedHashMap(kq7.d(mapG5.size()));
                while (it.hasNext()) {
                    Map.Entry entry5 = (Map.Entry) it.next();
                    linkedHashMap.put(entry5.getKey(), new t86(new t09(paf.g(0.6557143f, 8589934592L), 1, paf.g(0.81f, 8589934592L)), new z23(new u42(((qv2) entry5.getValue()).a, 0), true, -1695122297)));
                }
                qc5Var2.o0(linkedHashMap);
                obj = linkedHashMap;
            }
            qc5 qc5Var6 = qc5Var2;
            c5c.e(suVar3, null, 0L, 0L, 0L, null, 0L, i15, false, i13, 0, (Map) obj, null, i6cVarA3, qc5Var6, 0, (i12 >> 3) & 57344, 176126);
            z4 = z2;
            i10 = i13;
            i9 = i111;
            qc5Var = qc5Var6;
        } else {
            qc5 qc5Var7 = qc5Var2;
            qc5Var7.Y();
            z4 = z2;
            i9 = i5;
            i10 = i6;
            qc5Var = qc5Var7;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: k62
                @Override // defpackage.bb5
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    e72.q(str, n32Var, str2, function1, i9, i10, z4, (Composer) obj2, bc3.h(i3 | 1), i4);
                    return iic.a;
                }
            };
        }
    }

    public static final void r(g72 g72Var, m72 m72Var, long j, Composer composer, int i) {
        int i2;
        Integer num = g72Var.b;
        double d = m72Var.b;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1815704662);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(g72Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var.g(m72Var) : qc5Var.i(m72Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.f(j) ? 256 : 128;
        }
        if (qc5Var.V(i2 & 1, (i2 & 147) != 146)) {
            Boolean bool = g72Var.c;
            nf4 nf4Var = a;
            if (num != null) {
                qc5Var.e0(-1135452613);
                double d2 = m72Var.c;
                c5c.d(num + ".", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, G(d2, null, j, ((Number) qc5Var.k(nf4Var)).doubleValue() * d2, qc5Var, i2 & 896, 2), qc5Var, 0, 0, 131070);
                qc5Var = qc5Var;
                qc5Var.q(false);
            } else if (bool != null) {
                qc5Var.e0(-1135440394);
                String str = bool.equals(Boolean.TRUE) ? "☑" : "☐";
                double d3 = m72Var.c;
                c5c.d(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, G(d3, null, j, ((Number) qc5Var.k(nf4Var)).doubleValue() * d3, qc5Var, i2 & 896, 2), qc5Var, 0, 0, 131070);
                qc5Var = qc5Var;
                qc5Var.q(false);
            } else {
                int i3 = g72Var.a;
                r08 r08Var = r08.b;
                if (i3 == 0) {
                    qc5Var.e0(-1135428554);
                    my0.a(dmd.b(m8b.l(xbf.l(r08Var, 0.0f, (float) ((9.0d * d) - 2.0d), 0.0f, 0.0f, 13), 4.0f), L(qv2.c(0.35f, qv2.b), qv2.c(0.55f, qv2.e), qc5Var), q1a.a), qc5Var, 0);
                    qc5Var.q(false);
                } else {
                    qc5Var.e0(-1135419046);
                    my0.a(pxe.c(m8b.l(xbf.l(r08Var, 0.0f, (float) ((9.0d * d) - 2.5d), 0.0f, 0.0f, 13), 5.0f), 1.0f, L(qv2.c(0.35f, qv2.b), qv2.c(0.55f, qv2.e), qc5Var), q1a.a), qc5Var, 0);
                    qc5Var.q(false);
                }
            }
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new ve9(g72Var, m72Var, j, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0184  */
    /* JADX WARN: Code duplicated, block: B:107:0x018d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0191  */
    /* JADX WARN: Code duplicated, block: B:110:0x0196  */
    /* JADX WARN: Code duplicated, block: B:112:0x019a  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:117:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:122:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:125:0x0208  */
    /* JADX WARN: Code duplicated, block: B:126:0x0213  */
    /* JADX WARN: Code duplicated, block: B:129:0x0219  */
    /* JADX WARN: Code duplicated, block: B:132:0x026c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0273  */
    /* JADX WARN: Code duplicated, block: B:136:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:137:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:144:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:146:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:147:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:150:0x0313  */
    /* JADX WARN: Code duplicated, block: B:151:0x0317  */
    /* JADX WARN: Code duplicated, block: B:154:0x038f  */
    /* JADX WARN: Code duplicated, block: B:157:0x039b  */
    /* JADX WARN: Code duplicated, block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:81:0x00de  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:86:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:90:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0102  */
    /* JADX WARN: Code duplicated, block: B:92:0x010b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0146  */
    /* JADX WARN: Code duplicated, block: B:98:0x0155  */
    /* JADX WARN: Code duplicated, block: B:99:0x015c  */
    public static final void s(final o52 o52Var, final boolean z, final boolean z2, final boolean z3, final boolean z4, final p52 p52Var, final g9c g9cVar, final y28 y28Var, final ma5 ma5Var, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z5;
        qc5 qc5Var;
        Modifier modifier3;
        sm9 sm9VarU;
        r08 r08Var;
        long jD;
        boolean zJ;
        long j;
        long jB;
        String str;
        String strG;
        p24 p24Var;
        int iZ0;
        String str2;
        int iZ1;
        int iZ2;
        boolean z6;
        int i4;
        int i5;
        f05 f05VarA;
        float f;
        ykb ykbVarB;
        boolean zG;
        Object objS;
        r28 r28Var;
        int i6;
        qc5 qc5Var2;
        float fS;
        f63 f63Var;
        nr nrVar;
        nr nrVar2;
        nr nrVar3;
        e43 e43Var;
        nr nrVar4;
        Modifier modifierP;
        long j2;
        qc5 qc5Var3 = (qc5) composer;
        qc5Var3.g0(-1736162313);
        if ((i & 6) == 0) {
            i3 = (qc5Var3.i(o52Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= qc5Var3.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= qc5Var3.h(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= qc5Var3.h(z3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= qc5Var3.h(z4) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= qc5Var3.g(p52Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= qc5Var3.i(g9cVar) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= qc5Var3.i(y28Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= qc5Var3.i(ma5Var) ? 67108864 : 33554432;
        }
        int i7 = i2 & 512;
        if (i7 == 0) {
            if ((805306368 & i) == 0) {
                modifier2 = modifier;
                i3 |= qc5Var3.g(modifier2) ? 536870912 : 268435456;
            }
            if ((306783379 & i3) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (qc5Var3.V(i3 & 1, z5)) {
                r08Var = r08.b;
                if (i7 != 0) {
                    modifier2 = r08Var;
                }
                jD = tcf.d(4292549149L);
                zJ = J(qc5Var3);
                if (!o52Var.d) {
                    if (z) {
                        jD = E(g9cVar, "textInverse", qv2.e, zJ);
                    } else {
                        jD = E(g9cVar, "textPrimary", qv2.b, zJ);
                    }
                }
                j = jD;
                boolean z7 = p52Var.i;
                g9cVar.getClass();
                int i8 = i3;
                modifier3 = modifier2;
                jB = B(z7, E(g9cVar, "surfaceCard", qv2.e, zJ), g9cVar, zJ, y28Var, qc5Var3, ((i8 >> 12) & 896) | ((i8 >> 9) & 57344));
                if (z) {
                    jB = E(g9cVar, "actionPrimary", qv2.b, zJ);
                }
                long j3 = jB;
                str = o52Var.a;
                if (str != null) {
                    w50 w50Var = w50.a;
                    strG = w50.g(str);
                } else {
                    strG = null;
                }
                p24Var = (p24) qc5Var3.k(h63.h);
                iZ0 = p24Var.z0(20.0f);
                str2 = strG;
                iZ1 = p24Var.z0((float) p52Var.f);
                iZ2 = p24Var.z0((float) p52Var.e);
                if (z2 || str2 != null) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                i4 = ((iZ0 * 2) - iZ1) - iZ2;
                if (i4 < 0) {
                    i4 = 0;
                }
                if (z6) {
                    i5 = i4 / 2;
                } else {
                    i5 = iZ0;
                }
                if (z6) {
                    iZ0 = i4 - (i4 / 2);
                }
                f05VarA = A(y28Var);
                if (z3) {
                    f = 0.5f;
                } else {
                    f = 1.0f;
                }
                int i9 = iZ0;
                ykbVarB = as.b(f, f05VarA, "button-lock", qc5Var3, 3072, 20);
                zG = qc5Var3.g(ykbVarB);
                objS = qc5Var3.S();
                if (zG || objS == s43.a) {
                    objS = new cv0(ykbVarB, 9);
                    qc5Var3.o0(objS);
                }
                Modifier modifierB = dmd.b(acf.a(m8b.b(w2f.e(modifier3, (Function1) objS), 0.0f, (float) p52Var.b, 1), q1a.a(50)), j3, cjf.a);
                if (y28Var != null) {
                    r28Var = (r28) y28Var.a.get("press-scale");
                } else {
                    r28Var = null;
                }
                i6 = i8 >> 6;
                Modifier modifierB2 = mx1.B(modifierB, r28Var, in5.b, z4, null, mx1.z(g9cVar, j3, y28Var != null ? (r28) y28Var.a.get("press-scale") : null, null, zJ, 4), ma5Var, qc5Var3, 8);
                qc5Var2 = qc5Var3;
                uk3 uk3Var = t18.a;
                Modifier modifierL = xbf.l(mf5.a(modifierB2, t18.o(f05VarA)), p24Var.S(i5), 0.0f, p24Var.S(i9), 0.0f, 10);
                es0 es0Var = mm5.y1;
                if (str2 == null) {
                    fS = p24Var.S(iZ2);
                } else {
                    fS = (float) p52Var.d;
                }
                z1a z1aVarA = y1a.a(new z30(fS, true, new oq3(15)), es0Var, qc5Var2, 48);
                int iHashCode = Long.hashCode(qc5Var2.T);
                gx8 gx8VarM = qc5Var2.m();
                Modifier modifierF = gjf.f(qc5Var2, modifierL);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var2.i0();
                if (qc5Var2.S) {
                    qc5Var2.l(f63Var);
                } else {
                    qc5Var2.r0();
                }
                nrVar = l43.f;
                bjf.j(nrVar, qc5Var2, z1aVarA);
                nrVar2 = l43.e;
                bjf.j(nrVar2, qc5Var2, gx8VarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                nrVar3 = l43.g;
                bjf.j(nrVar3, qc5Var2, numValueOf);
                e43Var = l43.h;
                bjf.i(qc5Var2, e43Var);
                nrVar4 = l43.d;
                bjf.j(nrVar4, qc5Var2, modifierF);
                if (z2 && str2 == null) {
                    qc5Var2.e0(-2087061585);
                    qc5Var2.q(false);
                    j2 = j;
                } else {
                    qc5Var2.e0(-2087695845);
                    if (str2 != null) {
                        modifierP = m8b.l(r08Var, (float) p52Var.c);
                    } else {
                        modifierP = m8b.p(r08Var, p24Var.S(iZ1));
                    }
                    js7 js7VarC = my0.c(mm5.e, false);
                    int iHashCode2 = Long.hashCode(qc5Var2.T);
                    gx8 gx8VarM2 = qc5Var2.m();
                    Modifier modifierF2 = gjf.f(qc5Var2, modifierP);
                    qc5Var2.i0();
                    if (qc5Var2.S) {
                        qc5Var2.l(f63Var);
                    } else {
                        qc5Var2.r0();
                    }
                    bjf.j(nrVar, qc5Var2, js7VarC);
                    bjf.j(nrVar2, qc5Var2, gx8VarM2);
                    ih1.o(iHashCode2, qc5Var2, nrVar3, qc5Var2, e43Var);
                    bjf.j(nrVar4, qc5Var2, modifierF2);
                    j2 = j;
                    llf.b(Boolean.valueOf(z2), null, f05VarA, "button-head", xse.k(-44864653, new yu1(p52Var, j2, str2), qc5Var2), qc5Var2, (i6 & 14) | 27648, 2);
                    qc5Var2 = qc5Var2;
                    qc5Var2.q(true);
                    qc5Var2.q(false);
                }
                qc5 qc5Var4 = qc5Var2;
                c5c.d(o52Var.b, null, 0L, 0L, null, null, 0L, null, 0L, 2, false, p52Var.h, 0, G(p52Var.c, w65.c, j2, 0.0d, qc5Var4, 48, 8), qc5Var4, 0, 384, 110590);
                qc5Var = qc5Var4;
                qc5Var.q(true);
            } else {
                qc5Var = qc5Var3;
                qc5Var.Y();
                modifier3 = modifier2;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                final Modifier modifier4 = modifier3;
                sm9VarU.d = new bb5() { // from class: q62
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        e72.s(o52Var, z, z2, z3, z4, p52Var, g9cVar, y28Var, ma5Var, modifier4, (Composer) obj, bc3.h(i | 1), i2);
                        return iic.a;
                    }
                };
            }
        }
        i3 |= 805306368;
        modifier2 = modifier;
        if ((306783379 & i3) != 306783378) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (qc5Var3.V(i3 & 1, z5)) {
            r08Var = r08.b;
            if (i7 != 0) {
                modifier2 = r08Var;
            }
            jD = tcf.d(4292549149L);
            zJ = J(qc5Var3);
            if (!o52Var.d) {
                if (z) {
                    jD = E(g9cVar, "textInverse", qv2.e, zJ);
                } else {
                    jD = E(g9cVar, "textPrimary", qv2.b, zJ);
                }
            }
            j = jD;
            boolean z8 = p52Var.i;
            g9cVar.getClass();
            int i10 = i3;
            modifier3 = modifier2;
            jB = B(z8, E(g9cVar, "surfaceCard", qv2.e, zJ), g9cVar, zJ, y28Var, qc5Var3, ((i10 >> 12) & 896) | ((i10 >> 9) & 57344));
            if (z) {
                jB = E(g9cVar, "actionPrimary", qv2.b, zJ);
            }
            long j4 = jB;
            str = o52Var.a;
            if (str != null) {
                w50 w50Var2 = w50.a;
                strG = w50.g(str);
            } else {
                strG = null;
            }
            p24Var = (p24) qc5Var3.k(h63.h);
            iZ0 = p24Var.z0(20.0f);
            str2 = strG;
            iZ1 = p24Var.z0((float) p52Var.f);
            iZ2 = p24Var.z0((float) p52Var.e);
            if (z2) {
                z6 = false;
            } else {
                z6 = false;
            }
            i4 = ((iZ0 * 2) - iZ1) - iZ2;
            if (i4 < 0) {
                i4 = 0;
            }
            if (z6) {
                i5 = i4 / 2;
            } else {
                i5 = iZ0;
            }
            if (z6) {
                iZ0 = i4 - (i4 / 2);
            }
            f05VarA = A(y28Var);
            if (z3) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            int i11 = iZ0;
            ykbVarB = as.b(f, f05VarA, "button-lock", qc5Var3, 3072, 20);
            zG = qc5Var3.g(ykbVarB);
            objS = qc5Var3.S();
            if (zG) {
                objS = new cv0(ykbVarB, 9);
                qc5Var3.o0(objS);
            } else {
                objS = new cv0(ykbVarB, 9);
                qc5Var3.o0(objS);
            }
            Modifier modifierB3 = dmd.b(acf.a(m8b.b(w2f.e(modifier3, (Function1) objS), 0.0f, (float) p52Var.b, 1), q1a.a(50)), j4, cjf.a);
            if (y28Var != null) {
                r28Var = (r28) y28Var.a.get("press-scale");
            } else {
                r28Var = null;
            }
            i6 = i10 >> 6;
            Modifier modifierB4 = mx1.B(modifierB3, r28Var, in5.b, z4, null, mx1.z(g9cVar, j4, y28Var != null ? (r28) y28Var.a.get("press-scale") : null, null, zJ, 4), ma5Var, qc5Var3, 8);
            qc5Var2 = qc5Var3;
            uk3 uk3Var2 = t18.a;
            Modifier modifierL2 = xbf.l(mf5.a(modifierB4, t18.o(f05VarA)), p24Var.S(i5), 0.0f, p24Var.S(i11), 0.0f, 10);
            es0 es0Var2 = mm5.y1;
            if (str2 == null) {
                fS = p24Var.S(iZ2);
            } else {
                fS = (float) p52Var.d;
            }
            z1a z1aVarA2 = y1a.a(new z30(fS, true, new oq3(15)), es0Var2, qc5Var2, 48);
            int iHashCode3 = Long.hashCode(qc5Var2.T);
            gx8 gx8VarM3 = qc5Var2.m();
            Modifier modifierF3 = gjf.f(qc5Var2, modifierL2);
            m43.r.getClass();
            f63Var = l43.b;
            qc5Var2.i0();
            if (qc5Var2.S) {
                qc5Var2.l(f63Var);
            } else {
                qc5Var2.r0();
            }
            nrVar = l43.f;
            bjf.j(nrVar, qc5Var2, z1aVarA2);
            nrVar2 = l43.e;
            bjf.j(nrVar2, qc5Var2, gx8VarM3);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            nrVar3 = l43.g;
            bjf.j(nrVar3, qc5Var2, numValueOf2);
            e43Var = l43.h;
            bjf.i(qc5Var2, e43Var);
            nrVar4 = l43.d;
            bjf.j(nrVar4, qc5Var2, modifierF3);
            if (z2) {
                qc5Var2.e0(-2087695845);
                if (str2 != null) {
                    modifierP = m8b.l(r08Var, (float) p52Var.c);
                } else {
                    modifierP = m8b.p(r08Var, p24Var.S(iZ1));
                }
                js7 js7VarC2 = my0.c(mm5.e, false);
                int iHashCode4 = Long.hashCode(qc5Var2.T);
                gx8 gx8VarM4 = qc5Var2.m();
                Modifier modifierF4 = gjf.f(qc5Var2, modifierP);
                qc5Var2.i0();
                if (qc5Var2.S) {
                    qc5Var2.l(f63Var);
                } else {
                    qc5Var2.r0();
                }
                bjf.j(nrVar, qc5Var2, js7VarC2);
                bjf.j(nrVar2, qc5Var2, gx8VarM4);
                ih1.o(iHashCode4, qc5Var2, nrVar3, qc5Var2, e43Var);
                bjf.j(nrVar4, qc5Var2, modifierF4);
                j2 = j;
                llf.b(Boolean.valueOf(z2), null, f05VarA, "button-head", xse.k(-44864653, new yu1(p52Var, j2, str2), qc5Var2), qc5Var2, (i6 & 14) | 27648, 2);
                qc5Var2 = qc5Var2;
                qc5Var2.q(true);
                qc5Var2.q(false);
            } else {
                qc5Var2.e0(-2087695845);
                if (str2 != null) {
                    modifierP = m8b.l(r08Var, (float) p52Var.c);
                } else {
                    modifierP = m8b.p(r08Var, p24Var.S(iZ1));
                }
                js7 js7VarC3 = my0.c(mm5.e, false);
                int iHashCode5 = Long.hashCode(qc5Var2.T);
                gx8 gx8VarM5 = qc5Var2.m();
                Modifier modifierF5 = gjf.f(qc5Var2, modifierP);
                qc5Var2.i0();
                if (qc5Var2.S) {
                    qc5Var2.l(f63Var);
                } else {
                    qc5Var2.r0();
                }
                bjf.j(nrVar, qc5Var2, js7VarC3);
                bjf.j(nrVar2, qc5Var2, gx8VarM5);
                ih1.o(iHashCode5, qc5Var2, nrVar3, qc5Var2, e43Var);
                bjf.j(nrVar4, qc5Var2, modifierF5);
                j2 = j;
                llf.b(Boolean.valueOf(z2), null, f05VarA, "button-head", xse.k(-44864653, new yu1(p52Var, j2, str2), qc5Var2), qc5Var2, (i6 & 14) | 27648, 2);
                qc5Var2 = qc5Var2;
                qc5Var2.q(true);
                qc5Var2.q(false);
            }
            qc5 qc5Var5 = qc5Var2;
            c5c.d(o52Var.b, null, 0L, 0L, null, null, 0L, null, 0L, 2, false, p52Var.h, 0, G(p52Var.c, w65.c, j2, 0.0d, qc5Var5, 48, 8), qc5Var5, 0, 384, 110590);
            qc5Var = qc5Var5;
            qc5Var.q(true);
        } else {
            qc5Var = qc5Var3;
            qc5Var.Y();
            modifier3 = modifier2;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            final Modifier modifier5 = modifier3;
            sm9VarU.d = new bb5() { // from class: q62
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    e72.s(o52Var, z, z2, z3, z4, p52Var, g9cVar, y28Var, ma5Var, modifier5, (Composer) obj, bc3.h(i | 1), i2);
                    return iic.a;
                }
            };
        }
    }

    public static final void t(es0 es0Var, Modifier modifier, z23 z23Var, Composer composer, int i, int i2) {
        int i3;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1323819130);
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 = i | 384;
        } else {
            i3 = (qc5Var.g(modifier) ? 256 : 128) | i;
        }
        if (qc5Var.V(i3 & 1, (i3 & 1171) != 1170)) {
            if (i4 != 0) {
                modifier = r08.b;
            }
            Object objS = qc5Var.S();
            if (objS == s43.a) {
                objS = new im1(es0Var, 2);
                qc5Var.o0(objS);
            }
            js7 js7Var = (js7) objS;
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifier);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, js7Var);
            bjf.j(l43.e, qc5Var, gx8VarM);
            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
            bjf.i(qc5Var, l43.h);
            bjf.j(l43.d, qc5Var, modifierF);
            hh3.u(6, z23Var, qc5Var, true);
        } else {
            qc5Var.Y();
        }
        Modifier modifier2 = modifier;
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new xg(es0Var, modifier2, z23Var, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0162  */
    public static final void u(r72 r72Var, m72 m72Var, g9c g9cVar, String str, Function1 function1, Composer composer, int i) {
        int i2;
        int i3;
        long j;
        boolean z;
        boolean z2;
        n32 n32Var;
        boolean z3;
        m72 m72Var2 = m72Var;
        List list = r72Var.a;
        ds0 ds0Var = mm5.A1;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1579894654);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(r72Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var.g(m72Var2) : qc5Var.i(m72Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.i(g9cVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var.g(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var.i(function1) ? 16384 : 8192;
        }
        if (qc5Var.V(i2 & 1, (i2 & 9363) != 9362)) {
            List listM = list.isEmpty() ? bn4.a : kv2.m(list);
            ArrayList arrayListE0 = jv2.e0(listM, r72Var.b);
            long j2 = qv2.b;
            long jE = E(g9cVar, "textPrimary", j2, J(qc5Var));
            long jE2 = E(g9cVar, "textSecondary", qv2.c, J(qc5Var));
            Set set = v42.a;
            long jC = v42.c(g9cVar, J(qc5Var));
            long jE3 = E(g9cVar, "borderHairline", qv2.c(0.1f, j2), J(qc5Var));
            List list2 = listM;
            iw2 iw2VarA = hw2.a(new z30(5.0f, true, new oq3(14)), ds0Var, qc5Var, 6);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            r08 r08Var = r08.b;
            Modifier modifierF = gjf.f(qc5Var, r08Var);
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
            qc5Var.e0(-1485694758);
            int size = arrayListE0.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayListE0.get(i5);
                int i6 = i5 + 1;
                int i7 = i4 + 1;
                if (i4 < 0) {
                    kv2.s();
                    throw null;
                }
                List list3 = (List) obj;
                if (list3.size() >= 2) {
                    boolean z4 = i4 < list2.size();
                    if (z4) {
                        z = false;
                    } else {
                        List list4 = ug2.d;
                        if (e9f.f(list3)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (z) {
                        qc5Var.e0(-1533880582);
                        qc5Var.q(false);
                        i3 = size;
                        z2 = z4;
                        double d = 15.0d * m72Var2.b;
                        w65 w65Var = w65.c;
                        n32Var = new n32(d, w65Var, w65Var, jE, new qv2(jC));
                    } else {
                        i3 = size;
                        z2 = z4;
                        if (z2) {
                            qc5Var.e0(-1533875069);
                            n32 n32Var2 = new n32(m72Var2.c, w65.c, w65.e, L(qv2.c(0.3f, qv2.b), tcf.d(4287731619L), qc5Var), new qv2(jC));
                            qc5Var.q(false);
                            n32Var = n32Var2;
                        } else {
                            qc5Var.e0(-1533864435);
                            qc5Var.q(false);
                            n32Var = new n32(m72Var2.c, w65.b, m72Var2.d, jE2, new qv2(jC));
                        }
                    }
                    n32 n32Var3 = (z || z2) ? n32Var : new n32(m72Var2.c, w65.b, m72Var2.d, jE, new qv2(jC));
                    iw2 iw2VarA2 = hw2.a(new z30(8.0f, true, new oq3(14)), ds0Var, qc5Var, 6);
                    int iHashCode2 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM2 = qc5Var.m();
                    Modifier modifierF2 = gjf.f(qc5Var, r08Var);
                    m43.r.getClass();
                    f63 f63Var2 = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var2);
                    } else {
                        qc5Var.r0();
                    }
                    bjf.j(l43.f, qc5Var, iw2VarA2);
                    bjf.j(l43.e, qc5Var, gx8VarM2);
                    bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode2));
                    bjf.i(qc5Var, l43.h);
                    bjf.j(l43.d, qc5Var, modifierF2);
                    if (z) {
                        qc5Var.e0(-2121386174);
                        z3 = false;
                        my0.a(dmd.b(m8b.f(xbf.l(m8b.d(r08Var, 1.0f), 0.0f, 3.0f, 0.0f, 0.0f, 13), 1.0f), jE3, cjf.a), qc5Var, 0);
                        qc5Var.q(false);
                    } else {
                        z3 = false;
                        qc5Var.e0(-2121081537);
                        qc5Var.q(false);
                    }
                    j = jC;
                    t(mm5.Z, null, xse.k(-282509761, new vl1(list3, n32Var, str, function1, n32Var3, 3), qc5Var), qc5Var, 3126, 4);
                    qc5Var.q(true);
                } else {
                    i3 = size;
                    i6 = i6;
                    arrayListE0 = arrayListE0;
                    j = jC;
                }
                r08Var = r08Var;
                arrayListE0 = arrayListE0;
                jC = j;
                i5 = i6;
                m72Var2 = m72Var;
                jE3 = jE3;
                i4 = i7;
                size = i3;
            }
            qc5Var.q(false);
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new j62(r72Var, m72Var, g9cVar, str, function1, i, 0);
        }
    }

    public static final void v(r72 r72Var, m72 m72Var, g9c g9cVar, String str, Function1 function1, Composer composer, int i) {
        int i2;
        boolean z;
        ds0 ds0Var = mm5.A1;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(156377837);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(r72Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var.g(m72Var) : qc5Var.i(m72Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.i(g9cVar) ? 256 : 128;
        }
        String str2 = str;
        if ((i & 3072) == 0) {
            i2 |= qc5Var.g(str2) ? 2048 : 1024;
        }
        Function1 function2 = function1;
        if ((i & 24576) == 0) {
            i2 |= qc5Var.i(function2) ? 16384 : 8192;
        }
        if (qc5Var.V(i2 & 1, (i2 & 9363) != 9362)) {
            long jE = E(g9cVar, "textPrimary", qv2.b, J(qc5Var));
            Set set = v42.a;
            long jC = v42.c(g9cVar, J(qc5Var));
            iw2 iw2VarA = hw2.a(new z30(10.0f, true, new oq3(14)), ds0Var, qc5Var, 6);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            r08 r08Var = r08.b;
            Modifier modifierF = gjf.f(qc5Var, r08Var);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            int i3 = i2;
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
            qc5Var.e0(609210635);
            ArrayList arrayList = r72Var.b;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                List list = (List) obj;
                qc5Var.e0(1705683567);
                if (list.isEmpty()) {
                    qc5Var.q(false);
                } else {
                    ArrayList arrayList2 = arrayList;
                    iw2 iw2VarA2 = hw2.a(new z30(2.0f, true, new oq3(14)), ds0Var, qc5Var, 6);
                    int i5 = size;
                    int iHashCode2 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM2 = qc5Var.m();
                    Modifier modifierF2 = gjf.f(qc5Var, r08Var);
                    m43.r.getClass();
                    f63 f63Var2 = l43.b;
                    qc5Var.i0();
                    ds0 ds0Var2 = ds0Var;
                    if (qc5Var.S) {
                        qc5Var.l(f63Var2);
                    } else {
                        qc5Var.r0();
                    }
                    bjf.j(l43.f, qc5Var, iw2VarA2);
                    bjf.j(l43.e, qc5Var, gx8VarM2);
                    bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode2));
                    bjf.i(qc5Var, l43.h);
                    bjf.j(l43.d, qc5Var, modifierF2);
                    r08 r08Var2 = r08Var;
                    int i6 = (i3 >> 3) & 8064;
                    long j = jC;
                    q((String) list.get(0), new n32(m72Var.c, w65.c, w65.e, jE, new qv2(jC)), str2, function2, 0, 0, false, qc5Var, i6, 112);
                    List listJ = jv2.J(list, 1);
                    ArrayList arrayList3 = new ArrayList(kv2.d(listJ, 10));
                    Iterator it = listJ.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(sob.k0((String) it.next()).toString());
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size2 = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        if (((String) obj2).length() > 0) {
                            arrayList4.add(obj2);
                        }
                    }
                    String strV = jv2.V(arrayList4, " · ", null, null, null, 62);
                    if (strV.length() > 0) {
                        qc5Var.e0(-96255045);
                        q(strV, new n32(m72Var.c, w65.b, m72Var.d, L(qv2.c(0.6f, qv2.b), qv2.c(0.8f, qv2.e), qc5Var), new qv2(j)), str, function1, 0, 0, false, qc5Var, i6, 112);
                        z = false;
                        qc5Var.q(false);
                    } else {
                        z = false;
                        qc5Var.e0(-95751481);
                        qc5Var.q(false);
                    }
                    qc5Var.q(true);
                    qc5Var.q(z);
                    str2 = str;
                    function2 = function1;
                    jC = j;
                    r08Var = r08Var2;
                    size = i5;
                    arrayList = arrayList2;
                    ds0Var = ds0Var2;
                }
            }
            qc5Var.q(false);
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new j62(r72Var, m72Var, g9cVar, str, function1, i, 2);
        }
    }

    public static final void w(final String str, final double d, final long j, Double d2, Composer composer, final int i, final int i2) {
        Double d3;
        int i3;
        final Double d4;
        sm9 sm9VarU;
        bb5 bb5Var;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-439935011);
        int i4 = (qc5Var.g(str) ? 4 : 2) | i | (qc5Var.c(d) ? 32 : 16);
        if ((i & 384) == 0) {
            i4 |= qc5Var.f(j) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 = i4 | 3072;
            d3 = d2;
        } else {
            d3 = d2;
            i3 = i4 | (qc5Var.g(d3) ? 2048 : 1024);
        }
        if (qc5Var.V(i3 & 1, (i3 & 1171) != 1170)) {
            d4 = i5 != 0 ? null : d3;
            if (str != null) {
                w50 w50Var = w50.a;
                String strG = w50.g(str);
                if (strG != null) {
                    Modifier modifierL = m8b.l(r08.b, (float) (d4 != null ? d4.doubleValue() : d));
                    double dDoubleValue = (d4 != null ? d4.doubleValue() : d) - d;
                    if (dDoubleValue < 0.0d) {
                        dDoubleValue = 0.0d;
                    }
                    w50Var.a(strG, xbf.h(modifierL, ((float) dDoubleValue) / 2.0f), new qv2(j), null, null, qc5Var, (i3 & 896) | 196608, 24);
                }
                sm9VarU.d = bb5Var;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                final int i6 = 0;
                bb5Var = new bb5() { // from class: t62
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        int i7 = i6;
                        iic iicVar = iic.a;
                        int i8 = i;
                        switch (i7) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iH = bc3.h(i8 | 1);
                                e72.w(str, d, j, d4, (Composer) obj, iH, i2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iH2 = bc3.h(i8 | 1);
                                e72.w(str, d, j, d4, (Composer) obj, iH2, i2);
                                break;
                        }
                        return iicVar;
                    }
                };
                sm9VarU.d = bb5Var;
            }
            return;
        }
        qc5Var.Y();
        d4 = d3;
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            final int i7 = 1;
            bb5Var = new bb5() { // from class: t62
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    int i8 = i7;
                    iic iicVar = iic.a;
                    int i9 = i;
                    switch (i8) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iH = bc3.h(i9 | 1);
                            e72.w(str, d, j, d4, (Composer) obj, iH, i2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iH2 = bc3.h(i9 | 1);
                            e72.w(str, d, j, d4, (Composer) obj, iH2, i2);
                            break;
                    }
                    return iicVar;
                }
            };
            sm9VarU.d = bb5Var;
        }
    }

    public static final void x(final String str, final boolean z, final q72 q72Var, final m72 m72Var, final long j, final long j2, final String str2, final Function1 function1, Composer composer, final int i) {
        lr8 lr8Var;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1181930555);
        int i2 = i | (qc5Var.g(str) ? 4 : 2) | (qc5Var.h(z) ? 32 : 16) | (qc5Var.e(q72Var == null ? -1 : q72Var.ordinal()) ? 256 : 128) | (qc5Var.g(m72Var) ? 2048 : 1024) | (qc5Var.f(j) ? 16384 : 8192) | (qc5Var.f(j2) ? 131072 : 65536) | (qc5Var.g(str2) ? 1048576 : 524288) | (qc5Var.i(function1) ? 8388608 : 4194304);
        if (qc5Var.V(i2 & 1, (4793491 & i2) != 4793490)) {
            int i3 = q72Var == null ? -1 : d72.a[q72Var.ordinal()];
            if (i3 != 1) {
                lr8Var = i3 != 2 ? new lr8(new c1c(5), mm5.a) : new lr8(new c1c(6), mm5.c);
            } else {
                lr8Var = new lr8(new c1c(3), mm5.b);
            }
            int i4 = ((c1c) lr8Var.a).a;
            zh zhVar = (zh) lr8Var.b;
            Modifier modifierI = xbf.i(r08.b, 12.0f, 8.0f);
            js7 js7VarC = my0.c(zhVar, false);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierI);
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
            int i5 = i2 >> 12;
            q(str, new n32(m72Var.c, z ? m72Var.d : w65.b, m72Var.d, j, new qv2(j2)), str2, function1, i4, 0, false, qc5Var, (i2 & 14) | (i5 & 896) | (i5 & 7168), 96);
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5(str, z, q72Var, m72Var, j, j2, str2, function1, i) { // from class: z62
                public final /* synthetic */ Function1 X;
                public final /* synthetic */ String a;
                public final /* synthetic */ boolean b;
                public final /* synthetic */ q72 c;
                public final /* synthetic */ m72 d;
                public final /* synthetic */ long e;
                public final /* synthetic */ long f;
                public final /* synthetic */ String g;

                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iH = bc3.h(1);
                    e72.x(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.X, (Composer) obj, iH);
                    return iic.a;
                }
            };
        }
    }

    public static final void y(final int i, final int i2, final int i3, final z23 z23Var, Composer composer, final int i4) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1028117849);
        int i5 = (qc5Var.e(i) ? 4 : 2) | i4 | (qc5Var.e(i2) ? 32 : 16) | (qc5Var.e(i3) ? 256 : 128);
        if (qc5Var.V(i5 & 1, (i5 & 1171) != 1170)) {
            boolean z = ((i5 & 14) == 4) | ((i5 & 112) == 32) | ((i5 & 896) == 256);
            Object objS = qc5Var.S();
            if (z || objS == s43.a) {
                objS = new c72(i, i2, i3);
                qc5Var.o0(objS);
            }
            js7 js7Var = (js7) objS;
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, r08.b);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, js7Var);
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
            sm9VarU.d = new bb5(i, i2, i3, z23Var, i4) { // from class: y62
                public final /* synthetic */ int a;
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;
                public final /* synthetic */ z23 d;

                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iH = bc3.h(3073);
                    e72.y(this.a, this.b, this.c, this.d, (Composer) obj, iH);
                    return iic.a;
                }
            };
        }
    }

    public static final void z(final r72 r72Var, final m72 m72Var, g9c g9cVar, final String str, final Function1 function1, Composer composer, int i) {
        int i2;
        qc5 qc5Var;
        List list = r72Var.a;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-1424299168);
        if ((i & 6) == 0) {
            i2 = (qc5Var2.i(r72Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var2.g(m72Var) : qc5Var2.i(m72Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var2.i(g9cVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var2.g(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var2.i(function1) ? 16384 : 8192;
        }
        if (qc5Var2.V(i2 & 1, (i2 & 9363) != 9362)) {
            long j = qv2.b;
            final long jE = E(g9cVar, "borderHairline", qv2.c(0.1f, j), J(qc5Var2));
            final long jE2 = E(g9cVar, "textPrimary", j, J(qc5Var2));
            Set set = v42.a;
            final long jC = v42.c(g9cVar, J(qc5Var2));
            p1a p1aVarB = q1a.b(10.0f);
            boolean zIsEmpty = list.isEmpty();
            final int i3 = !zIsEmpty ? 1 : 0;
            final ArrayList arrayListE0 = jv2.e0(zIsEmpty ? bn4.a : kv2.m(list), r72Var.b);
            final int size = r72Var.c.size();
            qc5Var = qc5Var2;
            yxe.a(pxe.c(acf.a(m8b.d(r08.b, 1.0f), p1aVarB), 0.5f, jE, p1aVarB), null, xse.k(-1913431114, new Function3() { // from class: l62
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    zy0 zy0Var = (zy0) obj;
                    Composer composer2 = (Composer) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    zy0Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((qc5) composer2).g(zy0Var) ? 4 : 2;
                    }
                    qc5 qc5Var3 = (qc5) composer2;
                    if (qc5Var3.V(iIntValue & 1, (iIntValue & 19) != 18)) {
                        int iH = bd3.h(zy0Var.b);
                        Modifier modifierE = ojf.e(r08.b, ojf.g(qc5Var3));
                        js7 js7VarC = my0.c(mm5.a, false);
                        int iHashCode = Long.hashCode(qc5Var3.T);
                        gx8 gx8VarM = qc5Var3.m();
                        Modifier modifierF = gjf.f(qc5Var3, modifierE);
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
                        final ArrayList arrayList = arrayListE0;
                        int size2 = arrayList.size();
                        final int i4 = i3;
                        final int i5 = size;
                        final long j2 = jE;
                        final long j3 = jE2;
                        final long j4 = jC;
                        final m72 m72Var2 = m72Var;
                        final r72 r72Var2 = r72Var;
                        final String str2 = str;
                        final Function1 function2 = function1;
                        e72.y(i5, size2, iH, xse.k(582493282, new bb5() { // from class: w62
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj4, Object obj5) {
                                Composer composer3 = (Composer) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                boolean z = true;
                                qc5 qc5Var4 = (qc5) composer3;
                                if (qc5Var4.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    qc5Var4.e0(1430296815);
                                    ArrayList arrayList2 = arrayList;
                                    int size3 = arrayList2.size();
                                    int i6 = 0;
                                    int i7 = 0;
                                    while (true) {
                                        int i8 = i4;
                                        if (i7 >= size3) {
                                            qc5 qc5Var5 = qc5Var4;
                                            int i9 = i8;
                                            qc5Var5.q(false);
                                            long jL = e72.L(qv2.c(0.05f, qv2.b), qv2.c(0.08f, qv2.e), qc5Var5);
                                            int size4 = arrayList2.size() - 1;
                                            int i10 = 0;
                                            while (i10 < size4) {
                                                int i11 = i9;
                                                my0.a(dmd.b(r08.b, i10 < i11 ? j2 : jL, cjf.a), qc5Var5, 0);
                                                i10++;
                                                i9 = i11;
                                            }
                                            break;
                                        }
                                        Object obj6 = arrayList2.get(i7);
                                        int i12 = i7 + 1;
                                        int i13 = i6 + 1;
                                        if (i6 < 0) {
                                            kv2.s();
                                            throw null;
                                        }
                                        List list2 = (List) obj6;
                                        qc5Var4.e0(1430298471);
                                        int i14 = 0;
                                        while (i14 < i5) {
                                            String str3 = (String) jv2.Q(i14, list2);
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            int i15 = i8;
                                            qc5 qc5Var6 = qc5Var4;
                                            e72.x(str3, i6 < i8 ? z : false, (q72) jv2.Q(i14, r72Var2.c), m72Var2, j3, j4, str2, function2, qc5Var6, 0);
                                            i14++;
                                            list2 = list2;
                                            qc5Var4 = qc5Var6;
                                            z = z;
                                            i8 = i15;
                                        }
                                        qc5Var4.q(false);
                                        i7 = i12;
                                        i6 = i13;
                                    }
                                } else {
                                    qc5Var4.Y();
                                }
                                return iic.a;
                            }
                        }, qc5Var3), qc5Var3, 3072);
                        qc5Var3.q(true);
                    } else {
                        qc5Var3.Y();
                    }
                    return iic.a;
                }
            }, qc5Var), qc5Var, 3072, 6);
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new j62(r72Var, m72Var, g9cVar, str, function1, i, 1);
        }
    }
}
