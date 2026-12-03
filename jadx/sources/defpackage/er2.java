package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class er2 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ er2(long j, bb5 bb5Var, int i) {
        this.a = 4;
        this.b = j;
        this.c = bb5Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        boolean z = false;
        iic iicVar = iic.a;
        Object obj3 = this.c;
        long jD = this.b;
        switch (i) {
            case 0:
                i6c i6cVar = (i6c) obj3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z1a z1aVarA = y1a.a(new z30(5.0f, true, new oq3(14)), mm5.y1, qc5Var, 54);
                    int iHashCode = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM = qc5Var.m();
                    r08 r08Var = r08.b;
                    Modifier modifierF = gjf.f(qc5Var, r08Var);
                    m43.r.getClass();
                    f63 f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    bjf.j(l43.f, qc5Var, z1aVarA);
                    bjf.j(l43.e, qc5Var, gx8VarM);
                    bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
                    bjf.i(qc5Var, l43.h);
                    bjf.j(l43.d, qc5Var, modifierF);
                    w50.a.a("chip-group-plus", m8b.l(r08Var, 12.0f), new qv2(jD), null, null, qc5Var, 196662, 24);
                    yue.b("Add your own", null, i6c.a(i6cVar, u0e.j(), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), null, 2, false, 1, 0, null, qc5Var, 1597446, 938);
                    qc5Var.q(true);
                } else {
                    qc5Var.Y();
                }
                return iicVar;
            case 1:
                lha lhaVar = (lha) obj3;
                nh8 nh8Var = (nh8) obj;
                if (((Long) obj2).longValue() <= jD && lhaVar.p() && !lhaVar.o() && ((lhaVar.u() == null || lhaVar.r()) && lhaVar.D <= 0 && lhaVar.v == 0.0f)) {
                    long j = nh8Var.a;
                    int i2 = (int) (j >> 32);
                    if (Float.intBitsToFloat(i2) > 0.0f && Math.abs(Float.intBitsToFloat(i2)) >= Math.abs(Float.intBitsToFloat((int) (j & 4294967295L)))) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 2:
                g9c g9cVar = (g9c) obj3;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    if (jD == 16) {
                        jD = nnf.d(g9cVar, "textPrimary", qv2.b);
                    }
                    s4b.a(jD, qc5Var2, 0);
                } else {
                    qc5Var2.Y();
                }
                return iicVar;
            case 3:
                ((Integer) obj2).getClass();
                s21.a((p25) obj3, jD, (Composer) obj, bc3.h(1));
                return iicVar;
            default:
                ((Integer) obj2).getClass();
                w8f.c(jD, (bb5) obj3, (Composer) obj, bc3.h(1));
                return iicVar;
        }
    }

    public /* synthetic */ er2(long j, Object obj, int i) {
        this.a = i;
        this.b = j;
        this.c = obj;
    }

    public /* synthetic */ er2(p25 p25Var, long j, int i) {
        this.a = 3;
        this.c = p25Var;
        this.b = j;
    }
}
