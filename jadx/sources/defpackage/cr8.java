package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cr8 extends kf3 {
    public dr8 a;
    public f78 b;
    public utb c;
    public /* synthetic */ Object d;
    public final /* synthetic */ dr8 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr8(dr8 dr8Var, kf3 kf3Var) {
        super(kf3Var);
        this.e = dr8Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return dr8.s(this.e, null, null, this);
    }
}
