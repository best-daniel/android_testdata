package defpackage;

import android.graphics.Matrix;
import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.c;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.UUID;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i48 {
    public static final i30 a = new i30("Done", "완료", "完了", "Tamamlandı", "已完成");
    public static final i30 b = new i30("Focus session complete", "집중 세션이 끝났어요", "集中セッションが終了しました", "Odak seansı tamamlandı", "專注時段已完成");
    public static final i30 c = new i30("Focus session", "집중 세션", "集中セッション", "Odak seansı", "專注時段");

    /* JADX WARN: Code duplicated, block: B:24:0x0044  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:46:0x0105  */
    /* JADX WARN: Code duplicated, block: B:47:0x0107  */
    /* JADX WARN: Code duplicated, block: B:51:0x0110  */
    /* JADX WARN: Code duplicated, block: B:55:0x0124  */
    /* JADX WARN: Code duplicated, block: B:57:0x0132  */
    /* JADX WARN: Code duplicated, block: B:60:0x013e  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    public static final void b(ma5 ma5Var, m44 m44Var, z23 z23Var, Composer composer, int i, int i2) {
        int i3;
        m44 m44Var2;
        int i4;
        boolean z;
        z23 z23Var2;
        m44 m44Var3;
        sm9 sm9VarU;
        View view;
        p24 p24Var;
        vv6 vv6Var;
        c cVarH;
        y68 y68VarG;
        Object objS;
        j48 j48Var;
        Object obj;
        UUID uuid;
        boolean zG;
        Object objS2;
        p44 p44Var;
        boolean zI;
        int i5;
        Object obj2;
        int i6;
        int i7;
        Object obj3;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(826668973);
        int i8 = 2;
        if ((i & 6) == 0) {
            i3 = i | (qc5Var.i(ma5Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                m44Var2 = m44Var;
                i3 |= qc5Var.g(m44Var2) ? 32 : 16;
            }
            i4 = i3;
            if ((i4 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (qc5Var.V(i4 & 1, z)) {
                if (i9 != 0) {
                    m44Var3 = new m44();
                } else {
                    m44Var3 = m44Var2;
                }
                view = (View) qc5Var.k(AndroidCompositionLocals_androidKt.f);
                p24Var = (p24) qc5Var.k(h63.h);
                vv6Var = (vv6) qc5Var.k(h63.n);
                cVarH = cjf.h(qc5Var);
                z23Var2 = z23Var;
                y68VarG = j.g(z23Var2, qc5Var);
                Object[] objArr = new Object[0];
                objS = qc5Var.S();
                j48Var = s43.a;
                obj = objS;
                if (objS == j48Var) {
                    h1 h1Var = h1.y1;
                    qc5Var.o0(h1Var);
                    obj = h1Var;
                }
                uuid = (UUID) qr7.k(objArr, (ma5) obj, qc5Var);
                zG = qc5Var.g(view) | qc5Var.g(p24Var) | qc5Var.e(m44Var3.g) | qc5Var.g(null);
                objS2 = qc5Var.S();
                if (zG || objS2 == j48Var) {
                    p44 p44Var2 = new p44(ma5Var, m44Var3, view, vv6Var, p24Var, uuid);
                    z23 z23Var3 = new z23(new c2(y68VarG, i8), true, -1338939603);
                    j44 j44Var = p44Var2.X;
                    j44Var.setParentCompositionContext(cVarH);
                    ((tbb) j44Var.B1).setValue(z23Var3);
                    j44Var.F1 = true;
                    j44Var.d();
                    qc5Var.o0(p44Var2);
                    objS2 = p44Var2;
                }
                p44Var = (p44) objS2;
                zI = qc5Var.i(p44Var);
                Object objS3 = qc5Var.S();
                if (!zI || objS3 == j48Var) {
                    i5 = 0;
                    em emVar = new em(p44Var, i5);
                    qc5Var.o0(emVar);
                    obj2 = emVar;
                } else {
                    i5 = 0;
                    obj2 = objS3;
                }
                xze.c(p44Var, (Function1) obj2, qc5Var);
                boolean zI2 = qc5Var.i(p44Var);
                if ((i4 & 14) == 4) {
                    i6 = 1;
                } else {
                    i6 = i5;
                }
                i7 = (zI2 ? 1 : 0) | i6 | ((i4 & 112) != 32 ? i5 : 1) | (qc5Var.e(vv6Var.ordinal()) ? 1 : 0);
                Object objS4 = qc5Var.S();
                obj3 = objS4;
                if (i7 == 0 || objS4 == j48Var) {
                    fm fmVar = new fm(p44Var, ma5Var, m44Var3, vv6Var);
                    qc5Var.o0(fmVar);
                    obj3 = fmVar;
                }
                xze.j((ma5) obj3, qc5Var);
            } else {
                z23Var2 = z23Var;
                qc5Var.Y();
                m44Var3 = m44Var2;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new gm(ma5Var, m44Var3, z23Var2, i, i2, 0);
            }
        }
        i3 |= 48;
        m44Var2 = m44Var;
        i4 = i3;
        if ((i4 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (qc5Var.V(i4 & 1, z)) {
            if (i9 != 0) {
                m44Var3 = new m44();
            } else {
                m44Var3 = m44Var2;
            }
            view = (View) qc5Var.k(AndroidCompositionLocals_androidKt.f);
            p24Var = (p24) qc5Var.k(h63.h);
            vv6Var = (vv6) qc5Var.k(h63.n);
            cVarH = cjf.h(qc5Var);
            z23Var2 = z23Var;
            y68VarG = j.g(z23Var2, qc5Var);
            Object[] objArr2 = new Object[0];
            objS = qc5Var.S();
            j48Var = s43.a;
            obj = objS;
            if (objS == j48Var) {
                h1 h1Var2 = h1.y1;
                qc5Var.o0(h1Var2);
                obj = h1Var2;
            }
            uuid = (UUID) qr7.k(objArr2, (ma5) obj, qc5Var);
            zG = qc5Var.g(view) | qc5Var.g(p24Var) | qc5Var.e(m44Var3.g) | qc5Var.g(null);
            objS2 = qc5Var.S();
            if (zG) {
                p44 p44Var3 = new p44(ma5Var, m44Var3, view, vv6Var, p24Var, uuid);
                z23 z23Var4 = new z23(new c2(y68VarG, i8), true, -1338939603);
                j44 j44Var2 = p44Var3.X;
                j44Var2.setParentCompositionContext(cVarH);
                ((tbb) j44Var2.B1).setValue(z23Var4);
                j44Var2.F1 = true;
                j44Var2.d();
                qc5Var.o0(p44Var3);
                objS2 = p44Var3;
            } else {
                p44 p44Var4 = new p44(ma5Var, m44Var3, view, vv6Var, p24Var, uuid);
                z23 z23Var5 = new z23(new c2(y68VarG, i8), true, -1338939603);
                j44 j44Var3 = p44Var4.X;
                j44Var3.setParentCompositionContext(cVarH);
                ((tbb) j44Var3.B1).setValue(z23Var5);
                j44Var3.F1 = true;
                j44Var3.d();
                qc5Var.o0(p44Var4);
                objS2 = p44Var4;
            }
            p44Var = (p44) objS2;
            zI = qc5Var.i(p44Var);
            Object objS5 = qc5Var.S();
            if (zI) {
                i5 = 0;
                em emVar2 = new em(p44Var, i5);
                qc5Var.o0(emVar2);
                obj2 = emVar2;
            } else {
                i5 = 0;
                em emVar3 = new em(p44Var, i5);
                qc5Var.o0(emVar3);
                obj2 = emVar3;
            }
            xze.c(p44Var, (Function1) obj2, qc5Var);
            boolean zI3 = qc5Var.i(p44Var);
            if ((i4 & 14) == 4) {
                i6 = 1;
            } else {
                i6 = i5;
            }
            i7 = (zI3 ? 1 : 0) | i6 | ((i4 & 112) != 32 ? i5 : 1) | (qc5Var.e(vv6Var.ordinal()) ? 1 : 0);
            Object objS6 = qc5Var.S();
            obj3 = objS6;
            if (i7 == 0) {
                fm fmVar2 = new fm(p44Var, ma5Var, m44Var3, vv6Var);
                qc5Var.o0(fmVar2);
                obj3 = fmVar2;
            } else {
                fm fmVar3 = new fm(p44Var, ma5Var, m44Var3, vv6Var);
                qc5Var.o0(fmVar3);
                obj3 = fmVar3;
            }
            xze.j((ma5) obj3, qc5Var);
        } else {
            z23Var2 = z23Var;
            qc5Var.Y();
            m44Var3 = m44Var2;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new gm(ma5Var, m44Var3, z23Var2, i, i2, 0);
        }
    }

    public static final void c(Modifier modifier, bb5 bb5Var, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1090521195);
        int i2 = (qc5Var.g(modifier) ? 4 : 2) | i | (qc5Var.i(bb5Var) ? 32 : 16);
        int i3 = 1;
        if (qc5Var.V(i2 & 1, (i2 & 19) != 18)) {
            Object objS = qc5Var.S();
            if (objS == s43.a) {
                objS = im.b;
                qc5Var.o0(objS);
            }
            js7 js7Var = (js7) objS;
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifier);
            m43.r.getClass();
            f63 f63Var = l43.b;
            int i4 = (((((i2 << 3) & 112) | (((i2 >> 3) & 14) | 384)) << 6) & 896) | 6;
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
            bb5Var.invoke(qc5Var, Integer.valueOf((i4 >> 6) & 14));
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new tl(modifier, bb5Var, i, i3);
        }
    }

    public static float[] d(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        return new float[]{fArr[0], fArr[3], 0.0f, fArr[6], fArr[1], fArr[4], 0.0f, fArr[7], 0.0f, 0.0f, 1.0f, 0.0f, fArr[2], fArr[5], 0.0f, fArr[8]};
    }

    public static float e(sr9 sr9Var) {
        int iOrdinal = sr9Var.ordinal();
        if (iOrdinal == 0) {
            return 1.0f;
        }
        if (iOrdinal == 1) {
            return 0.0f;
        }
        if (iOrdinal == 2) {
            return 0.5625f;
        }
        g8a.b();
        return 0.0f;
    }

    public abstract View f(int i);

    public abstract boolean g();
}
