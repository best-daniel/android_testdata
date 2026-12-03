package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ch9 extends kf3 {
    public float a;
    public /* synthetic */ Object b;
    public final /* synthetic */ dh9 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ch9(dh9 dh9Var, kf3 kf3Var) {
        super(kf3Var);
        this.c = dh9Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.h1(0.0f, this);
    }
}
