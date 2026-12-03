package com.stytch.sdk.ui.b2b.screens.passwordAuthenticate;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.shared.components.BackButtonKt;
import com.stytch.sdk.ui.shared.components.Body2TextKt;
import com.stytch.sdk.ui.shared.components.EmailAndPasswordEntryKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.data.EmailState;
import com.stytch.sdk.ui.shared.data.PasswordState;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import com.stytch.sdk.ui.shared.utils.StringResourceStylerKt;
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
import defpackage.n5e;
import defpackage.nr;
import defpackage.qc5;
import defpackage.qv2;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sm9;
import defpackage.su;
import defpackage.tcf;
import defpackage.xp6;
import defpackage.xu1;
import defpackage.yg;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class PasswordAuthenticateScreenKt {
    public static final void PasswordAuthenticateScreen(PasswordAuthenticateScreenViewModel passwordAuthenticateScreenViewModel, Composer composer, int i) {
        int i2;
        passwordAuthenticateScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(40056371);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(passwordAuthenticateScreenViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            PasswordAuthenticateScreenState passwordAuthenticateScreenState = (PasswordAuthenticateScreenState) m0f.b(passwordAuthenticateScreenViewModel.getPasswordAuthenticateScreenState(), qc5Var, 0).getValue();
            qc5Var.e0(401623970);
            boolean zI = qc5Var.i(passwordAuthenticateScreenViewModel);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new PasswordAuthenticateScreenKt$PasswordAuthenticateScreen$1$1(passwordAuthenticateScreenViewModel);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            PasswordAuthenticateScreenComposable(passwordAuthenticateScreenState, (Function1) ((xp6) objS), qc5Var, 0);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(passwordAuthenticateScreenViewModel, i, 15);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordAuthenticateScreen$lambda$1(PasswordAuthenticateScreenViewModel passwordAuthenticateScreenViewModel, int i, Composer composer, int i2) {
        PasswordAuthenticateScreen(passwordAuthenticateScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    private static final void PasswordAuthenticateScreenComposable(PasswordAuthenticateScreenState passwordAuthenticateScreenState, Function1 function1, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1676161780);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(passwordAuthenticateScreenState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            StytchTheme stytchTheme = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            Context context = (Context) qc5Var.k(AndroidCompositionLocals_androidKt.b);
            qc5Var.e0(852272706);
            int i3 = i2 & 112;
            boolean z = i3 == 32;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (z || objS == j48Var) {
                objS = new xu1(19, function1);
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
            qc5Var.e0(-1098115095);
            boolean z2 = i3 == 32;
            Object objS2 = qc5Var.S();
            if (z2 || objS2 == j48Var) {
                objS2 = new xu1(20, function1);
                qc5Var.o0(objS2);
            }
            qc5Var.q(false);
            BackButtonKt.BackButton((ma5) objS2, qc5Var, 0);
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2b_password_login_title), 1, null, qc5Var, 0, 9);
            EmailState emailState = passwordAuthenticateScreenState.getEmailState();
            qc5Var.e0(-1098105566);
            boolean z3 = i3 == 32;
            Object objS3 = qc5Var.S();
            if (z3 || objS3 == j48Var) {
                objS3 = new jz(23, function1);
                qc5Var.o0(objS3);
            }
            Function1 function2 = (Function1) objS3;
            qc5Var.q(false);
            PasswordState passwordState = passwordAuthenticateScreenState.getPasswordState();
            qc5Var.e0(-1098100706);
            boolean z4 = i3 == 32;
            Object objS4 = qc5Var.S();
            if (z4 || objS4 == j48Var) {
                objS4 = new jz(24, function1);
                qc5Var.o0(objS4);
            }
            Function1 function3 = (Function1) objS4;
            qc5Var.q(false);
            Boolean bool = Boolean.TRUE;
            qc5Var.e0(-1098096462);
            boolean z5 = i3 == 32;
            Object objS5 = qc5Var.S();
            if (z5 || objS5 == j48Var) {
                objS5 = new xu1(21, function1);
                qc5Var.o0(objS5);
            }
            qc5Var.q(false);
            EmailAndPasswordEntryKt.EmailAndPasswordEntry(emailState, function2, null, passwordState, function3, bool, (ma5) objS5, qc5Var, 196608, 4);
            qc5Var = qc5Var;
            i1f.a(qc5Var, m8b.f(r08Var, 16.0f));
            su styledText = StringResourceStylerKt.getStyledText(context, R.string.stytch_b2b_trouble_signing_in, new Object[0]);
            long jB = tcf.b(stytchTheme.getSecondaryTextColor());
            qc5Var.e0(-1098085956);
            boolean z6 = i3 == 32;
            Object objS6 = qc5Var.S();
            if (z6 || objS6 == j48Var) {
                objS6 = new xu1(22, function1);
                qc5Var.o0(objS6);
            }
            qc5Var.q(false);
            Body2TextKt.m106Body2TextY15OHEs(n5e.d(r08Var, (ma5) objS6), styledText, 0, new qv2(jB), qc5Var, 0, 4);
            qc5Var.q(true);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new yg(passwordAuthenticateScreenState, function1, i, 26);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordAuthenticateScreenComposable$lambda$14$lambda$11$lambda$10(Function1 function1) {
        function1.invoke(PasswordAuthenticateAction.Authenticate.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordAuthenticateScreenComposable$lambda$14$lambda$13$lambda$12(Function1 function1) {
        function1.invoke(PasswordAuthenticateAction.GoToPasswordForgot.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordAuthenticateScreenComposable$lambda$14$lambda$5$lambda$4(Function1 function1) {
        function1.invoke(PasswordAuthenticateAction.ResetEverything.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordAuthenticateScreenComposable$lambda$14$lambda$7$lambda$6(Function1 function1, String str) {
        str.getClass();
        function1.invoke(new PasswordAuthenticateAction.UpdateMemberEmailAddress(str));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordAuthenticateScreenComposable$lambda$14$lambda$9$lambda$8(Function1 function1, String str) {
        str.getClass();
        function1.invoke(new PasswordAuthenticateAction.UpdateMemberPassword(str));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordAuthenticateScreenComposable$lambda$15(PasswordAuthenticateScreenState passwordAuthenticateScreenState, Function1 function1, int i, Composer composer, int i2) {
        PasswordAuthenticateScreenComposable(passwordAuthenticateScreenState, function1, composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordAuthenticateScreenComposable$lambda$3$lambda$2(Function1 function1) {
        function1.invoke(PasswordAuthenticateAction.ResetEverything.INSTANCE);
        return iic.a;
    }
}
