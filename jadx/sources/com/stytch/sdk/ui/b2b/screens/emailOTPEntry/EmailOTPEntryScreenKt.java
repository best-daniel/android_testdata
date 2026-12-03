package com.stytch.sdk.ui.b2b.screens.emailOTPEntry;

import androidx.compose.runtime.Composer;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.b2b.components.ResendableOTPKt;
import defpackage.bc3;
import defpackage.e50;
import defpackage.g18;
import defpackage.iic;
import defpackage.j48;
import defpackage.j5f;
import defpackage.jz;
import defpackage.ma5;
import defpackage.qc5;
import defpackage.s43;
import defpackage.sm9;
import defpackage.su;
import defpackage.xp6;
import defpackage.xu1;
import defpackage.yg;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class EmailOTPEntryScreenKt {
    public static final void EmailOTPEntryScreen(EmailOTPEntryScreenViewModel emailOTPEntryScreenViewModel, Composer composer, int i) {
        int i2;
        emailOTPEntryScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-461323387);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(emailOTPEntryScreenViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            EmailOTPEntryScreenState emailOTPEntryScreenState = (EmailOTPEntryScreenState) e50.b(emailOTPEntryScreenViewModel.getEmailOtpEntryState(), qc5Var).getValue();
            qc5Var.e0(-2005089716);
            boolean zI = qc5Var.i(emailOTPEntryScreenViewModel);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new EmailOTPEntryScreenKt$EmailOTPEntryScreen$1$1(emailOTPEntryScreenViewModel);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            EmailOTPEntryScreenComposable(emailOTPEntryScreenState, (Function1) ((xp6) objS), qc5Var, 0);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(emailOTPEntryScreenViewModel, i, 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic EmailOTPEntryScreen$lambda$1(EmailOTPEntryScreenViewModel emailOTPEntryScreenViewModel, int i, Composer composer, int i2) {
        EmailOTPEntryScreen(emailOTPEntryScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    private static final void EmailOTPEntryScreenComposable(EmailOTPEntryScreenState emailOTPEntryScreenState, Function1 function1, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-2051216424);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (qc5Var.g(emailOTPEntryScreenState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            String strI = j5f.i(qc5Var, R.string.stytch_b2b_code_verification_title);
            su recipientFormatted = emailOTPEntryScreenState.getRecipientFormatted();
            Integer errorMessage = emailOTPEntryScreenState.getErrorMessage();
            qc5Var.e0(817960834);
            String strI2 = errorMessage == null ? null : j5f.i(qc5Var, errorMessage.intValue());
            qc5Var.q(false);
            qc5Var.e0(817964026);
            int i4 = i2 & 112;
            boolean z = i4 == 32;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (z || objS == j48Var) {
                objS = new jz(9, function1);
                qc5Var.o0(objS);
            }
            Function1 function2 = (Function1) objS;
            qc5Var.q(false);
            qc5Var.e0(817966294);
            boolean z2 = i4 == 32;
            Object objS2 = qc5Var.S();
            if (z2 || objS2 == j48Var) {
                objS2 = new xu1(i3, function1);
                qc5Var.o0(objS2);
            }
            qc5Var.q(false);
            ResendableOTPKt.ResendableOTP(strI, recipientFormatted, false, null, function2, (ma5) objS2, strI2, 10, qc5Var, 12586368, 0);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new yg(emailOTPEntryScreenState, function1, i, 15);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic EmailOTPEntryScreenComposable$lambda$4$lambda$3(Function1 function1, String str) {
        str.getClass();
        function1.invoke(new EmailOTPEntryScreenAction.Submit(str));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic EmailOTPEntryScreenComposable$lambda$6$lambda$5(Function1 function1) {
        function1.invoke(EmailOTPEntryScreenAction.Resend.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic EmailOTPEntryScreenComposable$lambda$7(EmailOTPEntryScreenState emailOTPEntryScreenState, Function1 function1, int i, Composer composer, int i2) {
        EmailOTPEntryScreenComposable(emailOTPEntryScreenState, function1, composer, bc3.h(i | 1));
        return iic.a;
    }
}
