package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fv3 extends js4 {
    public static final fv3 d;
    public wh3 c;

    static {
        int i = b0c.c;
        int i2 = b0c.d;
        long j = b0c.e;
        String str = b0c.a;
        fv3 fv3Var = new fv3();
        fv3Var.c = new wh3(i, i2, j, str);
        d = fv3Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.oh3
    public final void f(lh3 lh3Var, Runnable runnable) {
        wh3.f(this.c, runnable, 6);
    }

    @Override // defpackage.oh3
    public final void h(lh3 lh3Var, Runnable runnable) {
        wh3.f(this.c, runnable, 2);
    }

    @Override // defpackage.oh3
    public final oh3 t(int i) {
        r7f.d(i);
        return i >= b0c.c ? this : super.t(i);
    }

    @Override // defpackage.oh3
    public final String toString() {
        return "Dispatchers.Default";
    }

    @Override // defpackage.js4
    public final Executor u() {
        return this.c;
    }
}
