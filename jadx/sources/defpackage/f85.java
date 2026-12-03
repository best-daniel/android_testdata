package defpackage;

import android.app.Activity;
import android.os.IBinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.k;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f85 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int a;
    public Object b;
    public final Object c;

    public f85(b6b b6bVar, Activity activity) {
        this.a = 2;
        b6bVar.getClass();
        this.b = b6bVar;
        this.c = new WeakReference(activity);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Window window;
        WindowManager.LayoutParams attributes;
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                k kVar = (k) this.b;
                Fragment fragment = kVar.c;
                kVar.k();
                sv3.f((ViewGroup) fragment.T1.getParent(), ((g85) obj).a.G()).e();
                break;
            case 1:
                view.getClass();
                a37 a37VarA = okf.a(view);
                a37VarA.getClass();
                j27 lifecycle = a37VarA.getLifecycle();
                lifecycle.a((fu3) obj);
                this.b = lifecycle;
                break;
            case 2:
                view.getClass();
                view.removeOnAttachStateChangeListener(this);
                Activity activity = (Activity) ((WeakReference) obj).get();
                IBinder iBinder = (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                if (activity != null && iBinder != null) {
                    ((b6b) this.b).c(iBinder, activity);
                }
                break;
            case 3:
                ((ViewGroup) this.b).addView((ywb) obj, 0);
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                break;
            case 1:
                fu3 fu3Var = (fu3) obj;
                view.getClass();
                j27 j27Var = (j27) this.b;
                if (j27Var != null) {
                    j27Var.d(fu3Var);
                }
                this.b = null;
                h27 h27Var = (h27) fu3Var.c;
                h27 h27Var2 = h27.c;
                if (h27Var.compareTo(h27Var2) > 0) {
                    fu3Var.b(h27Var2);
                }
                break;
            case 2:
                view.getClass();
                break;
            case 3:
                ((ViewGroup) this.b).addView((ywb) obj, 0);
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                ((View) this.b).removeOnAttachStateChangeListener(this);
                ((ym9) obj).x();
                break;
        }
    }

    public f85(g85 g85Var, k kVar) {
        this.a = 0;
        this.c = g85Var;
        this.b = kVar;
    }

    public f85(fu3 fu3Var) {
        this.a = 1;
        this.c = fu3Var;
    }

    public /* synthetic */ f85(int i, View view, Object obj) {
        this.a = i;
        this.b = view;
        this.c = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
