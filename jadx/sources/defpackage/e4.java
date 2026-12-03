package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e4 extends imc {
    @Override // defpackage.imc
    public final boolean g(g4 g4Var, c4 c4Var, c4 c4Var2) {
        synchronized (g4Var) {
            try {
                if (g4Var.b != c4Var) {
                    return false;
                }
                g4Var.b = c4Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.imc
    public final boolean h(g4 g4Var, Object obj, Object obj2) {
        synchronized (g4Var) {
            try {
                if (g4Var.a != obj) {
                    return false;
                }
                g4Var.a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.imc
    public final boolean i(g4 g4Var, f4 f4Var, f4 f4Var2) {
        synchronized (g4Var) {
            try {
                if (g4Var.c != f4Var) {
                    return false;
                }
                g4Var.c = f4Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.imc
    public final void q(f4 f4Var, f4 f4Var2) {
        f4Var.b = f4Var2;
    }

    @Override // defpackage.imc
    public final void r(f4 f4Var, Thread thread) {
        f4Var.a = thread;
    }
}
