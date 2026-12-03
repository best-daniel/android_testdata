package com.stytch.sdk.ui.b2b;

import androidx.compose.runtime.Composer;
import com.stytch.sdk.ui.b2b.screens.success.SuccessScreenKt;
import defpackage.db5;
import defpackage.iic;
import defpackage.n98;
import defpackage.ws;
import defpackage.z23;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ComposableSingletons$StytchB2BAuthenticationAppKt {
    public static final ComposableSingletons$StytchB2BAuthenticationAppKt INSTANCE = new ComposableSingletons$StytchB2BAuthenticationAppKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static db5 f0lambda1 = new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.ComposableSingletons$StytchB2BAuthenticationAppKt$lambda-1$1
        @Override // defpackage.db5
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
            return iic.a;
        }

        public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
            wsVar.getClass();
            n98Var.getClass();
            SuccessScreenKt.SuccessScreen(composer, 0);
        }
    }, false, 1517001447);

    /* JADX INFO: renamed from: getLambda-1$sdk_release, reason: not valid java name */
    public final db5 m41getLambda1$sdk_release() {
        return f0lambda1;
    }
}
