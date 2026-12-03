package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class h2 extends kf3 {
    public h8a a;
    public /* synthetic */ Object b;
    public final /* synthetic */ yp3 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(yp3 yp3Var, jf3 jf3Var) {
        super(jf3Var);
        this.c = yp3Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.collect(null, this);
    }
}
