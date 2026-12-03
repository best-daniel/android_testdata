package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h3c extends utb implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ l3c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h3c(l3c l3cVar, jf3 jf3Var, int i) {
        super(1, jf3Var);
        this.a = i;
        this.b = l3cVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        int i = this.a;
        l3c l3cVar = this.b;
        switch (i) {
            case 0:
                return new h3c(l3cVar, jf3Var, 0);
            case 1:
                return new h3c(l3cVar, jf3Var, 1);
            case 2:
                return new h3c(l3cVar, jf3Var, 2);
            default:
                return new h3c(l3cVar, jf3Var, 3);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        jf3 jf3Var = (jf3) obj;
        switch (i) {
            case 0:
                ((h3c) create(jf3Var)).invokeSuspend(iicVar);
                break;
            case 1:
                ((h3c) create(jf3Var)).invokeSuspend(iicVar);
                break;
            case 2:
                ((h3c) create(jf3Var)).invokeSuspend(iicVar);
                break;
            default:
                ((h3c) create(jf3Var)).invokeSuspend(iicVar);
                break;
        }
        return iicVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        l3c l3cVar = this.b;
        switch (i) {
            case 0:
                mwc.g(obj);
                l3cVar.B = false;
                break;
            case 1:
                mwc.g(obj);
                l3cVar.c();
                break;
            case 2:
                mwc.g(obj);
                l3cVar.a(l3cVar.B);
                break;
            default:
                mwc.g(obj);
                l3cVar.o();
                break;
        }
        return iicVar;
    }
}
