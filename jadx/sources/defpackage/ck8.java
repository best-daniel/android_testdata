package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ck8 extends kf3 {
    public int X;
    public String a;
    public nk8 b;
    public jc6 c;
    public long d;
    public int e;
    public /* synthetic */ Object f;
    public final /* synthetic */ ek8 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck8(ek8 ek8Var, kf3 kf3Var) {
        super(kf3Var);
        this.g = ek8Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.X |= Integer.MIN_VALUE;
        return this.g.B(null, null, this);
    }
}
