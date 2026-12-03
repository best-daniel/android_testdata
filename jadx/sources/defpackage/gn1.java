package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gn1 extends t08 implements e59 {
    public pz0 C1;

    @Override // defpackage.e59
    public final void z(t49 t49Var, u49 u49Var, long j) {
        Object next;
        t49Var.getClass();
        if (u49Var != u49.a || ((xx3) this.C1.c) == null) {
            return;
        }
        Iterator it = t49Var.a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!cqf.c((b59) next));
        b59 b59Var = (b59) next;
        if (b59Var == null) {
            return;
        }
        xx3 xx3Var = (xx3) this.C1.c;
        if (xx3Var != null) {
            xx3Var.cancel(null);
        }
        b59Var.a();
    }

    @Override // defpackage.e59
    public final void M() {
    }
}
