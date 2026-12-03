package com.stytch.sdk.ui.b2c.screens;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.b2c.data.GenericErrorDetails;
import com.stytch.sdk.ui.b2c.data.PasswordResetType;
import com.stytch.sdk.ui.b2c.screens.PasswordResetSentScreenKt;
import com.stytch.sdk.ui.shared.components.BackButtonKt;
import com.stytch.sdk.ui.shared.components.BodyTextKt;
import com.stytch.sdk.ui.shared.components.DividerWithTextKt;
import com.stytch.sdk.ui.shared.components.LoadingDialogKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.components.StytchAlertDialogKt;
import com.stytch.sdk.ui.shared.components.StytchTextButtonKt;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import com.stytch.sdk.ui.shared.theme.StytchTypography;
import com.stytch.sdk.ui.shared.utils.StringResourceStylerKt;
import defpackage.bb5;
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
import defpackage.j48;
import defpackage.j5f;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m43;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.mz1;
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
import defpackage.x21;
import defpackage.xbf;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class PasswordResetSentScreenKt {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PasswordResetType.values().length];
            try {
                iArr[PasswordResetType.FORGOT_PASSWORD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PasswordResetType.NO_PASSWORD_SET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PasswordResetType.BREACHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PasswordResetType.DEDUPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PasswordResetSentScreenComposable(final ApplicationUIState applicationUIState, final ma5 ma5Var, final String str, final ma5 ma5Var2, final ma5 ma5Var3, final ma5 ma5Var4, final PasswordResetType passwordResetType, final boolean z, final boolean z2, final ma5 ma5Var5, final ma5 ma5Var6, Composer composer, final int i, final int i2) {
        int i3;
        String str2;
        int i4;
        int i5;
        su styledText;
        qc5 qc5Var;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(1925978043);
        if ((i & 6) == 0) {
            i3 = (qc5Var2.i(applicationUIState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= qc5Var2.i(ma5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            str2 = str;
            i3 |= qc5Var2.g(str2) ? 256 : 128;
        } else {
            str2 = str;
        }
        if ((i & 3072) == 0) {
            i3 |= qc5Var2.i(ma5Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= qc5Var2.i(ma5Var3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= qc5Var2.i(ma5Var4) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= qc5Var2.g(passwordResetType) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= qc5Var2.h(z) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= qc5Var2.h(z2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= qc5Var2.i(ma5Var5) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (qc5Var2.i(ma5Var6) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i3 & 306783379) == 306783378 && (i4 & 3) == 2 && qc5Var2.G()) {
            qc5Var2.Y();
            qc5Var = qc5Var2;
        } else {
            StytchTypography stytchTypography = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
            StytchTheme stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            Context context = (Context) qc5Var2.k(AndroidCompositionLocals_androidKt.b);
            int[] iArr = WhenMappings.$EnumSwitchMapping$0;
            int i6 = iArr[passwordResetType.ordinal()];
            if (i6 == 1) {
                i5 = R.string.stytch_b2c_forgot_password_title;
            } else {
                if (i6 != 2 && i6 != 3 && i6 != 4) {
                    x21.d();
                    return;
                }
                i5 = R.string.stytch_b2c_password_reset_sent_title;
            }
            int i7 = iArr[passwordResetType.ordinal()];
            if (i7 == 1) {
                styledText = StringResourceStylerKt.getStyledText(context, R.string.stytch_b2c_forgot_password_body, str2);
            } else if (i7 == 2) {
                styledText = StringResourceStylerKt.getStyledText(context, R.string.stytch_b2c_email_create_password_body, str2);
            } else if (i7 == 3) {
                styledText = StringResourceStylerKt.getStyledText(context, R.string.stytch_b2c_password_reset_breached_body, str2);
            } else {
                if (i7 != 4) {
                    x21.d();
                    return;
                }
                styledText = StringResourceStylerKt.getStyledText(context, R.string.stytch_b2c_password_reset_dedupe_body, str2);
            }
            r08 r08Var = r08.b;
            Modifier modifierL = xbf.l(r08Var, 0.0f, 0.0f, 0.0f, 32.0f, 7);
            su suVar = styledText;
            iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, qc5Var2, 0);
            int iB = cjf.b(qc5Var2);
            gx8 gx8VarM = qc5Var2.m();
            Modifier modifierF = gjf.f(qc5Var2, modifierL);
            m43.r.getClass();
            int i8 = i3;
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
            BackButtonKt.BackButton(ma5Var, qc5Var2, (i8 >> 3) & 14);
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var2, i5), 5, null, qc5Var2, 0, 9);
            BodyTextKt.m108BodyTextY15OHEs((Modifier) null, suVar, 0, (qv2) null, qc5Var2, 0, 13);
            String strI = j5f.i(qc5Var2, R.string.stytch_b2c_button_resend_link);
            i6c i6cVarA = i6c.a(stytchTypography.getCaption(), tcf.b(stytchTheme.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
            qc5Var2.e0(1231145428);
            boolean z3 = (i8 & 57344) == 16384;
            Object objS = qc5Var2.S();
            j48 j48Var = s43.a;
            if (z3 || objS == j48Var) {
                objS = new ts1(29, ma5Var3);
                qc5Var2.o0(objS);
            }
            qc5Var2.q(false);
            c5c.b(strI, n5e.d(r08Var, (ma5) objS), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA, qc5Var2, 0, 0, 65020);
            qc5 qc5Var3 = qc5Var2;
            GenericErrorDetails genericErrorMessage = applicationUIState.getGenericErrorMessage();
            qc5Var3.e0(1231147749);
            if (genericErrorMessage != null) {
                genericErrorMessage.display(qc5Var3, 0);
            }
            qc5Var3.q(false);
            qc5Var3.e0(1231149030);
            if (z || z2) {
                DividerWithTextKt.DividerWithText(xbf.l(r08Var, 0.0f, 12.0f, 0.0f, 24.0f, 5), j5f.i(qc5Var3, R.string.stytch_method_divider_text), qc5Var3, 6, 0);
                String strI2 = j5f.i(qc5Var3, z ? R.string.stytch_b2c_button_login_link : R.string.stytch_b2c_button_login_code);
                qc5Var3.e0(1231168969);
                boolean z4 = ((i8 & 1879048192) == 536870912) | ((i8 & 29360128) == 8388608) | ((i4 & 14) == 4);
                Object objS2 = qc5Var3.S();
                if (z4 || objS2 == j48Var) {
                    objS2 = new mz1(z, ma5Var5, ma5Var6, 2);
                    qc5Var3.o0(objS2);
                }
                qc5Var3.q(false);
                StytchTextButtonKt.StytchTextButton((Modifier) null, strI2, (Integer) null, (ma5) objS2, qc5Var3, 0, 5);
                qc5Var3 = qc5Var3;
            }
            qc5Var3.q(false);
            qc5Var3.q(true);
            qc5Var3.e0(369914235);
            if (applicationUIState.getShowLoadingDialog()) {
                LoadingDialogKt.LoadingDialog(qc5Var3, 0);
            }
            qc5Var3.q(false);
            if (applicationUIState.getShowResendDialog()) {
                int i9 = i8 << 3;
                qc5 qc5Var4 = qc5Var3;
                StytchAlertDialogKt.StytchAlertDialog(ma5Var2, j5f.i(qc5Var3, R.string.stytch_b2c_resend_link_title), StringResourceStylerKt.getStyledText(context, R.string.stytch_b2c_resend_link_body, str), j5f.i(qc5Var3, R.string.stytch_button_cancel), ma5Var2, j5f.i(qc5Var3, R.string.stytch_b2c_button_send_link), ma5Var4, qc5Var4, ((i8 >> 9) & 14) | (i9 & 57344) | (i9 & 3670016), 0);
                qc5Var = qc5Var4;
            } else {
                qc5Var = qc5Var3;
            }
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: zt8
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return PasswordResetSentScreenKt.PasswordResetSentScreenComposable$lambda$5(applicationUIState, ma5Var, str, ma5Var2, ma5Var3, ma5Var4, passwordResetType, z, z2, ma5Var5, ma5Var6, i, i2, (Composer) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordResetSentScreenComposable$lambda$4$lambda$1$lambda$0(ma5 ma5Var) {
        ma5Var.invoke();
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordResetSentScreenComposable$lambda$4$lambda$3$lambda$2(boolean z, ma5 ma5Var, ma5 ma5Var2) {
        if (z) {
            ma5Var.invoke();
        } else {
            ma5Var2.invoke();
        }
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordResetSentScreenComposable$lambda$5(ApplicationUIState applicationUIState, ma5 ma5Var, String str, ma5 ma5Var2, ma5 ma5Var3, ma5 ma5Var4, PasswordResetType passwordResetType, boolean z, boolean z2, ma5 ma5Var5, ma5 ma5Var6, int i, int i2, Composer composer, int i3) {
        PasswordResetSentScreenComposable(applicationUIState, ma5Var, str, ma5Var2, ma5Var3, ma5Var4, passwordResetType, z, z2, ma5Var5, ma5Var6, composer, bc3.h(i | 1), bc3.h(i2));
        return iic.a;
    }
}
