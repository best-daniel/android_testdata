package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class el7 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ j2c b;

    public /* synthetic */ el7(j2c j2cVar, int i) {
        this.a = i;
        this.b = j2cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        j2c j2cVar = this.b;
        switch (i) {
            case 0:
                j2cVar.a(((nh8) obj).a, uue.Y);
                break;
            case 1:
                b59 b59Var = (b59) obj;
                j2cVar.d(cqf.g(b59Var, false));
                b59Var.a();
                break;
            default:
                b59 b59Var2 = (b59) obj;
                j2cVar.d(cqf.g(b59Var2, false));
                b59Var2.a();
                break;
        }
        return iicVar;
    }
}
