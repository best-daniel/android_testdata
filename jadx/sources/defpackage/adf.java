package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class adf {
    public static final Object a(jf3 jf3Var, x25 x25Var, ma5 ma5Var, Function3 function3, u25[] u25VarArr) throws Throwable {
        nw2 nw2Var = new nw2(null, x25Var, ma5Var, function3, u25VarArr);
        y25 y25Var = new y25(jf3Var, jf3Var.getContext());
        Object objC = pif.c(y25Var, true, y25Var, nw2Var);
        return objC == zh3.a ? objC : iic.a;
    }

    public static final Modifier b(Modifier modifier, h89 h89Var, rn5 rn5Var, long j, Float f) {
        modifier.getClass();
        h89Var.getClass();
        Modifier modifierE = modifier.e(new elb(rn5Var));
        modifierE.getClass();
        return k76.a(modifierE, h89Var.a, new ilb(h89Var, j, f)).e(glb.b);
    }

    public static final Modifier c(Modifier modifier, h89 h89Var, h89 h89Var2) {
        modifier.getClass();
        h89Var.getClass();
        h89Var2.getClass();
        return modifier.e(new l89(h89Var, h89Var2));
    }

    public static final h89 d(Composer composer) {
        qc5 qc5Var = (qc5) composer;
        Object objS = qc5Var.S();
        if (objS == s43.a) {
            objS = new h89();
            qc5Var.o0(objS);
        }
        return (h89) objS;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    public static final n89 e(du9 du9Var, h89 h89Var, r28 r28Var, Composer composer) {
        du9Var.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.e0(-1408395591);
        if (r28Var != null && du9Var.m0 && du9Var.z == null) {
            uk3 uk3Var = t18.a;
            if (t18.n(r28Var) == null) {
                r28Var = null;
            }
        } else {
            r28Var = null;
        }
        if (h89Var == null || r28Var == null) {
            qc5Var.q(false);
            return null;
        }
        boolean zG = qc5Var.g(h89Var) | qc5Var.g(r28Var);
        Object objS = qc5Var.S();
        if (zG || objS == s43.a) {
            objS = new n89(h89Var, r28Var);
            qc5Var.o0(objS);
        }
        n89 n89Var = (n89) objS;
        qc5Var.q(false);
        return n89Var;
    }

    public static final lr8 f(Object obj, Object obj2) {
        return new lr8(obj, obj2);
    }
}
