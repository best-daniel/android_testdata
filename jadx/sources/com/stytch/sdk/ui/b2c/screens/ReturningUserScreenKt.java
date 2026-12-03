package com.stytch.sdk.ui.b2c.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.b2c.data.GenericErrorDetails;
import com.stytch.sdk.ui.shared.components.BackButtonKt;
import com.stytch.sdk.ui.shared.components.DividerWithTextKt;
import com.stytch.sdk.ui.shared.components.EmailAndPasswordEntryKt;
import com.stytch.sdk.ui.shared.components.LoadingDialogKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.components.StytchTextButtonKt;
import com.stytch.sdk.ui.shared.data.EmailState;
import com.stytch.sdk.ui.shared.data.PasswordState;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.cjf;
import defpackage.f63;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.i1f;
import defpackage.iic;
import defpackage.iw2;
import defpackage.j5f;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m43;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.mz1;
import defpackage.nr;
import defpackage.qc5;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.s62;
import defpackage.sm9;
import defpackage.xbf;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ReturningUserScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void ReturningUserScreenComposable(ApplicationUIState applicationUIState, boolean z, boolean z2, ma5 ma5Var, Function1 function1, Function1 function2, ma5 ma5Var2, ma5 ma5Var3, ma5 ma5Var4, ma5 ma5Var5, Composer composer, int i) {
        ApplicationUIState applicationUIState2;
        int i2;
        Function1 function3;
        Function1 function4;
        qc5 qc5Var;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(70051512);
        if ((i & 6) == 0) {
            applicationUIState2 = applicationUIState;
            i2 = (qc5Var2.i(applicationUIState2) ? 4 : 2) | i;
        } else {
            applicationUIState2 = applicationUIState;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var2.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var2.h(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var2.i(ma5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            function3 = function1;
            i2 |= qc5Var2.i(function3) ? 16384 : 8192;
        } else {
            function3 = function1;
        }
        if ((196608 & i) == 0) {
            function4 = function2;
            i2 |= qc5Var2.i(function4) ? 131072 : 65536;
        } else {
            function4 = function2;
        }
        if ((1572864 & i) == 0) {
            i2 |= qc5Var2.i(ma5Var2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= qc5Var2.i(ma5Var3) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= qc5Var2.i(ma5Var4) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= qc5Var2.i(ma5Var5) ? 536870912 : 268435456;
        }
        if ((i2 & 306783379) == 306783378 && qc5Var2.G()) {
            qc5Var2.Y();
            qc5Var = qc5Var2;
        } else {
            EmailState emailState = applicationUIState2.getEmailState();
            PasswordState passwordState = applicationUIState2.getPasswordState();
            r08 r08Var = r08.b;
            Modifier modifierL = xbf.l(r08Var, 0.0f, 0.0f, 0.0f, 32.0f, 7);
            iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, qc5Var2, 0);
            int iB = cjf.b(qc5Var2);
            gx8 gx8VarM = qc5Var2.m();
            Modifier modifierF = gjf.f(qc5Var2, modifierL);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var2.i0();
            if (qc5Var2.S) {
                qc5Var2.l(f63Var);
            } else {
                qc5Var2.r0();
            }
            bjf.j(l43.f, qc5Var2, iw2VarA);
            bjf.j(l43.e, qc5Var2, gx8VarM);
            nr nrVar = l43.g;
            if (qc5Var2.S || !rg6.d(qc5Var2.S(), Integer.valueOf(iB))) {
                hh3.v(iB, qc5Var2, iB, nrVar);
            }
            bjf.j(l43.d, qc5Var2, modifierF);
            int i3 = i2 >> 9;
            BackButtonKt.BackButton(ma5Var, qc5Var2, i3 & 14);
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var2, R.string.stytch_b2c_returning_user_title), 5, null, qc5Var2, 0, 9);
            EmailAndPasswordEntryKt.EmailAndPasswordEntry(emailState, function3, null, passwordState, function4, null, ma5Var2, qc5Var2, (i3 & 112) | ((i2 >> 3) & 57344) | (3670016 & i2), 36);
            qc5Var = qc5Var2;
            i1f.a(qc5Var, m8b.f(r08Var, 24.0f));
            StytchTextButtonKt.StytchTextButton((Modifier) null, j5f.i(qc5Var, R.string.stytch_b2c_forgot_password_title), (Integer) null, ma5Var5, qc5Var, (i2 >> 18) & 7168, 5);
            qc5Var.e0(-1304314185);
            if (z || z2) {
                DividerWithTextKt.DividerWithText(xbf.l(r08Var, 0.0f, 12.0f, 0.0f, 24.0f, 5), j5f.i(qc5Var, R.string.stytch_method_divider_text), qc5Var, 6, 0);
                String strI = j5f.i(qc5Var, z ? R.string.stytch_b2c_button_login_link : R.string.stytch_b2c_button_login_code);
                qc5Var.e0(-1304294246);
                boolean z3 = ((29360128 & i2) == 8388608) | ((i2 & 112) == 32) | ((234881024 & i2) == 67108864);
                Object objS = qc5Var.S();
                if (z3 || objS == s43.a) {
                    objS = new mz1(z, ma5Var3, ma5Var4, 3);
                    qc5Var.o0(objS);
                }
                qc5Var.q(false);
                StytchTextButtonKt.StytchTextButton((Modifier) null, strI, (Integer) null, (ma5) objS, qc5Var, 0, 5);
            }
            qc5Var.q(false);
            qc5Var.q(true);
            GenericErrorDetails genericErrorMessage = applicationUIState.getGenericErrorMessage();
            qc5Var.e0(-546824905);
            if (genericErrorMessage != null) {
                genericErrorMessage.display(qc5Var, 0);
            }
            qc5Var.q(false);
            if (applicationUIState.getShowLoadingDialog()) {
                LoadingDialogKt.LoadingDialog(qc5Var, 0);
            }
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new s62(applicationUIState, z, z2, ma5Var, function1, function2, ma5Var2, ma5Var3, ma5Var4, ma5Var5, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic ReturningUserScreenComposable$lambda$2$lambda$1$lambda$0(boolean z, ma5 ma5Var, ma5 ma5Var2) {
        if (z) {
            ma5Var.invoke();
        } else {
            ma5Var2.invoke();
        }
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic ReturningUserScreenComposable$lambda$3(ApplicationUIState applicationUIState, boolean z, boolean z2, ma5 ma5Var, Function1 function1, Function1 function2, ma5 ma5Var2, ma5 ma5Var3, ma5 ma5Var4, ma5 ma5Var5, int i, Composer composer, int i2) {
        ReturningUserScreenComposable(applicationUIState, z, z2, ma5Var, function1, function2, ma5Var2, ma5Var3, ma5Var4, ma5Var5, composer, bc3.h(i | 1));
        return iic.a;
    }
}
