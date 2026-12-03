package defpackage;

import android.view.inputmethod.InputMethodManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.widget.internal.autocomplete.ui.BaseAutocompleteImplFragment;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hx4 extends vn9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hx4(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.vn9
    public void a(RecyclerView recyclerView, int i) {
        switch (this.a) {
            case 1:
                if (i == 1) {
                    try {
                        ((BaseAutocompleteImplFragment) this.b).m2.e();
                        InputMethodManager inputMethodManager = (InputMethodManager) recyclerView.getContext().getSystemService(InputMethodManager.class);
                        if (inputMethodManager != null) {
                            inputMethodManager.hideSoftInputFromWindow(recyclerView.getWindowToken(), 0);
                            return;
                        }
                        return;
                    } catch (Error | RuntimeException e) {
                        pgf.b(e);
                        throw e;
                    }
                }
                return;
            default:
                return;
        }
    }

    @Override // defpackage.vn9
    public void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                jx4 jx4Var = (jx4) this.b;
                int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
                int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                int i3 = jx4Var.a;
                int iComputeVerticalScrollRange = jx4Var.s.computeVerticalScrollRange();
                int i4 = jx4Var.r;
                jx4Var.t = iComputeVerticalScrollRange - i4 > 0 && i4 >= i3;
                int iComputeHorizontalScrollRange = jx4Var.s.computeHorizontalScrollRange();
                int i5 = jx4Var.q;
                boolean z = iComputeHorizontalScrollRange - i5 > 0 && i5 >= i3;
                jx4Var.u = z;
                boolean z2 = jx4Var.t;
                if (z2 || z) {
                    if (z2) {
                        float f = i4;
                        jx4Var.l = (int) ((((f / 2.0f) + iComputeVerticalScrollOffset) * f) / iComputeVerticalScrollRange);
                        jx4Var.k = Math.min(i4, (i4 * i4) / iComputeVerticalScrollRange);
                    }
                    if (jx4Var.u) {
                        float f2 = iComputeHorizontalScrollOffset;
                        float f3 = i5;
                        jx4Var.o = (int) ((((f3 / 2.0f) + f2) * f3) / iComputeHorizontalScrollRange);
                        jx4Var.n = Math.min(i5, (i5 * i5) / iComputeHorizontalScrollRange);
                    }
                    int i6 = jx4Var.v;
                    if (i6 == 0 || i6 == 1) {
                        jx4Var.e(1);
                    }
                } else if (jx4Var.v != 0) {
                    jx4Var.e(0);
                }
                break;
        }
    }
}
