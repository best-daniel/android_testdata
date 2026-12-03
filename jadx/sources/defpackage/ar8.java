package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ar8 extends kf3 {
    public int a;
    public rib b;
    public /* synthetic */ Object c;
    public final /* synthetic */ dr8 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar8(dr8 dr8Var, kf3 kf3Var) {
        super(kf3Var);
        this.d = dr8Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.f(0, null, this);
    }
}
