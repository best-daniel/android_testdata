package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c77 extends d77 implements v27 {
    public final a37 e;
    public final /* synthetic */ e77 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c77(e77 e77Var, a37 a37Var, hh8 hh8Var) {
        super(e77Var, hh8Var);
        this.f = e77Var;
        this.e = a37Var;
    }

    @Override // defpackage.d77
    public final void b() {
        this.e.getLifecycle().d(this);
    }

    @Override // defpackage.d77
    public final boolean c(a37 a37Var) {
        return this.e == a37Var;
    }

    @Override // defpackage.d77
    public final boolean d() {
        return ((c37) this.e.getLifecycle()).d.compareTo(h27.d) >= 0;
    }

    @Override // defpackage.v27
    public final void onStateChanged(a37 a37Var, g27 g27Var) {
        a37 a37Var2 = this.e;
        h27 h27Var = ((c37) a37Var2.getLifecycle()).d;
        if (h27Var == h27.a) {
            this.f.i(this.a);
            return;
        }
        h27 h27Var2 = null;
        while (h27Var2 != h27Var) {
            a(d());
            h27Var2 = h27Var;
            h27Var = ((c37) a37Var2.getLifecycle()).d;
        }
    }
}
