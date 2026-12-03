package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class db8 {
    public ya8 a;
    public boolean b;

    public final void a() {
        ya8 ya8Var = this.a;
        if (ya8Var == null) {
            oq3.j("This input is not added to any dispatcher.");
            return;
        }
        if (!this.b) {
            ya8Var.d(this, null);
        }
        eb8 eb8Var = ya8Var.b;
        x95 x95Var = ya8Var.a;
        if (equals(eb8Var.h) && -1 == eb8Var.g) {
            ab8 ab8VarC = eb8Var.f;
            if (ab8VarC == null) {
                ab8VarC = eb8Var.c(-1);
            }
            eb8Var.f = null;
            eb8Var.g = 0;
            eb8Var.h = null;
            if (ab8VarC == null) {
                ((qi8) x95Var.b).a.run();
            } else {
                ab8VarC.b();
            }
            eb8Var.a.k(null, fb8.b);
        }
        this.b = false;
    }

    public void c() {
    }

    public void b(boolean z) {
    }
}
