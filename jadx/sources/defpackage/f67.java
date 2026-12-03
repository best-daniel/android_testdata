package defpackage;

import android.database.DataSetObserver;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f67 extends DataSetObserver {
    public final /* synthetic */ i67 a;

    public f67(i67 i67Var) {
        this.a = i67Var;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        i67 i67Var = this.a;
        if (i67Var.N1.isShowing()) {
            i67Var.f();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.a.dismiss();
    }
}
