package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class am9 implements zkb, u25, pb5 {
    public final /* synthetic */ zkb a;
    private final dm6 job;

    public am9(z68 z68Var, ekb ekbVar) {
        this.a = z68Var;
        this.job = ekbVar;
    }

    @Override // defpackage.pb5
    public final u25 b(lh3 lh3Var, int i, d21 d21Var) {
        return (((i < 0 || i >= 2) && i != -2) || d21Var != d21.b) ? hmf.e(this, lh3Var, i, d21Var) : this;
    }

    @Override // defpackage.u25
    public final Object collect(x25 x25Var, jf3 jf3Var) {
        return this.a.collect(x25Var, jf3Var);
    }

    @Override // defpackage.zkb
    public final Object getValue() {
        return this.a.getValue();
    }
}
