package com.stytch.sdk.ui.b2b.screens.ssoDiscoveryMenu;

import android.app.Activity;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.b2b.network.models.SSOActiveConnection;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.SSODiscoveryState;
import com.stytch.sdk.ui.b2b.extensions.SSOActiveConnectionExtKt;
import com.stytch.sdk.ui.shared.components.BackButtonKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.components.SocialLoginButtonKt;
import defpackage.au8;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.cjf;
import defpackage.f63;
import defpackage.fte;
import defpackage.g18;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.iic;
import defpackage.ir8;
import defpackage.iw2;
import defpackage.j48;
import defpackage.j5f;
import defpackage.kjd;
import defpackage.kv2;
import defpackage.l43;
import defpackage.ln7;
import defpackage.m0f;
import defpackage.m43;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.nr;
import defpackage.qc5;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sd9;
import defpackage.se7;
import defpackage.sm9;
import defpackage.xbf;
import defpackage.xp6;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SSODiscoveryMenuScreenKt {
    public static final void SSODiscoveryMenuScreen(SSODiscoveryMenuScreenViewModel sSODiscoveryMenuScreenViewModel, Composer composer, int i) {
        int i2;
        sSODiscoveryMenuScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-902047597);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(sSODiscoveryMenuScreenViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            SSODiscoveryState ssoDiscoveryState = ((B2BUIState) m0f.b(sSODiscoveryMenuScreenViewModel.getState$sdk_release(), qc5Var, 0).getValue()).getSsoDiscoveryState();
            qc5Var.e0(-1851128478);
            boolean zI = qc5Var.i(sSODiscoveryMenuScreenViewModel);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new SSODiscoveryMenuScreenKt$SSODiscoveryMenuScreen$1$1(sSODiscoveryMenuScreenViewModel);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            SSODiscoveryMenuScreenComposable(ssoDiscoveryState, (Function1) ((xp6) objS), qc5Var, 0);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(sSODiscoveryMenuScreenViewModel, i, 25);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SSODiscoveryMenuScreen$lambda$1(SSODiscoveryMenuScreenViewModel sSODiscoveryMenuScreenViewModel, int i, Composer composer, int i2) {
        SSODiscoveryMenuScreen(sSODiscoveryMenuScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    private static final void SSODiscoveryMenuScreenComposable(SSODiscoveryState sSODiscoveryState, Function1 function1, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1763219999);
        int i2 = (i & 6) == 0 ? (qc5Var.i(sSODiscoveryState) ? 4 : 2) | i : i;
        int i3 = 32;
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(function1) ? 32 : 16;
        }
        int i4 = 18;
        if ((i2 & 19) == 18 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            Object objK = qc5Var.k(se7.a);
            objK.getClass();
            Activity activity = (Activity) objK;
            qc5Var.e0(-1306436956);
            int i5 = i2 & 112;
            boolean z = i5 == 32;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (z || objS == j48Var) {
                objS = new au8(17, function1);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            fte.a(true, (ma5) objS, qc5Var, 6, 0);
            iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
            int iB = cjf.b(qc5Var);
            gx8 gx8VarM = qc5Var.m();
            r08 r08Var = r08.b;
            Modifier modifierF = gjf.f(qc5Var, r08Var);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, iw2VarA);
            bjf.j(l43.e, qc5Var, gx8VarM);
            nr nrVar = l43.g;
            if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB))) {
                hh3.v(iB, qc5Var, iB, nrVar);
            }
            bjf.j(l43.d, qc5Var, modifierF);
            qc5Var.e0(819645579);
            boolean z2 = i5 == 32;
            Object objS2 = qc5Var.S();
            if (z2 || objS2 == j48Var) {
                objS2 = new au8(i4, function1);
                qc5Var.o0(objS2);
            }
            qc5Var.q(false);
            BackButtonKt.BackButton((ma5) objS2, qc5Var, 0);
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2b_sso_discovery_menu_title), 1, null, qc5Var, 0, 9);
            qc5Var.e0(819653090);
            List<SSOActiveConnection> connections = sSODiscoveryState.getConnections();
            ArrayList arrayList = new ArrayList(kv2.d(connections, 10));
            for (SSOActiveConnection sSOActiveConnection : connections) {
                Modifier modifierJ = xbf.j(m8b.d(r08Var, 1.0f), 0.0f, 8.0f, 1);
                String strH = j5f.h(R.string.stytch_provider_continue_with, new Object[]{sSOActiveConnection.getDisplayName()}, qc5Var);
                ir8 painterResource = SSOActiveConnectionExtKt.toPainterResource(sSOActiveConnection, qc5Var, 0);
                String displayName = sSOActiveConnection.getDisplayName();
                qc5Var.e0(622984592);
                boolean zI = (i5 == i3) | qc5Var.i(activity) | qc5Var.i(sSOActiveConnection);
                Object objS3 = qc5Var.S();
                if (zI || objS3 == j48Var) {
                    objS3 = new ln7(function1, activity, sSOActiveConnection, 1);
                    qc5Var.o0(objS3);
                }
                ma5 ma5Var = (ma5) objS3;
                qc5Var.q(false);
                qc5 qc5Var2 = qc5Var;
                ArrayList arrayList2 = arrayList;
                SocialLoginButtonKt.SocialLoginButton(modifierJ, ma5Var, painterResource, displayName, null, strH, qc5Var2, 6, 16);
                qc5Var = qc5Var2;
                arrayList2.add(iic.a);
                arrayList = arrayList2;
                j48Var = j48Var;
                activity = activity;
                i3 = 32;
            }
            qc5Var.q(false);
            qc5Var.q(true);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new sd9(sSODiscoveryState, function1, i, 7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SSODiscoveryMenuScreenComposable$lambda$10(SSODiscoveryState sSODiscoveryState, Function1 function1, int i, Composer composer, int i2) {
        SSODiscoveryMenuScreenComposable(sSODiscoveryState, function1, composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SSODiscoveryMenuScreenComposable$lambda$3$lambda$2(Function1 function1) {
        function1.invoke(SSODiscoveryMenuScreenAction.ResetEverything.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SSODiscoveryMenuScreenComposable$lambda$9$lambda$5$lambda$4(Function1 function1) {
        function1.invoke(SSODiscoveryMenuScreenAction.ResetEverything.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SSODiscoveryMenuScreenComposable$lambda$9$lambda$8$lambda$7$lambda$6(Function1 function1, Activity activity, SSOActiveConnection sSOActiveConnection) {
        function1.invoke(new SSODiscoveryMenuScreenAction.SSOStart(activity, sSOActiveConnection.getConnectionId()));
        return iic.a;
    }
}
