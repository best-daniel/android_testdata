package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i1f {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final int b = 9;
    public static final int c = 10;
    public static final int d = 12;

    public static final void a(Composer composer, Modifier modifier) {
        im imVar = im.m;
        qc5 qc5Var = (qc5) composer;
        int iHashCode = Long.hashCode(qc5Var.T);
        Modifier modifierF = gjf.f(composer, modifier);
        gx8 gx8VarM = qc5Var.m();
        m43.r.getClass();
        f63 f63Var = l43.b;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.i0();
        if (qc5Var2.S) {
            qc5Var2.l(f63Var);
        } else {
            qc5Var2.r0();
        }
        bjf.j(l43.f, composer, imVar);
        bjf.j(l43.e, composer, gx8VarM);
        bjf.i(composer, l43.h);
        bjf.j(l43.d, composer, modifierF);
        bjf.j(l43.g, composer, Integer.valueOf(iHashCode));
        qc5Var2.q(true);
    }

    public static final ue1 b(String str, String str2, ti0 ti0Var) {
        str.getClass();
        ArrayList arrayListP = kv2.p(str);
        if (str2 != null) {
            arrayListP.add(str2);
        }
        return new ue1(arrayListP, ti0Var);
    }

    public static final ue1 c(nc ncVar, nc ncVar2) {
        String strG = ncVar2 != null ? ncVar2.a.g() : null;
        ti0 ti0Var = ((dd1) ncVar.c).a;
        String strG2 = ncVar.a.g();
        strG2.getClass();
        return b(strG2, strG, ti0Var);
    }
}
