package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dq3 extends kf3 {
    public boolean a;
    public ukb b;
    public /* synthetic */ Object c;
    public final /* synthetic */ gq3 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq3(gq3 gq3Var, jf3 jf3Var) {
        super(jf3Var);
        this.d = gq3Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.g(false, this);
    }
}
