package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d37 implements dt9, du3 {
    public final j27 a;
    public final dm6 b;

    public d37(j27 j27Var, dm6 dm6Var) {
        this.a = j27Var;
        this.b = dm6Var;
    }

    @Override // defpackage.dt9
    public final Object a(hm9 hm9Var) {
        return o7f.a(this.a, hm9Var);
    }

    @Override // defpackage.dt9
    public final void b() {
        this.a.d(this);
    }

    @Override // defpackage.du3
    public final void onDestroy(a37 a37Var) {
        this.b.cancel(null);
    }

    @Override // defpackage.dt9
    public final void start() {
        this.a.a(this);
    }
}
