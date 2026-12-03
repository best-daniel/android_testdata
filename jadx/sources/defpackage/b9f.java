package defpackage;

import android.opengl.Matrix;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b9f {
    public static final float[][] a = {new float[]{1.0f, 0.0f, 0.0f, 1.0f}, new float[]{-1.0f, 0.0f, 0.0f, 1.0f}, new float[]{0.0f, 1.0f, 0.0f, 1.0f}, new float[]{0.0f, -1.0f, 0.0f, 1.0f}, new float[]{0.0f, 0.0f, 1.0f, 1.0f}, new float[]{0.0f, 0.0f, -1.0f, 1.0f}};

    public static final void a(z80 z80Var, Composer composer, int i) {
        int i2;
        rd6 rd6Var = z80Var.d;
        g9c g9cVar = rd6Var.c;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1741277099);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(z80Var) : qc5Var.i(z80Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = 0;
        if (!qc5Var.V(i2 & 1, (i2 & 3) != 2)) {
            qc5Var.Y();
        } else {
            if (rd6Var.a.k != null) {
                sm9 sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new og5(z80Var, i, 7);
                    return;
                }
                return;
            }
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = yl3.a(0.0f);
                qc5Var.o0(objS);
            }
            yr yrVar = (yr) objS;
            Object objS2 = qc5Var.S();
            if (objS2 == j48Var) {
                objS2 = j.f(Boolean.FALSE);
                qc5Var.o0(objS2);
            }
            y68 y68Var = (y68) objS2;
            boolean zI = qc5Var.i(yrVar);
            Object objS3 = qc5Var.S();
            if (zI || objS3 == j48Var) {
                objS3 = new he7(yrVar, y68Var, null, i3);
                qc5Var.o0(objS3);
            }
            xze.f((bb5) objS3, qc5Var, iic.a);
            ma5 ma5VarG = kmf.g(0.9d, false, ((Boolean) y68Var.getValue()).booleanValue(), qc5Var, 0);
            c9c c9cVar = (c9c) g9cVar.a.get("surfaceFillFaint");
            long jA = c9cVar != null ? lf5.a(c9cVar, qv2.b) : qv2.d;
            Double d = (Double) g9cVar.d.get("radiusCard");
            double dDoubleValue = d != null ? d.doubleValue() : 0.0d;
            Modifier modifier = z80Var.f;
            r28 r28Var = ipb.a;
            long j = jA;
            Modifier modifierD = ipb.d(z80Var.b, z80Var.c, g9cVar, null, null, null, null, null, null, qc5Var, 0, 1016);
            qc5Var = qc5Var;
            Modifier modifierE = modifier.e(modifierD);
            js7 js7VarC = my0.c(mm5.a, false);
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
            bjf.j(l43.f, qc5Var, js7VarC);
            bjf.j(l43.e, qc5Var, gx8VarM);
            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
            bjf.i(qc5Var, l43.h);
            bjf.j(l43.d, qc5Var, modifierF);
            Modifier modifierF2 = m8b.f(m8b.d(xbf.i(r08.b, 24.0f, 32.0f), 1.0f), 180.0f);
            boolean zI2 = qc5Var.i(yrVar) | qc5Var.g(ma5VarG);
            Object objS4 = qc5Var.S();
            if (zI2 || objS4 == j48Var) {
                objS4 = new e86(15, yrVar, ma5VarG);
                qc5Var.o0(objS4);
            }
            my0.a(dmd.b(w2f.e(modifierF2, (Function1) objS4), j, new qn5(dDoubleValue, dDoubleValue, dDoubleValue, dDoubleValue).a()), qc5Var, 0);
            qc5Var.q(true);
        }
        sm9 sm9VarU2 = qc5Var.u();
        if (sm9VarU2 != null) {
            sm9VarU2.d = new og5(z80Var, i, 8);
        }
    }

    public static final void b(boolean z, eu9 eu9Var, l3c l3cVar, Composer composer, int i) {
        int i2;
        g5c g5cVarD;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1344558920);
        if ((i & 6) == 0) {
            i2 = (qc5Var.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.e(eu9Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.i(l3cVar) ? 256 : 128;
        }
        int i3 = 1;
        if (qc5Var.V(i2 & 1, (i2 & 147) != 146)) {
            int i4 = i2 & 14;
            boolean zG = (i4 == 4) | qc5Var.g(l3cVar);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (zG || objS == j48Var) {
                objS = new hta(l3cVar, z);
                qc5Var.o0(objS);
            }
            j2c j2cVar = (j2c) objS;
            boolean zI = qc5Var.i(l3cVar) | (i4 == 4);
            Object objS2 = qc5Var.S();
            if (zI || objS2 == j48Var) {
                objS2 = new m3c(l3cVar, z);
                qc5Var.o0(objS2);
            }
            sh8 sh8Var = (sh8) objS2;
            boolean zG2 = p5c.g(l3cVar.l().b);
            int i5 = (int) (z ? l3cVar.l().b >> 32 : l3cVar.l().b & 4294967295L);
            t17 t17Var = l3cVar.d;
            float fL = (t17Var == null || (g5cVarD = t17Var.d()) == null) ? 0.0f : u9f.l(g5cVarD.a, i5);
            boolean zI2 = qc5Var.i(j2cVar);
            Object objS3 = qc5Var.S();
            if (zI2 || objS3 == j48Var) {
                objS3 = new qsa(j2cVar, i3);
                qc5Var.o0(objS3);
            }
            mwc.b(sh8Var, z, eu9Var, zG2, 0L, fL, wtb.a(r08.b, j2cVar, (PointerInputEventHandler) objS3), qc5Var, (i2 << 3) & 1008);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new qp(z, eu9Var, l3cVar, i, 6);
        }
    }

    public static float[] c(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        crf.c("Expecting 4 plane parameters", fArr2.length == 4);
        float f = fArr[0];
        float f2 = fArr3[0];
        float f3 = fArr2[0];
        float f4 = fArr[1];
        float f5 = fArr3[1];
        float f6 = fArr2[1];
        float f7 = fArr[2];
        float f8 = fArr3[2];
        float f9 = fArr2[2];
        float f10 = ((f7 - f8) * f9) + ((f4 - f5) * f6) + ((f - f2) * f3);
        float f11 = fArr4[0] - f2;
        float f12 = fArr4[1] - f5;
        float f13 = fArr4[2] - f8;
        float f14 = f10 / ((f9 * f13) + ((f6 * f12) + (f3 * f11)));
        return new float[]{(f11 * f14) + f2, (f12 * f14) + f5, (f13 * f14) + f8, 1.0f};
    }

    public static a8b d(int i, int i2, List list) {
        crf.c("inputWidth must be positive", i > 0);
        crf.c("inputHeight must be positive", i2 > 0);
        a8b a8bVar = new a8b(i, i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            a8bVar = ((sr7) list.get(i3)).e(a8bVar.a, a8bVar.b);
        }
        return a8bVar;
    }

    public static boolean e(float[] fArr, float[] fArr2) {
        crf.c("Expecting 4 plane parameters", fArr2.length == 4);
        return (fArr2[2] * fArr[2]) + ((fArr2[1] * fArr[1]) + (fArr2[0] * fArr[0])) <= fArr2[3];
    }

    public static final boolean f(l3c l3cVar, boolean z) {
        uv6 uv6VarC;
        t17 t17Var = l3cVar.d;
        if (t17Var == null || (uv6VarC = t17Var.c()) == null) {
            return false;
        }
        return ro1.b(ro1.f(uv6VarC), l3cVar.j(z));
    }

    public static sf2 g(List list, uc2 uc2Var, List list2) {
        list.getClass();
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (rg6.d(((bu1) it.next()).a.a, uc2Var.a)) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            lr8 lr8Var = (lr8) it2.next();
            String str = (String) lr8Var.a;
            List list3 = (List) lr8Var.b;
            int i2 = 0;
            for (Object obj : list3) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    kv2.s();
                    throw null;
                }
                uc2 uc2Var2 = (uc2) obj;
                if (!map.containsKey(uc2Var2.a)) {
                    map.put(uc2Var2.a, new jd2(new x32(str, i2), list3));
                }
                i2 = i3;
            }
        }
        return new sf2(list, i, map);
    }

    public static up9 h(float[] fArr, b66 b66Var) {
        kcf.a(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i = 0;
        int i2 = 0;
        while (i < b66Var.size()) {
            float[] fArr2 = new float[4];
            float[] fArr3 = fArr;
            Matrix.multiplyMV(fArr2, 0, fArr3, 0, (float[]) b66Var.get(i), 0);
            float f = fArr2[0];
            float f2 = fArr2[3];
            fArr2[0] = f / f2;
            fArr2[1] = fArr2[1] / f2;
            fArr2[2] = fArr2[2] / f2;
            fArr2[3] = 1.0f;
            int i3 = i2 + 1;
            int iF = t56.f(objArrCopyOf.length, i3);
            if (iF > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iF);
            }
            objArrCopyOf[i2] = fArr2;
            i++;
            i2 = i3;
            fArr = fArr3;
        }
        return b66.n(i2, objArrCopyOf);
    }
}
