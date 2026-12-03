package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e38 extends kf3 {
    public yja a;
    public lo9 b;
    public float c;
    public /* synthetic */ Object d;
    public final /* synthetic */ h38 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e38(h38 h38Var, kf3 kf3Var) {
        super(kf3Var);
        this.e = h38Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.d(null, null, 0.0f, 0.0f, this);
    }
}
