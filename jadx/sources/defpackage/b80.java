package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b80 extends kf3 {
    public t46 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ c80 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b80(c80 c80Var, kf3 kf3Var) {
        super(kf3Var);
        this.c = c80Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, null, this);
    }
}
