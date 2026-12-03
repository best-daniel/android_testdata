package defpackage;

import androidx.compose.runtime.Composer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dj2 implements bb5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ cb5 Y;
    public final /* synthetic */ cb5 Z;
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ dm2 d;
    public final /* synthetic */ double e;
    public final /* synthetic */ g9c f;
    public final /* synthetic */ y28 g;

    public /* synthetic */ dj2(dm2 dm2Var, tm2 tm2Var, double d, String str, tn2 tn2Var, ma5 ma5Var, ma5 ma5Var2, g9c g9cVar, y28 y28Var) {
        this.a = 4;
        this.d = dm2Var;
        this.b = tm2Var;
        this.e = d;
        this.c = str;
        this.X = tn2Var;
        this.Z = ma5Var;
        this.Y = ma5Var2;
        this.f = g9cVar;
        this.g = y28Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        cb5 cb5Var = this.Y;
        cb5 cb5Var2 = this.Z;
        Object obj3 = this.X;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                zk2.d((cl2) obj5, (nc6) obj4, this.d, this.e, this.f, this.g, (Function1) obj3, (bb5) cb5Var, (Function1) cb5Var2, (Composer) obj, bc3.h(513));
                break;
            case 1:
                ((Integer) obj2).getClass();
                zk2.d((cl2) obj5, (nc6) obj4, this.d, this.e, this.f, this.g, (Function1) obj3, (bb5) cb5Var, (Function1) cb5Var2, (Composer) obj, bc3.h(513));
                break;
            case 2:
                ((Integer) obj2).getClass();
                zk2.d((cl2) obj5, (nc6) obj4, this.d, this.e, this.f, this.g, (Function1) obj3, (bb5) cb5Var, (Function1) cb5Var2, (Composer) obj, bc3.h(513));
                break;
            case 3:
                ((Integer) obj2).getClass();
                zk2.d((cl2) obj5, (nc6) obj4, this.d, this.e, this.f, this.g, (Function1) obj3, (bb5) cb5Var, (Function1) cb5Var2, (Composer) obj, bc3.h(513));
                break;
            default:
                tm2 tm2Var = (tm2) obj5;
                String str = (String) obj4;
                tn2 tn2Var = (tn2) obj3;
                ma5 ma5Var = (ma5) cb5Var2;
                ma5 ma5Var2 = (ma5) cb5Var;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    this.d.e(tm2Var, this.e, str, tn2Var, ma5Var, ma5Var2, this.f, this.g, null, false, qc5Var, 8, 768);
                }
                break;
        }
        return iicVar;
    }

    public /* synthetic */ dj2(cl2 cl2Var, nc6 nc6Var, dm2 dm2Var, double d, g9c g9cVar, y28 y28Var, Function1 function1, bb5 bb5Var, Function1 function2, int i, int i2) {
        this.a = i2;
        this.b = cl2Var;
        this.c = nc6Var;
        this.d = dm2Var;
        this.e = d;
        this.f = g9cVar;
        this.g = y28Var;
        this.X = function1;
        this.Y = bb5Var;
        this.Z = function2;
    }
}
