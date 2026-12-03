package defpackage;

import com.pickle.client.R;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i2d implements u53, v27 {
    public final zk a;
    public final b63 b;
    public boolean c;
    public j27 d;
    public z23 e = q33.a;

    public i2d(zk zkVar, b63 b63Var) {
        this.a = zkVar;
        this.b = b63Var;
    }

    @Override // defpackage.u53
    public final void a() {
        if (!this.c) {
            this.c = true;
            this.a.getView().setTag(R.id.wrapped_composition_tag, null);
            j27 j27Var = this.d;
            if (j27Var != null) {
                j27Var.d(this);
            }
            this.d = null;
        }
        this.b.a();
    }

    public final void b(bb5 bb5Var) {
        this.a.setOnReadyForComposition(new ro(23, this, (z23) bb5Var));
    }

    @Override // defpackage.v27
    public final void onStateChanged(a37 a37Var, g27 g27Var) {
        if (g27Var == g27.ON_DESTROY) {
            a();
        } else {
            if (g27Var != g27.ON_CREATE || this.c) {
                return;
            }
            b(this.e);
        }
    }
}
