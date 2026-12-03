package com.stytch.sdk.ui.b2b.screens.ssoDiscoveryEmail;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.shared.components.BackButtonKt;
import com.stytch.sdk.ui.shared.components.EmailInputKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.components.StytchButtonKt;
import com.stytch.sdk.ui.shared.data.EmailState;
import defpackage.au8;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.cjf;
import defpackage.e50;
import defpackage.f63;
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
import defpackage.m43;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.nr;
import defpackage.ns6;
import defpackage.os6;
import defpackage.qc5;
import defpackage.r08;
import defpackage.r4a;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sd9;
import defpackage.sm9;
import defpackage.xp6;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SSODiscoveryEmailScreenKt {
    public static final void SSODiscoveryEmailScreen(SSODiscoveryEmailScreenViewModel sSODiscoveryEmailScreenViewModel, Composer composer, int i) {
        int i2;
        sSODiscoveryEmailScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1466005109);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(sSODiscoveryEmailScreenViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            EmailState emailState = ((B2BUIState) e50.b(sSODiscoveryEmailScreenViewModel.getState$sdk_release(), qc5Var).getValue()).getEmailState();
            qc5Var.e0(589417564);
            boolean zI = qc5Var.i(sSODiscoveryEmailScreenViewModel);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new SSODiscoveryEmailScreenKt$SSODiscoveryEmailScreen$1$1(sSODiscoveryEmailScreenViewModel);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            SSODiscoveryEmailScreenComposable(emailState, (Function1) ((xp6) objS), qc5Var, 0);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(sSODiscoveryEmailScreenViewModel, i, 23);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SSODiscoveryEmailScreen$lambda$1(SSODiscoveryEmailScreenViewModel sSODiscoveryEmailScreenViewModel, int i, Composer composer, int i2) {
        SSODiscoveryEmailScreen(sSODiscoveryEmailScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void SSODiscoveryEmailScreenComposable(EmailState emailState, Function1 function1, Composer composer, int i) {
        int i2;
        boolean z;
        EmailState emailState2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1676134051);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(emailState) : qc5Var.i(emailState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && qc5Var.G()) {
            qc5Var.Y();
            emailState2 = emailState;
        } else {
            qc5Var.e0(-440843809);
            int i3 = i2 & 112;
            Object[] objArr = i3 == 32;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objArr != false || objS == j48Var) {
                objS = new au8(11, function1);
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
            qc5Var.e0(-2016011034);
            boolean z2 = i3 == 32;
            Object objS2 = qc5Var.S();
            if (z2 || objS2 == j48Var) {
                objS2 = new au8(12, function1);
                qc5Var.o0(objS2);
            }
            qc5Var.q(false);
            BackButtonKt.BackButton((ma5) objS2, qc5Var, 0);
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2b_sso_discovery_email_title), 1, null, qc5Var, 0, 9);
            Modifier modifierD = m8b.d(r08Var, 1.0f);
            qc5Var.e0(-2015992009);
            boolean z3 = i3 == 32;
            Object objS3 = qc5Var.S();
            if (z3 || objS3 == j48Var) {
                z = true;
                objS3 = new r4a(1 == true ? 1 : 0, function1);
                qc5Var.o0(objS3);
            } else {
                z = true;
            }
            qc5Var.q(false);
            os6 os6Var = new os6(62, (Function1) objS3);
            qc5Var.e0(-2016000303);
            boolean z4 = i3 == 32 ? z : false;
            Object objS4 = qc5Var.S();
            if (z4 || objS4 == j48Var) {
                objS4 = new r4a(2, function1);
                qc5Var.o0(objS4);
            }
            qc5Var.q(false);
            EmailInputKt.EmailInput(modifierD, emailState, null, os6Var, (Function1) objS4, qc5Var, ((i2 << 3) & 112) | 6, 4);
            emailState2 = emailState;
            i1f.a(qc5Var, m8b.f(r08Var, 16.0f));
            boolean zD = rg6.d(emailState2.getValidEmail(), Boolean.TRUE);
            String strI = j5f.i(qc5Var, R.string.stytch_button_continue);
            qc5Var.e0(-2015978851);
            boolean z5 = i3 == 32 ? z : false;
            Object objS5 = qc5Var.S();
            if (z5 || objS5 == j48Var) {
                objS5 = new au8(13, function1);
                qc5Var.o0(objS5);
            }
            qc5Var.q(false);
            StytchButtonKt.StytchButton(null, strI, zD, (ma5) objS5, qc5Var, 0, 1);
            qc5Var = qc5Var;
            qc5Var.q(z);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new sd9(emailState2, function1, i, 5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SSODiscoveryEmailScreenComposable$lambda$12$lambda$11$lambda$10(Function1 function1) {
        function1.invoke(SSODiscoveryEmailScreenAction.UseSSODiscoveryConnections.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SSODiscoveryEmailScreenComposable$lambda$12$lambda$5$lambda$4(Function1 function1) {
        function1.invoke(SSODiscoveryEmailScreenAction.ResetEverything.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SSODiscoveryEmailScreenComposable$lambda$12$lambda$7$lambda$6(Function1 function1, ns6 ns6Var) {
        ns6Var.getClass();
        function1.invoke(SSODiscoveryEmailScreenAction.SetEmailShouldBeValidated.INSTANCE);
        function1.invoke(SSODiscoveryEmailScreenAction.UseSSODiscoveryConnections.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SSODiscoveryEmailScreenComposable$lambda$12$lambda$9$lambda$8(Function1 function1, String str) {
        str.getClass();
        function1.invoke(new SSODiscoveryEmailScreenAction.UpdateMemberEmailAddress(str));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SSODiscoveryEmailScreenComposable$lambda$13(EmailState emailState, Function1 function1, int i, Composer composer, int i2) {
        SSODiscoveryEmailScreenComposable(emailState, function1, composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SSODiscoveryEmailScreenComposable$lambda$3$lambda$2(Function1 function1) {
        function1.invoke(SSODiscoveryEmailScreenAction.ResetEverything.INSTANCE);
        return iic.a;
    }
}
