package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class btb implements bb5 {
    public final /* synthetic */ Modifier a;
    public final /* synthetic */ e3b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ bb5 f;

    public btb(Modifier modifier, e3b e3bVar, long j, float f, float f2, bb5 bb5Var) {
        this.a = modifier;
        this.b = e3bVar;
        this.c = j;
        this.d = f;
        this.e = f2;
        this.f = bb5Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        Composer composer = (Composer) obj;
        int iIntValue = ((Number) obj2).intValue();
        qc5 qc5Var = (qc5) composer;
        boolean zV = qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2);
        iic iicVar = iic.a;
        if (!zV) {
            qc5Var.Y();
            return iicVar;
        }
        Modifier modifierB = etb.b(this.a, this.b, etb.c(this.c, this.d, qc5Var), null, ((p24) qc5Var.k(h63.h)).k0(this.e));
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        if (objS == j48Var) {
            objS = new gbb(23);
            qc5Var.o0(objS);
        }
        Modifier modifierB2 = sta.b(modifierB, false, (Function1) objS);
        Object objS2 = qc5Var.S();
        if (objS2 == j48Var) {
            objS2 = lx1.j;
            qc5Var.o0(objS2);
        }
        Modifier modifierA = wtb.a(modifierB2, iicVar, (PointerInputEventHandler) objS2);
        js7 js7VarC = my0.c(mm5.a, true);
        int iB = cjf.b(qc5Var);
        gx8 gx8VarM = qc5Var.m();
        Modifier modifierF = gjf.f(qc5Var, modifierA);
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
        this.f.invoke(qc5Var, 0);
        qc5Var.q(true);
        return iicVar;
    }
}
