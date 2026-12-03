package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class i54 extends kf3 {
    public mo9 a;
    public i13 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ m54 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i54(m54 m54Var, kf3 kf3Var) {
        super(kf3Var);
        this.d = m54Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(0L, this);
    }
}
