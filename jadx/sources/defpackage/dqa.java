package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dqa extends kf3 {
    public zw9 a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ yaa d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dqa(yaa yaaVar, kf3 kf3Var) {
        super(kf3Var);
        this.d = yaaVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.f(null, null, false, this);
    }
}
