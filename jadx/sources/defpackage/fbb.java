package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fbb implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ fbb(Function1 function1, Function1 function2, int i) {
        this.a = i;
        this.b = function1;
        this.c = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        Function1 function1 = this.c;
        Function1 function2 = this.b;
        switch (i) {
            case 0:
                function2.invoke(obj);
                function1.invoke(obj);
                break;
            default:
                function2.invoke(obj);
                function1.invoke(obj);
                break;
        }
        return iicVar;
    }
}
