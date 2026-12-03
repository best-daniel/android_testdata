package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d77 {
    public final hh8 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ e77 d;

    public d77(e77 e77Var, hh8 hh8Var) {
        this.d = e77Var;
        this.a = hh8Var;
    }

    public final void a(boolean z) {
        if (z == this.b) {
            return;
        }
        this.b = z;
        int i = z ? 1 : -1;
        e77 e77Var = this.d;
        int i2 = e77Var.c;
        e77Var.c = i + i2;
        if (!e77Var.d) {
            e77Var.d = true;
            while (true) {
                try {
                    int i3 = e77Var.c;
                    if (i2 == i3) {
                        break;
                    }
                    boolean z2 = i2 == 0 && i3 > 0;
                    boolean z3 = i2 > 0 && i3 == 0;
                    if (z2) {
                        e77Var.g();
                    } else if (z3) {
                        e77Var.h();
                    }
                    i2 = i3;
                } catch (Throwable th) {
                    e77Var.d = false;
                    throw th;
                }
            }
            e77Var.d = false;
        }
        if (this.b) {
            e77Var.c(this);
        }
    }

    public boolean c(a37 a37Var) {
        return false;
    }

    public abstract boolean d();

    public void b() {
    }
}
