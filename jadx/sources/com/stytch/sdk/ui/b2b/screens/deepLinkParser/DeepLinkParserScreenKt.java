package com.stytch.sdk.ui.b2b.screens.deepLinkParser;

import androidx.compose.runtime.Composer;
import com.stytch.sdk.common.DeeplinkTokenPair;
import com.stytch.sdk.ui.shared.components.LoadingDialogKt;
import defpackage.bb5;
import defpackage.bc3;
import defpackage.iic;
import defpackage.o11;
import defpackage.qc5;
import defpackage.s43;
import defpackage.sm9;
import defpackage.xze;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class DeepLinkParserScreenKt {
    public static final void DeepLinkParserScreen(DeepLinkParserScreenViewModel deepLinkParserScreenViewModel, DeeplinkTokenPair deeplinkTokenPair, Composer composer, int i, int i2) {
        int i3;
        deepLinkParserScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-933807448);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (qc5Var.i(deepLinkParserScreenViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? qc5Var.g(deeplinkTokenPair) : qc5Var.i(deeplinkTokenPair) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            if (i4 != 0) {
                deeplinkTokenPair = null;
            }
            qc5Var.e0(-422030292);
            boolean zI = ((i3 & 112) == 32 || ((i3 & 64) != 0 && qc5Var.i(deeplinkTokenPair))) | qc5Var.i(deepLinkParserScreenViewModel);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new DeepLinkParserScreenKt$DeepLinkParserScreen$1$1(deeplinkTokenPair, deepLinkParserScreenViewModel, null);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            xze.f((bb5) objS, qc5Var, deeplinkTokenPair);
            LoadingDialogKt.LoadingDialog(qc5Var, 0);
        }
        DeeplinkTokenPair deeplinkTokenPair2 = deeplinkTokenPair;
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new o11(deepLinkParserScreenViewModel, deeplinkTokenPair2, i, i2, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic DeepLinkParserScreen$lambda$1(DeepLinkParserScreenViewModel deepLinkParserScreenViewModel, DeeplinkTokenPair deeplinkTokenPair, int i, int i2, Composer composer, int i3) {
        DeepLinkParserScreen(deepLinkParserScreenViewModel, deeplinkTokenPair, composer, bc3.h(i | 1), i2);
        return iic.a;
    }
}
