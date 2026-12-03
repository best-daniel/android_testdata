package defpackage;

import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public class fba extends f2 implements ai3 {
    public final jf3 e;

    public fba(jf3 jf3Var, lh3 lh3Var) {
        super(lh3Var, true);
        this.e = jf3Var;
    }

    @Override // defpackage.qm6
    public final boolean R() {
        return true;
    }

    @Override // defpackage.ai3
    public final ai3 getCallerFrame() {
        jf3 jf3Var = this.e;
        if (jf3Var instanceof ai3) {
            return (ai3) jf3Var;
        }
        return null;
    }

    @Override // defpackage.qm6
    public void q(Object obj) throws DispatchException {
        bye.d(kxe.j(this.e), ajf.k(obj));
    }

    @Override // defpackage.qm6
    public void v(Object obj) {
        this.e.resumeWith(ajf.k(obj));
    }

    public void j0() {
    }
}
