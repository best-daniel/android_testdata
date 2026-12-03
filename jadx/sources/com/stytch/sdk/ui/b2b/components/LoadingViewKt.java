package com.stytch.sdk.ui.b2b.components;

import androidx.compose.runtime.Composer;
import defpackage.bc3;
import defpackage.iic;
import defpackage.qc5;
import defpackage.sm9;
import defpackage.tc9;
import defpackage.z74;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class LoadingViewKt {
    /* JADX INFO: renamed from: LoadingView-ek8zF_U, reason: not valid java name */
    public static final void m42LoadingViewek8zF_U(long j, Composer composer, int i) {
        int i2;
        long j2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(605466657);
        if ((i & 6) == 0) {
            i2 = (qc5Var.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
            j2 = j;
        } else {
            j2 = j;
            tc9.b(null, j2, 0.0f, 0L, 0, qc5Var, (i2 << 3) & 112, 29);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new z74(j2, i, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic LoadingView_ek8zF_U$lambda$0(long j, int i, Composer composer, int i2) {
        m42LoadingViewek8zF_U(j, composer, bc3.h(i | 1));
        return iic.a;
    }
}
