package com.stytch.sdk.ui.b2b.screens.smsOTPEnrollment;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.shared.components.BackButtonKt;
import com.stytch.sdk.ui.shared.components.BodyTextKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.components.PhoneEntryKt;
import com.stytch.sdk.ui.shared.data.PhoneNumberState;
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
import defpackage.jz;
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
import defpackage.sd9;
import defpackage.sm9;
import defpackage.xp6;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SMSOTPEnrollmentScreenKt {
    public static final void SMSOTPEnrollmentScreen(SMSOTPEnrollmentScreenViewModel sMSOTPEnrollmentScreenViewModel, Composer composer, int i) {
        int i2;
        sMSOTPEnrollmentScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(364468519);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(sMSOTPEnrollmentScreenViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            PhoneNumberState phoneNumberState = (PhoneNumberState) m0f.b(sMSOTPEnrollmentScreenViewModel.getPhoneNumberState(), qc5Var, 0).getValue();
            qc5Var.e0(1871795266);
            boolean zI = qc5Var.i(sMSOTPEnrollmentScreenViewModel);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new SMSOTPEnrollmentScreenKt$SMSOTPEnrollmentScreen$1$1(sMSOTPEnrollmentScreenViewModel);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            SMSOTPEnrollmentScreenComposable(phoneNumberState, (Function1) ((xp6) objS), qc5Var, 0);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(sMSOTPEnrollmentScreenViewModel, i, 21);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SMSOTPEnrollmentScreen$lambda$1(SMSOTPEnrollmentScreenViewModel sMSOTPEnrollmentScreenViewModel, int i, Composer composer, int i2) {
        SMSOTPEnrollmentScreen(sMSOTPEnrollmentScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    private static final void SMSOTPEnrollmentScreenComposable(PhoneNumberState phoneNumberState, Function1 function1, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1129590497);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(phoneNumberState) : qc5Var.i(phoneNumberState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            qc5Var.e0(-1322044928);
            int i3 = i2 & 112;
            boolean z = i3 == 32;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (z || objS == j48Var) {
                objS = new au8(7, function1);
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
            qc5Var.e0(425231527);
            boolean z2 = i3 == 32;
            Object objS2 = qc5Var.S();
            if (z2 || objS2 == j48Var) {
                objS2 = new au8(8, function1);
                qc5Var.o0(objS2);
            }
            qc5Var.q(false);
            BackButtonKt.BackButton((ma5) objS2, qc5Var, 0);
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2b_mfa_sms_enrollment_title), 1, null, qc5Var, 0, 9);
            BodyTextKt.m107BodyTextY15OHEs((Modifier) null, j5f.i(qc5Var, R.string.stytch_b2b_mfa_sms_enrollment_body), 0, (qv2) null, qc5Var, 0, 13);
            String countryCode = phoneNumberState.getCountryCode();
            qc5Var.e0(425243549);
            boolean z3 = i3 == 32;
            Object objS3 = qc5Var.S();
            if (z3 || objS3 == j48Var) {
                objS3 = new jz(28, function1);
                qc5Var.o0(objS3);
            }
            Function1 function2 = (Function1) objS3;
            qc5Var.q(false);
            String phoneNumber = phoneNumberState.getPhoneNumber();
            qc5Var.e0(425248221);
            boolean z4 = i3 == 32;
            Object objS4 = qc5Var.S();
            if (z4 || objS4 == j48Var) {
                objS4 = new jz(29, function1);
                qc5Var.o0(objS4);
            }
            Function1 function3 = (Function1) objS4;
            qc5Var.q(false);
            qc5Var.e0(425251404);
            boolean z5 = i3 == 32;
            Object objS5 = qc5Var.S();
            if (z5 || objS5 == j48Var) {
                objS5 = new au8(9, function1);
                qc5Var.o0(objS5);
            }
            qc5Var.q(false);
            PhoneEntryKt.PhoneEntry(countryCode, function2, phoneNumber, function3, null, (ma5) objS5, null, qc5Var, 0, 80);
            qc5Var = qc5Var;
            qc5Var.q(true);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new sd9(phoneNumberState, function1, i, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SMSOTPEnrollmentScreenComposable$lambda$12$lambda$11$lambda$10(Function1 function1) {
        function1.invoke(new SMSOTPEnrollmentAction.Send(true));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SMSOTPEnrollmentScreenComposable$lambda$12$lambda$5$lambda$4(Function1 function1) {
        function1.invoke(SMSOTPEnrollmentAction.GoToMFAEnrollment.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SMSOTPEnrollmentScreenComposable$lambda$12$lambda$7$lambda$6(Function1 function1, String str) {
        str.getClass();
        function1.invoke(new SMSOTPEnrollmentAction.UpdateMemberCountryCode(str));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SMSOTPEnrollmentScreenComposable$lambda$12$lambda$9$lambda$8(Function1 function1, String str) {
        str.getClass();
        function1.invoke(new SMSOTPEnrollmentAction.UpdateMemberPhoneNumber(str));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SMSOTPEnrollmentScreenComposable$lambda$13(PhoneNumberState phoneNumberState, Function1 function1, int i, Composer composer, int i2) {
        SMSOTPEnrollmentScreenComposable(phoneNumberState, function1, composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SMSOTPEnrollmentScreenComposable$lambda$3$lambda$2(Function1 function1) {
        function1.invoke(SMSOTPEnrollmentAction.GoToMFAEnrollment.INSTANCE);
        return iic.a;
    }
}
