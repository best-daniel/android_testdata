package com.stytch.sdk.ui.b2b.screens.emailConfirmation;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.stytch.sdk.ui.shared.components.BodyTextKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.components.StytchTextButtonKt;
import com.stytch.sdk.ui.shared.utils.StringResourceStylerKt;
import defpackage.bb5;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.cjf;
import defpackage.f63;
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
import defpackage.x21;
import defpackage.xp6;
import defpackage.xze;
import defpackage.y68;
import defpackage.yg;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class EmailConfirmationScreenKt {
    public static final void EmailConfirmationScreen(EmailConfirmationScreenRoute emailConfirmationScreenRoute, EmailConfirmationScreenViewModel emailConfirmationScreenViewModel, Composer composer, int i) {
        int i2;
        emailConfirmationScreenRoute.getClass();
        emailConfirmationScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-2115961549);
        if ((i & 6) == 0) {
            i2 = (qc5Var.g(emailConfirmationScreenRoute) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(emailConfirmationScreenViewModel) ? 32 : 16;
        }
        int i3 = 14;
        if ((i2 & 19) == 18 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            y68 y68VarB = m0f.b(emailConfirmationScreenViewModel.getEmailConfirmationScreenState(), qc5Var, 0);
            qc5Var.e0(332929246);
            boolean zI = ((i2 & 14) == 4) | qc5Var.i(emailConfirmationScreenViewModel);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (zI || objS == j48Var) {
                objS = new EmailConfirmationScreenKt$EmailConfirmationScreen$1$1(emailConfirmationScreenViewModel, emailConfirmationScreenRoute, null);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            xze.f((bb5) objS, qc5Var, emailConfirmationScreenRoute);
            EmailConfirmationScreenState emailConfirmationScreenState = (EmailConfirmationScreenState) y68VarB.getValue();
            if (!rg6.d(emailConfirmationScreenState, EmailConfirmationScreenState.Loading.INSTANCE)) {
                if (!(emailConfirmationScreenState instanceof EmailConfirmationScreenState.Ready)) {
                    x21.d();
                    return;
                }
                EmailConfirmationScreenState.Ready ready = (EmailConfirmationScreenState.Ready) emailConfirmationScreenState;
                qc5Var.e0(332938325);
                boolean zI2 = qc5Var.i(emailConfirmationScreenViewModel);
                Object objS2 = qc5Var.S();
                if (zI2 || objS2 == j48Var) {
                    objS2 = new EmailConfirmationScreenKt$EmailConfirmationScreen$2$1(emailConfirmationScreenViewModel);
                    qc5Var.o0(objS2);
                }
                qc5Var.q(false);
                EmailConfirmationScreenComposable(ready, (ma5) ((xp6) objS2), qc5Var, 0);
            }
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new yg(emailConfirmationScreenRoute, emailConfirmationScreenViewModel, i, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic EmailConfirmationScreen$lambda$2(EmailConfirmationScreenRoute emailConfirmationScreenRoute, EmailConfirmationScreenViewModel emailConfirmationScreenViewModel, int i, Composer composer, int i2) {
        EmailConfirmationScreen(emailConfirmationScreenRoute, emailConfirmationScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    private static final void EmailConfirmationScreenComposable(EmailConfirmationScreenState.Ready ready, ma5 ma5Var, Composer composer, int i) {
        int i2;
        ma5 ma5Var2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-2124683970);
        if ((i & 6) == 0) {
            i2 = (qc5Var.g(ready) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(ma5Var) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && qc5Var.G()) {
            qc5Var.Y();
            ma5Var2 = ma5Var;
        } else {
            Context context = (Context) qc5Var.k(AndroidCompositionLocals_androidKt.b);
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
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, ready.getTitle()), 1, null, qc5Var, 0, 9);
            BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, ready.getMessage(), ready.getEmailAddress()), 0, (qv2) null, qc5Var, 0, 13);
            ma5Var2 = ma5Var;
            StytchTextButtonKt.StytchTextButton((Modifier) null, j5f.i(qc5Var, ready.getBottomText()), (Integer) null, ma5Var2, qc5Var, (i2 << 6) & 7168, 5);
            qc5Var.q(true);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new yg(ready, ma5Var2, i, 13);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic EmailConfirmationScreenComposable$lambda$4(EmailConfirmationScreenState.Ready ready, ma5 ma5Var, int i, Composer composer, int i2) {
        EmailConfirmationScreenComposable(ready, ma5Var, composer, bc3.h(i | 1));
        return iic.a;
    }
}
