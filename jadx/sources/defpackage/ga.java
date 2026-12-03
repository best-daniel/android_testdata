package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ga extends utb implements Function1 {
    public int a;
    public final /* synthetic */ long b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga(long j, jf3 jf3Var) {
        super(1, jf3Var);
        this.b = j;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        return new ga(this.b, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((ga) create((jf3) obj)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        if (i == 0) {
            mwc.g(obj);
            long jMax = Math.max(this.b, 0L);
            this.a = 1;
            Object objD = zmf.d(jMax, this);
            zh3 zh3Var = zh3.a;
            if (objD == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        return jc6.e;
    }
}
