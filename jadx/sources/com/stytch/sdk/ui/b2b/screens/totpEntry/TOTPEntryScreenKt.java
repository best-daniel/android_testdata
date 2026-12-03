package com.stytch.sdk.ui.b2b.screens.totpEntry;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.shared.components.BackButtonKt;
import com.stytch.sdk.ui.shared.components.Body2TextKt;
import com.stytch.sdk.ui.shared.components.BodyTextKt;
import com.stytch.sdk.ui.shared.components.OTPEntryKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.components.StytchTextButtonKt;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import com.stytch.sdk.ui.shared.utils.StringResourceStylerKt;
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
import defpackage.iic;
import defpackage.iof;
import defpackage.iw2;
import defpackage.j48;
import defpackage.j5f;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m43;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.nr;
import defpackage.qc5;
import defpackage.qv2;
import defpackage.r08;
import defpackage.r4a;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sd9;
import defpackage.sm9;
import defpackage.tcf;
import defpackage.xp6;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class TOTPEntryScreenKt {
    public static final void TOTPEntryScreen(TOTPEntryScreenViewModel tOTPEntryScreenViewModel, Composer composer, int i) {
        int i2;
        tOTPEntryScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(36188181);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(tOTPEntryScreenViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            TOTPEntryScreenState tOTPEntryScreenState = (TOTPEntryScreenState) e50.b(tOTPEntryScreenViewModel.getTotpEntryState(), qc5Var).getValue();
            qc5Var.e0(-264843908);
            boolean zI = qc5Var.i(tOTPEntryScreenViewModel);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new TOTPEntryScreenKt$TOTPEntryScreen$1$1(tOTPEntryScreenViewModel);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            TOTPEntryScreenComposable(tOTPEntryScreenState, (Function1) ((xp6) objS), qc5Var, 0);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(tOTPEntryScreenViewModel, i, 27);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic TOTPEntryScreen$lambda$1(TOTPEntryScreenViewModel tOTPEntryScreenViewModel, int i, Composer composer, int i2) {
        TOTPEntryScreen(tOTPEntryScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    private static final void TOTPEntryScreenComposable(TOTPEntryScreenState tOTPEntryScreenState, Function1 function1, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(2041153512);
        if ((i & 6) == 0) {
            i2 = (qc5Var.g(tOTPEntryScreenState) ? 4 : 2) | i;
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
            boolean zIsEnrolling = tOTPEntryScreenState.isEnrolling();
            qc5Var.e0(610534874);
            int i3 = i2 & 112;
            boolean z = i3 == 32;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (z || objS == j48Var) {
                objS = new au8(22, function1);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            fte.a(zIsEnrolling, (ma5) objS, qc5Var, 0, 0);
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
            qc5Var.e0(-1398477049);
            if (tOTPEntryScreenState.isEnrolling()) {
                qc5Var.e0(-1398475571);
                boolean z2 = i3 == 32;
                Object objS2 = qc5Var.S();
                if (z2 || objS2 == j48Var) {
                    objS2 = new au8(23, function1);
                    qc5Var.o0(objS2);
                }
                qc5Var.q(false);
                BackButtonKt.BackButton((ma5) objS2, qc5Var, 0);
            }
            qc5Var.q(false);
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2b_code_verification_title), 1, null, qc5Var, 0, 9);
            BodyTextKt.m107BodyTextY15OHEs((Modifier) null, j5f.i(qc5Var, R.string.stytch_b2b_totp_entry_body), 0, (qv2) null, qc5Var, 0, 13);
            qc5Var.e0(-1398465908);
            String strI = tOTPEntryScreenState.isInvalid() ? j5f.i(qc5Var, R.string.stytch_b2b_error_invalid_totp) : null;
            qc5Var.q(false);
            qc5Var.e0(-1398462229);
            boolean z3 = i3 == 32;
            Object objS3 = qc5Var.S();
            if (z3 || objS3 == j48Var) {
                objS3 = new r4a(5, function1);
                qc5Var.o0(objS3);
            }
            qc5Var.q(false);
            OTPEntryKt.OTPEntry(strI, (Function1) objS3, qc5Var, 0, 0);
            if (tOTPEntryScreenState.isEnrolling()) {
                qc5Var.e0(-402283393);
                Body2TextKt.m106Body2TextY15OHEs(null, StringResourceStylerKt.getStyledText(context, R.string.stytch_b2b_totp_entry_get_new_code, new Object[0]), 0, null, qc5Var, 0, 13);
                qc5Var.q(false);
            } else {
                qc5Var.e0(-402553124);
                String strI2 = j5f.i(qc5Var, R.string.stytch_b2b_totp_entry_use_backup_code);
                Integer numValueOf = Integer.valueOf(stytchTheme.getSecondaryTextColor());
                qc5Var.e0(-1398452886);
                boolean z4 = i3 == 32;
                Object objS4 = qc5Var.S();
                if (z4 || objS4 == j48Var) {
                    objS4 = new au8(24, function1);
                    qc5Var.o0(objS4);
                }
                qc5Var.q(false);
                StytchTextButtonKt.StytchTextButton((Modifier) null, strI2, numValueOf, (ma5) objS4, qc5Var, 0, 1);
                qc5Var.q(false);
            }
            qc5Var.e0(-1398446150);
            if (tOTPEntryScreenState.isSmsOtpAvailable()) {
                iof.a(null, 1.0f, tcf.b(stytchTheme.getInputBorderColor()), qc5Var, 48, 1);
                String strI3 = j5f.i(qc5Var, R.string.stytch_b2b_mfa_totp_enrollment_switch_to_sms);
                qc5Var.e0(-1398436410);
                boolean z5 = i3 == 32;
                Object objS5 = qc5Var.S();
                if (z5 || objS5 == j48Var) {
                    objS5 = new au8(25, function1);
                    qc5Var.o0(objS5);
                }
                qc5Var.q(false);
                StytchTextButtonKt.StytchTextButton((Modifier) null, strI3, (Integer) null, (ma5) objS5, qc5Var, 0, 5);
            }
            qc5Var.q(false);
            qc5Var.q(true);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new sd9(tOTPEntryScreenState, function1, i, 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic TOTPEntryScreenComposable$lambda$12$lambda$11$lambda$10(Function1 function1) {
        function1.invoke(TOTPEntryScreenAction.TextMeACode.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic TOTPEntryScreenComposable$lambda$12$lambda$5$lambda$4(Function1 function1) {
        function1.invoke(TOTPEntryScreenAction.GoToTOTPEnrollment.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic TOTPEntryScreenComposable$lambda$12$lambda$7$lambda$6(Function1 function1, String str) {
        str.getClass();
        function1.invoke(new TOTPEntryScreenAction.ValidateCode(str));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic TOTPEntryScreenComposable$lambda$12$lambda$9$lambda$8(Function1 function1) {
        function1.invoke(TOTPEntryScreenAction.UseRecoveryCode.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic TOTPEntryScreenComposable$lambda$13(TOTPEntryScreenState tOTPEntryScreenState, Function1 function1, int i, Composer composer, int i2) {
        TOTPEntryScreenComposable(tOTPEntryScreenState, function1, composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic TOTPEntryScreenComposable$lambda$3$lambda$2(Function1 function1) {
        function1.invoke(TOTPEntryScreenAction.GoToTOTPEnrollment.INSTANCE);
        return iic.a;
    }
}
