package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c8 extends kf3 {
    public wx3 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ g8 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8(g8 g8Var, kf3 kf3Var) {
        super(kf3Var);
        this.c = g8Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.m(this);
    }
}
