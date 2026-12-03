package defpackage;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cj extends utb implements Function3 {
    public final /* synthetic */ int a = 1;
    public int b;
    public /* synthetic */ Object c;
    public /* synthetic */ Serializable d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(c96 c96Var, ib3 ib3Var, jf3 jf3Var) {
        super(3, jf3Var);
        this.c = c96Var;
        this.d = ib3Var;
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.Serializable, java.lang.Object[]] */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                return new cj((c96) this.c, (ib3) this.d, (jf3) obj3).invokeSuspend(iicVar);
            default:
                cj cjVar = new cj(3, (jf3) obj3);
                cjVar.c = (x25) obj;
                cjVar.d = (Object[]) obj2;
                return cjVar.invokeSuspend(iicVar);
        }
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 != 0) {
                    if (i2 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                dj djVar = (dj) ((c96) this.c).b;
                ib3 ib3Var = (ib3) this.d;
                this.b = 1;
                return ib3Var.invoke(djVar, this) == zh3Var ? zh3Var : iicVar;
            default:
                int i3 = this.b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                x25 x25Var = (x25) this.c;
                List listM = x40.M((lr8[]) ((Object[]) this.d));
                this.b = 1;
                return x25Var.emit(listM, this) == zh3Var ? zh3Var : iicVar;
        }
    }

    public /* synthetic */ cj(int i, jf3 jf3Var) {
        super(i, jf3Var);
    }
}
