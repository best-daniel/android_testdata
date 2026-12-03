package com.stytch.sdk.ui.b2b.screens.error;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.b2b.network.models.InternalOrganizationData;
import com.stytch.sdk.ui.b2b.data.B2BErrorType;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.ResetEverything;
import com.stytch.sdk.ui.b2b.screens.error.ErrorScreenKt;
import com.stytch.sdk.ui.b2b.screens.error.ErrorScreenViewModel;
import com.stytch.sdk.ui.shared.components.BackButtonKt;
import com.stytch.sdk.ui.shared.components.BodyTextKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import defpackage.bb5;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.cjf;
import defpackage.e50;
import defpackage.f63;
import defpackage.fte;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.i1f;
import defpackage.iic;
import defpackage.iw2;
import defpackage.j48;
import defpackage.j5f;
import defpackage.kjd;
import defpackage.kv2;
import defpackage.l43;
import defpackage.m43;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.nr;
import defpackage.pof;
import defpackage.qc5;
import defpackage.qv2;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sm9;
import defpackage.uz4;
import defpackage.xg;
import defpackage.xp6;
import defpackage.xse;
import defpackage.xu1;
import defpackage.y68;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ErrorScreenKt {
    public static final void ErrorScreen(final ErrorScreenViewModel errorScreenViewModel, Composer composer, final int i) {
        int i2;
        errorScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1819477423);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(errorScreenViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            y68 y68VarB = e50.b(errorScreenViewModel.getState$sdk_release(), qc5Var);
            B2BErrorType b2BErrorType = ((B2BUIState) y68VarB.getValue()).getB2BErrorType();
            final int i3 = 0;
            if (b2BErrorType == null) {
                sm9 sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new bb5() { // from class: wq4
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            int i4 = i3;
                            int i5 = i;
                            ErrorScreenViewModel errorScreenViewModel2 = errorScreenViewModel;
                            Composer composer2 = (Composer) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            switch (i4) {
                                case 0:
                                    return ErrorScreenKt.ErrorScreen$lambda$0(errorScreenViewModel2, i5, composer2, iIntValue);
                                default:
                                    return ErrorScreenKt.ErrorScreen$lambda$2(errorScreenViewModel2, i5, composer2, iIntValue);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            InternalOrganizationData activeOrganization = ((B2BUIState) y68VarB.getValue()).getActiveOrganization();
            String organizationName = activeOrganization != null ? activeOrganization.getOrganizationName() : null;
            qc5Var.e0(1352374833);
            if (organizationName == null) {
                organizationName = j5f.i(qc5Var, R.string.stytch_b2b_organization_default);
            }
            qc5Var.q(false);
            qc5Var.e0(1352380696);
            boolean zI = qc5Var.i(errorScreenViewModel);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new ErrorScreenKt$ErrorScreen$1$1(errorScreenViewModel);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            ErrorScreenComposable(b2BErrorType, organizationName, (Function1) ((xp6) objS), qc5Var, 0);
        }
        sm9 sm9VarU2 = qc5Var.u();
        if (sm9VarU2 != null) {
            final int i4 = 1;
            sm9VarU2.d = new bb5() { // from class: wq4
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    int i5 = i4;
                    int i6 = i;
                    ErrorScreenViewModel errorScreenViewModel2 = errorScreenViewModel;
                    Composer composer2 = (Composer) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    switch (i5) {
                        case 0:
                            return ErrorScreenKt.ErrorScreen$lambda$0(errorScreenViewModel2, i6, composer2, iIntValue);
                        default:
                            return ErrorScreenKt.ErrorScreen$lambda$2(errorScreenViewModel2, i6, composer2, iIntValue);
                    }
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic ErrorScreen$lambda$0(ErrorScreenViewModel errorScreenViewModel, int i, Composer composer, int i2) {
        ErrorScreen(errorScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic ErrorScreen$lambda$2(ErrorScreenViewModel errorScreenViewModel, int i, Composer composer, int i2) {
        ErrorScreen(errorScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    public static final void ErrorScreenComposable(B2BErrorType b2BErrorType, String str, Function1 function1, Composer composer, int i) {
        int i2;
        String str2;
        boolean z;
        b2BErrorType.getClass();
        str.getClass();
        function1.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(684414364);
        if ((i & 6) == 0) {
            i2 = (qc5Var.g(b2BErrorType) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            str2 = str;
            i2 |= qc5Var.g(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            boolean zContains = kv2.n(B2BErrorType.Organization, B2BErrorType.NoAuthenticationMethodsFound).contains(b2BErrorType);
            boolean z2 = !zContains;
            qc5Var.e0(320657979);
            int i3 = i2 & 896;
            boolean z3 = i3 == 256;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (z3 || objS == j48Var) {
                objS = new xu1(5, function1);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            fte.a(z2, (ma5) objS, qc5Var, 0, 0);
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
            qc5Var.e0(-561432252);
            if (zContains) {
                z = false;
            } else {
                qc5Var.e0(-561430898);
                boolean z4 = i3 == 256;
                Object objS2 = qc5Var.S();
                if (z4 || objS2 == j48Var) {
                    objS2 = new xu1(6, function1);
                    qc5Var.o0(objS2);
                }
                z = false;
                qc5Var.q(false);
                BackButtonKt.BackButton((ma5) objS2, qc5Var, 0);
            }
            qc5Var.q(z);
            uz4 uz4Var = m8b.c;
            iw2 iw2VarA2 = hw2.a(kjd.e, mm5.B1, qc5Var, 54);
            int iB2 = cjf.b(qc5Var);
            gx8 gx8VarM2 = qc5Var.m();
            Modifier modifierF2 = gjf.f(qc5Var, uz4Var);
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
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2b_error_title), 0, null, qc5Var, 0, 13);
            xse.a(pof.d(qc5Var, R.drawable.big_error_circle), j5f.i(qc5Var, R.string.stytch_semantics_error), null, null, null, 0.0f, null, qc5Var, 0, 124);
            qc5Var = qc5Var;
            i1f.a(qc5Var, m8b.f(r08Var, 32.0f));
            BodyTextKt.m107BodyTextY15OHEs((Modifier) null, j5f.h(b2BErrorType.getId(), new Object[]{str2}, qc5Var), 3, (qv2) null, qc5Var, 0, 9);
            qc5Var.q(true);
            qc5Var.q(true);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new xg(b2BErrorType, str2, function1, i, 18);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic ErrorScreenComposable$lambda$4$lambda$3(Function1 function1) {
        function1.invoke(ResetEverything.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic ErrorScreenComposable$lambda$8$lambda$6$lambda$5(Function1 function1) {
        function1.invoke(ResetEverything.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic ErrorScreenComposable$lambda$9(B2BErrorType b2BErrorType, String str, Function1 function1, int i, Composer composer, int i2) {
        ErrorScreenComposable(b2BErrorType, str, function1, composer, bc3.h(i | 1));
        return iic.a;
    }
}
