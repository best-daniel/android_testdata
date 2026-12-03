package defpackage;

import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.pickle.client.R;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gf7 {
    public static final nf4 a = new nf4(0, new vn6(11));

    public static za8 a(Composer composer) {
        za8 za8Var;
        qc5 qc5Var = (qc5) composer;
        za8 za8Var2 = (za8) qc5Var.k(a);
        if (za8Var2 != null) {
            qc5Var.e0(950834231);
            qc5Var.q(false);
            return za8Var2;
        }
        qc5Var.e0(950836184);
        View view = (View) qc5Var.k(AndroidCompositionLocals_androidKt.f);
        view.getClass();
        while (true) {
            za8Var = null;
            if (view == null) {
                break;
            }
            Object tag = view.getTag(R.id.view_tree_navigation_event_dispatcher_owner);
            za8 za8Var3 = tag instanceof za8 ? (za8) tag : null;
            if (za8Var3 != null) {
                za8Var = za8Var3;
                break;
            }
            Object objD = nkf.d(view);
            view = objD instanceof View ? (View) objD : null;
        }
        qc5Var.q(false);
        return za8Var;
    }
}
