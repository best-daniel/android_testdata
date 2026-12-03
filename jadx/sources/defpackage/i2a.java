package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class i2a extends kf3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ r2a Y;
    public int Z;
    public r2a a;
    public Object b;
    public String c;
    public String d;
    public Object e;
    public Long f;
    public Integer g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2a(r2a r2aVar, kf3 kf3Var) {
        super(kf3Var);
        this.Y = r2aVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.a(null, null, this);
    }
}
