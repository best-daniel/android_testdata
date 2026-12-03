package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class alc extends kf3 {
    public oo9 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ blc c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public alc(blc blcVar, kf3 kf3Var) {
        super(kf3Var);
        this.c = blcVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, null, null, null, null, this);
    }
}
