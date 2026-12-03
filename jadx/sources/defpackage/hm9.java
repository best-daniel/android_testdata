package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hm9 extends kf3 {
    public int X;
    public dt9 a;
    public t46 b;
    public ike c;
    public e26 d;
    public int e;
    public /* synthetic */ Object f;
    public final /* synthetic */ im9 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm9(im9 im9Var, kf3 kf3Var) {
        super(kf3Var);
        this.g = im9Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.X |= Integer.MIN_VALUE;
        return this.g.a(null, 0, this);
    }
}
