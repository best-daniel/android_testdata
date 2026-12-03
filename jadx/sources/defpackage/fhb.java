package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fhb implements b56 {
    public final iz4 a;
    public final ite b;
    public final Object c = new Object();
    public boolean d;
    public final q21 e;

    public fhb(q21 q21Var, iz4 iz4Var, ite iteVar) {
        this.a = iz4Var;
        this.b = iteVar;
        this.e = q21Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.c) {
            this.d = true;
            q21 q21Var = this.e;
            if (q21Var != null) {
                try {
                    q21Var.close();
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // defpackage.b56
    public final ite e() {
        return this.b;
    }

    @Override // defpackage.b56
    public final du8 e0() {
        synchronized (this.c) {
            if (this.d) {
                throw new IllegalStateException("closed");
            }
        }
        return null;
    }

    @Override // defpackage.b56
    public final iz4 getFileSystem() {
        return this.a;
    }

    @Override // defpackage.b56
    public final q21 m0() {
        q21 q21Var;
        synchronized (this.c) {
            try {
                if (this.d) {
                    throw new IllegalStateException("closed");
                }
                q21Var = this.e;
                if (q21Var == null) {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return q21Var;
    }
}
