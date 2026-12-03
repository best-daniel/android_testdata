package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import com.pickle.client.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cn implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cn(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                dn dnVar = (dn) obj;
                Context context = view.getContext();
                if (!dnVar.c) {
                    context.getApplicationContext().registerComponentCallbacks(dnVar.d);
                    dnVar.c = true;
                }
                break;
            case 2:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = rsc.a;
                view2.requestApplyInsets();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                dn dnVar = (dn) obj;
                Context context = view.getContext();
                if (dnVar.c) {
                    context.getApplicationContext().unregisterComponentCallbacks(dnVar.d);
                    dnVar.c = false;
                }
                break;
            case 1:
                en1 en1Var = (en1) obj;
                ViewTreeObserver viewTreeObserver = en1Var.L1;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        en1Var.L1 = view.getViewTreeObserver();
                    }
                    en1Var.L1.removeGlobalOnLayoutListener(en1Var.Y);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 2:
                break;
            case 3:
                jkb jkbVar = (jkb) obj;
                ViewTreeObserver viewTreeObserver2 = jkbVar.C1;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        jkbVar.C1 = view.getViewTreeObserver();
                    }
                    jkbVar.C1.removeGlobalOnLayoutListener(jkbVar.Y);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 4:
                d2 d2Var = (d2) obj;
                for (Object obj2 : zua.e(atc.a, d2Var.getParent())) {
                    if (obj2 instanceof View) {
                        View view2 = (View) obj2;
                        view2.getClass();
                        Object tag = view2.getTag(R.id.is_pooling_container_tag);
                        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                        if (bool != null ? bool.booleanValue() : false) {
                            break;
                        }
                    }
                }
                d2Var.e();
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((ekb) obj).cancel(null);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }

    private final void e(View view) {
    }
}
