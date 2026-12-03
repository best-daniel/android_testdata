package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.pickle.client.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fjf {
    public static final ww9 a = new ww9(0.1f);

    public static final boolean a(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gkc gkcVar = (gkc) obj;
            if (gkcVar != null && f(gkcVar)) {
                return true;
            }
        }
        return false;
    }

    public static final int b(View view, int i) {
        int i2 = 0;
        int i3 = Integer.MAX_VALUE;
        Object obj = null;
        while (view != null) {
            Object tag = view.getTag(i);
            if (tag != null) {
                if (obj != null) {
                    if (!tag.equals(obj)) {
                        break;
                    }
                } else {
                    obj = tag;
                }
                i3 = i2;
            }
            i2++;
            Object objD = nkf.d(view);
            view = objD instanceof View ? (View) objD : null;
        }
        return i3;
    }

    public static final View c(View view) {
        if (!view.isAttachedToWindow()) {
            return view;
        }
        int iMin = Math.min(b(view, R.id.view_tree_lifecycle_owner), b(view, R.id.view_tree_saved_state_registry_owner));
        View view2 = view;
        int i = 0;
        View view3 = view2;
        while (view != null) {
            if (i == iMin) {
                if (!(view.getParent() instanceof ViewGroup)) {
                    return view2;
                }
            } else if (d(view) == null) {
                i++;
                Object objD = nkf.d(view);
                View view4 = view2;
                view2 = view;
                view = objD instanceof View ? (View) objD : null;
                view3 = view4;
            }
            return view;
        }
        return view3;
    }

    public static final q43 d(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_compose_view_context);
        WeakReference weakReference = tag instanceof WeakReference ? (WeakReference) tag : null;
        if (weakReference != null) {
            return (q43) weakReference.get();
        }
        return null;
    }

    public static final krc e(ArrayList arrayList, Function1 function1) {
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            int iY = ((elc) function1.invoke((gkc) obj)).y();
            if (iY != 0) {
                if (i2 != iY && i2 != 0) {
                    s9f.r("UseCaseUtil", ksb.o("Unexpected configurations: Overwriting current previewStabilizationMode(", i2, ") with useCasePreviewStabilization(", iY, ")!"));
                }
                i2 = iY;
            }
        }
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            int iV = ((elc) function1.invoke((gkc) obj2)).v();
            if (iV != 0) {
                if (i != iV && i != 0) {
                    s9f.r("UseCaseUtil", ksb.o("Unexpected configurations: Overwriting current videoStabilizationMode(", i, ") with useCaseVideoStabilization(", iV, ")!"));
                }
                i = iV;
            }
        }
        krc.a.getClass();
        if (i2 == 1 || i == 1) {
            return krc.c;
        }
        if (i2 == 2) {
            return krc.e;
        }
        return i == 2 ? krc.d : krc.b;
    }

    public static final boolean f(gkc gkcVar) {
        gkcVar.getClass();
        if (gkcVar.i.h(elc.l0)) {
            return gkcVar.i.u() == glc.d;
        }
        s9f.i("UseCaseUtil", gkcVar + " UseCase does not have capture type.");
        return false;
    }

    public static m30 g(Object obj) {
        return new m30(obj.getClass().getSimpleName());
    }
}
