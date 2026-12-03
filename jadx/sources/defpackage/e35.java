package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e35 extends kf3 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ f35 c;
    public x25 d;
    public h8a e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e35(f35 f35Var, jf3 jf3Var) {
        super(jf3Var);
        this.c = f35Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.collect(null, this);
    }
}
