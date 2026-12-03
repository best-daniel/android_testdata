package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import com.pickle.client.protocol.account.AccountApiRequestError;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e50 {
    public static final cs0 a = new cs0(-1.0f);
    public static final cs0 b = new cs0(1.0f);

    public static ye9 a(ze9 ze9Var) {
        return ze9Var instanceof ye9 ? (ye9) ze9Var : new ge0(ze9Var, 3);
    }

    public static final y68 b(zkb zkbVar, Composer composer) {
        a37 a37Var = (a37) ((qc5) composer).k(ff7.a);
        Object value = zkbVar.getValue();
        j27 lifecycle = a37Var.getLifecycle();
        h27 h27Var = h27.d;
        ym4 ym4Var = ym4.a;
        Object[] objArr = {zkbVar, lifecycle, h27Var, ym4Var};
        qc5 qc5Var = (qc5) composer;
        boolean zI = qc5Var.i(lifecycle) | qc5Var.e(h27Var.ordinal()) | qc5Var.i(ym4Var) | qc5Var.i(zkbVar);
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        if (zI || objS == j48Var) {
            pn pnVar = new pn(lifecycle, h27Var, ym4Var, zkbVar, null, 15);
            qc5Var.o0(pnVar);
            objS = pnVar;
        }
        bb5 bb5Var = (bb5) objS;
        Object objS2 = qc5Var.S();
        if (objS2 == j48Var) {
            objS2 = j.f(value);
            qc5Var.o0(objS2);
        }
        y68 y68Var = (y68) objS2;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 4);
        boolean zI2 = qc5Var.i(bb5Var);
        Object objS3 = qc5Var.S();
        if (zI2 || objS3 == j48Var) {
            objS3 = new wbb(bb5Var, y68Var, null, 3);
            qc5Var.o0(objS3);
        }
        xze.i(objArrCopyOf, (bb5) objS3, qc5Var);
        return y68Var;
    }

    public static AccountApiRequestError c(byte[] bArr, int i) {
        String strE;
        jp6 jp6VarH;
        jp6 jp6VarH2;
        jp6.Companion.getClass();
        jp6 jp6VarC = ep6.c(bArr);
        if (jp6VarC == null || (jp6VarH2 = jp6VarC.h("error")) == null || (strE = jp6VarH2.e()) == null) {
            strE = (jp6VarC == null || (jp6VarH = jp6VarC.h("detail")) == null) ? null : jp6VarH.e();
        }
        return (strE == null || strE.length() == 0) ? new AccountApiRequestError("transport", Integer.valueOf(i)) : new AccountApiRequestError(strE, Integer.valueOf(i));
    }

    public static void d(int i, int i2) {
        String strF;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strF = s21.f("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    oq3.n(oe9.j(i2, "negative size: "));
                    return;
                }
                strF = s21.f("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strF);
        }
    }

    public static void e(int i, int i2) {
        if (i < 0 || i > i2) {
            rr3.g(g(i, i2, "index"));
        }
    }

    public static void f(int i, int i2, int i3) {
        String strG;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strG = g(i, i3, "start index");
            } else {
                strG = (i2 < 0 || i2 > i3) ? g(i2, i3, "end index") : s21.f("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strG);
        }
    }

    public static String g(int i, int i2, String str) {
        if (i < 0) {
            return s21.f("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return s21.f("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        oq3.n(oe9.j(i2, "negative size: "));
        return null;
    }
}
