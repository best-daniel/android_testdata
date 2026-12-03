package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class go9 extends y4 {
    public final ho9 d;
    public final WeakHashMap e = new WeakHashMap();

    public go9(ho9 ho9Var) {
        this.d = ho9Var;
    }

    @Override // defpackage.y4
    public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
        y4 y4Var = (y4) this.e.get(view);
        return y4Var != null ? y4Var.a(view, accessibilityEvent) : this.a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // defpackage.y4
    public final yn7 b(View view) {
        y4 y4Var = (y4) this.e.get(view);
        return y4Var != null ? y4Var.b(view) : super.b(view);
    }

    @Override // defpackage.y4
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        y4 y4Var = (y4) this.e.get(view);
        if (y4Var != null) {
            y4Var.c(view, accessibilityEvent);
        } else {
            super.c(view, accessibilityEvent);
        }
    }

    @Override // defpackage.y4
    public final void d(View view, n5 n5Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = n5Var.a;
        ho9 ho9Var = this.d;
        RecyclerView recyclerView = ho9Var.d;
        RecyclerView recyclerView2 = ho9Var.d;
        boolean zM = recyclerView.M();
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        if (zM || recyclerView2.getLayoutManager() == null) {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            return;
        }
        recyclerView2.getLayoutManager().X(view, n5Var);
        y4 y4Var = (y4) this.e.get(view);
        if (y4Var != null) {
            y4Var.d(view, n5Var);
        } else {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        }
    }

    @Override // defpackage.y4
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        y4 y4Var = (y4) this.e.get(view);
        if (y4Var != null) {
            y4Var.e(view, accessibilityEvent);
        } else {
            super.e(view, accessibilityEvent);
        }
    }

    @Override // defpackage.y4
    public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        y4 y4Var = (y4) this.e.get(viewGroup);
        return y4Var != null ? y4Var.f(viewGroup, view, accessibilityEvent) : this.a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // defpackage.y4
    public final boolean g(View view, int i, Bundle bundle) {
        ho9 ho9Var = this.d;
        RecyclerView recyclerView = ho9Var.d;
        RecyclerView recyclerView2 = ho9Var.d;
        if (recyclerView.M() || recyclerView2.getLayoutManager() == null) {
            return super.g(view, i, bundle);
        }
        y4 y4Var = (y4) this.e.get(view);
        if (y4Var != null) {
            if (y4Var.g(view, i, bundle)) {
                return true;
            }
        } else if (super.g(view, i, bundle)) {
            return true;
        }
        zr3 zr3Var = recyclerView2.getLayoutManager().b.c;
        return false;
    }

    @Override // defpackage.y4
    public final void h(View view, int i) {
        y4 y4Var = (y4) this.e.get(view);
        if (y4Var != null) {
            y4Var.h(view, i);
        } else {
            super.h(view, i);
        }
    }

    @Override // defpackage.y4
    public final void i(View view, AccessibilityEvent accessibilityEvent) {
        y4 y4Var = (y4) this.e.get(view);
        if (y4Var != null) {
            y4Var.i(view, accessibilityEvent);
        } else {
            super.i(view, accessibilityEvent);
        }
    }
}
