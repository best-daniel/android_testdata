package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dm2 {
    public final nc6 a;
    public final cl2 b;
    public final oh2 c;
    public final wv1 d;
    public final pi2 e;
    public final ol5 f;
    public final iq g;
    public final iz1 h;

    public dm2(nc6 nc6Var, cl2 cl2Var, jp2 jp2Var, oh2 oh2Var, wv1 wv1Var, pi2 pi2Var, ol5 ol5Var, iq iqVar, iz1 iz1Var, iz1 iz1Var2) {
        jp2Var.getClass();
        oh2Var.getClass();
        wv1Var.getClass();
        ol5Var.getClass();
        this.a = nc6Var;
        this.b = cl2Var;
        this.c = oh2Var;
        this.d = wv1Var;
        this.e = pi2Var;
        this.f = ol5Var;
        this.g = iqVar;
        this.h = iz1Var;
    }

    public static tn2 m(tm2 tm2Var, Map map) {
        String str;
        map.getClass();
        sm2 sm2Var = tm2Var.d;
        rm2 rm2Var = sm2Var instanceof rm2 ? (rm2) sm2Var : null;
        if (rm2Var != null) {
            return new tn2((e02) map.get(rm2Var.a.a), (!tm2Var.g || (str = tm2Var.i) == null || map.get(str) == null) ? false : true);
        }
        return new tn2();
    }

    public final void a(boolean z, g9c g9cVar, y28 y28Var, Composer composer, int i) {
        g9c g9cVar2;
        float f;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1613973231);
        int i2 = i | (qc5Var.h(z) ? 4 : 2) | (qc5Var.i(g9cVar) ? 32 : 16) | (qc5Var.i(y28Var) ? 256 : 128) | (qc5Var.i(this) ? 2048 : 1024);
        if (qc5Var.V(i2 & 1, (i2 & 1171) != 1170)) {
            pi2 pi2Var = this.e;
            boolean z2 = ((nr1) pi2Var.invoke()).d;
            m92 m92Var = this.a.a.g().c;
            cm2 am2Var = (m92Var == null || !m92Var.b()) ? null : new am2(!((nr1) pi2Var.invoke()).d);
            r08 r08Var = r08.b;
            Modifier modifierL = xbf.l(m8b.d(r08Var, 1.0f), 0.0f, z ? 0.0f : 12.0f, 0.0f, 0.0f, 13);
            z1a z1aVarA = y1a.a(z2 ? kjd.b : kjd.a, mm5.z1, qc5Var, 48);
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
            bjf.j(l43.f, qc5Var, z1aVarA);
            bjf.j(l43.e, qc5Var, gx8VarM);
            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
            bjf.i(qc5Var, l43.h);
            bjf.j(l43.d, qc5Var, modifierF);
            if (am2Var == null || z2) {
                g9cVar2 = g9cVar;
                f = 12.0f;
                qc5Var.e0(16171573);
                qc5Var.q(false);
            } else {
                qc5Var.e0(16039916);
                int i3 = i2 << 3;
                g9cVar2 = g9cVar;
                f = 12.0f;
                g(am2Var, true, g9cVar2, false, qc5Var, (i3 & 896) | 32816 | (i3 & 57344), 8);
                i1f.a(qc5Var, m8b.p(r08Var, 12.0f));
                qc5Var.q(false);
            }
            mx1.o(g9cVar2, y28Var, qc5Var, (i2 >> 3) & 126);
            if (am2Var == null || !z2) {
                qc5Var.e0(16401717);
                qc5Var.q(false);
            } else {
                qc5Var.e0(16270060);
                i1f.a(qc5Var, m8b.p(r08Var, f));
                int i4 = i2 << 3;
                g(am2Var, true, g9cVar2, false, qc5Var, (i4 & 896) | 32816 | (i4 & 57344), 8);
                qc5Var.q(false);
            }
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new j02(this, z, g9cVar, y28Var, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(w02 w02Var, qu1 qu1Var, boolean z, g9c g9cVar, y28 y28Var, boolean z2, Composer composer, int i) {
        y28 y28Var2;
        qc5 qc5Var;
        boolean z3;
        w02 w02Var2 = w02Var;
        g9c g9cVar2 = g9cVar;
        nc6 nc6Var = this.a;
        a73 a73Var = nc6Var.w;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(1600418097);
        int i2 = i | (qc5Var2.i(w02Var2) ? 4 : 2) | (qc5Var2.i(qu1Var) ? 32 : 16) | (qc5Var2.h(z) ? 256 : 128) | (qc5Var2.i(g9cVar2) ? 2048 : 1024) | (qc5Var2.i(y28Var) ? 16384 : 8192) | (qc5Var2.h(z2) ? 131072 : 65536) | (qc5Var2.i(this) ? 1048576 : 524288);
        if (qc5Var2.V(i2 & 1, (599187 & i2) != 599186)) {
            x7a x7aVar = nc6Var.i;
            r28 r28Var = (r28) y28Var.a.get("press-scale");
            List list = qu1Var.b;
            a73 a73Var2 = a73Var;
            s7b s7bVar = new s7b(qu1Var.a, this.b.E, z2);
            yc0 yc0Var = nc6Var.g;
            boolean zG = qc5Var2.g(x7aVar) | qc5Var2.g(w02Var2.a);
            Object objS = qc5Var2.S();
            j48 j48Var = s43.a;
            if (zG || objS == j48Var) {
                objS = new ud2(x7aVar, new ey1(21, this, w02Var2));
                qc5Var2.o0(objS);
            }
            int i3 = i2 & 57344;
            j48 j48Var2 = j48Var;
            nc6 nc6Var2 = nc6Var;
            int i4 = 1048576;
            sv1.i(list, a73Var2, s7bVar, g9cVar, y28Var, z, null, null, yc0Var, (ud2) objS, qc5Var2, (i2 & 7168) | 512 | i3 | ((i2 << 9) & 458752) | 1073741824);
            qc5Var = qc5Var2;
            qc5Var.e0(403523964);
            Iterator it = qu1Var.c.iterator();
            while (it.hasNext()) {
                uc2 uc2Var = (uc2) it.next();
                boolean zI = ((i2 & 3670016) == i4 || qc5Var.i(this)) | qc5Var.i(uc2Var) | qc5Var.i(w02Var2);
                Object objS2 = qc5Var.S();
                j48Var2 = j48Var2;
                if (zI || objS2 == j48Var2) {
                    z3 = false;
                    objS2 = new pl2(this, uc2Var, w02Var2, 0 == true ? 1 : 0);
                    qc5Var.o0(objS2);
                } else {
                    z3 = false;
                }
                ma5 ma5Var = (ma5) objS2;
                if (uc2Var.i != null) {
                    qc5Var.e0(-375556857);
                    nc6 nc6Var3 = nc6Var2;
                    i0e.b(uc2Var, a73Var2, nc6Var3.g, nc6Var3.h, y28Var, null, ma5Var, qc5Var, i3);
                    qc5Var.q(z3);
                    nc6Var2 = nc6Var3;
                    i4 = 1048576;
                } else {
                    a73 a73Var3 = a73Var2;
                    nc6 nc6Var4 = nc6Var2;
                    qc5Var.e0(-375411374);
                    int i5 = (i2 >> 3) & 1008;
                    qc5 qc5Var3 = qc5Var;
                    r28 r28Var2 = r28Var;
                    sv1.b(uc2Var, z, g9cVar, r28Var2, nc6Var4.h, nc6Var4.g, (uc2Var.m || (w02Var2.b == v02.ASSISTANT && rg6.d(w02Var2.f, Boolean.FALSE))) ? true : z3, ma5Var, qc5Var3, i5);
                    qc5Var = qc5Var3;
                    qc5Var.q(z3);
                    w02Var2 = w02Var;
                    nc6Var2 = nc6Var4;
                    it = it;
                    a73Var2 = a73Var3;
                    i4 = 1048576;
                    r28Var = r28Var2;
                }
            }
            g9cVar2 = g9cVar;
            y28Var2 = y28Var;
            j48 j48Var3 = j48Var2;
            r28 r28Var3 = r28Var;
            nc6 nc6Var5 = nc6Var2;
            qc5Var.q(false);
            qc5Var.e0(403541000);
            for (gc2 gc2Var : qu1Var.d) {
                cc2 cc2Var = (cc2) nc6Var5.l0.invoke(gc2Var.a);
                z23 z23VarK = xse.k(977744969, new f21(3, g9cVar2, y28Var2, this), qc5Var);
                boolean zI2 = ((i2 & 3670016) == 1048576 || qc5Var.i(this)) | qc5Var.i(gc2Var);
                Object objS3 = qc5Var.S();
                if (zI2 || objS3 == j48Var3) {
                    objS3 = new mw1(22, this, gc2Var);
                    qc5Var.o0(objS3);
                }
                r28 r28Var4 = r28Var3;
                qc5 qc5Var4 = qc5Var;
                sv1.f(gc2Var, g9cVar2, r28Var4, cc2Var, z23VarK, (ma5) objS3, qc5Var4, ((i2 >> 6) & 112) | 24576);
                r28Var3 = r28Var4;
                qc5Var = qc5Var4;
            }
            qc5Var.q(false);
            Iterator it2 = qu1Var.e.iterator();
            while (it2.hasNext()) {
                sv1.l(((w42) it2.next()).a(), g9cVar2, qc5Var, (i2 >> 6) & 112);
            }
        } else {
            y28Var2 = y28Var;
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new zl2(this, w02Var, qu1Var, z, g9cVar2, y28Var2, z2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0222  */
    /* JADX WARN: Code duplicated, block: B:126:0x022b  */
    /* JADX WARN: Code duplicated, block: B:133:0x0248  */
    /* JADX WARN: Code duplicated, block: B:137:0x025e  */
    /* JADX WARN: Code duplicated, block: B:144:0x0276  */
    /* JADX WARN: Code duplicated, block: B:150:0x028a  */
    /* JADX WARN: Code duplicated, block: B:157:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:161:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:168:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:172:0x02de  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v26, types: [bb5] */
    /* JADX WARN: Type inference failed for: r23v2, types: [y32] */
    /* JADX WARN: Type inference failed for: r27v4, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r27v6, types: [java.lang.Double] */
    public final void c(tm2 tm2Var, String str, tn2 tn2Var, ma5 ma5Var, ma5 ma5Var2, g9c g9cVar, y28 y28Var, boolean z, Composer composer, int i) throws Throwable {
        qc5 qc5Var;
        int i2;
        ma5 ma5Var3;
        String strJ;
        boolean z2;
        g9c g9cVar2;
        int i3;
        sm2 sm2Var;
        j48 j48Var;
        String str2;
        int i4;
        j48 j48Var2;
        qc5 qc5Var2;
        int i5;
        j48 j48Var3;
        boolean z3;
        Object objS;
        sm2 sm2Var2;
        boolean z4;
        boolean zI;
        Object objS2;
        boolean z5;
        boolean zI2;
        Object objS3;
        boolean z6;
        boolean zI3;
        Object objS4;
        boolean z7;
        boolean zI4;
        Object objS5;
        boolean z8 = tm2Var.o;
        v7 v7Var = this.b.E;
        nc6 nc6Var = this.a;
        g83 g83Var = nc6Var.J;
        a73 a73Var = nc6Var.w;
        a73 a73Var2 = nc6Var.k0;
        eu1 eu1Var = nc6Var.j0;
        b12 b12Var = nc6Var.a;
        qc5 qc5Var3 = (qc5) composer;
        qc5Var3.g0(-1801368722);
        int i6 = i | (qc5Var3.i(tm2Var) ? 4 : 2) | (qc5Var3.g(str) ? 32 : 16) | (qc5Var3.g(tn2Var) ? 256 : 128) | (qc5Var3.i(ma5Var) ? 2048 : 1024) | (qc5Var3.i(ma5Var2) ? 16384 : 8192) | (qc5Var3.i(g9cVar) ? 131072 : 65536) | (qc5Var3.i(y28Var) ? 1048576 : 524288) | (qc5Var3.h(z) ? 8388608 : 4194304) | (qc5Var3.i(this) ? 67108864 : 33554432);
        if (qc5Var3.V(i6 & 1, (i6 & 38347923) != 38347922)) {
            j48 j48Var4 = s43.a;
            if (z) {
                i2 = 234881024;
                qc5Var3.e0(1041109094);
                qc5Var3.q(false);
                ma5Var3 = mx1.d;
            } else {
                i2 = 234881024;
                qc5Var3.e0(1041161298);
                boolean z9 = ((i6 & 234881024) == 67108864 || qc5Var3.i(this)) | ((i6 & 14) == 4 || qc5Var3.i(tm2Var));
                Object objS6 = qc5Var3.S();
                if (z9 || objS6 == j48Var4) {
                    objS6 = new rl2(this, tm2Var, 2);
                    qc5Var3.o0(objS6);
                }
                ma5Var3 = (ma5) objS6;
                qc5Var3.q(false);
            }
            ma5 ma5Var4 = ma5Var3;
            sm2 sm2Var3 = tm2Var.d;
            String str3 = tm2Var.p;
            Object objK = null;
            if (sm2Var3 instanceof rm2) {
                qc5Var3.e0(1041378980);
                w02 w02Var = ((rm2) sm2Var3).a;
                String strI = b12Var.i();
                boolean z10 = tm2Var.g;
                boolean z11 = tm2Var.h;
                y32 y32Var = str3 != null ? (y32) eu1Var.invoke(str3) : null;
                int i7 = i6 & i2;
                boolean z12 = i7 == 67108864 || qc5Var3.i(this);
                Object objS7 = qc5Var3.S();
                if (z12 || objS7 == j48Var4) {
                    i4 = i7;
                    j48Var2 = j48Var4;
                    qc5Var2 = qc5Var3;
                    i5 = 67108864;
                    q1 q1Var = new q1(1, this, dm2.class, "jumpToQuoted", "jumpToQuoted(Lcom/pickle/client/protocol/wire/ChatReplyRef;)V", 0, 9);
                    qc5Var2.o0(q1Var);
                    objS7 = q1Var;
                } else {
                    qc5Var2 = qc5Var3;
                    j48Var2 = j48Var4;
                    i5 = 67108864;
                    i4 = i7;
                }
                xp6 xp6Var = (xp6) objS7;
                List list = tm2Var.l;
                m92 m92Var = b12Var.g().c;
                boolean zD = rg6.d(m92Var != null ? m92Var.b : null, "character_direct");
                e02 e02Var = tn2Var.a;
                boolean z13 = !z;
                yc0 yc0Var = nc6Var.g;
                ea0 ea0Var = nc6Var.h;
                x7a x7aVar = nc6Var.i;
                ?? r27 = r25.K != null ? (Double) g83Var.invoke(r25.a) : null;
                boolean z14 = (i4 == i5 || qc5Var2.i(this)) | ((i6 & 14) == 4 || qc5Var2.i(tm2Var));
                Object objS8 = qc5Var2.S();
                if (z14) {
                    j48Var3 = j48Var2;
                } else {
                    j48Var3 = j48Var2;
                    if (objS8 == j48Var3) {
                    }
                    Function1 function1 = (Function1) objS8;
                    Function1 function2 = (Function1) xp6Var;
                    if (i4 != i5 || qc5Var2.i(this)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objS = qc5Var2.S();
                    if (z3 || objS == j48Var3) {
                        objS = new ul2(this, 1);
                        qc5Var2.o0(objS);
                    }
                    Function1 function3 = (Function1) objS;
                    if (i4 != 67108864 || qc5Var2.i(this)) {
                        sm2Var2 = sm2Var3;
                        z4 = true;
                    } else {
                        sm2Var2 = sm2Var3;
                        z4 = false;
                    }
                    zI = z4 | qc5Var2.i(sm2Var2);
                    objS2 = qc5Var2.S();
                    if (zI || objS2 == j48Var3) {
                        objS2 = new kl2(this, sm2Var2, 1);
                        qc5Var2.o0(objS2);
                    }
                    ma5 ma5Var5 = (ma5) objS2;
                    if (i4 != 67108864 || qc5Var2.i(this)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zI2 = z5 | qc5Var2.i(sm2Var2);
                    objS3 = qc5Var2.S();
                    if (zI2 || objS3 == j48Var3) {
                        objS3 = new ol2(this, sm2Var2, 3);
                        qc5Var2.o0(objS3);
                    }
                    Function1 function4 = (Function1) objS3;
                    if (i4 != 67108864 || qc5Var2.i(this)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    zI3 = z6 | qc5Var2.i(sm2Var2);
                    objS4 = qc5Var2.S();
                    if (zI3 || objS4 == j48Var3) {
                        objS4 = new kl2(this, sm2Var2, 2);
                        qc5Var2.o0(objS4);
                    }
                    ma5 ma5Var6 = (ma5) objS4;
                    if (i4 != 67108864 || qc5Var2.i(this)) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zI4 = z7 | qc5Var2.i(sm2Var2);
                    objS5 = qc5Var2.S();
                    if (zI4 || objS5 == j48Var3) {
                        objS5 = new kl2(this, sm2Var2, 3);
                        qc5Var2.o0(objS5);
                    }
                    qc5 qc5Var4 = qc5Var2;
                    mx1.q(w02Var, strI, a73Var, z10, z11, str, function1, function2, function3, list, g9cVar, y28Var, v7Var, z13, yc0Var, ea0Var, x7aVar, r27, ma5Var5, function4, ma5Var4, ma5Var, ma5Var2, null, y32Var, a73Var2, ma5Var6, (ma5) objS5, zD, false, null, e02Var, qc5Var4, (i6 << 12) & 458752, ((i6 >> 15) & 126) | 512, (i6 >> 6) & 1008, 1619001344, 0);
                    qc5Var = qc5Var4;
                    qc5Var.q(false);
                }
                objS8 = new vl2(this, tm2Var, 4);
                qc5Var2.o0(objS8);
                Function1 function5 = (Function1) objS8;
                Function1 function6 = (Function1) xp6Var;
                if (i4 != i5) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                objS = qc5Var2.S();
                if (z3) {
                    objS = new ul2(this, 1);
                    qc5Var2.o0(objS);
                } else {
                    objS = new ul2(this, 1);
                    qc5Var2.o0(objS);
                }
                Function1 function7 = (Function1) objS;
                if (i4 != 67108864) {
                    sm2Var2 = sm2Var3;
                    z4 = true;
                } else {
                    sm2Var2 = sm2Var3;
                    z4 = true;
                }
                zI = z4 | qc5Var2.i(sm2Var2);
                objS2 = qc5Var2.S();
                if (zI) {
                    objS2 = new kl2(this, sm2Var2, 1);
                    qc5Var2.o0(objS2);
                } else {
                    objS2 = new kl2(this, sm2Var2, 1);
                    qc5Var2.o0(objS2);
                }
                ma5 ma5Var7 = (ma5) objS2;
                if (i4 != 67108864) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                zI2 = z5 | qc5Var2.i(sm2Var2);
                objS3 = qc5Var2.S();
                if (zI2) {
                    objS3 = new ol2(this, sm2Var2, 3);
                    qc5Var2.o0(objS3);
                } else {
                    objS3 = new ol2(this, sm2Var2, 3);
                    qc5Var2.o0(objS3);
                }
                Function1 function8 = (Function1) objS3;
                if (i4 != 67108864) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                zI3 = z6 | qc5Var2.i(sm2Var2);
                objS4 = qc5Var2.S();
                if (zI3) {
                    objS4 = new kl2(this, sm2Var2, 2);
                    qc5Var2.o0(objS4);
                } else {
                    objS4 = new kl2(this, sm2Var2, 2);
                    qc5Var2.o0(objS4);
                }
                ma5 ma5Var8 = (ma5) objS4;
                if (i4 != 67108864) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                zI4 = z7 | qc5Var2.i(sm2Var2);
                objS5 = qc5Var2.S();
                if (zI4) {
                    objS5 = new kl2(this, sm2Var2, 3);
                    qc5Var2.o0(objS5);
                } else {
                    objS5 = new kl2(this, sm2Var2, 3);
                    qc5Var2.o0(objS5);
                }
                qc5 qc5Var5 = qc5Var2;
                mx1.q(w02Var, strI, a73Var, z10, z11, str, function5, function6, function7, list, g9cVar, y28Var, v7Var, z13, yc0Var, ea0Var, x7aVar, r27, ma5Var7, function8, ma5Var4, ma5Var, ma5Var2, null, y32Var, a73Var2, ma5Var8, (ma5) objS5, zD, false, null, e02Var, qc5Var5, (i6 << 12) & 458752, ((i6 >> 15) & 126) | 512, (i6 >> 6) & 1008, 1619001344, 0);
                qc5Var = qc5Var5;
                qc5Var.q(false);
            } else {
                qc5Var = qc5Var3;
                if (sm2Var3 instanceof mm2) {
                    qc5Var.e0(1043174438);
                    w02 w02Var2 = ((mm2) sm2Var3).a;
                    String strI2 = b12Var.i();
                    boolean z15 = tm2Var.g;
                    boolean z16 = tm2Var.h;
                    y32 y32Var2 = str3 != null ? (y32) eu1Var.invoke(str3) : null;
                    int i8 = i6 & i2;
                    boolean z17 = i8 == 67108864 || qc5Var.i(this);
                    Object objS9 = qc5Var.S();
                    if (z17 || objS9 == j48Var4) {
                        i3 = i8;
                        sm2Var = sm2Var3;
                        j48Var = j48Var4;
                        q1 q1Var2 = new q1(1, this, dm2.class, "jumpToQuoted", "jumpToQuoted(Lcom/pickle/client/protocol/wire/ChatReplyRef;)V", 0, 7);
                        qc5Var.o0(q1Var2);
                        objS9 = q1Var2;
                    } else {
                        sm2Var = sm2Var3;
                        i3 = i8;
                        j48Var = j48Var4;
                    }
                    xp6 xp6Var2 = (xp6) objS9;
                    List list2 = tm2Var.l;
                    m92 m92Var2 = b12Var.g().c;
                    if (!rg6.d(m92Var2 != null ? m92Var2.b : null, "group") || tm2Var.g) {
                        str2 = null;
                    } else {
                        String strA = b12Var.g().a;
                        strA.getClass();
                        if (w02Var2.d()) {
                            Set set = lq2.l;
                            strA = naf.e(w02Var2.g);
                        } else if (w02Var2.e()) {
                            strA = on7.o.a();
                        }
                        str2 = strA;
                    }
                    boolean z18 = !z;
                    yc0 yc0Var2 = nc6Var.g;
                    ea0 ea0Var2 = nc6Var.h;
                    x7a x7aVar2 = nc6Var.i;
                    ?? r28 = w02Var2.K != null ? (Double) g83Var.invoke(w02Var2.a) : null;
                    boolean z19 = (i3 == 67108864 || qc5Var.i(this)) | ((i6 & 14) == 4 || qc5Var.i(tm2Var));
                    Object objS10 = qc5Var.S();
                    if (z19 || objS10 == j48Var) {
                        objS10 = new vl2(this, tm2Var, 5);
                        qc5Var.o0(objS10);
                    }
                    Function1 function9 = (Function1) objS10;
                    Function1 function10 = (Function1) xp6Var2;
                    boolean zI5 = (i3 == 67108864 || qc5Var.i(this)) | qc5Var.i(sm2Var);
                    Object objS11 = qc5Var.S();
                    if (zI5 || objS11 == j48Var) {
                        objS11 = new kl2(this, sm2Var, 4);
                        qc5Var.o0(objS11);
                    }
                    ma5 ma5Var9 = (ma5) objS11;
                    boolean zI6 = (i3 == 67108864 || qc5Var.i(this)) | qc5Var.i(sm2Var);
                    Object objS12 = qc5Var.S();
                    if (zI6 || objS12 == j48Var) {
                        objS12 = new ol2(this, sm2Var, 4);
                        qc5Var.o0(objS12);
                    }
                    mx1.q(w02Var2, strI2, a73Var, z15, z16, str, function9, function10, null, list2, g9cVar, y28Var, v7Var, z18, yc0Var2, ea0Var2, x7aVar2, r28, ma5Var9, (Function1) objS12, ma5Var4, null, null, null, y32Var2, a73Var2, null, null, false, true, str2, null, qc5Var, (i6 << 12) & 458752, ((i6 >> 15) & 126) | 512, 805306368, 484442368, 1);
                    qc5Var = qc5Var;
                    qc5Var.q(false);
                } else if (sm2Var3 instanceof im2) {
                    qc5Var.e0(1044888738);
                    boolean z20 = k() && !z8;
                    js7 js7VarC = my0.c(mm5.a, false);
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
                    bjf.j(l43.f, qc5Var, js7VarC);
                    bjf.j(l43.e, qc5Var, gx8VarM);
                    bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
                    bjf.i(qc5Var, l43.h);
                    bjf.j(l43.d, qc5Var, modifierF);
                    mh2 mh2Var = ((im2) sm2Var3).c;
                    if (mh2Var != null) {
                        qc5Var.e0(-1164387208);
                        g9cVar2 = g9cVar;
                        objK = xse.k(1624273238, new gg(mh2Var, this, tm2Var, g9cVar2, 11), qc5Var);
                        qc5Var.q(false);
                    } else {
                        g9cVar2 = g9cVar;
                        qc5Var.e0(-1163731434);
                        qc5Var.q(false);
                    }
                    ?? r17 = objK;
                    nf4 nf4Var = mx1.a;
                    long jE = mx1.E(false, g9cVar2, azc.a());
                    boolean zI7 = qc5Var.i(mh2Var) | ((i6 & i2) == 67108864 || qc5Var.i(this));
                    Object objS13 = qc5Var.S();
                    if (zI7 || objS13 == j48Var4) {
                        objS13 = new mw1(23, mh2Var, this);
                        qc5Var.o0(objS13);
                    }
                    ma5 ma5Var10 = (ma5) objS13;
                    boolean z21 = z20;
                    mx1.i(r17, jE, ma5Var10, 6.0f, null, z20 ? mm5.C1 : mm5.A1, xse.k(-171011317, new yl2(this, sm2Var3, z21, g9cVar2, y28Var, z), qc5Var), qc5Var, 1575936, 16);
                    int i9 = i6 >> 6;
                    mx1.x(tm2Var.l, z21, g9cVar, y28Var, qc5Var, 6 | (i9 & 7168) | (i9 & 57344));
                    qc5Var = qc5Var;
                    qc5Var.q(true);
                    qc5Var.q(false);
                } else if (sm2Var3 instanceof hm2) {
                    qc5Var.e0(-243335867);
                    hm2 hm2Var = (hm2) sm2Var3;
                    List list3 = hm2Var.a;
                    mh2 mh2Var2 = hm2Var.b;
                    Boolean bool = tm2Var.n;
                    m92 m92Var3 = nc6Var.a.g().c;
                    if (m92Var3 != null && m92Var3.b.equals("character_pair")) {
                        Set set2 = lq2.l;
                        strJ = naf.j(m92Var3.d);
                    } else {
                        strJ = null;
                    }
                    String strI3 = b12Var.i();
                    boolean z22 = tm2Var.g;
                    boolean z23 = tm2Var.h;
                    boolean z24 = tm2Var.u;
                    boolean z25 = tm2Var.z;
                    boolean z26 = tm2Var.A;
                    id0 id0VarN = n(tm2Var, hm2Var.c, hm2Var.d);
                    int i10 = i6 & i2;
                    int i11 = i6 & 14;
                    boolean z27 = (i10 == 67108864 || qc5Var.i(this)) | (i11 == 4 || qc5Var.i(tm2Var));
                    Object objS14 = qc5Var.S();
                    if (z27 || objS14 == j48Var4) {
                        objS14 = new xl2(this, tm2Var);
                        qc5Var.o0(objS14);
                    }
                    bb5 bb5Var = (bb5) objS14;
                    objK = str3 != null ? (y32) eu1Var.invoke(str3) : null;
                    boolean z28 = (i10 == 67108864 || qc5Var.i(this)) | (i11 == 4 || qc5Var.i(tm2Var));
                    Object objS15 = qc5Var.S();
                    if (z28 || objS15 == j48Var4) {
                        objS15 = new vl2(this, tm2Var, 3);
                        qc5Var.o0(objS15);
                    }
                    Function1 function11 = (Function1) objS15;
                    boolean z29 = i10 == 67108864 || qc5Var.i(this);
                    Object objS16 = qc5Var.S();
                    if (z29 || objS16 == j48Var4) {
                        z2 = z26;
                        q1 q1Var3 = new q1(1, this, dm2.class, "jumpToQuoted", "jumpToQuoted(Lcom/pickle/client/protocol/wire/ChatReplyRef;)V", 0, 8);
                        qc5Var.o0(q1Var3);
                        objS16 = q1Var3;
                    } else {
                        z2 = z26;
                    }
                    mx1.a(list3, mh2Var2, bool, strJ, strI3, z22, z23, z24, z25, z2, str, id0VarN, bb5Var, objK, a73Var2, function11, (Function1) ((xp6) objS16), tm2Var.l, k() && !z8, g9cVar, y28Var, hm2Var.e, ma5Var4, qc5Var, 0, ((i6 >> 3) & 14) | 64 | (1879048192 & (i6 << 12)), (i6 >> 18) & 14);
                    qc5Var = qc5Var;
                    qc5Var.q(false);
                } else {
                    qc5Var.e0(-243293806);
                    qc5Var.q(false);
                }
            }
        } else {
            qc5Var = qc5Var3;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z, i);
        }
    }

    public final void d(tm2 tm2Var, double d, String str, jh2 jh2Var, boolean z, tn2 tn2Var, g9c g9cVar, y28 y28Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var;
        j48 j48Var;
        final ma5 ma5Var;
        final ma5 ma5Var2;
        Function1 function1;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-1938856956);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var2.g(tm2Var) : qc5Var2.i(tm2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var2.c(d) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var2.g(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var2.i(jh2Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var2.h(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (262144 & i) == 0 ? qc5Var2.g(tn2Var) : qc5Var2.i(tn2Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= qc5Var2.i(g9cVar) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= qc5Var2.i(y28Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= (i & 134217728) == 0 ? qc5Var2.g(this) : qc5Var2.i(this) ? 67108864 : 33554432;
        }
        int i3 = i2;
        if (qc5Var2.V(i3 & 1, (i3 & 38347923) != 38347922)) {
            boolean z2 = tm2Var.d instanceof rm2;
            j48 j48Var2 = s43.a;
            if (z2) {
                qc5Var2.e0(-1766969084);
                f05 f05VarA = mx1.A(y28Var);
                j48Var = j48Var2;
                ykb ykbVarB = as.b(tn2Var.b ? 1.0f : 0.0f, f05VarA, "label-above", qc5Var2, 3072, 20);
                ykb ykbVarB2 = as.b(tn2Var.a != null ? 1.0f : 0.0f, f05VarA, "label", qc5Var2, 3072, 20);
                qc5Var = qc5Var2;
                boolean zG = qc5Var.g(ykbVarB);
                Object objS = qc5Var.S();
                if (zG || objS == j48Var) {
                    objS = new iz1(ykbVarB, 5);
                    qc5Var.o0(objS);
                }
                ma5Var = (ma5) objS;
                boolean zG2 = qc5Var.g(ykbVarB2);
                Object objS2 = qc5Var.S();
                if (zG2 || objS2 == j48Var) {
                    objS2 = new iz1(ykbVarB2, 6);
                    qc5Var.o0(objS2);
                }
                ma5Var2 = (ma5) objS2;
                qc5Var.q(false);
            } else {
                qc5Var = qc5Var2;
                j48Var = j48Var2;
                qc5Var.e0(-1766597084);
                qc5Var.q(false);
                ma5Var = mx1.b;
                ma5Var2 = ma5Var;
            }
            final double d2 = 12.0d - tm2Var.e;
            if (d2 < 0.0d) {
                d2 = 0.0d;
            }
            final double d3 = tm2Var.l.isEmpty() ? 0.0d : 12.0d;
            if (z) {
                qc5Var.e0(-1766288665);
                boolean zI = ((i3 & 234881024) == 67108864 || ((i3 & 134217728) != 0 && qc5Var.i(this))) | ((i3 & 14) == 4 || ((i3 & 8) != 0 && qc5Var.i(tm2Var))) | qc5Var.i(y28Var);
                Object objS3 = qc5Var.S();
                if (zI || objS3 == j48Var) {
                    objS3 = new dz(20, this, tm2Var, y28Var);
                    qc5Var.o0(objS3);
                }
                function1 = (Function1) objS3;
                qc5Var.q(false);
            } else {
                qc5Var.e0(-1766197990);
                qc5Var.q(false);
                function1 = null;
            }
            boolean zC = qc5Var.c(d2) | qc5Var.g(ma5Var);
            Object objS4 = qc5Var.S();
            if (zC || objS4 == j48Var) {
                final int i4 = 0;
                objS4 = new ma5() { // from class: ql2
                    @Override // defpackage.ma5
                    public final Object invoke() {
                        int i5 = i4;
                        ma5 ma5Var3 = ma5Var;
                        double d4 = d2;
                        switch (i5) {
                            case 0:
                                return Double.valueOf(((Number) ma5Var3.invoke()).doubleValue() * d4);
                            default:
                                return Double.valueOf(d4 * ((double) (1.0f - ((Number) ma5Var3.invoke()).floatValue())));
                        }
                    }
                };
                qc5Var.o0(objS4);
            }
            ma5 ma5Var3 = (ma5) objS4;
            boolean zC2 = qc5Var.c(d3) | qc5Var.g(ma5Var2);
            Object objS5 = qc5Var.S();
            if (zC2 || objS5 == j48Var) {
                final int i5 = 1;
                objS5 = new ma5() { // from class: ql2
                    @Override // defpackage.ma5
                    public final Object invoke() {
                        int i6 = i5;
                        ma5 ma5Var4 = ma5Var2;
                        double d4 = d3;
                        switch (i6) {
                            case 0:
                                return Double.valueOf(((Number) ma5Var4.invoke()).doubleValue() * d4);
                            default:
                                return Double.valueOf(d4 * ((double) (1.0f - ((Number) ma5Var4.invoke()).floatValue())));
                        }
                    }
                };
                qc5Var.o0(objS5);
            }
            Modifier modifierC = o7f.c(r08.b, new zw1(ma5Var3, (ma5) objS5, 0));
            js7 js7VarC = my0.c(mm5.a, false);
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
            String str2 = tm2Var.f;
            String str3 = tm2Var.a;
            boolean z3 = ((i3 & 234881024) == 67108864 || ((i3 & 134217728) != 0 && qc5Var.i(this))) | ((i3 & 14) == 4 || ((i3 & 8) != 0 && qc5Var.i(tm2Var)));
            Object objS6 = qc5Var.S();
            if (z3 || objS6 == j48Var) {
                objS6 = new rl2(this, tm2Var, 0);
                qc5Var.o0(objS6);
            }
            qc5Var2 = qc5Var;
            h(str2, jh2Var, y28Var, str3, function1, (ma5) objS6, xse.k(1944584180, new dj2(this, tm2Var, d, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var), qc5Var), qc5Var2, ((i3 >> 6) & 112) | 1572864 | ((i3 >> 15) & 896) | 16777216 | ((i3 >> 3) & 29360128), 0);
            qc5Var2.q(true);
        } else {
            qc5Var2.Y();
        }
        sm9 sm9VarU = qc5Var2.u();
        if (sm9VarU != null) {
            sm9VarU.d = new r32(this, tm2Var, d, str, jh2Var, z, tn2Var, g9cVar, y28Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0130  */
    /* JADX WARN: Code duplicated, block: B:103:0x0139  */
    /* JADX WARN: Code duplicated, block: B:105:0x013d  */
    /* JADX WARN: Code duplicated, block: B:106:0x013f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0143  */
    /* JADX WARN: Code duplicated, block: B:109:0x0145  */
    /* JADX WARN: Code duplicated, block: B:112:0x014d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0153  */
    /* JADX WARN: Code duplicated, block: B:117:0x0160  */
    /* JADX WARN: Code duplicated, block: B:119:0x0165  */
    /* JADX WARN: Code duplicated, block: B:123:0x0177  */
    /* JADX WARN: Code duplicated, block: B:125:0x0180 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:143:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:146:0x01db  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:150:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:151:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:154:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:155:0x0203  */
    /* JADX WARN: Code duplicated, block: B:157:0x0209  */
    /* JADX WARN: Code duplicated, block: B:159:0x021a  */
    /* JADX WARN: Code duplicated, block: B:161:0x0223  */
    /* JADX WARN: Code duplicated, block: B:163:0x022e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0237  */
    /* JADX WARN: Code duplicated, block: B:166:0x023a  */
    /* JADX WARN: Code duplicated, block: B:170:0x0246  */
    /* JADX WARN: Code duplicated, block: B:171:0x0249  */
    /* JADX WARN: Code duplicated, block: B:174:0x0273  */
    /* JADX WARN: Code duplicated, block: B:175:0x0277  */
    /* JADX WARN: Code duplicated, block: B:178:0x02a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:181:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:184:0x033c  */
    /* JADX WARN: Code duplicated, block: B:186:0x0344  */
    /* JADX WARN: Code duplicated, block: B:189:0x037a  */
    /* JADX WARN: Code duplicated, block: B:190:0x037e  */
    /* JADX WARN: Code duplicated, block: B:193:0x0392  */
    /* JADX WARN: Code duplicated, block: B:197:0x039b  */
    /* JADX WARN: Code duplicated, block: B:200:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:206:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:209:0x03b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:210:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:213:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:217:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:220:0x03d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:221:0x03da  */
    /* JADX WARN: Code duplicated, block: B:226:0x042e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:229:0x045f  */
    /* JADX WARN: Code duplicated, block: B:231:0x046f  */
    /* JADX WARN: Code duplicated, block: B:234:0x047c  */
    /* JADX WARN: Code duplicated, block: B:236:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:87:0x0106  */
    /* JADX WARN: Code duplicated, block: B:88:0x0109  */
    /* JADX WARN: Code duplicated, block: B:92:0x0113  */
    /* JADX WARN: Code duplicated, block: B:93:0x0116  */
    /* JADX WARN: Code duplicated, block: B:96:0x0128  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [androidx.compose.runtime.Composer, qc5] */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r13v5, types: [qc5] */
    /* JADX WARN: Type inference failed for: r13v6, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [dm2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r37v0, types: [dm2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v10, types: [androidx.compose.runtime.Composer, qc5] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2, types: [qc5] */
    /* JADX WARN: Type inference failed for: r5v7 */
    public final void e(final tm2 tm2Var, final double d, final String str, final tn2 tn2Var, final ma5 ma5Var, final ma5 ma5Var2, final g9c g9cVar, final y28 y28Var, Modifier modifier, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z2;
        final Modifier modifier2;
        final boolean z3;
        ?? r5;
        sm9 sm9VarU;
        r08 r08Var;
        Modifier modifier3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        m92 m92Var;
        cm2 am2Var;
        boolean z8;
        cm2 cm2Var;
        double d2;
        double dMin;
        double d3;
        w30 w30Var;
        f63 f63Var;
        nr nrVar;
        nr nrVar2;
        nr nrVar3;
        nr nrVar4;
        r08 r08Var2;
        boolean z9;
        ?? r1;
        cm2 cm2Var2;
        ?? r0;
        f63 f63Var2;
        int i9;
        boolean z10;
        boolean z11;
        boolean z12;
        Object objS;
        boolean z13;
        Object objS2;
        ?? r13;
        ?? r6;
        boolean zD;
        pi2 pi2Var;
        String strB;
        sm2 sm2Var = tm2Var.d;
        ma5Var.getClass();
        ma5Var2.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(515998329);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? qc5Var.g(tm2Var) : qc5Var.i(tm2Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= qc5Var.c(d) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= qc5Var.g(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= (i & 4096) == 0 ? qc5Var.g(tn2Var) : qc5Var.i(tn2Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= qc5Var.i(ma5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= qc5Var.i(ma5Var2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= qc5Var.i(g9cVar) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= qc5Var.i(y28Var) ? 8388608 : 4194304;
        }
        int i10 = i2 & 256;
        if (i10 == 0) {
            if ((i & 100663296) == 0) {
                i4 = i3 | (qc5Var.g(modifier) ? 67108864 : 33554432);
            }
            i5 = i2 & 512;
            if (i5 != 0) {
                if ((i & 805306368) == 0) {
                    if (qc5Var.h(z)) {
                        i6 = 536870912;
                    } else {
                        i6 = 268435456;
                    }
                    i4 |= i6;
                }
                if (qc5Var.i(this)) {
                    i7 = 4;
                } else {
                    i7 = 2;
                }
                i8 = 8 | i7;
                if ((i4 & 306783379) == 306783378 || (i8 & 3) != 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (qc5Var.V(i4 & 1, z2)) {
                    r08Var = r08.b;
                    if (i10 != 0) {
                        modifier3 = r08Var;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    z5 = sm2Var instanceof rm2;
                    if (z5) {
                        z6 = z5;
                    } else {
                        if (k()) {
                            z6 = z5;
                            if (rg6.d(tm2Var.b(), "assistant")) {
                            }
                            m92Var = this.a.a.g().c;
                            bm2 bm2Var = null;
                            if (m92Var != null) {
                                modifier2 = modifier3;
                                if (!m92Var.b() && !z6 && (strB = tm2Var.b()) != null) {
                                    if (strB.equals("assistant")) {
                                        am2Var = new am2(!k());
                                    } else if (strB.equals("assistant:peer")) {
                                        am2Var = new am2(true);
                                    } else {
                                        bm2Var = bm2.a;
                                    }
                                }
                                if (tm2Var.h) {
                                    z8 = true;
                                } else {
                                    if (am2Var != null) {
                                        pi2Var = this.e;
                                        if (((nr1) pi2Var.invoke()).a) {
                                            z8 = true;
                                            if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                                zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                                            }
                                        } else {
                                            z8 = true;
                                        }
                                        zD = false;
                                    } else {
                                        z8 = true;
                                        zD = false;
                                    }
                                    boolean z14 = zD ? false : z8;
                                    if (z6) {
                                        dMin = al2.a(d);
                                        cm2Var = am2Var;
                                    } else if (k()) {
                                        s42 s42Var = al2.a;
                                        cm2Var = am2Var;
                                        double d4 = d - 100.0d;
                                        if (d > 600.0d) {
                                            d3 = 456.0d;
                                        } else {
                                            d3 = 428.0d;
                                        }
                                        dMin = Math.min(d4, d3);
                                    } else {
                                        cm2Var = am2Var;
                                        double dA = al2.a(d);
                                        if (cm2Var == null) {
                                            d2 = 0.0d;
                                        } else {
                                            d2 = 40.0d;
                                        }
                                        dMin = dA - d2;
                                    }
                                    Modifier modifierD = m8b.d(r08Var, 1.0f);
                                    if (z7) {
                                        w30Var = kjd.b;
                                    } else {
                                        w30Var = kjd.a;
                                    }
                                    z1a z1aVarA = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                                    int iHashCode = Long.hashCode(qc5Var.T);
                                    gx8 gx8VarM = qc5Var.m();
                                    Modifier modifierF = gjf.f(qc5Var, modifierD);
                                    m43.r.getClass();
                                    boolean z15 = z14;
                                    f63Var = l43.b;
                                    qc5Var.i0();
                                    if (qc5Var.S) {
                                        qc5Var.l(f63Var);
                                    } else {
                                        qc5Var.r0();
                                    }
                                    nr nrVar5 = l43.f;
                                    bjf.j(nrVar5, qc5Var, z1aVarA);
                                    nr nrVar6 = l43.e;
                                    bjf.j(nrVar6, qc5Var, gx8VarM);
                                    Integer numValueOf = Integer.valueOf(iHashCode);
                                    nrVar = l43.g;
                                    bjf.j(nrVar, qc5Var, numValueOf);
                                    e43 e43Var = l43.h;
                                    bjf.i(qc5Var, e43Var);
                                    nrVar2 = l43.d;
                                    bjf.j(nrVar2, qc5Var, modifierF);
                                    if (cm2Var != null || z7) {
                                        nrVar3 = nrVar;
                                        qc5 qc5Var2 = qc5Var;
                                        nrVar4 = nrVar2;
                                        r08Var2 = r08Var;
                                        z9 = false;
                                        r1 = this;
                                        cm2Var2 = cm2Var;
                                        qc5Var2.e0(-53362227);
                                        qc5Var2.q(false);
                                        r0 = qc5Var2;
                                    } else {
                                        qc5Var.e0(-53513104);
                                        r08Var2 = r08Var;
                                        nrVar3 = nrVar;
                                        nrVar4 = nrVar2;
                                        cm2 cm2Var3 = cm2Var;
                                        g(cm2Var3, z15, g9cVar, !z4, qc5Var, ((i4 >> 12) & 896) | 32768 | ((i8 << 12) & 57344), 0);
                                        cm2Var2 = cm2Var3;
                                        r1 = this;
                                        qc5 qc5Var3 = qc5Var;
                                        i1f.a(qc5Var3, m8b.p(r08Var2, 12.0f));
                                        z9 = false;
                                        qc5Var3.q(false);
                                        r0 = qc5Var3;
                                    }
                                    Modifier modifierB = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                                    fs0 fs0Var = mm5.a;
                                    js7 js7VarC = my0.c(fs0Var, z9);
                                    int iHashCode2 = Long.hashCode(r0.T);
                                    gx8 gx8VarM2 = r0.m();
                                    Modifier modifierF2 = gjf.f(r0, modifierB);
                                    r0.i0();
                                    if (r0.S) {
                                        f63Var2 = f63Var;
                                        r0.l(f63Var2);
                                    } else {
                                        f63Var2 = r24;
                                        r0.r0();
                                    }
                                    bjf.j(nrVar5, r0, js7VarC);
                                    bjf.j(nrVar6, r0, gx8VarM2);
                                    nr nrVar7 = nrVar3;
                                    ih1.o(iHashCode2, r0, nrVar7, r0, e43Var);
                                    nr nrVar8 = nrVar4;
                                    bjf.j(nrVar8, r0, modifierF2);
                                    js7 js7VarC2 = my0.c(fs0Var, false);
                                    int iHashCode3 = Long.hashCode(r0.T);
                                    gx8 gx8VarM3 = r0.m();
                                    Modifier modifierF3 = gjf.f(r0, modifier2);
                                    r0.i0();
                                    boolean z16 = z4;
                                    if (r0.S) {
                                        r0.l(f63Var2);
                                    } else {
                                        r0.r0();
                                    }
                                    bjf.j(nrVar5, r0, js7VarC2);
                                    bjf.j(nrVar6, r0, gx8VarM3);
                                    ih1.o(iHashCode3, r0, nrVar7, r0, e43Var);
                                    bjf.j(nrVar8, r0, modifierF3);
                                    i9 = i8 & 14;
                                    if (i9 != 4 || r0.i(r1)) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if ((i4 & 14) != 4 || ((i4 & 8) != 0 && r0.i(tm2Var))) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    z12 = z11 | z10;
                                    objS = r0.S();
                                    Object obj = s43.a;
                                    if (z12 || objS == obj) {
                                        objS = new rl2(r1, tm2Var, 1);
                                        r0.o0(objS);
                                    }
                                    ma5 ma5Var3 = (ma5) objS;
                                    if (i9 != 4 || r0.i(r1)) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    objS2 = r0.S();
                                    if (!z13 || objS2 == obj) {
                                        ?? r14 = r0;
                                        q1 q1Var = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                        r14.o0(q1Var);
                                        objS2 = q1Var;
                                        r13 = r14;
                                    } else {
                                        r13 = r0;
                                    }
                                    r6 = r13;
                                    mx1.c(ma5Var3, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z16), r13), r6, ((i4 >> 18) & 112) | 3072);
                                    r6.q(true);
                                    r6.q(true);
                                    if (cm2Var2 == null && z7) {
                                        r6.e0(-52823664);
                                        i1f.a(r6, m8b.p(r08Var2, 12.0f));
                                        g(cm2Var2, z15, g9cVar, !z16, r6, ((i4 >> 12) & 896) | 32768 | ((i8 << 12) & 57344), 0);
                                        r6.q(false);
                                    } else {
                                        r6.e0(-52672787);
                                        r6.q(false);
                                    }
                                    r6.q(true);
                                    z3 = z16;
                                    r5 = r6;
                                }
                                if (z6) {
                                    dMin = al2.a(d);
                                    cm2Var = am2Var;
                                } else if (k()) {
                                    s42 s42Var2 = al2.a;
                                    cm2Var = am2Var;
                                    double d5 = d - 100.0d;
                                    if (d > 600.0d) {
                                        d3 = 456.0d;
                                    } else {
                                        d3 = 428.0d;
                                    }
                                    dMin = Math.min(d5, d3);
                                } else {
                                    cm2Var = am2Var;
                                    double dA2 = al2.a(d);
                                    if (cm2Var == null) {
                                        d2 = 0.0d;
                                    } else {
                                        d2 = 40.0d;
                                    }
                                    dMin = dA2 - d2;
                                }
                                Modifier modifierD2 = m8b.d(r08Var, 1.0f);
                                if (z7) {
                                    w30Var = kjd.b;
                                } else {
                                    w30Var = kjd.a;
                                }
                                z1a z1aVarA2 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                                int iHashCode4 = Long.hashCode(qc5Var.T);
                                gx8 gx8VarM4 = qc5Var.m();
                                Modifier modifierF4 = gjf.f(qc5Var, modifierD2);
                                m43.r.getClass();
                                boolean z17 = z14;
                                f63Var = l43.b;
                                qc5Var.i0();
                                if (qc5Var.S) {
                                    qc5Var.l(f63Var);
                                } else {
                                    qc5Var.r0();
                                }
                                nr nrVar9 = l43.f;
                                bjf.j(nrVar9, qc5Var, z1aVarA2);
                                nr nrVar10 = l43.e;
                                bjf.j(nrVar10, qc5Var, gx8VarM4);
                                Integer numValueOf2 = Integer.valueOf(iHashCode4);
                                nrVar = l43.g;
                                bjf.j(nrVar, qc5Var, numValueOf2);
                                e43 e43Var2 = l43.h;
                                bjf.i(qc5Var, e43Var2);
                                nrVar2 = l43.d;
                                bjf.j(nrVar2, qc5Var, modifierF4);
                                if (cm2Var != null) {
                                    nrVar3 = nrVar;
                                    qc5 qc5Var4 = qc5Var;
                                    nrVar4 = nrVar2;
                                    r08Var2 = r08Var;
                                    z9 = false;
                                    r1 = this;
                                    cm2Var2 = cm2Var;
                                    qc5Var4.e0(-53362227);
                                    qc5Var4.q(false);
                                    r0 = qc5Var4;
                                } else {
                                    nrVar3 = nrVar;
                                    qc5 qc5Var5 = qc5Var;
                                    nrVar4 = nrVar2;
                                    r08Var2 = r08Var;
                                    z9 = false;
                                    r1 = this;
                                    cm2Var2 = cm2Var;
                                    qc5Var5.e0(-53362227);
                                    qc5Var5.q(false);
                                    r0 = qc5Var5;
                                }
                                Modifier modifierB2 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                                fs0 fs0Var2 = mm5.a;
                                js7 js7VarC3 = my0.c(fs0Var2, z9);
                                int iHashCode5 = Long.hashCode(r0.T);
                                gx8 gx8VarM5 = r0.m();
                                Modifier modifierF5 = gjf.f(r0, modifierB2);
                                r0.i0();
                                if (r0.S) {
                                    f63Var2 = f63Var;
                                    r0.l(f63Var2);
                                } else {
                                    f63Var2 = r24;
                                    r0.r0();
                                }
                                bjf.j(nrVar9, r0, js7VarC3);
                                bjf.j(nrVar10, r0, gx8VarM5);
                                nr nrVar11 = nrVar3;
                                ih1.o(iHashCode5, r0, nrVar11, r0, e43Var2);
                                nr nrVar12 = nrVar4;
                                bjf.j(nrVar12, r0, modifierF5);
                                js7 js7VarC4 = my0.c(fs0Var2, false);
                                int iHashCode6 = Long.hashCode(r0.T);
                                gx8 gx8VarM6 = r0.m();
                                Modifier modifierF6 = gjf.f(r0, modifier2);
                                r0.i0();
                                boolean z18 = z4;
                                if (r0.S) {
                                    r0.l(f63Var2);
                                } else {
                                    r0.r0();
                                }
                                bjf.j(nrVar9, r0, js7VarC4);
                                bjf.j(nrVar10, r0, gx8VarM6);
                                ih1.o(iHashCode6, r0, nrVar11, r0, e43Var2);
                                bjf.j(nrVar12, r0, modifierF6);
                                i9 = i8 & 14;
                                if (i9 != 4) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if ((i4 & 14) != 4) {
                                    z11 = true;
                                } else {
                                    z11 = true;
                                }
                                z12 = z11 | z10;
                                objS = r0.S();
                                Object obj2 = s43.a;
                                if (z12) {
                                    objS = new rl2(r1, tm2Var, 1);
                                    r0.o0(objS);
                                } else {
                                    objS = new rl2(r1, tm2Var, 1);
                                    r0.o0(objS);
                                }
                                ma5 ma5Var4 = (ma5) objS;
                                if (i9 != 4) {
                                    z13 = true;
                                } else {
                                    z13 = true;
                                }
                                objS2 = r0.S();
                                if (z13) {
                                    ?? r15 = r0;
                                    q1 q1Var2 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                    r15.o0(q1Var2);
                                    objS2 = q1Var2;
                                    r13 = r15;
                                } else {
                                    ?? r16 = r0;
                                    q1 q1Var3 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                    r16.o0(q1Var3);
                                    objS2 = q1Var3;
                                    r13 = r16;
                                }
                                r6 = r13;
                                mx1.c(ma5Var4, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z18), r13), r6, ((i4 >> 18) & 112) | 3072);
                                r6.q(true);
                                r6.q(true);
                                if (cm2Var2 == null) {
                                    r6.e0(-52672787);
                                    r6.q(false);
                                } else {
                                    r6.e0(-52672787);
                                    r6.q(false);
                                }
                                r6.q(true);
                                z3 = z18;
                                r5 = r6;
                            } else {
                                modifier2 = modifier3;
                            }
                            am2Var = bm2Var;
                            if (tm2Var.h) {
                                if (am2Var != null) {
                                    pi2Var = this.e;
                                    if (((nr1) pi2Var.invoke()).a) {
                                        z8 = true;
                                        if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                            zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                                        }
                                    } else {
                                        z8 = true;
                                    }
                                    zD = false;
                                } else {
                                    z8 = true;
                                    zD = false;
                                }
                                if (zD) {
                                }
                                if (z6) {
                                    dMin = al2.a(d);
                                    cm2Var = am2Var;
                                } else if (k()) {
                                    s42 s42Var3 = al2.a;
                                    cm2Var = am2Var;
                                    double d6 = d - 100.0d;
                                    if (d > 600.0d) {
                                        d3 = 456.0d;
                                    } else {
                                        d3 = 428.0d;
                                    }
                                    dMin = Math.min(d6, d3);
                                } else {
                                    cm2Var = am2Var;
                                    double dA3 = al2.a(d);
                                    if (cm2Var == null) {
                                        d2 = 0.0d;
                                    } else {
                                        d2 = 40.0d;
                                    }
                                    dMin = dA3 - d2;
                                }
                                Modifier modifierD3 = m8b.d(r08Var, 1.0f);
                                if (z7) {
                                    w30Var = kjd.b;
                                } else {
                                    w30Var = kjd.a;
                                }
                                z1a z1aVarA3 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                                int iHashCode7 = Long.hashCode(qc5Var.T);
                                gx8 gx8VarM7 = qc5Var.m();
                                Modifier modifierF7 = gjf.f(qc5Var, modifierD3);
                                m43.r.getClass();
                                boolean z19 = z14;
                                f63Var = l43.b;
                                qc5Var.i0();
                                if (qc5Var.S) {
                                    qc5Var.l(f63Var);
                                } else {
                                    qc5Var.r0();
                                }
                                nr nrVar13 = l43.f;
                                bjf.j(nrVar13, qc5Var, z1aVarA3);
                                nr nrVar14 = l43.e;
                                bjf.j(nrVar14, qc5Var, gx8VarM7);
                                Integer numValueOf3 = Integer.valueOf(iHashCode7);
                                nrVar = l43.g;
                                bjf.j(nrVar, qc5Var, numValueOf3);
                                e43 e43Var3 = l43.h;
                                bjf.i(qc5Var, e43Var3);
                                nrVar2 = l43.d;
                                bjf.j(nrVar2, qc5Var, modifierF7);
                                if (cm2Var != null) {
                                    nrVar3 = nrVar;
                                    qc5 qc5Var6 = qc5Var;
                                    nrVar4 = nrVar2;
                                    r08Var2 = r08Var;
                                    z9 = false;
                                    r1 = this;
                                    cm2Var2 = cm2Var;
                                    qc5Var6.e0(-53362227);
                                    qc5Var6.q(false);
                                    r0 = qc5Var6;
                                } else {
                                    nrVar3 = nrVar;
                                    qc5 qc5Var7 = qc5Var;
                                    nrVar4 = nrVar2;
                                    r08Var2 = r08Var;
                                    z9 = false;
                                    r1 = this;
                                    cm2Var2 = cm2Var;
                                    qc5Var7.e0(-53362227);
                                    qc5Var7.q(false);
                                    r0 = qc5Var7;
                                }
                                Modifier modifierB3 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                                fs0 fs0Var3 = mm5.a;
                                js7 js7VarC5 = my0.c(fs0Var3, z9);
                                int iHashCode8 = Long.hashCode(r0.T);
                                gx8 gx8VarM8 = r0.m();
                                Modifier modifierF8 = gjf.f(r0, modifierB3);
                                r0.i0();
                                if (r0.S) {
                                    f63Var2 = f63Var;
                                    r0.l(f63Var2);
                                } else {
                                    f63Var2 = r24;
                                    r0.r0();
                                }
                                bjf.j(nrVar13, r0, js7VarC5);
                                bjf.j(nrVar14, r0, gx8VarM8);
                                nr nrVar15 = nrVar3;
                                ih1.o(iHashCode8, r0, nrVar15, r0, e43Var3);
                                nr nrVar16 = nrVar4;
                                bjf.j(nrVar16, r0, modifierF8);
                                js7 js7VarC6 = my0.c(fs0Var3, false);
                                int iHashCode9 = Long.hashCode(r0.T);
                                gx8 gx8VarM9 = r0.m();
                                Modifier modifierF9 = gjf.f(r0, modifier2);
                                r0.i0();
                                boolean z110 = z4;
                                if (r0.S) {
                                    r0.l(f63Var2);
                                } else {
                                    r0.r0();
                                }
                                bjf.j(nrVar13, r0, js7VarC6);
                                bjf.j(nrVar14, r0, gx8VarM9);
                                ih1.o(iHashCode9, r0, nrVar15, r0, e43Var3);
                                bjf.j(nrVar16, r0, modifierF9);
                                i9 = i8 & 14;
                                if (i9 != 4) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if ((i4 & 14) != 4) {
                                    z11 = true;
                                } else {
                                    z11 = true;
                                }
                                z12 = z11 | z10;
                                objS = r0.S();
                                Object obj3 = s43.a;
                                if (z12) {
                                    objS = new rl2(r1, tm2Var, 1);
                                    r0.o0(objS);
                                } else {
                                    objS = new rl2(r1, tm2Var, 1);
                                    r0.o0(objS);
                                }
                                ma5 ma5Var5 = (ma5) objS;
                                if (i9 != 4) {
                                    z13 = true;
                                } else {
                                    z13 = true;
                                }
                                objS2 = r0.S();
                                if (z13) {
                                    ?? r17 = r0;
                                    q1 q1Var4 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                    r17.o0(q1Var4);
                                    objS2 = q1Var4;
                                    r13 = r17;
                                } else {
                                    ?? r18 = r0;
                                    q1 q1Var5 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                    r18.o0(q1Var5);
                                    objS2 = q1Var5;
                                    r13 = r18;
                                }
                                r6 = r13;
                                mx1.c(ma5Var5, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z110), r13), r6, ((i4 >> 18) & 112) | 3072);
                                r6.q(true);
                                r6.q(true);
                                if (cm2Var2 == null) {
                                    r6.e0(-52672787);
                                    r6.q(false);
                                } else {
                                    r6.e0(-52672787);
                                    r6.q(false);
                                }
                                r6.q(true);
                                z3 = z110;
                                r5 = r6;
                            } else {
                                z8 = true;
                            }
                            if (z6) {
                                dMin = al2.a(d);
                                cm2Var = am2Var;
                            } else if (k()) {
                                s42 s42Var4 = al2.a;
                                cm2Var = am2Var;
                                double d7 = d - 100.0d;
                                if (d > 600.0d) {
                                    d3 = 456.0d;
                                } else {
                                    d3 = 428.0d;
                                }
                                dMin = Math.min(d7, d3);
                            } else {
                                cm2Var = am2Var;
                                double dA4 = al2.a(d);
                                if (cm2Var == null) {
                                    d2 = 0.0d;
                                } else {
                                    d2 = 40.0d;
                                }
                                dMin = dA4 - d2;
                            }
                            Modifier modifierD4 = m8b.d(r08Var, 1.0f);
                            if (z7) {
                                w30Var = kjd.b;
                            } else {
                                w30Var = kjd.a;
                            }
                            z1a z1aVarA4 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                            int iHashCode10 = Long.hashCode(qc5Var.T);
                            gx8 gx8VarM10 = qc5Var.m();
                            Modifier modifierF10 = gjf.f(qc5Var, modifierD4);
                            m43.r.getClass();
                            boolean z111 = z14;
                            f63Var = l43.b;
                            qc5Var.i0();
                            if (qc5Var.S) {
                                qc5Var.l(f63Var);
                            } else {
                                qc5Var.r0();
                            }
                            nr nrVar17 = l43.f;
                            bjf.j(nrVar17, qc5Var, z1aVarA4);
                            nr nrVar18 = l43.e;
                            bjf.j(nrVar18, qc5Var, gx8VarM10);
                            Integer numValueOf4 = Integer.valueOf(iHashCode10);
                            nrVar = l43.g;
                            bjf.j(nrVar, qc5Var, numValueOf4);
                            e43 e43Var4 = l43.h;
                            bjf.i(qc5Var, e43Var4);
                            nrVar2 = l43.d;
                            bjf.j(nrVar2, qc5Var, modifierF10);
                            if (cm2Var != null) {
                                nrVar3 = nrVar;
                                qc5 qc5Var8 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var8.e0(-53362227);
                                qc5Var8.q(false);
                                r0 = qc5Var8;
                            } else {
                                nrVar3 = nrVar;
                                qc5 qc5Var9 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var9.e0(-53362227);
                                qc5Var9.q(false);
                                r0 = qc5Var9;
                            }
                            Modifier modifierB4 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                            fs0 fs0Var4 = mm5.a;
                            js7 js7VarC7 = my0.c(fs0Var4, z9);
                            int iHashCode11 = Long.hashCode(r0.T);
                            gx8 gx8VarM11 = r0.m();
                            Modifier modifierF11 = gjf.f(r0, modifierB4);
                            r0.i0();
                            if (r0.S) {
                                f63Var2 = f63Var;
                                r0.l(f63Var2);
                            } else {
                                f63Var2 = r24;
                                r0.r0();
                            }
                            bjf.j(nrVar17, r0, js7VarC7);
                            bjf.j(nrVar18, r0, gx8VarM11);
                            nr nrVar19 = nrVar3;
                            ih1.o(iHashCode11, r0, nrVar19, r0, e43Var4);
                            nr nrVar110 = nrVar4;
                            bjf.j(nrVar110, r0, modifierF11);
                            js7 js7VarC8 = my0.c(fs0Var4, false);
                            int iHashCode12 = Long.hashCode(r0.T);
                            gx8 gx8VarM12 = r0.m();
                            Modifier modifierF12 = gjf.f(r0, modifier2);
                            r0.i0();
                            boolean z112 = z4;
                            if (r0.S) {
                                r0.l(f63Var2);
                            } else {
                                r0.r0();
                            }
                            bjf.j(nrVar17, r0, js7VarC8);
                            bjf.j(nrVar18, r0, gx8VarM12);
                            ih1.o(iHashCode12, r0, nrVar19, r0, e43Var4);
                            bjf.j(nrVar110, r0, modifierF12);
                            i9 = i8 & 14;
                            if (i9 != 4) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if ((i4 & 14) != 4) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            z12 = z11 | z10;
                            objS = r0.S();
                            Object obj4 = s43.a;
                            if (z12) {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            } else {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            }
                            ma5 ma5Var6 = (ma5) objS;
                            if (i9 != 4) {
                                z13 = true;
                            } else {
                                z13 = true;
                            }
                            objS2 = r0.S();
                            if (z13) {
                                ?? r19 = r0;
                                q1 q1Var6 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r19.o0(q1Var6);
                                objS2 = q1Var6;
                                r13 = r19;
                            } else {
                                ?? r110 = r0;
                                q1 q1Var7 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r110.o0(q1Var7);
                                objS2 = q1Var7;
                                r13 = r110;
                            }
                            r6 = r13;
                            mx1.c(ma5Var6, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z112), r13), r6, ((i4 >> 18) & 112) | 3072);
                            r6.q(true);
                            r6.q(true);
                            if (cm2Var2 == null) {
                                r6.e0(-52672787);
                                r6.q(false);
                            } else {
                                r6.e0(-52672787);
                                r6.q(false);
                            }
                            r6.q(true);
                            z3 = z112;
                            r5 = r6;
                        } else {
                            z6 = z5;
                        }
                        z7 = false;
                        m92Var = this.a.a.g().c;
                        bm2 bm2Var2 = null;
                        if (m92Var != null) {
                            modifier2 = modifier3;
                            if (!m92Var.b()) {
                            }
                            if (tm2Var.h) {
                                if (am2Var != null) {
                                    pi2Var = this.e;
                                    if (((nr1) pi2Var.invoke()).a) {
                                        z8 = true;
                                        if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                            zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                                        }
                                    } else {
                                        z8 = true;
                                    }
                                    zD = false;
                                } else {
                                    z8 = true;
                                    zD = false;
                                }
                                if (zD) {
                                }
                                if (z6) {
                                    dMin = al2.a(d);
                                    cm2Var = am2Var;
                                } else if (k()) {
                                    s42 s42Var5 = al2.a;
                                    cm2Var = am2Var;
                                    double d8 = d - 100.0d;
                                    if (d > 600.0d) {
                                        d3 = 456.0d;
                                    } else {
                                        d3 = 428.0d;
                                    }
                                    dMin = Math.min(d8, d3);
                                } else {
                                    cm2Var = am2Var;
                                    double dA5 = al2.a(d);
                                    if (cm2Var == null) {
                                        d2 = 0.0d;
                                    } else {
                                        d2 = 40.0d;
                                    }
                                    dMin = dA5 - d2;
                                }
                                Modifier modifierD5 = m8b.d(r08Var, 1.0f);
                                if (z7) {
                                    w30Var = kjd.b;
                                } else {
                                    w30Var = kjd.a;
                                }
                                z1a z1aVarA5 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                                int iHashCode13 = Long.hashCode(qc5Var.T);
                                gx8 gx8VarM13 = qc5Var.m();
                                Modifier modifierF13 = gjf.f(qc5Var, modifierD5);
                                m43.r.getClass();
                                boolean z113 = z14;
                                f63Var = l43.b;
                                qc5Var.i0();
                                if (qc5Var.S) {
                                    qc5Var.l(f63Var);
                                } else {
                                    qc5Var.r0();
                                }
                                nr nrVar111 = l43.f;
                                bjf.j(nrVar111, qc5Var, z1aVarA5);
                                nr nrVar112 = l43.e;
                                bjf.j(nrVar112, qc5Var, gx8VarM13);
                                Integer numValueOf5 = Integer.valueOf(iHashCode13);
                                nrVar = l43.g;
                                bjf.j(nrVar, qc5Var, numValueOf5);
                                e43 e43Var5 = l43.h;
                                bjf.i(qc5Var, e43Var5);
                                nrVar2 = l43.d;
                                bjf.j(nrVar2, qc5Var, modifierF13);
                                if (cm2Var != null) {
                                    nrVar3 = nrVar;
                                    qc5 qc5Var10 = qc5Var;
                                    nrVar4 = nrVar2;
                                    r08Var2 = r08Var;
                                    z9 = false;
                                    r1 = this;
                                    cm2Var2 = cm2Var;
                                    qc5Var10.e0(-53362227);
                                    qc5Var10.q(false);
                                    r0 = qc5Var10;
                                } else {
                                    nrVar3 = nrVar;
                                    qc5 qc5Var11 = qc5Var;
                                    nrVar4 = nrVar2;
                                    r08Var2 = r08Var;
                                    z9 = false;
                                    r1 = this;
                                    cm2Var2 = cm2Var;
                                    qc5Var11.e0(-53362227);
                                    qc5Var11.q(false);
                                    r0 = qc5Var11;
                                }
                                Modifier modifierB5 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                                fs0 fs0Var5 = mm5.a;
                                js7 js7VarC9 = my0.c(fs0Var5, z9);
                                int iHashCode14 = Long.hashCode(r0.T);
                                gx8 gx8VarM14 = r0.m();
                                Modifier modifierF14 = gjf.f(r0, modifierB5);
                                r0.i0();
                                if (r0.S) {
                                    f63Var2 = f63Var;
                                    r0.l(f63Var2);
                                } else {
                                    f63Var2 = r24;
                                    r0.r0();
                                }
                                bjf.j(nrVar111, r0, js7VarC9);
                                bjf.j(nrVar112, r0, gx8VarM14);
                                nr nrVar113 = nrVar3;
                                ih1.o(iHashCode14, r0, nrVar113, r0, e43Var5);
                                nr nrVar114 = nrVar4;
                                bjf.j(nrVar114, r0, modifierF14);
                                js7 js7VarC10 = my0.c(fs0Var5, false);
                                int iHashCode15 = Long.hashCode(r0.T);
                                gx8 gx8VarM15 = r0.m();
                                Modifier modifierF15 = gjf.f(r0, modifier2);
                                r0.i0();
                                boolean z114 = z4;
                                if (r0.S) {
                                    r0.l(f63Var2);
                                } else {
                                    r0.r0();
                                }
                                bjf.j(nrVar111, r0, js7VarC10);
                                bjf.j(nrVar112, r0, gx8VarM15);
                                ih1.o(iHashCode15, r0, nrVar113, r0, e43Var5);
                                bjf.j(nrVar114, r0, modifierF15);
                                i9 = i8 & 14;
                                if (i9 != 4) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if ((i4 & 14) != 4) {
                                    z11 = true;
                                } else {
                                    z11 = true;
                                }
                                z12 = z11 | z10;
                                objS = r0.S();
                                Object obj5 = s43.a;
                                if (z12) {
                                    objS = new rl2(r1, tm2Var, 1);
                                    r0.o0(objS);
                                } else {
                                    objS = new rl2(r1, tm2Var, 1);
                                    r0.o0(objS);
                                }
                                ma5 ma5Var7 = (ma5) objS;
                                if (i9 != 4) {
                                    z13 = true;
                                } else {
                                    z13 = true;
                                }
                                objS2 = r0.S();
                                if (z13) {
                                    ?? r111 = r0;
                                    q1 q1Var8 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                    r111.o0(q1Var8);
                                    objS2 = q1Var8;
                                    r13 = r111;
                                } else {
                                    ?? r112 = r0;
                                    q1 q1Var9 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                    r112.o0(q1Var9);
                                    objS2 = q1Var9;
                                    r13 = r112;
                                }
                                r6 = r13;
                                mx1.c(ma5Var7, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z114), r13), r6, ((i4 >> 18) & 112) | 3072);
                                r6.q(true);
                                r6.q(true);
                                if (cm2Var2 == null) {
                                    r6.e0(-52672787);
                                    r6.q(false);
                                } else {
                                    r6.e0(-52672787);
                                    r6.q(false);
                                }
                                r6.q(true);
                                z3 = z114;
                                r5 = r6;
                            } else {
                                z8 = true;
                            }
                            if (z6) {
                                dMin = al2.a(d);
                                cm2Var = am2Var;
                            } else if (k()) {
                                s42 s42Var6 = al2.a;
                                cm2Var = am2Var;
                                double d9 = d - 100.0d;
                                if (d > 600.0d) {
                                    d3 = 456.0d;
                                } else {
                                    d3 = 428.0d;
                                }
                                dMin = Math.min(d9, d3);
                            } else {
                                cm2Var = am2Var;
                                double dA6 = al2.a(d);
                                if (cm2Var == null) {
                                    d2 = 0.0d;
                                } else {
                                    d2 = 40.0d;
                                }
                                dMin = dA6 - d2;
                            }
                            Modifier modifierD6 = m8b.d(r08Var, 1.0f);
                            if (z7) {
                                w30Var = kjd.b;
                            } else {
                                w30Var = kjd.a;
                            }
                            z1a z1aVarA6 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                            int iHashCode16 = Long.hashCode(qc5Var.T);
                            gx8 gx8VarM16 = qc5Var.m();
                            Modifier modifierF16 = gjf.f(qc5Var, modifierD6);
                            m43.r.getClass();
                            boolean z115 = z14;
                            f63Var = l43.b;
                            qc5Var.i0();
                            if (qc5Var.S) {
                                qc5Var.l(f63Var);
                            } else {
                                qc5Var.r0();
                            }
                            nr nrVar115 = l43.f;
                            bjf.j(nrVar115, qc5Var, z1aVarA6);
                            nr nrVar116 = l43.e;
                            bjf.j(nrVar116, qc5Var, gx8VarM16);
                            Integer numValueOf6 = Integer.valueOf(iHashCode16);
                            nrVar = l43.g;
                            bjf.j(nrVar, qc5Var, numValueOf6);
                            e43 e43Var6 = l43.h;
                            bjf.i(qc5Var, e43Var6);
                            nrVar2 = l43.d;
                            bjf.j(nrVar2, qc5Var, modifierF16);
                            if (cm2Var != null) {
                                nrVar3 = nrVar;
                                qc5 qc5Var12 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var12.e0(-53362227);
                                qc5Var12.q(false);
                                r0 = qc5Var12;
                            } else {
                                nrVar3 = nrVar;
                                qc5 qc5Var13 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var13.e0(-53362227);
                                qc5Var13.q(false);
                                r0 = qc5Var13;
                            }
                            Modifier modifierB6 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                            fs0 fs0Var6 = mm5.a;
                            js7 js7VarC11 = my0.c(fs0Var6, z9);
                            int iHashCode17 = Long.hashCode(r0.T);
                            gx8 gx8VarM17 = r0.m();
                            Modifier modifierF17 = gjf.f(r0, modifierB6);
                            r0.i0();
                            if (r0.S) {
                                f63Var2 = f63Var;
                                r0.l(f63Var2);
                            } else {
                                f63Var2 = r24;
                                r0.r0();
                            }
                            bjf.j(nrVar115, r0, js7VarC11);
                            bjf.j(nrVar116, r0, gx8VarM17);
                            nr nrVar117 = nrVar3;
                            ih1.o(iHashCode17, r0, nrVar117, r0, e43Var6);
                            nr nrVar118 = nrVar4;
                            bjf.j(nrVar118, r0, modifierF17);
                            js7 js7VarC12 = my0.c(fs0Var6, false);
                            int iHashCode18 = Long.hashCode(r0.T);
                            gx8 gx8VarM18 = r0.m();
                            Modifier modifierF18 = gjf.f(r0, modifier2);
                            r0.i0();
                            boolean z116 = z4;
                            if (r0.S) {
                                r0.l(f63Var2);
                            } else {
                                r0.r0();
                            }
                            bjf.j(nrVar115, r0, js7VarC12);
                            bjf.j(nrVar116, r0, gx8VarM18);
                            ih1.o(iHashCode18, r0, nrVar117, r0, e43Var6);
                            bjf.j(nrVar118, r0, modifierF18);
                            i9 = i8 & 14;
                            if (i9 != 4) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if ((i4 & 14) != 4) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            z12 = z11 | z10;
                            objS = r0.S();
                            Object obj6 = s43.a;
                            if (z12) {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            } else {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            }
                            ma5 ma5Var8 = (ma5) objS;
                            if (i9 != 4) {
                                z13 = true;
                            } else {
                                z13 = true;
                            }
                            objS2 = r0.S();
                            if (z13) {
                                ?? r113 = r0;
                                q1 q1Var10 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r113.o0(q1Var10);
                                objS2 = q1Var10;
                                r13 = r113;
                            } else {
                                ?? r114 = r0;
                                q1 q1Var11 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r114.o0(q1Var11);
                                objS2 = q1Var11;
                                r13 = r114;
                            }
                            r6 = r13;
                            mx1.c(ma5Var8, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z116), r13), r6, ((i4 >> 18) & 112) | 3072);
                            r6.q(true);
                            r6.q(true);
                            if (cm2Var2 == null) {
                                r6.e0(-52672787);
                                r6.q(false);
                            } else {
                                r6.e0(-52672787);
                                r6.q(false);
                            }
                            r6.q(true);
                            z3 = z116;
                            r5 = r6;
                        } else {
                            modifier2 = modifier3;
                        }
                        am2Var = bm2Var2;
                        if (tm2Var.h) {
                            if (am2Var != null) {
                                pi2Var = this.e;
                                if (((nr1) pi2Var.invoke()).a) {
                                    z8 = true;
                                    if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                        zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                                    }
                                } else {
                                    z8 = true;
                                }
                                zD = false;
                            } else {
                                z8 = true;
                                zD = false;
                            }
                            if (zD) {
                            }
                            if (z6) {
                                dMin = al2.a(d);
                                cm2Var = am2Var;
                            } else if (k()) {
                                s42 s42Var7 = al2.a;
                                cm2Var = am2Var;
                                double d10 = d - 100.0d;
                                if (d > 600.0d) {
                                    d3 = 456.0d;
                                } else {
                                    d3 = 428.0d;
                                }
                                dMin = Math.min(d10, d3);
                            } else {
                                cm2Var = am2Var;
                                double dA7 = al2.a(d);
                                if (cm2Var == null) {
                                    d2 = 0.0d;
                                } else {
                                    d2 = 40.0d;
                                }
                                dMin = dA7 - d2;
                            }
                            Modifier modifierD7 = m8b.d(r08Var, 1.0f);
                            if (z7) {
                                w30Var = kjd.b;
                            } else {
                                w30Var = kjd.a;
                            }
                            z1a z1aVarA7 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                            int iHashCode19 = Long.hashCode(qc5Var.T);
                            gx8 gx8VarM19 = qc5Var.m();
                            Modifier modifierF19 = gjf.f(qc5Var, modifierD7);
                            m43.r.getClass();
                            boolean z117 = z14;
                            f63Var = l43.b;
                            qc5Var.i0();
                            if (qc5Var.S) {
                                qc5Var.l(f63Var);
                            } else {
                                qc5Var.r0();
                            }
                            nr nrVar119 = l43.f;
                            bjf.j(nrVar119, qc5Var, z1aVarA7);
                            nr nrVar1110 = l43.e;
                            bjf.j(nrVar1110, qc5Var, gx8VarM19);
                            Integer numValueOf7 = Integer.valueOf(iHashCode19);
                            nrVar = l43.g;
                            bjf.j(nrVar, qc5Var, numValueOf7);
                            e43 e43Var7 = l43.h;
                            bjf.i(qc5Var, e43Var7);
                            nrVar2 = l43.d;
                            bjf.j(nrVar2, qc5Var, modifierF19);
                            if (cm2Var != null) {
                                nrVar3 = nrVar;
                                qc5 qc5Var14 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var14.e0(-53362227);
                                qc5Var14.q(false);
                                r0 = qc5Var14;
                            } else {
                                nrVar3 = nrVar;
                                qc5 qc5Var15 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var15.e0(-53362227);
                                qc5Var15.q(false);
                                r0 = qc5Var15;
                            }
                            Modifier modifierB7 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                            fs0 fs0Var7 = mm5.a;
                            js7 js7VarC13 = my0.c(fs0Var7, z9);
                            int iHashCode110 = Long.hashCode(r0.T);
                            gx8 gx8VarM110 = r0.m();
                            Modifier modifierF110 = gjf.f(r0, modifierB7);
                            r0.i0();
                            if (r0.S) {
                                f63Var2 = f63Var;
                                r0.l(f63Var2);
                            } else {
                                f63Var2 = r24;
                                r0.r0();
                            }
                            bjf.j(nrVar119, r0, js7VarC13);
                            bjf.j(nrVar1110, r0, gx8VarM110);
                            nr nrVar1111 = nrVar3;
                            ih1.o(iHashCode110, r0, nrVar1111, r0, e43Var7);
                            nr nrVar1112 = nrVar4;
                            bjf.j(nrVar1112, r0, modifierF110);
                            js7 js7VarC14 = my0.c(fs0Var7, false);
                            int iHashCode111 = Long.hashCode(r0.T);
                            gx8 gx8VarM111 = r0.m();
                            Modifier modifierF111 = gjf.f(r0, modifier2);
                            r0.i0();
                            boolean z118 = z4;
                            if (r0.S) {
                                r0.l(f63Var2);
                            } else {
                                r0.r0();
                            }
                            bjf.j(nrVar119, r0, js7VarC14);
                            bjf.j(nrVar1110, r0, gx8VarM111);
                            ih1.o(iHashCode111, r0, nrVar1111, r0, e43Var7);
                            bjf.j(nrVar1112, r0, modifierF111);
                            i9 = i8 & 14;
                            if (i9 != 4) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if ((i4 & 14) != 4) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            z12 = z11 | z10;
                            objS = r0.S();
                            Object obj7 = s43.a;
                            if (z12) {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            } else {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            }
                            ma5 ma5Var9 = (ma5) objS;
                            if (i9 != 4) {
                                z13 = true;
                            } else {
                                z13 = true;
                            }
                            objS2 = r0.S();
                            if (z13) {
                                ?? r115 = r0;
                                q1 q1Var12 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r115.o0(q1Var12);
                                objS2 = q1Var12;
                                r13 = r115;
                            } else {
                                ?? r116 = r0;
                                q1 q1Var13 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r116.o0(q1Var13);
                                objS2 = q1Var13;
                                r13 = r116;
                            }
                            r6 = r13;
                            mx1.c(ma5Var9, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z118), r13), r6, ((i4 >> 18) & 112) | 3072);
                            r6.q(true);
                            r6.q(true);
                            if (cm2Var2 == null) {
                                r6.e0(-52672787);
                                r6.q(false);
                            } else {
                                r6.e0(-52672787);
                                r6.q(false);
                            }
                            r6.q(true);
                            z3 = z118;
                            r5 = r6;
                        } else {
                            z8 = true;
                        }
                        if (z6) {
                            dMin = al2.a(d);
                            cm2Var = am2Var;
                        } else if (k()) {
                            s42 s42Var8 = al2.a;
                            cm2Var = am2Var;
                            double d11 = d - 100.0d;
                            if (d > 600.0d) {
                                d3 = 456.0d;
                            } else {
                                d3 = 428.0d;
                            }
                            dMin = Math.min(d11, d3);
                        } else {
                            cm2Var = am2Var;
                            double dA8 = al2.a(d);
                            if (cm2Var == null) {
                                d2 = 0.0d;
                            } else {
                                d2 = 40.0d;
                            }
                            dMin = dA8 - d2;
                        }
                        Modifier modifierD8 = m8b.d(r08Var, 1.0f);
                        if (z7) {
                            w30Var = kjd.b;
                        } else {
                            w30Var = kjd.a;
                        }
                        z1a z1aVarA8 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                        int iHashCode112 = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM112 = qc5Var.m();
                        Modifier modifierF112 = gjf.f(qc5Var, modifierD8);
                        m43.r.getClass();
                        boolean z119 = z14;
                        f63Var = l43.b;
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(f63Var);
                        } else {
                            qc5Var.r0();
                        }
                        nr nrVar1113 = l43.f;
                        bjf.j(nrVar1113, qc5Var, z1aVarA8);
                        nr nrVar1114 = l43.e;
                        bjf.j(nrVar1114, qc5Var, gx8VarM112);
                        Integer numValueOf8 = Integer.valueOf(iHashCode112);
                        nrVar = l43.g;
                        bjf.j(nrVar, qc5Var, numValueOf8);
                        e43 e43Var8 = l43.h;
                        bjf.i(qc5Var, e43Var8);
                        nrVar2 = l43.d;
                        bjf.j(nrVar2, qc5Var, modifierF112);
                        if (cm2Var != null) {
                            nrVar3 = nrVar;
                            qc5 qc5Var16 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var16.e0(-53362227);
                            qc5Var16.q(false);
                            r0 = qc5Var16;
                        } else {
                            nrVar3 = nrVar;
                            qc5 qc5Var17 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var17.e0(-53362227);
                            qc5Var17.q(false);
                            r0 = qc5Var17;
                        }
                        Modifier modifierB8 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                        fs0 fs0Var8 = mm5.a;
                        js7 js7VarC15 = my0.c(fs0Var8, z9);
                        int iHashCode113 = Long.hashCode(r0.T);
                        gx8 gx8VarM113 = r0.m();
                        Modifier modifierF113 = gjf.f(r0, modifierB8);
                        r0.i0();
                        if (r0.S) {
                            f63Var2 = f63Var;
                            r0.l(f63Var2);
                        } else {
                            f63Var2 = r24;
                            r0.r0();
                        }
                        bjf.j(nrVar1113, r0, js7VarC15);
                        bjf.j(nrVar1114, r0, gx8VarM113);
                        nr nrVar1115 = nrVar3;
                        ih1.o(iHashCode113, r0, nrVar1115, r0, e43Var8);
                        nr nrVar1116 = nrVar4;
                        bjf.j(nrVar1116, r0, modifierF113);
                        js7 js7VarC16 = my0.c(fs0Var8, false);
                        int iHashCode114 = Long.hashCode(r0.T);
                        gx8 gx8VarM114 = r0.m();
                        Modifier modifierF114 = gjf.f(r0, modifier2);
                        r0.i0();
                        boolean z1110 = z4;
                        if (r0.S) {
                            r0.l(f63Var2);
                        } else {
                            r0.r0();
                        }
                        bjf.j(nrVar1113, r0, js7VarC16);
                        bjf.j(nrVar1114, r0, gx8VarM114);
                        ih1.o(iHashCode114, r0, nrVar1115, r0, e43Var8);
                        bjf.j(nrVar1116, r0, modifierF114);
                        i9 = i8 & 14;
                        if (i9 != 4) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if ((i4 & 14) != 4) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        z12 = z11 | z10;
                        objS = r0.S();
                        Object obj8 = s43.a;
                        if (z12) {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        } else {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        }
                        ma5 ma5Var10 = (ma5) objS;
                        if (i9 != 4) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        objS2 = r0.S();
                        if (z13) {
                            ?? r117 = r0;
                            q1 q1Var14 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r117.o0(q1Var14);
                            objS2 = q1Var14;
                            r13 = r117;
                        } else {
                            ?? r118 = r0;
                            q1 q1Var15 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r118.o0(q1Var15);
                            objS2 = q1Var15;
                            r13 = r118;
                        }
                        r6 = r13;
                        mx1.c(ma5Var10, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z1110), r13), r6, ((i4 >> 18) & 112) | 3072);
                        r6.q(true);
                        r6.q(true);
                        if (cm2Var2 == null) {
                            r6.e0(-52672787);
                            r6.q(false);
                        } else {
                            r6.e0(-52672787);
                            r6.q(false);
                        }
                        r6.q(true);
                        z3 = z1110;
                        r5 = r6;
                    }
                    z7 = true;
                    m92Var = this.a.a.g().c;
                    bm2 bm2Var3 = null;
                    if (m92Var != null) {
                        modifier2 = modifier3;
                        if (!m92Var.b()) {
                        }
                        if (tm2Var.h) {
                            if (am2Var != null) {
                                pi2Var = this.e;
                                if (((nr1) pi2Var.invoke()).a) {
                                    z8 = true;
                                    if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                        zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                                    }
                                } else {
                                    z8 = true;
                                }
                                zD = false;
                            } else {
                                z8 = true;
                                zD = false;
                            }
                            if (zD) {
                            }
                            if (z6) {
                                dMin = al2.a(d);
                                cm2Var = am2Var;
                            } else if (k()) {
                                s42 s42Var9 = al2.a;
                                cm2Var = am2Var;
                                double d12 = d - 100.0d;
                                if (d > 600.0d) {
                                    d3 = 456.0d;
                                } else {
                                    d3 = 428.0d;
                                }
                                dMin = Math.min(d12, d3);
                            } else {
                                cm2Var = am2Var;
                                double dA9 = al2.a(d);
                                if (cm2Var == null) {
                                    d2 = 0.0d;
                                } else {
                                    d2 = 40.0d;
                                }
                                dMin = dA9 - d2;
                            }
                            Modifier modifierD9 = m8b.d(r08Var, 1.0f);
                            if (z7) {
                                w30Var = kjd.b;
                            } else {
                                w30Var = kjd.a;
                            }
                            z1a z1aVarA9 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                            int iHashCode115 = Long.hashCode(qc5Var.T);
                            gx8 gx8VarM115 = qc5Var.m();
                            Modifier modifierF115 = gjf.f(qc5Var, modifierD9);
                            m43.r.getClass();
                            boolean z1111 = z14;
                            f63Var = l43.b;
                            qc5Var.i0();
                            if (qc5Var.S) {
                                qc5Var.l(f63Var);
                            } else {
                                qc5Var.r0();
                            }
                            nr nrVar1117 = l43.f;
                            bjf.j(nrVar1117, qc5Var, z1aVarA9);
                            nr nrVar1118 = l43.e;
                            bjf.j(nrVar1118, qc5Var, gx8VarM115);
                            Integer numValueOf9 = Integer.valueOf(iHashCode115);
                            nrVar = l43.g;
                            bjf.j(nrVar, qc5Var, numValueOf9);
                            e43 e43Var9 = l43.h;
                            bjf.i(qc5Var, e43Var9);
                            nrVar2 = l43.d;
                            bjf.j(nrVar2, qc5Var, modifierF115);
                            if (cm2Var != null) {
                                nrVar3 = nrVar;
                                qc5 qc5Var18 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var18.e0(-53362227);
                                qc5Var18.q(false);
                                r0 = qc5Var18;
                            } else {
                                nrVar3 = nrVar;
                                qc5 qc5Var19 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var19.e0(-53362227);
                                qc5Var19.q(false);
                                r0 = qc5Var19;
                            }
                            Modifier modifierB9 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                            fs0 fs0Var9 = mm5.a;
                            js7 js7VarC17 = my0.c(fs0Var9, z9);
                            int iHashCode116 = Long.hashCode(r0.T);
                            gx8 gx8VarM116 = r0.m();
                            Modifier modifierF116 = gjf.f(r0, modifierB9);
                            r0.i0();
                            if (r0.S) {
                                f63Var2 = f63Var;
                                r0.l(f63Var2);
                            } else {
                                f63Var2 = r24;
                                r0.r0();
                            }
                            bjf.j(nrVar1117, r0, js7VarC17);
                            bjf.j(nrVar1118, r0, gx8VarM116);
                            nr nrVar1119 = nrVar3;
                            ih1.o(iHashCode116, r0, nrVar1119, r0, e43Var9);
                            nr nrVar11110 = nrVar4;
                            bjf.j(nrVar11110, r0, modifierF116);
                            js7 js7VarC18 = my0.c(fs0Var9, false);
                            int iHashCode117 = Long.hashCode(r0.T);
                            gx8 gx8VarM117 = r0.m();
                            Modifier modifierF117 = gjf.f(r0, modifier2);
                            r0.i0();
                            boolean z1112 = z4;
                            if (r0.S) {
                                r0.l(f63Var2);
                            } else {
                                r0.r0();
                            }
                            bjf.j(nrVar1117, r0, js7VarC18);
                            bjf.j(nrVar1118, r0, gx8VarM117);
                            ih1.o(iHashCode117, r0, nrVar1119, r0, e43Var9);
                            bjf.j(nrVar11110, r0, modifierF117);
                            i9 = i8 & 14;
                            if (i9 != 4) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if ((i4 & 14) != 4) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            z12 = z11 | z10;
                            objS = r0.S();
                            Object obj9 = s43.a;
                            if (z12) {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            } else {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            }
                            ma5 ma5Var11 = (ma5) objS;
                            if (i9 != 4) {
                                z13 = true;
                            } else {
                                z13 = true;
                            }
                            objS2 = r0.S();
                            if (z13) {
                                ?? r119 = r0;
                                q1 q1Var16 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r119.o0(q1Var16);
                                objS2 = q1Var16;
                                r13 = r119;
                            } else {
                                ?? r1110 = r0;
                                q1 q1Var17 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r1110.o0(q1Var17);
                                objS2 = q1Var17;
                                r13 = r1110;
                            }
                            r6 = r13;
                            mx1.c(ma5Var11, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z1112), r13), r6, ((i4 >> 18) & 112) | 3072);
                            r6.q(true);
                            r6.q(true);
                            if (cm2Var2 == null) {
                                r6.e0(-52672787);
                                r6.q(false);
                            } else {
                                r6.e0(-52672787);
                                r6.q(false);
                            }
                            r6.q(true);
                            z3 = z1112;
                            r5 = r6;
                        } else {
                            z8 = true;
                        }
                        if (z6) {
                            dMin = al2.a(d);
                            cm2Var = am2Var;
                        } else if (k()) {
                            s42 s42Var10 = al2.a;
                            cm2Var = am2Var;
                            double d13 = d - 100.0d;
                            if (d > 600.0d) {
                                d3 = 456.0d;
                            } else {
                                d3 = 428.0d;
                            }
                            dMin = Math.min(d13, d3);
                        } else {
                            cm2Var = am2Var;
                            double dA10 = al2.a(d);
                            if (cm2Var == null) {
                                d2 = 0.0d;
                            } else {
                                d2 = 40.0d;
                            }
                            dMin = dA10 - d2;
                        }
                        Modifier modifierD10 = m8b.d(r08Var, 1.0f);
                        if (z7) {
                            w30Var = kjd.b;
                        } else {
                            w30Var = kjd.a;
                        }
                        z1a z1aVarA10 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                        int iHashCode118 = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM118 = qc5Var.m();
                        Modifier modifierF118 = gjf.f(qc5Var, modifierD10);
                        m43.r.getClass();
                        boolean z1113 = z14;
                        f63Var = l43.b;
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(f63Var);
                        } else {
                            qc5Var.r0();
                        }
                        nr nrVar11111 = l43.f;
                        bjf.j(nrVar11111, qc5Var, z1aVarA10);
                        nr nrVar11112 = l43.e;
                        bjf.j(nrVar11112, qc5Var, gx8VarM118);
                        Integer numValueOf10 = Integer.valueOf(iHashCode118);
                        nrVar = l43.g;
                        bjf.j(nrVar, qc5Var, numValueOf10);
                        e43 e43Var10 = l43.h;
                        bjf.i(qc5Var, e43Var10);
                        nrVar2 = l43.d;
                        bjf.j(nrVar2, qc5Var, modifierF118);
                        if (cm2Var != null) {
                            nrVar3 = nrVar;
                            qc5 qc5Var110 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var110.e0(-53362227);
                            qc5Var110.q(false);
                            r0 = qc5Var110;
                        } else {
                            nrVar3 = nrVar;
                            qc5 qc5Var111 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var111.e0(-53362227);
                            qc5Var111.q(false);
                            r0 = qc5Var111;
                        }
                        Modifier modifierB10 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                        fs0 fs0Var10 = mm5.a;
                        js7 js7VarC19 = my0.c(fs0Var10, z9);
                        int iHashCode119 = Long.hashCode(r0.T);
                        gx8 gx8VarM119 = r0.m();
                        Modifier modifierF119 = gjf.f(r0, modifierB10);
                        r0.i0();
                        if (r0.S) {
                            f63Var2 = f63Var;
                            r0.l(f63Var2);
                        } else {
                            f63Var2 = r24;
                            r0.r0();
                        }
                        bjf.j(nrVar11111, r0, js7VarC19);
                        bjf.j(nrVar11112, r0, gx8VarM119);
                        nr nrVar11113 = nrVar3;
                        ih1.o(iHashCode119, r0, nrVar11113, r0, e43Var10);
                        nr nrVar11114 = nrVar4;
                        bjf.j(nrVar11114, r0, modifierF119);
                        js7 js7VarC110 = my0.c(fs0Var10, false);
                        int iHashCode1110 = Long.hashCode(r0.T);
                        gx8 gx8VarM1110 = r0.m();
                        Modifier modifierF1110 = gjf.f(r0, modifier2);
                        r0.i0();
                        boolean z1114 = z4;
                        if (r0.S) {
                            r0.l(f63Var2);
                        } else {
                            r0.r0();
                        }
                        bjf.j(nrVar11111, r0, js7VarC110);
                        bjf.j(nrVar11112, r0, gx8VarM1110);
                        ih1.o(iHashCode1110, r0, nrVar11113, r0, e43Var10);
                        bjf.j(nrVar11114, r0, modifierF1110);
                        i9 = i8 & 14;
                        if (i9 != 4) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if ((i4 & 14) != 4) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        z12 = z11 | z10;
                        objS = r0.S();
                        Object obj10 = s43.a;
                        if (z12) {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        } else {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        }
                        ma5 ma5Var12 = (ma5) objS;
                        if (i9 != 4) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        objS2 = r0.S();
                        if (z13) {
                            ?? r1111 = r0;
                            q1 q1Var18 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r1111.o0(q1Var18);
                            objS2 = q1Var18;
                            r13 = r1111;
                        } else {
                            ?? r1112 = r0;
                            q1 q1Var19 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r1112.o0(q1Var19);
                            objS2 = q1Var19;
                            r13 = r1112;
                        }
                        r6 = r13;
                        mx1.c(ma5Var12, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z1114), r13), r6, ((i4 >> 18) & 112) | 3072);
                        r6.q(true);
                        r6.q(true);
                        if (cm2Var2 == null) {
                            r6.e0(-52672787);
                            r6.q(false);
                        } else {
                            r6.e0(-52672787);
                            r6.q(false);
                        }
                        r6.q(true);
                        z3 = z1114;
                        r5 = r6;
                    } else {
                        modifier2 = modifier3;
                    }
                    am2Var = bm2Var3;
                    if (tm2Var.h) {
                        if (am2Var != null) {
                            pi2Var = this.e;
                            if (((nr1) pi2Var.invoke()).a) {
                                z8 = true;
                                if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                    zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                                }
                            } else {
                                z8 = true;
                            }
                            zD = false;
                        } else {
                            z8 = true;
                            zD = false;
                        }
                        if (zD) {
                        }
                        if (z6) {
                            dMin = al2.a(d);
                            cm2Var = am2Var;
                        } else if (k()) {
                            s42 s42Var11 = al2.a;
                            cm2Var = am2Var;
                            double d14 = d - 100.0d;
                            if (d > 600.0d) {
                                d3 = 456.0d;
                            } else {
                                d3 = 428.0d;
                            }
                            dMin = Math.min(d14, d3);
                        } else {
                            cm2Var = am2Var;
                            double dA11 = al2.a(d);
                            if (cm2Var == null) {
                                d2 = 0.0d;
                            } else {
                                d2 = 40.0d;
                            }
                            dMin = dA11 - d2;
                        }
                        Modifier modifierD11 = m8b.d(r08Var, 1.0f);
                        if (z7) {
                            w30Var = kjd.b;
                        } else {
                            w30Var = kjd.a;
                        }
                        z1a z1aVarA11 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                        int iHashCode1111 = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM1111 = qc5Var.m();
                        Modifier modifierF1111 = gjf.f(qc5Var, modifierD11);
                        m43.r.getClass();
                        boolean z1115 = z14;
                        f63Var = l43.b;
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(f63Var);
                        } else {
                            qc5Var.r0();
                        }
                        nr nrVar11115 = l43.f;
                        bjf.j(nrVar11115, qc5Var, z1aVarA11);
                        nr nrVar11116 = l43.e;
                        bjf.j(nrVar11116, qc5Var, gx8VarM1111);
                        Integer numValueOf11 = Integer.valueOf(iHashCode1111);
                        nrVar = l43.g;
                        bjf.j(nrVar, qc5Var, numValueOf11);
                        e43 e43Var11 = l43.h;
                        bjf.i(qc5Var, e43Var11);
                        nrVar2 = l43.d;
                        bjf.j(nrVar2, qc5Var, modifierF1111);
                        if (cm2Var != null) {
                            nrVar3 = nrVar;
                            qc5 qc5Var112 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var112.e0(-53362227);
                            qc5Var112.q(false);
                            r0 = qc5Var112;
                        } else {
                            nrVar3 = nrVar;
                            qc5 qc5Var113 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var113.e0(-53362227);
                            qc5Var113.q(false);
                            r0 = qc5Var113;
                        }
                        Modifier modifierB11 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                        fs0 fs0Var11 = mm5.a;
                        js7 js7VarC111 = my0.c(fs0Var11, z9);
                        int iHashCode1112 = Long.hashCode(r0.T);
                        gx8 gx8VarM1112 = r0.m();
                        Modifier modifierF1112 = gjf.f(r0, modifierB11);
                        r0.i0();
                        if (r0.S) {
                            f63Var2 = f63Var;
                            r0.l(f63Var2);
                        } else {
                            f63Var2 = r24;
                            r0.r0();
                        }
                        bjf.j(nrVar11115, r0, js7VarC111);
                        bjf.j(nrVar11116, r0, gx8VarM1112);
                        nr nrVar11117 = nrVar3;
                        ih1.o(iHashCode1112, r0, nrVar11117, r0, e43Var11);
                        nr nrVar11118 = nrVar4;
                        bjf.j(nrVar11118, r0, modifierF1112);
                        js7 js7VarC112 = my0.c(fs0Var11, false);
                        int iHashCode1113 = Long.hashCode(r0.T);
                        gx8 gx8VarM1113 = r0.m();
                        Modifier modifierF1113 = gjf.f(r0, modifier2);
                        r0.i0();
                        boolean z1116 = z4;
                        if (r0.S) {
                            r0.l(f63Var2);
                        } else {
                            r0.r0();
                        }
                        bjf.j(nrVar11115, r0, js7VarC112);
                        bjf.j(nrVar11116, r0, gx8VarM1113);
                        ih1.o(iHashCode1113, r0, nrVar11117, r0, e43Var11);
                        bjf.j(nrVar11118, r0, modifierF1113);
                        i9 = i8 & 14;
                        if (i9 != 4) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if ((i4 & 14) != 4) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        z12 = z11 | z10;
                        objS = r0.S();
                        Object obj11 = s43.a;
                        if (z12) {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        } else {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        }
                        ma5 ma5Var13 = (ma5) objS;
                        if (i9 != 4) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        objS2 = r0.S();
                        if (z13) {
                            ?? r1113 = r0;
                            q1 q1Var110 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r1113.o0(q1Var110);
                            objS2 = q1Var110;
                            r13 = r1113;
                        } else {
                            ?? r1114 = r0;
                            q1 q1Var111 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r1114.o0(q1Var111);
                            objS2 = q1Var111;
                            r13 = r1114;
                        }
                        r6 = r13;
                        mx1.c(ma5Var13, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z1116), r13), r6, ((i4 >> 18) & 112) | 3072);
                        r6.q(true);
                        r6.q(true);
                        if (cm2Var2 == null) {
                            r6.e0(-52672787);
                            r6.q(false);
                        } else {
                            r6.e0(-52672787);
                            r6.q(false);
                        }
                        r6.q(true);
                        z3 = z1116;
                        r5 = r6;
                    } else {
                        z8 = true;
                    }
                    if (z6) {
                        dMin = al2.a(d);
                        cm2Var = am2Var;
                    } else if (k()) {
                        s42 s42Var12 = al2.a;
                        cm2Var = am2Var;
                        double d15 = d - 100.0d;
                        if (d > 600.0d) {
                            d3 = 456.0d;
                        } else {
                            d3 = 428.0d;
                        }
                        dMin = Math.min(d15, d3);
                    } else {
                        cm2Var = am2Var;
                        double dA12 = al2.a(d);
                        if (cm2Var == null) {
                            d2 = 0.0d;
                        } else {
                            d2 = 40.0d;
                        }
                        dMin = dA12 - d2;
                    }
                    Modifier modifierD12 = m8b.d(r08Var, 1.0f);
                    if (z7) {
                        w30Var = kjd.b;
                    } else {
                        w30Var = kjd.a;
                    }
                    z1a z1aVarA12 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                    int iHashCode1114 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM1114 = qc5Var.m();
                    Modifier modifierF1114 = gjf.f(qc5Var, modifierD12);
                    m43.r.getClass();
                    boolean z1117 = z14;
                    f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    nr nrVar11119 = l43.f;
                    bjf.j(nrVar11119, qc5Var, z1aVarA12);
                    nr nrVar111110 = l43.e;
                    bjf.j(nrVar111110, qc5Var, gx8VarM1114);
                    Integer numValueOf12 = Integer.valueOf(iHashCode1114);
                    nrVar = l43.g;
                    bjf.j(nrVar, qc5Var, numValueOf12);
                    e43 e43Var12 = l43.h;
                    bjf.i(qc5Var, e43Var12);
                    nrVar2 = l43.d;
                    bjf.j(nrVar2, qc5Var, modifierF1114);
                    if (cm2Var != null) {
                        nrVar3 = nrVar;
                        qc5 qc5Var114 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var114.e0(-53362227);
                        qc5Var114.q(false);
                        r0 = qc5Var114;
                    } else {
                        nrVar3 = nrVar;
                        qc5 qc5Var115 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var115.e0(-53362227);
                        qc5Var115.q(false);
                        r0 = qc5Var115;
                    }
                    Modifier modifierB12 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                    fs0 fs0Var12 = mm5.a;
                    js7 js7VarC113 = my0.c(fs0Var12, z9);
                    int iHashCode1115 = Long.hashCode(r0.T);
                    gx8 gx8VarM1115 = r0.m();
                    Modifier modifierF1115 = gjf.f(r0, modifierB12);
                    r0.i0();
                    if (r0.S) {
                        f63Var2 = f63Var;
                        r0.l(f63Var2);
                    } else {
                        f63Var2 = r24;
                        r0.r0();
                    }
                    bjf.j(nrVar11119, r0, js7VarC113);
                    bjf.j(nrVar111110, r0, gx8VarM1115);
                    nr nrVar111111 = nrVar3;
                    ih1.o(iHashCode1115, r0, nrVar111111, r0, e43Var12);
                    nr nrVar111112 = nrVar4;
                    bjf.j(nrVar111112, r0, modifierF1115);
                    js7 js7VarC114 = my0.c(fs0Var12, false);
                    int iHashCode1116 = Long.hashCode(r0.T);
                    gx8 gx8VarM1116 = r0.m();
                    Modifier modifierF1116 = gjf.f(r0, modifier2);
                    r0.i0();
                    boolean z1118 = z4;
                    if (r0.S) {
                        r0.l(f63Var2);
                    } else {
                        r0.r0();
                    }
                    bjf.j(nrVar11119, r0, js7VarC114);
                    bjf.j(nrVar111110, r0, gx8VarM1116);
                    ih1.o(iHashCode1116, r0, nrVar111111, r0, e43Var12);
                    bjf.j(nrVar111112, r0, modifierF1116);
                    i9 = i8 & 14;
                    if (i9 != 4) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if ((i4 & 14) != 4) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    z12 = z11 | z10;
                    objS = r0.S();
                    Object obj12 = s43.a;
                    if (z12) {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    } else {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    }
                    ma5 ma5Var14 = (ma5) objS;
                    if (i9 != 4) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    objS2 = r0.S();
                    if (z13) {
                        ?? r1115 = r0;
                        q1 q1Var112 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r1115.o0(q1Var112);
                        objS2 = q1Var112;
                        r13 = r1115;
                    } else {
                        ?? r1116 = r0;
                        q1 q1Var113 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r1116.o0(q1Var113);
                        objS2 = q1Var113;
                        r13 = r1116;
                    }
                    r6 = r13;
                    mx1.c(ma5Var14, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z1118), r13), r6, ((i4 >> 18) & 112) | 3072);
                    r6.q(true);
                    r6.q(true);
                    if (cm2Var2 == null) {
                        r6.e0(-52672787);
                        r6.q(false);
                    } else {
                        r6.e0(-52672787);
                        r6.q(false);
                    }
                    r6.q(true);
                    z3 = z1118;
                    r5 = r6;
                } else {
                    qc5Var.Y();
                    modifier2 = modifier;
                    z3 = z;
                    r5 = qc5Var;
                }
                sm9VarU = r5.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new bb5() { // from class: tl2
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj13, Object obj14) {
                            ((Integer) obj14).getClass();
                            int iH = bc3.h(i | 1);
                            this.a.e(tm2Var, d, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, modifier2, z3, (Composer) obj13, iH, i2);
                            return iic.a;
                        }
                    };
                }
            }
            i4 |= 805306368;
            if (qc5Var.i(this)) {
                i7 = 4;
            } else {
                i7 = 2;
            }
            i8 = 8 | i7;
            if ((i4 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (qc5Var.V(i4 & 1, z2)) {
                r08Var = r08.b;
                if (i10 != 0) {
                    modifier3 = r08Var;
                } else {
                    modifier3 = modifier;
                }
                if (i5 != 0) {
                    z4 = false;
                } else {
                    z4 = z;
                }
                z5 = sm2Var instanceof rm2;
                if (z5) {
                    if (k()) {
                        z6 = z5;
                        if (rg6.d(tm2Var.b(), "assistant")) {
                        }
                        m92Var = this.a.a.g().c;
                        bm2 bm2Var4 = null;
                        if (m92Var != null) {
                            modifier2 = modifier3;
                            if (!m92Var.b()) {
                            }
                            if (tm2Var.h) {
                                if (am2Var != null) {
                                    pi2Var = this.e;
                                    if (((nr1) pi2Var.invoke()).a) {
                                        z8 = true;
                                        if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                            zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                                        }
                                    } else {
                                        z8 = true;
                                    }
                                    zD = false;
                                } else {
                                    z8 = true;
                                    zD = false;
                                }
                                if (zD) {
                                }
                                if (z6) {
                                    dMin = al2.a(d);
                                    cm2Var = am2Var;
                                } else if (k()) {
                                    s42 s42Var13 = al2.a;
                                    cm2Var = am2Var;
                                    double d16 = d - 100.0d;
                                    if (d > 600.0d) {
                                        d3 = 456.0d;
                                    } else {
                                        d3 = 428.0d;
                                    }
                                    dMin = Math.min(d16, d3);
                                } else {
                                    cm2Var = am2Var;
                                    double dA13 = al2.a(d);
                                    if (cm2Var == null) {
                                        d2 = 0.0d;
                                    } else {
                                        d2 = 40.0d;
                                    }
                                    dMin = dA13 - d2;
                                }
                                Modifier modifierD13 = m8b.d(r08Var, 1.0f);
                                if (z7) {
                                    w30Var = kjd.b;
                                } else {
                                    w30Var = kjd.a;
                                }
                                z1a z1aVarA13 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                                int iHashCode1117 = Long.hashCode(qc5Var.T);
                                gx8 gx8VarM1117 = qc5Var.m();
                                Modifier modifierF1117 = gjf.f(qc5Var, modifierD13);
                                m43.r.getClass();
                                boolean z1119 = z14;
                                f63Var = l43.b;
                                qc5Var.i0();
                                if (qc5Var.S) {
                                    qc5Var.l(f63Var);
                                } else {
                                    qc5Var.r0();
                                }
                                nr nrVar111113 = l43.f;
                                bjf.j(nrVar111113, qc5Var, z1aVarA13);
                                nr nrVar111114 = l43.e;
                                bjf.j(nrVar111114, qc5Var, gx8VarM1117);
                                Integer numValueOf13 = Integer.valueOf(iHashCode1117);
                                nrVar = l43.g;
                                bjf.j(nrVar, qc5Var, numValueOf13);
                                e43 e43Var13 = l43.h;
                                bjf.i(qc5Var, e43Var13);
                                nrVar2 = l43.d;
                                bjf.j(nrVar2, qc5Var, modifierF1117);
                                if (cm2Var != null) {
                                    nrVar3 = nrVar;
                                    qc5 qc5Var116 = qc5Var;
                                    nrVar4 = nrVar2;
                                    r08Var2 = r08Var;
                                    z9 = false;
                                    r1 = this;
                                    cm2Var2 = cm2Var;
                                    qc5Var116.e0(-53362227);
                                    qc5Var116.q(false);
                                    r0 = qc5Var116;
                                } else {
                                    nrVar3 = nrVar;
                                    qc5 qc5Var117 = qc5Var;
                                    nrVar4 = nrVar2;
                                    r08Var2 = r08Var;
                                    z9 = false;
                                    r1 = this;
                                    cm2Var2 = cm2Var;
                                    qc5Var117.e0(-53362227);
                                    qc5Var117.q(false);
                                    r0 = qc5Var117;
                                }
                                Modifier modifierB13 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                                fs0 fs0Var13 = mm5.a;
                                js7 js7VarC115 = my0.c(fs0Var13, z9);
                                int iHashCode1118 = Long.hashCode(r0.T);
                                gx8 gx8VarM1118 = r0.m();
                                Modifier modifierF1118 = gjf.f(r0, modifierB13);
                                r0.i0();
                                if (r0.S) {
                                    f63Var2 = f63Var;
                                    r0.l(f63Var2);
                                } else {
                                    f63Var2 = r24;
                                    r0.r0();
                                }
                                bjf.j(nrVar111113, r0, js7VarC115);
                                bjf.j(nrVar111114, r0, gx8VarM1118);
                                nr nrVar111115 = nrVar3;
                                ih1.o(iHashCode1118, r0, nrVar111115, r0, e43Var13);
                                nr nrVar111116 = nrVar4;
                                bjf.j(nrVar111116, r0, modifierF1118);
                                js7 js7VarC116 = my0.c(fs0Var13, false);
                                int iHashCode1119 = Long.hashCode(r0.T);
                                gx8 gx8VarM1119 = r0.m();
                                Modifier modifierF1119 = gjf.f(r0, modifier2);
                                r0.i0();
                                boolean z11110 = z4;
                                if (r0.S) {
                                    r0.l(f63Var2);
                                } else {
                                    r0.r0();
                                }
                                bjf.j(nrVar111113, r0, js7VarC116);
                                bjf.j(nrVar111114, r0, gx8VarM1119);
                                ih1.o(iHashCode1119, r0, nrVar111115, r0, e43Var13);
                                bjf.j(nrVar111116, r0, modifierF1119);
                                i9 = i8 & 14;
                                if (i9 != 4) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if ((i4 & 14) != 4) {
                                    z11 = true;
                                } else {
                                    z11 = true;
                                }
                                z12 = z11 | z10;
                                objS = r0.S();
                                Object obj13 = s43.a;
                                if (z12) {
                                    objS = new rl2(r1, tm2Var, 1);
                                    r0.o0(objS);
                                } else {
                                    objS = new rl2(r1, tm2Var, 1);
                                    r0.o0(objS);
                                }
                                ma5 ma5Var15 = (ma5) objS;
                                if (i9 != 4) {
                                    z13 = true;
                                } else {
                                    z13 = true;
                                }
                                objS2 = r0.S();
                                if (z13) {
                                    ?? r1117 = r0;
                                    q1 q1Var114 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                    r1117.o0(q1Var114);
                                    objS2 = q1Var114;
                                    r13 = r1117;
                                } else {
                                    ?? r1118 = r0;
                                    q1 q1Var115 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                    r1118.o0(q1Var115);
                                    objS2 = q1Var115;
                                    r13 = r1118;
                                }
                                r6 = r13;
                                mx1.c(ma5Var15, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z11110), r13), r6, ((i4 >> 18) & 112) | 3072);
                                r6.q(true);
                                r6.q(true);
                                if (cm2Var2 == null) {
                                    r6.e0(-52672787);
                                    r6.q(false);
                                } else {
                                    r6.e0(-52672787);
                                    r6.q(false);
                                }
                                r6.q(true);
                                z3 = z11110;
                                r5 = r6;
                            } else {
                                z8 = true;
                            }
                            if (z6) {
                                dMin = al2.a(d);
                                cm2Var = am2Var;
                            } else if (k()) {
                                s42 s42Var14 = al2.a;
                                cm2Var = am2Var;
                                double d17 = d - 100.0d;
                                if (d > 600.0d) {
                                    d3 = 456.0d;
                                } else {
                                    d3 = 428.0d;
                                }
                                dMin = Math.min(d17, d3);
                            } else {
                                cm2Var = am2Var;
                                double dA14 = al2.a(d);
                                if (cm2Var == null) {
                                    d2 = 0.0d;
                                } else {
                                    d2 = 40.0d;
                                }
                                dMin = dA14 - d2;
                            }
                            Modifier modifierD14 = m8b.d(r08Var, 1.0f);
                            if (z7) {
                                w30Var = kjd.b;
                            } else {
                                w30Var = kjd.a;
                            }
                            z1a z1aVarA14 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                            int iHashCode11110 = Long.hashCode(qc5Var.T);
                            gx8 gx8VarM11110 = qc5Var.m();
                            Modifier modifierF11110 = gjf.f(qc5Var, modifierD14);
                            m43.r.getClass();
                            boolean z11111 = z14;
                            f63Var = l43.b;
                            qc5Var.i0();
                            if (qc5Var.S) {
                                qc5Var.l(f63Var);
                            } else {
                                qc5Var.r0();
                            }
                            nr nrVar111117 = l43.f;
                            bjf.j(nrVar111117, qc5Var, z1aVarA14);
                            nr nrVar111118 = l43.e;
                            bjf.j(nrVar111118, qc5Var, gx8VarM11110);
                            Integer numValueOf14 = Integer.valueOf(iHashCode11110);
                            nrVar = l43.g;
                            bjf.j(nrVar, qc5Var, numValueOf14);
                            e43 e43Var14 = l43.h;
                            bjf.i(qc5Var, e43Var14);
                            nrVar2 = l43.d;
                            bjf.j(nrVar2, qc5Var, modifierF11110);
                            if (cm2Var != null) {
                                nrVar3 = nrVar;
                                qc5 qc5Var118 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var118.e0(-53362227);
                                qc5Var118.q(false);
                                r0 = qc5Var118;
                            } else {
                                nrVar3 = nrVar;
                                qc5 qc5Var119 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var119.e0(-53362227);
                                qc5Var119.q(false);
                                r0 = qc5Var119;
                            }
                            Modifier modifierB14 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                            fs0 fs0Var14 = mm5.a;
                            js7 js7VarC117 = my0.c(fs0Var14, z9);
                            int iHashCode11111 = Long.hashCode(r0.T);
                            gx8 gx8VarM11111 = r0.m();
                            Modifier modifierF11111 = gjf.f(r0, modifierB14);
                            r0.i0();
                            if (r0.S) {
                                f63Var2 = f63Var;
                                r0.l(f63Var2);
                            } else {
                                f63Var2 = r24;
                                r0.r0();
                            }
                            bjf.j(nrVar111117, r0, js7VarC117);
                            bjf.j(nrVar111118, r0, gx8VarM11111);
                            nr nrVar111119 = nrVar3;
                            ih1.o(iHashCode11111, r0, nrVar111119, r0, e43Var14);
                            nr nrVar1111110 = nrVar4;
                            bjf.j(nrVar1111110, r0, modifierF11111);
                            js7 js7VarC118 = my0.c(fs0Var14, false);
                            int iHashCode11112 = Long.hashCode(r0.T);
                            gx8 gx8VarM11112 = r0.m();
                            Modifier modifierF11112 = gjf.f(r0, modifier2);
                            r0.i0();
                            boolean z11112 = z4;
                            if (r0.S) {
                                r0.l(f63Var2);
                            } else {
                                r0.r0();
                            }
                            bjf.j(nrVar111117, r0, js7VarC118);
                            bjf.j(nrVar111118, r0, gx8VarM11112);
                            ih1.o(iHashCode11112, r0, nrVar111119, r0, e43Var14);
                            bjf.j(nrVar1111110, r0, modifierF11112);
                            i9 = i8 & 14;
                            if (i9 != 4) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if ((i4 & 14) != 4) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            z12 = z11 | z10;
                            objS = r0.S();
                            Object obj14 = s43.a;
                            if (z12) {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            } else {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            }
                            ma5 ma5Var16 = (ma5) objS;
                            if (i9 != 4) {
                                z13 = true;
                            } else {
                                z13 = true;
                            }
                            objS2 = r0.S();
                            if (z13) {
                                ?? r1119 = r0;
                                q1 q1Var116 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r1119.o0(q1Var116);
                                objS2 = q1Var116;
                                r13 = r1119;
                            } else {
                                ?? r11110 = r0;
                                q1 q1Var117 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r11110.o0(q1Var117);
                                objS2 = q1Var117;
                                r13 = r11110;
                            }
                            r6 = r13;
                            mx1.c(ma5Var16, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z11112), r13), r6, ((i4 >> 18) & 112) | 3072);
                            r6.q(true);
                            r6.q(true);
                            if (cm2Var2 == null) {
                                r6.e0(-52672787);
                                r6.q(false);
                            } else {
                                r6.e0(-52672787);
                                r6.q(false);
                            }
                            r6.q(true);
                            z3 = z11112;
                            r5 = r6;
                        } else {
                            modifier2 = modifier3;
                        }
                        am2Var = bm2Var4;
                        if (tm2Var.h) {
                            if (am2Var != null) {
                                pi2Var = this.e;
                                if (((nr1) pi2Var.invoke()).a) {
                                    z8 = true;
                                    if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                        zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                                    }
                                } else {
                                    z8 = true;
                                }
                                zD = false;
                            } else {
                                z8 = true;
                                zD = false;
                            }
                            if (zD) {
                            }
                            if (z6) {
                                dMin = al2.a(d);
                                cm2Var = am2Var;
                            } else if (k()) {
                                s42 s42Var15 = al2.a;
                                cm2Var = am2Var;
                                double d18 = d - 100.0d;
                                if (d > 600.0d) {
                                    d3 = 456.0d;
                                } else {
                                    d3 = 428.0d;
                                }
                                dMin = Math.min(d18, d3);
                            } else {
                                cm2Var = am2Var;
                                double dA15 = al2.a(d);
                                if (cm2Var == null) {
                                    d2 = 0.0d;
                                } else {
                                    d2 = 40.0d;
                                }
                                dMin = dA15 - d2;
                            }
                            Modifier modifierD15 = m8b.d(r08Var, 1.0f);
                            if (z7) {
                                w30Var = kjd.b;
                            } else {
                                w30Var = kjd.a;
                            }
                            z1a z1aVarA15 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                            int iHashCode11113 = Long.hashCode(qc5Var.T);
                            gx8 gx8VarM11113 = qc5Var.m();
                            Modifier modifierF11113 = gjf.f(qc5Var, modifierD15);
                            m43.r.getClass();
                            boolean z11113 = z14;
                            f63Var = l43.b;
                            qc5Var.i0();
                            if (qc5Var.S) {
                                qc5Var.l(f63Var);
                            } else {
                                qc5Var.r0();
                            }
                            nr nrVar1111111 = l43.f;
                            bjf.j(nrVar1111111, qc5Var, z1aVarA15);
                            nr nrVar1111112 = l43.e;
                            bjf.j(nrVar1111112, qc5Var, gx8VarM11113);
                            Integer numValueOf15 = Integer.valueOf(iHashCode11113);
                            nrVar = l43.g;
                            bjf.j(nrVar, qc5Var, numValueOf15);
                            e43 e43Var15 = l43.h;
                            bjf.i(qc5Var, e43Var15);
                            nrVar2 = l43.d;
                            bjf.j(nrVar2, qc5Var, modifierF11113);
                            if (cm2Var != null) {
                                nrVar3 = nrVar;
                                qc5 qc5Var1110 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var1110.e0(-53362227);
                                qc5Var1110.q(false);
                                r0 = qc5Var1110;
                            } else {
                                nrVar3 = nrVar;
                                qc5 qc5Var1111 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var1111.e0(-53362227);
                                qc5Var1111.q(false);
                                r0 = qc5Var1111;
                            }
                            Modifier modifierB15 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                            fs0 fs0Var15 = mm5.a;
                            js7 js7VarC119 = my0.c(fs0Var15, z9);
                            int iHashCode11114 = Long.hashCode(r0.T);
                            gx8 gx8VarM11114 = r0.m();
                            Modifier modifierF11114 = gjf.f(r0, modifierB15);
                            r0.i0();
                            if (r0.S) {
                                f63Var2 = f63Var;
                                r0.l(f63Var2);
                            } else {
                                f63Var2 = r24;
                                r0.r0();
                            }
                            bjf.j(nrVar1111111, r0, js7VarC119);
                            bjf.j(nrVar1111112, r0, gx8VarM11114);
                            nr nrVar1111113 = nrVar3;
                            ih1.o(iHashCode11114, r0, nrVar1111113, r0, e43Var15);
                            nr nrVar1111114 = nrVar4;
                            bjf.j(nrVar1111114, r0, modifierF11114);
                            js7 js7VarC1110 = my0.c(fs0Var15, false);
                            int iHashCode11115 = Long.hashCode(r0.T);
                            gx8 gx8VarM11115 = r0.m();
                            Modifier modifierF11115 = gjf.f(r0, modifier2);
                            r0.i0();
                            boolean z11114 = z4;
                            if (r0.S) {
                                r0.l(f63Var2);
                            } else {
                                r0.r0();
                            }
                            bjf.j(nrVar1111111, r0, js7VarC1110);
                            bjf.j(nrVar1111112, r0, gx8VarM11115);
                            ih1.o(iHashCode11115, r0, nrVar1111113, r0, e43Var15);
                            bjf.j(nrVar1111114, r0, modifierF11115);
                            i9 = i8 & 14;
                            if (i9 != 4) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if ((i4 & 14) != 4) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            z12 = z11 | z10;
                            objS = r0.S();
                            Object obj15 = s43.a;
                            if (z12) {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            } else {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            }
                            ma5 ma5Var17 = (ma5) objS;
                            if (i9 != 4) {
                                z13 = true;
                            } else {
                                z13 = true;
                            }
                            objS2 = r0.S();
                            if (z13) {
                                ?? r11111 = r0;
                                q1 q1Var118 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r11111.o0(q1Var118);
                                objS2 = q1Var118;
                                r13 = r11111;
                            } else {
                                ?? r11112 = r0;
                                q1 q1Var119 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r11112.o0(q1Var119);
                                objS2 = q1Var119;
                                r13 = r11112;
                            }
                            r6 = r13;
                            mx1.c(ma5Var17, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z11114), r13), r6, ((i4 >> 18) & 112) | 3072);
                            r6.q(true);
                            r6.q(true);
                            if (cm2Var2 == null) {
                                r6.e0(-52672787);
                                r6.q(false);
                            } else {
                                r6.e0(-52672787);
                                r6.q(false);
                            }
                            r6.q(true);
                            z3 = z11114;
                            r5 = r6;
                        } else {
                            z8 = true;
                        }
                        if (z6) {
                            dMin = al2.a(d);
                            cm2Var = am2Var;
                        } else if (k()) {
                            s42 s42Var16 = al2.a;
                            cm2Var = am2Var;
                            double d19 = d - 100.0d;
                            if (d > 600.0d) {
                                d3 = 456.0d;
                            } else {
                                d3 = 428.0d;
                            }
                            dMin = Math.min(d19, d3);
                        } else {
                            cm2Var = am2Var;
                            double dA16 = al2.a(d);
                            if (cm2Var == null) {
                                d2 = 0.0d;
                            } else {
                                d2 = 40.0d;
                            }
                            dMin = dA16 - d2;
                        }
                        Modifier modifierD16 = m8b.d(r08Var, 1.0f);
                        if (z7) {
                            w30Var = kjd.b;
                        } else {
                            w30Var = kjd.a;
                        }
                        z1a z1aVarA16 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                        int iHashCode11116 = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM11116 = qc5Var.m();
                        Modifier modifierF11116 = gjf.f(qc5Var, modifierD16);
                        m43.r.getClass();
                        boolean z11115 = z14;
                        f63Var = l43.b;
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(f63Var);
                        } else {
                            qc5Var.r0();
                        }
                        nr nrVar1111115 = l43.f;
                        bjf.j(nrVar1111115, qc5Var, z1aVarA16);
                        nr nrVar1111116 = l43.e;
                        bjf.j(nrVar1111116, qc5Var, gx8VarM11116);
                        Integer numValueOf16 = Integer.valueOf(iHashCode11116);
                        nrVar = l43.g;
                        bjf.j(nrVar, qc5Var, numValueOf16);
                        e43 e43Var16 = l43.h;
                        bjf.i(qc5Var, e43Var16);
                        nrVar2 = l43.d;
                        bjf.j(nrVar2, qc5Var, modifierF11116);
                        if (cm2Var != null) {
                            nrVar3 = nrVar;
                            qc5 qc5Var1112 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var1112.e0(-53362227);
                            qc5Var1112.q(false);
                            r0 = qc5Var1112;
                        } else {
                            nrVar3 = nrVar;
                            qc5 qc5Var1113 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var1113.e0(-53362227);
                            qc5Var1113.q(false);
                            r0 = qc5Var1113;
                        }
                        Modifier modifierB16 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                        fs0 fs0Var16 = mm5.a;
                        js7 js7VarC1111 = my0.c(fs0Var16, z9);
                        int iHashCode11117 = Long.hashCode(r0.T);
                        gx8 gx8VarM11117 = r0.m();
                        Modifier modifierF11117 = gjf.f(r0, modifierB16);
                        r0.i0();
                        if (r0.S) {
                            f63Var2 = f63Var;
                            r0.l(f63Var2);
                        } else {
                            f63Var2 = r24;
                            r0.r0();
                        }
                        bjf.j(nrVar1111115, r0, js7VarC1111);
                        bjf.j(nrVar1111116, r0, gx8VarM11117);
                        nr nrVar1111117 = nrVar3;
                        ih1.o(iHashCode11117, r0, nrVar1111117, r0, e43Var16);
                        nr nrVar1111118 = nrVar4;
                        bjf.j(nrVar1111118, r0, modifierF11117);
                        js7 js7VarC1112 = my0.c(fs0Var16, false);
                        int iHashCode11118 = Long.hashCode(r0.T);
                        gx8 gx8VarM11118 = r0.m();
                        Modifier modifierF11118 = gjf.f(r0, modifier2);
                        r0.i0();
                        boolean z11116 = z4;
                        if (r0.S) {
                            r0.l(f63Var2);
                        } else {
                            r0.r0();
                        }
                        bjf.j(nrVar1111115, r0, js7VarC1112);
                        bjf.j(nrVar1111116, r0, gx8VarM11118);
                        ih1.o(iHashCode11118, r0, nrVar1111117, r0, e43Var16);
                        bjf.j(nrVar1111118, r0, modifierF11118);
                        i9 = i8 & 14;
                        if (i9 != 4) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if ((i4 & 14) != 4) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        z12 = z11 | z10;
                        objS = r0.S();
                        Object obj16 = s43.a;
                        if (z12) {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        } else {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        }
                        ma5 ma5Var18 = (ma5) objS;
                        if (i9 != 4) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        objS2 = r0.S();
                        if (z13) {
                            ?? r11113 = r0;
                            q1 q1Var1110 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r11113.o0(q1Var1110);
                            objS2 = q1Var1110;
                            r13 = r11113;
                        } else {
                            ?? r11114 = r0;
                            q1 q1Var1111 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r11114.o0(q1Var1111);
                            objS2 = q1Var1111;
                            r13 = r11114;
                        }
                        r6 = r13;
                        mx1.c(ma5Var18, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z11116), r13), r6, ((i4 >> 18) & 112) | 3072);
                        r6.q(true);
                        r6.q(true);
                        if (cm2Var2 == null) {
                            r6.e0(-52672787);
                            r6.q(false);
                        } else {
                            r6.e0(-52672787);
                            r6.q(false);
                        }
                        r6.q(true);
                        z3 = z11116;
                        r5 = r6;
                    } else {
                        z6 = z5;
                    }
                    z7 = false;
                    m92Var = this.a.a.g().c;
                    bm2 bm2Var5 = null;
                    if (m92Var != null) {
                        modifier2 = modifier3;
                        if (!m92Var.b()) {
                        }
                        if (tm2Var.h) {
                            if (am2Var != null) {
                                pi2Var = this.e;
                                if (((nr1) pi2Var.invoke()).a) {
                                    z8 = true;
                                    if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                        zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                                    }
                                } else {
                                    z8 = true;
                                }
                                zD = false;
                            } else {
                                z8 = true;
                                zD = false;
                            }
                            if (zD) {
                            }
                            if (z6) {
                                dMin = al2.a(d);
                                cm2Var = am2Var;
                            } else if (k()) {
                                s42 s42Var17 = al2.a;
                                cm2Var = am2Var;
                                double d110 = d - 100.0d;
                                if (d > 600.0d) {
                                    d3 = 456.0d;
                                } else {
                                    d3 = 428.0d;
                                }
                                dMin = Math.min(d110, d3);
                            } else {
                                cm2Var = am2Var;
                                double dA17 = al2.a(d);
                                if (cm2Var == null) {
                                    d2 = 0.0d;
                                } else {
                                    d2 = 40.0d;
                                }
                                dMin = dA17 - d2;
                            }
                            Modifier modifierD17 = m8b.d(r08Var, 1.0f);
                            if (z7) {
                                w30Var = kjd.b;
                            } else {
                                w30Var = kjd.a;
                            }
                            z1a z1aVarA17 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                            int iHashCode11119 = Long.hashCode(qc5Var.T);
                            gx8 gx8VarM11119 = qc5Var.m();
                            Modifier modifierF11119 = gjf.f(qc5Var, modifierD17);
                            m43.r.getClass();
                            boolean z11117 = z14;
                            f63Var = l43.b;
                            qc5Var.i0();
                            if (qc5Var.S) {
                                qc5Var.l(f63Var);
                            } else {
                                qc5Var.r0();
                            }
                            nr nrVar1111119 = l43.f;
                            bjf.j(nrVar1111119, qc5Var, z1aVarA17);
                            nr nrVar11111110 = l43.e;
                            bjf.j(nrVar11111110, qc5Var, gx8VarM11119);
                            Integer numValueOf17 = Integer.valueOf(iHashCode11119);
                            nrVar = l43.g;
                            bjf.j(nrVar, qc5Var, numValueOf17);
                            e43 e43Var17 = l43.h;
                            bjf.i(qc5Var, e43Var17);
                            nrVar2 = l43.d;
                            bjf.j(nrVar2, qc5Var, modifierF11119);
                            if (cm2Var != null) {
                                nrVar3 = nrVar;
                                qc5 qc5Var1114 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var1114.e0(-53362227);
                                qc5Var1114.q(false);
                                r0 = qc5Var1114;
                            } else {
                                nrVar3 = nrVar;
                                qc5 qc5Var1115 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var1115.e0(-53362227);
                                qc5Var1115.q(false);
                                r0 = qc5Var1115;
                            }
                            Modifier modifierB17 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                            fs0 fs0Var17 = mm5.a;
                            js7 js7VarC1113 = my0.c(fs0Var17, z9);
                            int iHashCode111110 = Long.hashCode(r0.T);
                            gx8 gx8VarM111110 = r0.m();
                            Modifier modifierF111110 = gjf.f(r0, modifierB17);
                            r0.i0();
                            if (r0.S) {
                                f63Var2 = f63Var;
                                r0.l(f63Var2);
                            } else {
                                f63Var2 = r24;
                                r0.r0();
                            }
                            bjf.j(nrVar1111119, r0, js7VarC1113);
                            bjf.j(nrVar11111110, r0, gx8VarM111110);
                            nr nrVar11111111 = nrVar3;
                            ih1.o(iHashCode111110, r0, nrVar11111111, r0, e43Var17);
                            nr nrVar11111112 = nrVar4;
                            bjf.j(nrVar11111112, r0, modifierF111110);
                            js7 js7VarC1114 = my0.c(fs0Var17, false);
                            int iHashCode111111 = Long.hashCode(r0.T);
                            gx8 gx8VarM111111 = r0.m();
                            Modifier modifierF111111 = gjf.f(r0, modifier2);
                            r0.i0();
                            boolean z11118 = z4;
                            if (r0.S) {
                                r0.l(f63Var2);
                            } else {
                                r0.r0();
                            }
                            bjf.j(nrVar1111119, r0, js7VarC1114);
                            bjf.j(nrVar11111110, r0, gx8VarM111111);
                            ih1.o(iHashCode111111, r0, nrVar11111111, r0, e43Var17);
                            bjf.j(nrVar11111112, r0, modifierF111111);
                            i9 = i8 & 14;
                            if (i9 != 4) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if ((i4 & 14) != 4) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            z12 = z11 | z10;
                            objS = r0.S();
                            Object obj17 = s43.a;
                            if (z12) {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            } else {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            }
                            ma5 ma5Var19 = (ma5) objS;
                            if (i9 != 4) {
                                z13 = true;
                            } else {
                                z13 = true;
                            }
                            objS2 = r0.S();
                            if (z13) {
                                ?? r11115 = r0;
                                q1 q1Var1112 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r11115.o0(q1Var1112);
                                objS2 = q1Var1112;
                                r13 = r11115;
                            } else {
                                ?? r11116 = r0;
                                q1 q1Var1113 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r11116.o0(q1Var1113);
                                objS2 = q1Var1113;
                                r13 = r11116;
                            }
                            r6 = r13;
                            mx1.c(ma5Var19, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z11118), r13), r6, ((i4 >> 18) & 112) | 3072);
                            r6.q(true);
                            r6.q(true);
                            if (cm2Var2 == null) {
                                r6.e0(-52672787);
                                r6.q(false);
                            } else {
                                r6.e0(-52672787);
                                r6.q(false);
                            }
                            r6.q(true);
                            z3 = z11118;
                            r5 = r6;
                        } else {
                            z8 = true;
                        }
                        if (z6) {
                            dMin = al2.a(d);
                            cm2Var = am2Var;
                        } else if (k()) {
                            s42 s42Var18 = al2.a;
                            cm2Var = am2Var;
                            double d111 = d - 100.0d;
                            if (d > 600.0d) {
                                d3 = 456.0d;
                            } else {
                                d3 = 428.0d;
                            }
                            dMin = Math.min(d111, d3);
                        } else {
                            cm2Var = am2Var;
                            double dA18 = al2.a(d);
                            if (cm2Var == null) {
                                d2 = 0.0d;
                            } else {
                                d2 = 40.0d;
                            }
                            dMin = dA18 - d2;
                        }
                        Modifier modifierD18 = m8b.d(r08Var, 1.0f);
                        if (z7) {
                            w30Var = kjd.b;
                        } else {
                            w30Var = kjd.a;
                        }
                        z1a z1aVarA18 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                        int iHashCode111112 = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM111112 = qc5Var.m();
                        Modifier modifierF111112 = gjf.f(qc5Var, modifierD18);
                        m43.r.getClass();
                        boolean z11119 = z14;
                        f63Var = l43.b;
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(f63Var);
                        } else {
                            qc5Var.r0();
                        }
                        nr nrVar11111113 = l43.f;
                        bjf.j(nrVar11111113, qc5Var, z1aVarA18);
                        nr nrVar11111114 = l43.e;
                        bjf.j(nrVar11111114, qc5Var, gx8VarM111112);
                        Integer numValueOf18 = Integer.valueOf(iHashCode111112);
                        nrVar = l43.g;
                        bjf.j(nrVar, qc5Var, numValueOf18);
                        e43 e43Var18 = l43.h;
                        bjf.i(qc5Var, e43Var18);
                        nrVar2 = l43.d;
                        bjf.j(nrVar2, qc5Var, modifierF111112);
                        if (cm2Var != null) {
                            nrVar3 = nrVar;
                            qc5 qc5Var1116 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var1116.e0(-53362227);
                            qc5Var1116.q(false);
                            r0 = qc5Var1116;
                        } else {
                            nrVar3 = nrVar;
                            qc5 qc5Var1117 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var1117.e0(-53362227);
                            qc5Var1117.q(false);
                            r0 = qc5Var1117;
                        }
                        Modifier modifierB18 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                        fs0 fs0Var18 = mm5.a;
                        js7 js7VarC1115 = my0.c(fs0Var18, z9);
                        int iHashCode111113 = Long.hashCode(r0.T);
                        gx8 gx8VarM111113 = r0.m();
                        Modifier modifierF111113 = gjf.f(r0, modifierB18);
                        r0.i0();
                        if (r0.S) {
                            f63Var2 = f63Var;
                            r0.l(f63Var2);
                        } else {
                            f63Var2 = r24;
                            r0.r0();
                        }
                        bjf.j(nrVar11111113, r0, js7VarC1115);
                        bjf.j(nrVar11111114, r0, gx8VarM111113);
                        nr nrVar11111115 = nrVar3;
                        ih1.o(iHashCode111113, r0, nrVar11111115, r0, e43Var18);
                        nr nrVar11111116 = nrVar4;
                        bjf.j(nrVar11111116, r0, modifierF111113);
                        js7 js7VarC1116 = my0.c(fs0Var18, false);
                        int iHashCode111114 = Long.hashCode(r0.T);
                        gx8 gx8VarM111114 = r0.m();
                        Modifier modifierF111114 = gjf.f(r0, modifier2);
                        r0.i0();
                        boolean z111110 = z4;
                        if (r0.S) {
                            r0.l(f63Var2);
                        } else {
                            r0.r0();
                        }
                        bjf.j(nrVar11111113, r0, js7VarC1116);
                        bjf.j(nrVar11111114, r0, gx8VarM111114);
                        ih1.o(iHashCode111114, r0, nrVar11111115, r0, e43Var18);
                        bjf.j(nrVar11111116, r0, modifierF111114);
                        i9 = i8 & 14;
                        if (i9 != 4) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if ((i4 & 14) != 4) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        z12 = z11 | z10;
                        objS = r0.S();
                        Object obj18 = s43.a;
                        if (z12) {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        } else {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        }
                        ma5 ma5Var110 = (ma5) objS;
                        if (i9 != 4) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        objS2 = r0.S();
                        if (z13) {
                            ?? r11117 = r0;
                            q1 q1Var1114 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r11117.o0(q1Var1114);
                            objS2 = q1Var1114;
                            r13 = r11117;
                        } else {
                            ?? r11118 = r0;
                            q1 q1Var1115 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r11118.o0(q1Var1115);
                            objS2 = q1Var1115;
                            r13 = r11118;
                        }
                        r6 = r13;
                        mx1.c(ma5Var110, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z111110), r13), r6, ((i4 >> 18) & 112) | 3072);
                        r6.q(true);
                        r6.q(true);
                        if (cm2Var2 == null) {
                            r6.e0(-52672787);
                            r6.q(false);
                        } else {
                            r6.e0(-52672787);
                            r6.q(false);
                        }
                        r6.q(true);
                        z3 = z111110;
                        r5 = r6;
                    } else {
                        modifier2 = modifier3;
                    }
                    am2Var = bm2Var5;
                    if (tm2Var.h) {
                        if (am2Var != null) {
                            pi2Var = this.e;
                            if (((nr1) pi2Var.invoke()).a) {
                                z8 = true;
                                if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                    zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                                }
                            } else {
                                z8 = true;
                            }
                            zD = false;
                        } else {
                            z8 = true;
                            zD = false;
                        }
                        if (zD) {
                        }
                        if (z6) {
                            dMin = al2.a(d);
                            cm2Var = am2Var;
                        } else if (k()) {
                            s42 s42Var19 = al2.a;
                            cm2Var = am2Var;
                            double d112 = d - 100.0d;
                            if (d > 600.0d) {
                                d3 = 456.0d;
                            } else {
                                d3 = 428.0d;
                            }
                            dMin = Math.min(d112, d3);
                        } else {
                            cm2Var = am2Var;
                            double dA19 = al2.a(d);
                            if (cm2Var == null) {
                                d2 = 0.0d;
                            } else {
                                d2 = 40.0d;
                            }
                            dMin = dA19 - d2;
                        }
                        Modifier modifierD19 = m8b.d(r08Var, 1.0f);
                        if (z7) {
                            w30Var = kjd.b;
                        } else {
                            w30Var = kjd.a;
                        }
                        z1a z1aVarA19 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                        int iHashCode111115 = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM111115 = qc5Var.m();
                        Modifier modifierF111115 = gjf.f(qc5Var, modifierD19);
                        m43.r.getClass();
                        boolean z111111 = z14;
                        f63Var = l43.b;
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(f63Var);
                        } else {
                            qc5Var.r0();
                        }
                        nr nrVar11111117 = l43.f;
                        bjf.j(nrVar11111117, qc5Var, z1aVarA19);
                        nr nrVar11111118 = l43.e;
                        bjf.j(nrVar11111118, qc5Var, gx8VarM111115);
                        Integer numValueOf19 = Integer.valueOf(iHashCode111115);
                        nrVar = l43.g;
                        bjf.j(nrVar, qc5Var, numValueOf19);
                        e43 e43Var19 = l43.h;
                        bjf.i(qc5Var, e43Var19);
                        nrVar2 = l43.d;
                        bjf.j(nrVar2, qc5Var, modifierF111115);
                        if (cm2Var != null) {
                            nrVar3 = nrVar;
                            qc5 qc5Var1118 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var1118.e0(-53362227);
                            qc5Var1118.q(false);
                            r0 = qc5Var1118;
                        } else {
                            nrVar3 = nrVar;
                            qc5 qc5Var1119 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var1119.e0(-53362227);
                            qc5Var1119.q(false);
                            r0 = qc5Var1119;
                        }
                        Modifier modifierB19 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                        fs0 fs0Var19 = mm5.a;
                        js7 js7VarC1117 = my0.c(fs0Var19, z9);
                        int iHashCode111116 = Long.hashCode(r0.T);
                        gx8 gx8VarM111116 = r0.m();
                        Modifier modifierF111116 = gjf.f(r0, modifierB19);
                        r0.i0();
                        if (r0.S) {
                            f63Var2 = f63Var;
                            r0.l(f63Var2);
                        } else {
                            f63Var2 = r24;
                            r0.r0();
                        }
                        bjf.j(nrVar11111117, r0, js7VarC1117);
                        bjf.j(nrVar11111118, r0, gx8VarM111116);
                        nr nrVar11111119 = nrVar3;
                        ih1.o(iHashCode111116, r0, nrVar11111119, r0, e43Var19);
                        nr nrVar111111110 = nrVar4;
                        bjf.j(nrVar111111110, r0, modifierF111116);
                        js7 js7VarC1118 = my0.c(fs0Var19, false);
                        int iHashCode111117 = Long.hashCode(r0.T);
                        gx8 gx8VarM111117 = r0.m();
                        Modifier modifierF111117 = gjf.f(r0, modifier2);
                        r0.i0();
                        boolean z111112 = z4;
                        if (r0.S) {
                            r0.l(f63Var2);
                        } else {
                            r0.r0();
                        }
                        bjf.j(nrVar11111117, r0, js7VarC1118);
                        bjf.j(nrVar11111118, r0, gx8VarM111117);
                        ih1.o(iHashCode111117, r0, nrVar11111119, r0, e43Var19);
                        bjf.j(nrVar111111110, r0, modifierF111117);
                        i9 = i8 & 14;
                        if (i9 != 4) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if ((i4 & 14) != 4) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        z12 = z11 | z10;
                        objS = r0.S();
                        Object obj19 = s43.a;
                        if (z12) {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        } else {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        }
                        ma5 ma5Var111 = (ma5) objS;
                        if (i9 != 4) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        objS2 = r0.S();
                        if (z13) {
                            ?? r11119 = r0;
                            q1 q1Var1116 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r11119.o0(q1Var1116);
                            objS2 = q1Var1116;
                            r13 = r11119;
                        } else {
                            ?? r111110 = r0;
                            q1 q1Var1117 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r111110.o0(q1Var1117);
                            objS2 = q1Var1117;
                            r13 = r111110;
                        }
                        r6 = r13;
                        mx1.c(ma5Var111, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z111112), r13), r6, ((i4 >> 18) & 112) | 3072);
                        r6.q(true);
                        r6.q(true);
                        if (cm2Var2 == null) {
                            r6.e0(-52672787);
                            r6.q(false);
                        } else {
                            r6.e0(-52672787);
                            r6.q(false);
                        }
                        r6.q(true);
                        z3 = z111112;
                        r5 = r6;
                    } else {
                        z8 = true;
                    }
                    if (z6) {
                        dMin = al2.a(d);
                        cm2Var = am2Var;
                    } else if (k()) {
                        s42 s42Var110 = al2.a;
                        cm2Var = am2Var;
                        double d113 = d - 100.0d;
                        if (d > 600.0d) {
                            d3 = 456.0d;
                        } else {
                            d3 = 428.0d;
                        }
                        dMin = Math.min(d113, d3);
                    } else {
                        cm2Var = am2Var;
                        double dA110 = al2.a(d);
                        if (cm2Var == null) {
                            d2 = 0.0d;
                        } else {
                            d2 = 40.0d;
                        }
                        dMin = dA110 - d2;
                    }
                    Modifier modifierD110 = m8b.d(r08Var, 1.0f);
                    if (z7) {
                        w30Var = kjd.b;
                    } else {
                        w30Var = kjd.a;
                    }
                    z1a z1aVarA110 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                    int iHashCode111118 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM111118 = qc5Var.m();
                    Modifier modifierF111118 = gjf.f(qc5Var, modifierD110);
                    m43.r.getClass();
                    boolean z111113 = z14;
                    f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    nr nrVar111111111 = l43.f;
                    bjf.j(nrVar111111111, qc5Var, z1aVarA110);
                    nr nrVar111111112 = l43.e;
                    bjf.j(nrVar111111112, qc5Var, gx8VarM111118);
                    Integer numValueOf110 = Integer.valueOf(iHashCode111118);
                    nrVar = l43.g;
                    bjf.j(nrVar, qc5Var, numValueOf110);
                    e43 e43Var110 = l43.h;
                    bjf.i(qc5Var, e43Var110);
                    nrVar2 = l43.d;
                    bjf.j(nrVar2, qc5Var, modifierF111118);
                    if (cm2Var != null) {
                        nrVar3 = nrVar;
                        qc5 qc5Var11110 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var11110.e0(-53362227);
                        qc5Var11110.q(false);
                        r0 = qc5Var11110;
                    } else {
                        nrVar3 = nrVar;
                        qc5 qc5Var11111 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var11111.e0(-53362227);
                        qc5Var11111.q(false);
                        r0 = qc5Var11111;
                    }
                    Modifier modifierB110 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                    fs0 fs0Var110 = mm5.a;
                    js7 js7VarC1119 = my0.c(fs0Var110, z9);
                    int iHashCode111119 = Long.hashCode(r0.T);
                    gx8 gx8VarM111119 = r0.m();
                    Modifier modifierF111119 = gjf.f(r0, modifierB110);
                    r0.i0();
                    if (r0.S) {
                        f63Var2 = f63Var;
                        r0.l(f63Var2);
                    } else {
                        f63Var2 = r24;
                        r0.r0();
                    }
                    bjf.j(nrVar111111111, r0, js7VarC1119);
                    bjf.j(nrVar111111112, r0, gx8VarM111119);
                    nr nrVar111111113 = nrVar3;
                    ih1.o(iHashCode111119, r0, nrVar111111113, r0, e43Var110);
                    nr nrVar111111114 = nrVar4;
                    bjf.j(nrVar111111114, r0, modifierF111119);
                    js7 js7VarC11110 = my0.c(fs0Var110, false);
                    int iHashCode1111110 = Long.hashCode(r0.T);
                    gx8 gx8VarM1111110 = r0.m();
                    Modifier modifierF1111110 = gjf.f(r0, modifier2);
                    r0.i0();
                    boolean z111114 = z4;
                    if (r0.S) {
                        r0.l(f63Var2);
                    } else {
                        r0.r0();
                    }
                    bjf.j(nrVar111111111, r0, js7VarC11110);
                    bjf.j(nrVar111111112, r0, gx8VarM1111110);
                    ih1.o(iHashCode1111110, r0, nrVar111111113, r0, e43Var110);
                    bjf.j(nrVar111111114, r0, modifierF1111110);
                    i9 = i8 & 14;
                    if (i9 != 4) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if ((i4 & 14) != 4) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    z12 = z11 | z10;
                    objS = r0.S();
                    Object obj110 = s43.a;
                    if (z12) {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    } else {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    }
                    ma5 ma5Var112 = (ma5) objS;
                    if (i9 != 4) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    objS2 = r0.S();
                    if (z13) {
                        ?? r111111 = r0;
                        q1 q1Var1118 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r111111.o0(q1Var1118);
                        objS2 = q1Var1118;
                        r13 = r111111;
                    } else {
                        ?? r111112 = r0;
                        q1 q1Var1119 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r111112.o0(q1Var1119);
                        objS2 = q1Var1119;
                        r13 = r111112;
                    }
                    r6 = r13;
                    mx1.c(ma5Var112, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z111114), r13), r6, ((i4 >> 18) & 112) | 3072);
                    r6.q(true);
                    r6.q(true);
                    if (cm2Var2 == null) {
                        r6.e0(-52672787);
                        r6.q(false);
                    } else {
                        r6.e0(-52672787);
                        r6.q(false);
                    }
                    r6.q(true);
                    z3 = z111114;
                    r5 = r6;
                } else {
                    z6 = z5;
                }
                z7 = true;
                m92Var = this.a.a.g().c;
                bm2 bm2Var6 = null;
                if (m92Var != null) {
                    modifier2 = modifier3;
                    if (!m92Var.b()) {
                    }
                    if (tm2Var.h) {
                        if (am2Var != null) {
                            pi2Var = this.e;
                            if (((nr1) pi2Var.invoke()).a) {
                                z8 = true;
                                if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                    zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                                }
                            } else {
                                z8 = true;
                            }
                            zD = false;
                        } else {
                            z8 = true;
                            zD = false;
                        }
                        if (zD) {
                        }
                        if (z6) {
                            dMin = al2.a(d);
                            cm2Var = am2Var;
                        } else if (k()) {
                            s42 s42Var111 = al2.a;
                            cm2Var = am2Var;
                            double d114 = d - 100.0d;
                            if (d > 600.0d) {
                                d3 = 456.0d;
                            } else {
                                d3 = 428.0d;
                            }
                            dMin = Math.min(d114, d3);
                        } else {
                            cm2Var = am2Var;
                            double dA111 = al2.a(d);
                            if (cm2Var == null) {
                                d2 = 0.0d;
                            } else {
                                d2 = 40.0d;
                            }
                            dMin = dA111 - d2;
                        }
                        Modifier modifierD111 = m8b.d(r08Var, 1.0f);
                        if (z7) {
                            w30Var = kjd.b;
                        } else {
                            w30Var = kjd.a;
                        }
                        z1a z1aVarA111 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                        int iHashCode1111111 = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM1111111 = qc5Var.m();
                        Modifier modifierF1111111 = gjf.f(qc5Var, modifierD111);
                        m43.r.getClass();
                        boolean z111115 = z14;
                        f63Var = l43.b;
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(f63Var);
                        } else {
                            qc5Var.r0();
                        }
                        nr nrVar111111115 = l43.f;
                        bjf.j(nrVar111111115, qc5Var, z1aVarA111);
                        nr nrVar111111116 = l43.e;
                        bjf.j(nrVar111111116, qc5Var, gx8VarM1111111);
                        Integer numValueOf111 = Integer.valueOf(iHashCode1111111);
                        nrVar = l43.g;
                        bjf.j(nrVar, qc5Var, numValueOf111);
                        e43 e43Var111 = l43.h;
                        bjf.i(qc5Var, e43Var111);
                        nrVar2 = l43.d;
                        bjf.j(nrVar2, qc5Var, modifierF1111111);
                        if (cm2Var != null) {
                            nrVar3 = nrVar;
                            qc5 qc5Var11112 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var11112.e0(-53362227);
                            qc5Var11112.q(false);
                            r0 = qc5Var11112;
                        } else {
                            nrVar3 = nrVar;
                            qc5 qc5Var11113 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var11113.e0(-53362227);
                            qc5Var11113.q(false);
                            r0 = qc5Var11113;
                        }
                        Modifier modifierB111 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                        fs0 fs0Var111 = mm5.a;
                        js7 js7VarC11111 = my0.c(fs0Var111, z9);
                        int iHashCode1111112 = Long.hashCode(r0.T);
                        gx8 gx8VarM1111112 = r0.m();
                        Modifier modifierF1111112 = gjf.f(r0, modifierB111);
                        r0.i0();
                        if (r0.S) {
                            f63Var2 = f63Var;
                            r0.l(f63Var2);
                        } else {
                            f63Var2 = r24;
                            r0.r0();
                        }
                        bjf.j(nrVar111111115, r0, js7VarC11111);
                        bjf.j(nrVar111111116, r0, gx8VarM1111112);
                        nr nrVar111111117 = nrVar3;
                        ih1.o(iHashCode1111112, r0, nrVar111111117, r0, e43Var111);
                        nr nrVar111111118 = nrVar4;
                        bjf.j(nrVar111111118, r0, modifierF1111112);
                        js7 js7VarC11112 = my0.c(fs0Var111, false);
                        int iHashCode1111113 = Long.hashCode(r0.T);
                        gx8 gx8VarM1111113 = r0.m();
                        Modifier modifierF1111113 = gjf.f(r0, modifier2);
                        r0.i0();
                        boolean z111116 = z4;
                        if (r0.S) {
                            r0.l(f63Var2);
                        } else {
                            r0.r0();
                        }
                        bjf.j(nrVar111111115, r0, js7VarC11112);
                        bjf.j(nrVar111111116, r0, gx8VarM1111113);
                        ih1.o(iHashCode1111113, r0, nrVar111111117, r0, e43Var111);
                        bjf.j(nrVar111111118, r0, modifierF1111113);
                        i9 = i8 & 14;
                        if (i9 != 4) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if ((i4 & 14) != 4) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        z12 = z11 | z10;
                        objS = r0.S();
                        Object obj111 = s43.a;
                        if (z12) {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        } else {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        }
                        ma5 ma5Var113 = (ma5) objS;
                        if (i9 != 4) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        objS2 = r0.S();
                        if (z13) {
                            ?? r111113 = r0;
                            q1 q1Var11110 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r111113.o0(q1Var11110);
                            objS2 = q1Var11110;
                            r13 = r111113;
                        } else {
                            ?? r111114 = r0;
                            q1 q1Var11111 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r111114.o0(q1Var11111);
                            objS2 = q1Var11111;
                            r13 = r111114;
                        }
                        r6 = r13;
                        mx1.c(ma5Var113, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z111116), r13), r6, ((i4 >> 18) & 112) | 3072);
                        r6.q(true);
                        r6.q(true);
                        if (cm2Var2 == null) {
                            r6.e0(-52672787);
                            r6.q(false);
                        } else {
                            r6.e0(-52672787);
                            r6.q(false);
                        }
                        r6.q(true);
                        z3 = z111116;
                        r5 = r6;
                    } else {
                        z8 = true;
                    }
                    if (z6) {
                        dMin = al2.a(d);
                        cm2Var = am2Var;
                    } else if (k()) {
                        s42 s42Var112 = al2.a;
                        cm2Var = am2Var;
                        double d115 = d - 100.0d;
                        if (d > 600.0d) {
                            d3 = 456.0d;
                        } else {
                            d3 = 428.0d;
                        }
                        dMin = Math.min(d115, d3);
                    } else {
                        cm2Var = am2Var;
                        double dA112 = al2.a(d);
                        if (cm2Var == null) {
                            d2 = 0.0d;
                        } else {
                            d2 = 40.0d;
                        }
                        dMin = dA112 - d2;
                    }
                    Modifier modifierD112 = m8b.d(r08Var, 1.0f);
                    if (z7) {
                        w30Var = kjd.b;
                    } else {
                        w30Var = kjd.a;
                    }
                    z1a z1aVarA112 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                    int iHashCode1111114 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM1111114 = qc5Var.m();
                    Modifier modifierF1111114 = gjf.f(qc5Var, modifierD112);
                    m43.r.getClass();
                    boolean z111117 = z14;
                    f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    nr nrVar111111119 = l43.f;
                    bjf.j(nrVar111111119, qc5Var, z1aVarA112);
                    nr nrVar1111111110 = l43.e;
                    bjf.j(nrVar1111111110, qc5Var, gx8VarM1111114);
                    Integer numValueOf112 = Integer.valueOf(iHashCode1111114);
                    nrVar = l43.g;
                    bjf.j(nrVar, qc5Var, numValueOf112);
                    e43 e43Var112 = l43.h;
                    bjf.i(qc5Var, e43Var112);
                    nrVar2 = l43.d;
                    bjf.j(nrVar2, qc5Var, modifierF1111114);
                    if (cm2Var != null) {
                        nrVar3 = nrVar;
                        qc5 qc5Var11114 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var11114.e0(-53362227);
                        qc5Var11114.q(false);
                        r0 = qc5Var11114;
                    } else {
                        nrVar3 = nrVar;
                        qc5 qc5Var11115 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var11115.e0(-53362227);
                        qc5Var11115.q(false);
                        r0 = qc5Var11115;
                    }
                    Modifier modifierB112 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                    fs0 fs0Var112 = mm5.a;
                    js7 js7VarC11113 = my0.c(fs0Var112, z9);
                    int iHashCode1111115 = Long.hashCode(r0.T);
                    gx8 gx8VarM1111115 = r0.m();
                    Modifier modifierF1111115 = gjf.f(r0, modifierB112);
                    r0.i0();
                    if (r0.S) {
                        f63Var2 = f63Var;
                        r0.l(f63Var2);
                    } else {
                        f63Var2 = r24;
                        r0.r0();
                    }
                    bjf.j(nrVar111111119, r0, js7VarC11113);
                    bjf.j(nrVar1111111110, r0, gx8VarM1111115);
                    nr nrVar1111111111 = nrVar3;
                    ih1.o(iHashCode1111115, r0, nrVar1111111111, r0, e43Var112);
                    nr nrVar1111111112 = nrVar4;
                    bjf.j(nrVar1111111112, r0, modifierF1111115);
                    js7 js7VarC11114 = my0.c(fs0Var112, false);
                    int iHashCode1111116 = Long.hashCode(r0.T);
                    gx8 gx8VarM1111116 = r0.m();
                    Modifier modifierF1111116 = gjf.f(r0, modifier2);
                    r0.i0();
                    boolean z111118 = z4;
                    if (r0.S) {
                        r0.l(f63Var2);
                    } else {
                        r0.r0();
                    }
                    bjf.j(nrVar111111119, r0, js7VarC11114);
                    bjf.j(nrVar1111111110, r0, gx8VarM1111116);
                    ih1.o(iHashCode1111116, r0, nrVar1111111111, r0, e43Var112);
                    bjf.j(nrVar1111111112, r0, modifierF1111116);
                    i9 = i8 & 14;
                    if (i9 != 4) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if ((i4 & 14) != 4) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    z12 = z11 | z10;
                    objS = r0.S();
                    Object obj112 = s43.a;
                    if (z12) {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    } else {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    }
                    ma5 ma5Var114 = (ma5) objS;
                    if (i9 != 4) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    objS2 = r0.S();
                    if (z13) {
                        ?? r111115 = r0;
                        q1 q1Var11112 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r111115.o0(q1Var11112);
                        objS2 = q1Var11112;
                        r13 = r111115;
                    } else {
                        ?? r111116 = r0;
                        q1 q1Var11113 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r111116.o0(q1Var11113);
                        objS2 = q1Var11113;
                        r13 = r111116;
                    }
                    r6 = r13;
                    mx1.c(ma5Var114, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z111118), r13), r6, ((i4 >> 18) & 112) | 3072);
                    r6.q(true);
                    r6.q(true);
                    if (cm2Var2 == null) {
                        r6.e0(-52672787);
                        r6.q(false);
                    } else {
                        r6.e0(-52672787);
                        r6.q(false);
                    }
                    r6.q(true);
                    z3 = z111118;
                    r5 = r6;
                } else {
                    modifier2 = modifier3;
                }
                am2Var = bm2Var6;
                if (tm2Var.h) {
                    if (am2Var != null) {
                        pi2Var = this.e;
                        if (((nr1) pi2Var.invoke()).a) {
                            z8 = true;
                            if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                            }
                        } else {
                            z8 = true;
                        }
                        zD = false;
                    } else {
                        z8 = true;
                        zD = false;
                    }
                    if (zD) {
                    }
                    if (z6) {
                        dMin = al2.a(d);
                        cm2Var = am2Var;
                    } else if (k()) {
                        s42 s42Var113 = al2.a;
                        cm2Var = am2Var;
                        double d116 = d - 100.0d;
                        if (d > 600.0d) {
                            d3 = 456.0d;
                        } else {
                            d3 = 428.0d;
                        }
                        dMin = Math.min(d116, d3);
                    } else {
                        cm2Var = am2Var;
                        double dA113 = al2.a(d);
                        if (cm2Var == null) {
                            d2 = 0.0d;
                        } else {
                            d2 = 40.0d;
                        }
                        dMin = dA113 - d2;
                    }
                    Modifier modifierD113 = m8b.d(r08Var, 1.0f);
                    if (z7) {
                        w30Var = kjd.b;
                    } else {
                        w30Var = kjd.a;
                    }
                    z1a z1aVarA113 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                    int iHashCode1111117 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM1111117 = qc5Var.m();
                    Modifier modifierF1111117 = gjf.f(qc5Var, modifierD113);
                    m43.r.getClass();
                    boolean z111119 = z14;
                    f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    nr nrVar1111111113 = l43.f;
                    bjf.j(nrVar1111111113, qc5Var, z1aVarA113);
                    nr nrVar1111111114 = l43.e;
                    bjf.j(nrVar1111111114, qc5Var, gx8VarM1111117);
                    Integer numValueOf113 = Integer.valueOf(iHashCode1111117);
                    nrVar = l43.g;
                    bjf.j(nrVar, qc5Var, numValueOf113);
                    e43 e43Var113 = l43.h;
                    bjf.i(qc5Var, e43Var113);
                    nrVar2 = l43.d;
                    bjf.j(nrVar2, qc5Var, modifierF1111117);
                    if (cm2Var != null) {
                        nrVar3 = nrVar;
                        qc5 qc5Var11116 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var11116.e0(-53362227);
                        qc5Var11116.q(false);
                        r0 = qc5Var11116;
                    } else {
                        nrVar3 = nrVar;
                        qc5 qc5Var11117 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var11117.e0(-53362227);
                        qc5Var11117.q(false);
                        r0 = qc5Var11117;
                    }
                    Modifier modifierB113 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                    fs0 fs0Var113 = mm5.a;
                    js7 js7VarC11115 = my0.c(fs0Var113, z9);
                    int iHashCode1111118 = Long.hashCode(r0.T);
                    gx8 gx8VarM1111118 = r0.m();
                    Modifier modifierF1111118 = gjf.f(r0, modifierB113);
                    r0.i0();
                    if (r0.S) {
                        f63Var2 = f63Var;
                        r0.l(f63Var2);
                    } else {
                        f63Var2 = r24;
                        r0.r0();
                    }
                    bjf.j(nrVar1111111113, r0, js7VarC11115);
                    bjf.j(nrVar1111111114, r0, gx8VarM1111118);
                    nr nrVar1111111115 = nrVar3;
                    ih1.o(iHashCode1111118, r0, nrVar1111111115, r0, e43Var113);
                    nr nrVar1111111116 = nrVar4;
                    bjf.j(nrVar1111111116, r0, modifierF1111118);
                    js7 js7VarC11116 = my0.c(fs0Var113, false);
                    int iHashCode1111119 = Long.hashCode(r0.T);
                    gx8 gx8VarM1111119 = r0.m();
                    Modifier modifierF1111119 = gjf.f(r0, modifier2);
                    r0.i0();
                    boolean z1111110 = z4;
                    if (r0.S) {
                        r0.l(f63Var2);
                    } else {
                        r0.r0();
                    }
                    bjf.j(nrVar1111111113, r0, js7VarC11116);
                    bjf.j(nrVar1111111114, r0, gx8VarM1111119);
                    ih1.o(iHashCode1111119, r0, nrVar1111111115, r0, e43Var113);
                    bjf.j(nrVar1111111116, r0, modifierF1111119);
                    i9 = i8 & 14;
                    if (i9 != 4) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if ((i4 & 14) != 4) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    z12 = z11 | z10;
                    objS = r0.S();
                    Object obj113 = s43.a;
                    if (z12) {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    } else {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    }
                    ma5 ma5Var115 = (ma5) objS;
                    if (i9 != 4) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    objS2 = r0.S();
                    if (z13) {
                        ?? r111117 = r0;
                        q1 q1Var11114 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r111117.o0(q1Var11114);
                        objS2 = q1Var11114;
                        r13 = r111117;
                    } else {
                        ?? r111118 = r0;
                        q1 q1Var11115 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r111118.o0(q1Var11115);
                        objS2 = q1Var11115;
                        r13 = r111118;
                    }
                    r6 = r13;
                    mx1.c(ma5Var115, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z1111110), r13), r6, ((i4 >> 18) & 112) | 3072);
                    r6.q(true);
                    r6.q(true);
                    if (cm2Var2 == null) {
                        r6.e0(-52672787);
                        r6.q(false);
                    } else {
                        r6.e0(-52672787);
                        r6.q(false);
                    }
                    r6.q(true);
                    z3 = z1111110;
                    r5 = r6;
                } else {
                    z8 = true;
                }
                if (z6) {
                    dMin = al2.a(d);
                    cm2Var = am2Var;
                } else if (k()) {
                    s42 s42Var114 = al2.a;
                    cm2Var = am2Var;
                    double d117 = d - 100.0d;
                    if (d > 600.0d) {
                        d3 = 456.0d;
                    } else {
                        d3 = 428.0d;
                    }
                    dMin = Math.min(d117, d3);
                } else {
                    cm2Var = am2Var;
                    double dA114 = al2.a(d);
                    if (cm2Var == null) {
                        d2 = 0.0d;
                    } else {
                        d2 = 40.0d;
                    }
                    dMin = dA114 - d2;
                }
                Modifier modifierD114 = m8b.d(r08Var, 1.0f);
                if (z7) {
                    w30Var = kjd.b;
                } else {
                    w30Var = kjd.a;
                }
                z1a z1aVarA114 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                int iHashCode11111110 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM11111110 = qc5Var.m();
                Modifier modifierF11111110 = gjf.f(qc5Var, modifierD114);
                m43.r.getClass();
                boolean z1111111 = z14;
                f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                nr nrVar1111111117 = l43.f;
                bjf.j(nrVar1111111117, qc5Var, z1aVarA114);
                nr nrVar1111111118 = l43.e;
                bjf.j(nrVar1111111118, qc5Var, gx8VarM11111110);
                Integer numValueOf114 = Integer.valueOf(iHashCode11111110);
                nrVar = l43.g;
                bjf.j(nrVar, qc5Var, numValueOf114);
                e43 e43Var114 = l43.h;
                bjf.i(qc5Var, e43Var114);
                nrVar2 = l43.d;
                bjf.j(nrVar2, qc5Var, modifierF11111110);
                if (cm2Var != null) {
                    nrVar3 = nrVar;
                    qc5 qc5Var11118 = qc5Var;
                    nrVar4 = nrVar2;
                    r08Var2 = r08Var;
                    z9 = false;
                    r1 = this;
                    cm2Var2 = cm2Var;
                    qc5Var11118.e0(-53362227);
                    qc5Var11118.q(false);
                    r0 = qc5Var11118;
                } else {
                    nrVar3 = nrVar;
                    qc5 qc5Var11119 = qc5Var;
                    nrVar4 = nrVar2;
                    r08Var2 = r08Var;
                    z9 = false;
                    r1 = this;
                    cm2Var2 = cm2Var;
                    qc5Var11119.e0(-53362227);
                    qc5Var11119.q(false);
                    r0 = qc5Var11119;
                }
                Modifier modifierB114 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                fs0 fs0Var114 = mm5.a;
                js7 js7VarC11117 = my0.c(fs0Var114, z9);
                int iHashCode11111111 = Long.hashCode(r0.T);
                gx8 gx8VarM11111111 = r0.m();
                Modifier modifierF11111111 = gjf.f(r0, modifierB114);
                r0.i0();
                if (r0.S) {
                    f63Var2 = f63Var;
                    r0.l(f63Var2);
                } else {
                    f63Var2 = r24;
                    r0.r0();
                }
                bjf.j(nrVar1111111117, r0, js7VarC11117);
                bjf.j(nrVar1111111118, r0, gx8VarM11111111);
                nr nrVar1111111119 = nrVar3;
                ih1.o(iHashCode11111111, r0, nrVar1111111119, r0, e43Var114);
                nr nrVar11111111110 = nrVar4;
                bjf.j(nrVar11111111110, r0, modifierF11111111);
                js7 js7VarC11118 = my0.c(fs0Var114, false);
                int iHashCode11111112 = Long.hashCode(r0.T);
                gx8 gx8VarM11111112 = r0.m();
                Modifier modifierF11111112 = gjf.f(r0, modifier2);
                r0.i0();
                boolean z1111112 = z4;
                if (r0.S) {
                    r0.l(f63Var2);
                } else {
                    r0.r0();
                }
                bjf.j(nrVar1111111117, r0, js7VarC11118);
                bjf.j(nrVar1111111118, r0, gx8VarM11111112);
                ih1.o(iHashCode11111112, r0, nrVar1111111119, r0, e43Var114);
                bjf.j(nrVar11111111110, r0, modifierF11111112);
                i9 = i8 & 14;
                if (i9 != 4) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if ((i4 & 14) != 4) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                z12 = z11 | z10;
                objS = r0.S();
                Object obj114 = s43.a;
                if (z12) {
                    objS = new rl2(r1, tm2Var, 1);
                    r0.o0(objS);
                } else {
                    objS = new rl2(r1, tm2Var, 1);
                    r0.o0(objS);
                }
                ma5 ma5Var116 = (ma5) objS;
                if (i9 != 4) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                objS2 = r0.S();
                if (z13) {
                    ?? r111119 = r0;
                    q1 q1Var11116 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                    r111119.o0(q1Var11116);
                    objS2 = q1Var11116;
                    r13 = r111119;
                } else {
                    ?? r1111110 = r0;
                    q1 q1Var11117 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                    r1111110.o0(q1Var11117);
                    objS2 = q1Var11117;
                    r13 = r1111110;
                }
                r6 = r13;
                mx1.c(ma5Var116, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z1111112), r13), r6, ((i4 >> 18) & 112) | 3072);
                r6.q(true);
                r6.q(true);
                if (cm2Var2 == null) {
                    r6.e0(-52672787);
                    r6.q(false);
                } else {
                    r6.e0(-52672787);
                    r6.q(false);
                }
                r6.q(true);
                z3 = z1111112;
                r5 = r6;
            } else {
                qc5Var.Y();
                modifier2 = modifier;
                z3 = z;
                r5 = qc5Var;
            }
            sm9VarU = r5.u();
            if (sm9VarU != null) {
                sm9VarU.d = new bb5() { // from class: tl2
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj115, Object obj116) {
                        ((Integer) obj116).getClass();
                        int iH = bc3.h(i | 1);
                        this.a.e(tm2Var, d, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, modifier2, z3, (Composer) obj115, iH, i2);
                        return iic.a;
                    }
                };
            }
        }
        i3 |= 100663296;
        i4 = i3;
        i5 = i2 & 512;
        if (i5 != 0) {
            if ((i & 805306368) == 0) {
                if (qc5Var.h(z)) {
                    i6 = 536870912;
                } else {
                    i6 = 268435456;
                }
                i4 |= i6;
            }
            if (qc5Var.i(this)) {
                i7 = 4;
            } else {
                i7 = 2;
            }
            i8 = 8 | i7;
            if ((i4 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (qc5Var.V(i4 & 1, z2)) {
                r08Var = r08.b;
                if (i10 != 0) {
                    modifier3 = r08Var;
                } else {
                    modifier3 = modifier;
                }
                if (i5 != 0) {
                    z4 = false;
                } else {
                    z4 = z;
                }
                z5 = sm2Var instanceof rm2;
                if (z5) {
                    if (k()) {
                        z6 = z5;
                        if (rg6.d(tm2Var.b(), "assistant")) {
                        }
                        m92Var = this.a.a.g().c;
                        bm2 bm2Var7 = null;
                        if (m92Var != null) {
                            modifier2 = modifier3;
                            if (!m92Var.b()) {
                            }
                            if (tm2Var.h) {
                                if (am2Var != null) {
                                    pi2Var = this.e;
                                    if (((nr1) pi2Var.invoke()).a) {
                                        z8 = true;
                                        if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                            zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                                        }
                                    } else {
                                        z8 = true;
                                    }
                                    zD = false;
                                } else {
                                    z8 = true;
                                    zD = false;
                                }
                                if (zD) {
                                }
                                if (z6) {
                                    dMin = al2.a(d);
                                    cm2Var = am2Var;
                                } else if (k()) {
                                    s42 s42Var115 = al2.a;
                                    cm2Var = am2Var;
                                    double d118 = d - 100.0d;
                                    if (d > 600.0d) {
                                        d3 = 456.0d;
                                    } else {
                                        d3 = 428.0d;
                                    }
                                    dMin = Math.min(d118, d3);
                                } else {
                                    cm2Var = am2Var;
                                    double dA115 = al2.a(d);
                                    if (cm2Var == null) {
                                        d2 = 0.0d;
                                    } else {
                                        d2 = 40.0d;
                                    }
                                    dMin = dA115 - d2;
                                }
                                Modifier modifierD115 = m8b.d(r08Var, 1.0f);
                                if (z7) {
                                    w30Var = kjd.b;
                                } else {
                                    w30Var = kjd.a;
                                }
                                z1a z1aVarA115 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                                int iHashCode11111113 = Long.hashCode(qc5Var.T);
                                gx8 gx8VarM11111113 = qc5Var.m();
                                Modifier modifierF11111113 = gjf.f(qc5Var, modifierD115);
                                m43.r.getClass();
                                boolean z1111113 = z14;
                                f63Var = l43.b;
                                qc5Var.i0();
                                if (qc5Var.S) {
                                    qc5Var.l(f63Var);
                                } else {
                                    qc5Var.r0();
                                }
                                nr nrVar11111111111 = l43.f;
                                bjf.j(nrVar11111111111, qc5Var, z1aVarA115);
                                nr nrVar11111111112 = l43.e;
                                bjf.j(nrVar11111111112, qc5Var, gx8VarM11111113);
                                Integer numValueOf115 = Integer.valueOf(iHashCode11111113);
                                nrVar = l43.g;
                                bjf.j(nrVar, qc5Var, numValueOf115);
                                e43 e43Var115 = l43.h;
                                bjf.i(qc5Var, e43Var115);
                                nrVar2 = l43.d;
                                bjf.j(nrVar2, qc5Var, modifierF11111113);
                                if (cm2Var != null) {
                                    nrVar3 = nrVar;
                                    qc5 qc5Var111110 = qc5Var;
                                    nrVar4 = nrVar2;
                                    r08Var2 = r08Var;
                                    z9 = false;
                                    r1 = this;
                                    cm2Var2 = cm2Var;
                                    qc5Var111110.e0(-53362227);
                                    qc5Var111110.q(false);
                                    r0 = qc5Var111110;
                                } else {
                                    nrVar3 = nrVar;
                                    qc5 qc5Var111111 = qc5Var;
                                    nrVar4 = nrVar2;
                                    r08Var2 = r08Var;
                                    z9 = false;
                                    r1 = this;
                                    cm2Var2 = cm2Var;
                                    qc5Var111111.e0(-53362227);
                                    qc5Var111111.q(false);
                                    r0 = qc5Var111111;
                                }
                                Modifier modifierB115 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                                fs0 fs0Var115 = mm5.a;
                                js7 js7VarC11119 = my0.c(fs0Var115, z9);
                                int iHashCode11111114 = Long.hashCode(r0.T);
                                gx8 gx8VarM11111114 = r0.m();
                                Modifier modifierF11111114 = gjf.f(r0, modifierB115);
                                r0.i0();
                                if (r0.S) {
                                    f63Var2 = f63Var;
                                    r0.l(f63Var2);
                                } else {
                                    f63Var2 = r24;
                                    r0.r0();
                                }
                                bjf.j(nrVar11111111111, r0, js7VarC11119);
                                bjf.j(nrVar11111111112, r0, gx8VarM11111114);
                                nr nrVar11111111113 = nrVar3;
                                ih1.o(iHashCode11111114, r0, nrVar11111111113, r0, e43Var115);
                                nr nrVar11111111114 = nrVar4;
                                bjf.j(nrVar11111111114, r0, modifierF11111114);
                                js7 js7VarC111110 = my0.c(fs0Var115, false);
                                int iHashCode11111115 = Long.hashCode(r0.T);
                                gx8 gx8VarM11111115 = r0.m();
                                Modifier modifierF11111115 = gjf.f(r0, modifier2);
                                r0.i0();
                                boolean z1111114 = z4;
                                if (r0.S) {
                                    r0.l(f63Var2);
                                } else {
                                    r0.r0();
                                }
                                bjf.j(nrVar11111111111, r0, js7VarC111110);
                                bjf.j(nrVar11111111112, r0, gx8VarM11111115);
                                ih1.o(iHashCode11111115, r0, nrVar11111111113, r0, e43Var115);
                                bjf.j(nrVar11111111114, r0, modifierF11111115);
                                i9 = i8 & 14;
                                if (i9 != 4) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if ((i4 & 14) != 4) {
                                    z11 = true;
                                } else {
                                    z11 = true;
                                }
                                z12 = z11 | z10;
                                objS = r0.S();
                                Object obj115 = s43.a;
                                if (z12) {
                                    objS = new rl2(r1, tm2Var, 1);
                                    r0.o0(objS);
                                } else {
                                    objS = new rl2(r1, tm2Var, 1);
                                    r0.o0(objS);
                                }
                                ma5 ma5Var117 = (ma5) objS;
                                if (i9 != 4) {
                                    z13 = true;
                                } else {
                                    z13 = true;
                                }
                                objS2 = r0.S();
                                if (z13) {
                                    ?? r1111111 = r0;
                                    q1 q1Var11118 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                    r1111111.o0(q1Var11118);
                                    objS2 = q1Var11118;
                                    r13 = r1111111;
                                } else {
                                    ?? r1111112 = r0;
                                    q1 q1Var11119 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                    r1111112.o0(q1Var11119);
                                    objS2 = q1Var11119;
                                    r13 = r1111112;
                                }
                                r6 = r13;
                                mx1.c(ma5Var117, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z1111114), r13), r6, ((i4 >> 18) & 112) | 3072);
                                r6.q(true);
                                r6.q(true);
                                if (cm2Var2 == null) {
                                    r6.e0(-52672787);
                                    r6.q(false);
                                } else {
                                    r6.e0(-52672787);
                                    r6.q(false);
                                }
                                r6.q(true);
                                z3 = z1111114;
                                r5 = r6;
                            } else {
                                z8 = true;
                            }
                            if (z6) {
                                dMin = al2.a(d);
                                cm2Var = am2Var;
                            } else if (k()) {
                                s42 s42Var116 = al2.a;
                                cm2Var = am2Var;
                                double d119 = d - 100.0d;
                                if (d > 600.0d) {
                                    d3 = 456.0d;
                                } else {
                                    d3 = 428.0d;
                                }
                                dMin = Math.min(d119, d3);
                            } else {
                                cm2Var = am2Var;
                                double dA116 = al2.a(d);
                                if (cm2Var == null) {
                                    d2 = 0.0d;
                                } else {
                                    d2 = 40.0d;
                                }
                                dMin = dA116 - d2;
                            }
                            Modifier modifierD116 = m8b.d(r08Var, 1.0f);
                            if (z7) {
                                w30Var = kjd.b;
                            } else {
                                w30Var = kjd.a;
                            }
                            z1a z1aVarA116 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                            int iHashCode11111116 = Long.hashCode(qc5Var.T);
                            gx8 gx8VarM11111116 = qc5Var.m();
                            Modifier modifierF11111116 = gjf.f(qc5Var, modifierD116);
                            m43.r.getClass();
                            boolean z1111115 = z14;
                            f63Var = l43.b;
                            qc5Var.i0();
                            if (qc5Var.S) {
                                qc5Var.l(f63Var);
                            } else {
                                qc5Var.r0();
                            }
                            nr nrVar11111111115 = l43.f;
                            bjf.j(nrVar11111111115, qc5Var, z1aVarA116);
                            nr nrVar11111111116 = l43.e;
                            bjf.j(nrVar11111111116, qc5Var, gx8VarM11111116);
                            Integer numValueOf116 = Integer.valueOf(iHashCode11111116);
                            nrVar = l43.g;
                            bjf.j(nrVar, qc5Var, numValueOf116);
                            e43 e43Var116 = l43.h;
                            bjf.i(qc5Var, e43Var116);
                            nrVar2 = l43.d;
                            bjf.j(nrVar2, qc5Var, modifierF11111116);
                            if (cm2Var != null) {
                                nrVar3 = nrVar;
                                qc5 qc5Var111112 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var111112.e0(-53362227);
                                qc5Var111112.q(false);
                                r0 = qc5Var111112;
                            } else {
                                nrVar3 = nrVar;
                                qc5 qc5Var111113 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var111113.e0(-53362227);
                                qc5Var111113.q(false);
                                r0 = qc5Var111113;
                            }
                            Modifier modifierB116 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                            fs0 fs0Var116 = mm5.a;
                            js7 js7VarC111111 = my0.c(fs0Var116, z9);
                            int iHashCode11111117 = Long.hashCode(r0.T);
                            gx8 gx8VarM11111117 = r0.m();
                            Modifier modifierF11111117 = gjf.f(r0, modifierB116);
                            r0.i0();
                            if (r0.S) {
                                f63Var2 = f63Var;
                                r0.l(f63Var2);
                            } else {
                                f63Var2 = r24;
                                r0.r0();
                            }
                            bjf.j(nrVar11111111115, r0, js7VarC111111);
                            bjf.j(nrVar11111111116, r0, gx8VarM11111117);
                            nr nrVar11111111117 = nrVar3;
                            ih1.o(iHashCode11111117, r0, nrVar11111111117, r0, e43Var116);
                            nr nrVar11111111118 = nrVar4;
                            bjf.j(nrVar11111111118, r0, modifierF11111117);
                            js7 js7VarC111112 = my0.c(fs0Var116, false);
                            int iHashCode11111118 = Long.hashCode(r0.T);
                            gx8 gx8VarM11111118 = r0.m();
                            Modifier modifierF11111118 = gjf.f(r0, modifier2);
                            r0.i0();
                            boolean z1111116 = z4;
                            if (r0.S) {
                                r0.l(f63Var2);
                            } else {
                                r0.r0();
                            }
                            bjf.j(nrVar11111111115, r0, js7VarC111112);
                            bjf.j(nrVar11111111116, r0, gx8VarM11111118);
                            ih1.o(iHashCode11111118, r0, nrVar11111111117, r0, e43Var116);
                            bjf.j(nrVar11111111118, r0, modifierF11111118);
                            i9 = i8 & 14;
                            if (i9 != 4) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if ((i4 & 14) != 4) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            z12 = z11 | z10;
                            objS = r0.S();
                            Object obj116 = s43.a;
                            if (z12) {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            } else {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            }
                            ma5 ma5Var118 = (ma5) objS;
                            if (i9 != 4) {
                                z13 = true;
                            } else {
                                z13 = true;
                            }
                            objS2 = r0.S();
                            if (z13) {
                                ?? r1111113 = r0;
                                q1 q1Var111110 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r1111113.o0(q1Var111110);
                                objS2 = q1Var111110;
                                r13 = r1111113;
                            } else {
                                ?? r1111114 = r0;
                                q1 q1Var111111 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r1111114.o0(q1Var111111);
                                objS2 = q1Var111111;
                                r13 = r1111114;
                            }
                            r6 = r13;
                            mx1.c(ma5Var118, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z1111116), r13), r6, ((i4 >> 18) & 112) | 3072);
                            r6.q(true);
                            r6.q(true);
                            if (cm2Var2 == null) {
                                r6.e0(-52672787);
                                r6.q(false);
                            } else {
                                r6.e0(-52672787);
                                r6.q(false);
                            }
                            r6.q(true);
                            z3 = z1111116;
                            r5 = r6;
                        } else {
                            modifier2 = modifier3;
                        }
                        am2Var = bm2Var7;
                        if (tm2Var.h) {
                            if (am2Var != null) {
                                pi2Var = this.e;
                                if (((nr1) pi2Var.invoke()).a) {
                                    z8 = true;
                                    if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                        zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                                    }
                                } else {
                                    z8 = true;
                                }
                                zD = false;
                            } else {
                                z8 = true;
                                zD = false;
                            }
                            if (zD) {
                            }
                            if (z6) {
                                dMin = al2.a(d);
                                cm2Var = am2Var;
                            } else if (k()) {
                                s42 s42Var117 = al2.a;
                                cm2Var = am2Var;
                                double d1110 = d - 100.0d;
                                if (d > 600.0d) {
                                    d3 = 456.0d;
                                } else {
                                    d3 = 428.0d;
                                }
                                dMin = Math.min(d1110, d3);
                            } else {
                                cm2Var = am2Var;
                                double dA117 = al2.a(d);
                                if (cm2Var == null) {
                                    d2 = 0.0d;
                                } else {
                                    d2 = 40.0d;
                                }
                                dMin = dA117 - d2;
                            }
                            Modifier modifierD117 = m8b.d(r08Var, 1.0f);
                            if (z7) {
                                w30Var = kjd.b;
                            } else {
                                w30Var = kjd.a;
                            }
                            z1a z1aVarA117 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                            int iHashCode11111119 = Long.hashCode(qc5Var.T);
                            gx8 gx8VarM11111119 = qc5Var.m();
                            Modifier modifierF11111119 = gjf.f(qc5Var, modifierD117);
                            m43.r.getClass();
                            boolean z1111117 = z14;
                            f63Var = l43.b;
                            qc5Var.i0();
                            if (qc5Var.S) {
                                qc5Var.l(f63Var);
                            } else {
                                qc5Var.r0();
                            }
                            nr nrVar11111111119 = l43.f;
                            bjf.j(nrVar11111111119, qc5Var, z1aVarA117);
                            nr nrVar111111111110 = l43.e;
                            bjf.j(nrVar111111111110, qc5Var, gx8VarM11111119);
                            Integer numValueOf117 = Integer.valueOf(iHashCode11111119);
                            nrVar = l43.g;
                            bjf.j(nrVar, qc5Var, numValueOf117);
                            e43 e43Var117 = l43.h;
                            bjf.i(qc5Var, e43Var117);
                            nrVar2 = l43.d;
                            bjf.j(nrVar2, qc5Var, modifierF11111119);
                            if (cm2Var != null) {
                                nrVar3 = nrVar;
                                qc5 qc5Var111114 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var111114.e0(-53362227);
                                qc5Var111114.q(false);
                                r0 = qc5Var111114;
                            } else {
                                nrVar3 = nrVar;
                                qc5 qc5Var111115 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var111115.e0(-53362227);
                                qc5Var111115.q(false);
                                r0 = qc5Var111115;
                            }
                            Modifier modifierB117 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                            fs0 fs0Var117 = mm5.a;
                            js7 js7VarC111113 = my0.c(fs0Var117, z9);
                            int iHashCode111111110 = Long.hashCode(r0.T);
                            gx8 gx8VarM111111110 = r0.m();
                            Modifier modifierF111111110 = gjf.f(r0, modifierB117);
                            r0.i0();
                            if (r0.S) {
                                f63Var2 = f63Var;
                                r0.l(f63Var2);
                            } else {
                                f63Var2 = r24;
                                r0.r0();
                            }
                            bjf.j(nrVar11111111119, r0, js7VarC111113);
                            bjf.j(nrVar111111111110, r0, gx8VarM111111110);
                            nr nrVar111111111111 = nrVar3;
                            ih1.o(iHashCode111111110, r0, nrVar111111111111, r0, e43Var117);
                            nr nrVar111111111112 = nrVar4;
                            bjf.j(nrVar111111111112, r0, modifierF111111110);
                            js7 js7VarC111114 = my0.c(fs0Var117, false);
                            int iHashCode111111111 = Long.hashCode(r0.T);
                            gx8 gx8VarM111111111 = r0.m();
                            Modifier modifierF111111111 = gjf.f(r0, modifier2);
                            r0.i0();
                            boolean z1111118 = z4;
                            if (r0.S) {
                                r0.l(f63Var2);
                            } else {
                                r0.r0();
                            }
                            bjf.j(nrVar11111111119, r0, js7VarC111114);
                            bjf.j(nrVar111111111110, r0, gx8VarM111111111);
                            ih1.o(iHashCode111111111, r0, nrVar111111111111, r0, e43Var117);
                            bjf.j(nrVar111111111112, r0, modifierF111111111);
                            i9 = i8 & 14;
                            if (i9 != 4) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if ((i4 & 14) != 4) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            z12 = z11 | z10;
                            objS = r0.S();
                            Object obj117 = s43.a;
                            if (z12) {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            } else {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            }
                            ma5 ma5Var119 = (ma5) objS;
                            if (i9 != 4) {
                                z13 = true;
                            } else {
                                z13 = true;
                            }
                            objS2 = r0.S();
                            if (z13) {
                                ?? r1111115 = r0;
                                q1 q1Var111112 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r1111115.o0(q1Var111112);
                                objS2 = q1Var111112;
                                r13 = r1111115;
                            } else {
                                ?? r1111116 = r0;
                                q1 q1Var111113 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r1111116.o0(q1Var111113);
                                objS2 = q1Var111113;
                                r13 = r1111116;
                            }
                            r6 = r13;
                            mx1.c(ma5Var119, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z1111118), r13), r6, ((i4 >> 18) & 112) | 3072);
                            r6.q(true);
                            r6.q(true);
                            if (cm2Var2 == null) {
                                r6.e0(-52672787);
                                r6.q(false);
                            } else {
                                r6.e0(-52672787);
                                r6.q(false);
                            }
                            r6.q(true);
                            z3 = z1111118;
                            r5 = r6;
                        } else {
                            z8 = true;
                        }
                        if (z6) {
                            dMin = al2.a(d);
                            cm2Var = am2Var;
                        } else if (k()) {
                            s42 s42Var118 = al2.a;
                            cm2Var = am2Var;
                            double d1111 = d - 100.0d;
                            if (d > 600.0d) {
                                d3 = 456.0d;
                            } else {
                                d3 = 428.0d;
                            }
                            dMin = Math.min(d1111, d3);
                        } else {
                            cm2Var = am2Var;
                            double dA118 = al2.a(d);
                            if (cm2Var == null) {
                                d2 = 0.0d;
                            } else {
                                d2 = 40.0d;
                            }
                            dMin = dA118 - d2;
                        }
                        Modifier modifierD118 = m8b.d(r08Var, 1.0f);
                        if (z7) {
                            w30Var = kjd.b;
                        } else {
                            w30Var = kjd.a;
                        }
                        z1a z1aVarA118 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                        int iHashCode111111112 = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM111111112 = qc5Var.m();
                        Modifier modifierF111111112 = gjf.f(qc5Var, modifierD118);
                        m43.r.getClass();
                        boolean z1111119 = z14;
                        f63Var = l43.b;
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(f63Var);
                        } else {
                            qc5Var.r0();
                        }
                        nr nrVar111111111113 = l43.f;
                        bjf.j(nrVar111111111113, qc5Var, z1aVarA118);
                        nr nrVar111111111114 = l43.e;
                        bjf.j(nrVar111111111114, qc5Var, gx8VarM111111112);
                        Integer numValueOf118 = Integer.valueOf(iHashCode111111112);
                        nrVar = l43.g;
                        bjf.j(nrVar, qc5Var, numValueOf118);
                        e43 e43Var118 = l43.h;
                        bjf.i(qc5Var, e43Var118);
                        nrVar2 = l43.d;
                        bjf.j(nrVar2, qc5Var, modifierF111111112);
                        if (cm2Var != null) {
                            nrVar3 = nrVar;
                            qc5 qc5Var111116 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var111116.e0(-53362227);
                            qc5Var111116.q(false);
                            r0 = qc5Var111116;
                        } else {
                            nrVar3 = nrVar;
                            qc5 qc5Var111117 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var111117.e0(-53362227);
                            qc5Var111117.q(false);
                            r0 = qc5Var111117;
                        }
                        Modifier modifierB118 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                        fs0 fs0Var118 = mm5.a;
                        js7 js7VarC111115 = my0.c(fs0Var118, z9);
                        int iHashCode111111113 = Long.hashCode(r0.T);
                        gx8 gx8VarM111111113 = r0.m();
                        Modifier modifierF111111113 = gjf.f(r0, modifierB118);
                        r0.i0();
                        if (r0.S) {
                            f63Var2 = f63Var;
                            r0.l(f63Var2);
                        } else {
                            f63Var2 = r24;
                            r0.r0();
                        }
                        bjf.j(nrVar111111111113, r0, js7VarC111115);
                        bjf.j(nrVar111111111114, r0, gx8VarM111111113);
                        nr nrVar111111111115 = nrVar3;
                        ih1.o(iHashCode111111113, r0, nrVar111111111115, r0, e43Var118);
                        nr nrVar111111111116 = nrVar4;
                        bjf.j(nrVar111111111116, r0, modifierF111111113);
                        js7 js7VarC111116 = my0.c(fs0Var118, false);
                        int iHashCode111111114 = Long.hashCode(r0.T);
                        gx8 gx8VarM111111114 = r0.m();
                        Modifier modifierF111111114 = gjf.f(r0, modifier2);
                        r0.i0();
                        boolean z11111110 = z4;
                        if (r0.S) {
                            r0.l(f63Var2);
                        } else {
                            r0.r0();
                        }
                        bjf.j(nrVar111111111113, r0, js7VarC111116);
                        bjf.j(nrVar111111111114, r0, gx8VarM111111114);
                        ih1.o(iHashCode111111114, r0, nrVar111111111115, r0, e43Var118);
                        bjf.j(nrVar111111111116, r0, modifierF111111114);
                        i9 = i8 & 14;
                        if (i9 != 4) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if ((i4 & 14) != 4) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        z12 = z11 | z10;
                        objS = r0.S();
                        Object obj118 = s43.a;
                        if (z12) {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        } else {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        }
                        ma5 ma5Var1110 = (ma5) objS;
                        if (i9 != 4) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        objS2 = r0.S();
                        if (z13) {
                            ?? r1111117 = r0;
                            q1 q1Var111114 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r1111117.o0(q1Var111114);
                            objS2 = q1Var111114;
                            r13 = r1111117;
                        } else {
                            ?? r1111118 = r0;
                            q1 q1Var111115 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r1111118.o0(q1Var111115);
                            objS2 = q1Var111115;
                            r13 = r1111118;
                        }
                        r6 = r13;
                        mx1.c(ma5Var1110, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z11111110), r13), r6, ((i4 >> 18) & 112) | 3072);
                        r6.q(true);
                        r6.q(true);
                        if (cm2Var2 == null) {
                            r6.e0(-52672787);
                            r6.q(false);
                        } else {
                            r6.e0(-52672787);
                            r6.q(false);
                        }
                        r6.q(true);
                        z3 = z11111110;
                        r5 = r6;
                    } else {
                        z6 = z5;
                    }
                    z7 = false;
                    m92Var = this.a.a.g().c;
                    bm2 bm2Var8 = null;
                    if (m92Var != null) {
                        modifier2 = modifier3;
                        if (!m92Var.b()) {
                        }
                        if (tm2Var.h) {
                            if (am2Var != null) {
                                pi2Var = this.e;
                                if (((nr1) pi2Var.invoke()).a) {
                                    z8 = true;
                                    if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                        zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                                    }
                                } else {
                                    z8 = true;
                                }
                                zD = false;
                            } else {
                                z8 = true;
                                zD = false;
                            }
                            if (zD) {
                            }
                            if (z6) {
                                dMin = al2.a(d);
                                cm2Var = am2Var;
                            } else if (k()) {
                                s42 s42Var119 = al2.a;
                                cm2Var = am2Var;
                                double d1112 = d - 100.0d;
                                if (d > 600.0d) {
                                    d3 = 456.0d;
                                } else {
                                    d3 = 428.0d;
                                }
                                dMin = Math.min(d1112, d3);
                            } else {
                                cm2Var = am2Var;
                                double dA119 = al2.a(d);
                                if (cm2Var == null) {
                                    d2 = 0.0d;
                                } else {
                                    d2 = 40.0d;
                                }
                                dMin = dA119 - d2;
                            }
                            Modifier modifierD119 = m8b.d(r08Var, 1.0f);
                            if (z7) {
                                w30Var = kjd.b;
                            } else {
                                w30Var = kjd.a;
                            }
                            z1a z1aVarA119 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                            int iHashCode111111115 = Long.hashCode(qc5Var.T);
                            gx8 gx8VarM111111115 = qc5Var.m();
                            Modifier modifierF111111115 = gjf.f(qc5Var, modifierD119);
                            m43.r.getClass();
                            boolean z11111111 = z14;
                            f63Var = l43.b;
                            qc5Var.i0();
                            if (qc5Var.S) {
                                qc5Var.l(f63Var);
                            } else {
                                qc5Var.r0();
                            }
                            nr nrVar111111111117 = l43.f;
                            bjf.j(nrVar111111111117, qc5Var, z1aVarA119);
                            nr nrVar111111111118 = l43.e;
                            bjf.j(nrVar111111111118, qc5Var, gx8VarM111111115);
                            Integer numValueOf119 = Integer.valueOf(iHashCode111111115);
                            nrVar = l43.g;
                            bjf.j(nrVar, qc5Var, numValueOf119);
                            e43 e43Var119 = l43.h;
                            bjf.i(qc5Var, e43Var119);
                            nrVar2 = l43.d;
                            bjf.j(nrVar2, qc5Var, modifierF111111115);
                            if (cm2Var != null) {
                                nrVar3 = nrVar;
                                qc5 qc5Var111118 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var111118.e0(-53362227);
                                qc5Var111118.q(false);
                                r0 = qc5Var111118;
                            } else {
                                nrVar3 = nrVar;
                                qc5 qc5Var111119 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var111119.e0(-53362227);
                                qc5Var111119.q(false);
                                r0 = qc5Var111119;
                            }
                            Modifier modifierB119 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                            fs0 fs0Var119 = mm5.a;
                            js7 js7VarC111117 = my0.c(fs0Var119, z9);
                            int iHashCode111111116 = Long.hashCode(r0.T);
                            gx8 gx8VarM111111116 = r0.m();
                            Modifier modifierF111111116 = gjf.f(r0, modifierB119);
                            r0.i0();
                            if (r0.S) {
                                f63Var2 = f63Var;
                                r0.l(f63Var2);
                            } else {
                                f63Var2 = r24;
                                r0.r0();
                            }
                            bjf.j(nrVar111111111117, r0, js7VarC111117);
                            bjf.j(nrVar111111111118, r0, gx8VarM111111116);
                            nr nrVar111111111119 = nrVar3;
                            ih1.o(iHashCode111111116, r0, nrVar111111111119, r0, e43Var119);
                            nr nrVar1111111111110 = nrVar4;
                            bjf.j(nrVar1111111111110, r0, modifierF111111116);
                            js7 js7VarC111118 = my0.c(fs0Var119, false);
                            int iHashCode111111117 = Long.hashCode(r0.T);
                            gx8 gx8VarM111111117 = r0.m();
                            Modifier modifierF111111117 = gjf.f(r0, modifier2);
                            r0.i0();
                            boolean z11111112 = z4;
                            if (r0.S) {
                                r0.l(f63Var2);
                            } else {
                                r0.r0();
                            }
                            bjf.j(nrVar111111111117, r0, js7VarC111118);
                            bjf.j(nrVar111111111118, r0, gx8VarM111111117);
                            ih1.o(iHashCode111111117, r0, nrVar111111111119, r0, e43Var119);
                            bjf.j(nrVar1111111111110, r0, modifierF111111117);
                            i9 = i8 & 14;
                            if (i9 != 4) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if ((i4 & 14) != 4) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            z12 = z11 | z10;
                            objS = r0.S();
                            Object obj119 = s43.a;
                            if (z12) {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            } else {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            }
                            ma5 ma5Var1111 = (ma5) objS;
                            if (i9 != 4) {
                                z13 = true;
                            } else {
                                z13 = true;
                            }
                            objS2 = r0.S();
                            if (z13) {
                                ?? r1111119 = r0;
                                q1 q1Var111116 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r1111119.o0(q1Var111116);
                                objS2 = q1Var111116;
                                r13 = r1111119;
                            } else {
                                ?? r11111110 = r0;
                                q1 q1Var111117 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r11111110.o0(q1Var111117);
                                objS2 = q1Var111117;
                                r13 = r11111110;
                            }
                            r6 = r13;
                            mx1.c(ma5Var1111, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z11111112), r13), r6, ((i4 >> 18) & 112) | 3072);
                            r6.q(true);
                            r6.q(true);
                            if (cm2Var2 == null) {
                                r6.e0(-52672787);
                                r6.q(false);
                            } else {
                                r6.e0(-52672787);
                                r6.q(false);
                            }
                            r6.q(true);
                            z3 = z11111112;
                            r5 = r6;
                        } else {
                            z8 = true;
                        }
                        if (z6) {
                            dMin = al2.a(d);
                            cm2Var = am2Var;
                        } else if (k()) {
                            s42 s42Var1110 = al2.a;
                            cm2Var = am2Var;
                            double d1113 = d - 100.0d;
                            if (d > 600.0d) {
                                d3 = 456.0d;
                            } else {
                                d3 = 428.0d;
                            }
                            dMin = Math.min(d1113, d3);
                        } else {
                            cm2Var = am2Var;
                            double dA1110 = al2.a(d);
                            if (cm2Var == null) {
                                d2 = 0.0d;
                            } else {
                                d2 = 40.0d;
                            }
                            dMin = dA1110 - d2;
                        }
                        Modifier modifierD1110 = m8b.d(r08Var, 1.0f);
                        if (z7) {
                            w30Var = kjd.b;
                        } else {
                            w30Var = kjd.a;
                        }
                        z1a z1aVarA1110 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                        int iHashCode111111118 = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM111111118 = qc5Var.m();
                        Modifier modifierF111111118 = gjf.f(qc5Var, modifierD1110);
                        m43.r.getClass();
                        boolean z11111113 = z14;
                        f63Var = l43.b;
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(f63Var);
                        } else {
                            qc5Var.r0();
                        }
                        nr nrVar1111111111111 = l43.f;
                        bjf.j(nrVar1111111111111, qc5Var, z1aVarA1110);
                        nr nrVar1111111111112 = l43.e;
                        bjf.j(nrVar1111111111112, qc5Var, gx8VarM111111118);
                        Integer numValueOf1110 = Integer.valueOf(iHashCode111111118);
                        nrVar = l43.g;
                        bjf.j(nrVar, qc5Var, numValueOf1110);
                        e43 e43Var1110 = l43.h;
                        bjf.i(qc5Var, e43Var1110);
                        nrVar2 = l43.d;
                        bjf.j(nrVar2, qc5Var, modifierF111111118);
                        if (cm2Var != null) {
                            nrVar3 = nrVar;
                            qc5 qc5Var1111110 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var1111110.e0(-53362227);
                            qc5Var1111110.q(false);
                            r0 = qc5Var1111110;
                        } else {
                            nrVar3 = nrVar;
                            qc5 qc5Var1111111 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var1111111.e0(-53362227);
                            qc5Var1111111.q(false);
                            r0 = qc5Var1111111;
                        }
                        Modifier modifierB1110 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                        fs0 fs0Var1110 = mm5.a;
                        js7 js7VarC111119 = my0.c(fs0Var1110, z9);
                        int iHashCode111111119 = Long.hashCode(r0.T);
                        gx8 gx8VarM111111119 = r0.m();
                        Modifier modifierF111111119 = gjf.f(r0, modifierB1110);
                        r0.i0();
                        if (r0.S) {
                            f63Var2 = f63Var;
                            r0.l(f63Var2);
                        } else {
                            f63Var2 = r24;
                            r0.r0();
                        }
                        bjf.j(nrVar1111111111111, r0, js7VarC111119);
                        bjf.j(nrVar1111111111112, r0, gx8VarM111111119);
                        nr nrVar1111111111113 = nrVar3;
                        ih1.o(iHashCode111111119, r0, nrVar1111111111113, r0, e43Var1110);
                        nr nrVar1111111111114 = nrVar4;
                        bjf.j(nrVar1111111111114, r0, modifierF111111119);
                        js7 js7VarC1111110 = my0.c(fs0Var1110, false);
                        int iHashCode1111111110 = Long.hashCode(r0.T);
                        gx8 gx8VarM1111111110 = r0.m();
                        Modifier modifierF1111111110 = gjf.f(r0, modifier2);
                        r0.i0();
                        boolean z11111114 = z4;
                        if (r0.S) {
                            r0.l(f63Var2);
                        } else {
                            r0.r0();
                        }
                        bjf.j(nrVar1111111111111, r0, js7VarC1111110);
                        bjf.j(nrVar1111111111112, r0, gx8VarM1111111110);
                        ih1.o(iHashCode1111111110, r0, nrVar1111111111113, r0, e43Var1110);
                        bjf.j(nrVar1111111111114, r0, modifierF1111111110);
                        i9 = i8 & 14;
                        if (i9 != 4) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if ((i4 & 14) != 4) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        z12 = z11 | z10;
                        objS = r0.S();
                        Object obj1110 = s43.a;
                        if (z12) {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        } else {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        }
                        ma5 ma5Var1112 = (ma5) objS;
                        if (i9 != 4) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        objS2 = r0.S();
                        if (z13) {
                            ?? r11111111 = r0;
                            q1 q1Var111118 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r11111111.o0(q1Var111118);
                            objS2 = q1Var111118;
                            r13 = r11111111;
                        } else {
                            ?? r11111112 = r0;
                            q1 q1Var111119 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r11111112.o0(q1Var111119);
                            objS2 = q1Var111119;
                            r13 = r11111112;
                        }
                        r6 = r13;
                        mx1.c(ma5Var1112, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z11111114), r13), r6, ((i4 >> 18) & 112) | 3072);
                        r6.q(true);
                        r6.q(true);
                        if (cm2Var2 == null) {
                            r6.e0(-52672787);
                            r6.q(false);
                        } else {
                            r6.e0(-52672787);
                            r6.q(false);
                        }
                        r6.q(true);
                        z3 = z11111114;
                        r5 = r6;
                    } else {
                        modifier2 = modifier3;
                    }
                    am2Var = bm2Var8;
                    if (tm2Var.h) {
                        if (am2Var != null) {
                            pi2Var = this.e;
                            if (((nr1) pi2Var.invoke()).a) {
                                z8 = true;
                                if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                    zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                                }
                            } else {
                                z8 = true;
                            }
                            zD = false;
                        } else {
                            z8 = true;
                            zD = false;
                        }
                        if (zD) {
                        }
                        if (z6) {
                            dMin = al2.a(d);
                            cm2Var = am2Var;
                        } else if (k()) {
                            s42 s42Var1111 = al2.a;
                            cm2Var = am2Var;
                            double d1114 = d - 100.0d;
                            if (d > 600.0d) {
                                d3 = 456.0d;
                            } else {
                                d3 = 428.0d;
                            }
                            dMin = Math.min(d1114, d3);
                        } else {
                            cm2Var = am2Var;
                            double dA1111 = al2.a(d);
                            if (cm2Var == null) {
                                d2 = 0.0d;
                            } else {
                                d2 = 40.0d;
                            }
                            dMin = dA1111 - d2;
                        }
                        Modifier modifierD1111 = m8b.d(r08Var, 1.0f);
                        if (z7) {
                            w30Var = kjd.b;
                        } else {
                            w30Var = kjd.a;
                        }
                        z1a z1aVarA1111 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                        int iHashCode1111111111 = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM1111111111 = qc5Var.m();
                        Modifier modifierF1111111111 = gjf.f(qc5Var, modifierD1111);
                        m43.r.getClass();
                        boolean z11111115 = z14;
                        f63Var = l43.b;
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(f63Var);
                        } else {
                            qc5Var.r0();
                        }
                        nr nrVar1111111111115 = l43.f;
                        bjf.j(nrVar1111111111115, qc5Var, z1aVarA1111);
                        nr nrVar1111111111116 = l43.e;
                        bjf.j(nrVar1111111111116, qc5Var, gx8VarM1111111111);
                        Integer numValueOf1111 = Integer.valueOf(iHashCode1111111111);
                        nrVar = l43.g;
                        bjf.j(nrVar, qc5Var, numValueOf1111);
                        e43 e43Var1111 = l43.h;
                        bjf.i(qc5Var, e43Var1111);
                        nrVar2 = l43.d;
                        bjf.j(nrVar2, qc5Var, modifierF1111111111);
                        if (cm2Var != null) {
                            nrVar3 = nrVar;
                            qc5 qc5Var1111112 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var1111112.e0(-53362227);
                            qc5Var1111112.q(false);
                            r0 = qc5Var1111112;
                        } else {
                            nrVar3 = nrVar;
                            qc5 qc5Var1111113 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var1111113.e0(-53362227);
                            qc5Var1111113.q(false);
                            r0 = qc5Var1111113;
                        }
                        Modifier modifierB1111 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                        fs0 fs0Var1111 = mm5.a;
                        js7 js7VarC1111111 = my0.c(fs0Var1111, z9);
                        int iHashCode1111111112 = Long.hashCode(r0.T);
                        gx8 gx8VarM1111111112 = r0.m();
                        Modifier modifierF1111111112 = gjf.f(r0, modifierB1111);
                        r0.i0();
                        if (r0.S) {
                            f63Var2 = f63Var;
                            r0.l(f63Var2);
                        } else {
                            f63Var2 = r24;
                            r0.r0();
                        }
                        bjf.j(nrVar1111111111115, r0, js7VarC1111111);
                        bjf.j(nrVar1111111111116, r0, gx8VarM1111111112);
                        nr nrVar1111111111117 = nrVar3;
                        ih1.o(iHashCode1111111112, r0, nrVar1111111111117, r0, e43Var1111);
                        nr nrVar1111111111118 = nrVar4;
                        bjf.j(nrVar1111111111118, r0, modifierF1111111112);
                        js7 js7VarC1111112 = my0.c(fs0Var1111, false);
                        int iHashCode1111111113 = Long.hashCode(r0.T);
                        gx8 gx8VarM1111111113 = r0.m();
                        Modifier modifierF1111111113 = gjf.f(r0, modifier2);
                        r0.i0();
                        boolean z11111116 = z4;
                        if (r0.S) {
                            r0.l(f63Var2);
                        } else {
                            r0.r0();
                        }
                        bjf.j(nrVar1111111111115, r0, js7VarC1111112);
                        bjf.j(nrVar1111111111116, r0, gx8VarM1111111113);
                        ih1.o(iHashCode1111111113, r0, nrVar1111111111117, r0, e43Var1111);
                        bjf.j(nrVar1111111111118, r0, modifierF1111111113);
                        i9 = i8 & 14;
                        if (i9 != 4) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if ((i4 & 14) != 4) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        z12 = z11 | z10;
                        objS = r0.S();
                        Object obj1111 = s43.a;
                        if (z12) {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        } else {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        }
                        ma5 ma5Var1113 = (ma5) objS;
                        if (i9 != 4) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        objS2 = r0.S();
                        if (z13) {
                            ?? r11111113 = r0;
                            q1 q1Var1111110 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r11111113.o0(q1Var1111110);
                            objS2 = q1Var1111110;
                            r13 = r11111113;
                        } else {
                            ?? r11111114 = r0;
                            q1 q1Var1111111 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r11111114.o0(q1Var1111111);
                            objS2 = q1Var1111111;
                            r13 = r11111114;
                        }
                        r6 = r13;
                        mx1.c(ma5Var1113, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z11111116), r13), r6, ((i4 >> 18) & 112) | 3072);
                        r6.q(true);
                        r6.q(true);
                        if (cm2Var2 == null) {
                            r6.e0(-52672787);
                            r6.q(false);
                        } else {
                            r6.e0(-52672787);
                            r6.q(false);
                        }
                        r6.q(true);
                        z3 = z11111116;
                        r5 = r6;
                    } else {
                        z8 = true;
                    }
                    if (z6) {
                        dMin = al2.a(d);
                        cm2Var = am2Var;
                    } else if (k()) {
                        s42 s42Var1112 = al2.a;
                        cm2Var = am2Var;
                        double d1115 = d - 100.0d;
                        if (d > 600.0d) {
                            d3 = 456.0d;
                        } else {
                            d3 = 428.0d;
                        }
                        dMin = Math.min(d1115, d3);
                    } else {
                        cm2Var = am2Var;
                        double dA1112 = al2.a(d);
                        if (cm2Var == null) {
                            d2 = 0.0d;
                        } else {
                            d2 = 40.0d;
                        }
                        dMin = dA1112 - d2;
                    }
                    Modifier modifierD1112 = m8b.d(r08Var, 1.0f);
                    if (z7) {
                        w30Var = kjd.b;
                    } else {
                        w30Var = kjd.a;
                    }
                    z1a z1aVarA1112 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                    int iHashCode1111111114 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM1111111114 = qc5Var.m();
                    Modifier modifierF1111111114 = gjf.f(qc5Var, modifierD1112);
                    m43.r.getClass();
                    boolean z11111117 = z14;
                    f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    nr nrVar1111111111119 = l43.f;
                    bjf.j(nrVar1111111111119, qc5Var, z1aVarA1112);
                    nr nrVar11111111111110 = l43.e;
                    bjf.j(nrVar11111111111110, qc5Var, gx8VarM1111111114);
                    Integer numValueOf1112 = Integer.valueOf(iHashCode1111111114);
                    nrVar = l43.g;
                    bjf.j(nrVar, qc5Var, numValueOf1112);
                    e43 e43Var1112 = l43.h;
                    bjf.i(qc5Var, e43Var1112);
                    nrVar2 = l43.d;
                    bjf.j(nrVar2, qc5Var, modifierF1111111114);
                    if (cm2Var != null) {
                        nrVar3 = nrVar;
                        qc5 qc5Var1111114 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var1111114.e0(-53362227);
                        qc5Var1111114.q(false);
                        r0 = qc5Var1111114;
                    } else {
                        nrVar3 = nrVar;
                        qc5 qc5Var1111115 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var1111115.e0(-53362227);
                        qc5Var1111115.q(false);
                        r0 = qc5Var1111115;
                    }
                    Modifier modifierB1112 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                    fs0 fs0Var1112 = mm5.a;
                    js7 js7VarC1111113 = my0.c(fs0Var1112, z9);
                    int iHashCode1111111115 = Long.hashCode(r0.T);
                    gx8 gx8VarM1111111115 = r0.m();
                    Modifier modifierF1111111115 = gjf.f(r0, modifierB1112);
                    r0.i0();
                    if (r0.S) {
                        f63Var2 = f63Var;
                        r0.l(f63Var2);
                    } else {
                        f63Var2 = r24;
                        r0.r0();
                    }
                    bjf.j(nrVar1111111111119, r0, js7VarC1111113);
                    bjf.j(nrVar11111111111110, r0, gx8VarM1111111115);
                    nr nrVar11111111111111 = nrVar3;
                    ih1.o(iHashCode1111111115, r0, nrVar11111111111111, r0, e43Var1112);
                    nr nrVar11111111111112 = nrVar4;
                    bjf.j(nrVar11111111111112, r0, modifierF1111111115);
                    js7 js7VarC1111114 = my0.c(fs0Var1112, false);
                    int iHashCode1111111116 = Long.hashCode(r0.T);
                    gx8 gx8VarM1111111116 = r0.m();
                    Modifier modifierF1111111116 = gjf.f(r0, modifier2);
                    r0.i0();
                    boolean z11111118 = z4;
                    if (r0.S) {
                        r0.l(f63Var2);
                    } else {
                        r0.r0();
                    }
                    bjf.j(nrVar1111111111119, r0, js7VarC1111114);
                    bjf.j(nrVar11111111111110, r0, gx8VarM1111111116);
                    ih1.o(iHashCode1111111116, r0, nrVar11111111111111, r0, e43Var1112);
                    bjf.j(nrVar11111111111112, r0, modifierF1111111116);
                    i9 = i8 & 14;
                    if (i9 != 4) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if ((i4 & 14) != 4) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    z12 = z11 | z10;
                    objS = r0.S();
                    Object obj1112 = s43.a;
                    if (z12) {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    } else {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    }
                    ma5 ma5Var1114 = (ma5) objS;
                    if (i9 != 4) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    objS2 = r0.S();
                    if (z13) {
                        ?? r11111115 = r0;
                        q1 q1Var1111112 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r11111115.o0(q1Var1111112);
                        objS2 = q1Var1111112;
                        r13 = r11111115;
                    } else {
                        ?? r11111116 = r0;
                        q1 q1Var1111113 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r11111116.o0(q1Var1111113);
                        objS2 = q1Var1111113;
                        r13 = r11111116;
                    }
                    r6 = r13;
                    mx1.c(ma5Var1114, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z11111118), r13), r6, ((i4 >> 18) & 112) | 3072);
                    r6.q(true);
                    r6.q(true);
                    if (cm2Var2 == null) {
                        r6.e0(-52672787);
                        r6.q(false);
                    } else {
                        r6.e0(-52672787);
                        r6.q(false);
                    }
                    r6.q(true);
                    z3 = z11111118;
                    r5 = r6;
                } else {
                    z6 = z5;
                }
                z7 = true;
                m92Var = this.a.a.g().c;
                bm2 bm2Var9 = null;
                if (m92Var != null) {
                    modifier2 = modifier3;
                    if (!m92Var.b()) {
                    }
                    if (tm2Var.h) {
                        if (am2Var != null) {
                            pi2Var = this.e;
                            if (((nr1) pi2Var.invoke()).a) {
                                z8 = true;
                                if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                    zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                                }
                            } else {
                                z8 = true;
                            }
                            zD = false;
                        } else {
                            z8 = true;
                            zD = false;
                        }
                        if (zD) {
                        }
                        if (z6) {
                            dMin = al2.a(d);
                            cm2Var = am2Var;
                        } else if (k()) {
                            s42 s42Var1113 = al2.a;
                            cm2Var = am2Var;
                            double d1116 = d - 100.0d;
                            if (d > 600.0d) {
                                d3 = 456.0d;
                            } else {
                                d3 = 428.0d;
                            }
                            dMin = Math.min(d1116, d3);
                        } else {
                            cm2Var = am2Var;
                            double dA1113 = al2.a(d);
                            if (cm2Var == null) {
                                d2 = 0.0d;
                            } else {
                                d2 = 40.0d;
                            }
                            dMin = dA1113 - d2;
                        }
                        Modifier modifierD1113 = m8b.d(r08Var, 1.0f);
                        if (z7) {
                            w30Var = kjd.b;
                        } else {
                            w30Var = kjd.a;
                        }
                        z1a z1aVarA1113 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                        int iHashCode1111111117 = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM1111111117 = qc5Var.m();
                        Modifier modifierF1111111117 = gjf.f(qc5Var, modifierD1113);
                        m43.r.getClass();
                        boolean z11111119 = z14;
                        f63Var = l43.b;
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(f63Var);
                        } else {
                            qc5Var.r0();
                        }
                        nr nrVar11111111111113 = l43.f;
                        bjf.j(nrVar11111111111113, qc5Var, z1aVarA1113);
                        nr nrVar11111111111114 = l43.e;
                        bjf.j(nrVar11111111111114, qc5Var, gx8VarM1111111117);
                        Integer numValueOf1113 = Integer.valueOf(iHashCode1111111117);
                        nrVar = l43.g;
                        bjf.j(nrVar, qc5Var, numValueOf1113);
                        e43 e43Var1113 = l43.h;
                        bjf.i(qc5Var, e43Var1113);
                        nrVar2 = l43.d;
                        bjf.j(nrVar2, qc5Var, modifierF1111111117);
                        if (cm2Var != null) {
                            nrVar3 = nrVar;
                            qc5 qc5Var1111116 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var1111116.e0(-53362227);
                            qc5Var1111116.q(false);
                            r0 = qc5Var1111116;
                        } else {
                            nrVar3 = nrVar;
                            qc5 qc5Var1111117 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var1111117.e0(-53362227);
                            qc5Var1111117.q(false);
                            r0 = qc5Var1111117;
                        }
                        Modifier modifierB1113 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                        fs0 fs0Var1113 = mm5.a;
                        js7 js7VarC1111115 = my0.c(fs0Var1113, z9);
                        int iHashCode1111111118 = Long.hashCode(r0.T);
                        gx8 gx8VarM1111111118 = r0.m();
                        Modifier modifierF1111111118 = gjf.f(r0, modifierB1113);
                        r0.i0();
                        if (r0.S) {
                            f63Var2 = f63Var;
                            r0.l(f63Var2);
                        } else {
                            f63Var2 = r24;
                            r0.r0();
                        }
                        bjf.j(nrVar11111111111113, r0, js7VarC1111115);
                        bjf.j(nrVar11111111111114, r0, gx8VarM1111111118);
                        nr nrVar11111111111115 = nrVar3;
                        ih1.o(iHashCode1111111118, r0, nrVar11111111111115, r0, e43Var1113);
                        nr nrVar11111111111116 = nrVar4;
                        bjf.j(nrVar11111111111116, r0, modifierF1111111118);
                        js7 js7VarC1111116 = my0.c(fs0Var1113, false);
                        int iHashCode1111111119 = Long.hashCode(r0.T);
                        gx8 gx8VarM1111111119 = r0.m();
                        Modifier modifierF1111111119 = gjf.f(r0, modifier2);
                        r0.i0();
                        boolean z111111110 = z4;
                        if (r0.S) {
                            r0.l(f63Var2);
                        } else {
                            r0.r0();
                        }
                        bjf.j(nrVar11111111111113, r0, js7VarC1111116);
                        bjf.j(nrVar11111111111114, r0, gx8VarM1111111119);
                        ih1.o(iHashCode1111111119, r0, nrVar11111111111115, r0, e43Var1113);
                        bjf.j(nrVar11111111111116, r0, modifierF1111111119);
                        i9 = i8 & 14;
                        if (i9 != 4) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if ((i4 & 14) != 4) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        z12 = z11 | z10;
                        objS = r0.S();
                        Object obj1113 = s43.a;
                        if (z12) {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        } else {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        }
                        ma5 ma5Var1115 = (ma5) objS;
                        if (i9 != 4) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        objS2 = r0.S();
                        if (z13) {
                            ?? r11111117 = r0;
                            q1 q1Var1111114 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r11111117.o0(q1Var1111114);
                            objS2 = q1Var1111114;
                            r13 = r11111117;
                        } else {
                            ?? r11111118 = r0;
                            q1 q1Var1111115 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r11111118.o0(q1Var1111115);
                            objS2 = q1Var1111115;
                            r13 = r11111118;
                        }
                        r6 = r13;
                        mx1.c(ma5Var1115, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z111111110), r13), r6, ((i4 >> 18) & 112) | 3072);
                        r6.q(true);
                        r6.q(true);
                        if (cm2Var2 == null) {
                            r6.e0(-52672787);
                            r6.q(false);
                        } else {
                            r6.e0(-52672787);
                            r6.q(false);
                        }
                        r6.q(true);
                        z3 = z111111110;
                        r5 = r6;
                    } else {
                        z8 = true;
                    }
                    if (z6) {
                        dMin = al2.a(d);
                        cm2Var = am2Var;
                    } else if (k()) {
                        s42 s42Var1114 = al2.a;
                        cm2Var = am2Var;
                        double d1117 = d - 100.0d;
                        if (d > 600.0d) {
                            d3 = 456.0d;
                        } else {
                            d3 = 428.0d;
                        }
                        dMin = Math.min(d1117, d3);
                    } else {
                        cm2Var = am2Var;
                        double dA1114 = al2.a(d);
                        if (cm2Var == null) {
                            d2 = 0.0d;
                        } else {
                            d2 = 40.0d;
                        }
                        dMin = dA1114 - d2;
                    }
                    Modifier modifierD1114 = m8b.d(r08Var, 1.0f);
                    if (z7) {
                        w30Var = kjd.b;
                    } else {
                        w30Var = kjd.a;
                    }
                    z1a z1aVarA1114 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                    int iHashCode11111111110 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM11111111110 = qc5Var.m();
                    Modifier modifierF11111111110 = gjf.f(qc5Var, modifierD1114);
                    m43.r.getClass();
                    boolean z111111111 = z14;
                    f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    nr nrVar11111111111117 = l43.f;
                    bjf.j(nrVar11111111111117, qc5Var, z1aVarA1114);
                    nr nrVar11111111111118 = l43.e;
                    bjf.j(nrVar11111111111118, qc5Var, gx8VarM11111111110);
                    Integer numValueOf1114 = Integer.valueOf(iHashCode11111111110);
                    nrVar = l43.g;
                    bjf.j(nrVar, qc5Var, numValueOf1114);
                    e43 e43Var1114 = l43.h;
                    bjf.i(qc5Var, e43Var1114);
                    nrVar2 = l43.d;
                    bjf.j(nrVar2, qc5Var, modifierF11111111110);
                    if (cm2Var != null) {
                        nrVar3 = nrVar;
                        qc5 qc5Var1111118 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var1111118.e0(-53362227);
                        qc5Var1111118.q(false);
                        r0 = qc5Var1111118;
                    } else {
                        nrVar3 = nrVar;
                        qc5 qc5Var1111119 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var1111119.e0(-53362227);
                        qc5Var1111119.q(false);
                        r0 = qc5Var1111119;
                    }
                    Modifier modifierB1114 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                    fs0 fs0Var1114 = mm5.a;
                    js7 js7VarC1111117 = my0.c(fs0Var1114, z9);
                    int iHashCode11111111111 = Long.hashCode(r0.T);
                    gx8 gx8VarM11111111111 = r0.m();
                    Modifier modifierF11111111111 = gjf.f(r0, modifierB1114);
                    r0.i0();
                    if (r0.S) {
                        f63Var2 = f63Var;
                        r0.l(f63Var2);
                    } else {
                        f63Var2 = r24;
                        r0.r0();
                    }
                    bjf.j(nrVar11111111111117, r0, js7VarC1111117);
                    bjf.j(nrVar11111111111118, r0, gx8VarM11111111111);
                    nr nrVar11111111111119 = nrVar3;
                    ih1.o(iHashCode11111111111, r0, nrVar11111111111119, r0, e43Var1114);
                    nr nrVar111111111111110 = nrVar4;
                    bjf.j(nrVar111111111111110, r0, modifierF11111111111);
                    js7 js7VarC1111118 = my0.c(fs0Var1114, false);
                    int iHashCode11111111112 = Long.hashCode(r0.T);
                    gx8 gx8VarM11111111112 = r0.m();
                    Modifier modifierF11111111112 = gjf.f(r0, modifier2);
                    r0.i0();
                    boolean z111111112 = z4;
                    if (r0.S) {
                        r0.l(f63Var2);
                    } else {
                        r0.r0();
                    }
                    bjf.j(nrVar11111111111117, r0, js7VarC1111118);
                    bjf.j(nrVar11111111111118, r0, gx8VarM11111111112);
                    ih1.o(iHashCode11111111112, r0, nrVar11111111111119, r0, e43Var1114);
                    bjf.j(nrVar111111111111110, r0, modifierF11111111112);
                    i9 = i8 & 14;
                    if (i9 != 4) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if ((i4 & 14) != 4) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    z12 = z11 | z10;
                    objS = r0.S();
                    Object obj1114 = s43.a;
                    if (z12) {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    } else {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    }
                    ma5 ma5Var1116 = (ma5) objS;
                    if (i9 != 4) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    objS2 = r0.S();
                    if (z13) {
                        ?? r11111119 = r0;
                        q1 q1Var1111116 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r11111119.o0(q1Var1111116);
                        objS2 = q1Var1111116;
                        r13 = r11111119;
                    } else {
                        ?? r111111110 = r0;
                        q1 q1Var1111117 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r111111110.o0(q1Var1111117);
                        objS2 = q1Var1111117;
                        r13 = r111111110;
                    }
                    r6 = r13;
                    mx1.c(ma5Var1116, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z111111112), r13), r6, ((i4 >> 18) & 112) | 3072);
                    r6.q(true);
                    r6.q(true);
                    if (cm2Var2 == null) {
                        r6.e0(-52672787);
                        r6.q(false);
                    } else {
                        r6.e0(-52672787);
                        r6.q(false);
                    }
                    r6.q(true);
                    z3 = z111111112;
                    r5 = r6;
                } else {
                    modifier2 = modifier3;
                }
                am2Var = bm2Var9;
                if (tm2Var.h) {
                    if (am2Var != null) {
                        pi2Var = this.e;
                        if (((nr1) pi2Var.invoke()).a) {
                            z8 = true;
                            if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                            }
                        } else {
                            z8 = true;
                        }
                        zD = false;
                    } else {
                        z8 = true;
                        zD = false;
                    }
                    if (zD) {
                    }
                    if (z6) {
                        dMin = al2.a(d);
                        cm2Var = am2Var;
                    } else if (k()) {
                        s42 s42Var1115 = al2.a;
                        cm2Var = am2Var;
                        double d1118 = d - 100.0d;
                        if (d > 600.0d) {
                            d3 = 456.0d;
                        } else {
                            d3 = 428.0d;
                        }
                        dMin = Math.min(d1118, d3);
                    } else {
                        cm2Var = am2Var;
                        double dA1115 = al2.a(d);
                        if (cm2Var == null) {
                            d2 = 0.0d;
                        } else {
                            d2 = 40.0d;
                        }
                        dMin = dA1115 - d2;
                    }
                    Modifier modifierD1115 = m8b.d(r08Var, 1.0f);
                    if (z7) {
                        w30Var = kjd.b;
                    } else {
                        w30Var = kjd.a;
                    }
                    z1a z1aVarA1115 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                    int iHashCode11111111113 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM11111111113 = qc5Var.m();
                    Modifier modifierF11111111113 = gjf.f(qc5Var, modifierD1115);
                    m43.r.getClass();
                    boolean z111111113 = z14;
                    f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    nr nrVar111111111111111 = l43.f;
                    bjf.j(nrVar111111111111111, qc5Var, z1aVarA1115);
                    nr nrVar111111111111112 = l43.e;
                    bjf.j(nrVar111111111111112, qc5Var, gx8VarM11111111113);
                    Integer numValueOf1115 = Integer.valueOf(iHashCode11111111113);
                    nrVar = l43.g;
                    bjf.j(nrVar, qc5Var, numValueOf1115);
                    e43 e43Var1115 = l43.h;
                    bjf.i(qc5Var, e43Var1115);
                    nrVar2 = l43.d;
                    bjf.j(nrVar2, qc5Var, modifierF11111111113);
                    if (cm2Var != null) {
                        nrVar3 = nrVar;
                        qc5 qc5Var11111110 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var11111110.e0(-53362227);
                        qc5Var11111110.q(false);
                        r0 = qc5Var11111110;
                    } else {
                        nrVar3 = nrVar;
                        qc5 qc5Var11111111 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var11111111.e0(-53362227);
                        qc5Var11111111.q(false);
                        r0 = qc5Var11111111;
                    }
                    Modifier modifierB1115 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                    fs0 fs0Var1115 = mm5.a;
                    js7 js7VarC1111119 = my0.c(fs0Var1115, z9);
                    int iHashCode11111111114 = Long.hashCode(r0.T);
                    gx8 gx8VarM11111111114 = r0.m();
                    Modifier modifierF11111111114 = gjf.f(r0, modifierB1115);
                    r0.i0();
                    if (r0.S) {
                        f63Var2 = f63Var;
                        r0.l(f63Var2);
                    } else {
                        f63Var2 = r24;
                        r0.r0();
                    }
                    bjf.j(nrVar111111111111111, r0, js7VarC1111119);
                    bjf.j(nrVar111111111111112, r0, gx8VarM11111111114);
                    nr nrVar111111111111113 = nrVar3;
                    ih1.o(iHashCode11111111114, r0, nrVar111111111111113, r0, e43Var1115);
                    nr nrVar111111111111114 = nrVar4;
                    bjf.j(nrVar111111111111114, r0, modifierF11111111114);
                    js7 js7VarC11111110 = my0.c(fs0Var1115, false);
                    int iHashCode11111111115 = Long.hashCode(r0.T);
                    gx8 gx8VarM11111111115 = r0.m();
                    Modifier modifierF11111111115 = gjf.f(r0, modifier2);
                    r0.i0();
                    boolean z111111114 = z4;
                    if (r0.S) {
                        r0.l(f63Var2);
                    } else {
                        r0.r0();
                    }
                    bjf.j(nrVar111111111111111, r0, js7VarC11111110);
                    bjf.j(nrVar111111111111112, r0, gx8VarM11111111115);
                    ih1.o(iHashCode11111111115, r0, nrVar111111111111113, r0, e43Var1115);
                    bjf.j(nrVar111111111111114, r0, modifierF11111111115);
                    i9 = i8 & 14;
                    if (i9 != 4) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if ((i4 & 14) != 4) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    z12 = z11 | z10;
                    objS = r0.S();
                    Object obj1115 = s43.a;
                    if (z12) {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    } else {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    }
                    ma5 ma5Var1117 = (ma5) objS;
                    if (i9 != 4) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    objS2 = r0.S();
                    if (z13) {
                        ?? r111111111 = r0;
                        q1 q1Var1111118 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r111111111.o0(q1Var1111118);
                        objS2 = q1Var1111118;
                        r13 = r111111111;
                    } else {
                        ?? r111111112 = r0;
                        q1 q1Var1111119 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r111111112.o0(q1Var1111119);
                        objS2 = q1Var1111119;
                        r13 = r111111112;
                    }
                    r6 = r13;
                    mx1.c(ma5Var1117, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z111111114), r13), r6, ((i4 >> 18) & 112) | 3072);
                    r6.q(true);
                    r6.q(true);
                    if (cm2Var2 == null) {
                        r6.e0(-52672787);
                        r6.q(false);
                    } else {
                        r6.e0(-52672787);
                        r6.q(false);
                    }
                    r6.q(true);
                    z3 = z111111114;
                    r5 = r6;
                } else {
                    z8 = true;
                }
                if (z6) {
                    dMin = al2.a(d);
                    cm2Var = am2Var;
                } else if (k()) {
                    s42 s42Var1116 = al2.a;
                    cm2Var = am2Var;
                    double d1119 = d - 100.0d;
                    if (d > 600.0d) {
                        d3 = 456.0d;
                    } else {
                        d3 = 428.0d;
                    }
                    dMin = Math.min(d1119, d3);
                } else {
                    cm2Var = am2Var;
                    double dA1116 = al2.a(d);
                    if (cm2Var == null) {
                        d2 = 0.0d;
                    } else {
                        d2 = 40.0d;
                    }
                    dMin = dA1116 - d2;
                }
                Modifier modifierD1116 = m8b.d(r08Var, 1.0f);
                if (z7) {
                    w30Var = kjd.b;
                } else {
                    w30Var = kjd.a;
                }
                z1a z1aVarA1116 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                int iHashCode11111111116 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM11111111116 = qc5Var.m();
                Modifier modifierF11111111116 = gjf.f(qc5Var, modifierD1116);
                m43.r.getClass();
                boolean z111111115 = z14;
                f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                nr nrVar111111111111115 = l43.f;
                bjf.j(nrVar111111111111115, qc5Var, z1aVarA1116);
                nr nrVar111111111111116 = l43.e;
                bjf.j(nrVar111111111111116, qc5Var, gx8VarM11111111116);
                Integer numValueOf1116 = Integer.valueOf(iHashCode11111111116);
                nrVar = l43.g;
                bjf.j(nrVar, qc5Var, numValueOf1116);
                e43 e43Var1116 = l43.h;
                bjf.i(qc5Var, e43Var1116);
                nrVar2 = l43.d;
                bjf.j(nrVar2, qc5Var, modifierF11111111116);
                if (cm2Var != null) {
                    nrVar3 = nrVar;
                    qc5 qc5Var11111112 = qc5Var;
                    nrVar4 = nrVar2;
                    r08Var2 = r08Var;
                    z9 = false;
                    r1 = this;
                    cm2Var2 = cm2Var;
                    qc5Var11111112.e0(-53362227);
                    qc5Var11111112.q(false);
                    r0 = qc5Var11111112;
                } else {
                    nrVar3 = nrVar;
                    qc5 qc5Var11111113 = qc5Var;
                    nrVar4 = nrVar2;
                    r08Var2 = r08Var;
                    z9 = false;
                    r1 = this;
                    cm2Var2 = cm2Var;
                    qc5Var11111113.e0(-53362227);
                    qc5Var11111113.q(false);
                    r0 = qc5Var11111113;
                }
                Modifier modifierB1116 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                fs0 fs0Var1116 = mm5.a;
                js7 js7VarC11111111 = my0.c(fs0Var1116, z9);
                int iHashCode11111111117 = Long.hashCode(r0.T);
                gx8 gx8VarM11111111117 = r0.m();
                Modifier modifierF11111111117 = gjf.f(r0, modifierB1116);
                r0.i0();
                if (r0.S) {
                    f63Var2 = f63Var;
                    r0.l(f63Var2);
                } else {
                    f63Var2 = r24;
                    r0.r0();
                }
                bjf.j(nrVar111111111111115, r0, js7VarC11111111);
                bjf.j(nrVar111111111111116, r0, gx8VarM11111111117);
                nr nrVar111111111111117 = nrVar3;
                ih1.o(iHashCode11111111117, r0, nrVar111111111111117, r0, e43Var1116);
                nr nrVar111111111111118 = nrVar4;
                bjf.j(nrVar111111111111118, r0, modifierF11111111117);
                js7 js7VarC11111112 = my0.c(fs0Var1116, false);
                int iHashCode11111111118 = Long.hashCode(r0.T);
                gx8 gx8VarM11111111118 = r0.m();
                Modifier modifierF11111111118 = gjf.f(r0, modifier2);
                r0.i0();
                boolean z111111116 = z4;
                if (r0.S) {
                    r0.l(f63Var2);
                } else {
                    r0.r0();
                }
                bjf.j(nrVar111111111111115, r0, js7VarC11111112);
                bjf.j(nrVar111111111111116, r0, gx8VarM11111111118);
                ih1.o(iHashCode11111111118, r0, nrVar111111111111117, r0, e43Var1116);
                bjf.j(nrVar111111111111118, r0, modifierF11111111118);
                i9 = i8 & 14;
                if (i9 != 4) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if ((i4 & 14) != 4) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                z12 = z11 | z10;
                objS = r0.S();
                Object obj1116 = s43.a;
                if (z12) {
                    objS = new rl2(r1, tm2Var, 1);
                    r0.o0(objS);
                } else {
                    objS = new rl2(r1, tm2Var, 1);
                    r0.o0(objS);
                }
                ma5 ma5Var1118 = (ma5) objS;
                if (i9 != 4) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                objS2 = r0.S();
                if (z13) {
                    ?? r111111113 = r0;
                    q1 q1Var11111110 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                    r111111113.o0(q1Var11111110);
                    objS2 = q1Var11111110;
                    r13 = r111111113;
                } else {
                    ?? r111111114 = r0;
                    q1 q1Var11111111 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                    r111111114.o0(q1Var11111111);
                    objS2 = q1Var11111111;
                    r13 = r111111114;
                }
                r6 = r13;
                mx1.c(ma5Var1118, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z111111116), r13), r6, ((i4 >> 18) & 112) | 3072);
                r6.q(true);
                r6.q(true);
                if (cm2Var2 == null) {
                    r6.e0(-52672787);
                    r6.q(false);
                } else {
                    r6.e0(-52672787);
                    r6.q(false);
                }
                r6.q(true);
                z3 = z111111116;
                r5 = r6;
            } else {
                qc5Var.Y();
                modifier2 = modifier;
                z3 = z;
                r5 = qc5Var;
            }
            sm9VarU = r5.u();
            if (sm9VarU != null) {
                sm9VarU.d = new bb5() { // from class: tl2
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj1117, Object obj1118) {
                        ((Integer) obj1118).getClass();
                        int iH = bc3.h(i | 1);
                        this.a.e(tm2Var, d, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, modifier2, z3, (Composer) obj1117, iH, i2);
                        return iic.a;
                    }
                };
            }
        }
        i4 |= 805306368;
        if (qc5Var.i(this)) {
            i7 = 4;
        } else {
            i7 = 2;
        }
        i8 = 8 | i7;
        if ((i4 & 306783379) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (qc5Var.V(i4 & 1, z2)) {
            r08Var = r08.b;
            if (i10 != 0) {
                modifier3 = r08Var;
            } else {
                modifier3 = modifier;
            }
            if (i5 != 0) {
                z4 = false;
            } else {
                z4 = z;
            }
            z5 = sm2Var instanceof rm2;
            if (z5) {
                if (k()) {
                    z6 = z5;
                    if (rg6.d(tm2Var.b(), "assistant")) {
                    }
                    m92Var = this.a.a.g().c;
                    bm2 bm2Var10 = null;
                    if (m92Var != null) {
                        modifier2 = modifier3;
                        if (!m92Var.b()) {
                        }
                        if (tm2Var.h) {
                            if (am2Var != null) {
                                pi2Var = this.e;
                                if (((nr1) pi2Var.invoke()).a) {
                                    z8 = true;
                                    if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                        zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                                    }
                                } else {
                                    z8 = true;
                                }
                                zD = false;
                            } else {
                                z8 = true;
                                zD = false;
                            }
                            if (zD) {
                            }
                            if (z6) {
                                dMin = al2.a(d);
                                cm2Var = am2Var;
                            } else if (k()) {
                                s42 s42Var1117 = al2.a;
                                cm2Var = am2Var;
                                double d11110 = d - 100.0d;
                                if (d > 600.0d) {
                                    d3 = 456.0d;
                                } else {
                                    d3 = 428.0d;
                                }
                                dMin = Math.min(d11110, d3);
                            } else {
                                cm2Var = am2Var;
                                double dA1117 = al2.a(d);
                                if (cm2Var == null) {
                                    d2 = 0.0d;
                                } else {
                                    d2 = 40.0d;
                                }
                                dMin = dA1117 - d2;
                            }
                            Modifier modifierD1117 = m8b.d(r08Var, 1.0f);
                            if (z7) {
                                w30Var = kjd.b;
                            } else {
                                w30Var = kjd.a;
                            }
                            z1a z1aVarA1117 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                            int iHashCode11111111119 = Long.hashCode(qc5Var.T);
                            gx8 gx8VarM11111111119 = qc5Var.m();
                            Modifier modifierF11111111119 = gjf.f(qc5Var, modifierD1117);
                            m43.r.getClass();
                            boolean z111111117 = z14;
                            f63Var = l43.b;
                            qc5Var.i0();
                            if (qc5Var.S) {
                                qc5Var.l(f63Var);
                            } else {
                                qc5Var.r0();
                            }
                            nr nrVar111111111111119 = l43.f;
                            bjf.j(nrVar111111111111119, qc5Var, z1aVarA1117);
                            nr nrVar1111111111111110 = l43.e;
                            bjf.j(nrVar1111111111111110, qc5Var, gx8VarM11111111119);
                            Integer numValueOf1117 = Integer.valueOf(iHashCode11111111119);
                            nrVar = l43.g;
                            bjf.j(nrVar, qc5Var, numValueOf1117);
                            e43 e43Var1117 = l43.h;
                            bjf.i(qc5Var, e43Var1117);
                            nrVar2 = l43.d;
                            bjf.j(nrVar2, qc5Var, modifierF11111111119);
                            if (cm2Var != null) {
                                nrVar3 = nrVar;
                                qc5 qc5Var11111114 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var11111114.e0(-53362227);
                                qc5Var11111114.q(false);
                                r0 = qc5Var11111114;
                            } else {
                                nrVar3 = nrVar;
                                qc5 qc5Var11111115 = qc5Var;
                                nrVar4 = nrVar2;
                                r08Var2 = r08Var;
                                z9 = false;
                                r1 = this;
                                cm2Var2 = cm2Var;
                                qc5Var11111115.e0(-53362227);
                                qc5Var11111115.q(false);
                                r0 = qc5Var11111115;
                            }
                            Modifier modifierB1117 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                            fs0 fs0Var1117 = mm5.a;
                            js7 js7VarC11111113 = my0.c(fs0Var1117, z9);
                            int iHashCode111111111110 = Long.hashCode(r0.T);
                            gx8 gx8VarM111111111110 = r0.m();
                            Modifier modifierF111111111110 = gjf.f(r0, modifierB1117);
                            r0.i0();
                            if (r0.S) {
                                f63Var2 = f63Var;
                                r0.l(f63Var2);
                            } else {
                                f63Var2 = r24;
                                r0.r0();
                            }
                            bjf.j(nrVar111111111111119, r0, js7VarC11111113);
                            bjf.j(nrVar1111111111111110, r0, gx8VarM111111111110);
                            nr nrVar1111111111111111 = nrVar3;
                            ih1.o(iHashCode111111111110, r0, nrVar1111111111111111, r0, e43Var1117);
                            nr nrVar1111111111111112 = nrVar4;
                            bjf.j(nrVar1111111111111112, r0, modifierF111111111110);
                            js7 js7VarC11111114 = my0.c(fs0Var1117, false);
                            int iHashCode111111111111 = Long.hashCode(r0.T);
                            gx8 gx8VarM111111111111 = r0.m();
                            Modifier modifierF111111111111 = gjf.f(r0, modifier2);
                            r0.i0();
                            boolean z111111118 = z4;
                            if (r0.S) {
                                r0.l(f63Var2);
                            } else {
                                r0.r0();
                            }
                            bjf.j(nrVar111111111111119, r0, js7VarC11111114);
                            bjf.j(nrVar1111111111111110, r0, gx8VarM111111111111);
                            ih1.o(iHashCode111111111111, r0, nrVar1111111111111111, r0, e43Var1117);
                            bjf.j(nrVar1111111111111112, r0, modifierF111111111111);
                            i9 = i8 & 14;
                            if (i9 != 4) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if ((i4 & 14) != 4) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            z12 = z11 | z10;
                            objS = r0.S();
                            Object obj1117 = s43.a;
                            if (z12) {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            } else {
                                objS = new rl2(r1, tm2Var, 1);
                                r0.o0(objS);
                            }
                            ma5 ma5Var1119 = (ma5) objS;
                            if (i9 != 4) {
                                z13 = true;
                            } else {
                                z13 = true;
                            }
                            objS2 = r0.S();
                            if (z13) {
                                ?? r111111115 = r0;
                                q1 q1Var11111112 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r111111115.o0(q1Var11111112);
                                objS2 = q1Var11111112;
                                r13 = r111111115;
                            } else {
                                ?? r111111116 = r0;
                                q1 q1Var11111113 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                                r111111116.o0(q1Var11111113);
                                objS2 = q1Var11111113;
                                r13 = r111111116;
                            }
                            r6 = r13;
                            mx1.c(ma5Var1119, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z111111118), r13), r6, ((i4 >> 18) & 112) | 3072);
                            r6.q(true);
                            r6.q(true);
                            if (cm2Var2 == null) {
                                r6.e0(-52672787);
                                r6.q(false);
                            } else {
                                r6.e0(-52672787);
                                r6.q(false);
                            }
                            r6.q(true);
                            z3 = z111111118;
                            r5 = r6;
                        } else {
                            z8 = true;
                        }
                        if (z6) {
                            dMin = al2.a(d);
                            cm2Var = am2Var;
                        } else if (k()) {
                            s42 s42Var1118 = al2.a;
                            cm2Var = am2Var;
                            double d11111 = d - 100.0d;
                            if (d > 600.0d) {
                                d3 = 456.0d;
                            } else {
                                d3 = 428.0d;
                            }
                            dMin = Math.min(d11111, d3);
                        } else {
                            cm2Var = am2Var;
                            double dA1118 = al2.a(d);
                            if (cm2Var == null) {
                                d2 = 0.0d;
                            } else {
                                d2 = 40.0d;
                            }
                            dMin = dA1118 - d2;
                        }
                        Modifier modifierD1118 = m8b.d(r08Var, 1.0f);
                        if (z7) {
                            w30Var = kjd.b;
                        } else {
                            w30Var = kjd.a;
                        }
                        z1a z1aVarA1118 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                        int iHashCode111111111112 = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM111111111112 = qc5Var.m();
                        Modifier modifierF111111111112 = gjf.f(qc5Var, modifierD1118);
                        m43.r.getClass();
                        boolean z111111119 = z14;
                        f63Var = l43.b;
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(f63Var);
                        } else {
                            qc5Var.r0();
                        }
                        nr nrVar1111111111111113 = l43.f;
                        bjf.j(nrVar1111111111111113, qc5Var, z1aVarA1118);
                        nr nrVar1111111111111114 = l43.e;
                        bjf.j(nrVar1111111111111114, qc5Var, gx8VarM111111111112);
                        Integer numValueOf1118 = Integer.valueOf(iHashCode111111111112);
                        nrVar = l43.g;
                        bjf.j(nrVar, qc5Var, numValueOf1118);
                        e43 e43Var1118 = l43.h;
                        bjf.i(qc5Var, e43Var1118);
                        nrVar2 = l43.d;
                        bjf.j(nrVar2, qc5Var, modifierF111111111112);
                        if (cm2Var != null) {
                            nrVar3 = nrVar;
                            qc5 qc5Var11111116 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var11111116.e0(-53362227);
                            qc5Var11111116.q(false);
                            r0 = qc5Var11111116;
                        } else {
                            nrVar3 = nrVar;
                            qc5 qc5Var11111117 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var11111117.e0(-53362227);
                            qc5Var11111117.q(false);
                            r0 = qc5Var11111117;
                        }
                        Modifier modifierB1118 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                        fs0 fs0Var1118 = mm5.a;
                        js7 js7VarC11111115 = my0.c(fs0Var1118, z9);
                        int iHashCode111111111113 = Long.hashCode(r0.T);
                        gx8 gx8VarM111111111113 = r0.m();
                        Modifier modifierF111111111113 = gjf.f(r0, modifierB1118);
                        r0.i0();
                        if (r0.S) {
                            f63Var2 = f63Var;
                            r0.l(f63Var2);
                        } else {
                            f63Var2 = r24;
                            r0.r0();
                        }
                        bjf.j(nrVar1111111111111113, r0, js7VarC11111115);
                        bjf.j(nrVar1111111111111114, r0, gx8VarM111111111113);
                        nr nrVar1111111111111115 = nrVar3;
                        ih1.o(iHashCode111111111113, r0, nrVar1111111111111115, r0, e43Var1118);
                        nr nrVar1111111111111116 = nrVar4;
                        bjf.j(nrVar1111111111111116, r0, modifierF111111111113);
                        js7 js7VarC11111116 = my0.c(fs0Var1118, false);
                        int iHashCode111111111114 = Long.hashCode(r0.T);
                        gx8 gx8VarM111111111114 = r0.m();
                        Modifier modifierF111111111114 = gjf.f(r0, modifier2);
                        r0.i0();
                        boolean z1111111110 = z4;
                        if (r0.S) {
                            r0.l(f63Var2);
                        } else {
                            r0.r0();
                        }
                        bjf.j(nrVar1111111111111113, r0, js7VarC11111116);
                        bjf.j(nrVar1111111111111114, r0, gx8VarM111111111114);
                        ih1.o(iHashCode111111111114, r0, nrVar1111111111111115, r0, e43Var1118);
                        bjf.j(nrVar1111111111111116, r0, modifierF111111111114);
                        i9 = i8 & 14;
                        if (i9 != 4) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if ((i4 & 14) != 4) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        z12 = z11 | z10;
                        objS = r0.S();
                        Object obj1118 = s43.a;
                        if (z12) {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        } else {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        }
                        ma5 ma5Var11110 = (ma5) objS;
                        if (i9 != 4) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        objS2 = r0.S();
                        if (z13) {
                            ?? r111111117 = r0;
                            q1 q1Var11111114 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r111111117.o0(q1Var11111114);
                            objS2 = q1Var11111114;
                            r13 = r111111117;
                        } else {
                            ?? r111111118 = r0;
                            q1 q1Var11111115 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r111111118.o0(q1Var11111115);
                            objS2 = q1Var11111115;
                            r13 = r111111118;
                        }
                        r6 = r13;
                        mx1.c(ma5Var11110, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z1111111110), r13), r6, ((i4 >> 18) & 112) | 3072);
                        r6.q(true);
                        r6.q(true);
                        if (cm2Var2 == null) {
                            r6.e0(-52672787);
                            r6.q(false);
                        } else {
                            r6.e0(-52672787);
                            r6.q(false);
                        }
                        r6.q(true);
                        z3 = z1111111110;
                        r5 = r6;
                    } else {
                        modifier2 = modifier3;
                    }
                    am2Var = bm2Var10;
                    if (tm2Var.h) {
                        if (am2Var != null) {
                            pi2Var = this.e;
                            if (((nr1) pi2Var.invoke()).a) {
                                z8 = true;
                                if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                    zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                                }
                            } else {
                                z8 = true;
                            }
                            zD = false;
                        } else {
                            z8 = true;
                            zD = false;
                        }
                        if (zD) {
                        }
                        if (z6) {
                            dMin = al2.a(d);
                            cm2Var = am2Var;
                        } else if (k()) {
                            s42 s42Var1119 = al2.a;
                            cm2Var = am2Var;
                            double d11112 = d - 100.0d;
                            if (d > 600.0d) {
                                d3 = 456.0d;
                            } else {
                                d3 = 428.0d;
                            }
                            dMin = Math.min(d11112, d3);
                        } else {
                            cm2Var = am2Var;
                            double dA1119 = al2.a(d);
                            if (cm2Var == null) {
                                d2 = 0.0d;
                            } else {
                                d2 = 40.0d;
                            }
                            dMin = dA1119 - d2;
                        }
                        Modifier modifierD1119 = m8b.d(r08Var, 1.0f);
                        if (z7) {
                            w30Var = kjd.b;
                        } else {
                            w30Var = kjd.a;
                        }
                        z1a z1aVarA1119 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                        int iHashCode111111111115 = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM111111111115 = qc5Var.m();
                        Modifier modifierF111111111115 = gjf.f(qc5Var, modifierD1119);
                        m43.r.getClass();
                        boolean z1111111111 = z14;
                        f63Var = l43.b;
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(f63Var);
                        } else {
                            qc5Var.r0();
                        }
                        nr nrVar1111111111111117 = l43.f;
                        bjf.j(nrVar1111111111111117, qc5Var, z1aVarA1119);
                        nr nrVar1111111111111118 = l43.e;
                        bjf.j(nrVar1111111111111118, qc5Var, gx8VarM111111111115);
                        Integer numValueOf1119 = Integer.valueOf(iHashCode111111111115);
                        nrVar = l43.g;
                        bjf.j(nrVar, qc5Var, numValueOf1119);
                        e43 e43Var1119 = l43.h;
                        bjf.i(qc5Var, e43Var1119);
                        nrVar2 = l43.d;
                        bjf.j(nrVar2, qc5Var, modifierF111111111115);
                        if (cm2Var != null) {
                            nrVar3 = nrVar;
                            qc5 qc5Var11111118 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var11111118.e0(-53362227);
                            qc5Var11111118.q(false);
                            r0 = qc5Var11111118;
                        } else {
                            nrVar3 = nrVar;
                            qc5 qc5Var11111119 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var11111119.e0(-53362227);
                            qc5Var11111119.q(false);
                            r0 = qc5Var11111119;
                        }
                        Modifier modifierB1119 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                        fs0 fs0Var1119 = mm5.a;
                        js7 js7VarC11111117 = my0.c(fs0Var1119, z9);
                        int iHashCode111111111116 = Long.hashCode(r0.T);
                        gx8 gx8VarM111111111116 = r0.m();
                        Modifier modifierF111111111116 = gjf.f(r0, modifierB1119);
                        r0.i0();
                        if (r0.S) {
                            f63Var2 = f63Var;
                            r0.l(f63Var2);
                        } else {
                            f63Var2 = r24;
                            r0.r0();
                        }
                        bjf.j(nrVar1111111111111117, r0, js7VarC11111117);
                        bjf.j(nrVar1111111111111118, r0, gx8VarM111111111116);
                        nr nrVar1111111111111119 = nrVar3;
                        ih1.o(iHashCode111111111116, r0, nrVar1111111111111119, r0, e43Var1119);
                        nr nrVar11111111111111110 = nrVar4;
                        bjf.j(nrVar11111111111111110, r0, modifierF111111111116);
                        js7 js7VarC11111118 = my0.c(fs0Var1119, false);
                        int iHashCode111111111117 = Long.hashCode(r0.T);
                        gx8 gx8VarM111111111117 = r0.m();
                        Modifier modifierF111111111117 = gjf.f(r0, modifier2);
                        r0.i0();
                        boolean z1111111112 = z4;
                        if (r0.S) {
                            r0.l(f63Var2);
                        } else {
                            r0.r0();
                        }
                        bjf.j(nrVar1111111111111117, r0, js7VarC11111118);
                        bjf.j(nrVar1111111111111118, r0, gx8VarM111111111117);
                        ih1.o(iHashCode111111111117, r0, nrVar1111111111111119, r0, e43Var1119);
                        bjf.j(nrVar11111111111111110, r0, modifierF111111111117);
                        i9 = i8 & 14;
                        if (i9 != 4) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if ((i4 & 14) != 4) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        z12 = z11 | z10;
                        objS = r0.S();
                        Object obj1119 = s43.a;
                        if (z12) {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        } else {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        }
                        ma5 ma5Var11111 = (ma5) objS;
                        if (i9 != 4) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        objS2 = r0.S();
                        if (z13) {
                            ?? r111111119 = r0;
                            q1 q1Var11111116 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r111111119.o0(q1Var11111116);
                            objS2 = q1Var11111116;
                            r13 = r111111119;
                        } else {
                            ?? r1111111110 = r0;
                            q1 q1Var11111117 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r1111111110.o0(q1Var11111117);
                            objS2 = q1Var11111117;
                            r13 = r1111111110;
                        }
                        r6 = r13;
                        mx1.c(ma5Var11111, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z1111111112), r13), r6, ((i4 >> 18) & 112) | 3072);
                        r6.q(true);
                        r6.q(true);
                        if (cm2Var2 == null) {
                            r6.e0(-52672787);
                            r6.q(false);
                        } else {
                            r6.e0(-52672787);
                            r6.q(false);
                        }
                        r6.q(true);
                        z3 = z1111111112;
                        r5 = r6;
                    } else {
                        z8 = true;
                    }
                    if (z6) {
                        dMin = al2.a(d);
                        cm2Var = am2Var;
                    } else if (k()) {
                        s42 s42Var11110 = al2.a;
                        cm2Var = am2Var;
                        double d11113 = d - 100.0d;
                        if (d > 600.0d) {
                            d3 = 456.0d;
                        } else {
                            d3 = 428.0d;
                        }
                        dMin = Math.min(d11113, d3);
                    } else {
                        cm2Var = am2Var;
                        double dA11110 = al2.a(d);
                        if (cm2Var == null) {
                            d2 = 0.0d;
                        } else {
                            d2 = 40.0d;
                        }
                        dMin = dA11110 - d2;
                    }
                    Modifier modifierD11110 = m8b.d(r08Var, 1.0f);
                    if (z7) {
                        w30Var = kjd.b;
                    } else {
                        w30Var = kjd.a;
                    }
                    z1a z1aVarA11110 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                    int iHashCode111111111118 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM111111111118 = qc5Var.m();
                    Modifier modifierF111111111118 = gjf.f(qc5Var, modifierD11110);
                    m43.r.getClass();
                    boolean z1111111113 = z14;
                    f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    nr nrVar11111111111111111 = l43.f;
                    bjf.j(nrVar11111111111111111, qc5Var, z1aVarA11110);
                    nr nrVar11111111111111112 = l43.e;
                    bjf.j(nrVar11111111111111112, qc5Var, gx8VarM111111111118);
                    Integer numValueOf11110 = Integer.valueOf(iHashCode111111111118);
                    nrVar = l43.g;
                    bjf.j(nrVar, qc5Var, numValueOf11110);
                    e43 e43Var11110 = l43.h;
                    bjf.i(qc5Var, e43Var11110);
                    nrVar2 = l43.d;
                    bjf.j(nrVar2, qc5Var, modifierF111111111118);
                    if (cm2Var != null) {
                        nrVar3 = nrVar;
                        qc5 qc5Var111111110 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var111111110.e0(-53362227);
                        qc5Var111111110.q(false);
                        r0 = qc5Var111111110;
                    } else {
                        nrVar3 = nrVar;
                        qc5 qc5Var111111111 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var111111111.e0(-53362227);
                        qc5Var111111111.q(false);
                        r0 = qc5Var111111111;
                    }
                    Modifier modifierB11110 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                    fs0 fs0Var11110 = mm5.a;
                    js7 js7VarC11111119 = my0.c(fs0Var11110, z9);
                    int iHashCode111111111119 = Long.hashCode(r0.T);
                    gx8 gx8VarM111111111119 = r0.m();
                    Modifier modifierF111111111119 = gjf.f(r0, modifierB11110);
                    r0.i0();
                    if (r0.S) {
                        f63Var2 = f63Var;
                        r0.l(f63Var2);
                    } else {
                        f63Var2 = r24;
                        r0.r0();
                    }
                    bjf.j(nrVar11111111111111111, r0, js7VarC11111119);
                    bjf.j(nrVar11111111111111112, r0, gx8VarM111111111119);
                    nr nrVar11111111111111113 = nrVar3;
                    ih1.o(iHashCode111111111119, r0, nrVar11111111111111113, r0, e43Var11110);
                    nr nrVar11111111111111114 = nrVar4;
                    bjf.j(nrVar11111111111111114, r0, modifierF111111111119);
                    js7 js7VarC111111110 = my0.c(fs0Var11110, false);
                    int iHashCode1111111111110 = Long.hashCode(r0.T);
                    gx8 gx8VarM1111111111110 = r0.m();
                    Modifier modifierF1111111111110 = gjf.f(r0, modifier2);
                    r0.i0();
                    boolean z1111111114 = z4;
                    if (r0.S) {
                        r0.l(f63Var2);
                    } else {
                        r0.r0();
                    }
                    bjf.j(nrVar11111111111111111, r0, js7VarC111111110);
                    bjf.j(nrVar11111111111111112, r0, gx8VarM1111111111110);
                    ih1.o(iHashCode1111111111110, r0, nrVar11111111111111113, r0, e43Var11110);
                    bjf.j(nrVar11111111111111114, r0, modifierF1111111111110);
                    i9 = i8 & 14;
                    if (i9 != 4) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if ((i4 & 14) != 4) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    z12 = z11 | z10;
                    objS = r0.S();
                    Object obj11110 = s43.a;
                    if (z12) {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    } else {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    }
                    ma5 ma5Var11112 = (ma5) objS;
                    if (i9 != 4) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    objS2 = r0.S();
                    if (z13) {
                        ?? r1111111111 = r0;
                        q1 q1Var11111118 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r1111111111.o0(q1Var11111118);
                        objS2 = q1Var11111118;
                        r13 = r1111111111;
                    } else {
                        ?? r1111111112 = r0;
                        q1 q1Var11111119 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r1111111112.o0(q1Var11111119);
                        objS2 = q1Var11111119;
                        r13 = r1111111112;
                    }
                    r6 = r13;
                    mx1.c(ma5Var11112, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z1111111114), r13), r6, ((i4 >> 18) & 112) | 3072);
                    r6.q(true);
                    r6.q(true);
                    if (cm2Var2 == null) {
                        r6.e0(-52672787);
                        r6.q(false);
                    } else {
                        r6.e0(-52672787);
                        r6.q(false);
                    }
                    r6.q(true);
                    z3 = z1111111114;
                    r5 = r6;
                } else {
                    z6 = z5;
                }
                z7 = false;
                m92Var = this.a.a.g().c;
                bm2 bm2Var11 = null;
                if (m92Var != null) {
                    modifier2 = modifier3;
                    if (!m92Var.b()) {
                    }
                    if (tm2Var.h) {
                        if (am2Var != null) {
                            pi2Var = this.e;
                            if (((nr1) pi2Var.invoke()).a) {
                                z8 = true;
                                if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                    zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                                }
                            } else {
                                z8 = true;
                            }
                            zD = false;
                        } else {
                            z8 = true;
                            zD = false;
                        }
                        if (zD) {
                        }
                        if (z6) {
                            dMin = al2.a(d);
                            cm2Var = am2Var;
                        } else if (k()) {
                            s42 s42Var11111 = al2.a;
                            cm2Var = am2Var;
                            double d11114 = d - 100.0d;
                            if (d > 600.0d) {
                                d3 = 456.0d;
                            } else {
                                d3 = 428.0d;
                            }
                            dMin = Math.min(d11114, d3);
                        } else {
                            cm2Var = am2Var;
                            double dA11111 = al2.a(d);
                            if (cm2Var == null) {
                                d2 = 0.0d;
                            } else {
                                d2 = 40.0d;
                            }
                            dMin = dA11111 - d2;
                        }
                        Modifier modifierD11111 = m8b.d(r08Var, 1.0f);
                        if (z7) {
                            w30Var = kjd.b;
                        } else {
                            w30Var = kjd.a;
                        }
                        z1a z1aVarA11111 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                        int iHashCode1111111111111 = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM1111111111111 = qc5Var.m();
                        Modifier modifierF1111111111111 = gjf.f(qc5Var, modifierD11111);
                        m43.r.getClass();
                        boolean z1111111115 = z14;
                        f63Var = l43.b;
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(f63Var);
                        } else {
                            qc5Var.r0();
                        }
                        nr nrVar11111111111111115 = l43.f;
                        bjf.j(nrVar11111111111111115, qc5Var, z1aVarA11111);
                        nr nrVar11111111111111116 = l43.e;
                        bjf.j(nrVar11111111111111116, qc5Var, gx8VarM1111111111111);
                        Integer numValueOf11111 = Integer.valueOf(iHashCode1111111111111);
                        nrVar = l43.g;
                        bjf.j(nrVar, qc5Var, numValueOf11111);
                        e43 e43Var11111 = l43.h;
                        bjf.i(qc5Var, e43Var11111);
                        nrVar2 = l43.d;
                        bjf.j(nrVar2, qc5Var, modifierF1111111111111);
                        if (cm2Var != null) {
                            nrVar3 = nrVar;
                            qc5 qc5Var111111112 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var111111112.e0(-53362227);
                            qc5Var111111112.q(false);
                            r0 = qc5Var111111112;
                        } else {
                            nrVar3 = nrVar;
                            qc5 qc5Var111111113 = qc5Var;
                            nrVar4 = nrVar2;
                            r08Var2 = r08Var;
                            z9 = false;
                            r1 = this;
                            cm2Var2 = cm2Var;
                            qc5Var111111113.e0(-53362227);
                            qc5Var111111113.q(false);
                            r0 = qc5Var111111113;
                        }
                        Modifier modifierB11111 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                        fs0 fs0Var11111 = mm5.a;
                        js7 js7VarC111111111 = my0.c(fs0Var11111, z9);
                        int iHashCode1111111111112 = Long.hashCode(r0.T);
                        gx8 gx8VarM1111111111112 = r0.m();
                        Modifier modifierF1111111111112 = gjf.f(r0, modifierB11111);
                        r0.i0();
                        if (r0.S) {
                            f63Var2 = f63Var;
                            r0.l(f63Var2);
                        } else {
                            f63Var2 = r24;
                            r0.r0();
                        }
                        bjf.j(nrVar11111111111111115, r0, js7VarC111111111);
                        bjf.j(nrVar11111111111111116, r0, gx8VarM1111111111112);
                        nr nrVar11111111111111117 = nrVar3;
                        ih1.o(iHashCode1111111111112, r0, nrVar11111111111111117, r0, e43Var11111);
                        nr nrVar11111111111111118 = nrVar4;
                        bjf.j(nrVar11111111111111118, r0, modifierF1111111111112);
                        js7 js7VarC111111112 = my0.c(fs0Var11111, false);
                        int iHashCode1111111111113 = Long.hashCode(r0.T);
                        gx8 gx8VarM1111111111113 = r0.m();
                        Modifier modifierF1111111111113 = gjf.f(r0, modifier2);
                        r0.i0();
                        boolean z1111111116 = z4;
                        if (r0.S) {
                            r0.l(f63Var2);
                        } else {
                            r0.r0();
                        }
                        bjf.j(nrVar11111111111111115, r0, js7VarC111111112);
                        bjf.j(nrVar11111111111111116, r0, gx8VarM1111111111113);
                        ih1.o(iHashCode1111111111113, r0, nrVar11111111111111117, r0, e43Var11111);
                        bjf.j(nrVar11111111111111118, r0, modifierF1111111111113);
                        i9 = i8 & 14;
                        if (i9 != 4) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if ((i4 & 14) != 4) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        z12 = z11 | z10;
                        objS = r0.S();
                        Object obj11111 = s43.a;
                        if (z12) {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        } else {
                            objS = new rl2(r1, tm2Var, 1);
                            r0.o0(objS);
                        }
                        ma5 ma5Var11113 = (ma5) objS;
                        if (i9 != 4) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        objS2 = r0.S();
                        if (z13) {
                            ?? r1111111113 = r0;
                            q1 q1Var111111110 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r1111111113.o0(q1Var111111110);
                            objS2 = q1Var111111110;
                            r13 = r1111111113;
                        } else {
                            ?? r1111111114 = r0;
                            q1 q1Var111111111 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                            r1111111114.o0(q1Var111111111);
                            objS2 = q1Var111111111;
                            r13 = r1111111114;
                        }
                        r6 = r13;
                        mx1.c(ma5Var11113, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z1111111116), r13), r6, ((i4 >> 18) & 112) | 3072);
                        r6.q(true);
                        r6.q(true);
                        if (cm2Var2 == null) {
                            r6.e0(-52672787);
                            r6.q(false);
                        } else {
                            r6.e0(-52672787);
                            r6.q(false);
                        }
                        r6.q(true);
                        z3 = z1111111116;
                        r5 = r6;
                    } else {
                        z8 = true;
                    }
                    if (z6) {
                        dMin = al2.a(d);
                        cm2Var = am2Var;
                    } else if (k()) {
                        s42 s42Var11112 = al2.a;
                        cm2Var = am2Var;
                        double d11115 = d - 100.0d;
                        if (d > 600.0d) {
                            d3 = 456.0d;
                        } else {
                            d3 = 428.0d;
                        }
                        dMin = Math.min(d11115, d3);
                    } else {
                        cm2Var = am2Var;
                        double dA11112 = al2.a(d);
                        if (cm2Var == null) {
                            d2 = 0.0d;
                        } else {
                            d2 = 40.0d;
                        }
                        dMin = dA11112 - d2;
                    }
                    Modifier modifierD11112 = m8b.d(r08Var, 1.0f);
                    if (z7) {
                        w30Var = kjd.b;
                    } else {
                        w30Var = kjd.a;
                    }
                    z1a z1aVarA11112 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                    int iHashCode1111111111114 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM1111111111114 = qc5Var.m();
                    Modifier modifierF1111111111114 = gjf.f(qc5Var, modifierD11112);
                    m43.r.getClass();
                    boolean z1111111117 = z14;
                    f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    nr nrVar11111111111111119 = l43.f;
                    bjf.j(nrVar11111111111111119, qc5Var, z1aVarA11112);
                    nr nrVar111111111111111110 = l43.e;
                    bjf.j(nrVar111111111111111110, qc5Var, gx8VarM1111111111114);
                    Integer numValueOf11112 = Integer.valueOf(iHashCode1111111111114);
                    nrVar = l43.g;
                    bjf.j(nrVar, qc5Var, numValueOf11112);
                    e43 e43Var11112 = l43.h;
                    bjf.i(qc5Var, e43Var11112);
                    nrVar2 = l43.d;
                    bjf.j(nrVar2, qc5Var, modifierF1111111111114);
                    if (cm2Var != null) {
                        nrVar3 = nrVar;
                        qc5 qc5Var111111114 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var111111114.e0(-53362227);
                        qc5Var111111114.q(false);
                        r0 = qc5Var111111114;
                    } else {
                        nrVar3 = nrVar;
                        qc5 qc5Var111111115 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var111111115.e0(-53362227);
                        qc5Var111111115.q(false);
                        r0 = qc5Var111111115;
                    }
                    Modifier modifierB11112 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                    fs0 fs0Var11112 = mm5.a;
                    js7 js7VarC111111113 = my0.c(fs0Var11112, z9);
                    int iHashCode1111111111115 = Long.hashCode(r0.T);
                    gx8 gx8VarM1111111111115 = r0.m();
                    Modifier modifierF1111111111115 = gjf.f(r0, modifierB11112);
                    r0.i0();
                    if (r0.S) {
                        f63Var2 = f63Var;
                        r0.l(f63Var2);
                    } else {
                        f63Var2 = r24;
                        r0.r0();
                    }
                    bjf.j(nrVar11111111111111119, r0, js7VarC111111113);
                    bjf.j(nrVar111111111111111110, r0, gx8VarM1111111111115);
                    nr nrVar111111111111111111 = nrVar3;
                    ih1.o(iHashCode1111111111115, r0, nrVar111111111111111111, r0, e43Var11112);
                    nr nrVar111111111111111112 = nrVar4;
                    bjf.j(nrVar111111111111111112, r0, modifierF1111111111115);
                    js7 js7VarC111111114 = my0.c(fs0Var11112, false);
                    int iHashCode1111111111116 = Long.hashCode(r0.T);
                    gx8 gx8VarM1111111111116 = r0.m();
                    Modifier modifierF1111111111116 = gjf.f(r0, modifier2);
                    r0.i0();
                    boolean z1111111118 = z4;
                    if (r0.S) {
                        r0.l(f63Var2);
                    } else {
                        r0.r0();
                    }
                    bjf.j(nrVar11111111111111119, r0, js7VarC111111114);
                    bjf.j(nrVar111111111111111110, r0, gx8VarM1111111111116);
                    ih1.o(iHashCode1111111111116, r0, nrVar111111111111111111, r0, e43Var11112);
                    bjf.j(nrVar111111111111111112, r0, modifierF1111111111116);
                    i9 = i8 & 14;
                    if (i9 != 4) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if ((i4 & 14) != 4) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    z12 = z11 | z10;
                    objS = r0.S();
                    Object obj11112 = s43.a;
                    if (z12) {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    } else {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    }
                    ma5 ma5Var11114 = (ma5) objS;
                    if (i9 != 4) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    objS2 = r0.S();
                    if (z13) {
                        ?? r1111111115 = r0;
                        q1 q1Var111111112 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r1111111115.o0(q1Var111111112);
                        objS2 = q1Var111111112;
                        r13 = r1111111115;
                    } else {
                        ?? r1111111116 = r0;
                        q1 q1Var111111113 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r1111111116.o0(q1Var111111113);
                        objS2 = q1Var111111113;
                        r13 = r1111111116;
                    }
                    r6 = r13;
                    mx1.c(ma5Var11114, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z1111111118), r13), r6, ((i4 >> 18) & 112) | 3072);
                    r6.q(true);
                    r6.q(true);
                    if (cm2Var2 == null) {
                        r6.e0(-52672787);
                        r6.q(false);
                    } else {
                        r6.e0(-52672787);
                        r6.q(false);
                    }
                    r6.q(true);
                    z3 = z1111111118;
                    r5 = r6;
                } else {
                    modifier2 = modifier3;
                }
                am2Var = bm2Var11;
                if (tm2Var.h) {
                    if (am2Var != null) {
                        pi2Var = this.e;
                        if (((nr1) pi2Var.invoke()).a) {
                            z8 = true;
                            if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                            }
                        } else {
                            z8 = true;
                        }
                        zD = false;
                    } else {
                        z8 = true;
                        zD = false;
                    }
                    if (zD) {
                    }
                    if (z6) {
                        dMin = al2.a(d);
                        cm2Var = am2Var;
                    } else if (k()) {
                        s42 s42Var11113 = al2.a;
                        cm2Var = am2Var;
                        double d11116 = d - 100.0d;
                        if (d > 600.0d) {
                            d3 = 456.0d;
                        } else {
                            d3 = 428.0d;
                        }
                        dMin = Math.min(d11116, d3);
                    } else {
                        cm2Var = am2Var;
                        double dA11113 = al2.a(d);
                        if (cm2Var == null) {
                            d2 = 0.0d;
                        } else {
                            d2 = 40.0d;
                        }
                        dMin = dA11113 - d2;
                    }
                    Modifier modifierD11113 = m8b.d(r08Var, 1.0f);
                    if (z7) {
                        w30Var = kjd.b;
                    } else {
                        w30Var = kjd.a;
                    }
                    z1a z1aVarA11113 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                    int iHashCode1111111111117 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM1111111111117 = qc5Var.m();
                    Modifier modifierF1111111111117 = gjf.f(qc5Var, modifierD11113);
                    m43.r.getClass();
                    boolean z1111111119 = z14;
                    f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    nr nrVar111111111111111113 = l43.f;
                    bjf.j(nrVar111111111111111113, qc5Var, z1aVarA11113);
                    nr nrVar111111111111111114 = l43.e;
                    bjf.j(nrVar111111111111111114, qc5Var, gx8VarM1111111111117);
                    Integer numValueOf11113 = Integer.valueOf(iHashCode1111111111117);
                    nrVar = l43.g;
                    bjf.j(nrVar, qc5Var, numValueOf11113);
                    e43 e43Var11113 = l43.h;
                    bjf.i(qc5Var, e43Var11113);
                    nrVar2 = l43.d;
                    bjf.j(nrVar2, qc5Var, modifierF1111111111117);
                    if (cm2Var != null) {
                        nrVar3 = nrVar;
                        qc5 qc5Var111111116 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var111111116.e0(-53362227);
                        qc5Var111111116.q(false);
                        r0 = qc5Var111111116;
                    } else {
                        nrVar3 = nrVar;
                        qc5 qc5Var111111117 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var111111117.e0(-53362227);
                        qc5Var111111117.q(false);
                        r0 = qc5Var111111117;
                    }
                    Modifier modifierB11113 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                    fs0 fs0Var11113 = mm5.a;
                    js7 js7VarC111111115 = my0.c(fs0Var11113, z9);
                    int iHashCode1111111111118 = Long.hashCode(r0.T);
                    gx8 gx8VarM1111111111118 = r0.m();
                    Modifier modifierF1111111111118 = gjf.f(r0, modifierB11113);
                    r0.i0();
                    if (r0.S) {
                        f63Var2 = f63Var;
                        r0.l(f63Var2);
                    } else {
                        f63Var2 = r24;
                        r0.r0();
                    }
                    bjf.j(nrVar111111111111111113, r0, js7VarC111111115);
                    bjf.j(nrVar111111111111111114, r0, gx8VarM1111111111118);
                    nr nrVar111111111111111115 = nrVar3;
                    ih1.o(iHashCode1111111111118, r0, nrVar111111111111111115, r0, e43Var11113);
                    nr nrVar111111111111111116 = nrVar4;
                    bjf.j(nrVar111111111111111116, r0, modifierF1111111111118);
                    js7 js7VarC111111116 = my0.c(fs0Var11113, false);
                    int iHashCode1111111111119 = Long.hashCode(r0.T);
                    gx8 gx8VarM1111111111119 = r0.m();
                    Modifier modifierF1111111111119 = gjf.f(r0, modifier2);
                    r0.i0();
                    boolean z11111111110 = z4;
                    if (r0.S) {
                        r0.l(f63Var2);
                    } else {
                        r0.r0();
                    }
                    bjf.j(nrVar111111111111111113, r0, js7VarC111111116);
                    bjf.j(nrVar111111111111111114, r0, gx8VarM1111111111119);
                    ih1.o(iHashCode1111111111119, r0, nrVar111111111111111115, r0, e43Var11113);
                    bjf.j(nrVar111111111111111116, r0, modifierF1111111111119);
                    i9 = i8 & 14;
                    if (i9 != 4) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if ((i4 & 14) != 4) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    z12 = z11 | z10;
                    objS = r0.S();
                    Object obj11113 = s43.a;
                    if (z12) {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    } else {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    }
                    ma5 ma5Var11115 = (ma5) objS;
                    if (i9 != 4) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    objS2 = r0.S();
                    if (z13) {
                        ?? r1111111117 = r0;
                        q1 q1Var111111114 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r1111111117.o0(q1Var111111114);
                        objS2 = q1Var111111114;
                        r13 = r1111111117;
                    } else {
                        ?? r1111111118 = r0;
                        q1 q1Var111111115 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r1111111118.o0(q1Var111111115);
                        objS2 = q1Var111111115;
                        r13 = r1111111118;
                    }
                    r6 = r13;
                    mx1.c(ma5Var11115, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z11111111110), r13), r6, ((i4 >> 18) & 112) | 3072);
                    r6.q(true);
                    r6.q(true);
                    if (cm2Var2 == null) {
                        r6.e0(-52672787);
                        r6.q(false);
                    } else {
                        r6.e0(-52672787);
                        r6.q(false);
                    }
                    r6.q(true);
                    z3 = z11111111110;
                    r5 = r6;
                } else {
                    z8 = true;
                }
                if (z6) {
                    dMin = al2.a(d);
                    cm2Var = am2Var;
                } else if (k()) {
                    s42 s42Var11114 = al2.a;
                    cm2Var = am2Var;
                    double d11117 = d - 100.0d;
                    if (d > 600.0d) {
                        d3 = 456.0d;
                    } else {
                        d3 = 428.0d;
                    }
                    dMin = Math.min(d11117, d3);
                } else {
                    cm2Var = am2Var;
                    double dA11114 = al2.a(d);
                    if (cm2Var == null) {
                        d2 = 0.0d;
                    } else {
                        d2 = 40.0d;
                    }
                    dMin = dA11114 - d2;
                }
                Modifier modifierD11114 = m8b.d(r08Var, 1.0f);
                if (z7) {
                    w30Var = kjd.b;
                } else {
                    w30Var = kjd.a;
                }
                z1a z1aVarA11114 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                int iHashCode11111111111110 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM11111111111110 = qc5Var.m();
                Modifier modifierF11111111111110 = gjf.f(qc5Var, modifierD11114);
                m43.r.getClass();
                boolean z11111111111 = z14;
                f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                nr nrVar111111111111111117 = l43.f;
                bjf.j(nrVar111111111111111117, qc5Var, z1aVarA11114);
                nr nrVar111111111111111118 = l43.e;
                bjf.j(nrVar111111111111111118, qc5Var, gx8VarM11111111111110);
                Integer numValueOf11114 = Integer.valueOf(iHashCode11111111111110);
                nrVar = l43.g;
                bjf.j(nrVar, qc5Var, numValueOf11114);
                e43 e43Var11114 = l43.h;
                bjf.i(qc5Var, e43Var11114);
                nrVar2 = l43.d;
                bjf.j(nrVar2, qc5Var, modifierF11111111111110);
                if (cm2Var != null) {
                    nrVar3 = nrVar;
                    qc5 qc5Var111111118 = qc5Var;
                    nrVar4 = nrVar2;
                    r08Var2 = r08Var;
                    z9 = false;
                    r1 = this;
                    cm2Var2 = cm2Var;
                    qc5Var111111118.e0(-53362227);
                    qc5Var111111118.q(false);
                    r0 = qc5Var111111118;
                } else {
                    nrVar3 = nrVar;
                    qc5 qc5Var111111119 = qc5Var;
                    nrVar4 = nrVar2;
                    r08Var2 = r08Var;
                    z9 = false;
                    r1 = this;
                    cm2Var2 = cm2Var;
                    qc5Var111111119.e0(-53362227);
                    qc5Var111111119.q(false);
                    r0 = qc5Var111111119;
                }
                Modifier modifierB11114 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                fs0 fs0Var11114 = mm5.a;
                js7 js7VarC111111117 = my0.c(fs0Var11114, z9);
                int iHashCode11111111111111 = Long.hashCode(r0.T);
                gx8 gx8VarM11111111111111 = r0.m();
                Modifier modifierF11111111111111 = gjf.f(r0, modifierB11114);
                r0.i0();
                if (r0.S) {
                    f63Var2 = f63Var;
                    r0.l(f63Var2);
                } else {
                    f63Var2 = r24;
                    r0.r0();
                }
                bjf.j(nrVar111111111111111117, r0, js7VarC111111117);
                bjf.j(nrVar111111111111111118, r0, gx8VarM11111111111111);
                nr nrVar111111111111111119 = nrVar3;
                ih1.o(iHashCode11111111111111, r0, nrVar111111111111111119, r0, e43Var11114);
                nr nrVar1111111111111111110 = nrVar4;
                bjf.j(nrVar1111111111111111110, r0, modifierF11111111111111);
                js7 js7VarC111111118 = my0.c(fs0Var11114, false);
                int iHashCode11111111111112 = Long.hashCode(r0.T);
                gx8 gx8VarM11111111111112 = r0.m();
                Modifier modifierF11111111111112 = gjf.f(r0, modifier2);
                r0.i0();
                boolean z11111111112 = z4;
                if (r0.S) {
                    r0.l(f63Var2);
                } else {
                    r0.r0();
                }
                bjf.j(nrVar111111111111111117, r0, js7VarC111111118);
                bjf.j(nrVar111111111111111118, r0, gx8VarM11111111111112);
                ih1.o(iHashCode11111111111112, r0, nrVar111111111111111119, r0, e43Var11114);
                bjf.j(nrVar1111111111111111110, r0, modifierF11111111111112);
                i9 = i8 & 14;
                if (i9 != 4) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if ((i4 & 14) != 4) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                z12 = z11 | z10;
                objS = r0.S();
                Object obj11114 = s43.a;
                if (z12) {
                    objS = new rl2(r1, tm2Var, 1);
                    r0.o0(objS);
                } else {
                    objS = new rl2(r1, tm2Var, 1);
                    r0.o0(objS);
                }
                ma5 ma5Var11116 = (ma5) objS;
                if (i9 != 4) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                objS2 = r0.S();
                if (z13) {
                    ?? r1111111119 = r0;
                    q1 q1Var111111116 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                    r1111111119.o0(q1Var111111116);
                    objS2 = q1Var111111116;
                    r13 = r1111111119;
                } else {
                    ?? r11111111110 = r0;
                    q1 q1Var111111117 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                    r11111111110.o0(q1Var111111117);
                    objS2 = q1Var111111117;
                    r13 = r11111111110;
                }
                r6 = r13;
                mx1.c(ma5Var11116, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z11111111112), r13), r6, ((i4 >> 18) & 112) | 3072);
                r6.q(true);
                r6.q(true);
                if (cm2Var2 == null) {
                    r6.e0(-52672787);
                    r6.q(false);
                } else {
                    r6.e0(-52672787);
                    r6.q(false);
                }
                r6.q(true);
                z3 = z11111111112;
                r5 = r6;
            } else {
                z6 = z5;
            }
            z7 = true;
            m92Var = this.a.a.g().c;
            bm2 bm2Var12 = null;
            if (m92Var != null) {
                modifier2 = modifier3;
                if (!m92Var.b()) {
                }
                if (tm2Var.h) {
                    if (am2Var != null) {
                        pi2Var = this.e;
                        if (((nr1) pi2Var.invoke()).a) {
                            z8 = true;
                            if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                                zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                            }
                        } else {
                            z8 = true;
                        }
                        zD = false;
                    } else {
                        z8 = true;
                        zD = false;
                    }
                    if (zD) {
                    }
                    if (z6) {
                        dMin = al2.a(d);
                        cm2Var = am2Var;
                    } else if (k()) {
                        s42 s42Var11115 = al2.a;
                        cm2Var = am2Var;
                        double d11118 = d - 100.0d;
                        if (d > 600.0d) {
                            d3 = 456.0d;
                        } else {
                            d3 = 428.0d;
                        }
                        dMin = Math.min(d11118, d3);
                    } else {
                        cm2Var = am2Var;
                        double dA11115 = al2.a(d);
                        if (cm2Var == null) {
                            d2 = 0.0d;
                        } else {
                            d2 = 40.0d;
                        }
                        dMin = dA11115 - d2;
                    }
                    Modifier modifierD11115 = m8b.d(r08Var, 1.0f);
                    if (z7) {
                        w30Var = kjd.b;
                    } else {
                        w30Var = kjd.a;
                    }
                    z1a z1aVarA11115 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                    int iHashCode11111111111113 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM11111111111113 = qc5Var.m();
                    Modifier modifierF11111111111113 = gjf.f(qc5Var, modifierD11115);
                    m43.r.getClass();
                    boolean z11111111113 = z14;
                    f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    nr nrVar1111111111111111111 = l43.f;
                    bjf.j(nrVar1111111111111111111, qc5Var, z1aVarA11115);
                    nr nrVar1111111111111111112 = l43.e;
                    bjf.j(nrVar1111111111111111112, qc5Var, gx8VarM11111111111113);
                    Integer numValueOf11115 = Integer.valueOf(iHashCode11111111111113);
                    nrVar = l43.g;
                    bjf.j(nrVar, qc5Var, numValueOf11115);
                    e43 e43Var11115 = l43.h;
                    bjf.i(qc5Var, e43Var11115);
                    nrVar2 = l43.d;
                    bjf.j(nrVar2, qc5Var, modifierF11111111111113);
                    if (cm2Var != null) {
                        nrVar3 = nrVar;
                        qc5 qc5Var1111111110 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var1111111110.e0(-53362227);
                        qc5Var1111111110.q(false);
                        r0 = qc5Var1111111110;
                    } else {
                        nrVar3 = nrVar;
                        qc5 qc5Var1111111111 = qc5Var;
                        nrVar4 = nrVar2;
                        r08Var2 = r08Var;
                        z9 = false;
                        r1 = this;
                        cm2Var2 = cm2Var;
                        qc5Var1111111111.e0(-53362227);
                        qc5Var1111111111.q(false);
                        r0 = qc5Var1111111111;
                    }
                    Modifier modifierB11115 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                    fs0 fs0Var11115 = mm5.a;
                    js7 js7VarC111111119 = my0.c(fs0Var11115, z9);
                    int iHashCode11111111111114 = Long.hashCode(r0.T);
                    gx8 gx8VarM11111111111114 = r0.m();
                    Modifier modifierF11111111111114 = gjf.f(r0, modifierB11115);
                    r0.i0();
                    if (r0.S) {
                        f63Var2 = f63Var;
                        r0.l(f63Var2);
                    } else {
                        f63Var2 = r24;
                        r0.r0();
                    }
                    bjf.j(nrVar1111111111111111111, r0, js7VarC111111119);
                    bjf.j(nrVar1111111111111111112, r0, gx8VarM11111111111114);
                    nr nrVar1111111111111111113 = nrVar3;
                    ih1.o(iHashCode11111111111114, r0, nrVar1111111111111111113, r0, e43Var11115);
                    nr nrVar1111111111111111114 = nrVar4;
                    bjf.j(nrVar1111111111111111114, r0, modifierF11111111111114);
                    js7 js7VarC1111111110 = my0.c(fs0Var11115, false);
                    int iHashCode11111111111115 = Long.hashCode(r0.T);
                    gx8 gx8VarM11111111111115 = r0.m();
                    Modifier modifierF11111111111115 = gjf.f(r0, modifier2);
                    r0.i0();
                    boolean z11111111114 = z4;
                    if (r0.S) {
                        r0.l(f63Var2);
                    } else {
                        r0.r0();
                    }
                    bjf.j(nrVar1111111111111111111, r0, js7VarC1111111110);
                    bjf.j(nrVar1111111111111111112, r0, gx8VarM11111111111115);
                    ih1.o(iHashCode11111111111115, r0, nrVar1111111111111111113, r0, e43Var11115);
                    bjf.j(nrVar1111111111111111114, r0, modifierF11111111111115);
                    i9 = i8 & 14;
                    if (i9 != 4) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if ((i4 & 14) != 4) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    z12 = z11 | z10;
                    objS = r0.S();
                    Object obj11115 = s43.a;
                    if (z12) {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    } else {
                        objS = new rl2(r1, tm2Var, 1);
                        r0.o0(objS);
                    }
                    ma5 ma5Var11117 = (ma5) objS;
                    if (i9 != 4) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    objS2 = r0.S();
                    if (z13) {
                        ?? r11111111111 = r0;
                        q1 q1Var111111118 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r11111111111.o0(q1Var111111118);
                        objS2 = q1Var111111118;
                        r13 = r11111111111;
                    } else {
                        ?? r11111111112 = r0;
                        q1 q1Var111111119 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                        r11111111112.o0(q1Var111111119);
                        objS2 = q1Var111111119;
                        r13 = r11111111112;
                    }
                    r6 = r13;
                    mx1.c(ma5Var11117, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z11111111114), r13), r6, ((i4 >> 18) & 112) | 3072);
                    r6.q(true);
                    r6.q(true);
                    if (cm2Var2 == null) {
                        r6.e0(-52672787);
                        r6.q(false);
                    } else {
                        r6.e0(-52672787);
                        r6.q(false);
                    }
                    r6.q(true);
                    z3 = z11111111114;
                    r5 = r6;
                } else {
                    z8 = true;
                }
                if (z6) {
                    dMin = al2.a(d);
                    cm2Var = am2Var;
                } else if (k()) {
                    s42 s42Var11116 = al2.a;
                    cm2Var = am2Var;
                    double d11119 = d - 100.0d;
                    if (d > 600.0d) {
                        d3 = 456.0d;
                    } else {
                        d3 = 428.0d;
                    }
                    dMin = Math.min(d11119, d3);
                } else {
                    cm2Var = am2Var;
                    double dA11116 = al2.a(d);
                    if (cm2Var == null) {
                        d2 = 0.0d;
                    } else {
                        d2 = 40.0d;
                    }
                    dMin = dA11116 - d2;
                }
                Modifier modifierD11116 = m8b.d(r08Var, 1.0f);
                if (z7) {
                    w30Var = kjd.b;
                } else {
                    w30Var = kjd.a;
                }
                z1a z1aVarA11116 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                int iHashCode11111111111116 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM11111111111116 = qc5Var.m();
                Modifier modifierF11111111111116 = gjf.f(qc5Var, modifierD11116);
                m43.r.getClass();
                boolean z11111111115 = z14;
                f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                nr nrVar1111111111111111115 = l43.f;
                bjf.j(nrVar1111111111111111115, qc5Var, z1aVarA11116);
                nr nrVar1111111111111111116 = l43.e;
                bjf.j(nrVar1111111111111111116, qc5Var, gx8VarM11111111111116);
                Integer numValueOf11116 = Integer.valueOf(iHashCode11111111111116);
                nrVar = l43.g;
                bjf.j(nrVar, qc5Var, numValueOf11116);
                e43 e43Var11116 = l43.h;
                bjf.i(qc5Var, e43Var11116);
                nrVar2 = l43.d;
                bjf.j(nrVar2, qc5Var, modifierF11111111111116);
                if (cm2Var != null) {
                    nrVar3 = nrVar;
                    qc5 qc5Var1111111112 = qc5Var;
                    nrVar4 = nrVar2;
                    r08Var2 = r08Var;
                    z9 = false;
                    r1 = this;
                    cm2Var2 = cm2Var;
                    qc5Var1111111112.e0(-53362227);
                    qc5Var1111111112.q(false);
                    r0 = qc5Var1111111112;
                } else {
                    nrVar3 = nrVar;
                    qc5 qc5Var1111111113 = qc5Var;
                    nrVar4 = nrVar2;
                    r08Var2 = r08Var;
                    z9 = false;
                    r1 = this;
                    cm2Var2 = cm2Var;
                    qc5Var1111111113.e0(-53362227);
                    qc5Var1111111113.q(false);
                    r0 = qc5Var1111111113;
                }
                Modifier modifierB11116 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                fs0 fs0Var11116 = mm5.a;
                js7 js7VarC1111111111 = my0.c(fs0Var11116, z9);
                int iHashCode11111111111117 = Long.hashCode(r0.T);
                gx8 gx8VarM11111111111117 = r0.m();
                Modifier modifierF11111111111117 = gjf.f(r0, modifierB11116);
                r0.i0();
                if (r0.S) {
                    f63Var2 = f63Var;
                    r0.l(f63Var2);
                } else {
                    f63Var2 = r24;
                    r0.r0();
                }
                bjf.j(nrVar1111111111111111115, r0, js7VarC1111111111);
                bjf.j(nrVar1111111111111111116, r0, gx8VarM11111111111117);
                nr nrVar1111111111111111117 = nrVar3;
                ih1.o(iHashCode11111111111117, r0, nrVar1111111111111111117, r0, e43Var11116);
                nr nrVar1111111111111111118 = nrVar4;
                bjf.j(nrVar1111111111111111118, r0, modifierF11111111111117);
                js7 js7VarC1111111112 = my0.c(fs0Var11116, false);
                int iHashCode11111111111118 = Long.hashCode(r0.T);
                gx8 gx8VarM11111111111118 = r0.m();
                Modifier modifierF11111111111118 = gjf.f(r0, modifier2);
                r0.i0();
                boolean z11111111116 = z4;
                if (r0.S) {
                    r0.l(f63Var2);
                } else {
                    r0.r0();
                }
                bjf.j(nrVar1111111111111111115, r0, js7VarC1111111112);
                bjf.j(nrVar1111111111111111116, r0, gx8VarM11111111111118);
                ih1.o(iHashCode11111111111118, r0, nrVar1111111111111111117, r0, e43Var11116);
                bjf.j(nrVar1111111111111111118, r0, modifierF11111111111118);
                i9 = i8 & 14;
                if (i9 != 4) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if ((i4 & 14) != 4) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                z12 = z11 | z10;
                objS = r0.S();
                Object obj11116 = s43.a;
                if (z12) {
                    objS = new rl2(r1, tm2Var, 1);
                    r0.o0(objS);
                } else {
                    objS = new rl2(r1, tm2Var, 1);
                    r0.o0(objS);
                }
                ma5 ma5Var11118 = (ma5) objS;
                if (i9 != 4) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                objS2 = r0.S();
                if (z13) {
                    ?? r11111111113 = r0;
                    q1 q1Var1111111110 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                    r11111111113.o0(q1Var1111111110);
                    objS2 = q1Var1111111110;
                    r13 = r11111111113;
                } else {
                    ?? r11111111114 = r0;
                    q1 q1Var1111111111 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                    r11111111114.o0(q1Var1111111111);
                    objS2 = q1Var1111111111;
                    r13 = r11111111114;
                }
                r6 = r13;
                mx1.c(ma5Var11118, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z11111111116), r13), r6, ((i4 >> 18) & 112) | 3072);
                r6.q(true);
                r6.q(true);
                if (cm2Var2 == null) {
                    r6.e0(-52672787);
                    r6.q(false);
                } else {
                    r6.e0(-52672787);
                    r6.q(false);
                }
                r6.q(true);
                z3 = z11111111116;
                r5 = r6;
            } else {
                modifier2 = modifier3;
            }
            am2Var = bm2Var12;
            if (tm2Var.h) {
                if (am2Var != null) {
                    pi2Var = this.e;
                    if (((nr1) pi2Var.invoke()).a) {
                        z8 = true;
                        if (!am2Var.equals(new am2(!((nr1) pi2Var.invoke()).d))) {
                            zD = rg6.d((String) ((tbb) this.d.f).getValue(), tm2Var.a);
                        }
                    } else {
                        z8 = true;
                    }
                    zD = false;
                } else {
                    z8 = true;
                    zD = false;
                }
                if (zD) {
                }
                if (z6) {
                    dMin = al2.a(d);
                    cm2Var = am2Var;
                } else if (k()) {
                    s42 s42Var11117 = al2.a;
                    cm2Var = am2Var;
                    double d111110 = d - 100.0d;
                    if (d > 600.0d) {
                        d3 = 456.0d;
                    } else {
                        d3 = 428.0d;
                    }
                    dMin = Math.min(d111110, d3);
                } else {
                    cm2Var = am2Var;
                    double dA11117 = al2.a(d);
                    if (cm2Var == null) {
                        d2 = 0.0d;
                    } else {
                        d2 = 40.0d;
                    }
                    dMin = dA11117 - d2;
                }
                Modifier modifierD11117 = m8b.d(r08Var, 1.0f);
                if (z7) {
                    w30Var = kjd.b;
                } else {
                    w30Var = kjd.a;
                }
                z1a z1aVarA11117 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
                int iHashCode11111111111119 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM11111111111119 = qc5Var.m();
                Modifier modifierF11111111111119 = gjf.f(qc5Var, modifierD11117);
                m43.r.getClass();
                boolean z11111111117 = z14;
                f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                nr nrVar1111111111111111119 = l43.f;
                bjf.j(nrVar1111111111111111119, qc5Var, z1aVarA11117);
                nr nrVar11111111111111111110 = l43.e;
                bjf.j(nrVar11111111111111111110, qc5Var, gx8VarM11111111111119);
                Integer numValueOf11117 = Integer.valueOf(iHashCode11111111111119);
                nrVar = l43.g;
                bjf.j(nrVar, qc5Var, numValueOf11117);
                e43 e43Var11117 = l43.h;
                bjf.i(qc5Var, e43Var11117);
                nrVar2 = l43.d;
                bjf.j(nrVar2, qc5Var, modifierF11111111111119);
                if (cm2Var != null) {
                    nrVar3 = nrVar;
                    qc5 qc5Var1111111114 = qc5Var;
                    nrVar4 = nrVar2;
                    r08Var2 = r08Var;
                    z9 = false;
                    r1 = this;
                    cm2Var2 = cm2Var;
                    qc5Var1111111114.e0(-53362227);
                    qc5Var1111111114.q(false);
                    r0 = qc5Var1111111114;
                } else {
                    nrVar3 = nrVar;
                    qc5 qc5Var1111111115 = qc5Var;
                    nrVar4 = nrVar2;
                    r08Var2 = r08Var;
                    z9 = false;
                    r1 = this;
                    cm2Var2 = cm2Var;
                    qc5Var1111111115.e0(-53362227);
                    qc5Var1111111115.q(false);
                    r0 = qc5Var1111111115;
                }
                Modifier modifierB11117 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
                fs0 fs0Var11117 = mm5.a;
                js7 js7VarC1111111113 = my0.c(fs0Var11117, z9);
                int iHashCode111111111111110 = Long.hashCode(r0.T);
                gx8 gx8VarM111111111111110 = r0.m();
                Modifier modifierF111111111111110 = gjf.f(r0, modifierB11117);
                r0.i0();
                if (r0.S) {
                    f63Var2 = f63Var;
                    r0.l(f63Var2);
                } else {
                    f63Var2 = r24;
                    r0.r0();
                }
                bjf.j(nrVar1111111111111111119, r0, js7VarC1111111113);
                bjf.j(nrVar11111111111111111110, r0, gx8VarM111111111111110);
                nr nrVar11111111111111111111 = nrVar3;
                ih1.o(iHashCode111111111111110, r0, nrVar11111111111111111111, r0, e43Var11117);
                nr nrVar11111111111111111112 = nrVar4;
                bjf.j(nrVar11111111111111111112, r0, modifierF111111111111110);
                js7 js7VarC1111111114 = my0.c(fs0Var11117, false);
                int iHashCode111111111111111 = Long.hashCode(r0.T);
                gx8 gx8VarM111111111111111 = r0.m();
                Modifier modifierF111111111111111 = gjf.f(r0, modifier2);
                r0.i0();
                boolean z11111111118 = z4;
                if (r0.S) {
                    r0.l(f63Var2);
                } else {
                    r0.r0();
                }
                bjf.j(nrVar1111111111111111119, r0, js7VarC1111111114);
                bjf.j(nrVar11111111111111111110, r0, gx8VarM111111111111111);
                ih1.o(iHashCode111111111111111, r0, nrVar11111111111111111111, r0, e43Var11117);
                bjf.j(nrVar11111111111111111112, r0, modifierF111111111111111);
                i9 = i8 & 14;
                if (i9 != 4) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if ((i4 & 14) != 4) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                z12 = z11 | z10;
                objS = r0.S();
                Object obj11117 = s43.a;
                if (z12) {
                    objS = new rl2(r1, tm2Var, 1);
                    r0.o0(objS);
                } else {
                    objS = new rl2(r1, tm2Var, 1);
                    r0.o0(objS);
                }
                ma5 ma5Var11119 = (ma5) objS;
                if (i9 != 4) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                objS2 = r0.S();
                if (z13) {
                    ?? r11111111115 = r0;
                    q1 q1Var1111111112 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                    r11111111115.o0(q1Var1111111112);
                    objS2 = q1Var1111111112;
                    r13 = r11111111115;
                } else {
                    ?? r11111111116 = r0;
                    q1 q1Var1111111113 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                    r11111111116.o0(q1Var1111111113);
                    objS2 = q1Var1111111113;
                    r13 = r11111111116;
                }
                r6 = r13;
                mx1.c(ma5Var11119, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z11111111118), r13), r6, ((i4 >> 18) & 112) | 3072);
                r6.q(true);
                r6.q(true);
                if (cm2Var2 == null) {
                    r6.e0(-52672787);
                    r6.q(false);
                } else {
                    r6.e0(-52672787);
                    r6.q(false);
                }
                r6.q(true);
                z3 = z11111111118;
                r5 = r6;
            } else {
                z8 = true;
            }
            if (z6) {
                dMin = al2.a(d);
                cm2Var = am2Var;
            } else if (k()) {
                s42 s42Var11118 = al2.a;
                cm2Var = am2Var;
                double d111111 = d - 100.0d;
                if (d > 600.0d) {
                    d3 = 456.0d;
                } else {
                    d3 = 428.0d;
                }
                dMin = Math.min(d111111, d3);
            } else {
                cm2Var = am2Var;
                double dA11118 = al2.a(d);
                if (cm2Var == null) {
                    d2 = 0.0d;
                } else {
                    d2 = 40.0d;
                }
                dMin = dA11118 - d2;
            }
            Modifier modifierD11118 = m8b.d(r08Var, 1.0f);
            if (z7) {
                w30Var = kjd.b;
            } else {
                w30Var = kjd.a;
            }
            z1a z1aVarA11118 = y1a.a(w30Var, mm5.z1, qc5Var, 48);
            int iHashCode111111111111112 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM111111111111112 = qc5Var.m();
            Modifier modifierF111111111111112 = gjf.f(qc5Var, modifierD11118);
            m43.r.getClass();
            boolean z11111111119 = z14;
            f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            nr nrVar11111111111111111113 = l43.f;
            bjf.j(nrVar11111111111111111113, qc5Var, z1aVarA11118);
            nr nrVar11111111111111111114 = l43.e;
            bjf.j(nrVar11111111111111111114, qc5Var, gx8VarM111111111111112);
            Integer numValueOf11118 = Integer.valueOf(iHashCode111111111111112);
            nrVar = l43.g;
            bjf.j(nrVar, qc5Var, numValueOf11118);
            e43 e43Var11118 = l43.h;
            bjf.i(qc5Var, e43Var11118);
            nrVar2 = l43.d;
            bjf.j(nrVar2, qc5Var, modifierF111111111111112);
            if (cm2Var != null) {
                nrVar3 = nrVar;
                qc5 qc5Var1111111116 = qc5Var;
                nrVar4 = nrVar2;
                r08Var2 = r08Var;
                z9 = false;
                r1 = this;
                cm2Var2 = cm2Var;
                qc5Var1111111116.e0(-53362227);
                qc5Var1111111116.q(false);
                r0 = qc5Var1111111116;
            } else {
                nrVar3 = nrVar;
                qc5 qc5Var1111111117 = qc5Var;
                nrVar4 = nrVar2;
                r08Var2 = r08Var;
                z9 = false;
                r1 = this;
                cm2Var2 = cm2Var;
                qc5Var1111111117.e0(-53362227);
                qc5Var1111111117.q(false);
                r0 = qc5Var1111111117;
            }
            Modifier modifierB11118 = p22.b(r0, m8b.q(r08Var2, 0.0f, (float) dMin, z8));
            fs0 fs0Var11118 = mm5.a;
            js7 js7VarC1111111115 = my0.c(fs0Var11118, z9);
            int iHashCode111111111111113 = Long.hashCode(r0.T);
            gx8 gx8VarM111111111111113 = r0.m();
            Modifier modifierF111111111111113 = gjf.f(r0, modifierB11118);
            r0.i0();
            if (r0.S) {
                f63Var2 = f63Var;
                r0.l(f63Var2);
            } else {
                f63Var2 = r24;
                r0.r0();
            }
            bjf.j(nrVar11111111111111111113, r0, js7VarC1111111115);
            bjf.j(nrVar11111111111111111114, r0, gx8VarM111111111111113);
            nr nrVar11111111111111111115 = nrVar3;
            ih1.o(iHashCode111111111111113, r0, nrVar11111111111111111115, r0, e43Var11118);
            nr nrVar11111111111111111116 = nrVar4;
            bjf.j(nrVar11111111111111111116, r0, modifierF111111111111113);
            js7 js7VarC1111111116 = my0.c(fs0Var11118, false);
            int iHashCode111111111111114 = Long.hashCode(r0.T);
            gx8 gx8VarM111111111111114 = r0.m();
            Modifier modifierF111111111111114 = gjf.f(r0, modifier2);
            r0.i0();
            boolean z111111111110 = z4;
            if (r0.S) {
                r0.l(f63Var2);
            } else {
                r0.r0();
            }
            bjf.j(nrVar11111111111111111113, r0, js7VarC1111111116);
            bjf.j(nrVar11111111111111111114, r0, gx8VarM111111111111114);
            ih1.o(iHashCode111111111111114, r0, nrVar11111111111111111115, r0, e43Var11118);
            bjf.j(nrVar11111111111111111116, r0, modifierF111111111111114);
            i9 = i8 & 14;
            if (i9 != 4) {
                z10 = true;
            } else {
                z10 = true;
            }
            if ((i4 & 14) != 4) {
                z11 = true;
            } else {
                z11 = true;
            }
            z12 = z11 | z10;
            objS = r0.S();
            Object obj11118 = s43.a;
            if (z12) {
                objS = new rl2(r1, tm2Var, 1);
                r0.o0(objS);
            } else {
                objS = new rl2(r1, tm2Var, 1);
                r0.o0(objS);
            }
            ma5 ma5Var111110 = (ma5) objS;
            if (i9 != 4) {
                z13 = true;
            } else {
                z13 = true;
            }
            objS2 = r0.S();
            if (z13) {
                ?? r11111111117 = r0;
                q1 q1Var1111111114 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                r11111111117.o0(q1Var1111111114);
                objS2 = q1Var1111111114;
                r13 = r11111111117;
            } else {
                ?? r11111111118 = r0;
                q1 q1Var1111111115 = new q1(1, this, dm2.class, "finishJump", "finishJump(Lcom/pickle/client/hosts/chatroom/ChatJumpTarget;)V", 0, 10);
                r11111111118.o0(q1Var1111111115);
                objS2 = q1Var1111111115;
                r13 = r11111111118;
            }
            r6 = r13;
            mx1.c(ma5Var111110, y28Var, (Function1) ((xp6) objS2), xse.k(-67791253, new sl2(this, tm2Var, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, z111111111110), r13), r6, ((i4 >> 18) & 112) | 3072);
            r6.q(true);
            r6.q(true);
            if (cm2Var2 == null) {
                r6.e0(-52672787);
                r6.q(false);
            } else {
                r6.e0(-52672787);
                r6.q(false);
            }
            r6.q(true);
            z3 = z111111111110;
            r5 = r6;
        } else {
            qc5Var.Y();
            modifier2 = modifier;
            z3 = z;
            r5 = qc5Var;
        }
        sm9VarU = r5.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: tl2
                @Override // defpackage.bb5
                public final Object invoke(Object obj11119, Object obj11120) {
                    ((Integer) obj11120).getClass();
                    int iH = bc3.h(i | 1);
                    this.a.e(tm2Var, d, str, tn2Var, ma5Var, ma5Var2, g9cVar, y28Var, modifier2, z3, (Composer) obj11119, iH, i2);
                    return iic.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:223:0x0525  */
    /* JADX WARN: Code duplicated, block: B:224:0x0528  */
    /* JADX WARN: Code duplicated, block: B:227:0x0539  */
    /* JADX WARN: Code duplicated, block: B:228:0x053c  */
    /* JADX WARN: Code duplicated, block: B:231:0x0547 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:232:0x0549  */
    /* JADX WARN: Code duplicated, block: B:233:0x054c  */
    /* JADX WARN: Code duplicated, block: B:263:0x0619  */
    /* JADX WARN: Code duplicated, block: B:265:0x062b  */
    /* JADX WARN: Code duplicated, block: B:267:0x0635  */
    /* JADX WARN: Code duplicated, block: B:281:0x0664 A[EDGE_INSN: B:281:0x0664->B:282:0x0665 BREAK  A[LOOP:0: B:276:0x0651->B:348:?]] */
    /* JADX WARN: Code duplicated, block: B:283:0x0667  */
    /* JADX WARN: Code duplicated, block: B:285:0x0673  */
    /* JADX WARN: Code duplicated, block: B:288:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:292:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:295:0x06d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:296:0x06da  */
    /* JADX WARN: Code duplicated, block: B:298:0x071e  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void f(final tm2 tm2Var, final double d, final String str, final boolean z, final boolean z2, final g9c g9cVar, final y28 y28Var, final String str2, final e02 e02Var, final boolean z3, Composer composer, final int i) {
        int i2;
        sm9 sm9VarU;
        bb5 bb5Var;
        qc5 qc5Var;
        boolean z4;
        nc6 nc6Var;
        Object obj;
        Object obj2;
        qc5 qc5Var2;
        mh2 mh2Var;
        Object obj3;
        Object obj4;
        boolean zI;
        i30 i30Var;
        qc5 qc5Var3;
        boolean z5;
        Object obj5;
        boolean z6;
        Object obj6;
        qc5 qc5Var4;
        Object objS;
        Object obj7;
        Object obj8;
        boolean z7;
        boolean zG;
        Object obj9;
        qc5 qc5Var5;
        Object obj10;
        vf2 vf2Var;
        final int i3;
        Object obj11;
        Double d2;
        qc5 qc5Var6;
        boolean z8;
        boolean z9 = tm2Var.t;
        final sm2 sm2Var = tm2Var.d;
        fs0 fs0Var = mm5.a;
        str2.getClass();
        qc5 qc5Var7 = (qc5) composer;
        qc5Var7.g0(-929171948);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var7.g(tm2Var) : qc5Var7.i(tm2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var7.c(d) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var7.g(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var7.h(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var7.h(z2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= qc5Var7.i(g9cVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= qc5Var7.i(y28Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= qc5Var7.g(str2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= (i & 134217728) == 0 ? qc5Var7.g(e02Var) : qc5Var7.i(e02Var) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= qc5Var7.h(z3) ? 536870912 : 268435456;
        }
        int i4 = 8 | (qc5Var7.i(this) ? 4 : 2);
        if (qc5Var7.V(i2 & 1, ((i2 & 306783379) == 306783378 && (i4 & 3) == 2) ? false : true)) {
            jh2 jh2Var = z ? tm2Var.j : null;
            long jE = e72.E(g9cVar, "textPrimary", qv2.b, azc.a());
            nc6 nc6Var2 = this.a;
            jh2 jh2Var2 = jh2Var;
            final r28 r28Var = nc6Var2.x0;
            tn2 tn2Var = new tn2(e02Var, z3);
            boolean z10 = jh2Var2 != null || (z2 && k() && rg6.d(tm2Var.b(), "assistant") && tm2Var.m.length() > 0 && (sm2Var instanceof hm2));
            boolean z11 = sm2Var instanceof lm2;
            r08 r08Var = r08.b;
            if (z11) {
                qc5Var7.e0(418979932);
                Modifier modifierJ = xbf.j(r08Var, 0.0f, 4.0f, 1);
                js7 js7VarC = my0.c(fs0Var, false);
                int iHashCode = Long.hashCode(qc5Var7.T);
                gx8 gx8VarM = qc5Var7.m();
                Modifier modifierF = gjf.f(qc5Var7, modifierJ);
                m43.r.getClass();
                ma5 ma5Var = l43.b;
                qc5Var7.i0();
                if (qc5Var7.S) {
                    qc5Var7.l(ma5Var);
                } else {
                    qc5Var7.r0();
                }
                bjf.j(l43.f, qc5Var7, js7VarC);
                bjf.j(l43.e, qc5Var7, gx8VarM);
                bjf.j(l43.g, qc5Var7, Integer.valueOf(iHashCode));
                bjf.i(qc5Var7, l43.h);
                bjf.j(l43.d, qc5Var7, modifierF);
                mx1.d(((lm2) sm2Var).a, null, 0, qc5Var7, 2);
                qc5Var7.q(true);
                qc5Var7.q(false);
                qc5Var6 = qc5Var7;
            } else if (rg6.d(sm2Var, qm2.a)) {
                qc5Var7.e0(418983771);
                Modifier modifierJ2 = xbf.j(r08Var, 0.0f, 4.0f, 1);
                js7 js7VarC2 = my0.c(fs0Var, false);
                int iHashCode2 = Long.hashCode(qc5Var7.T);
                gx8 gx8VarM2 = qc5Var7.m();
                Modifier modifierF2 = gjf.f(qc5Var7, modifierJ2);
                m43.r.getClass();
                ma5 ma5Var2 = l43.b;
                qc5Var7.i0();
                if (qc5Var7.S) {
                    qc5Var7.l(ma5Var2);
                } else {
                    qc5Var7.r0();
                }
                bjf.j(l43.f, qc5Var7, js7VarC2);
                bjf.j(l43.e, qc5Var7, gx8VarM2);
                bjf.j(l43.g, qc5Var7, Integer.valueOf(iHashCode2));
                bjf.i(qc5Var7, l43.h);
                bjf.j(l43.d, qc5Var7, modifierF2);
                mx1.p(g9cVar, qc5Var7, (i2 >> 15) & 14);
                qc5Var7.q(true);
                qc5Var7.q(false);
                qc5Var6 = qc5Var7;
            } else {
                boolean zD = rg6.d(sm2Var, nm2.a);
                String strA = "";
                Object obj12 = s43.a;
                if (zD) {
                    qc5Var7.e0(103732035);
                    m92 m92Var = nc6Var2.a.g().c;
                    if (m92Var == null || (vf2Var = m92Var.d) == null) {
                        vf2Var = new vf2(null, null, null, null, null, null, 0, null, 1023);
                    }
                    if (m92Var != null && (d2 = m92Var.n) != null) {
                        double dDoubleValue = d2.doubleValue();
                        ConcurrentHashMap concurrentHashMap = hq3.a;
                        String strA2 = hq3.a(new Date((long) (dDoubleValue * 1000.0d)), iq7.e);
                        strA = new i30("Joined ".concat(strA2), strA2.concat(" 가입"), strA2.concat("に参加"), "Katılım: ".concat(strA2), oe9.m("於", strA2, "加入")).a();
                    }
                    a73 a73Var = nc6Var2.v;
                    ma5 ma5Var3 = nc6Var2.q0;
                    int i5 = i4 & 14;
                    boolean z12 = i5 == 4 || qc5Var7.i(this);
                    Object objS2 = qc5Var7.S();
                    if (z12 || objS2 == obj12) {
                        i3 = 0;
                        Object obj13 = new ma5(this) { // from class: hl2
                            public final /* synthetic */ dm2 b;

                            {
                                this.b = this;
                            }

                            @Override // defpackage.ma5
                            public final Object invoke() {
                                int i6 = i3;
                                iic iicVar = iic.a;
                                dm2 dm2Var = this.b;
                                switch (i6) {
                                    case 0:
                                        dm2Var.a.p0.invoke("privacy_info");
                                        break;
                                    default:
                                        dm2Var.a.p0.invoke("safety_tips");
                                        break;
                                }
                                return iicVar;
                            }
                        };
                        qc5Var7.o0(obj13);
                        obj11 = obj13;
                    } else {
                        i3 = 0;
                        obj11 = objS2;
                    }
                    ma5 ma5Var4 = (ma5) obj11;
                    int i6 = ((i5 == 4 || qc5Var7.i(this)) ? 1 : i3) | (qc5Var7.i(vf2Var) ? 1 : 0);
                    Object objS3 = qc5Var7.S();
                    Object obj14 = objS3;
                    if (i6 != 0 || objS3 == obj12) {
                        Object mw1Var = new mw1(19, this, vf2Var);
                        qc5Var7.o0(mw1Var);
                        obj14 = mw1Var;
                    }
                    ma5 ma5Var5 = (ma5) obj14;
                    int i7 = (i5 == 4 || qc5Var7.i(this)) ? 1 : i3;
                    Object objS4 = qc5Var7.S();
                    Object obj15 = objS4;
                    if (i7 != 0 || objS4 == obj12) {
                        final int i8 = 1;
                        Object obj16 = new ma5(this) { // from class: hl2
                            public final /* synthetic */ dm2 b;

                            {
                                this.b = this;
                            }

                            @Override // defpackage.ma5
                            public final Object invoke() {
                                int i9 = i8;
                                iic iicVar = iic.a;
                                dm2 dm2Var = this.b;
                                switch (i9) {
                                    case 0:
                                        dm2Var.a.p0.invoke("privacy_info");
                                        break;
                                    default:
                                        dm2Var.a.p0.invoke("safety_tips");
                                        break;
                                }
                                return iicVar;
                            }
                        };
                        qc5Var7.o0(obj16);
                        obj15 = obj16;
                    }
                    mx1.m(vf2Var, strA, a73Var, r28Var, g9cVar, ma5Var3, ma5Var4, ma5Var5, (ma5) obj15, qc5Var7, (i2 >> 3) & 57344);
                    qc5 qc5Var8 = qc5Var7;
                    qc5Var8.q(i3);
                    qc5Var = qc5Var8;
                } else {
                    qc5 qc5Var9 = qc5Var7;
                    if (sm2Var instanceof rm2) {
                        qc5Var9.e0(419012667);
                        int i9 = i2 << 3;
                        d(tm2Var, d, str, jh2Var2, z10, tn2Var, g9cVar, y28Var, qc5Var9, 8 | (i2 & 14) | (i2 & 112) | (i2 & 896) | (i9 & 3670016) | (i9 & 29360128) | 134217728 | ((i4 << 24) & 234881024));
                        qc5 qc5Var10 = qc5Var9;
                        qc5Var10.q(false);
                        qc5Var = qc5Var10;
                    } else if ((sm2Var instanceof mm2) || (sm2Var instanceof im2) || (sm2Var instanceof hm2)) {
                        Modifier modifierA = r08Var;
                        qc5Var9.e0(419026791);
                        boolean z13 = tm2Var.s;
                        nf4 nf4Var = mx1.a;
                        if (z13) {
                            modifierA = wtb.a(modifierA, iic.a, lx1.b);
                        }
                        js7 js7VarC3 = my0.c(fs0Var, false);
                        int iHashCode3 = Long.hashCode(qc5Var9.T);
                        gx8 gx8VarM3 = qc5Var9.m();
                        Modifier modifierF3 = gjf.f(qc5Var9, modifierA);
                        m43.r.getClass();
                        ma5 ma5Var6 = l43.b;
                        qc5Var9.i0();
                        if (qc5Var9.S) {
                            qc5Var9.l(ma5Var6);
                        } else {
                            qc5Var9.r0();
                        }
                        bjf.j(l43.f, qc5Var9, js7VarC3);
                        bjf.j(l43.e, qc5Var9, gx8VarM3);
                        bjf.j(l43.g, qc5Var9, Integer.valueOf(iHashCode3));
                        bjf.i(qc5Var9, l43.h);
                        bjf.j(l43.d, qc5Var9, modifierF3);
                        int i10 = i2 << 3;
                        d(tm2Var, d, str, jh2Var2, z10, new tn2(), g9cVar, y28Var, qc5Var9, 8 | (i2 & 14) | (i2 & 112) | (i2 & 896) | (i10 & 3670016) | (i10 & 29360128) | 134217728 | ((i4 << 24) & 234881024));
                        qc5 qc5Var11 = qc5Var9;
                        qc5Var11.q(true);
                        qc5Var11.q(false);
                        qc5Var = qc5Var11;
                    } else {
                        if (!(sm2Var instanceof km2)) {
                            if (sm2Var instanceof pm2) {
                                qc5Var9.e0(105525757);
                                w02 w02Var = ((pm2) sm2Var).a;
                                lq2 lq2Var = w02Var.h;
                                jp6 jp6Var = lq2Var != null ? lq2Var.j : null;
                                if (jp6Var != null) {
                                    qc5Var9.e0(105566491);
                                    j5f.b(w02Var.a, w02Var.d, jp6Var, lq2Var.k, this.b.h, qc5Var9, 32768);
                                    qc5Var9.q(false);
                                    qc5Var9.q(false);
                                    sm9VarU = qc5Var9.u();
                                    if (sm9VarU == null) {
                                        return;
                                    }
                                    final int i11 = 1;
                                    bb5Var = new bb5(this) { // from class: il2
                                        public final /* synthetic */ dm2 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // defpackage.bb5
                                        public final Object invoke(Object obj17, Object obj18) {
                                            int i12 = i11;
                                            iic iicVar = iic.a;
                                            int i13 = i;
                                            switch (i12) {
                                                case 0:
                                                    ((Integer) obj18).getClass();
                                                    int iH = bc3.h(i13 | 1);
                                                    this.b.f(tm2Var, d, str, z, z2, g9cVar, y28Var, str2, e02Var, z3, (Composer) obj17, iH);
                                                    break;
                                                case 1:
                                                    ((Integer) obj18).getClass();
                                                    int iH2 = bc3.h(i13 | 1);
                                                    this.b.f(tm2Var, d, str, z, z2, g9cVar, y28Var, str2, e02Var, z3, (Composer) obj17, iH2);
                                                    break;
                                                default:
                                                    ((Integer) obj18).getClass();
                                                    int iH3 = bc3.h(i13 | 1);
                                                    this.b.f(tm2Var, d, str, z, z2, g9cVar, y28Var, str2, e02Var, z3, (Composer) obj17, iH3);
                                                    break;
                                            }
                                            return iicVar;
                                        }
                                    };
                                } else {
                                    qc5Var9.e0(105892270);
                                    qc5Var9.q(false);
                                    Modifier modifierJ3 = xbf.j(m8b.d(r08Var, 1.0f), 0.0f, 4.0f, 1);
                                    iw2 iw2VarA = hw2.a(new z30(4.0f, true, new oq3(14)), mm5.B1, qc5Var9, 54);
                                    int iHashCode4 = Long.hashCode(qc5Var9.T);
                                    gx8 gx8VarM4 = qc5Var9.m();
                                    Modifier modifierF4 = gjf.f(qc5Var9, modifierJ3);
                                    m43.r.getClass();
                                    ma5 ma5Var7 = l43.b;
                                    qc5Var9.i0();
                                    if (qc5Var9.S) {
                                        qc5Var9.l(ma5Var7);
                                    } else {
                                        qc5Var9.r0();
                                    }
                                    bjf.j(l43.f, qc5Var9, iw2VarA);
                                    bjf.j(l43.e, qc5Var9, gx8VarM4);
                                    bjf.j(l43.g, qc5Var9, Integer.valueOf(iHashCode4));
                                    bjf.i(qc5Var9, l43.h);
                                    bjf.j(l43.d, qc5Var9, modifierF4);
                                    if (lq2Var != null) {
                                        String str3 = lq2Var.a;
                                        z4 = true;
                                        if (lq2.n.contains(str3)) {
                                            qc5Var9.e0(1991186217);
                                            obj = obj12;
                                            qc5 qc5Var12 = qc5Var9;
                                            obj2 = null;
                                            mx1.n(lq2Var.a(str2), rg6.d(str3, "credit_balance_auto_used"), (rg6.d(str3, "credit_ticket_auto_used") || rg6.d(str3, "credit_balance_auto_used")) ? nc6Var2.P : null, r28Var, qc5Var12, 0);
                                            qc5Var12.q(false);
                                            nc6Var = nc6Var2;
                                            qc5Var2 = qc5Var12;
                                        }
                                        mh2Var = w02Var.x;
                                        if (mh2Var != null) {
                                            obj3 = mh2Var.a;
                                        } else {
                                            obj3 = obj2;
                                        }
                                        Set setO = x40.O(new String[]{"chat_turn_incomplete", "chat_response_interrupted"});
                                        if (lq2Var != null) {
                                            obj4 = lq2Var.a;
                                        } else {
                                            obj4 = obj2;
                                        }
                                        zI = jv2.I(setO, obj4);
                                        i30Var = ou6.m;
                                        if (zI) {
                                            if (lq2Var != null) {
                                                obj10 = lq2Var.f;
                                            } else {
                                                obj10 = obj2;
                                            }
                                            if (!rg6.d(obj10, "provider_blocked") || mh2Var == null || obj3 == null) {
                                                qc5Var3 = qc5Var2;
                                                z5 = z4;
                                                obj5 = obj;
                                                z6 = false;
                                                z8 = false;
                                                qc5Var3.e0(1993348002);
                                                if (lq2Var == null) {
                                                    obj6 = obj2;
                                                    break;
                                                }
                                                List list = lq2Var.e;
                                                if (!rg6.d(lq2Var.a, "chat_response_interrupted")) {
                                                    obj6 = obj2;
                                                    break;
                                                } else {
                                                    obj6 = obj2;
                                                    break;
                                                }
                                                if (obj6 != null) {
                                                    qc5Var3.e0(1993445342);
                                                    objS = qc5Var3.S();
                                                    if (objS == obj5) {
                                                        obj7 = objS;
                                                        Object objN = xze.n(qc5Var3);
                                                        qc5Var3.o0(objN);
                                                        obj7 = objN;
                                                    }
                                                    obj7 = objS;
                                                    obj8 = (xh3) obj7;
                                                    boolean zBooleanValue = ((Boolean) this.h.invoke()).booleanValue();
                                                    String strA3 = i30Var.a();
                                                    nf4 nf4Var2 = mx1.a;
                                                    y68 y68Var = azc.a;
                                                    i6c i6cVarG = e72.G(12.0d, null, azc.b(tcf.d(4278221567L), tcf.d(4278879487L)), 0.0d, qc5Var3, 6, 10);
                                                    boolean z14 = !zBooleanValue;
                                                    boolean zI2 = qc5Var3.i(obj8);
                                                    if ((i4 & 14) != 4) {
                                                        z7 = z5;
                                                    } else {
                                                        z7 = z5;
                                                    }
                                                    zG = zI2 | z7 | qc5Var3.g(obj6);
                                                    Object objS5 = qc5Var3.S();
                                                    obj9 = objS5;
                                                    if (zG) {
                                                        Object jl2Var = new jl2((int) (z8 ? 1 : 0), obj8, (Object) this, obj6);
                                                        qc5Var3.o0(jl2Var);
                                                        obj9 = jl2Var;
                                                    } else {
                                                        Object jl2Var2 = new jl2((int) (z8 ? 1 : 0), obj8, (Object) this, obj6);
                                                        qc5Var3.o0(jl2Var2);
                                                        obj9 = jl2Var2;
                                                    }
                                                    c5c.d(strA3, mx1.B(r08Var, null, null, z14, null, null, (ma5) obj9, qc5Var3, 26), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, i6cVarG, qc5Var3, 0, 0, 131068);
                                                    qc5 qc5Var13 = qc5Var3;
                                                    qc5Var13.q(false);
                                                    qc5Var4 = qc5Var13;
                                                } else {
                                                    qc5Var3.e0(1994335228);
                                                    qc5Var3.q(false);
                                                    qc5Var4 = qc5Var3;
                                                }
                                                qc5Var4.q(false);
                                                qc5Var5 = qc5Var4;
                                            } else {
                                                qc5Var2.e0(1992083264);
                                                boolean z15 = (z9 || ((Boolean) nc6Var.e.invoke()).booleanValue() || ((Boolean) this.g.invoke()).booleanValue()) ? z4 : false;
                                                String strA4 = i30Var.a();
                                                qc5 qc5Var14 = qc5Var2;
                                                z5 = z4;
                                                Object obj17 = obj;
                                                i6c i6cVarG2 = e72.G(13.0d, w65.c, jE, 0.0d, qc5Var14, 54, 8);
                                                Modifier modifierA2 = rg6.a(r08Var, z9 ? 0.5f : 1.0f);
                                                boolean z16 = !z15;
                                                boolean zG2 = qc5Var14.g(obj3) | (((i4 & 14) == 4 || qc5Var14.i(this)) ? z5 : false) | qc5Var14.i(mh2Var);
                                                Object objS6 = qc5Var14.S();
                                                Object obj18 = objS6;
                                                if (zG2 || objS6 == obj17) {
                                                    Object ol0Var = new ol0(29, this, obj3, mh2Var);
                                                    qc5Var14.o0(ol0Var);
                                                    obj18 = ol0Var;
                                                }
                                                c5c.d(strA4, mx1.B(modifierA2, r28Var, null, z16, null, null, (ma5) obj18, qc5Var14, 26), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, i6cVarG2, qc5Var14, 0, 0, 131068);
                                                qc5 qc5Var15 = qc5Var14;
                                                qc5Var15.q(false);
                                                z6 = false;
                                                qc5Var5 = qc5Var15;
                                            }
                                        } else {
                                            qc5Var3 = qc5Var2;
                                            z5 = z4;
                                            obj5 = obj;
                                            z6 = false;
                                            z8 = false;
                                            qc5Var3.e0(1993348002);
                                            if (lq2Var == null) {
                                                obj6 = obj2;
                                                break;
                                            }
                                            List list2 = lq2Var.e;
                                            if (!rg6.d(lq2Var.a, "chat_response_interrupted") && !lq2Var.f.equals("provider_blocked") && (obj6 = (Integer) jv2.P(list2)) != null) {
                                                if (!list2.isEmpty()) {
                                                    Iterator it = list2.iterator();
                                                    while (it.hasNext()) {
                                                        if (((Number) it.next()).intValue() <= 0) {
                                                            obj6 = obj2;
                                                            break;
                                                        }
                                                    }
                                                }
                                            } else {
                                                obj6 = obj2;
                                                break;
                                            }
                                            if (obj6 != null) {
                                                qc5Var3.e0(1993445342);
                                                objS = qc5Var3.S();
                                                if (objS == obj5) {
                                                    obj7 = objS;
                                                    Object objN2 = xze.n(qc5Var3);
                                                    qc5Var3.o0(objN2);
                                                    obj7 = objN2;
                                                }
                                                obj7 = objS;
                                                obj8 = (xh3) obj7;
                                                boolean zBooleanValue2 = ((Boolean) this.h.invoke()).booleanValue();
                                                String strA5 = i30Var.a();
                                                nf4 nf4Var3 = mx1.a;
                                                y68 y68Var2 = azc.a;
                                                i6c i6cVarG3 = e72.G(12.0d, null, azc.b(tcf.d(4278221567L), tcf.d(4278879487L)), 0.0d, qc5Var3, 6, 10);
                                                boolean z17 = !zBooleanValue2;
                                                boolean zI3 = qc5Var3.i(obj8);
                                                if ((i4 & 14) != 4 || qc5Var3.i(this)) {
                                                    z7 = z5;
                                                } else {
                                                    z7 = false;
                                                }
                                                zG = zI3 | z7 | qc5Var3.g(obj6);
                                                Object objS7 = qc5Var3.S();
                                                obj9 = objS7;
                                                if (zG || objS7 == obj5) {
                                                    Object jl2Var3 = new jl2((int) (z8 ? 1 : 0), obj8, (Object) this, obj6);
                                                    qc5Var3.o0(jl2Var3);
                                                    obj9 = jl2Var3;
                                                }
                                                c5c.d(strA5, mx1.B(r08Var, null, null, z17, null, null, (ma5) obj9, qc5Var3, 26), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, i6cVarG3, qc5Var3, 0, 0, 131068);
                                                qc5 qc5Var16 = qc5Var3;
                                                qc5Var16.q(false);
                                                qc5Var4 = qc5Var16;
                                            } else {
                                                qc5Var3.e0(1994335228);
                                                qc5Var3.q(false);
                                                qc5Var4 = qc5Var3;
                                            }
                                            qc5Var4.q(false);
                                            qc5Var5 = qc5Var4;
                                        }
                                        qc5Var5.q(z5);
                                        qc5Var5.q(z6);
                                        qc5Var6 = qc5Var5;
                                    } else {
                                        z4 = true;
                                    }
                                    nc6Var = nc6Var2;
                                    obj = obj12;
                                    qc5 qc5Var17 = qc5Var9;
                                    obj2 = null;
                                    qc5Var17.e0(1991582707);
                                    mx1.d(lq2Var != null ? lq2Var.a(str2) : "", null, 0, qc5Var17, 2);
                                    qc5Var17.q(false);
                                    qc5Var2 = qc5Var17;
                                    mh2Var = w02Var.x;
                                    if (mh2Var != null) {
                                        obj3 = mh2Var.a;
                                    } else {
                                        obj3 = obj2;
                                    }
                                    Set setO2 = x40.O(new String[]{"chat_turn_incomplete", "chat_response_interrupted"});
                                    if (lq2Var != null) {
                                        obj4 = lq2Var.a;
                                    } else {
                                        obj4 = obj2;
                                    }
                                    zI = jv2.I(setO2, obj4);
                                    i30Var = ou6.m;
                                    if (zI) {
                                        qc5Var3 = qc5Var2;
                                        z5 = z4;
                                        obj5 = obj;
                                        z6 = false;
                                        z8 = false;
                                        qc5Var3.e0(1993348002);
                                        if (lq2Var == null) {
                                            obj6 = obj2;
                                            break;
                                        }
                                        List list3 = lq2Var.e;
                                        if (!rg6.d(lq2Var.a, "chat_response_interrupted")) {
                                            obj6 = obj2;
                                            break;
                                        } else {
                                            obj6 = obj2;
                                            break;
                                        }
                                        if (obj6 != null) {
                                            qc5Var3.e0(1993445342);
                                            objS = qc5Var3.S();
                                            if (objS == obj5) {
                                                obj7 = objS;
                                                Object objN3 = xze.n(qc5Var3);
                                                qc5Var3.o0(objN3);
                                                obj7 = objN3;
                                            }
                                            obj7 = objS;
                                            obj8 = (xh3) obj7;
                                            boolean zBooleanValue3 = ((Boolean) this.h.invoke()).booleanValue();
                                            String strA6 = i30Var.a();
                                            nf4 nf4Var4 = mx1.a;
                                            y68 y68Var3 = azc.a;
                                            i6c i6cVarG4 = e72.G(12.0d, null, azc.b(tcf.d(4278221567L), tcf.d(4278879487L)), 0.0d, qc5Var3, 6, 10);
                                            boolean z18 = !zBooleanValue3;
                                            boolean zI4 = qc5Var3.i(obj8);
                                            if ((i4 & 14) != 4) {
                                                z7 = z5;
                                            } else {
                                                z7 = z5;
                                            }
                                            zG = zI4 | z7 | qc5Var3.g(obj6);
                                            Object objS8 = qc5Var3.S();
                                            obj9 = objS8;
                                            if (zG) {
                                                Object jl2Var4 = new jl2((int) (z8 ? 1 : 0), obj8, (Object) this, obj6);
                                                qc5Var3.o0(jl2Var4);
                                                obj9 = jl2Var4;
                                            } else {
                                                Object jl2Var5 = new jl2((int) (z8 ? 1 : 0), obj8, (Object) this, obj6);
                                                qc5Var3.o0(jl2Var5);
                                                obj9 = jl2Var5;
                                            }
                                            c5c.d(strA6, mx1.B(r08Var, null, null, z18, null, null, (ma5) obj9, qc5Var3, 26), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, i6cVarG4, qc5Var3, 0, 0, 131068);
                                            qc5 qc5Var18 = qc5Var3;
                                            qc5Var18.q(false);
                                            qc5Var4 = qc5Var18;
                                        } else {
                                            qc5Var3.e0(1994335228);
                                            qc5Var3.q(false);
                                            qc5Var4 = qc5Var3;
                                        }
                                        qc5Var4.q(false);
                                        qc5Var5 = qc5Var4;
                                    } else {
                                        if (lq2Var != null) {
                                            obj10 = lq2Var.f;
                                        } else {
                                            obj10 = obj2;
                                        }
                                        if (rg6.d(obj10, "provider_blocked")) {
                                            qc5Var3 = qc5Var2;
                                            z5 = z4;
                                            obj5 = obj;
                                            z6 = false;
                                            z8 = false;
                                            qc5Var3.e0(1993348002);
                                            if (lq2Var == null) {
                                                obj6 = obj2;
                                                break;
                                            }
                                            List list4 = lq2Var.e;
                                            if (!rg6.d(lq2Var.a, "chat_response_interrupted")) {
                                                obj6 = obj2;
                                                break;
                                            } else {
                                                obj6 = obj2;
                                                break;
                                            }
                                            if (obj6 != null) {
                                                qc5Var3.e0(1993445342);
                                                objS = qc5Var3.S();
                                                if (objS == obj5) {
                                                    obj7 = objS;
                                                    Object objN4 = xze.n(qc5Var3);
                                                    qc5Var3.o0(objN4);
                                                    obj7 = objN4;
                                                }
                                                obj7 = objS;
                                                obj8 = (xh3) obj7;
                                                boolean zBooleanValue4 = ((Boolean) this.h.invoke()).booleanValue();
                                                String strA7 = i30Var.a();
                                                nf4 nf4Var5 = mx1.a;
                                                y68 y68Var4 = azc.a;
                                                i6c i6cVarG5 = e72.G(12.0d, null, azc.b(tcf.d(4278221567L), tcf.d(4278879487L)), 0.0d, qc5Var3, 6, 10);
                                                boolean z19 = !zBooleanValue4;
                                                boolean zI5 = qc5Var3.i(obj8);
                                                if ((i4 & 14) != 4) {
                                                    z7 = z5;
                                                } else {
                                                    z7 = z5;
                                                }
                                                zG = zI5 | z7 | qc5Var3.g(obj6);
                                                Object objS9 = qc5Var3.S();
                                                obj9 = objS9;
                                                if (zG) {
                                                    Object jl2Var6 = new jl2((int) (z8 ? 1 : 0), obj8, (Object) this, obj6);
                                                    qc5Var3.o0(jl2Var6);
                                                    obj9 = jl2Var6;
                                                } else {
                                                    Object jl2Var7 = new jl2((int) (z8 ? 1 : 0), obj8, (Object) this, obj6);
                                                    qc5Var3.o0(jl2Var7);
                                                    obj9 = jl2Var7;
                                                }
                                                c5c.d(strA7, mx1.B(r08Var, null, null, z19, null, null, (ma5) obj9, qc5Var3, 26), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, i6cVarG5, qc5Var3, 0, 0, 131068);
                                                qc5 qc5Var19 = qc5Var3;
                                                qc5Var19.q(false);
                                                qc5Var4 = qc5Var19;
                                            } else {
                                                qc5Var3.e0(1994335228);
                                                qc5Var3.q(false);
                                                qc5Var4 = qc5Var3;
                                            }
                                            qc5Var4.q(false);
                                            qc5Var5 = qc5Var4;
                                        } else {
                                            qc5Var3 = qc5Var2;
                                            z5 = z4;
                                            obj5 = obj;
                                            z6 = false;
                                            z8 = false;
                                            qc5Var3.e0(1993348002);
                                            if (lq2Var == null) {
                                                obj6 = obj2;
                                                break;
                                            }
                                            List list5 = lq2Var.e;
                                            if (!rg6.d(lq2Var.a, "chat_response_interrupted")) {
                                                obj6 = obj2;
                                                break;
                                            } else {
                                                obj6 = obj2;
                                                break;
                                            }
                                            if (obj6 != null) {
                                                qc5Var3.e0(1993445342);
                                                objS = qc5Var3.S();
                                                if (objS == obj5) {
                                                    obj7 = objS;
                                                    Object objN5 = xze.n(qc5Var3);
                                                    qc5Var3.o0(objN5);
                                                    obj7 = objN5;
                                                }
                                                obj7 = objS;
                                                obj8 = (xh3) obj7;
                                                boolean zBooleanValue5 = ((Boolean) this.h.invoke()).booleanValue();
                                                String strA8 = i30Var.a();
                                                nf4 nf4Var6 = mx1.a;
                                                y68 y68Var5 = azc.a;
                                                i6c i6cVarG6 = e72.G(12.0d, null, azc.b(tcf.d(4278221567L), tcf.d(4278879487L)), 0.0d, qc5Var3, 6, 10);
                                                boolean z110 = !zBooleanValue5;
                                                boolean zI6 = qc5Var3.i(obj8);
                                                if ((i4 & 14) != 4) {
                                                    z7 = z5;
                                                } else {
                                                    z7 = z5;
                                                }
                                                zG = zI6 | z7 | qc5Var3.g(obj6);
                                                Object objS10 = qc5Var3.S();
                                                obj9 = objS10;
                                                if (zG) {
                                                    Object jl2Var8 = new jl2((int) (z8 ? 1 : 0), obj8, (Object) this, obj6);
                                                    qc5Var3.o0(jl2Var8);
                                                    obj9 = jl2Var8;
                                                } else {
                                                    Object jl2Var9 = new jl2((int) (z8 ? 1 : 0), obj8, (Object) this, obj6);
                                                    qc5Var3.o0(jl2Var9);
                                                    obj9 = jl2Var9;
                                                }
                                                c5c.d(strA8, mx1.B(r08Var, null, null, z110, null, null, (ma5) obj9, qc5Var3, 26), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, i6cVarG6, qc5Var3, 0, 0, 131068);
                                                qc5 qc5Var110 = qc5Var3;
                                                qc5Var110.q(false);
                                                qc5Var4 = qc5Var110;
                                            } else {
                                                qc5Var3.e0(1994335228);
                                                qc5Var3.q(false);
                                                qc5Var4 = qc5Var3;
                                            }
                                            qc5Var4.q(false);
                                            qc5Var5 = qc5Var4;
                                        }
                                    }
                                    qc5Var5.q(z5);
                                    qc5Var5.q(z6);
                                    qc5Var6 = qc5Var5;
                                }
                            } else if (sm2Var instanceof jm2) {
                                qc5Var9.e0(419174080);
                                Modifier modifierD = m8b.d(r08Var, 1.0f);
                                boolean zI7 = qc5Var9.i(sm2Var) | ((i4 & 14) == 4 || qc5Var9.i(this));
                                Object objS11 = qc5Var9.S();
                                Object obj19 = objS11;
                                if (zI7 || objS11 == obj12) {
                                    Object kl2Var = new kl2(this, sm2Var, 0);
                                    qc5Var9.o0(kl2Var);
                                    obj19 = kl2Var;
                                }
                                qc5 qc5Var20 = qc5Var9;
                                Modifier modifierJ4 = xbf.j(mx1.B(modifierD, r28Var, null, false, null, null, (ma5) obj19, qc5Var9, 30), 0.0f, 4.0f, 1);
                                js7 js7VarC4 = my0.c(fs0Var, false);
                                int iHashCode5 = Long.hashCode(qc5Var20.T);
                                gx8 gx8VarM5 = qc5Var20.m();
                                Modifier modifierF5 = gjf.f(qc5Var20, modifierJ4);
                                m43.r.getClass();
                                ma5 ma5Var8 = l43.b;
                                qc5Var20.i0();
                                if (qc5Var20.S) {
                                    qc5Var20.l(ma5Var8);
                                } else {
                                    qc5Var20.r0();
                                }
                                bjf.j(l43.f, qc5Var20, js7VarC4);
                                bjf.j(l43.e, qc5Var20, gx8VarM5);
                                bjf.j(l43.g, qc5Var20, Integer.valueOf(iHashCode5));
                                bjf.i(qc5Var20, l43.h);
                                bjf.j(l43.d, qc5Var20, modifierF5);
                                mx1.d(ou6.f.a(), null, 0, qc5Var20, 2);
                                qc5Var20.q(true);
                                qc5Var20.q(false);
                                qc5Var6 = qc5Var20;
                            } else if (sm2Var instanceof gm2) {
                                qc5Var9.e0(419188490);
                                qc5 qc5Var21 = qc5Var9;
                                h(tm2Var.f, jh2Var2, y28Var, null, null, null, xse.k(666885880, new mt1(sm2Var, d, tm2Var, this), qc5Var9), qc5Var21, ((i2 >> 12) & 896) | 18350080 | ((i4 << 21) & 29360128), 56);
                                qc5Var21.q(false);
                                qc5Var = qc5Var21;
                            } else {
                                if (!(sm2Var instanceof om2)) {
                                    throw ih1.n(qc5Var9, 418987372, false);
                                }
                                qc5Var9.e0(111030117);
                                final hqb hqbVar = ((om2) sm2Var).a.M;
                                if (hqbVar == null) {
                                    qc5Var9.q(false);
                                    sm9VarU = qc5Var9.u();
                                    if (sm9VarU == null) {
                                        return;
                                    }
                                    final int i12 = 2;
                                    bb5Var = new bb5(this) { // from class: il2
                                        public final /* synthetic */ dm2 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // defpackage.bb5
                                        public final Object invoke(Object obj110, Object obj111) {
                                            int i13 = i12;
                                            iic iicVar = iic.a;
                                            int i14 = i;
                                            switch (i13) {
                                                case 0:
                                                    ((Integer) obj111).getClass();
                                                    int iH = bc3.h(i14 | 1);
                                                    this.b.f(tm2Var, d, str, z, z2, g9cVar, y28Var, str2, e02Var, z3, (Composer) obj110, iH);
                                                    break;
                                                case 1:
                                                    ((Integer) obj111).getClass();
                                                    int iH2 = bc3.h(i14 | 1);
                                                    this.b.f(tm2Var, d, str, z, z2, g9cVar, y28Var, str2, e02Var, z3, (Composer) obj110, iH2);
                                                    break;
                                                default:
                                                    ((Integer) obj111).getClass();
                                                    int iH3 = bc3.h(i14 | 1);
                                                    this.b.f(tm2Var, d, str, z, z2, g9cVar, y28Var, str2, e02Var, z3, (Composer) obj110, iH3);
                                                    break;
                                            }
                                            return iicVar;
                                        }
                                    };
                                } else {
                                    eu1 eu1Var = nc6Var2.d;
                                    String str4 = hqbVar.a;
                                    final fp2 fp2Var = (fp2) eu1Var.invoke(sob.c0('/', str4, str4));
                                    qc5 qc5Var22 = qc5Var9;
                                    h(tm2Var.f, null, y28Var, null, null, null, xse.k(1849118615, new bb5() { // from class: ll2
                                        @Override // defpackage.bb5
                                        public final Object invoke(Object obj20, Object obj21) {
                                            qc5 qc5Var23;
                                            Composer composer2 = (Composer) obj20;
                                            int iIntValue = ((Integer) obj21).intValue();
                                            final int i13 = 0;
                                            qc5 qc5Var24 = (qc5) composer2;
                                            if (qc5Var24.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                fp2 fp2Var2 = fp2Var;
                                                final String str5 = fp2Var2 != null ? fp2Var2.g : null;
                                                nf4 nf4Var7 = sd6.a;
                                                double d3 = ((pc6) qc5Var24.k(nf4Var7)).z;
                                                Modifier modifierB = p22.b(qc5Var24, r08.b);
                                                js7 js7VarC5 = my0.c(mm5.a, false);
                                                int iHashCode6 = Long.hashCode(qc5Var24.T);
                                                gx8 gx8VarM6 = qc5Var24.m();
                                                Modifier modifierF6 = gjf.f(qc5Var24, modifierB);
                                                m43.r.getClass();
                                                f63 f63Var = l43.b;
                                                qc5Var24.i0();
                                                if (qc5Var24.S) {
                                                    qc5Var24.l(f63Var);
                                                } else {
                                                    qc5Var24.r0();
                                                }
                                                bjf.j(l43.f, qc5Var24, js7VarC5);
                                                bjf.j(l43.e, qc5Var24, gx8VarM6);
                                                bjf.j(l43.g, qc5Var24, Integer.valueOf(iHashCode6));
                                                bjf.i(qc5Var24, l43.h);
                                                bjf.j(l43.d, qc5Var24, modifierF6);
                                                final dm2 dm2Var = this;
                                                hqb hqbVar2 = hqbVar;
                                                double d4 = d;
                                                g9c g9cVar2 = g9cVar;
                                                r28 r28Var2 = r28Var;
                                                j48 j48Var = s43.a;
                                                if (str5 != null) {
                                                    qc5Var24.e0(-1887129076);
                                                    float fC = ((p24) qc5Var24.k(h63.h)).c();
                                                    Object[] objArr = {str5};
                                                    boolean zI8 = qc5Var24.i(dm2Var) | qc5Var24.g(str5);
                                                    Object objS12 = qc5Var24.S();
                                                    if (zI8 || objS12 == j48Var) {
                                                        objS12 = new ma5() { // from class: nl2
                                                            @Override // defpackage.ma5
                                                            public final Object invoke() {
                                                                int i14 = i13;
                                                                iic iicVar = iic.a;
                                                                String str6 = str5;
                                                                dm2 dm2Var2 = dm2Var;
                                                                switch (i14) {
                                                                    case 0:
                                                                        dm2Var2.a.n0.invoke(str6);
                                                                        break;
                                                                    case 1:
                                                                        dm2Var2.a.o0.invoke(str6);
                                                                        break;
                                                                    default:
                                                                        dm2Var2.a.r0.invoke(str6);
                                                                        break;
                                                                }
                                                                return iicVar;
                                                            }
                                                        };
                                                        qc5Var24.o0(objS12);
                                                    }
                                                    v3f.a(objArr, true, (ma5) objS12, qc5Var24, 48, 0);
                                                    hc2 hc2Var = (hc2) dm2Var.a.m0.invoke(str5);
                                                    el5 el5Var = fp2Var2.h;
                                                    fn fnVarJ = dm2Var.j(false, 20.6d, fC);
                                                    boolean zI9 = qc5Var24.i(dm2Var) | qc5Var24.g(str5);
                                                    Object objS13 = qc5Var24.S();
                                                    if (zI9 || objS13 == j48Var) {
                                                        final int i14 = 1;
                                                        objS13 = new ma5() { // from class: nl2
                                                            @Override // defpackage.ma5
                                                            public final Object invoke() {
                                                                int i15 = i14;
                                                                iic iicVar = iic.a;
                                                                String str6 = str5;
                                                                dm2 dm2Var2 = dm2Var;
                                                                switch (i15) {
                                                                    case 0:
                                                                        dm2Var2.a.n0.invoke(str6);
                                                                        break;
                                                                    case 1:
                                                                        dm2Var2.a.o0.invoke(str6);
                                                                        break;
                                                                    default:
                                                                        dm2Var2.a.r0.invoke(str6);
                                                                        break;
                                                                }
                                                                return iicVar;
                                                            }
                                                        };
                                                        qc5Var24.o0(objS13);
                                                    }
                                                    ma5 ma5Var9 = (ma5) objS13;
                                                    boolean zI10 = qc5Var24.i(dm2Var) | qc5Var24.g(str5);
                                                    Object objS14 = qc5Var24.S();
                                                    if (zI10 || objS14 == j48Var) {
                                                        final int i15 = 2;
                                                        objS14 = new ma5() { // from class: nl2
                                                            @Override // defpackage.ma5
                                                            public final Object invoke() {
                                                                int i16 = i15;
                                                                iic iicVar = iic.a;
                                                                String str6 = str5;
                                                                dm2 dm2Var2 = dm2Var;
                                                                switch (i16) {
                                                                    case 0:
                                                                        dm2Var2.a.n0.invoke(str6);
                                                                        break;
                                                                    case 1:
                                                                        dm2Var2.a.o0.invoke(str6);
                                                                        break;
                                                                    default:
                                                                        dm2Var2.a.r0.invoke(str6);
                                                                        break;
                                                                }
                                                                return iicVar;
                                                            }
                                                        };
                                                        qc5Var24.o0(objS14);
                                                    }
                                                    q8f.c(hqbVar2, hc2Var, el5Var, fnVarJ, d4, g9cVar2, d3, y28Var, r28Var2, ma5Var9, (ma5) objS14, qc5Var24, 64);
                                                    qc5Var23 = qc5Var24;
                                                    qc5Var23.q(false);
                                                } else {
                                                    qc5Var24.e0(-1886142501);
                                                    double dA = al2.a(d4);
                                                    boolean z20 = ((pc6) qc5Var24.k(nf4Var7)).d;
                                                    boolean zI11 = qc5Var24.i(dm2Var);
                                                    sm2 sm2Var2 = sm2Var;
                                                    boolean zI12 = zI11 | qc5Var24.i(sm2Var2);
                                                    Object objS15 = qc5Var24.S();
                                                    if (zI12 || objS15 == j48Var) {
                                                        objS15 = new ol2(dm2Var, sm2Var2, 0);
                                                        qc5Var24.o0(objS15);
                                                    }
                                                    Function1 function1 = (Function1) objS15;
                                                    boolean zI13 = qc5Var24.i(dm2Var) | qc5Var24.i(hqbVar2);
                                                    Object objS16 = qc5Var24.S();
                                                    if (zI13 || objS16 == j48Var) {
                                                        objS16 = new mw1(21, dm2Var, hqbVar2);
                                                        qc5Var24.o0(objS16);
                                                    }
                                                    faf.a(hqbVar2, fp2Var2, dA, g9cVar2, d3, z20, r28Var2, function1, (ma5) objS16, qc5Var24, 0);
                                                    qc5Var23 = qc5Var24;
                                                    qc5Var23.q(false);
                                                }
                                                qc5Var23.q(true);
                                            } else {
                                                qc5Var24.Y();
                                            }
                                            return iic.a;
                                        }
                                    }, qc5Var9), qc5Var22, ((i2 >> 12) & 896) | 18350128 | ((i4 << 21) & 29360128), 56);
                                    qc5Var22.q(false);
                                    qc5Var = qc5Var22;
                                }
                            }
                            sm9VarU.d = bb5Var;
                        }
                        qc5Var9.e0(105164390);
                        int i13 = ((km2) sm2Var).a.e;
                        nf4 nf4Var7 = mx1.a;
                        String strG = faf.g(i13);
                        mx1.d(new i30("Voice chat · ".concat(strG), "음성 대화 · ".concat(strG), "音声通話 · ".concat(strG), "Sesli sohbet · ".concat(strG), "語音聊天 · ".concat(strG)).a(), "chat-icon-spectrum", 48, qc5Var9, 0);
                        qc5Var9.q(false);
                        qc5Var = qc5Var9;
                    }
                }
            }
            qc5Var = qc5Var6;
        } else {
            qc5 qc5Var23 = qc5Var7;
            qc5Var23.Y();
            qc5Var = qc5Var23;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            final int i14 = 0;
            bb5Var = new bb5(this) { // from class: il2
                public final /* synthetic */ dm2 b;

                {
                    this.b = this;
                }

                @Override // defpackage.bb5
                public final Object invoke(Object obj110, Object obj111) {
                    int i15 = i14;
                    iic iicVar = iic.a;
                    int i16 = i;
                    switch (i15) {
                        case 0:
                            ((Integer) obj111).getClass();
                            int iH = bc3.h(i16 | 1);
                            this.b.f(tm2Var, d, str, z, z2, g9cVar, y28Var, str2, e02Var, z3, (Composer) obj110, iH);
                            break;
                        case 1:
                            ((Integer) obj111).getClass();
                            int iH2 = bc3.h(i16 | 1);
                            this.b.f(tm2Var, d, str, z, z2, g9cVar, y28Var, str2, e02Var, z3, (Composer) obj110, iH2);
                            break;
                        default:
                            ((Integer) obj111).getClass();
                            int iH3 = bc3.h(i16 | 1);
                            this.b.f(tm2Var, d, str, z, z2, g9cVar, y28Var, str2, e02Var, z3, (Composer) obj110, iH3);
                            break;
                    }
                    return iicVar;
                }
            };
            sm9VarU.d = bb5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0164  */
    /* JADX WARN: Code duplicated, block: B:103:0x018c  */
    /* JADX WARN: Code duplicated, block: B:107:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:110:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:114:0x020b  */
    /* JADX WARN: Code duplicated, block: B:115:0x0212  */
    /* JADX WARN: Code duplicated, block: B:117:0x0232  */
    /* JADX WARN: Code duplicated, block: B:119:0x0236  */
    /* JADX WARN: Code duplicated, block: B:122:0x0240  */
    /* JADX WARN: Code duplicated, block: B:123:0x0252 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:46:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    /* JADX WARN: Code duplicated, block: B:54:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x009f  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00be  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:73:0x0103  */
    /* JADX WARN: Code duplicated, block: B:75:0x010a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0111  */
    /* JADX WARN: Code duplicated, block: B:79:0x0128  */
    /* JADX WARN: Code duplicated, block: B:87:0x0148  */
    /* JADX WARN: Code duplicated, block: B:96:0x015a  */
    public final void g(cm2 cm2Var, boolean z, g9c g9cVar, boolean z2, Composer composer, int i, int i2) {
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        sm9 sm9VarU;
        ml2 ml2Var;
        boolean z6;
        Modifier modifierB;
        boolean z7;
        float fC;
        m92 m92Var;
        vf2 vf2Var;
        String strJ;
        j48 j48Var;
        float f;
        boolean z8;
        j48 j48Var2;
        boolean z9;
        boolean zG;
        Object objS;
        f63 f63Var;
        fn fnVarJ;
        yk0 yk0Var;
        boolean z10;
        boolean z11;
        boolean z12;
        Object objS2;
        boolean zI;
        int i5;
        nc6 nc6Var = this.a;
        b12 b12Var = nc6Var.a;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1426292956);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? qc5Var.g(cm2Var) : qc5Var.i(cm2Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= qc5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= qc5Var.i(g9cVar) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                z3 = z2;
                i3 |= qc5Var.h(z3) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if ((i & 32768) == 0) {
                    zI = qc5Var.g(this);
                } else {
                    zI = qc5Var.i(this);
                }
                if (zI) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i4 = i3;
            if ((i4 & 9363) != 9362) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (qc5Var.V(i4 & 1, z4)) {
                if (i6 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                modifierB = r08.b;
                if (z) {
                    z7 = z6;
                    qc5Var.e0(582242854);
                    qc5Var.q(false);
                    fC = ((p24) qc5Var.k(h63.h)).c();
                    m92Var = b12Var.g().c;
                    if (m92Var != null) {
                        vf2Var = m92Var.d;
                    } else {
                        vf2Var = null;
                    }
                    if (cm2Var.equals(bm2.a)) {
                        Set set = lq2.l;
                        strJ = naf.e(vf2Var);
                    } else if (cm2Var instanceof am2) {
                        x21.d();
                        return;
                    } else if (((am2) cm2Var).a) {
                        Set set2 = lq2.l;
                        strJ = naf.j(vf2Var);
                    } else {
                        strJ = b12Var.g().a;
                    }
                    boolean zEquals = cm2Var.equals(new am2(false));
                    Modifier modifierB2 = p22.b(qc5Var, modifierB);
                    j48Var = s43.a;
                    if (z7) {
                        qc5Var.e0(572980590);
                        r28 r28Var = nc6Var.x0;
                        jn5 jn5Var = jn5.b;
                        if ((i4 & 57344) != 16384 || ((i4 & 32768) != 0 && qc5Var.i(this))) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((i4 & 14) != 4 || ((i4 & 8) != 0 && qc5Var.i(cm2Var))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z10 | z11;
                        objS2 = qc5Var.S();
                        if (z12 || objS2 == j48Var) {
                            objS2 = new mw1(20, this, cm2Var);
                            qc5Var.o0(objS2);
                        }
                        j48Var2 = j48Var;
                        z8 = false;
                        z9 = true;
                        f = fC;
                        modifierB = mx1.B(modifierB, r28Var, jn5Var, false, null, null, (ma5) objS2, qc5Var, 28);
                    } else {
                        f = fC;
                        z8 = false;
                        j48Var2 = j48Var;
                        z9 = true;
                        qc5Var.e0(572983332);
                    }
                    qc5Var.q(z8);
                    Modifier modifierE = modifierB2.e(modifierB);
                    zG = qc5Var.g(strJ);
                    objS = qc5Var.S();
                    if (zG || objS == j48Var2) {
                        objS = new ad2(strJ, 4);
                        qc5Var.o0(objS);
                    }
                    Modifier modifierB3 = sta.b(modifierE, z8, (Function1) objS);
                    js7 js7VarC = my0.c(mm5.a, z8);
                    int iHashCode = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM = qc5Var.m();
                    Modifier modifierF = gjf.f(qc5Var, modifierB3);
                    m43.r.getClass();
                    f63Var = l43.b;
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
                    fnVarJ = j(!zEquals, 28.0d, f);
                    if (fnVarJ != null) {
                        yk0Var = new yk0(fnVarJ);
                    } else {
                        yk0Var = null;
                    }
                    fld.c(28.0d, yk0Var, g9cVar, 0.1d, null, null, qc5Var, (i4 & 896) | 3078, 48);
                    qc5Var = qc5Var;
                    qc5Var.q(z9);
                    z5 = z7;
                } else {
                    qc5Var.e0(582161169);
                    i1f.a(qc5Var, m8b.l(modifierB, 28.0f));
                    qc5Var.q(false);
                    sm9VarU = qc5Var.u();
                    if (sm9VarU != null) {
                        return;
                    } else {
                        ml2Var = new ml2(this, cm2Var, z, g9cVar, z6, i, i2, 0);
                    }
                }
                sm9VarU.d = ml2Var;
            }
            qc5Var.Y();
            z5 = z3;
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                ml2Var = new ml2(this, cm2Var, z, g9cVar, z5, i, i2, 1);
                sm9VarU.d = ml2Var;
            }
        }
        i3 |= 3072;
        z3 = z2;
        if ((i & 24576) == 0) {
            if ((i & 32768) == 0) {
                zI = qc5Var.g(this);
            } else {
                zI = qc5Var.i(this);
            }
            if (zI) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i3 |= i5;
        }
        i4 = i3;
        if ((i4 & 9363) != 9362) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (qc5Var.V(i4 & 1, z4)) {
            if (i6 != 0) {
                z6 = true;
            } else {
                z6 = z3;
            }
            modifierB = r08.b;
            if (z) {
                qc5Var.e0(582161169);
                i1f.a(qc5Var, m8b.l(modifierB, 28.0f));
                qc5Var.q(false);
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    return;
                } else {
                    ml2Var = new ml2(this, cm2Var, z, g9cVar, z6, i, i2, 0);
                }
            } else {
                z7 = z6;
                qc5Var.e0(582242854);
                qc5Var.q(false);
                fC = ((p24) qc5Var.k(h63.h)).c();
                m92Var = b12Var.g().c;
                if (m92Var != null) {
                    vf2Var = m92Var.d;
                } else {
                    vf2Var = null;
                }
                if (cm2Var.equals(bm2.a)) {
                    Set set3 = lq2.l;
                    strJ = naf.e(vf2Var);
                } else if (cm2Var instanceof am2) {
                    x21.d();
                    return;
                } else if (((am2) cm2Var).a) {
                    Set set4 = lq2.l;
                    strJ = naf.j(vf2Var);
                } else {
                    strJ = b12Var.g().a;
                }
                boolean zEquals2 = cm2Var.equals(new am2(false));
                Modifier modifierB4 = p22.b(qc5Var, modifierB);
                j48Var = s43.a;
                if (z7) {
                    qc5Var.e0(572980590);
                    r28 r28Var2 = nc6Var.x0;
                    jn5 jn5Var2 = jn5.b;
                    if ((i4 & 57344) != 16384) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if ((i4 & 14) != 4) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    z12 = z10 | z11;
                    objS2 = qc5Var.S();
                    if (z12) {
                        objS2 = new mw1(20, this, cm2Var);
                        qc5Var.o0(objS2);
                    } else {
                        objS2 = new mw1(20, this, cm2Var);
                        qc5Var.o0(objS2);
                    }
                    j48Var2 = j48Var;
                    z8 = false;
                    z9 = true;
                    f = fC;
                    modifierB = mx1.B(modifierB, r28Var2, jn5Var2, false, null, null, (ma5) objS2, qc5Var, 28);
                } else {
                    f = fC;
                    z8 = false;
                    j48Var2 = j48Var;
                    z9 = true;
                    qc5Var.e0(572983332);
                }
                qc5Var.q(z8);
                Modifier modifierE2 = modifierB4.e(modifierB);
                zG = qc5Var.g(strJ);
                objS = qc5Var.S();
                if (zG) {
                    objS = new ad2(strJ, 4);
                    qc5Var.o0(objS);
                } else {
                    objS = new ad2(strJ, 4);
                    qc5Var.o0(objS);
                }
                Modifier modifierB5 = sta.b(modifierE2, z8, (Function1) objS);
                js7 js7VarC2 = my0.c(mm5.a, z8);
                int iHashCode2 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM2 = qc5Var.m();
                Modifier modifierF2 = gjf.f(qc5Var, modifierB5);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                bjf.j(l43.f, qc5Var, js7VarC2);
                bjf.j(l43.e, qc5Var, gx8VarM2);
                bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode2));
                bjf.i(qc5Var, l43.h);
                bjf.j(l43.d, qc5Var, modifierF2);
                fnVarJ = j(!zEquals2, 28.0d, f);
                if (fnVarJ != null) {
                    yk0Var = new yk0(fnVarJ);
                } else {
                    yk0Var = null;
                }
                fld.c(28.0d, yk0Var, g9cVar, 0.1d, null, null, qc5Var, (i4 & 896) | 3078, 48);
                qc5Var = qc5Var;
                qc5Var.q(z9);
                z5 = z7;
            }
            sm9VarU.d = ml2Var;
        }
        qc5Var.Y();
        z5 = z3;
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            ml2Var = new ml2(this, cm2Var, z, g9cVar, z5, i, i2, 1);
            sm9VarU.d = ml2Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:60:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:96:0x0133  */
    /* JADX WARN: Code duplicated, block: B:97:0x0137  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d6  */
    public final void h(String str, jh2 jh2Var, y28 y28Var, String str2, Function1 function1, ma5 ma5Var, z23 z23Var, Composer composer, int i, int i2) {
        int i3;
        jh2 jh2Var2;
        String str3;
        int i4;
        Function1 function2;
        int i5;
        int i6;
        ma5 ma5Var2;
        int i7;
        z23 z23Var2;
        int i8;
        boolean z;
        qc5 qc5Var;
        String str4;
        Function1 function3;
        ma5 ma5Var3;
        sm9 sm9VarU;
        String str5;
        Function1 function4;
        ma5 ma5Var4;
        Object objS;
        f63 f63Var;
        boolean zI;
        int i9;
        int i10;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-1179389703);
        if ((i & 6) == 0) {
            i3 = (qc5Var2.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            jh2Var2 = jh2Var;
            i3 |= qc5Var2.i(jh2Var2) ? 32 : 16;
        } else {
            jh2Var2 = jh2Var;
        }
        if ((i & 384) == 0) {
            i3 |= qc5Var2.i(y28Var) ? 256 : 128;
        }
        int i11 = i2 & 8;
        if (i11 == 0) {
            if ((i & 3072) == 0) {
                str3 = str2;
                i3 |= qc5Var2.g(str3) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    function2 = function1;
                    if (qc5Var2.i(function2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        ma5Var2 = ma5Var;
                        if (qc5Var2.i(ma5Var2)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    if ((1572864 & i) == 0) {
                        z23Var2 = z23Var;
                        if (qc5Var2.i(z23Var2)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i3 |= i10;
                    } else {
                        z23Var2 = z23Var;
                    }
                    if ((12582912 & i) == 0) {
                        if ((16777216 & i) == 0) {
                            zI = qc5Var2.g(this);
                        } else {
                            zI = qc5Var2.i(this);
                        }
                        if (zI) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i3 |= i9;
                    }
                    i8 = i3;
                    if ((i8 & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (qc5Var2.V(i8 & 1, z)) {
                        if (i11 != 0) {
                            str5 = "";
                        } else {
                            str5 = str3;
                        }
                        if (i4 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i6 != 0) {
                            ma5Var4 = mx1.c;
                        } else {
                            ma5Var4 = ma5Var2;
                        }
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new rn2();
                            qc5Var2.o0(objS);
                        }
                        rn2 rn2Var = (rn2) objS;
                        r08 r08Var = r08.b;
                        Modifier modifierD = m8b.d(r08Var, 1.0f);
                        js7 js7VarC = my0.c(mm5.a, false);
                        int iHashCode = Long.hashCode(qc5Var2.T);
                        gx8 gx8VarM = qc5Var2.m();
                        Modifier modifierF = gjf.f(qc5Var2, modifierD);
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
                        jjf.a(p22.a.a(rn2Var), xse.k(813583039, new ej2(this, jh2Var2, str5, function4, y28Var, ma5Var4, z23Var2), qc5Var2), qc5Var2, 56);
                        y68 y68Var = azc.a;
                        c5c.d(str, naf.i(xy0.a.a(r08Var, mm5.f), 82.0f, 0.0f, 2), 0L, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, e72.G(12.0d, null, azc.b(qv2.c(0.3f, qv2.b), tcf.d(4287731619L)), 0.0d, qc5Var2, 6, 10), qc5Var2, i8 & 14, 27648, 106492);
                        qc5Var = qc5Var2;
                        qc5Var.q(true);
                        str4 = str5;
                        ma5Var3 = ma5Var4;
                        function3 = function4;
                    } else {
                        qc5Var = qc5Var2;
                        qc5Var.Y();
                        str4 = str3;
                        function3 = function2;
                        ma5Var3 = ma5Var2;
                    }
                    sm9VarU = qc5Var.u();
                    if (sm9VarU != null) {
                        sm9VarU.d = new h62(this, str, jh2Var, y28Var, str4, function3, ma5Var3, z23Var, i, i2);
                    }
                }
                i3 |= 196608;
                ma5Var2 = ma5Var;
                if ((1572864 & i) == 0) {
                    z23Var2 = z23Var;
                    if (qc5Var2.i(z23Var2)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i3 |= i10;
                } else {
                    z23Var2 = z23Var;
                }
                if ((12582912 & i) == 0) {
                    if ((16777216 & i) == 0) {
                        zI = qc5Var2.g(this);
                    } else {
                        zI = qc5Var2.i(this);
                    }
                    if (zI) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                i8 = i3;
                if ((i8 & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (qc5Var2.V(i8 & 1, z)) {
                    if (i11 != 0) {
                        str5 = "";
                    } else {
                        str5 = str3;
                    }
                    if (i4 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i6 != 0) {
                        ma5Var4 = mx1.c;
                    } else {
                        ma5Var4 = ma5Var2;
                    }
                    objS = qc5Var2.S();
                    if (objS == s43.a) {
                        objS = new rn2();
                        qc5Var2.o0(objS);
                    }
                    rn2 rn2Var2 = (rn2) objS;
                    r08 r08Var2 = r08.b;
                    Modifier modifierD2 = m8b.d(r08Var2, 1.0f);
                    js7 js7VarC2 = my0.c(mm5.a, false);
                    int iHashCode2 = Long.hashCode(qc5Var2.T);
                    gx8 gx8VarM2 = qc5Var2.m();
                    Modifier modifierF2 = gjf.f(qc5Var2, modifierD2);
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
                    jjf.a(p22.a.a(rn2Var2), xse.k(813583039, new ej2(this, jh2Var2, str5, function4, y28Var, ma5Var4, z23Var2), qc5Var2), qc5Var2, 56);
                    y68 y68Var2 = azc.a;
                    c5c.d(str, naf.i(xy0.a.a(r08Var2, mm5.f), 82.0f, 0.0f, 2), 0L, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, e72.G(12.0d, null, azc.b(qv2.c(0.3f, qv2.b), tcf.d(4287731619L)), 0.0d, qc5Var2, 6, 10), qc5Var2, i8 & 14, 27648, 106492);
                    qc5Var = qc5Var2;
                    qc5Var.q(true);
                    str4 = str5;
                    ma5Var3 = ma5Var4;
                    function3 = function4;
                } else {
                    qc5Var = qc5Var2;
                    qc5Var.Y();
                    str4 = str3;
                    function3 = function2;
                    ma5Var3 = ma5Var2;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new h62(this, str, jh2Var, y28Var, str4, function3, ma5Var3, z23Var, i, i2);
                }
            }
            i3 |= 24576;
            function2 = function1;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    ma5Var2 = ma5Var;
                    if (qc5Var2.i(ma5Var2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((1572864 & i) == 0) {
                    z23Var2 = z23Var;
                    if (qc5Var2.i(z23Var2)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i3 |= i10;
                } else {
                    z23Var2 = z23Var;
                }
                if ((12582912 & i) == 0) {
                    if ((16777216 & i) == 0) {
                        zI = qc5Var2.g(this);
                    } else {
                        zI = qc5Var2.i(this);
                    }
                    if (zI) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                i8 = i3;
                if ((i8 & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (qc5Var2.V(i8 & 1, z)) {
                    if (i11 != 0) {
                        str5 = "";
                    } else {
                        str5 = str3;
                    }
                    if (i4 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i6 != 0) {
                        ma5Var4 = mx1.c;
                    } else {
                        ma5Var4 = ma5Var2;
                    }
                    objS = qc5Var2.S();
                    if (objS == s43.a) {
                        objS = new rn2();
                        qc5Var2.o0(objS);
                    }
                    rn2 rn2Var3 = (rn2) objS;
                    r08 r08Var3 = r08.b;
                    Modifier modifierD3 = m8b.d(r08Var3, 1.0f);
                    js7 js7VarC3 = my0.c(mm5.a, false);
                    int iHashCode3 = Long.hashCode(qc5Var2.T);
                    gx8 gx8VarM3 = qc5Var2.m();
                    Modifier modifierF3 = gjf.f(qc5Var2, modifierD3);
                    m43.r.getClass();
                    f63Var = l43.b;
                    qc5Var2.i0();
                    if (qc5Var2.S) {
                        qc5Var2.l(f63Var);
                    } else {
                        qc5Var2.r0();
                    }
                    bjf.j(l43.f, qc5Var2, js7VarC3);
                    bjf.j(l43.e, qc5Var2, gx8VarM3);
                    bjf.j(l43.g, qc5Var2, Integer.valueOf(iHashCode3));
                    bjf.i(qc5Var2, l43.h);
                    bjf.j(l43.d, qc5Var2, modifierF3);
                    jjf.a(p22.a.a(rn2Var3), xse.k(813583039, new ej2(this, jh2Var2, str5, function4, y28Var, ma5Var4, z23Var2), qc5Var2), qc5Var2, 56);
                    y68 y68Var3 = azc.a;
                    c5c.d(str, naf.i(xy0.a.a(r08Var3, mm5.f), 82.0f, 0.0f, 2), 0L, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, e72.G(12.0d, null, azc.b(qv2.c(0.3f, qv2.b), tcf.d(4287731619L)), 0.0d, qc5Var2, 6, 10), qc5Var2, i8 & 14, 27648, 106492);
                    qc5Var = qc5Var2;
                    qc5Var.q(true);
                    str4 = str5;
                    ma5Var3 = ma5Var4;
                    function3 = function4;
                } else {
                    qc5Var = qc5Var2;
                    qc5Var.Y();
                    str4 = str3;
                    function3 = function2;
                    ma5Var3 = ma5Var2;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new h62(this, str, jh2Var, y28Var, str4, function3, ma5Var3, z23Var, i, i2);
                }
            }
            i3 |= 196608;
            ma5Var2 = ma5Var;
            if ((1572864 & i) == 0) {
                z23Var2 = z23Var;
                if (qc5Var2.i(z23Var2)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i3 |= i10;
            } else {
                z23Var2 = z23Var;
            }
            if ((12582912 & i) == 0) {
                if ((16777216 & i) == 0) {
                    zI = qc5Var2.g(this);
                } else {
                    zI = qc5Var2.i(this);
                }
                if (zI) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            i8 = i3;
            if ((i8 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (qc5Var2.V(i8 & 1, z)) {
                if (i11 != 0) {
                    str5 = "";
                } else {
                    str5 = str3;
                }
                if (i4 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i6 != 0) {
                    ma5Var4 = mx1.c;
                } else {
                    ma5Var4 = ma5Var2;
                }
                objS = qc5Var2.S();
                if (objS == s43.a) {
                    objS = new rn2();
                    qc5Var2.o0(objS);
                }
                rn2 rn2Var4 = (rn2) objS;
                r08 r08Var4 = r08.b;
                Modifier modifierD4 = m8b.d(r08Var4, 1.0f);
                js7 js7VarC4 = my0.c(mm5.a, false);
                int iHashCode4 = Long.hashCode(qc5Var2.T);
                gx8 gx8VarM4 = qc5Var2.m();
                Modifier modifierF4 = gjf.f(qc5Var2, modifierD4);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var2.i0();
                if (qc5Var2.S) {
                    qc5Var2.l(f63Var);
                } else {
                    qc5Var2.r0();
                }
                bjf.j(l43.f, qc5Var2, js7VarC4);
                bjf.j(l43.e, qc5Var2, gx8VarM4);
                bjf.j(l43.g, qc5Var2, Integer.valueOf(iHashCode4));
                bjf.i(qc5Var2, l43.h);
                bjf.j(l43.d, qc5Var2, modifierF4);
                jjf.a(p22.a.a(rn2Var4), xse.k(813583039, new ej2(this, jh2Var2, str5, function4, y28Var, ma5Var4, z23Var2), qc5Var2), qc5Var2, 56);
                y68 y68Var4 = azc.a;
                c5c.d(str, naf.i(xy0.a.a(r08Var4, mm5.f), 82.0f, 0.0f, 2), 0L, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, e72.G(12.0d, null, azc.b(qv2.c(0.3f, qv2.b), tcf.d(4287731619L)), 0.0d, qc5Var2, 6, 10), qc5Var2, i8 & 14, 27648, 106492);
                qc5Var = qc5Var2;
                qc5Var.q(true);
                str4 = str5;
                ma5Var3 = ma5Var4;
                function3 = function4;
            } else {
                qc5Var = qc5Var2;
                qc5Var.Y();
                str4 = str3;
                function3 = function2;
                ma5Var3 = ma5Var2;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new h62(this, str, jh2Var, y28Var, str4, function3, ma5Var3, z23Var, i, i2);
            }
        }
        i3 |= 3072;
        str3 = str2;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                function2 = function1;
                if (qc5Var2.i(function2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    ma5Var2 = ma5Var;
                    if (qc5Var2.i(ma5Var2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((1572864 & i) == 0) {
                    z23Var2 = z23Var;
                    if (qc5Var2.i(z23Var2)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i3 |= i10;
                } else {
                    z23Var2 = z23Var;
                }
                if ((12582912 & i) == 0) {
                    if ((16777216 & i) == 0) {
                        zI = qc5Var2.g(this);
                    } else {
                        zI = qc5Var2.i(this);
                    }
                    if (zI) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                i8 = i3;
                if ((i8 & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (qc5Var2.V(i8 & 1, z)) {
                    if (i11 != 0) {
                        str5 = "";
                    } else {
                        str5 = str3;
                    }
                    if (i4 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i6 != 0) {
                        ma5Var4 = mx1.c;
                    } else {
                        ma5Var4 = ma5Var2;
                    }
                    objS = qc5Var2.S();
                    if (objS == s43.a) {
                        objS = new rn2();
                        qc5Var2.o0(objS);
                    }
                    rn2 rn2Var5 = (rn2) objS;
                    r08 r08Var5 = r08.b;
                    Modifier modifierD5 = m8b.d(r08Var5, 1.0f);
                    js7 js7VarC5 = my0.c(mm5.a, false);
                    int iHashCode5 = Long.hashCode(qc5Var2.T);
                    gx8 gx8VarM5 = qc5Var2.m();
                    Modifier modifierF5 = gjf.f(qc5Var2, modifierD5);
                    m43.r.getClass();
                    f63Var = l43.b;
                    qc5Var2.i0();
                    if (qc5Var2.S) {
                        qc5Var2.l(f63Var);
                    } else {
                        qc5Var2.r0();
                    }
                    bjf.j(l43.f, qc5Var2, js7VarC5);
                    bjf.j(l43.e, qc5Var2, gx8VarM5);
                    bjf.j(l43.g, qc5Var2, Integer.valueOf(iHashCode5));
                    bjf.i(qc5Var2, l43.h);
                    bjf.j(l43.d, qc5Var2, modifierF5);
                    jjf.a(p22.a.a(rn2Var5), xse.k(813583039, new ej2(this, jh2Var2, str5, function4, y28Var, ma5Var4, z23Var2), qc5Var2), qc5Var2, 56);
                    y68 y68Var5 = azc.a;
                    c5c.d(str, naf.i(xy0.a.a(r08Var5, mm5.f), 82.0f, 0.0f, 2), 0L, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, e72.G(12.0d, null, azc.b(qv2.c(0.3f, qv2.b), tcf.d(4287731619L)), 0.0d, qc5Var2, 6, 10), qc5Var2, i8 & 14, 27648, 106492);
                    qc5Var = qc5Var2;
                    qc5Var.q(true);
                    str4 = str5;
                    ma5Var3 = ma5Var4;
                    function3 = function4;
                } else {
                    qc5Var = qc5Var2;
                    qc5Var.Y();
                    str4 = str3;
                    function3 = function2;
                    ma5Var3 = ma5Var2;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new h62(this, str, jh2Var, y28Var, str4, function3, ma5Var3, z23Var, i, i2);
                }
            }
            i3 |= 196608;
            ma5Var2 = ma5Var;
            if ((1572864 & i) == 0) {
                z23Var2 = z23Var;
                if (qc5Var2.i(z23Var2)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i3 |= i10;
            } else {
                z23Var2 = z23Var;
            }
            if ((12582912 & i) == 0) {
                if ((16777216 & i) == 0) {
                    zI = qc5Var2.g(this);
                } else {
                    zI = qc5Var2.i(this);
                }
                if (zI) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            i8 = i3;
            if ((i8 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (qc5Var2.V(i8 & 1, z)) {
                if (i11 != 0) {
                    str5 = "";
                } else {
                    str5 = str3;
                }
                if (i4 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i6 != 0) {
                    ma5Var4 = mx1.c;
                } else {
                    ma5Var4 = ma5Var2;
                }
                objS = qc5Var2.S();
                if (objS == s43.a) {
                    objS = new rn2();
                    qc5Var2.o0(objS);
                }
                rn2 rn2Var6 = (rn2) objS;
                r08 r08Var6 = r08.b;
                Modifier modifierD6 = m8b.d(r08Var6, 1.0f);
                js7 js7VarC6 = my0.c(mm5.a, false);
                int iHashCode6 = Long.hashCode(qc5Var2.T);
                gx8 gx8VarM6 = qc5Var2.m();
                Modifier modifierF6 = gjf.f(qc5Var2, modifierD6);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var2.i0();
                if (qc5Var2.S) {
                    qc5Var2.l(f63Var);
                } else {
                    qc5Var2.r0();
                }
                bjf.j(l43.f, qc5Var2, js7VarC6);
                bjf.j(l43.e, qc5Var2, gx8VarM6);
                bjf.j(l43.g, qc5Var2, Integer.valueOf(iHashCode6));
                bjf.i(qc5Var2, l43.h);
                bjf.j(l43.d, qc5Var2, modifierF6);
                jjf.a(p22.a.a(rn2Var6), xse.k(813583039, new ej2(this, jh2Var2, str5, function4, y28Var, ma5Var4, z23Var2), qc5Var2), qc5Var2, 56);
                y68 y68Var6 = azc.a;
                c5c.d(str, naf.i(xy0.a.a(r08Var6, mm5.f), 82.0f, 0.0f, 2), 0L, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, e72.G(12.0d, null, azc.b(qv2.c(0.3f, qv2.b), tcf.d(4287731619L)), 0.0d, qc5Var2, 6, 10), qc5Var2, i8 & 14, 27648, 106492);
                qc5Var = qc5Var2;
                qc5Var.q(true);
                str4 = str5;
                ma5Var3 = ma5Var4;
                function3 = function4;
            } else {
                qc5Var = qc5Var2;
                qc5Var.Y();
                str4 = str3;
                function3 = function2;
                ma5Var3 = ma5Var2;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new h62(this, str, jh2Var, y28Var, str4, function3, ma5Var3, z23Var, i, i2);
            }
        }
        i3 |= 24576;
        function2 = function1;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                ma5Var2 = ma5Var;
                if (qc5Var2.i(ma5Var2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((1572864 & i) == 0) {
                z23Var2 = z23Var;
                if (qc5Var2.i(z23Var2)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i3 |= i10;
            } else {
                z23Var2 = z23Var;
            }
            if ((12582912 & i) == 0) {
                if ((16777216 & i) == 0) {
                    zI = qc5Var2.g(this);
                } else {
                    zI = qc5Var2.i(this);
                }
                if (zI) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            i8 = i3;
            if ((i8 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (qc5Var2.V(i8 & 1, z)) {
                if (i11 != 0) {
                    str5 = "";
                } else {
                    str5 = str3;
                }
                if (i4 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i6 != 0) {
                    ma5Var4 = mx1.c;
                } else {
                    ma5Var4 = ma5Var2;
                }
                objS = qc5Var2.S();
                if (objS == s43.a) {
                    objS = new rn2();
                    qc5Var2.o0(objS);
                }
                rn2 rn2Var7 = (rn2) objS;
                r08 r08Var7 = r08.b;
                Modifier modifierD7 = m8b.d(r08Var7, 1.0f);
                js7 js7VarC7 = my0.c(mm5.a, false);
                int iHashCode7 = Long.hashCode(qc5Var2.T);
                gx8 gx8VarM7 = qc5Var2.m();
                Modifier modifierF7 = gjf.f(qc5Var2, modifierD7);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var2.i0();
                if (qc5Var2.S) {
                    qc5Var2.l(f63Var);
                } else {
                    qc5Var2.r0();
                }
                bjf.j(l43.f, qc5Var2, js7VarC7);
                bjf.j(l43.e, qc5Var2, gx8VarM7);
                bjf.j(l43.g, qc5Var2, Integer.valueOf(iHashCode7));
                bjf.i(qc5Var2, l43.h);
                bjf.j(l43.d, qc5Var2, modifierF7);
                jjf.a(p22.a.a(rn2Var7), xse.k(813583039, new ej2(this, jh2Var2, str5, function4, y28Var, ma5Var4, z23Var2), qc5Var2), qc5Var2, 56);
                y68 y68Var7 = azc.a;
                c5c.d(str, naf.i(xy0.a.a(r08Var7, mm5.f), 82.0f, 0.0f, 2), 0L, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, e72.G(12.0d, null, azc.b(qv2.c(0.3f, qv2.b), tcf.d(4287731619L)), 0.0d, qc5Var2, 6, 10), qc5Var2, i8 & 14, 27648, 106492);
                qc5Var = qc5Var2;
                qc5Var.q(true);
                str4 = str5;
                ma5Var3 = ma5Var4;
                function3 = function4;
            } else {
                qc5Var = qc5Var2;
                qc5Var.Y();
                str4 = str3;
                function3 = function2;
                ma5Var3 = ma5Var2;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new h62(this, str, jh2Var, y28Var, str4, function3, ma5Var3, z23Var, i, i2);
            }
        }
        i3 |= 196608;
        ma5Var2 = ma5Var;
        if ((1572864 & i) == 0) {
            z23Var2 = z23Var;
            if (qc5Var2.i(z23Var2)) {
                i10 = 1048576;
            } else {
                i10 = 524288;
            }
            i3 |= i10;
        } else {
            z23Var2 = z23Var;
        }
        if ((12582912 & i) == 0) {
            if ((16777216 & i) == 0) {
                zI = qc5Var2.g(this);
            } else {
                zI = qc5Var2.i(this);
            }
            if (zI) {
                i9 = 8388608;
            } else {
                i9 = 4194304;
            }
            i3 |= i9;
        }
        i8 = i3;
        if ((i8 & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (qc5Var2.V(i8 & 1, z)) {
            if (i11 != 0) {
                str5 = "";
            } else {
                str5 = str3;
            }
            if (i4 != 0) {
                function4 = null;
            } else {
                function4 = function2;
            }
            if (i6 != 0) {
                ma5Var4 = mx1.c;
            } else {
                ma5Var4 = ma5Var2;
            }
            objS = qc5Var2.S();
            if (objS == s43.a) {
                objS = new rn2();
                qc5Var2.o0(objS);
            }
            rn2 rn2Var8 = (rn2) objS;
            r08 r08Var8 = r08.b;
            Modifier modifierD8 = m8b.d(r08Var8, 1.0f);
            js7 js7VarC8 = my0.c(mm5.a, false);
            int iHashCode8 = Long.hashCode(qc5Var2.T);
            gx8 gx8VarM8 = qc5Var2.m();
            Modifier modifierF8 = gjf.f(qc5Var2, modifierD8);
            m43.r.getClass();
            f63Var = l43.b;
            qc5Var2.i0();
            if (qc5Var2.S) {
                qc5Var2.l(f63Var);
            } else {
                qc5Var2.r0();
            }
            bjf.j(l43.f, qc5Var2, js7VarC8);
            bjf.j(l43.e, qc5Var2, gx8VarM8);
            bjf.j(l43.g, qc5Var2, Integer.valueOf(iHashCode8));
            bjf.i(qc5Var2, l43.h);
            bjf.j(l43.d, qc5Var2, modifierF8);
            jjf.a(p22.a.a(rn2Var8), xse.k(813583039, new ej2(this, jh2Var2, str5, function4, y28Var, ma5Var4, z23Var2), qc5Var2), qc5Var2, 56);
            y68 y68Var8 = azc.a;
            c5c.d(str, naf.i(xy0.a.a(r08Var8, mm5.f), 82.0f, 0.0f, 2), 0L, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, e72.G(12.0d, null, azc.b(qv2.c(0.3f, qv2.b), tcf.d(4287731619L)), 0.0d, qc5Var2, 6, 10), qc5Var2, i8 & 14, 27648, 106492);
            qc5Var = qc5Var2;
            qc5Var.q(true);
            str4 = str5;
            ma5Var3 = ma5Var4;
            function3 = function4;
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
            str4 = str3;
            function3 = function2;
            ma5Var3 = ma5Var2;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new h62(this, str, jh2Var, y28Var, str4, function3, ma5Var3, z23Var, i, i2);
        }
    }

    public final fn i(w32 w32Var, float f) {
        if (w32Var instanceof u32) {
            return j(((u32) w32Var).a, 22.0d, f);
        }
        if (!(w32Var instanceof v32)) {
            x21.d();
            return null;
        }
        String str = ((v32) w32Var).a;
        if (str.length() == 0) {
            return null;
        }
        return (fn) this.a.v.invoke(str, Double.valueOf(((double) f) * 22.0d));
    }

    public final fn j(boolean z, double d, float f) {
        vf2 vf2Var;
        String str;
        nc6 nc6Var = this.a;
        if (!z) {
            return (fn) nc6Var.Z.invoke();
        }
        m92 m92Var = nc6Var.a.g().c;
        if (m92Var != null && (vf2Var = m92Var.d) != null && (str = vf2Var.e) != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                return (fn) nc6Var.v.invoke(str, Double.valueOf(d * ((double) f)));
            }
        }
        return null;
    }

    public final boolean k() {
        m92 m92Var = this.a.a.g().c;
        if (m92Var != null) {
            return m92Var.i;
        }
        return false;
    }

    public final void l(mh2 mh2Var) {
        hn2 hn2VarI = this.a.c.I();
        if (hn2VarI != null) {
            String str = mh2Var.a;
            if (str == null) {
                return;
            }
            wye.e(hn2VarI.b, null, null, new fs1(hn2VarI, str, new dz(19, this, hn2VarI, mh2Var), (jf3) null, 19), 3);
            return;
        }
        String strO = s9f.o(mh2Var, (List) ((tbb) this.d.e).getValue());
        if (strO == null) {
            return;
        }
        cl2 cl2Var = this.b;
        o32 o32VarF = cl2Var.f();
        cl2Var.r(new o32(strO, (o32VarF != null ? o32VarF.b : 0) + 1));
    }

    public final id0 n(final tm2 tm2Var, Map map, Map map2) {
        map.getClass();
        map2.getClass();
        final Map map3 = tm2Var.r;
        nc6 nc6Var = this.a;
        final z23 z23Var = nc6Var.x;
        a73 a73Var = nc6Var.w;
        yc0 yc0Var = nc6Var.g;
        ud2 ud2Var = new ud2(nc6Var.i, new vl2(this, tm2Var, 0));
        return new id0(map, map2, a73Var, new vl2(this, tm2Var, 1), tm2Var.q, new xl2(tm2Var, this), new z23(new eb5() { // from class: wl2
            @Override // defpackage.eb5
            public final Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                ks1 ks1Var = (ks1) obj;
                String str = (String) obj2;
                Double d = (Double) obj3;
                d.getClass();
                Composer composer = (Composer) obj4;
                int iIntValue = ((Integer) obj5).intValue();
                ks1Var.getClass();
                str.getClass();
                String str2 = tm2Var.b;
                jp6 jp6Var = (jp6) map3.get(ks1Var.b);
                z23Var.j(ks1Var, str, str2, jp6Var != null ? jp6Var.d() : null, d, composer, Integer.valueOf(((iIntValue << 6) & 57344) | (iIntValue & 126)));
                return iic.a;
            }
        }, true, 1306757543), yc0Var, ud2Var, new vl2(this, tm2Var, 2), tm2Var.s);
    }

    public final void o(uc2 uc2Var, w02 w02Var) throws Throwable {
        boolean zEquals;
        uc2Var.getClass();
        cl2 cl2Var = this.b;
        y68 y68Var = cl2Var.A;
        cl2Var.k();
        i08 i08Var = u12.a;
        nc6 nc6Var = this.a;
        b12 b12Var = nc6Var.a;
        u12 u12VarC = i08.C(i08Var, uc2Var, ((Boolean) nc6Var.N.invoke()).booleanValue());
        if (u12VarC != u12.g) {
            ((tbb) y68Var).setValue(new v12(uc2Var, w02Var.a, u12VarC));
            ea0 ea0Var = nc6Var.h;
            ea0Var.getClass();
            ea0Var.e(uc2Var);
            return;
        }
        ((tbb) y68Var).setValue(null);
        m92 m92Var = b12Var.g().c;
        if (m92Var != null) {
            zEquals = m92Var.b.equals("character");
        } else {
            String str = b12Var.g().b;
            zEquals = str == null ? true : str.equals(b12Var.g().d);
        }
        nc6Var.M.invoke(uc2Var.a, uc2Var.c(), d7f.c(uc2Var, w02Var, zEquals), d7f.h(uc2Var, w02Var, b12Var.g().c, zEquals));
    }
}
