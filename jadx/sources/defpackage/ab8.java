package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ab8 {
    public plf a;
    public boolean b;
    public ya8 c;

    public abstract void a();

    public abstract void b();

    public abstract void d(xa8 xa8Var);

    public final void e() {
        ya8 ya8Var = this.c;
        if (ya8Var == null || !ya8Var.c.remove(this)) {
            return;
        }
        eb8 eb8Var = ya8Var.b;
        if (equals(eb8Var.f)) {
            if (eb8Var.g == -1) {
                a();
            }
            eb8Var.f = null;
            eb8Var.g = 0;
            eb8Var.h = null;
        }
        eb8Var.d.remove(this);
        eb8Var.e.remove(this);
        this.c = null;
        eb8Var.b();
    }

    public final void f(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
        ya8 ya8Var = this.c;
        if (ya8Var != null) {
            ya8Var.b.b();
        }
    }

    public void c(xa8 xa8Var) {
    }
}
