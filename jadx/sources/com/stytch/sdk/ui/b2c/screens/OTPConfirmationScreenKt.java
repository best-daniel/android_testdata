package com.stytch.sdk.ui.b2c.screens;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.b2c.data.GenericErrorDetails;
import com.stytch.sdk.ui.b2c.data.StytchProduct;
import com.stytch.sdk.ui.shared.components.BackButtonKt;
import com.stytch.sdk.ui.shared.components.BodyTextKt;
import com.stytch.sdk.ui.shared.components.DividerWithTextKt;
import com.stytch.sdk.ui.shared.components.LoadingDialogKt;
import com.stytch.sdk.ui.shared.components.OTPEntryKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.components.StytchAlertDialogKt;
import com.stytch.sdk.ui.shared.components.StytchTextButtonKt;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import com.stytch.sdk.ui.shared.theme.StytchTypography;
import com.stytch.sdk.ui.shared.utils.StringResourceStylerKt;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.c1c;
import defpackage.c5c;
import defpackage.cjf;
import defpackage.f63;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.i6c;
import defpackage.iic;
import defpackage.iw2;
import defpackage.j5f;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m43;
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
import defpackage.tcf;
import defpackage.ts1;
import defpackage.xbf;
import defpackage.zu1;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class OTPConfirmationScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void OTPConfirmationScreenComposable(ApplicationUIState applicationUIState, List<? extends StytchProduct> list, String str, boolean z, ma5 ma5Var, ma5 ma5Var2, ma5 ma5Var3, ma5 ma5Var4, Function1 function1, ma5 ma5Var5, Composer composer, int i) {
        int i2;
        String str2;
        ma5 ma5Var6;
        ma5 ma5Var7;
        qc5 qc5Var;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-1269246514);
        if ((i & 6) == 0) {
            i2 = (qc5Var2.i(applicationUIState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var2.i(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            str2 = str;
            i2 |= qc5Var2.g(str2) ? 256 : 128;
        } else {
            str2 = str;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var2.h(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var2.i(ma5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            ma5Var6 = ma5Var2;
            i2 |= qc5Var2.i(ma5Var6) ? 131072 : 65536;
        } else {
            ma5Var6 = ma5Var2;
        }
        if ((1572864 & i) == 0) {
            i2 |= qc5Var2.i(ma5Var3) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            ma5Var7 = ma5Var4;
            i2 |= qc5Var2.i(ma5Var7) ? 8388608 : 4194304;
        } else {
            ma5Var7 = ma5Var4;
        }
        if ((100663296 & i) == 0) {
            i2 |= qc5Var2.i(function1) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= qc5Var2.i(ma5Var5) ? 536870912 : 268435456;
        }
        if ((306783379 & i2) == 306783378 && qc5Var2.G()) {
            qc5Var2.Y();
            qc5Var = qc5Var2;
        } else {
            StytchTypography stytchTypography = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
            StytchTheme stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            Context context = (Context) qc5Var2.k(AndroidCompositionLocals_androidKt.b);
            r08 r08Var = r08.b;
            Modifier modifierL = xbf.l(r08Var, 0.0f, 0.0f, 0.0f, 32.0f, 7);
            iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, qc5Var2, 0);
            int iB = cjf.b(qc5Var2);
            gx8 gx8VarM = qc5Var2.m();
            Modifier modifierF = gjf.f(qc5Var2, modifierL);
            m43.r.getClass();
            int i3 = i2;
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
            BackButtonKt.BackButton(ma5Var, qc5Var2, (i3 >> 12) & 14);
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var2, R.string.stytch_b2c_otp_confirmation_title), 5, null, qc5Var2, 0, 9);
            BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, str2), 0, (qv2) null, qc5Var2, 0, 13);
            GenericErrorDetails genericErrorMessage = applicationUIState.getGenericErrorMessage();
            qc5Var2.e0(1408366457);
            String text = genericErrorMessage == null ? null : genericErrorMessage.getText(qc5Var2, 0);
            qc5Var2.q(false);
            OTPEntryKt.OTPEntry(text, function1, qc5Var2, (i3 >> 21) & 112, 0);
            String strH = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{applicationUIState.getExpirationTimeFormatted()}, qc5Var2);
            i6c i6cVarA = i6c.a(stytchTypography.getCaption(), tcf.b(stytchTheme.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
            qc5Var2.e0(1408379848);
            boolean z2 = (i3 & 3670016) == 1048576;
            Object objS = qc5Var2.S();
            if (z2 || objS == s43.a) {
                objS = new ts1(26, ma5Var3);
                qc5Var2.o0(objS);
            }
            qc5Var2.q(false);
            c5c.b(strH, n5e.d(r08Var, (ma5) objS), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA, qc5Var2, 0, 0, 65020);
            qc5 qc5Var3 = qc5Var2;
            qc5Var3.e0(1408381694);
            if (z && list.contains(StytchProduct.PASSWORDS)) {
                DividerWithTextKt.DividerWithText(xbf.l(r08Var, 0.0f, 24.0f, 0.0f, 24.0f, 5), j5f.i(qc5Var3, R.string.stytch_method_divider_text), qc5Var3, 6, 0);
                StytchTextButtonKt.StytchTextButton((Modifier) null, j5f.i(qc5Var3, R.string.stytch_b2c_button_create_password), (Integer) null, ma5Var5, qc5Var3, (i3 >> 18) & 7168, 5);
                qc5Var3 = qc5Var3;
            }
            qc5Var3.q(false);
            qc5Var3.q(true);
            qc5Var3.e0(357583887);
            if (applicationUIState.getShowLoadingDialog()) {
                LoadingDialogKt.LoadingDialog(qc5Var3, 0);
            }
            qc5Var3.q(false);
            if (applicationUIState.getShowResendDialog()) {
                int i4 = i3 >> 3;
                qc5 qc5Var4 = qc5Var3;
                StytchAlertDialogKt.StytchAlertDialog(ma5Var6, j5f.i(qc5Var3, R.string.stytch_resend_code_title), StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, str2), j5f.i(qc5Var3, R.string.stytch_button_cancel), ma5Var2, j5f.i(qc5Var3, R.string.stytch_button_send_code), ma5Var7, qc5Var4, ((i3 >> 15) & 14) | (57344 & i4) | (i4 & 3670016), 0);
                qc5Var = qc5Var4;
            } else {
                qc5Var = qc5Var3;
            }
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new zu1(applicationUIState, list, str2, z, ma5Var, ma5Var2, ma5Var3, ma5Var4, function1, ma5Var5, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic OTPConfirmationScreenComposable$lambda$2$lambda$1$lambda$0(ma5 ma5Var) {
        ma5Var.invoke();
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic OTPConfirmationScreenComposable$lambda$3(ApplicationUIState applicationUIState, List list, String str, boolean z, ma5 ma5Var, ma5 ma5Var2, ma5 ma5Var3, ma5 ma5Var4, Function1 function1, ma5 ma5Var5, int i, Composer composer, int i2) {
        OTPConfirmationScreenComposable(applicationUIState, list, str, z, ma5Var, ma5Var2, ma5Var3, ma5Var4, function1, ma5Var5, composer, bc3.h(i | 1));
        return iic.a;
    }
}
