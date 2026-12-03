package com.stytch.sdk.ui.b2b.screens.passwordSetNew;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.shared.components.BackButtonKt;
import com.stytch.sdk.ui.shared.components.BodyTextKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.components.StytchTextButtonKt;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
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
import defpackage.iw2;
import defpackage.j48;
import defpackage.j5f;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m0f;
import defpackage.m43;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.nr;
import defpackage.qc5;
import defpackage.qv2;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sm9;
import defpackage.tcf;
import defpackage.xp6;
import defpackage.xu1;
import defpackage.yg;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class PasswordSetNewScreenKt {
    public static final void PasswordSetNewScreen(PasswordSetNewScreenViewModel passwordSetNewScreenViewModel, Composer composer, int i) {
        int i2;
        passwordSetNewScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1659205759);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(passwordSetNewScreenViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            PasswordSetNewScreenState passwordSetNewScreenState = (PasswordSetNewScreenState) m0f.b(passwordSetNewScreenViewModel.getPasswordSetNewScreenState(), qc5Var, 0).getValue();
            qc5Var.e0(1316959650);
            boolean zI = qc5Var.i(passwordSetNewScreenViewModel);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new PasswordSetNewScreenKt$PasswordSetNewScreen$1$1(passwordSetNewScreenViewModel);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            PasswordSetNewScreenComposable(passwordSetNewScreenState, (Function1) ((xp6) objS), qc5Var, 0);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(passwordSetNewScreenViewModel, i, 18);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordSetNewScreen$lambda$1(PasswordSetNewScreenViewModel passwordSetNewScreenViewModel, int i, Composer composer, int i2) {
        PasswordSetNewScreen(passwordSetNewScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    private static final void PasswordSetNewScreenComposable(PasswordSetNewScreenState passwordSetNewScreenState, Function1 function1, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1218194086);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(passwordSetNewScreenState) : qc5Var.i(passwordSetNewScreenState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(function1) ? 32 : 16;
        }
        int i3 = 29;
        if ((i2 & 19) == 18 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            StytchTheme stytchTheme = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            qc5Var.e0(-849235684);
            int i4 = i2 & 112;
            int i5 = 1;
            int i6 = 0;
            boolean z = i4 == 32;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (z || objS == j48Var) {
                objS = new xu1(i3, function1);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            fte.a(true, (ma5) objS, qc5Var, 6, 0);
            iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
            int iB = cjf.b(qc5Var);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, r08.b);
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
            qc5Var.e0(215175683);
            boolean z2 = i4 == 32;
            Object objS2 = qc5Var.S();
            if (z2 || objS2 == j48Var) {
                objS2 = new au8(i6, function1);
                qc5Var.o0(objS2);
            }
            qc5Var.q(false);
            BackButtonKt.BackButton((ma5) objS2, qc5Var, 0);
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2b_check_your_email_title), 1, null, qc5Var, 0, 9);
            BodyTextKt.m107BodyTextY15OHEs((Modifier) null, j5f.h(R.string.stytch_b2b_password_set_new_body, new Object[]{passwordSetNewScreenState.getEmailState().getEmailAddress()}, qc5Var), 0, new qv2(tcf.b(stytchTheme.getSecondaryTextColor())), qc5Var, 0, 5);
            String strI = j5f.i(qc5Var, R.string.stytch_b2b_password_reset_title);
            Integer numValueOf = Integer.valueOf(stytchTheme.getSecondaryTextColor());
            qc5Var.e0(215193105);
            boolean z3 = i4 == 32;
            Object objS3 = qc5Var.S();
            if (z3 || objS3 == j48Var) {
                objS3 = new au8(i5, function1);
                qc5Var.o0(objS3);
            }
            qc5Var.q(false);
            StytchTextButtonKt.StytchTextButton((Modifier) null, strI, numValueOf, (ma5) objS3, qc5Var, 0, 1);
            qc5Var.q(true);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new yg(passwordSetNewScreenState, function1, i, 29);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordSetNewScreenComposable$lambda$3$lambda$2(Function1 function1) {
        function1.invoke(PasswordSetNewAction.ResetEverything.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordSetNewScreenComposable$lambda$8$lambda$5$lambda$4(Function1 function1) {
        function1.invoke(PasswordSetNewAction.ResetEverything.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordSetNewScreenComposable$lambda$8$lambda$7$lambda$6(Function1 function1) {
        function1.invoke(PasswordSetNewAction.ResetByEmailStart.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordSetNewScreenComposable$lambda$9(PasswordSetNewScreenState passwordSetNewScreenState, Function1 function1, int i, Composer composer, int i2) {
        PasswordSetNewScreenComposable(passwordSetNewScreenState, function1, composer, bc3.h(i | 1));
        return iic.a;
    }
}
