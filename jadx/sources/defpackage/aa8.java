package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class aa8 extends mv6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ y98 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aa8(y98 y98Var, int i) {
        super(1);
        this.a = i;
        this.b = y98Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        y98 y98Var = this.b;
        switch (i) {
            case 0:
                String str = (String) obj;
                str.getClass();
                return Boolean.valueOf(!y98Var.c().contains(str));
            default:
                String str2 = (String) obj;
                str2.getClass();
                return Boolean.valueOf(!y98Var.c().contains(str2));
        }
    }
}
