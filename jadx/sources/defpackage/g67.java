package defpackage;

import android.widget.AbsListView;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g67 implements AbsListView.OnScrollListener {
    public final /* synthetic */ i67 a;

    public g67(i67 i67Var) {
        this.a = i67Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        i67 i67Var = this.a;
        e67 e67Var = i67Var.F1;
        px pxVar = i67Var.N1;
        if (i != 1 || pxVar.getInputMethodMode() == 2 || pxVar.getContentView() == null) {
            return;
        }
        i67Var.J1.removeCallbacks(e67Var);
        e67Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
