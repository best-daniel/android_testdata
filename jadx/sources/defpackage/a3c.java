package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a3c implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ y68 b;

    public /* synthetic */ a3c(y68 y68Var, int i) {
        this.a = i;
        this.b = y68Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        y68 y68Var = this.b;
        switch (i) {
            case 0:
                ((Function1) y68Var.getValue()).invoke((nh8) obj);
                return iicVar;
            case 1:
                y68Var.setValue((uv6) obj);
                return iicVar;
            default:
                ((b94) obj).getClass();
                return new fg5(y68Var, 2);
        }
    }
}
