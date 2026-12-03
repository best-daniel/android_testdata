package defpackage;

import androidx.compose.runtime.Composer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hg2 implements bb5 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ List b;
    public final /* synthetic */ String c;
    public final /* synthetic */ g9c d;

    public /* synthetic */ hg2(List list, String str, g9c g9cVar) {
        this.b = list;
        this.c = str;
        this.d = g9cVar;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        g9c g9cVar = this.d;
        String str = this.c;
        List list = this.b;
        Composer composer = (Composer) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                int iIntValue = num.intValue();
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    dxd.c(list, str, g9cVar, qc5Var, 0);
                }
                break;
            default:
                num.getClass();
                dxd.c(list, str, g9cVar, composer, bc3.h(1));
                break;
        }
        return iicVar;
    }

    public /* synthetic */ hg2(List list, String str, g9c g9cVar, int i) {
        this.b = list;
        this.c = str;
        this.d = g9cVar;
    }
}
