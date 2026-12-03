package com.kakao.sdk.user;

import defpackage.a37;
import defpackage.ex6;
import defpackage.g27;
import defpackage.gjf;
import defpackage.h1;
import defpackage.ulc;
import defpackage.v27;
import defpackage.xub;
import defpackage.ylc;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class AppLifecycleObserver implements v27 {
    private static final int INTERVAL_HOUR = 6;
    private long prevTimeMillis;
    public static final Companion Companion = new Companion(null);
    private static final ex6 instance$delegate = new xub(h1.L1);

    public static final AppLifecycleObserver getInstance() {
        return Companion.getInstance();
    }

    @Override // defpackage.v27
    public void onStateChanged(a37 a37Var, g27 g27Var) {
        a37Var.getClass();
        g27Var.getClass();
        if (g27Var != g27.ON_START) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((jCurrentTimeMillis - this.prevTimeMillis) / 3600000 < 6) {
            return;
        }
        this.prevTimeMillis = jCurrentTimeMillis;
        xub xubVar = ylc.d;
        ylc ylcVarD = gjf.d();
        ylcVarD.getClass();
        ylcVarD.b.checkAccessToken().p(new ulc(false));
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AppLifecycleObserver getInstance() {
            return (AppLifecycleObserver) AppLifecycleObserver.instance$delegate.getValue();
        }

        private Companion() {
        }

        public static /* synthetic */ void getInstance$annotations() {
        }
    }
}
