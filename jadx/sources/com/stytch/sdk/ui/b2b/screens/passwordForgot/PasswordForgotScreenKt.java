package com.stytch.sdk.ui.b2b.screens.passwordForgot;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.shared.components.BackButtonKt;
import com.stytch.sdk.ui.shared.components.BodyTextKt;
import com.stytch.sdk.ui.shared.components.EmailInputKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.components.StytchButtonKt;
import com.stytch.sdk.ui.shared.data.EmailState;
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
import defpackage.i1f;
import defpackage.iic;
import defpackage.iw2;
import defpackage.j48;
import defpackage.j5f;
import defpackage.jz;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m0f;
import defpackage.m43;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.nr;
import defpackage.ns6;
import defpackage.os6;
import defpackage.qc5;
import defpackage.qv2;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sm9;
import defpackage.xp6;
import defpackage.xu1;
import defpackage.yg;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class PasswordForgotScreenKt {
    public static final void PasswordForgotScreen(PasswordForgotScreenViewModel passwordForgotScreenViewModel, Composer composer, int i) {
        int i2;
        passwordForgotScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-136320553);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(passwordForgotScreenViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            PasswordForgotScreenState passwordForgotScreenState = (PasswordForgotScreenState) m0f.b(passwordForgotScreenViewModel.getPasswordForgotScreenState(), qc5Var, 0).getValue();
            qc5Var.e0(-1326538718);
            boolean zI = qc5Var.i(passwordForgotScreenViewModel);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new PasswordForgotScreenKt$PasswordForgotScreen$1$1(passwordForgotScreenViewModel);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            PasswordForgotScreenComposable(passwordForgotScreenState, (Function1) ((xp6) objS), qc5Var, 0);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(passwordForgotScreenViewModel, i, 16);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordForgotScreen$lambda$1(PasswordForgotScreenViewModel passwordForgotScreenViewModel, int i, Composer composer, int i2) {
        PasswordForgotScreen(passwordForgotScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    private static final void PasswordForgotScreenComposable(PasswordForgotScreenState passwordForgotScreenState, Function1 function1, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1857735152);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(passwordForgotScreenState) : qc5Var.i(passwordForgotScreenState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            qc5Var.e0(-795353476);
            int i3 = i2 & 112;
            boolean z = i3 == 32;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (z || objS == j48Var) {
                objS = new xu1(23, function1);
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
            qc5Var.e0(531918691);
            boolean z2 = i3 == 32;
            Object objS2 = qc5Var.S();
            if (z2 || objS2 == j48Var) {
                objS2 = new xu1(24, function1);
                qc5Var.o0(objS2);
            }
            qc5Var.q(false);
            BackButtonKt.BackButton((ma5) objS2, qc5Var, 0);
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2b_password_forgot_title), 1, null, qc5Var, 0, 9);
            BodyTextKt.m107BodyTextY15OHEs((Modifier) null, j5f.i(qc5Var, R.string.stytch_b2b_password_forgot_body), 0, (qv2) null, qc5Var, 0, 13);
            Modifier modifierD = m8b.d(r08Var, 1.0f);
            EmailState emailState = passwordForgotScreenState.getEmailState();
            qc5Var.e0(531937438);
            boolean z3 = i3 == 32;
            Object objS3 = qc5Var.S();
            int i4 = 25;
            if (z3 || objS3 == j48Var) {
                objS3 = new jz(i4, function1);
                qc5Var.o0(objS3);
            }
            qc5Var.q(false);
            os6 os6Var = new os6(62, (Function1) objS3);
            qc5Var.e0(531932988);
            boolean z4 = i3 == 32;
            Object objS4 = qc5Var.S();
            if (z4 || objS4 == j48Var) {
                objS4 = new jz(26, function1);
                qc5Var.o0(objS4);
            }
            qc5Var.q(false);
            EmailInputKt.EmailInput(modifierD, emailState, null, os6Var, (Function1) objS4, qc5Var, 6, 4);
            qc5Var = qc5Var;
            i1f.a(qc5Var, m8b.f(r08Var, 16.0f));
            boolean z5 = !passwordForgotScreenState.getEmailState().getShouldValidateEmail() || rg6.d(passwordForgotScreenState.getEmailState().getValidEmail(), Boolean.TRUE);
            String strI = j5f.i(qc5Var, R.string.stytch_button_continue);
            qc5Var.e0(531951270);
            boolean z6 = i3 == 32;
            Object objS5 = qc5Var.S();
            if (z6 || objS5 == j48Var) {
                objS5 = new xu1(i4, function1);
                qc5Var.o0(objS5);
            }
            qc5Var.q(false);
            StytchButtonKt.StytchButton(null, strI, z5, (ma5) objS5, qc5Var, 0, 1);
            qc5Var.q(true);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new yg(passwordForgotScreenState, function1, i, 27);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordForgotScreenComposable$lambda$12$lambda$11$lambda$10(Function1 function1) {
        function1.invoke(PasswordForgotAction.Submit.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordForgotScreenComposable$lambda$12$lambda$5$lambda$4(Function1 function1) {
        function1.invoke(PasswordForgotAction.ResetEverything.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordForgotScreenComposable$lambda$12$lambda$7$lambda$6(Function1 function1, ns6 ns6Var) {
        ns6Var.getClass();
        function1.invoke(PasswordForgotAction.SetEmailAddressShouldBeValidated.INSTANCE);
        function1.invoke(PasswordForgotAction.Submit.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordForgotScreenComposable$lambda$12$lambda$9$lambda$8(Function1 function1, String str) {
        str.getClass();
        function1.invoke(new PasswordForgotAction.UpdateMemberEmailAddress(str));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordForgotScreenComposable$lambda$13(PasswordForgotScreenState passwordForgotScreenState, Function1 function1, int i, Composer composer, int i2) {
        PasswordForgotScreenComposable(passwordForgotScreenState, function1, composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordForgotScreenComposable$lambda$3$lambda$2(Function1 function1) {
        function1.invoke(PasswordForgotAction.ResetEverything.INSTANCE);
        return iic.a;
    }
}
