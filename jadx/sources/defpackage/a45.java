package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a45 extends kf3 {
    public Object a;
    public l78 b;
    public Object c;
    public Object d;
    public /* synthetic */ Object e;
    public final /* synthetic */ xi f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a45(xi xiVar, jf3 jf3Var) {
        super(jf3Var);
        this.f = xiVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return this.f.emit(null, this);
    }
}
