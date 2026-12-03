package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import defpackage.ch8;
import defpackage.qff;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {
    public final qff h;

    public BaseTransientBottomBar$Behavior() {
        qff qffVar = new qff();
        this.e = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        this.f = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        this.d = 0;
        this.h = qffVar;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, defpackage.jg3
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        this.h.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                ch8 ch8Var = ch8.b;
                if (ch8Var == null) {
                    ch8Var = new ch8();
                    ch8.b = ch8Var;
                }
                synchronized (ch8Var.a) {
                }
            }
        } else if (coordinatorLayout.n(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            ch8 ch8Var2 = ch8.b;
            if (ch8Var2 == null) {
                ch8Var2 = new ch8();
                ch8.b = ch8Var2;
            }
            synchronized (ch8Var2.a) {
            }
        }
        return super.k(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    public final boolean w() {
        this.h.getClass();
        return false;
    }
}
