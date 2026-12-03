package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hm6 extends ji1 {
    public final qm6 Y;

    public hm6(jf3 jf3Var, qm6 qm6Var) {
        super(1, jf3Var);
        this.Y = qm6Var;
    }

    @Override // defpackage.ji1
    public final String A() {
        return "AwaitContinuation";
    }

    @Override // defpackage.ji1
    public final Throwable q(qm6 qm6Var) {
        Throwable thB;
        Object objL = this.Y.L();
        if (!(objL instanceof jm6) || (thB = ((jm6) objL).b()) == null) {
            return objL instanceof o13 ? ((o13) objL).a : qm6Var.getCancellationException();
        }
        return thB;
    }
}
