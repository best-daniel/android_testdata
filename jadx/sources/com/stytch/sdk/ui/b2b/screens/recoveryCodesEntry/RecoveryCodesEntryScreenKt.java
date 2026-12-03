package com.stytch.sdk.ui.b2b.screens.recoveryCodesEntry;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.shared.components.BodyTextKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.components.StytchButtonKt;
import com.stytch.sdk.ui.shared.components.StytchInputKt;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.cjf;
import defpackage.f63;
import defpackage.g18;
import defpackage.gjf;
import defpackage.gq;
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
import defpackage.qc5;
import defpackage.qv2;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sm9;
import defpackage.w60;
import defpackage.xk4;
import defpackage.xp6;
import defpackage.y68;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class RecoveryCodesEntryScreenKt {
    public static final void RecoveryCodesEntryScreen(RecoveryCodesEntryScreenViewModel recoveryCodesEntryScreenViewModel, Composer composer, int i) {
        int i2;
        recoveryCodesEntryScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1953263729);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(recoveryCodesEntryScreenViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            qc5Var.e0(1961385218);
            boolean zI = qc5Var.i(recoveryCodesEntryScreenViewModel);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new RecoveryCodesEntryScreenKt$RecoveryCodesEntryScreen$1$1(recoveryCodesEntryScreenViewModel);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            RecoveryCodesEntryScreenComposable((Function1) ((xp6) objS), qc5Var, 0);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(recoveryCodesEntryScreenViewModel, i, 19);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic RecoveryCodesEntryScreen$lambda$1(RecoveryCodesEntryScreenViewModel recoveryCodesEntryScreenViewModel, int i, Composer composer, int i2) {
        RecoveryCodesEntryScreen(recoveryCodesEntryScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    private static final void RecoveryCodesEntryScreenComposable(Function1 function1, Composer composer, int i) {
        int i2;
        int i3;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-849845150);
        if ((i & 6) == 0) {
            i2 = i | (qc5Var.i(function1) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
            i3 = 1;
        } else {
            qc5Var.e0(-1940329251);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = j.f("");
                qc5Var.o0(objS);
            }
            y68 y68Var = (y68) objS;
            qc5Var.q(false);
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
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2b_recovery_code_entry_title), 1, null, qc5Var, 0, 9);
            BodyTextKt.m107BodyTextY15OHEs((Modifier) null, j5f.i(qc5Var, R.string.stytch_b2b_recovery_code_entry_body), 0, (qv2) null, qc5Var, 0, 13);
            Modifier modifierD = m8b.d(r08Var, 1.0f);
            String strRecoveryCodesEntryScreenComposable$lambda$3 = RecoveryCodesEntryScreenComposable$lambda$3(y68Var);
            qc5Var.e0(2134928498);
            Object objS2 = qc5Var.S();
            if (objS2 == j48Var) {
                objS2 = new gq(y68Var, 27);
                qc5Var.o0(objS2);
            }
            qc5Var.q(false);
            StytchInputKt.m115StytchInputsg9s6nI(modifierD, false, strRecoveryCodesEntryScreenComposable$lambda$3, (Function1) objS2, false, null, null, null, null, null, null, 0, null, qc5Var, 3078, 0, 8178);
            qc5Var = qc5Var;
            i1f.a(qc5Var, m8b.f(r08Var, 16.0f));
            String strI = j5f.i(qc5Var, R.string.stytch_b2b_button_done);
            boolean z = RecoveryCodesEntryScreenComposable$lambda$3(y68Var).length() > 0;
            qc5Var.e0(2134935641);
            boolean z2 = (i2 & 14) == 4;
            Object objS3 = qc5Var.S();
            if (z2 || objS3 == j48Var) {
                objS3 = new w60(function1, y68Var);
                qc5Var.o0(objS3);
            }
            qc5Var.q(false);
            StytchButtonKt.StytchButton(null, strI, z, (ma5) objS3, qc5Var, 0, 1);
            i3 = 1;
            qc5Var.q(true);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new xk4(function1, i, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic RecoveryCodesEntryScreenComposable$lambda$10(Function1 function1, int i, Composer composer, int i2) {
        RecoveryCodesEntryScreenComposable(function1, composer, bc3.h(i | 1));
        return iic.a;
    }

    private static final String RecoveryCodesEntryScreenComposable$lambda$3(y68 y68Var) {
        return (String) y68Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic RecoveryCodesEntryScreenComposable$lambda$9$lambda$6$lambda$5(y68 y68Var, String str) {
        str.getClass();
        y68Var.setValue(str);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic RecoveryCodesEntryScreenComposable$lambda$9$lambda$8$lambda$7(Function1 function1, y68 y68Var) {
        function1.invoke(new RecoveryCodesEntryAction.Recover(RecoveryCodesEntryScreenComposable$lambda$3(y68Var)));
        return iic.a;
    }
}
