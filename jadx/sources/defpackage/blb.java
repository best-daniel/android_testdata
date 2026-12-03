package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class blb extends kf3 {
    public int X;
    public x25 a;
    public dlb b;
    public dm6 c;
    public Object d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ clb g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public blb(clb clbVar, jf3 jf3Var) {
        super(jf3Var);
        this.g = clbVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.X |= Integer.MIN_VALUE;
        this.g.collect(null, this);
        return zh3.a;
    }
}
