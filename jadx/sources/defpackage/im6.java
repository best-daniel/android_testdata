package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class im6 extends gm6 {
    public final Object X;
    public final qm6 e;
    public final jm6 f;
    public final yq2 g;

    public im6(qm6 qm6Var, jm6 jm6Var, yq2 yq2Var, Object obj) {
        this.e = qm6Var;
        this.f = jm6Var;
        this.g = yq2Var;
        this.X = obj;
    }

    @Override // defpackage.gm6
    public final boolean l() {
        return false;
    }

    @Override // defpackage.gm6
    public final void m(Throwable th) {
        yq2 yq2Var = this.g;
        yq2 yq2VarV = qm6.V(yq2Var);
        qm6 qm6Var = this.e;
        jm6 jm6Var = this.f;
        Object obj = this.X;
        if (yq2VarV == null || !qm6Var.f0(jm6Var, yq2VarV, obj)) {
            jm6Var.a.d(new o57(2), 2);
            yq2 yq2VarV2 = qm6.V(yq2Var);
            if (yq2VarV2 == null || !qm6Var.f0(jm6Var, yq2VarV2, obj)) {
                qm6Var.q(qm6Var.E(jm6Var, obj));
            }
        }
    }
}
