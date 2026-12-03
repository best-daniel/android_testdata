package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class go2 extends kf3 {
    public q92 a;
    public String b;
    public int c;
    public /* synthetic */ Object d;
    public final /* synthetic */ lo2 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go2(lo2 lo2Var, kf3 kf3Var) {
        super(kf3Var);
        this.e = lo2Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.e(null, null, null, 0, this);
    }
}
