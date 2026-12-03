package defpackage;

import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b3c extends utb implements Function3 {
    public int a;
    public /* synthetic */ b89 b;
    public /* synthetic */ long c;
    public final /* synthetic */ xh3 d;
    public final /* synthetic */ y68 e;
    public final /* synthetic */ r58 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3c(xh3 xh3Var, y68 y68Var, r58 r58Var, jf3 jf3Var) {
        super(3, jf3Var);
        this.d = xh3Var;
        this.e = y68Var;
        this.f = r58Var;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j = ((nh8) obj2).a;
        y68 y68Var = this.e;
        r58 r58Var = this.f;
        b3c b3cVar = new b3c(this.d, y68Var, r58Var, (jf3) obj3);
        b3cVar.b = (b89) obj;
        b3cVar.c = j;
        return b3cVar.invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        xh3 xh3Var = this.d;
        if (i == 0) {
            mwc.g(obj);
            b89 b89Var = this.b;
            wye.e(xh3Var, null, null, new s1(this.e, this.c, this.f, (jf3) null, 9), 3);
            this.a = 1;
            obj = b89Var.e(this);
            zh3 zh3Var = zh3.a;
            if (obj == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        wye.e(xh3Var, null, null, new n34(this.e, ((Boolean) obj).booleanValue(), this.f, null), 3);
        return iic.a;
    }
}
