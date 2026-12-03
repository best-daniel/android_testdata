package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class as {
    public static final rib a = uhd.g(0.0f, 0.0f, null, 7);

    static {
        Map map = vuc.a;
        new ja4(0.4f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
    }

    public static final ykb a(float f, rib ribVar, Composer composer) {
        return c(new ja4(f), mof.c, ribVar, null, "DpAnimation", composer, 0, 8);
    }

    public static final ykb b(float f, f05 f05Var, String str, Composer composer, int i, int i2) {
        f05 f05Var2;
        if ((i2 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        if (f05Var == a) {
            qc5 qc5Var = (qc5) composer;
            qc5Var.e0(1144115775);
            boolean zD = qc5Var.d(0.01f);
            Object objS = qc5Var.S();
            if (zD || objS == s43.a) {
                objS = uhd.g(0.0f, 0.0f, Float.valueOf(0.01f), 3);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            f05Var2 = (rib) objS;
        } else {
            qc5 qc5Var2 = (qc5) composer;
            qc5Var2.e0(1144225701);
            qc5Var2.q(false);
            f05Var2 = f05Var;
        }
        return c(Float.valueOf(f), mof.a, f05Var2, null, str2, composer, (i << 3) & 57344, 0);
    }

    public static final ykb c(Object obj, xec xecVar, fu fuVar, Float f, String str, Composer composer, int i, int i2) {
        if ((i2 & 8) != 0) {
            f = null;
        }
        qc5 qc5Var = (qc5) composer;
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        if (objS == j48Var) {
            objS = j.f(null);
            qc5Var.o0(objS);
        }
        y68 y68Var = (y68) objS;
        Object objS2 = qc5Var.S();
        if (objS2 == j48Var) {
            objS2 = new yr(obj, xecVar, f);
            qc5Var.o0(objS2);
        }
        yr yrVar = (yr) objS2;
        y68 y68VarG = j.g(null, qc5Var);
        if (f != null && (fuVar instanceof rib)) {
            rib ribVar = (rib) fuVar;
            if (!rg6.d(ribVar.c, f)) {
                fuVar = new rib(ribVar.a, ribVar.b, f);
            }
        }
        y68 y68VarG2 = j.g(fuVar, qc5Var);
        Object objS3 = qc5Var.S();
        if (objS3 == j48Var) {
            objS3 = a4f.a(-1, null, null, 6);
            qc5Var.o0(objS3);
        }
        wo1 wo1Var = (wo1) objS3;
        boolean zI = qc5Var.i(wo1Var) | qc5Var.i(obj);
        Object objS4 = qc5Var.S();
        if (zI || objS4 == j48Var) {
            objS4 = new m8(3, wo1Var, obj);
            qc5Var.o0(objS4);
        }
        xze.j((ma5) objS4, qc5Var);
        boolean zI2 = qc5Var.i(wo1Var) | qc5Var.i(yrVar) | qc5Var.g(y68VarG2) | qc5Var.g(y68VarG);
        Object objS5 = qc5Var.S();
        if (zI2 || objS5 == j48Var) {
            zr zrVar = new zr(wo1Var, yrVar, y68VarG2, y68VarG, (jf3) null, 0);
            qc5Var.o0(zrVar);
            objS5 = zrVar;
        }
        xze.f((bb5) objS5, qc5Var, wo1Var);
        ykb ykbVar = (ykb) y68Var.getValue();
        return ykbVar == null ? yrVar.c : ykbVar;
    }
}
