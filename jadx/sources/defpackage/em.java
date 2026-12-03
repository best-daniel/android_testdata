package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class em extends mv6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ p44 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ em(p44 p44Var, int i) {
        super(1);
        this.a = i;
        this.b = p44Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        p44 p44Var = this.b;
        switch (i) {
            case 0:
                p44Var.show();
                return new fc(p44Var, 2);
            default:
                if (p44Var.f.a) {
                    p44Var.e.invoke();
                }
                return iic.a;
        }
    }
}
