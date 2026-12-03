package defpackage;

import androidx.compose.runtime.Composer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gg2 implements bb5 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;
    public final /* synthetic */ g9c d;
    public final /* synthetic */ y28 e;
    public final /* synthetic */ Function1 f;
    public final /* synthetic */ ma5 g;

    public /* synthetic */ gg2(boolean z, String str, g9c g9cVar, y28 y28Var, Function1 function1, ma5 ma5Var) {
        this.b = z;
        this.c = str;
        this.d = g9cVar;
        this.e = y28Var;
        this.f = function1;
        this.g = ma5Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    dxd.g(this.b, this.c, this.d, this.e, this.f, this.g, qc5Var, 0);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                dxd.g(this.b, this.c, this.d, this.e, this.f, this.g, (Composer) obj, bc3.h(1));
                break;
        }
        return iicVar;
    }

    public /* synthetic */ gg2(boolean z, String str, g9c g9cVar, y28 y28Var, Function1 function1, ma5 ma5Var, int i) {
        this.b = z;
        this.c = str;
        this.d = g9cVar;
        this.e = y28Var;
        this.f = function1;
        this.g = ma5Var;
    }
}
