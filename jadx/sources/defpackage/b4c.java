package defpackage;

import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b4c implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ by4 b;
    public final /* synthetic */ yuc c;
    public final /* synthetic */ t3c d;

    public /* synthetic */ b4c(by4 by4Var, yuc yucVar, t3c t3cVar, int i) {
        this.a = i;
        this.b = by4Var;
        this.c = yucVar;
        this.d = t3cVar;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        int iIntValue = 1;
        t3c t3cVar = this.d;
        yuc yucVar = this.c;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    su suVar = yucVar.filter(new su(t3cVar.a.b)).a;
                    by4 by4Var = this.b;
                    boolean z = by4Var.e;
                    if (!z) {
                        Integer num = by4Var.f;
                        iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
                    }
                    p9f.d(by4Var, suVar, z, iIntValue, null, qc5Var, 0);
                }
                break;
            default:
                Composer composer2 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (!qc5Var2.V(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    qc5Var2.Y();
                } else {
                    p9f.d(this.b, yucVar.filter(new su(t3cVar.a.b)).a, true, 1, null, qc5Var2, 3456);
                }
                break;
        }
        return iicVar;
    }
}
