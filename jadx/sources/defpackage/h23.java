package defpackage;

import android.R;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h23 {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    public static void a(g23 g23Var, z23 z23Var) {
        View childAt = ((ViewGroup) g23Var.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        n43 n43Var = childAt instanceof n43 ? (n43) childAt : null;
        if (n43Var != null) {
            n43Var.setParentCompositionContext(null);
            n43Var.setContent(z23Var);
            return;
        }
        n43 n43Var2 = new n43(g23Var);
        n43Var2.setParentCompositionContext(null);
        n43Var2.setContent(z23Var);
        View decorView = g23Var.getWindow().getDecorView();
        if (okf.a(decorView) == null) {
            decorView.setTag(com.pickle.client.R.id.view_tree_lifecycle_owner, g23Var);
        }
        if (rkf.c(decorView) == null) {
            decorView.setTag(com.pickle.client.R.id.view_tree_view_model_store_owner, g23Var);
        }
        if (qkf.f(decorView) == null) {
            decorView.setTag(com.pickle.client.R.id.view_tree_saved_state_registry_owner, g23Var);
        }
        g23Var.setContentView(n43Var2, a);
    }
}
