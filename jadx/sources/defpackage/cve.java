package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import com.pickle.client.R;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cve {
    public static final z23 a = new z23(new h33(0), false, 636288403);
    public static final z23 b = new z23(new h33(1), false, -1357803046);

    public static final void a(a69 a69Var, z23 z23Var, x9c x9cVar, z23 z23Var2, Composer composer, int i) {
        a69 a69Var2;
        int i2;
        y68 y68Var;
        boolean z;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1221877520);
        if ((i & 6) == 0) {
            a69Var2 = a69Var;
            i2 = (qc5Var.g(a69Var2) ? 4 : 2) | i;
        } else {
            a69Var2 = a69Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(z23Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? qc5Var.g(x9cVar) : qc5Var.i(x9cVar) ? 256 : 128;
        }
        int i3 = i & 3072;
        r08 r08Var = r08.b;
        if (i3 == 0) {
            i2 |= qc5Var.g(r08Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var.i(null) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= qc5Var.h(false) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= qc5Var.h(true) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= qc5Var.h(false) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= qc5Var.i(z23Var2) ? 67108864 : 33554432;
        }
        int i4 = i2;
        if (qc5Var.V(i4 & 1, (38347923 & i4) != 38347922)) {
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = xze.n(qc5Var);
                qc5Var.o0(objS);
            }
            xh3 xh3Var = (xh3) objS;
            Object objS2 = qc5Var.S();
            if (objS2 == j48Var) {
                objS2 = j.f(Boolean.FALSE);
                qc5Var.o0(objS2);
            }
            y68 y68Var2 = (y68) objS2;
            js7 js7VarC = my0.c(mm5.a, false);
            int iB = cjf.b(qc5Var);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, r08Var);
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
            nr nrVar = l43.g;
            if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB))) {
                hh3.v(iB, qc5Var, iB, nrVar);
            }
            bjf.j(l43.d, qc5Var, modifierF);
            if (x9cVar.b()) {
                qc5Var.e0(-1891243071);
                y68Var = y68Var2;
                c(a69Var2, x9cVar, xh3Var, false, y68Var, z23Var, qc5Var, (i4 & 14) | 196608 | ((i4 >> 3) & 112) | ((i4 >> 6) & 896) | ((i4 << 15) & 3670016));
                z = false;
                qc5Var.q(false);
            } else {
                y68Var = y68Var2;
                z = false;
                qc5Var.e0(-1890863476);
                qc5Var.q(false);
            }
            d(x9cVar, y68Var, z23Var2, qc5Var, ((i4 >> 18) & 14) | 384 | ((i4 >> 3) & 112) | ((i4 >> 12) & 7168) | (57344 & (i4 << 3)) | ((i4 >> 9) & 458752));
            qc5Var.q(true);
            boolean z2 = ((i4 & 896) == 256 || ((i4 & 512) != 0 && qc5Var.i(x9cVar))) ? true : z;
            Object objS3 = qc5Var.S();
            if (z2 || objS3 == j48Var) {
                objS3 = new y1(x9cVar, 12);
                qc5Var.o0(objS3);
            }
            xze.c(x9cVar, (Function1) objS3, qc5Var);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new gr0(a69Var, z23Var, x9cVar, z23Var2, i);
        }
    }

    public static final void b(z80 z80Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(285792765);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var2.g(z80Var) : qc5Var2.i(z80Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (qc5Var2.V(i2 & 1, (i2 & 3) != 2)) {
            nr4 nr4Var = z80Var.c;
            rd6 rd6Var = z80Var.d;
            g9c g9cVar = rd6Var.c;
            yaa yaaVar = new yaa(z80Var.a);
            String strA = ((c13) yaaVar.c).a(nr4Var);
            long j = ((qv2) qc5Var2.k(lf5.a)).a;
            LinkedHashMap linkedHashMap = g9cVar.a;
            c9c c9cVar = (c9c) linkedHashMap.get("textPrimary");
            long jA = c9cVar != null ? lf5.a(c9cVar, j) : j;
            c9c c9cVar2 = (c9c) linkedHashMap.get("surfaceSelected");
            long jA2 = c9cVar2 != null ? lf5.a(c9cVar2, j) : qv2.i;
            c9c c9cVar3 = (c9c) linkedHashMap.get("surfaceControl");
            long jA3 = c9cVar3 != null ? lf5.a(c9cVar3, j) : qv2.i;
            c9c c9cVar4 = (c9c) linkedHashMap.get("borderControl");
            long jA4 = c9cVar4 != null ? lf5.a(c9cVar4, j) : qv2.i;
            boolean z = ((pc6) qc5Var2.k(sd6.a)).q || rg6.d(z80Var.b.S, Boolean.TRUE);
            float f = pra.a;
            yv2 yv2Var = (yv2) qc5Var2.k(aw2.a);
            nra nraVar = yv2Var.a0;
            if (nraVar == null) {
                zv2 zv2Var = sbf.g;
                long jB = aw2.b(yv2Var, zv2Var);
                long jB2 = aw2.b(yv2Var, sbf.h);
                zv2 zv2Var2 = sbf.e;
                long jB3 = aw2.b(yv2Var, zv2Var2);
                long j2 = qv2.i;
                long jB4 = aw2.b(yv2Var, sbf.j);
                long jB5 = aw2.b(yv2Var, zv2Var2);
                long jB6 = aw2.b(yv2Var, zv2Var);
                zv2 zv2Var3 = sbf.a;
                long jB7 = aw2.b(yv2Var, zv2Var3);
                float f2 = sbf.b;
                long jC = qv2.c(f2, jB7);
                long jB8 = aw2.b(yv2Var, zv2Var2);
                float f3 = sbf.c;
                nraVar = new nra(jB, jB2, jB3, j2, jB4, jB5, jB6, jC, qv2.c(f3, jB8), j2, qv2.c(f2, aw2.b(yv2Var, zv2Var3)), qv2.c(f3, aw2.b(yv2Var, zv2Var2)));
                yv2Var.a0 = nraVar;
            }
            long j3 = jA2 != 16 ? jA2 : nraVar.a;
            long j4 = jA != 16 ? jA : nraVar.b;
            long j5 = jA4 != 16 ? jA4 : nraVar.c;
            long j6 = jA3 != 16 ? jA3 : nraVar.d;
            long j7 = jA != 16 ? jA : nraVar.e;
            long j8 = jA4 != 16 ? jA4 : nraVar.f;
            long j9 = jA2 != 16 ? jA2 : nraVar.g;
            long j10 = jA != 16 ? jA : nraVar.h;
            long j11 = jA4 != 16 ? jA4 : nraVar.i;
            long j12 = jA3 != 16 ? jA3 : nraVar.j;
            long j13 = jA != 16 ? jA : nraVar.k;
            if (jA4 == 16) {
                jA4 = nraVar.l;
            }
            nra nraVar2 = new nra(j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, jA4);
            tz8 tz8Var = tz8.a;
            qc5Var = qc5Var2;
            jjf.a(kb6.c.a(new ja4(Float.NaN)), xse.k(1580768573, new ox6(z80Var, nr4Var, g9cVar, ((a13) yaaVar.b).a, strA, rd6Var, yaaVar, z, nraVar2, tz8.e(z80Var.b, jA, 0.0d, null, null, 0, null, qc5Var2, 12582912, 124)), qc5Var), qc5Var, 56);
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new og5(z80Var, i, 27);
        }
    }

    public static final void c(a69 a69Var, x9c x9cVar, xh3 xh3Var, boolean z, y68 y68Var, z23 z23Var, Composer composer, int i) {
        int i2;
        a69 a69Var2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1413720282);
        if ((i & 6) == 0) {
            i2 = (qc5Var.g(a69Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var.g(x9cVar) : qc5Var.i(x9cVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.i(null) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var.i(xh3Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var.h(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= qc5Var.g(y68Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= qc5Var.i(z23Var) ? 1048576 : 524288;
        }
        int i3 = 0;
        int i4 = 1;
        if (qc5Var.V(i2 & 1, (599187 & i2) != 599186)) {
            String strI = j5f.i(qc5Var, R.string.tooltip_description);
            boolean zI = ((i2 & 112) == 32 || ((i2 & 64) != 0 && qc5Var.i(x9cVar))) | ((i2 & 896) == 256) | qc5Var.i(xh3Var) | ((458752 & i2) == 131072);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new ol0(i4, x9cVar, xh3Var, y68Var);
                qc5Var.o0(objS);
            }
            a69Var2 = a69Var;
            bp.a(a69Var2, (ma5) objS, new b69(z, bpa.a, true, 0), xse.k(-1287705660, new ir0(i3, strI, z23Var), qc5Var), qc5Var, (i2 & 14) | 3072, 0);
        } else {
            a69Var2 = a69Var;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new hr0(a69Var2, x9cVar, xh3Var, z, y68Var, z23Var, i);
        }
    }

    public static final void d(x9c x9cVar, y68 y68Var, z23 z23Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1873232064);
        int i3 = 1;
        int i4 = 4;
        if ((i & 6) == 0) {
            i2 = (qc5Var.h(true) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var.g(x9cVar) : qc5Var.i(x9cVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.g(y68Var) ? 256 : 128;
        }
        int i5 = 0;
        if ((i & 3072) == 0) {
            i2 |= qc5Var.h(false) ? 2048 : 1024;
        }
        int i6 = i & 24576;
        r08 r08Var = r08.b;
        if (i6 == 0) {
            i2 |= qc5Var.g(r08Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= qc5Var.i(z23Var) ? 131072 : 65536;
        }
        if (qc5Var.V(i2 & 1, (74899 & i2) != 74898)) {
            Object objS = qc5Var.S();
            if (objS == s43.a) {
                objS = xze.n(qc5Var);
                qc5Var.o0(objS);
            }
            xh3 xh3Var = (xh3) objS;
            Modifier modifierF = p6f.f(n1f.f(wtb.a(wtb.a(r08Var, x9cVar, new nr0(x9cVar, i5)), x9cVar, new nr0(x9cVar, i3)).e(new ms8(new dz(i4, j5f.i(qc5Var, R.string.tooltip_label), xh3Var, x9cVar))), new o1(11, xh3Var, x9cVar)), new pr0(i5, x9cVar, y68Var));
            js7 js7VarC = my0.c(mm5.a, false);
            int iB = cjf.b(qc5Var);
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
            nr nrVar = l43.g;
            if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB))) {
                hh3.v(iB, qc5Var, iB, nrVar);
            }
            bjf.j(l43.d, qc5Var, modifierF2);
            hh3.u((i2 >> 15) & 14, z23Var, qc5Var, true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new xg(x9cVar, y68Var, z23Var, i);
        }
    }

    public static final void e(z86 z86Var, p76 p76Var, an8 an8Var, o76 o76Var, the theVar, long j) {
        float fIntBitsToFloat;
        g68 g68Var = (g68) theVar.c;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (p76Var.c >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (p76Var.c & 4294967295L));
        if (f(p76Var)) {
            theVar.b = 0;
            g68Var.d();
        }
        if (!g(p76Var) && !f(p76Var)) {
            if (g68Var.b == 3) {
                int i = theVar.b;
                theVar.b = i + 1;
                g68Var.n(i, p76Var);
            } else {
                g68Var.a(p76Var);
            }
            if (theVar.b == 3) {
                theVar.b = 0;
            }
            Object[] objArr = g68Var.a;
            int i2 = g68Var.b;
            float fIntBitsToFloat4 = 0.0f;
            for (int i3 = 0; i3 < i2; i3++) {
                fIntBitsToFloat4 += Float.intBitsToFloat((int) (((p76) objArr[i3]).c >> 32));
            }
            int i4 = g68Var.b;
            fIntBitsToFloat2 = fIntBitsToFloat4 / i4;
            Object[] objArr2 = g68Var.a;
            float fIntBitsToFloat5 = 0.0f;
            for (int i5 = 0; i5 < i4; i5++) {
                fIntBitsToFloat5 += Float.intBitsToFloat((int) (((p76) objArr2[i5]).c & 4294967295L));
            }
            fIntBitsToFloat3 = fIntBitsToFloat5 / g68Var.b;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L);
        if (an8Var != null) {
            int i6 = o76Var.a;
            if (i6 == 1) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
            } else if (i6 == 2) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
            }
            jFloatToRawIntBits = an8Var == an8.b ? (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) : (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
        }
        z86Var.t(p76Var.b, nh8.g(jFloatToRawIntBits, j));
    }

    public static final boolean f(p76 p76Var) {
        return !p76Var.h && p76Var.d;
    }

    public static final boolean g(p76 p76Var) {
        return p76Var.h && !p76Var.d;
    }

    public static final long h(p76 p76Var, an8 an8Var, o76 o76Var, boolean z) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j;
        long j2 = p76Var.g;
        if (an8Var != null) {
            int i = o76Var.a;
            if (i == 1) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
            } else if (i == 2) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j2 & 4294967295L));
            }
            if (an8Var == an8.b) {
                long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
                jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                j = jFloatToRawIntBits2 << 32;
            } else {
                long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
                jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
                j = jFloatToRawIntBits3 << 32;
            }
            j2 = j | (jFloatToRawIntBits & 4294967295L);
        }
        long jF = nh8.f(i(p76Var, an8Var, o76Var), j2);
        if (z || !p76Var.i) {
            return jF;
        }
        return 0L;
    }

    public static final long i(p76 p76Var, an8 an8Var, o76 o76Var) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j;
        if (an8Var == null) {
            return p76Var.c;
        }
        int i = o76Var.a;
        if (i == 1) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (p76Var.c >> 32));
        } else {
            if (i != 2) {
                return p76Var.c;
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (p76Var.c & 4294967295L));
        }
        if (an8Var == an8.b) {
            long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
            jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
            j = jFloatToRawIntBits2 << 32;
        } else {
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
            jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
            j = jFloatToRawIntBits3 << 32;
        }
        return j | (4294967295L & jFloatToRawIntBits);
    }
}
