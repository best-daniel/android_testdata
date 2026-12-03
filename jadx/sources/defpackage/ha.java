package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ha extends utb implements Function1 {
    public gj4 a;
    public int b;
    public final /* synthetic */ kda c;
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha(kda kdaVar, int i, jf3 jf3Var) {
        super(1, jf3Var);
        this.c = kdaVar;
        this.d = i;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        return new ha(this.c, this.d, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((ha) create((jf3) obj)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        gj4 gj4Var;
        int i = this.b;
        if (i == 0) {
            mwc.g(obj);
            gj4 gj4Var2 = jc6.d;
            this.a = gj4Var2;
            this.b = 1;
            Object objE = this.c.e(this.d, this);
            zh3 zh3Var = zh3.a;
            if (objE == zh3Var) {
                return zh3Var;
            }
            obj = objE;
            gj4Var = gj4Var2;
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gj4Var = this.a;
            mwc.g(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        gj4Var.getClass();
        return gj4.q(zBooleanValue);
    }
}
