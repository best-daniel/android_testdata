package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fn2 extends kf3 {
    public boolean a;
    public String b;
    public String c;
    public /* synthetic */ Object d;
    public final /* synthetic */ hn2 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn2(hn2 hn2Var, kf3 kf3Var) {
        super(kf3Var);
        this.e = hn2Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.j(false, this);
    }
}
