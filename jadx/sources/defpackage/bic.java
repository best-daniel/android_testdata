package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bic extends fba {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public bic(jf3 jf3Var, lh3 lh3Var) {
        pi1 pi1Var = pi1.c;
        super(jf3Var, lh3Var.get(pi1Var) == null ? lh3Var.plus(pi1Var) : lh3Var);
        this.f = new ThreadLocal();
        if (jf3Var.getContext().get(mm5.E1) instanceof oh3) {
            return;
        }
        Object objE = gof.e(lh3Var, null);
        gof.c(lh3Var, objE);
        m0(lh3Var, objE);
    }

    @Override // defpackage.fba
    public final void j0() {
        l0();
    }

    public final boolean k0() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void l0() {
        if (this.threadLocalIsSet) {
            lr8 lr8Var = (lr8) this.f.get();
            if (lr8Var != null) {
                gof.c((lh3) lr8Var.a, lr8Var.b);
            }
            this.f.remove();
        }
    }

    public final void m0(lh3 lh3Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new lr8(lh3Var, obj));
    }

    @Override // defpackage.fba, defpackage.qm6
    public final void v(Object obj) {
        l0();
        Object objK = ajf.k(obj);
        jf3 jf3Var = this.e;
        lh3 context = jf3Var.getContext();
        Object objE = gof.e(context, null);
        bic bicVarL = objE != gof.a ? mkf.L(jf3Var, context, objE) : null;
        try {
            jf3Var.resumeWith(objK);
        } finally {
            if (bicVarL == null || bicVarL.k0()) {
                gof.c(context, objE);
            }
        }
    }
}
