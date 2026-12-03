package com.stytch.sdk.ui.b2c.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.b2c.data.GenericErrorDetails;
import com.stytch.sdk.ui.shared.components.BackButtonKt;
import com.stytch.sdk.ui.shared.components.EmailAndPasswordEntryKt;
import com.stytch.sdk.ui.shared.components.LoadingDialogKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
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
import defpackage.j5f;
import defpackage.kjd;
import defpackage.l43;
import defpackage.lv0;
import defpackage.m43;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.nr;
import defpackage.qc5;
import defpackage.r08;
import defpackage.rg6;
import defpackage.sm9;
import defpackage.xbf;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SetPasswordScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void SetPasswordScreenComposable(ApplicationUIState applicationUIState, ma5 ma5Var, Function1 function1, Function1 function2, ma5 ma5Var2, Composer composer, int i) {
        int i2;
        Function1 function3;
        Function1 function4;
        ma5 ma5Var3;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1102832468);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(applicationUIState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(ma5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function3 = function1;
            i2 |= qc5Var.i(function3) ? 256 : 128;
        } else {
            function3 = function1;
        }
        if ((i & 3072) == 0) {
            function4 = function2;
            i2 |= qc5Var.i(function4) ? 2048 : 1024;
        } else {
            function4 = function2;
        }
        if ((i & 24576) == 0) {
            ma5Var3 = ma5Var2;
            i2 |= qc5Var.i(ma5Var3) ? 16384 : 8192;
        } else {
            ma5Var3 = ma5Var2;
        }
        if ((i2 & 9363) == 9362 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            Modifier modifierL = xbf.l(r08.b, 0.0f, 0.0f, 0.0f, 32.0f, 7);
            iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
            int iB = cjf.b(qc5Var);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierL);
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
            int i3 = i2 >> 3;
            BackButtonKt.BackButton(ma5Var, qc5Var, i3 & 14);
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2c_set_new_password_title), 5, null, qc5Var, 0, 9);
            EmailAndPasswordEntryKt.EmailAndPasswordEntry(applicationUIState.getEmailState(), function3, null, applicationUIState.getPasswordState(), function4, null, ma5Var3, qc5Var, (i3 & 112) | (57344 & (i2 << 3)) | ((i2 << 6) & 3670016), 36);
            qc5Var = qc5Var;
            qc5Var.q(true);
            GenericErrorDetails genericErrorMessage = applicationUIState.getGenericErrorMessage();
            qc5Var.e0(1606029655);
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
            sm9VarU.d = new lv0(applicationUIState, ma5Var, function1, function2, ma5Var2, i, 7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SetPasswordScreenComposable$lambda$1(ApplicationUIState applicationUIState, ma5 ma5Var, Function1 function1, Function1 function2, ma5 ma5Var2, int i, Composer composer, int i2) {
        SetPasswordScreenComposable(applicationUIState, ma5Var, function1, function2, ma5Var2, composer, bc3.h(i | 1));
        return iic.a;
    }
}
