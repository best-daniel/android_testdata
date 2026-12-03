package com.stytch.sdk.ui.b2b.screens.smsOTPEntry;

import androidx.compose.runtime.Composer;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.b2b.components.ResendableOTPKt;
import com.stytch.sdk.ui.b2b.data.MFASMSState;
import defpackage.au8;
import defpackage.b3b;
import defpackage.bb5;
import defpackage.bc3;
import defpackage.ch0;
import defpackage.g18;
import defpackage.g2c;
import defpackage.iic;
import defpackage.j48;
import defpackage.j5f;
import defpackage.jhb;
import defpackage.m0f;
import defpackage.ma5;
import defpackage.mq0;
import defpackage.qc5;
import defpackage.qg7;
import defpackage.r4a;
import defpackage.s43;
import defpackage.s65;
import defpackage.sd9;
import defpackage.sm9;
import defpackage.su;
import defpackage.t65;
import defpackage.tu;
import defpackage.w3c;
import defpackage.w55;
import defpackage.w65;
import defpackage.xp6;
import defpackage.xze;
import defpackage.y68;
import defpackage.ye2;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SMSOTPEntryScreenKt {
    public static final void SMSOTPEntryScreen(SMSOTPEntryScreenViewModel sMSOTPEntryScreenViewModel, Composer composer, int i) {
        int i2;
        sMSOTPEntryScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1498403615);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(sMSOTPEntryScreenViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            y68 y68VarB = m0f.b(sMSOTPEntryScreenViewModel.getSmsOtpEntryState(), qc5Var, 0);
            qc5Var.e0(-1333977283);
            boolean zI = qc5Var.i(sMSOTPEntryScreenViewModel);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (zI || objS == j48Var) {
                objS = new SMSOTPEntryScreenKt$SMSOTPEntryScreen$1$1(sMSOTPEntryScreenViewModel, null);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            xze.f((bb5) objS, qc5Var, iic.a);
            SMSOTPEntryScreenState sMSOTPEntryScreenState = (SMSOTPEntryScreenState) y68VarB.getValue();
            qc5Var.e0(-1333973402);
            boolean zI2 = qc5Var.i(sMSOTPEntryScreenViewModel);
            Object objS2 = qc5Var.S();
            if (zI2 || objS2 == j48Var) {
                objS2 = new SMSOTPEntryScreenKt$SMSOTPEntryScreen$2$1(sMSOTPEntryScreenViewModel);
                qc5Var.o0(objS2);
            }
            qc5Var.q(false);
            SMSOTPEntryScreenComposable(sMSOTPEntryScreenState, (Function1) ((xp6) objS2), qc5Var, 0);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(sMSOTPEntryScreenViewModel, i, 22);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SMSOTPEntryScreen$lambda$2(SMSOTPEntryScreenViewModel sMSOTPEntryScreenViewModel, int i, Composer composer, int i2) {
        SMSOTPEntryScreen(sMSOTPEntryScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    private static final void SMSOTPEntryScreenComposable(SMSOTPEntryScreenState sMSOTPEntryScreenState, Function1 function1, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-428521358);
        int i3 = 2;
        int i4 = 4;
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(sMSOTPEntryScreenState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            su suVarA = tu.a(ch0.i(" ", sMSOTPEntryScreenState.getPhoneNumberState().formatted()), new jhb(0L, 0L, w65.e, (s65) null, (t65) null, (w55) null, (String) null, 0L, (mq0) null, (w3c) null, (qg7) null, 0L, (g2c) null, (b3b) null, 65531));
            MFASMSState mfaSMSState = sMSOTPEntryScreenState.getMfaSMSState();
            int i5 = 0;
            boolean zIsEnrolling = mfaSMSState != null ? mfaSMSState.isEnrolling() : false;
            String strI = j5f.i(qc5Var, R.string.stytch_b2b_mfa_sms_enrollment_entry_title);
            qc5Var.e0(-1852669325);
            int i6 = i2 & 112;
            boolean z = i6 == 32;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (z || objS == j48Var) {
                objS = new au8(10, function1);
                qc5Var.o0(objS);
            }
            ma5 ma5Var = (ma5) objS;
            qc5Var.q(false);
            qc5Var.e0(-1852667086);
            boolean z2 = i6 == 32;
            Object objS2 = qc5Var.S();
            if (z2 || objS2 == j48Var) {
                objS2 = new r4a(i5, function1);
                qc5Var.o0(objS2);
            }
            Function1 function2 = (Function1) objS2;
            qc5Var.q(false);
            qc5Var.e0(-1852664863);
            boolean zH = (i6 == 32) | qc5Var.h(zIsEnrolling);
            Object objS3 = qc5Var.S();
            if (zH || objS3 == j48Var) {
                objS3 = new ye2(i3, function1, zIsEnrolling);
                qc5Var.o0(objS3);
            }
            qc5Var.q(false);
            ResendableOTPKt.ResendableOTP(strI, suVarA, zIsEnrolling, ma5Var, function2, (ma5) objS3, null, 0, qc5Var, 0, 192);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new sd9(sMSOTPEntryScreenState, function1, i, i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SMSOTPEntryScreenComposable$lambda$4$lambda$3(Function1 function1) {
        function1.invoke(SMSOTPEntryAction.GoToSMSEnrollment.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SMSOTPEntryScreenComposable$lambda$6$lambda$5(Function1 function1, String str) {
        str.getClass();
        function1.invoke(new SMSOTPEntryAction.Authenticate(str));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SMSOTPEntryScreenComposable$lambda$8$lambda$7(Function1 function1, boolean z) {
        function1.invoke(new SMSOTPEntryAction.Send(z));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SMSOTPEntryScreenComposable$lambda$9(SMSOTPEntryScreenState sMSOTPEntryScreenState, Function1 function1, int i, Composer composer, int i2) {
        SMSOTPEntryScreenComposable(sMSOTPEntryScreenState, function1, composer, bc3.h(i | 1));
        return iic.a;
    }
}
