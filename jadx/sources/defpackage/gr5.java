package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gr5 extends kf3 {
    public yx5 a;
    public wz5 b;
    public au5 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ b85 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr5(b85 b85Var, kf3 kf3Var) {
        super(kf3Var);
        this.e = b85Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.E(null, null, null, this);
    }
}
