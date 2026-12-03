package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cfb extends kf3 {
    public /* synthetic */ Object a;
    public final /* synthetic */ tfb b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cfb(tfb tfbVar, kf3 kf3Var) {
        super(kf3Var);
        this.b = tfbVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        Object objC = this.b.c(null, this);
        return objC == zh3.a ? objC : new gv9(objC);
    }
}
