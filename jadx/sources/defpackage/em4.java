package defpackage;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class em4 extends vn9 {
    public final /* synthetic */ tl4 a;
    public final /* synthetic */ gm4 b;
    public final /* synthetic */ GridLayoutManager c;

    public em4(tl4 tl4Var, gm4 gm4Var, GridLayoutManager gridLayoutManager) {
        this.a = tl4Var;
        this.b = gm4Var;
        this.c = gridLayoutManager;
    }

    @Override // defpackage.vn9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        gm4 gm4Var = this.b;
        z40 z40Var = gm4Var.z1;
        jf3 jf3Var = null;
        if (z40Var == null) {
            rg6.l("emojiPickerItems");
            throw null;
        }
        GridLayoutManager gridLayoutManager = this.c;
        int i3 = 0;
        int i4 = 1;
        View viewP0 = gridLayoutManager.P0(0, gridLayoutManager.v(), true, false);
        int iH = viewP0 == null ? -1 : sn9.H(viewP0);
        for (qh6 qh6Var : (List) z40Var.b) {
            if (iH < qh6Var.b()) {
                tl4 tl4Var = this.a;
                ln9 ln9Var = tl4Var.a;
                int i5 = tl4Var.d;
                if (i3 != i5) {
                    ln9Var.d(i5, 1);
                    ln9Var.d(i3, 1);
                    tl4Var.d = i3;
                }
                if (gm4Var.f) {
                    z40 z40Var2 = gm4Var.z1;
                    if (z40Var2 == null) {
                        rg6.l("emojiPickerItems");
                        throw null;
                    }
                    qh6 qh6Var2 = gm4Var.y1;
                    if (qh6Var2 == null) {
                        rg6.l("recentItemGroup");
                        throw null;
                    }
                    sa6 sa6VarC = z40Var2.c(qh6Var2);
                    int i6 = sa6VarC.a;
                    int i7 = sa6VarC.b;
                    int iN0 = gridLayoutManager.N0();
                    if (i6 > iN0 || iN0 > i7) {
                        wye.e(gm4Var.d, null, null, new dm4(gm4Var, jf3Var, i4), 3);
                        return;
                    }
                    return;
                }
                return;
            }
            iH -= qh6Var.b();
            i3++;
        }
        throw new IndexOutOfBoundsException();
    }
}
