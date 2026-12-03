package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fe6 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ iz2 c;

    public /* synthetic */ fe6(iz2 iz2Var, boolean z) {
        this.a = 1;
        this.b = z;
        this.c = iz2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        j48 j48Var = s43.a;
        iz2 iz2Var = this.c;
        iic iicVar = iic.a;
        boolean z = this.b;
        Object[] objArr = 0;
        int i2 = 2;
        Composer composer = (Composer) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                int iIntValue = num.intValue();
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    Modifier modifierA = r08.b;
                    if (z) {
                        qc5Var.e0(583769184);
                        Object objS = qc5Var.S();
                        if (objS == j48Var) {
                            objS = new md6(4);
                            qc5Var.o0(objS);
                        }
                        modifierA = sta.a(modifierA, (Function1) objS);
                    } else {
                        qc5Var.e0(583770097);
                    }
                    qc5Var.q(false);
                    pd6.f(this.c, modifierA, null, qc5Var, 0, 4);
                }
                break;
            case 1:
                int iIntValue2 = num.intValue();
                qc5 qc5Var2 = (qc5) composer;
                if (!qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    qc5Var2.Y();
                } else {
                    boolean zH = qc5Var2.h(z);
                    Object objS2 = qc5Var2.S();
                    if (zH || objS2 == j48Var) {
                        objS2 = new it1(z, 20);
                        qc5Var2.o0(objS2);
                    }
                    sd6.a((Function1) objS2, xse.k(62114033, new fe6(iz2Var, z, i2), qc5Var2), qc5Var2, 48);
                }
                break;
            default:
                int iIntValue3 = num.intValue();
                qc5 qc5Var3 = (qc5) composer;
                if (!qc5Var3.V(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    qc5Var3.Y();
                } else {
                    pf6.g(xse.k(-1684306871, new fe6(iz2Var, z, objArr == true ? 1 : 0), qc5Var3), qc5Var3, 6);
                }
                break;
        }
        return iicVar;
    }

    public /* synthetic */ fe6(iz2 iz2Var, boolean z, int i) {
        this.a = i;
        this.c = iz2Var;
        this.b = z;
    }
}
