package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i64 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ xh3 b;

    public /* synthetic */ i64(int i, xh3 xh3Var) {
        this.a = i;
        this.b = xh3Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        xh3 xh3Var = this.b;
        switch (i) {
            case 0:
                u54 u54Var = (u54) obj;
                u54Var.getClass();
                return new pnb(u54Var, xh3Var);
            default:
                ((b94) obj).getClass();
                return new fc(xh3Var, 18);
        }
    }
}
