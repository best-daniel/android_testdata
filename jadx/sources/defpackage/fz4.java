package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fz4 extends kf3 {
    public Object a;
    public Object b;
    public rz4 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ gz4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz4(gz4 gz4Var, kf3 kf3Var) {
        super(kf3Var);
        this.e = gz4Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.b(null, this);
    }
}
