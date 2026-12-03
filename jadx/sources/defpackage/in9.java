package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class in9 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ RecyclerView b;

    public /* synthetic */ in9(RecyclerView recyclerView, int i) {
        this.a = i;
        this.b = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        RecyclerView recyclerView = this.b;
        switch (i) {
            case 0:
                if (recyclerView.L1 && !recyclerView.isLayoutRequested()) {
                    if (!recyclerView.J1) {
                        recyclerView.requestLayout();
                    } else if (!recyclerView.O1) {
                        recyclerView.n();
                    } else {
                        recyclerView.N1 = true;
                    }
                    break;
                }
                break;
            default:
                pn9 pn9Var = recyclerView.d2;
                if (pn9Var != null) {
                    pn9Var.h();
                }
                recyclerView.B2 = false;
                break;
        }
    }
}
