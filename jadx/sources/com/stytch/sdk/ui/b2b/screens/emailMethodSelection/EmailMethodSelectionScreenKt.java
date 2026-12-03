package com.stytch.sdk.ui.b2b.screens.emailMethodSelection;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.b2b.network.models.AllowedAuthMethods;
import com.stytch.sdk.ui.b2b.components.MenuItemWithRightArrowKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.cjf;
import defpackage.ds0;
import defpackage.f63;
import defpackage.g18;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.iic;
import defpackage.iof;
import defpackage.iw2;
import defpackage.j5f;
import defpackage.kjd;
import defpackage.kv2;
import defpackage.l43;
import defpackage.m43;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.nr;
import defpackage.qc5;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sm9;
import defpackage.tcf;
import defpackage.x30;
import defpackage.xk4;
import defpackage.xp6;
import defpackage.y53;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class EmailMethodSelectionScreenKt {
    private static final List<AllowedAuthMethods> EMAIL_METHODS = kv2.n(AllowedAuthMethods.EMAIL_OTP, AllowedAuthMethods.MAGIC_LINK);

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AllowedAuthMethods.values().length];
            try {
                iArr[AllowedAuthMethods.EMAIL_OTP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AllowedAuthMethods.MAGIC_LINK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void EmailMethodSelectionScreen(EmailMethodSelectionScreenViewModel emailMethodSelectionScreenViewModel, Composer composer, int i) {
        int i2;
        emailMethodSelectionScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1736511125);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(emailMethodSelectionScreenViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            qc5Var.e0(1136696552);
            boolean zI = qc5Var.i(emailMethodSelectionScreenViewModel);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new EmailMethodSelectionScreenKt$EmailMethodSelectionScreen$1$1(emailMethodSelectionScreenViewModel);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            EmailMethodSelectionScreenComposable((Function1) ((xp6) objS), qc5Var, 0);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(emailMethodSelectionScreenViewModel, i, 7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic EmailMethodSelectionScreen$lambda$1(EmailMethodSelectionScreenViewModel emailMethodSelectionScreenViewModel, int i, Composer composer, int i2) {
        EmailMethodSelectionScreen(emailMethodSelectionScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    private static final void EmailMethodSelectionScreenComposable(Function1 function1, Composer composer, int i) {
        int i2;
        int i3;
        String strI;
        boolean z;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1177355448);
        if ((i & 6) == 0) {
            i2 = i | (qc5Var.i(function1) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
            i3 = 0;
        } else {
            StytchTheme stytchTheme = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            ds0 ds0Var = mm5.A1;
            x30 x30Var = kjd.c;
            iw2 iw2VarA = hw2.a(x30Var, ds0Var, qc5Var, 0);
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
            nr nrVar = l43.f;
            bjf.j(nrVar, qc5Var, iw2VarA);
            nr nrVar2 = l43.e;
            bjf.j(nrVar2, qc5Var, gx8VarM);
            nr nrVar3 = l43.g;
            if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB))) {
                hh3.v(iB, qc5Var, iB, nrVar3);
            }
            nr nrVar4 = l43.d;
            bjf.j(nrVar4, qc5Var, modifierF);
            int i4 = i2;
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2b_email_method_selection_title), 1, null, qc5Var, 0, 9);
            iw2 iw2VarA2 = hw2.a(x30Var, ds0Var, qc5Var, 0);
            int iB2 = cjf.b(qc5Var);
            gx8 gx8VarM2 = qc5Var.m();
            Modifier modifierF2 = gjf.f(qc5Var, r08Var);
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(nrVar, qc5Var, iw2VarA2);
            bjf.j(nrVar2, qc5Var, gx8VarM2);
            if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB2))) {
                hh3.v(iB2, qc5Var, iB2, nrVar3);
            }
            bjf.j(nrVar4, qc5Var, modifierF2);
            qc5Var.e0(1754330651);
            Iterator<T> it = EMAIL_METHODS.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AllowedAuthMethods allowedAuthMethods = (AllowedAuthMethods) it.next();
                int i5 = WhenMappings.$EnumSwitchMapping$0[allowedAuthMethods.ordinal()];
                if (i5 == 1) {
                    qc5Var.e0(-1968305958);
                    strI = j5f.i(qc5Var, R.string.stytch_b2b_email_method_selection_code);
                    qc5Var.q(false);
                } else if (i5 != 2) {
                    qc5Var.e0(-887737054);
                    qc5Var.q(false);
                    strI = null;
                } else {
                    qc5Var.e0(-1968302214);
                    strI = j5f.i(qc5Var, R.string.stytch_b2b_email_method_selection_link);
                    qc5Var.q(false);
                }
                qc5Var.e0(1754341084);
                if (strI != null) {
                    qc5Var.e0(-1828965970);
                    boolean zG = ((i4 & 14) == 4) | qc5Var.g(allowedAuthMethods);
                    Object objS = qc5Var.S();
                    if (zG || objS == s43.a) {
                        objS = new y53(12, function1, allowedAuthMethods);
                        qc5Var.o0(objS);
                    }
                    z = false;
                    qc5Var.q(false);
                    MenuItemWithRightArrowKt.MenuItemWithRightArrow(strI, (ma5) objS, qc5Var, 0);
                    iof.a(null, 1.0f, tcf.b(stytchTheme.getInputBorderColor()), qc5Var, 48, 1);
                } else {
                    z = false;
                }
                qc5Var.q(z);
            }
            i3 = 0;
            hh3.x(qc5Var, false, true, true);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new xk4(function1, i, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic EmailMethodSelectionScreenComposable$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(Function1 function1, AllowedAuthMethods allowedAuthMethods) {
        function1.invoke(allowedAuthMethods);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic EmailMethodSelectionScreenComposable$lambda$8(Function1 function1, int i, Composer composer, int i2) {
        EmailMethodSelectionScreenComposable(function1, composer, bc3.h(i | 1));
        return iic.a;
    }
}
