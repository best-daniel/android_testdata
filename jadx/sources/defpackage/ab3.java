package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ab3 extends utb implements Function1 {
    public int a;
    public final /* synthetic */ bca b;
    public final /* synthetic */ p73 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab3(bca bcaVar, p73 p73Var, String str, boolean z, jf3 jf3Var) {
        super(1, jf3Var);
        this.b = bcaVar;
        this.c = p73Var;
        this.d = str;
        this.e = z;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        return new ab3(this.b, this.c, this.d, this.e, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((ab3) create((jf3) obj)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        zh3 zh3Var = zh3.a;
        if (i == 0) {
            mwc.g(obj);
            vwa vwaVar = this.b.b;
            this.a = 1;
            if (vwaVar.k(this) != zh3Var) {
            }
        }
        if (i != 1) {
            if (i == 2) {
                mwc.g(obj);
                return obj;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        za3 za3Var = new za3(this.c, this.d, this.e, (jf3) null);
        this.a = 2;
        Object objU = eb3.U(za3Var, this);
        return objU == zh3Var ? zh3Var : objU;
    }
}
