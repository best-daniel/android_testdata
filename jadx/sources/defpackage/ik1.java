package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ik1 extends kf3 {
    public boolean a;
    public /* synthetic */ Object b;
    public final /* synthetic */ jk1 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik1(jk1 jk1Var, kf3 kf3Var) {
        super(kf3Var);
        this.c = jk1Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, 0, null, 0, 0, 0, this);
    }
}
