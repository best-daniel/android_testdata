package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iga extends kf3 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ mu1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iga(mu1 mu1Var, jf3 jf3Var) {
        super(jf3Var);
        this.c = mu1Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.collect(null, this);
    }
}
