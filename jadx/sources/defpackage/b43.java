package defpackage;

import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b43 extends utb implements Function3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b43(Object obj, jf3 jf3Var, int i) {
        super(3, jf3Var);
        this.a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.a;
        iic iicVar = iic.a;
        Object obj4 = this.b;
        jf3 jf3Var = (jf3) obj3;
        switch (i) {
            case 0:
                new b43((jo9) obj4, jf3Var, 0).invokeSuspend(iicVar);
                break;
            default:
                new b43((b45) obj4, jf3Var, 1).invokeSuspend(iicVar);
                break;
        }
        return iicVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                mwc.g(obj);
                ((jo9) obj2).a = true;
                break;
            default:
                mwc.g(obj);
                ((b45) obj2).activeFlowCounter.a.decrementAndGet();
                break;
        }
        return iicVar;
    }
}
