package com.stytch.sdk.ui.b2c.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.b2c.screens.NewUserScreenKt;
import com.stytch.sdk.ui.shared.components.BackButtonKt;
import com.stytch.sdk.ui.shared.components.BodyTextKt;
import com.stytch.sdk.ui.shared.components.DividerWithTextKt;
import com.stytch.sdk.ui.shared.components.EmailAndPasswordEntryKt;
import com.stytch.sdk.ui.shared.components.LoadingDialogKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.components.StytchButtonKt;
import defpackage.bb5;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.cjf;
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
import defpackage.qv2;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sm9;
import defpackage.su;
import defpackage.xbf;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class NewUserScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    public static final void NewUserScreenComposable(final ApplicationUIState applicationUIState, final ma5 ma5Var, final Function1 function1, final Function1 function2, final ma5 ma5Var2, final boolean z, final boolean z2, final boolean z3, final ma5 ma5Var3, final ma5 ma5Var4, Composer composer, final int i) {
        int i2;
        Function1 function3;
        Function1 function4;
        ?? r0;
        String strI;
        qc5 qc5Var;
        qc5 qc5Var2;
        qc5 qc5Var3;
        boolean z4;
        qc5 qc5Var4;
        qc5 qc5Var5 = (qc5) composer;
        qc5Var5.g0(-1404426520);
        if ((i & 6) == 0) {
            i2 = (qc5Var5.i(applicationUIState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var5.i(ma5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function3 = function1;
            i2 |= qc5Var5.i(function3) ? 256 : 128;
        } else {
            function3 = function1;
        }
        if ((i & 3072) == 0) {
            function4 = function2;
            i2 |= qc5Var5.i(function4) ? 2048 : 1024;
        } else {
            function4 = function2;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var5.i(ma5Var2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= qc5Var5.h(z) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= qc5Var5.h(z2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= qc5Var5.h(z3) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= qc5Var5.i(ma5Var3) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= qc5Var5.i(ma5Var4) ? 536870912 : 268435456;
        }
        if ((306783379 & i2) == 306783378 && qc5Var5.G()) {
            qc5Var5.Y();
            qc5Var4 = qc5Var5;
        } else {
            r08 r08Var = r08.b;
            Modifier modifierL = xbf.l(r08Var, 0.0f, 0.0f, 0.0f, 32.0f, 7);
            iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, qc5Var5, 0);
            int iB = cjf.b(qc5Var5);
            gx8 gx8VarM = qc5Var5.m();
            Modifier modifierF = gjf.f(qc5Var5, modifierL);
            m43.r.getClass();
            ma5 ma5Var5 = l43.b;
            qc5Var5.i0();
            int i3 = i2;
            if (qc5Var5.S) {
                qc5Var5.l(ma5Var5);
            } else {
                qc5Var5.r0();
            }
            bjf.j(l43.f, qc5Var5, iw2VarA);
            bjf.j(l43.e, qc5Var5, gx8VarM);
            nr nrVar = l43.g;
            if (qc5Var5.S || !rg6.d(qc5Var5.S(), Integer.valueOf(iB))) {
                hh3.v(iB, qc5Var5, iB, nrVar);
            }
            bjf.j(l43.d, qc5Var5, modifierF);
            int i4 = i3 >> 3;
            BackButtonKt.BackButton(ma5Var, qc5Var5, i4 & 14);
            if (z || z2) {
                r0 = 0;
                qc5Var5.e0(1305346927);
                PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var5, R.string.stytch_b2c_new_user_choose_title), 5, null, qc5Var5, 0, 9);
                if (z) {
                    qc5Var5.e0(1305601437);
                    strI = j5f.i(qc5Var5, R.string.stytch_b2c_button_login_link);
                    qc5Var5.q(false);
                } else {
                    qc5Var5.e0(1305712541);
                    strI = j5f.i(qc5Var5, R.string.stytch_b2c_button_login_code);
                    qc5Var5.q(false);
                }
                qc5Var5.e0(1843239308);
                boolean z5 = ((i3 & 234881024) == 67108864) | ((i3 & 458752) == 131072) | ((i3 & 1879048192) == 536870912);
                Object objS = qc5Var5.S();
                if (z5 || objS == s43.a) {
                    objS = new mz1(z, ma5Var3, ma5Var4, 1);
                    qc5Var5.o0(objS);
                }
                qc5Var5.q(false);
                StytchButtonKt.StytchButton(null, strI, true, (ma5) objS, qc5Var5, 384, 1);
                qc5 qc5Var6 = qc5Var5;
                if (z3) {
                    i1f.a(qc5Var6, m8b.f(r08Var, 24.0f));
                    DividerWithTextKt.DividerWithText(null, j5f.i(qc5Var6, R.string.stytch_method_divider_text), qc5Var6, 0, 1);
                    i1f.a(qc5Var6, m8b.f(r08Var, 24.0f));
                    BodyTextKt.m108BodyTextY15OHEs((Modifier) null, new su(6, j5f.i(qc5Var6, R.string.stytch_b2c_new_user_create_password_body), (ArrayList) null), 0, (qv2) null, qc5Var6, 0, 13);
                    qc5Var = qc5Var6;
                } else {
                    qc5Var = qc5Var6;
                }
                qc5Var.q(false);
                qc5Var2 = qc5Var;
            } else {
                qc5Var5.e0(1306305974);
                if (z3) {
                    String strI2 = j5f.i(qc5Var5, R.string.stytch_b2c_create_account_title);
                    z4 = false;
                    PageTitleKt.m114PageTitleY15OHEs(null, strI2, 5, null, qc5Var5, 0, 9);
                    qc5Var3 = qc5Var5;
                } else {
                    qc5Var3 = qc5Var5;
                    z4 = false;
                }
                qc5Var3.q(z4);
                i4 = i4;
                r0 = z4;
                qc5Var2 = qc5Var3;
            }
            qc5Var2.e0(1843262335);
            qc5 qc5Var7 = qc5Var2;
            if (z3) {
                qc5 qc5Var8 = qc5Var2;
                EmailAndPasswordEntryKt.EmailAndPasswordEntry(applicationUIState.getEmailState(), function3, null, applicationUIState.getPasswordState(), function4, null, ma5Var2, qc5Var8, (i4 & 112) | (57344 & (i3 << 3)) | ((i3 << 6) & 3670016), 36);
                qc5Var7 = qc5Var8;
            }
            qc5Var7.q(r0);
            qc5Var7.q(true);
            qc5Var4 = qc5Var7;
            if (applicationUIState.getShowLoadingDialog()) {
                LoadingDialogKt.LoadingDialog(qc5Var7, r0);
                qc5Var4 = qc5Var7;
            }
        }
        sm9 sm9VarU = qc5Var4.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: ge8
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return NewUserScreenKt.NewUserScreenComposable$lambda$3(applicationUIState, ma5Var, function1, function2, ma5Var2, z, z2, z3, ma5Var3, ma5Var4, i, (Composer) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic NewUserScreenComposable$lambda$2$lambda$1$lambda$0(boolean z, ma5 ma5Var, ma5 ma5Var2) {
        if (z) {
            ma5Var.invoke();
        } else {
            ma5Var2.invoke();
        }
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic NewUserScreenComposable$lambda$3(ApplicationUIState applicationUIState, ma5 ma5Var, Function1 function1, Function1 function2, ma5 ma5Var2, boolean z, boolean z2, boolean z3, ma5 ma5Var3, ma5 ma5Var4, int i, Composer composer, int i2) {
        NewUserScreenComposable(applicationUIState, ma5Var, function1, function2, ma5Var2, z, z2, z3, ma5Var3, ma5Var4, composer, bc3.h(i | 1));
        return iic.a;
    }
}
