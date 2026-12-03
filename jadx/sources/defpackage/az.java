package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class az implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ fa2 b;

    public /* synthetic */ az(fa2 fa2Var, int i) {
        this.a = i;
        this.b = fa2Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        fa2 fa2Var = this.b;
        String str = (String) obj;
        switch (i) {
            case 0:
                str.getClass();
                return fa2Var.q(str);
            default:
                str.getClass();
                lo2 lo2Var = (lo2) fa2Var.x.get(str);
                if (lo2Var != null) {
                    lo2Var.g();
                }
                return iic.a;
        }
    }
}
