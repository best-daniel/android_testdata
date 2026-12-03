package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ar9 extends kf3 {
    public sq9 a;
    public qq9 b;
    public int c;
    public /* synthetic */ Object d;
    public final /* synthetic */ er9 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar9(er9 er9Var, kf3 kf3Var) {
        super(kf3Var);
        this.e = er9Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.k(null, this);
    }
}
