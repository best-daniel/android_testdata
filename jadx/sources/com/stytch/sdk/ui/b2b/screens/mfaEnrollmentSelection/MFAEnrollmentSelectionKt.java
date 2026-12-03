package com.stytch.sdk.ui.b2b.screens.mfaEnrollmentSelection;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.b2b.network.models.MfaMethod;
import com.stytch.sdk.ui.b2b.components.MenuItemWithRightArrowKt;
import com.stytch.sdk.ui.shared.components.BodyTextKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.cjf;
import defpackage.ds0;
import defpackage.e50;
import defpackage.f63;
import defpackage.fm7;
import defpackage.g18;
import defpackage.ge6;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.ih1;
import defpackage.iic;
import defpackage.iof;
import defpackage.iw2;
import defpackage.j5f;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m43;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.nr;
import defpackage.qc5;
import defpackage.qv2;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sm9;
import defpackage.tcf;
import defpackage.x30;
import defpackage.xp6;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class MFAEnrollmentSelectionKt {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MfaMethod.values().length];
            try {
                iArr[MfaMethod.TOTP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MfaMethod.SMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MfaMethod.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void MFAEnrollmentSelectionScreen(MFAEnrollmentSelectionScreenViewModel mFAEnrollmentSelectionScreenViewModel, Composer composer, int i) {
        int i2;
        mFAEnrollmentSelectionScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(946148383);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(mFAEnrollmentSelectionScreenViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            List list = (List) e50.b(mFAEnrollmentSelectionScreenViewModel.getSortedMfaMethods(), qc5Var).getValue();
            qc5Var.e0(127790443);
            boolean zI = qc5Var.i(mFAEnrollmentSelectionScreenViewModel);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new MFAEnrollmentSelectionKt$MFAEnrollmentSelectionScreen$1$1(mFAEnrollmentSelectionScreenViewModel);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            MFAEnrollmentSelectionScreenComposable(list, (Function1) ((xp6) objS), qc5Var, 0);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(mFAEnrollmentSelectionScreenViewModel, i, 12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MFAEnrollmentSelectionScreen$lambda$1(MFAEnrollmentSelectionScreenViewModel mFAEnrollmentSelectionScreenViewModel, int i, Composer composer, int i2) {
        MFAEnrollmentSelectionScreen(mFAEnrollmentSelectionScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:42:0x010d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0124  */
    /* JADX WARN: Code duplicated, block: B:48:0x0134  */
    /* JADX WARN: Code duplicated, block: B:50:0x0137  */
    /* JADX WARN: Code duplicated, block: B:52:0x013a  */
    /* JADX WARN: Code duplicated, block: B:55:0x014f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0160  */
    /* JADX WARN: Code duplicated, block: B:59:0x0179  */
    /* JADX WARN: Code duplicated, block: B:62:0x0186  */
    /* JADX WARN: Code duplicated, block: B:67:0x0196  */
    /* JADX WARN: Code duplicated, block: B:69:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0146 A[SYNTHETIC] */
    private static final void MFAEnrollmentSelectionScreenComposable(List<? extends MfaMethod> list, Function1 function1, Composer composer, int i) {
        int i2;
        x30 x30Var;
        int iB;
        Iterator<T> it;
        int i3;
        MfaMethod mfaMethod;
        int i4;
        String strI;
        boolean z;
        boolean zG;
        Object objS;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1530262819);
        if ((i & 6) == 0) {
            i2 = i | (qc5Var.i(list) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(function1) ? 32 : 16;
        }
        int i5 = i2;
        if ((i5 & 19) != 18 || !qc5Var.G()) {
            StytchTheme stytchTheme = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            ds0 ds0Var = mm5.A1;
            x30 x30Var2 = kjd.c;
            iw2 iw2VarA = hw2.a(x30Var2, ds0Var, qc5Var, 0);
            int iB2 = cjf.b(qc5Var);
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
            if (!qc5Var.S) {
                x30Var = x30Var2;
                if (!rg6.d(qc5Var.S(), Integer.valueOf(iB2))) {
                }
                nr nrVar4 = l43.d;
                bjf.j(nrVar4, qc5Var, modifierF);
                PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2b_mfa_enrollment_title), 1, null, qc5Var, 0, 9);
                BodyTextKt.m107BodyTextY15OHEs((Modifier) null, j5f.i(qc5Var, R.string.stytch_b2b_mfa_enrollment_body), 0, (qv2) null, qc5Var, 0, 13);
                iw2 iw2VarA2 = hw2.a(x30Var, ds0Var, qc5Var, 0);
                iB = cjf.b(qc5Var);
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
                if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB))) {
                    hh3.v(iB, qc5Var, iB, nrVar3);
                }
                bjf.j(nrVar4, qc5Var, modifierF2);
                qc5Var.e0(-497618921);
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        i3 = 0;
                        hh3.x(qc5Var, false, true, true);
                        break;
                    }
                    mfaMethod = (MfaMethod) it.next();
                    i4 = WhenMappings.$EnumSwitchMapping$0[mfaMethod.ordinal()];
                    if (i4 != 1) {
                        qc5Var.e0(-1690267154);
                        strI = j5f.i(qc5Var, R.string.stytch_b2b_mfa_choose_totp);
                        qc5Var.q(false);
                    } else if (i4 != 2) {
                        qc5Var.e0(-1690264307);
                        strI = j5f.i(qc5Var, R.string.stytch_b2b_mfa_choose_sms);
                        qc5Var.q(false);
                    } else {
                        if (i4 == 3) {
                            throw ih1.n(qc5Var, -1690268772, false);
                        }
                        qc5Var.e0(-858499102);
                        qc5Var.q(false);
                        strI = null;
                    }
                    qc5Var.e0(-497609697);
                    if (strI != null) {
                        qc5Var.e0(469976817);
                        zG = ((i5 & 112) == 32) | qc5Var.g(mfaMethod);
                        objS = qc5Var.S();
                        if (zG || objS == s43.a) {
                            objS = new ge6(11, function1, mfaMethod);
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
            } else {
                x30Var = x30Var2;
            }
            hh3.v(iB2, qc5Var, iB2, nrVar3);
            nr nrVar5 = l43.d;
            bjf.j(nrVar5, qc5Var, modifierF);
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2b_mfa_enrollment_title), 1, null, qc5Var, 0, 9);
            BodyTextKt.m107BodyTextY15OHEs((Modifier) null, j5f.i(qc5Var, R.string.stytch_b2b_mfa_enrollment_body), 0, (qv2) null, qc5Var, 0, 13);
            iw2 iw2VarA3 = hw2.a(x30Var, ds0Var, qc5Var, 0);
            iB = cjf.b(qc5Var);
            gx8 gx8VarM3 = qc5Var.m();
            Modifier modifierF3 = gjf.f(qc5Var, r08Var);
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(nrVar, qc5Var, iw2VarA3);
            bjf.j(nrVar2, qc5Var, gx8VarM3);
            if (qc5Var.S) {
                hh3.v(iB, qc5Var, iB, nrVar3);
            } else {
                hh3.v(iB, qc5Var, iB, nrVar3);
            }
            bjf.j(nrVar5, qc5Var, modifierF3);
            qc5Var.e0(-497618921);
            it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    i3 = 0;
                    hh3.x(qc5Var, false, true, true);
                    break;
                }
                mfaMethod = (MfaMethod) it.next();
                i4 = WhenMappings.$EnumSwitchMapping$0[mfaMethod.ordinal()];
                if (i4 != 1) {
                    qc5Var.e0(-1690267154);
                    strI = j5f.i(qc5Var, R.string.stytch_b2b_mfa_choose_totp);
                    qc5Var.q(false);
                } else if (i4 != 2) {
                    qc5Var.e0(-1690264307);
                    strI = j5f.i(qc5Var, R.string.stytch_b2b_mfa_choose_sms);
                    qc5Var.q(false);
                } else {
                    if (i4 == 3) {
                        throw ih1.n(qc5Var, -1690268772, false);
                    }
                    qc5Var.e0(-858499102);
                    qc5Var.q(false);
                    strI = null;
                }
                qc5Var.e0(-497609697);
                if (strI != null) {
                    qc5Var.e0(469976817);
                    zG = ((i5 & 112) == 32) | qc5Var.g(mfaMethod);
                    objS = qc5Var.S();
                    if (zG) {
                        objS = new ge6(11, function1, mfaMethod);
                        qc5Var.o0(objS);
                    } else {
                        objS = new ge6(11, function1, mfaMethod);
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
        } else {
            qc5Var.Y();
            i3 = 0;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new fm7(list, function1, i, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MFAEnrollmentSelectionScreenComposable$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(Function1 function1, MfaMethod mfaMethod) {
        function1.invoke(mfaMethod);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MFAEnrollmentSelectionScreenComposable$lambda$8(List list, Function1 function1, int i, Composer composer, int i2) {
        MFAEnrollmentSelectionScreenComposable(list, function1, composer, bc3.h(i | 1));
        return iic.a;
    }
}
