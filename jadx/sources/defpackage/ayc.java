package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ayc extends kf3 {
    public int X;
    public String a;
    public l78 b;
    public String c;
    public xxc d;
    public String e;
    public /* synthetic */ Object f;
    public final /* synthetic */ pvc g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ayc(pvc pvcVar, kf3 kf3Var) {
        super(kf3Var);
        this.g = pvcVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.X |= Integer.MIN_VALUE;
        return this.g.b(null, this);
    }
}
