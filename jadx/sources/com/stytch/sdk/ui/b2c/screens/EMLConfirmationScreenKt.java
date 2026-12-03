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
import defpackage.mh4;
import defpackage.mm5;
import defpackage.n5e;
import defpackage.nr;
import defpackage.qc5;
import defpackage.qv2;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sm9;
import defpackage.su;
import defpackage.tcf;
import defpackage.ts1;
import defpackage.xbf;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class EMLConfirmationScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void EMLConfirmationScreenComposable(String str, ApplicationUIState applicationUIState, ma5 ma5Var, ma5 ma5Var2, ma5 ma5Var3, ma5 ma5Var4, boolean z, ma5 ma5Var5, List<? extends StytchProduct> list, Composer composer, int i) {
        int i2;
        ApplicationUIState applicationUIState2;
        ma5 ma5Var6;
        ma5 ma5Var7;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1464466679);
        if ((i & 6) == 0) {
            i2 = (qc5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            applicationUIState2 = applicationUIState;
            i2 |= qc5Var.i(applicationUIState2) ? 32 : 16;
        } else {
            applicationUIState2 = applicationUIState;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.i(ma5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            ma5Var6 = ma5Var2;
            i2 |= qc5Var.i(ma5Var6) ? 2048 : 1024;
        } else {
            ma5Var6 = ma5Var2;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var.i(ma5Var3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            ma5Var7 = ma5Var4;
            i2 |= qc5Var.i(ma5Var7) ? 131072 : 65536;
        } else {
            ma5Var7 = ma5Var4;
        }
        if ((1572864 & i) == 0) {
            i2 |= qc5Var.h(z) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= qc5Var.i(ma5Var5) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= qc5Var.i(list) ? 67108864 : 33554432;
        }
        if ((38347923 & i2) == 38347922 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            StytchTypography stytchTypography = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
            StytchTheme stytchTheme = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            Context context = (Context) qc5Var.k(AndroidCompositionLocals_androidKt.b);
            r08 r08Var = r08.b;
            Modifier modifierL = xbf.l(r08Var, 0.0f, 0.0f, 0.0f, 32.0f, 7);
            iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
            int iB = cjf.b(qc5Var);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierL);
            m43.r.getClass();
            int i3 = i2;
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
            BackButtonKt.BackButton(ma5Var, qc5Var, (i3 >> 6) & 14);
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2c_email_confirmation_title), 5, null, qc5Var, 0, 9);
            BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_b2c_email_create_password_body, str), 0, (qv2) null, qc5Var, 0, 13);
            su styledText = StringResourceStylerKt.getStyledText(context, R.string.stytch_b2c_button_resend_link, new Object[0]);
            i6c i6cVarA = i6c.a(stytchTypography.getCaption(), tcf.b(stytchTheme.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
            qc5Var.e0(1613597537);
            boolean z2 = (i3 & 57344) == 16384;
            Object objS = qc5Var.S();
            if (z2 || objS == s43.a) {
                objS = new ts1(19, ma5Var3);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            c5c.c(styledText, n5e.d(r08Var, (ma5) objS), 0L, 0L, 0L, new c1c(5), 0L, 0, false, 0, 0, null, null, i6cVarA, qc5Var, 0, 130556);
            qc5Var = qc5Var;
            qc5Var.e0(1613599383);
            if (z && list.contains(StytchProduct.PASSWORDS)) {
                DividerWithTextKt.DividerWithText(xbf.l(r08Var, 0.0f, 24.0f, 0.0f, 24.0f, 5), j5f.i(qc5Var, R.string.stytch_method_divider_text), qc5Var, 6, 0);
                StytchTextButtonKt.StytchTextButton((Modifier) null, j5f.i(qc5Var, R.string.stytch_b2c_button_create_password), (Integer) null, ma5Var5, qc5Var, (i3 >> 12) & 7168, 5);
            }
            qc5Var.q(false);
            GenericErrorDetails genericErrorMessage = applicationUIState2.getGenericErrorMessage();
            qc5Var.e0(1613614930);
            if (genericErrorMessage != null) {
                genericErrorMessage.display(qc5Var, 0);
            }
            qc5Var.q(false);
            qc5Var.q(true);
            if (applicationUIState2.getShowResendDialog()) {
                int i4 = i3 << 3;
                StytchAlertDialogKt.StytchAlertDialog(ma5Var6, j5f.i(qc5Var, R.string.stytch_b2c_resend_link_title), StringResourceStylerKt.getStyledText(context, R.string.stytch_b2c_resend_link_body, str), j5f.i(qc5Var, R.string.stytch_button_cancel), ma5Var2, j5f.i(qc5Var, R.string.stytch_b2c_button_send_link), ma5Var7, qc5Var, ((i3 >> 9) & 14) | (i4 & 57344) | (i4 & 3670016), 0);
                qc5Var = qc5Var;
            }
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new mh4(str, applicationUIState2, ma5Var, ma5Var2, ma5Var3, ma5Var4, z, ma5Var5, list, i, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic EMLConfirmationScreenComposable$lambda$2$lambda$1$lambda$0(ma5 ma5Var) {
        ma5Var.invoke();
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic EMLConfirmationScreenComposable$lambda$3(String str, ApplicationUIState applicationUIState, ma5 ma5Var, ma5 ma5Var2, ma5 ma5Var3, ma5 ma5Var4, boolean z, ma5 ma5Var5, List list, int i, Composer composer, int i2) {
        EMLConfirmationScreenComposable(str, applicationUIState, ma5Var, ma5Var2, ma5Var3, ma5Var4, z, ma5Var5, list, composer, bc3.h(i | 1));
        return iic.a;
    }
}
