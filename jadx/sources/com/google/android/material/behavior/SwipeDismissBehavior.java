package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.i5;
import defpackage.jg3;
import defpackage.nn6;
import defpackage.rsc;
import defpackage.rub;
import defpackage.vsc;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends jg3 {
    public vsc a;
    public boolean b;
    public boolean c;
    public int d = 2;
    public float e = 0.0f;
    public float f = 0.5f;
    public final rub g = new rub(this);

    @Override // defpackage.jg3
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zN = this.b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zN = coordinatorLayout.n(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.b = zN;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.b = false;
        }
        if (zN) {
            vsc vscVar = this.a;
            if (vscVar == null) {
                vscVar = new vsc(coordinatorLayout.getContext(), coordinatorLayout, this.g);
                this.a = vscVar;
            }
            if (!this.c && vscVar.p(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.jg3
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        WeakHashMap weakHashMap = rsc.a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            rsc.h(view, 1048576);
            rsc.e(view, 0);
            if (w()) {
                rsc.i(view, i5.k, new nn6(this));
            }
        }
        return false;
    }

    @Override // defpackage.jg3
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.a == null) {
            return false;
        }
        if (this.c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.a.j(motionEvent);
        return true;
    }

    public boolean w() {
        return true;
    }
}
