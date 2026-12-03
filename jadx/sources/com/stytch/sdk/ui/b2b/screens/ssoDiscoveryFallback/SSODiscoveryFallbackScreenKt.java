package com.stytch.sdk.ui.b2b.screens.ssoDiscoveryFallback;

import android.app.Activity;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.shared.components.BackButtonKt;
import com.stytch.sdk.ui.shared.components.BodyTextKt;
import com.stytch.sdk.ui.shared.components.FormFieldStatusKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.components.StytchButtonKt;
import com.stytch.sdk.ui.shared.components.StytchInputKt;
import defpackage.au8;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.cjf;
import defpackage.f63;
import defpackage.fc9;
import defpackage.fte;
import defpackage.g18;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.i1f;
import defpackage.iic;
import defpackage.iw2;
import defpackage.j48;
import defpackage.j5f;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m0f;
import defpackage.m43;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.n5e;
import defpackage.nr;
import defpackage.qc5;
import defpackage.qv2;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sd9;
import defpackage.se7;
import defpackage.sm9;
import defpackage.sob;
import defpackage.xp6;
import defpackage.y68;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SSODiscoveryFallbackScreenKt {
    public static final void SSODiscoveryFallbackScreen(SSODiscoveryFallbackScreenViewModel sSODiscoveryFallbackScreenViewModel, Composer composer, int i) {
        int i2;
        sSODiscoveryFallbackScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1178486739);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(sSODiscoveryFallbackScreenViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            SSODiscoveryFallbackScreenUIState sSODiscoveryFallbackScreenUIState = (SSODiscoveryFallbackScreenUIState) m0f.b(sSODiscoveryFallbackScreenViewModel.getUiState(), qc5Var, 0).getValue();
            qc5Var.e0(-624452094);
            boolean zI = qc5Var.i(sSODiscoveryFallbackScreenViewModel);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new SSODiscoveryFallbackScreenKt$SSODiscoveryFallbackScreen$1$1(sSODiscoveryFallbackScreenViewModel);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            SSODiscoveryFallbackScreenComposable(sSODiscoveryFallbackScreenUIState, (Function1) ((xp6) objS), qc5Var, 0);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(sSODiscoveryFallbackScreenViewModel, i, 24);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SSODiscoveryFallbackScreen$lambda$1(SSODiscoveryFallbackScreenViewModel sSODiscoveryFallbackScreenViewModel, int i, Composer composer, int i2) {
        SSODiscoveryFallbackScreen(sSODiscoveryFallbackScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0211  */
    /* JADX WARN: Code duplicated, block: B:70:0x0213  */
    /* JADX WARN: Code duplicated, block: B:74:0x021c  */
    private static final void SSODiscoveryFallbackScreenComposable(SSODiscoveryFallbackScreenUIState sSODiscoveryFallbackScreenUIState, Function1 function1, Composer composer, int i) {
        int i2;
        j48 j48Var;
        boolean z;
        Object objS;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1816390426);
        if ((i & 6) == 0) {
            i2 = (qc5Var.g(sSODiscoveryFallbackScreenUIState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            qc5Var.e0(-2127685955);
            Object objS2 = qc5Var.S();
            j48 j48Var2 = s43.a;
            if (objS2 == j48Var2) {
                objS2 = j.f("");
                qc5Var.o0(objS2);
            }
            y68 y68Var = (y68) objS2;
            qc5Var.q(false);
            String str = (String) y68Var.e();
            Function1 function1A = y68Var.a();
            Object objK = qc5Var.k(se7.a);
            objK.getClass();
            Activity activity = (Activity) objK;
            qc5Var.e0(-2127682168);
            int i3 = i2 & 112;
            boolean z2 = i3 == 32;
            Object objS3 = qc5Var.S();
            if (z2 || objS3 == j48Var2) {
                objS3 = new au8(14, function1);
                qc5Var.o0(objS3);
            }
            qc5Var.q(false);
            fte.a(true, (ma5) objS3, qc5Var, 6, 0);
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
            qc5Var.e0(-2635793);
            boolean z3 = i3 == 32;
            Object objS4 = qc5Var.S();
            if (z3 || objS4 == j48Var2) {
                objS4 = new au8(15, function1);
                qc5Var.o0(objS4);
            }
            qc5Var.q(false);
            BackButtonKt.BackButton((ma5) objS4, qc5Var, 0);
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2b_sso_discovery_fallback_title), 1, null, qc5Var, 0, 9);
            BodyTextKt.m107BodyTextY15OHEs((Modifier) null, j5f.i(qc5Var, R.string.stytch_b2b_sso_discovery_fallback_description), 0, (qv2) null, qc5Var, 0, 13);
            StytchInputKt.m115StytchInputsg9s6nI(m8b.d(r08Var, 1.0f), false, str, function1A, false, null, null, null, null, null, null, 0, j5f.i(qc5Var, R.string.stytch_b2b_sso_discovery_fallback_slug_placeholder), qc5Var, 6, 0, 4082);
            qc5Var = qc5Var;
            Integer error = sSODiscoveryFallbackScreenUIState.getError();
            qc5Var.e0(-2617933);
            if (error != null) {
                FormFieldStatusKt.m112FormFieldStatusUvT535Q(null, true, j5f.i(qc5Var, error.intValue()), 0, null, qc5Var, 48, 25);
                qc5Var = qc5Var;
            }
            qc5Var.q(false);
            i1f.a(qc5Var, m8b.f(r08Var, 16.0f));
            boolean z4 = !sob.K(str);
            String strI = j5f.i(qc5Var, R.string.stytch_button_continue);
            qc5Var.e0(-2608670);
            boolean zI = (i3 == 32) | qc5Var.i(activity) | qc5Var.g(str);
            Object objS5 = qc5Var.S();
            if (zI) {
                j48Var = j48Var2;
            } else {
                j48Var = j48Var2;
                if (objS5 == j48Var) {
                }
                qc5Var.q(false);
                j48 j48Var3 = j48Var;
                StytchButtonKt.StytchButton(null, strI, z4, (ma5) objS5, qc5Var, 0, 1);
                i1f.a(qc5Var, m8b.f(r08Var, 16.0f));
                String strI2 = j5f.i(qc5Var, R.string.stytch_b2b_sso_discovery_fallback_reset);
                qc5Var.e0(-2599297);
                if (i3 == 32) {
                    z = true;
                } else {
                    z = false;
                }
                objS = qc5Var.S();
                if (z || objS == j48Var3) {
                    objS = new au8(16, function1);
                    qc5Var.o0(objS);
                }
                qc5Var.q(false);
                BodyTextKt.m107BodyTextY15OHEs(n5e.d(r08Var, (ma5) objS), strI2, 0, (qv2) null, qc5Var, 0, 12);
                qc5Var.q(true);
            }
            objS5 = new fc9(function1, activity, str, 5);
            qc5Var.o0(objS5);
            qc5Var.q(false);
            j48 j48Var4 = j48Var;
            StytchButtonKt.StytchButton(null, strI, z4, (ma5) objS5, qc5Var, 0, 1);
            i1f.a(qc5Var, m8b.f(r08Var, 16.0f));
            String strI3 = j5f.i(qc5Var, R.string.stytch_b2b_sso_discovery_fallback_reset);
            qc5Var.e0(-2599297);
            if (i3 == 32) {
                z = true;
            } else {
                z = false;
            }
            objS = qc5Var.S();
            if (z) {
                objS = new au8(16, function1);
                qc5Var.o0(objS);
            } else {
                objS = new au8(16, function1);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            BodyTextKt.m107BodyTextY15OHEs(n5e.d(r08Var, (ma5) objS), strI3, 0, (qv2) null, qc5Var, 0, 12);
            qc5Var.q(true);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new sd9(sSODiscoveryFallbackScreenUIState, function1, i, 6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SSODiscoveryFallbackScreenComposable$lambda$12$lambda$11$lambda$10(Function1 function1) {
        function1.invoke(SSODiscoveryFallbackScreenAction.ResetEverything.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SSODiscoveryFallbackScreenComposable$lambda$12$lambda$6$lambda$5(Function1 function1) {
        function1.invoke(SSODiscoveryFallbackScreenAction.ResetEverything.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SSODiscoveryFallbackScreenComposable$lambda$12$lambda$9$lambda$8(Function1 function1, Activity activity, String str) {
        function1.invoke(new SSODiscoveryFallbackScreenAction.Submit(activity, str));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SSODiscoveryFallbackScreenComposable$lambda$13(SSODiscoveryFallbackScreenUIState sSODiscoveryFallbackScreenUIState, Function1 function1, int i, Composer composer, int i2) {
        SSODiscoveryFallbackScreenComposable(sSODiscoveryFallbackScreenUIState, function1, composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SSODiscoveryFallbackScreenComposable$lambda$4$lambda$3(Function1 function1) {
        function1.invoke(SSODiscoveryFallbackScreenAction.ResetEverything.INSTANCE);
        return iic.a;
    }
}
