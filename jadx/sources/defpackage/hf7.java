package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.pickle.client.R;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hf7 {
    public static final nf4 a = new nf4(0, new vn6(12));

    public static ri8 a(Composer composer) {
        qc5 qc5Var = (qc5) composer;
        ri8 ri8Var = (ri8) qc5Var.k(a);
        Object obj = null;
        if (ri8Var == null) {
            qc5Var.e0(1208426157);
            View view = (View) qc5Var.k(AndroidCompositionLocals_androidKt.f);
            view.getClass();
            while (true) {
                if (view == null) {
                    ri8Var = null;
                    break;
                }
                Object tag = view.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
                ri8 ri8Var2 = tag instanceof ri8 ? (ri8) tag : null;
                if (ri8Var2 != null) {
                    ri8Var = ri8Var2;
                    break;
                }
                Object objD = nkf.d(view);
                view = objD instanceof View ? (View) objD : null;
            }
        } else {
            qc5Var.e0(1208423708);
        }
        qc5Var.q(false);
        if (ri8Var != null) {
            qc5Var.e0(1208423789);
            qc5Var.q(false);
            return ri8Var;
        }
        qc5Var.e0(1208428160);
        for (Context baseContext = (Context) qc5Var.k(AndroidCompositionLocals_androidKt.b); baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof ri8) {
                obj = baseContext;
                break;
            }
        }
        ri8 ri8Var3 = (ri8) obj;
        qc5Var.q(false);
        return ri8Var3;
    }
}
