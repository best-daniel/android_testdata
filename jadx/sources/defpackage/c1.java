package defpackage;

import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c1 implements bb5 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ z80 b;

    public /* synthetic */ c1(z80 z80Var) {
        this.b = z80Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        z80 z80Var = this.b;
        Composer composer = (Composer) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                num.getClass();
                mrf.a(z80Var, composer, bc3.h(1));
                break;
            default:
                int iIntValue = num.intValue();
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    tsf.X.b(z80Var.a.e, null, 384, qc5Var, 2);
                }
                break;
        }
        return iicVar;
    }

    public /* synthetic */ c1(z80 z80Var, int i) {
        this.b = z80Var;
    }
}
