package com.stytch.sdk.ui.b2b.screens.passwordReset;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.shared.components.BackButtonKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.components.PasswordInputKt;
import com.stytch.sdk.ui.shared.components.StytchButtonKt;
import com.stytch.sdk.ui.shared.data.PasswordState;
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
import defpackage.qc5;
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
public final class PasswordResetScreenKt {
    public static final void PasswordResetScreen(PasswordResetScreenViewModel passwordResetScreenViewModel, Composer composer, int i) {
        int i2;
        passwordResetScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(938880007);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(passwordResetScreenViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            PasswordResetScreenState passwordResetScreenState = (PasswordResetScreenState) m0f.b(passwordResetScreenViewModel.getPasswordResetScreenState(), qc5Var, 0).getValue();
            qc5Var.e0(-1735256722);
            boolean zI = qc5Var.i(passwordResetScreenViewModel);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new PasswordResetScreenKt$PasswordResetScreen$1$1(passwordResetScreenViewModel);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            PasswordResetScreenComposable(passwordResetScreenState, (Function1) ((xp6) objS), qc5Var, 0);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(passwordResetScreenViewModel, i, 17);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordResetScreen$lambda$1(PasswordResetScreenViewModel passwordResetScreenViewModel, int i, Composer composer, int i2) {
        PasswordResetScreen(passwordResetScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    private static final void PasswordResetScreenComposable(PasswordResetScreenState passwordResetScreenState, Function1 function1, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(598641050);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(passwordResetScreenState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            qc5Var.e0(1740616807);
            int i3 = i2 & 112;
            boolean z = i3 == 32;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (z || objS == j48Var) {
                objS = new xu1(26, function1);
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
            qc5Var.e0(-1147202770);
            boolean z2 = i3 == 32;
            Object objS2 = qc5Var.S();
            int i4 = 27;
            if (z2 || objS2 == j48Var) {
                objS2 = new xu1(i4, function1);
                qc5Var.o0(objS2);
            }
            qc5Var.q(false);
            BackButtonKt.BackButton((ma5) objS2, qc5Var, 0);
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2b_set_a_new_password), 1, null, qc5Var, 0, 9);
            String strI = j5f.i(qc5Var, R.string.stytch_label_password);
            PasswordState passwordState = passwordResetScreenState.getPasswordState();
            qc5Var.e0(-1147191457);
            boolean z3 = i3 == 32;
            Object objS3 = qc5Var.S();
            if (z3 || objS3 == j48Var) {
                objS3 = new jz(i4, function1);
                qc5Var.o0(objS3);
            }
            qc5Var.q(false);
            PasswordInputKt.PasswordInput(passwordState, (Function1) objS3, null, strI, qc5Var, 0, 4);
            Modifier modifierF2 = m8b.f(r08Var, 45.0f);
            String strI2 = j5f.i(qc5Var, R.string.stytch_button_continue);
            boolean validPassword = passwordResetScreenState.getPasswordState().getValidPassword();
            qc5Var.e0(-1147184975);
            boolean z4 = i3 == 32;
            Object objS4 = qc5Var.S();
            if (z4 || objS4 == j48Var) {
                objS4 = new xu1(28, function1);
                qc5Var.o0(objS4);
            }
            qc5Var.q(false);
            StytchButtonKt.StytchButton(modifierF2, strI2, validPassword, (ma5) objS4, qc5Var, 6, 0);
            qc5Var.q(true);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new yg(passwordResetScreenState, function1, i, 28);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordResetScreenComposable$lambda$10$lambda$5$lambda$4(Function1 function1) {
        function1.invoke(PasswordResetAction.ResetEverything.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordResetScreenComposable$lambda$10$lambda$7$lambda$6(Function1 function1, String str) {
        str.getClass();
        function1.invoke(new PasswordResetAction.UpdateMemberPassword(str));
        function1.invoke(PasswordResetAction.CallStrengthCheck.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordResetScreenComposable$lambda$10$lambda$9$lambda$8(Function1 function1) {
        function1.invoke(PasswordResetAction.Submit.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordResetScreenComposable$lambda$11(PasswordResetScreenState passwordResetScreenState, Function1 function1, int i, Composer composer, int i2) {
        PasswordResetScreenComposable(passwordResetScreenState, function1, composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordResetScreenComposable$lambda$3$lambda$2(Function1 function1) {
        function1.invoke(PasswordResetAction.ResetEverything.INSTANCE);
        return iic.a;
    }
}
