package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class aq2 extends kf3 {
    public String a;
    public Object b;
    public /* synthetic */ Object c;
    public final /* synthetic */ eq2 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq2(eq2 eq2Var, kf3 kf3Var) {
        super(kf3Var);
        this.d = eq2Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.l(null, null, this);
    }
}
