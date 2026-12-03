package com.stytch.sdk.ui.b2b.screens.totpEnrollment;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.b2b.components.LoadingViewKt;
import com.stytch.sdk.ui.b2b.data.MFATOTPState;
import com.stytch.sdk.ui.b2b.data.TOTPEnrollmentState;
import com.stytch.sdk.ui.b2b.screens.totpEnrollment.TOTPEnrollmentScreenKt;
import com.stytch.sdk.ui.shared.components.BackButtonKt;
import com.stytch.sdk.ui.shared.components.BodyTextKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.components.StytchButtonKt;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import defpackage.a65;
import defpackage.au8;
import defpackage.bb5;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.c5c;
import defpackage.cjf;
import defpackage.dmd;
import defpackage.dn9;
import defpackage.e50;
import defpackage.fte;
import defpackage.g18;
import defpackage.gjf;
import defpackage.gt2;
import defpackage.gx8;
import defpackage.h63;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.i1f;
import defpackage.i6c;
import defpackage.iic;
import defpackage.ik;
import defpackage.iw2;
import defpackage.j48;
import defpackage.j5f;
import defpackage.js7;
import defpackage.jv2;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m43;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.my0;
import defpackage.n16;
import defpackage.n5e;
import defpackage.nr;
import defpackage.paf;
import defpackage.pof;
import defpackage.pxe;
import defpackage.q1a;
import defpackage.qc5;
import defpackage.qg6;
import defpackage.qv2;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sm9;
import defpackage.sob;
import defpackage.su;
import defpackage.tcf;
import defpackage.uz4;
import defpackage.w65;
import defpackage.xbf;
import defpackage.xp6;
import defpackage.xze;
import defpackage.y1a;
import defpackage.y68;
import defpackage.z1a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class TOTPEnrollmentScreenKt {
    public static final void TOTPEnrollmentScreen(TOTPEnrollmentScreenViewModel tOTPEnrollmentScreenViewModel, Composer composer, int i) {
        int i2;
        tOTPEnrollmentScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(966134237);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(tOTPEnrollmentScreenViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            y68 y68VarB = e50.b(tOTPEnrollmentScreenViewModel.getTotpState(), qc5Var);
            qc5Var.e0(1226090169);
            boolean zI = qc5Var.i(tOTPEnrollmentScreenViewModel);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (zI || objS == j48Var) {
                objS = new TOTPEnrollmentScreenKt$TOTPEnrollmentScreen$1$1(tOTPEnrollmentScreenViewModel, null);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            xze.f((bb5) objS, qc5Var, iic.a);
            MFATOTPState mFATOTPState = (MFATOTPState) y68VarB.getValue();
            qc5Var.e0(1226094274);
            boolean zI2 = qc5Var.i(tOTPEnrollmentScreenViewModel);
            Object objS2 = qc5Var.S();
            if (zI2 || objS2 == j48Var) {
                objS2 = new TOTPEnrollmentScreenKt$TOTPEnrollmentScreen$2$1(tOTPEnrollmentScreenViewModel);
                qc5Var.o0(objS2);
            }
            qc5Var.q(false);
            TOTPEnrollmentScreenComposable(mFATOTPState, (Function1) ((xp6) objS2), qc5Var, 0);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(tOTPEnrollmentScreenViewModel, i, 26);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic TOTPEnrollmentScreen$lambda$2(TOTPEnrollmentScreenViewModel tOTPEnrollmentScreenViewModel, int i, Composer composer, int i2) {
        TOTPEnrollmentScreen(tOTPEnrollmentScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0372  */
    /* JADX WARN: Code duplicated, block: B:63:0x0174  */
    /* JADX WARN: Code duplicated, block: B:64:0x0176  */
    /* JADX WARN: Code duplicated, block: B:68:0x0181  */
    /* JADX WARN: Code duplicated, block: B:74:0x0205  */
    /* JADX WARN: Code duplicated, block: B:77:0x0231  */
    /* JADX WARN: Code duplicated, block: B:78:0x0235  */
    /* JADX WARN: Code duplicated, block: B:83:0x0250  */
    /* JADX WARN: Code duplicated, block: B:86:0x0279  */
    /* JADX WARN: Code duplicated, block: B:87:0x027d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0298  */
    /* JADX WARN: Code duplicated, block: B:95:0x0361  */
    /* JADX WARN: Code duplicated, block: B:96:0x0363  */
    /* JADX WARN: Multi-variable type inference failed */
    private static final void TOTPEnrollmentScreenComposable(final MFATOTPState mFATOTPState, final Function1 function1, Composer composer, final int i) {
        int i2;
        String secret;
        y68 y68Var;
        boolean z;
        int i3;
        Object obj;
        y68 y68Var2;
        boolean zI;
        int i4;
        Object obj2;
        int iB;
        int iB2;
        boolean z2;
        qc5 qc5Var;
        boolean z3;
        final Function1 function2;
        Object obj3;
        qc5 qc5Var2;
        qc5 qc5Var3 = (qc5) composer;
        qc5Var3.g0(-1473780606);
        if ((i & 6) == 0) {
            i2 = (qc5Var3.i(mFATOTPState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var3.i(function1) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && qc5Var3.G()) {
            qc5Var3.Y();
            function2 = function1;
            qc5Var2 = qc5Var3;
        } else {
            StytchTheme stytchTheme = (StytchTheme) qc5Var3.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            gt2 gt2Var = (gt2) qc5Var3.k(h63.e);
            qc5Var3.e0(1329868108);
            if (mFATOTPState == null || mFATOTPState.isCreating()) {
                final int i5 = 0;
                LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                qc5Var3.q(false);
                sm9 sm9VarU = qc5Var3.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new bb5() { // from class: pxb
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj4, Object obj5) {
                            int i6 = i5;
                            int i7 = i;
                            Function1 function3 = function1;
                            MFATOTPState mFATOTPState2 = mFATOTPState;
                            Composer composer2 = (Composer) obj4;
                            int iIntValue = ((Integer) obj5).intValue();
                            switch (i6) {
                                case 0:
                                    return TOTPEnrollmentScreenKt.TOTPEnrollmentScreenComposable$lambda$3(mFATOTPState2, function3, i7, composer2, iIntValue);
                                case 1:
                                    return TOTPEnrollmentScreenKt.TOTPEnrollmentScreenComposable$lambda$4(mFATOTPState2, function3, i7, composer2, iIntValue);
                                default:
                                    return TOTPEnrollmentScreenKt.TOTPEnrollmentScreenComposable$lambda$19(mFATOTPState2, function3, i7, composer2, iIntValue);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            qc5Var3.q(false);
            qc5Var3.e0(1329871762);
            final int i6 = 1;
            if (mFATOTPState.getError() != null) {
                BodyTextKt.m107BodyTextY15OHEs((Modifier) null, mFATOTPState.getError().getMessage(), 0, (qv2) null, qc5Var3, 0, 13);
                qc5Var3.q(false);
                sm9 sm9VarU2 = qc5Var3.u();
                if (sm9VarU2 != null) {
                    sm9VarU2.d = new bb5() { // from class: pxb
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj4, Object obj5) {
                            int i7 = i6;
                            int i8 = i;
                            Function1 function3 = function1;
                            MFATOTPState mFATOTPState2 = mFATOTPState;
                            Composer composer2 = (Composer) obj4;
                            int iIntValue = ((Integer) obj5).intValue();
                            switch (i7) {
                                case 0:
                                    return TOTPEnrollmentScreenKt.TOTPEnrollmentScreenComposable$lambda$3(mFATOTPState2, function3, i8, composer2, iIntValue);
                                case 1:
                                    return TOTPEnrollmentScreenKt.TOTPEnrollmentScreenComposable$lambda$4(mFATOTPState2, function3, i8, composer2, iIntValue);
                                default:
                                    return TOTPEnrollmentScreenKt.TOTPEnrollmentScreenComposable$lambda$19(mFATOTPState2, function3, i8, composer2, iIntValue);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            qc5Var3.q(false);
            TOTPEnrollmentState enrollmentState = mFATOTPState.getEnrollmentState();
            if (enrollmentState == null || (secret = enrollmentState.getSecret()) == null) {
                secret = "";
            }
            String lowerCase = secret.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            String strV = jv2.V(sob.y(4, lowerCase), " ", null, null, null, 62);
            qc5Var3.e0(1329879232);
            Object objS = qc5Var3.S();
            Object obj4 = s43.a;
            Object obj5 = objS;
            if (objS == obj4) {
                Object objF = j.f(Boolean.FALSE);
                qc5Var3.o0(objF);
                obj5 = objF;
            }
            y68 y68Var3 = (y68) obj5;
            qc5Var3.q(false);
            qc5Var3.e0(1329881412);
            int i7 = i2 & 112;
            boolean z4 = i7 == 32;
            Object objS2 = qc5Var3.S();
            Object obj6 = objS2;
            if (z4 || objS2 == obj4) {
                Object au8Var = new au8(19, function1);
                qc5Var3.o0(au8Var);
                obj6 = au8Var;
            }
            qc5Var3.q(false);
            fte.a(true, (ma5) obj6, qc5Var3, 6, 0);
            iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, qc5Var3, 0);
            int iB3 = cjf.b(qc5Var3);
            gx8 gx8VarM = qc5Var3.m();
            r08 r08Var = r08.b;
            Modifier modifierF = gjf.f(qc5Var3, r08Var);
            m43.r.getClass();
            ma5 ma5Var = l43.b;
            qc5Var3.i0();
            if (qc5Var3.S) {
                qc5Var3.l(ma5Var);
            } else {
                qc5Var3.r0();
            }
            nr nrVar = l43.f;
            bjf.j(nrVar, qc5Var3, iw2VarA);
            nr nrVar2 = l43.e;
            bjf.j(nrVar2, qc5Var3, gx8VarM);
            nr nrVar3 = l43.g;
            if (qc5Var3.S) {
                y68Var = y68Var3;
            } else {
                y68Var = y68Var3;
                if (!rg6.d(qc5Var3.S(), Integer.valueOf(iB3))) {
                }
                nr nrVar4 = l43.d;
                bjf.j(nrVar4, qc5Var3, modifierF);
                qc5Var3.e0(-2134928277);
                if (i7 == 32) {
                    z = true;
                } else {
                    z = false;
                }
                Object objS3 = qc5Var3.S();
                i3 = 20;
                obj = objS3;
                if (z || objS3 == obj4) {
                    Object au8Var2 = new au8(i3, function1);
                    qc5Var3.o0(au8Var2);
                    obj = au8Var2;
                }
                qc5Var3.q(false);
                BackButtonKt.BackButton((ma5) obj, qc5Var3, 0);
                y68Var2 = y68Var;
                PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var3, R.string.stytch_b2b_mfa_totp_enrollment_title), 1, null, qc5Var3, 0, 9);
                BodyTextKt.m107BodyTextY15OHEs((Modifier) null, j5f.i(qc5Var3, R.string.stytch_b2b_mfa_totp_enrollment_body), 0, (qv2) null, qc5Var3, 0, 13);
                uz4 uz4Var = m8b.c;
                Modifier modifierC = pxe.c(dmd.b(uz4Var, tcf.b(stytchTheme.getDisabledButtonBackgroundColor()), cjf.a), 1.0f, tcf.b(stytchTheme.getDisabledButtonBackgroundColor()), q1a.a(stytchTheme.getButtonBorderRadius()));
                qc5Var3.e0(-2134906359);
                zI = qc5Var3.i(gt2Var) | qc5Var3.g(lowerCase);
                Object objS4 = qc5Var3.S();
                if (!zI || objS4 == obj4) {
                    i4 = 1;
                    Object dn9Var = new dn9(gt2Var, lowerCase, y68Var2, i4);
                    qc5Var3.o0(dn9Var);
                    obj2 = dn9Var;
                } else {
                    i4 = 1;
                    obj2 = objS4;
                }
                qc5Var3.q(false);
                Modifier modifierD = n5e.d(modifierC, (ma5) obj2);
                js7 js7VarC = my0.c(mm5.a, false);
                iB = cjf.b(qc5Var3);
                gx8 gx8VarM2 = qc5Var3.m();
                Modifier modifierF2 = gjf.f(qc5Var3, modifierD);
                qc5Var3.i0();
                if (qc5Var3.S) {
                    qc5Var3.l(ma5Var);
                } else {
                    qc5Var3.r0();
                }
                bjf.j(nrVar, qc5Var3, js7VarC);
                bjf.j(nrVar2, qc5Var3, gx8VarM2);
                if (qc5Var3.S || !rg6.d(qc5Var3.S(), Integer.valueOf(iB))) {
                    hh3.v(iB, qc5Var3, iB, nrVar3);
                }
                bjf.j(nrVar4, qc5Var3, modifierF2);
                Modifier modifierH = xbf.h(uz4Var, 16.0f);
                z1a z1aVarA = y1a.a(kjd.f, mm5.y1, qc5Var3, 54);
                iB2 = cjf.b(qc5Var3);
                gx8 gx8VarM3 = qc5Var3.m();
                Modifier modifierF3 = gjf.f(qc5Var3, modifierH);
                qc5Var3.i0();
                if (qc5Var3.S) {
                    qc5Var3.l(ma5Var);
                } else {
                    qc5Var3.r0();
                }
                bjf.j(nrVar, qc5Var3, z1aVarA);
                bjf.j(nrVar2, qc5Var3, gx8VarM3);
                if (qc5Var3.S || !rg6.d(qc5Var3.S(), Integer.valueOf(iB2))) {
                    hh3.v(iB2, qc5Var3, iB2, nrVar3);
                }
                bjf.j(nrVar4, qc5Var3, modifierF3);
                Modifier modifierD2 = m8b.d(r08Var, 0.8f);
                List listAsList = Arrays.asList(qg6.c(R.font.ibm_plex_mono_regular));
                listAsList.getClass();
                z2 = i4;
                c5c.b(strV, modifierD2, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, new i6c(tcf.b(stytchTheme.getPrimaryTextColor()), paf.e(16), w65.b, new a65(listAsList), null, 0L, null, 3, paf.e(20), null, null, 0, 16613336), qc5Var3, 48, 0, 65532);
                n16.b(pof.d(qc5Var3, R.drawable.copy), null, m8b.d(r08Var, 0.2f), tcf.b(stytchTheme.getPrimaryTextColor()), qc5Var3, 432, 0);
                qc5Var = qc5Var3;
                qc5Var.q(z2);
                qc5Var.q(z2);
                i1f.a(qc5Var, m8b.f(r08Var, 16.0f));
                boolean zTOTPEnrollmentScreenComposable$lambda$6 = TOTPEnrollmentScreenComposable$lambda$6(y68Var2);
                String strI = j5f.i(qc5Var, R.string.stytch_button_continue);
                qc5Var.e0(-2134856973);
                if (i7 == 32) {
                    z3 = z2 ? 1 : 0;
                } else {
                    z3 = false;
                }
                Object objS5 = qc5Var.S();
                if (!z3 || objS5 == obj4) {
                    function2 = function1;
                    Object au8Var3 = new au8(21, function2);
                    qc5Var.o0(au8Var3);
                    obj3 = au8Var3;
                } else {
                    function2 = function1;
                    obj3 = objS5;
                }
                qc5Var.q(false);
                StytchButtonKt.StytchButton(null, strI, zTOTPEnrollmentScreenComposable$lambda$6, (ma5) obj3, qc5Var, 0, 1);
                qc5Var.q(z2);
                qc5Var2 = qc5Var;
            }
            hh3.v(iB3, qc5Var3, iB3, nrVar3);
            nr nrVar5 = l43.d;
            bjf.j(nrVar5, qc5Var3, modifierF);
            qc5Var3.e0(-2134928277);
            if (i7 == 32) {
                z = true;
            } else {
                z = false;
            }
            Object objS6 = qc5Var3.S();
            i3 = 20;
            obj = objS6;
            if (z) {
                Object au8Var4 = new au8(i3, function1);
                qc5Var3.o0(au8Var4);
                obj = au8Var4;
            } else {
                Object au8Var5 = new au8(i3, function1);
                qc5Var3.o0(au8Var5);
                obj = au8Var5;
            }
            qc5Var3.q(false);
            BackButtonKt.BackButton((ma5) obj, qc5Var3, 0);
            y68Var2 = y68Var;
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var3, R.string.stytch_b2b_mfa_totp_enrollment_title), 1, null, qc5Var3, 0, 9);
            BodyTextKt.m107BodyTextY15OHEs((Modifier) null, j5f.i(qc5Var3, R.string.stytch_b2b_mfa_totp_enrollment_body), 0, (qv2) null, qc5Var3, 0, 13);
            uz4 uz4Var2 = m8b.c;
            Modifier modifierC2 = pxe.c(dmd.b(uz4Var2, tcf.b(stytchTheme.getDisabledButtonBackgroundColor()), cjf.a), 1.0f, tcf.b(stytchTheme.getDisabledButtonBackgroundColor()), q1a.a(stytchTheme.getButtonBorderRadius()));
            qc5Var3.e0(-2134906359);
            zI = qc5Var3.i(gt2Var) | qc5Var3.g(lowerCase);
            Object objS7 = qc5Var3.S();
            if (zI) {
                i4 = 1;
                Object dn9Var2 = new dn9(gt2Var, lowerCase, y68Var2, i4);
                qc5Var3.o0(dn9Var2);
                obj2 = dn9Var2;
            } else {
                i4 = 1;
                Object dn9Var3 = new dn9(gt2Var, lowerCase, y68Var2, i4);
                qc5Var3.o0(dn9Var3);
                obj2 = dn9Var3;
            }
            qc5Var3.q(false);
            Modifier modifierD3 = n5e.d(modifierC2, (ma5) obj2);
            js7 js7VarC2 = my0.c(mm5.a, false);
            iB = cjf.b(qc5Var3);
            gx8 gx8VarM4 = qc5Var3.m();
            Modifier modifierF4 = gjf.f(qc5Var3, modifierD3);
            qc5Var3.i0();
            if (qc5Var3.S) {
                qc5Var3.l(ma5Var);
            } else {
                qc5Var3.r0();
            }
            bjf.j(nrVar, qc5Var3, js7VarC2);
            bjf.j(nrVar2, qc5Var3, gx8VarM4);
            if (qc5Var3.S) {
                hh3.v(iB, qc5Var3, iB, nrVar3);
            } else {
                hh3.v(iB, qc5Var3, iB, nrVar3);
            }
            bjf.j(nrVar5, qc5Var3, modifierF4);
            Modifier modifierH2 = xbf.h(uz4Var2, 16.0f);
            z1a z1aVarA2 = y1a.a(kjd.f, mm5.y1, qc5Var3, 54);
            iB2 = cjf.b(qc5Var3);
            gx8 gx8VarM5 = qc5Var3.m();
            Modifier modifierF5 = gjf.f(qc5Var3, modifierH2);
            qc5Var3.i0();
            if (qc5Var3.S) {
                qc5Var3.l(ma5Var);
            } else {
                qc5Var3.r0();
            }
            bjf.j(nrVar, qc5Var3, z1aVarA2);
            bjf.j(nrVar2, qc5Var3, gx8VarM5);
            if (qc5Var3.S) {
                hh3.v(iB2, qc5Var3, iB2, nrVar3);
            } else {
                hh3.v(iB2, qc5Var3, iB2, nrVar3);
            }
            bjf.j(nrVar5, qc5Var3, modifierF5);
            Modifier modifierD4 = m8b.d(r08Var, 0.8f);
            List listAsList2 = Arrays.asList(qg6.c(R.font.ibm_plex_mono_regular));
            listAsList2.getClass();
            z2 = i4;
            c5c.b(strV, modifierD4, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, new i6c(tcf.b(stytchTheme.getPrimaryTextColor()), paf.e(16), w65.b, new a65(listAsList2), null, 0L, null, 3, paf.e(20), null, null, 0, 16613336), qc5Var3, 48, 0, 65532);
            n16.b(pof.d(qc5Var3, R.drawable.copy), null, m8b.d(r08Var, 0.2f), tcf.b(stytchTheme.getPrimaryTextColor()), qc5Var3, 432, 0);
            qc5Var = qc5Var3;
            qc5Var.q(z2);
            qc5Var.q(z2);
            i1f.a(qc5Var, m8b.f(r08Var, 16.0f));
            boolean zTOTPEnrollmentScreenComposable$lambda$7 = TOTPEnrollmentScreenComposable$lambda$6(y68Var2);
            String strI2 = j5f.i(qc5Var, R.string.stytch_button_continue);
            qc5Var.e0(-2134856973);
            if (i7 == 32) {
                z3 = z2 ? 1 : 0;
            } else {
                z3 = false;
            }
            Object objS8 = qc5Var.S();
            if (z3) {
                function2 = function1;
                Object au8Var6 = new au8(21, function2);
                qc5Var.o0(au8Var6);
                obj3 = au8Var6;
            } else {
                function2 = function1;
                Object au8Var7 = new au8(21, function2);
                qc5Var.o0(au8Var7);
                obj3 = au8Var7;
            }
            qc5Var.q(false);
            StytchButtonKt.StytchButton(null, strI2, zTOTPEnrollmentScreenComposable$lambda$7, (ma5) obj3, qc5Var, 0, 1);
            qc5Var.q(z2);
            qc5Var2 = qc5Var;
        }
        sm9 sm9VarU3 = qc5Var2.u();
        if (sm9VarU3 != null) {
            final int i8 = 2;
            sm9VarU3.d = new bb5() { // from class: pxb
                @Override // defpackage.bb5
                public final Object invoke(Object obj7, Object obj8) {
                    int i9 = i8;
                    int i10 = i;
                    Function1 function3 = function2;
                    MFATOTPState mFATOTPState2 = mFATOTPState;
                    Composer composer2 = (Composer) obj7;
                    int iIntValue = ((Integer) obj8).intValue();
                    switch (i9) {
                        case 0:
                            return TOTPEnrollmentScreenKt.TOTPEnrollmentScreenComposable$lambda$3(mFATOTPState2, function3, i10, composer2, iIntValue);
                        case 1:
                            return TOTPEnrollmentScreenKt.TOTPEnrollmentScreenComposable$lambda$4(mFATOTPState2, function3, i10, composer2, iIntValue);
                        default:
                            return TOTPEnrollmentScreenKt.TOTPEnrollmentScreenComposable$lambda$19(mFATOTPState2, function3, i10, composer2, iIntValue);
                    }
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic TOTPEnrollmentScreenComposable$lambda$18$lambda$11$lambda$10(Function1 function1) {
        function1.invoke(TOTPEnrollmentScreenAction.GoToMFAEnrollment.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic TOTPEnrollmentScreenComposable$lambda$18$lambda$13$lambda$12(gt2 gt2Var, String str, y68 y68Var) {
        ik ikVar = (ik) gt2Var;
        ikVar.b(new su(6, str, (ArrayList) null));
        TOTPEnrollmentScreenComposable$lambda$7(y68Var, true);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic TOTPEnrollmentScreenComposable$lambda$18$lambda$17$lambda$16(Function1 function1) {
        function1.invoke(TOTPEnrollmentScreenAction.GoToCodeEntry.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic TOTPEnrollmentScreenComposable$lambda$19(MFATOTPState mFATOTPState, Function1 function1, int i, Composer composer, int i2) {
        TOTPEnrollmentScreenComposable(mFATOTPState, function1, composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic TOTPEnrollmentScreenComposable$lambda$3(MFATOTPState mFATOTPState, Function1 function1, int i, Composer composer, int i2) {
        TOTPEnrollmentScreenComposable(mFATOTPState, function1, composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic TOTPEnrollmentScreenComposable$lambda$4(MFATOTPState mFATOTPState, Function1 function1, int i, Composer composer, int i2) {
        TOTPEnrollmentScreenComposable(mFATOTPState, function1, composer, bc3.h(i | 1));
        return iic.a;
    }

    private static final boolean TOTPEnrollmentScreenComposable$lambda$6(y68 y68Var) {
        return ((Boolean) y68Var.getValue()).booleanValue();
    }

    private static final void TOTPEnrollmentScreenComposable$lambda$7(y68 y68Var, boolean z) {
        y68Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic TOTPEnrollmentScreenComposable$lambda$9$lambda$8(Function1 function1) {
        function1.invoke(TOTPEnrollmentScreenAction.GoToMFAEnrollment.INSTANCE);
        return iic.a;
    }
}
