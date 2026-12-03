package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gz9 extends kf3 {
    public g8 a;
    public long b;
    public long c;
    public int d;
    public /* synthetic */ Object e;
    public final /* synthetic */ mz9 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz9(mz9 mz9Var, kf3 kf3Var) {
        super(kf3Var);
        this.f = mz9Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return this.f.b(this);
    }
}
