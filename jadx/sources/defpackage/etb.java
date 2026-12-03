package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class etb {
    public static final nf4 a = new nf4(0, new xpb(29));

    public static final void a(Modifier modifier, e3b e3bVar, long j, long j2, float f, bb5 bb5Var, Composer composer, int i, int i2) {
        if ((i2 & 2) != 0) {
            e3bVar = cjf.a;
        }
        if ((i2 & 8) != 0) {
            j2 = aw2.a(j, composer);
        }
        if ((i2 & 16) != 0) {
            f = 0.0f;
        }
        qc5 qc5Var = (qc5) composer;
        nf4 nf4Var = a;
        float f2 = ((ja4) qc5Var.k(nf4Var)).a + f;
        jjf.b(new we9[]{be3.a.a(new qv2(j2)), nf4Var.a(new ja4(f2))}, xse.k(421772006, new btb(modifier, e3bVar, j, f2, 0.0f, bb5Var), qc5Var), qc5Var, 56);
    }

    public static final Modifier b(Modifier modifier, e3b e3bVar, long j, ix0 ix0Var, float f) {
        e3b e3bVar2;
        Modifier modifierF;
        Modifier hx0Var = r08.b;
        if (f > 0.0f) {
            e3bVar2 = e3bVar;
            modifierF = w2f.f(hx0Var, 0.0f, 0.0f, 0.0f, f, e3bVar2, 124895);
        } else {
            e3bVar2 = e3bVar;
            modifierF = hx0Var;
        }
        Modifier modifierE = modifier.e(modifierF);
        if (ix0Var != null) {
            hx0Var = new hx0(ix0Var.a, ix0Var.b, e3bVar2);
        }
        return acf.a(dmd.b(modifierE.e(hx0Var), j, e3bVar2), e3bVar2);
    }

    public static final long c(long j, float f, qc5 qc5Var) {
        yv2 yv2Var = (yv2) qc5Var.k(aw2.a);
        boolean zBooleanValue = ((Boolean) qc5Var.k(aw2.b)).booleanValue();
        long j2 = yv2Var.p;
        int i = qv2.k;
        if (ngc.a(j, j2) && zBooleanValue) {
            return ja4.b(f, 0.0f) ? j2 : tcf.g(qv2.c(((((float) Math.log(f + 1.0f)) * 4.5f) + 2.0f) / 100.0f, yv2Var.t), j2);
        }
        return j;
    }
}
