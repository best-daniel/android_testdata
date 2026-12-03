package com.stytch.sdk.common;

import defpackage.a37;
import defpackage.du3;
import defpackage.ma5;
import defpackage.na9;
import defpackage.t6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class AppLifecycleListener {
    public static final AppLifecycleListener INSTANCE = new AppLifecycleListener();
    private static ma5 callback = new t6(19);
    private static final AppLifecycleListener$listener$1 listener = new du3() { // from class: com.stytch.sdk.common.AppLifecycleListener$listener$1
        private boolean wasBackgrounded;

        public final boolean getWasBackgrounded() {
            return this.wasBackgrounded;
        }

        @Override // defpackage.du3
        public void onCreate(a37 a37Var) {
            a37Var.getClass();
        }

        @Override // defpackage.du3
        public void onDestroy(a37 a37Var) {
            a37Var.getClass();
        }

        @Override // defpackage.du3
        public void onPause(a37 a37Var) {
            a37Var.getClass();
        }

        @Override // defpackage.du3
        public void onResume(a37 a37Var) {
            a37Var.getClass();
        }

        @Override // defpackage.du3
        public void onStart(a37 a37Var) {
            a37Var.getClass();
            if (this.wasBackgrounded) {
                AppLifecycleListener.callback.invoke();
            }
            this.wasBackgrounded = false;
        }

        @Override // defpackage.du3
        public void onStop(a37 a37Var) {
            a37Var.getClass();
            this.wasBackgrounded = true;
        }

        public final void setWasBackgrounded(boolean z) {
            this.wasBackgrounded = z;
        }
    };
    public static final int $stable = 8;

    private AppLifecycleListener() {
    }

    public final void configure(ma5 ma5Var) {
        ma5Var.getClass();
        callback = ma5Var;
        na9 na9Var = na9.X;
        na9.X.f.a(listener);
    }
}
