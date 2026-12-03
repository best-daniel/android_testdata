package defpackage;

import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h31 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ h31(String str, int i) {
        this.a = 3;
        this.b = str;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        String str = this.b;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    c5c.d(this.b, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var, 0, 0, 262142);
                } else {
                    qc5Var.Y();
                }
                return iicVar;
            case 1:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    c5c.d(this.b, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var2, 0, 0, 262142);
                } else {
                    qc5Var2.Y();
                }
                return iicVar;
            case 2:
                zqa zqaVar = (zqa) obj;
                z1b z1bVar = (z1b) obj2;
                zqaVar.getClass();
                z1bVar.getClass();
                return e2b.a(Boolean.valueOf(zqaVar.a.contains(str) || z1bVar.a.contains(str)));
            default:
                ((Integer) obj2).getClass();
                m1c.a(str, (Composer) obj, bc3.h(1));
                return iicVar;
        }
    }

    public /* synthetic */ h31(String str, int i, byte b) {
        this.a = i;
        this.b = str;
    }
}
