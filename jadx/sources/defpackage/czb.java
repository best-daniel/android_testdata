package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class czb extends dv9 implements bb5 {
    public final /* synthetic */ Function3 X;
    public final /* synthetic */ Function1 Y;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ xh3 d;
    public final /* synthetic */ b89 e;
    public final /* synthetic */ Function1 f;
    public final /* synthetic */ Function1 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public czb(xh3 xh3Var, b89 b89Var, Function1 function1, Function1 function2, Function3 function3, Function1 function4, jf3 jf3Var) {
        super(2, jf3Var);
        this.d = xh3Var;
        this.e = b89Var;
        this.f = function1;
        this.g = function2;
        this.X = function3;
        this.Y = function4;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        czb czbVar = new czb(this.d, this.e, this.f, this.g, this.X, this.Y, jf3Var);
        czbVar.c = obj;
        return czbVar;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((czb) create((ztb) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.b;
        if (i == 0) {
            mwc.g(obj);
            ztb ztbVar = (ztb) this.c;
            this.b = 1;
            Object objH = hzb.h(ztbVar, this.d, this.e, this.f, this.g, this.X, this.Y, this);
            zh3 zh3Var = zh3.a;
            if (objH == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        return iic.a;
    }
}
