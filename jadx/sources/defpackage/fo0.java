package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fo0 {
    public final ya8 a;
    public final qi8 b;

    public fo0(ya8 ya8Var, qi8 qi8Var) {
        this.a = ya8Var;
        this.b = qi8Var;
        if ((ya8Var == null ? qi8Var : ya8Var) != null) {
            return;
        }
        oq3.n("At least one dispatcher (NavigationEventDispatcher or OnBackPressedDispatcher) must be non-null.");
        throw null;
    }

    public final void a(a5 a5Var) {
        ya8 ya8Var = this.a;
        if (ya8Var != null) {
            ya8Var.a((do0) a5Var.b, 1);
            return;
        }
        qi8 qi8Var = this.b;
        if (qi8Var == null) {
            oq3.j("Unreachable");
            return;
        }
        eo0 eo0Var = (eo0) a5Var.a;
        eo0Var.getClass();
        ki8 ki8Var = new ki8(eo0Var, new mi8(null, eo0Var));
        eo0Var.a.add(ki8Var);
        qi8Var.b().c.a(ki8Var, 1);
    }

    public final void b(a5 a5Var) throws Exception {
        if (this.a != null) {
            ((do0) a5Var.b).e();
        } else if (this.b != null) {
            ((eo0) a5Var.a).e();
        } else {
            oq3.j("Unreachable");
        }
    }
}
