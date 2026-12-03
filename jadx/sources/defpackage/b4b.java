package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b4b extends kf3 {
    public c4b a;
    public x25 b;
    public d4b c;
    public dm6 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ c4b f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4b(c4b c4bVar, jf3 jf3Var) {
        super(jf3Var);
        this.f = c4bVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        c4b.m(this.f, null, this);
        return zh3.a;
    }
}
