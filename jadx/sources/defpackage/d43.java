package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d43 extends kf3 {
    public Object a;
    public ta6 b;
    public int c;
    public int d;
    public /* synthetic */ Object e;
    public final /* synthetic */ g43 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d43(g43 g43Var, kf3 kf3Var) {
        super(kf3Var);
        this.f = g43Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return this.f.a(null, null, this);
    }
}
