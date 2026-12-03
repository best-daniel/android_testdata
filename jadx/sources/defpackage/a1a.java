package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a1a extends kf3 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ n73 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1a(n73 n73Var, jf3 jf3Var) {
        super(jf3Var);
        this.c = n73Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.collect(null, this);
    }
}
