package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ib8 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ c5b c;

    public /* synthetic */ ib8(Function1 function1, c5b c5bVar, int i) {
        this.a = i;
        this.b = function1;
        this.c = c5bVar;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        iic iicVar = iic.a;
        c5b c5bVar = this.c;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                function1.invoke(c5bVar);
                break;
            default:
                function1.invoke(c5bVar.a);
                break;
        }
        return iicVar;
    }
}
