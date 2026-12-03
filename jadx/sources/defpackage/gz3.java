package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gz3 extends kf3 {
    public vy3 a;
    public zr2 b;
    public int c;
    public /* synthetic */ Object d;
    public final /* synthetic */ mz3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz3(mz3 mz3Var, kf3 kf3Var) {
        super(kf3Var);
        this.e = mz3Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.y(this);
    }
}
