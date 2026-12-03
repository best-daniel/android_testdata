package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fp8 extends u14 implements e59 {
    public final gp8 E1;

    public fp8(gp8 gp8Var) {
        gp8Var.getClass();
        this.E1 = gp8Var;
        a1(gp8Var.c());
    }

    @Override // defpackage.e59
    public final void z(t49 t49Var, u49 u49Var, long j) {
        Object next;
        t49Var.getClass();
        if (u49Var == u49.a && this.E1.d()) {
            Iterator it = t49Var.a.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!cqf.c((b59) next));
            b59 b59Var = (b59) next;
            if (b59Var != null) {
                b59Var.a();
            }
        }
    }

    @Override // defpackage.e59
    public final void M() {
    }
}
