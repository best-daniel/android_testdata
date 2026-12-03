package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ctb implements bb5 {
    public final /* synthetic */ ma5 X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ z23 Z;
    public final /* synthetic */ Modifier a;
    public final /* synthetic */ e3b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ float d;
    public final /* synthetic */ ix0 e;
    public final /* synthetic */ r58 f;
    public final /* synthetic */ boolean g;

    public ctb(Modifier modifier, e3b e3bVar, long j, float f, ix0 ix0Var, r58 r58Var, boolean z, ma5 ma5Var, float f2, z23 z23Var) {
        this.a = modifier;
        this.b = e3bVar;
        this.c = j;
        this.d = f;
        this.e = ix0Var;
        this.f = r58Var;
        this.g = z;
        this.X = ma5Var;
        this.Y = f2;
        this.Z = z23Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        Composer composer = (Composer) obj;
        int iIntValue = ((Number) obj2).intValue();
        qc5 qc5Var = (qc5) composer;
        if (qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
            zo5 zo5Var = kb6.a;
            Modifier modifierC = saf.c(n5e.c(etb.b(this.a.e(cz7.b), this.b, etb.c(this.c, this.d, qc5Var), this.e, ((p24) qc5Var.k(h63.h)).k0(this.Y)), this.f, bx9.a(0.0f, 7, 0L, false), this.g, null, this.X, 24));
            js7 js7VarC = my0.c(mm5.a, true);
            int iB = cjf.b(qc5Var);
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
            nr nrVar = l43.g;
            if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB))) {
                hh3.v(iB, qc5Var, iB, nrVar);
            }
            bjf.j(l43.d, qc5Var, modifierF);
            hh3.u(0, this.Z, qc5Var, true);
        } else {
            qc5Var.Y();
        }
        return iic.a;
    }
}
