package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c6c extends kf3 {
    public /* synthetic */ Object a;
    public final /* synthetic */ d6c b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6c(d6c d6cVar, kf3 kf3Var) {
        super(kf3Var);
        this.b = d6cVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        Object objD = this.b.c(null, this);
        return objD == zh3.a ? objD : new gv9(objD);
    }
}
