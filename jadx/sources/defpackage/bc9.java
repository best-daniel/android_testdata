package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bc9 extends kf3 {
    public /* synthetic */ Object a;
    public final /* synthetic */ ec9 b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc9(ec9 ec9Var, kf3 kf3Var) {
        super(kf3Var);
        this.b = ec9Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.e(0L, 0L, this);
    }
}
