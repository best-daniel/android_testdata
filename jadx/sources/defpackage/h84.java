package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h84 implements AutoCloseable {
    public final g84 a;
    public boolean b;
    public final /* synthetic */ k84 c;

    public h84(k84 k84Var, g84 g84Var) {
        this.c = k84Var;
        this.a = g84Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.b) {
            return;
        }
        this.b = true;
        k84 k84Var = this.c;
        synchronized (k84Var.X) {
            g84 g84Var = this.a;
            int i = g84Var.h - 1;
            g84Var.h = i;
            if (i == 0 && g84Var.f) {
                k84Var.u(g84Var);
            }
        }
    }
}
