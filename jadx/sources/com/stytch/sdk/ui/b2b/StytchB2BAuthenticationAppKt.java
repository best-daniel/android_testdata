package com.stytch.sdk.ui.b2b;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.stytch.sdk.R;
import com.stytch.sdk.common.network.models.BootstrapData;
import com.stytch.sdk.ui.b2b.components.LoadingViewKt;
import com.stytch.sdk.ui.b2b.data.ErrorDetails;
import com.stytch.sdk.ui.b2b.data.SetGenericError;
import com.stytch.sdk.ui.b2b.navigation.Route;
import com.stytch.sdk.ui.b2b.navigation.Routes;
import com.stytch.sdk.ui.b2b.screens.deepLinkParser.DeepLinkParserScreenKt;
import com.stytch.sdk.ui.b2b.screens.deepLinkParser.DeepLinkParserScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.discovery.DiscoveryScreenKt;
import com.stytch.sdk.ui.b2b.screens.discovery.DiscoveryScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.emailConfirmation.EmailConfirmationScreenKt;
import com.stytch.sdk.ui.b2b.screens.emailConfirmation.EmailConfirmationScreenRoute;
import com.stytch.sdk.ui.b2b.screens.emailConfirmation.EmailConfirmationScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.emailMethodSelection.EmailMethodSelectionScreenKt;
import com.stytch.sdk.ui.b2b.screens.emailMethodSelection.EmailMethodSelectionScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenKt;
import com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.error.ErrorScreenKt;
import com.stytch.sdk.ui.b2b.screens.error.ErrorScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.main.MainScreenKt;
import com.stytch.sdk.ui.b2b.screens.main.MainScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.mfaEnrollmentSelection.MFAEnrollmentSelectionKt;
import com.stytch.sdk.ui.b2b.screens.mfaEnrollmentSelection.MFAEnrollmentSelectionScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.passwordAuthenticate.PasswordAuthenticateScreenKt;
import com.stytch.sdk.ui.b2b.screens.passwordAuthenticate.PasswordAuthenticateScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.passwordForgot.PasswordForgotScreenKt;
import com.stytch.sdk.ui.b2b.screens.passwordForgot.PasswordForgotScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.passwordReset.PasswordResetScreenKt;
import com.stytch.sdk.ui.b2b.screens.passwordReset.PasswordResetScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.passwordSetNew.PasswordSetNewScreenKt;
import com.stytch.sdk.ui.b2b.screens.passwordSetNew.PasswordSetNewScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.recoveryCodesEntry.RecoveryCodesEntryScreenKt;
import com.stytch.sdk.ui.b2b.screens.recoveryCodesEntry.RecoveryCodesEntryScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.recoveryCodesSave.RecoveryCodesSaveScreenKt;
import com.stytch.sdk.ui.b2b.screens.recoveryCodesSave.RecoveryCodesSaveScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.smsOTPEnrollment.SMSOTPEnrollmentScreenKt;
import com.stytch.sdk.ui.b2b.screens.smsOTPEnrollment.SMSOTPEnrollmentScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.smsOTPEntry.SMSOTPEntryScreenKt;
import com.stytch.sdk.ui.b2b.screens.smsOTPEntry.SMSOTPEntryScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.ssoDiscoveryEmail.SSODiscoveryEmailScreenKt;
import com.stytch.sdk.ui.b2b.screens.ssoDiscoveryEmail.SSODiscoveryEmailScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.ssoDiscoveryFallback.SSODiscoveryFallbackScreenKt;
import com.stytch.sdk.ui.b2b.screens.ssoDiscoveryFallback.SSODiscoveryFallbackScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.ssoDiscoveryMenu.SSODiscoveryMenuScreenKt;
import com.stytch.sdk.ui.b2b.screens.ssoDiscoveryMenu.SSODiscoveryMenuScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.totpEnrollment.TOTPEnrollmentScreenKt;
import com.stytch.sdk.ui.b2b.screens.totpEnrollment.TOTPEnrollmentScreenViewModel;
import com.stytch.sdk.ui.b2b.screens.totpEntry.TOTPEntryScreenKt;
import com.stytch.sdk.ui.b2b.screens.totpEntry.TOTPEntryScreenViewModel;
import com.stytch.sdk.ui.shared.components.FormFieldStatusKt;
import com.stytch.sdk.ui.shared.components.LoadingDialogKt;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import defpackage.bb5;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.bx6;
import defpackage.cjf;
import defpackage.db5;
import defpackage.dmd;
import defpackage.ds0;
import defpackage.es0;
import defpackage.etb;
import defpackage.etc;
import defpackage.f63;
import defpackage.fa8;
import defpackage.fi;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.ha8;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.iic;
import defpackage.iw2;
import defpackage.j48;
import defpackage.j5f;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m43;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.mlf;
import defpackage.mm5;
import defpackage.n98;
import defpackage.nr;
import defpackage.ojf;
import defpackage.ph;
import defpackage.pof;
import defpackage.qb8;
import defpackage.qc5;
import defpackage.qo;
import defpackage.qr7;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sm9;
import defpackage.tcf;
import defpackage.uz4;
import defpackage.vb8;
import defpackage.ws;
import defpackage.xbf;
import defpackage.xse;
import defpackage.xze;
import defpackage.y1a;
import defpackage.y33;
import defpackage.yo9;
import defpackage.z1a;
import defpackage.z23;
import defpackage.z33;
import defpackage.z9a;
import defpackage.zlf;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchB2BAuthenticationAppKt {
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4 A[PHI: r0
      0x00a4: PHI (r0v6 androidx.compose.ui.Modifier) = (r0v3 androidx.compose.ui.Modifier), (r0v7 androidx.compose.ui.Modifier) binds: [B:62:0x00ae, B:56:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:70:0x011d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0121  */
    /* JADX WARN: Code duplicated, block: B:74:0x0127  */
    /* JADX WARN: Code duplicated, block: B:77:0x0215 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x0217  */
    /* JADX WARN: Code duplicated, block: B:82:0x026e  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    public static final void StytchB2BAuthenticationApp(Modifier modifier, Function1 function1, RootAppState rootAppState, Function1 function2, Composer composer, int i, int i2) {
        Modifier modifier2;
        int i3;
        Function1 function3;
        RootAppState rootAppState2;
        int i4;
        Modifier modifier3;
        RootAppState rootAppState3;
        Context context;
        boolean zI;
        Object objS;
        ha8 ha8Var;
        Route currentRoute;
        boolean zI2;
        Object objS2;
        RootAppState rootAppState4;
        sm9 sm9VarU;
        function1.getClass();
        function2.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(797519001);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (qc5Var.g(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i2 & 2) == 0) {
            if ((i & 48) == 0) {
                function3 = function1;
                i3 |= qc5Var.i(function3) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i2 & 4) == 0) {
                    rootAppState2 = rootAppState;
                    int i6 = qc5Var.i(rootAppState2) ? 256 : 128;
                    i3 |= i6;
                } else {
                    rootAppState2 = rootAppState;
                }
                i3 |= i6;
            } else {
                rootAppState2 = rootAppState;
            }
            if ((i2 & 8) != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                if (qc5Var.i(function2)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i3 |= i4;
            }
            if ((i3 & 1171) == 1170 || !qc5Var.G()) {
                qc5Var.a0();
                if ((i & 1) != 0 || qc5Var.D()) {
                    if (i5 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        rootAppState3 = new RootAppState(null, null, false, null, 15, null);
                    }
                    qc5Var.r();
                    context = (Context) qc5Var.k(AndroidCompositionLocals_androidKt.b);
                    Object[] objArrCopyOf = Arrays.copyOf(new qb8[0], 0);
                    z9a z9aVar = new z9a(nr.L1, new fi(context, 23));
                    zI = qc5Var.i(context);
                    objS = qc5Var.S();
                    j48 j48Var = s43.a;
                    if (zI || objS == j48Var) {
                        objS = new qo(context, 23);
                        qc5Var.o0(objS);
                    }
                    ha8Var = (ha8) qr7.m(objArrCopyOf, z9aVar, null, (ma5) objS, qc5Var, 0, 4);
                    BootstrapData bootstrapData = (BootstrapData) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchBootstrapData());
                    StytchTheme stytchTheme = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    if (rootAppState3.getDeeplinkTokenPair() != null) {
                        currentRoute = Routes.DeeplinkParser.INSTANCE;
                    } else {
                        currentRoute = rootAppState3.getCurrentRoute();
                        if (currentRoute == null) {
                            currentRoute = Routes.Loading.INSTANCE;
                        }
                    }
                    Route route = currentRoute;
                    DeepLinkParserScreenViewModel deepLinkParserScreenViewModel = (DeepLinkParserScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, DeepLinkParserScreenViewModel.class);
                    DiscoveryScreenViewModel discoveryScreenViewModel = (DiscoveryScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, DiscoveryScreenViewModel.class);
                    EmailConfirmationScreenViewModel emailConfirmationScreenViewModel = (EmailConfirmationScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, EmailConfirmationScreenViewModel.class);
                    EmailMethodSelectionScreenViewModel emailMethodSelectionScreenViewModel = (EmailMethodSelectionScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, EmailMethodSelectionScreenViewModel.class);
                    EmailOTPEntryScreenViewModel emailOTPEntryScreenViewModel = (EmailOTPEntryScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, EmailOTPEntryScreenViewModel.class);
                    ErrorScreenViewModel errorScreenViewModel = (ErrorScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, ErrorScreenViewModel.class);
                    MainScreenViewModel mainScreenViewModel = (MainScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, MainScreenViewModel.class);
                    MFAEnrollmentSelectionScreenViewModel mFAEnrollmentSelectionScreenViewModel = (MFAEnrollmentSelectionScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, MFAEnrollmentSelectionScreenViewModel.class);
                    PasswordAuthenticateScreenViewModel passwordAuthenticateScreenViewModel = (PasswordAuthenticateScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, PasswordAuthenticateScreenViewModel.class);
                    PasswordForgotScreenViewModel passwordForgotScreenViewModel = (PasswordForgotScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, PasswordForgotScreenViewModel.class);
                    PasswordResetScreenViewModel passwordResetScreenViewModel = (PasswordResetScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, PasswordResetScreenViewModel.class);
                    PasswordSetNewScreenViewModel passwordSetNewScreenViewModel = (PasswordSetNewScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, PasswordSetNewScreenViewModel.class);
                    RecoveryCodesEntryScreenViewModel recoveryCodesEntryScreenViewModel = (RecoveryCodesEntryScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, RecoveryCodesEntryScreenViewModel.class);
                    RecoveryCodesSaveScreenViewModel recoveryCodesSaveScreenViewModel = (RecoveryCodesSaveScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, RecoveryCodesSaveScreenViewModel.class);
                    SMSOTPEnrollmentScreenViewModel sMSOTPEnrollmentScreenViewModel = (SMSOTPEnrollmentScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, SMSOTPEnrollmentScreenViewModel.class);
                    SMSOTPEntryScreenViewModel sMSOTPEntryScreenViewModel = (SMSOTPEntryScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, SMSOTPEntryScreenViewModel.class);
                    SSODiscoveryEmailScreenViewModel sSODiscoveryEmailScreenViewModel = (SSODiscoveryEmailScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, SSODiscoveryEmailScreenViewModel.class);
                    SSODiscoveryFallbackScreenViewModel sSODiscoveryFallbackScreenViewModel = (SSODiscoveryFallbackScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, SSODiscoveryFallbackScreenViewModel.class);
                    SSODiscoveryMenuScreenViewModel sSODiscoveryMenuScreenViewModel = (SSODiscoveryMenuScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, SSODiscoveryMenuScreenViewModel.class);
                    TOTPEnrollmentScreenViewModel tOTPEnrollmentScreenViewModel = (TOTPEnrollmentScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, TOTPEnrollmentScreenViewModel.class);
                    TOTPEntryScreenViewModel tOTPEntryScreenViewModel = (TOTPEntryScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, TOTPEntryScreenViewModel.class);
                    Route currentRoute2 = rootAppState3.getCurrentRoute();
                    qc5Var.e0(-492438991);
                    zI2 = qc5Var.i(rootAppState3) | qc5Var.i(ha8Var);
                    objS2 = qc5Var.S();
                    if (zI2 || objS2 == j48Var) {
                        objS2 = new StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$1$1(rootAppState3, ha8Var, null);
                        qc5Var.o0(objS2);
                    }
                    qc5Var.q(false);
                    xze.f((bb5) objS2, qc5Var, currentRoute2);
                    etb.a(ojf.i(modifier3.e(m8b.c), ojf.g(qc5Var)), null, tcf.b(((StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme())).getBackgroundColor()), 0L, 0.0f, xse.k(1906641118, new AnonymousClass2(rootAppState3, bootstrapData, ha8Var, route, stytchTheme, deepLinkParserScreenViewModel, discoveryScreenViewModel, emailConfirmationScreenViewModel, emailMethodSelectionScreenViewModel, emailOTPEntryScreenViewModel, errorScreenViewModel, mainScreenViewModel, mFAEnrollmentSelectionScreenViewModel, passwordAuthenticateScreenViewModel, passwordForgotScreenViewModel, passwordResetScreenViewModel, passwordSetNewScreenViewModel, recoveryCodesEntryScreenViewModel, recoveryCodesSaveScreenViewModel, sMSOTPEnrollmentScreenViewModel, sMSOTPEntryScreenViewModel, sSODiscoveryEmailScreenViewModel, sSODiscoveryFallbackScreenViewModel, sSODiscoveryMenuScreenViewModel, tOTPEnrollmentScreenViewModel, tOTPEntryScreenViewModel, function3), qc5Var), qc5Var, 12582912, 122);
                    qc5Var = qc5Var;
                    rootAppState4 = rootAppState3;
                    modifier2 = modifier3;
                } else {
                    qc5Var.Y();
                    modifier3 = modifier2;
                }
                rootAppState3 = rootAppState2;
                qc5Var.r();
                context = (Context) qc5Var.k(AndroidCompositionLocals_androidKt.b);
                Object[] objArrCopyOf2 = Arrays.copyOf(new qb8[0], 0);
                z9a z9aVar2 = new z9a(nr.L1, new fi(context, 23));
                zI = qc5Var.i(context);
                objS = qc5Var.S();
                j48 j48Var2 = s43.a;
                if (zI) {
                    objS = new qo(context, 23);
                    qc5Var.o0(objS);
                } else {
                    objS = new qo(context, 23);
                    qc5Var.o0(objS);
                }
                ha8Var = (ha8) qr7.m(objArrCopyOf2, z9aVar2, null, (ma5) objS, qc5Var, 0, 4);
                BootstrapData bootstrapData2 = (BootstrapData) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchBootstrapData());
                StytchTheme stytchTheme2 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                if (rootAppState3.getDeeplinkTokenPair() != null) {
                    currentRoute = Routes.DeeplinkParser.INSTANCE;
                } else {
                    currentRoute = rootAppState3.getCurrentRoute();
                    if (currentRoute == null) {
                        currentRoute = Routes.Loading.INSTANCE;
                    }
                }
                Route route2 = currentRoute;
                DeepLinkParserScreenViewModel deepLinkParserScreenViewModel2 = (DeepLinkParserScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, DeepLinkParserScreenViewModel.class);
                DiscoveryScreenViewModel discoveryScreenViewModel2 = (DiscoveryScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, DiscoveryScreenViewModel.class);
                EmailConfirmationScreenViewModel emailConfirmationScreenViewModel2 = (EmailConfirmationScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, EmailConfirmationScreenViewModel.class);
                EmailMethodSelectionScreenViewModel emailMethodSelectionScreenViewModel2 = (EmailMethodSelectionScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, EmailMethodSelectionScreenViewModel.class);
                EmailOTPEntryScreenViewModel emailOTPEntryScreenViewModel2 = (EmailOTPEntryScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, EmailOTPEntryScreenViewModel.class);
                ErrorScreenViewModel errorScreenViewModel2 = (ErrorScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, ErrorScreenViewModel.class);
                MainScreenViewModel mainScreenViewModel2 = (MainScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, MainScreenViewModel.class);
                MFAEnrollmentSelectionScreenViewModel mFAEnrollmentSelectionScreenViewModel2 = (MFAEnrollmentSelectionScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, MFAEnrollmentSelectionScreenViewModel.class);
                PasswordAuthenticateScreenViewModel passwordAuthenticateScreenViewModel2 = (PasswordAuthenticateScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, PasswordAuthenticateScreenViewModel.class);
                PasswordForgotScreenViewModel passwordForgotScreenViewModel2 = (PasswordForgotScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, PasswordForgotScreenViewModel.class);
                PasswordResetScreenViewModel passwordResetScreenViewModel2 = (PasswordResetScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, PasswordResetScreenViewModel.class);
                PasswordSetNewScreenViewModel passwordSetNewScreenViewModel2 = (PasswordSetNewScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, PasswordSetNewScreenViewModel.class);
                RecoveryCodesEntryScreenViewModel recoveryCodesEntryScreenViewModel2 = (RecoveryCodesEntryScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, RecoveryCodesEntryScreenViewModel.class);
                RecoveryCodesSaveScreenViewModel recoveryCodesSaveScreenViewModel2 = (RecoveryCodesSaveScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, RecoveryCodesSaveScreenViewModel.class);
                SMSOTPEnrollmentScreenViewModel sMSOTPEnrollmentScreenViewModel2 = (SMSOTPEnrollmentScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, SMSOTPEnrollmentScreenViewModel.class);
                SMSOTPEntryScreenViewModel sMSOTPEntryScreenViewModel2 = (SMSOTPEntryScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, SMSOTPEntryScreenViewModel.class);
                SSODiscoveryEmailScreenViewModel sSODiscoveryEmailScreenViewModel2 = (SSODiscoveryEmailScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, SSODiscoveryEmailScreenViewModel.class);
                SSODiscoveryFallbackScreenViewModel sSODiscoveryFallbackScreenViewModel2 = (SSODiscoveryFallbackScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, SSODiscoveryFallbackScreenViewModel.class);
                SSODiscoveryMenuScreenViewModel sSODiscoveryMenuScreenViewModel2 = (SSODiscoveryMenuScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, SSODiscoveryMenuScreenViewModel.class);
                TOTPEnrollmentScreenViewModel tOTPEnrollmentScreenViewModel2 = (TOTPEnrollmentScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, TOTPEnrollmentScreenViewModel.class);
                TOTPEntryScreenViewModel tOTPEntryScreenViewModel2 = (TOTPEntryScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, TOTPEntryScreenViewModel.class);
                Route currentRoute3 = rootAppState3.getCurrentRoute();
                qc5Var.e0(-492438991);
                zI2 = qc5Var.i(rootAppState3) | qc5Var.i(ha8Var);
                objS2 = qc5Var.S();
                if (zI2) {
                    objS2 = new StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$1$1(rootAppState3, ha8Var, null);
                    qc5Var.o0(objS2);
                } else {
                    objS2 = new StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$1$1(rootAppState3, ha8Var, null);
                    qc5Var.o0(objS2);
                }
                qc5Var.q(false);
                xze.f((bb5) objS2, qc5Var, currentRoute3);
                etb.a(ojf.i(modifier3.e(m8b.c), ojf.g(qc5Var)), null, tcf.b(((StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme())).getBackgroundColor()), 0L, 0.0f, xse.k(1906641118, new AnonymousClass2(rootAppState3, bootstrapData2, ha8Var, route2, stytchTheme2, deepLinkParserScreenViewModel2, discoveryScreenViewModel2, emailConfirmationScreenViewModel2, emailMethodSelectionScreenViewModel2, emailOTPEntryScreenViewModel2, errorScreenViewModel2, mainScreenViewModel2, mFAEnrollmentSelectionScreenViewModel2, passwordAuthenticateScreenViewModel2, passwordForgotScreenViewModel2, passwordResetScreenViewModel2, passwordSetNewScreenViewModel2, recoveryCodesEntryScreenViewModel2, recoveryCodesSaveScreenViewModel2, sMSOTPEnrollmentScreenViewModel2, sMSOTPEntryScreenViewModel2, sSODiscoveryEmailScreenViewModel2, sSODiscoveryFallbackScreenViewModel2, sSODiscoveryMenuScreenViewModel2, tOTPEnrollmentScreenViewModel2, tOTPEntryScreenViewModel2, function3), qc5Var), qc5Var, 12582912, 122);
                qc5Var = qc5Var;
                rootAppState4 = rootAppState3;
                modifier2 = modifier3;
            } else {
                qc5Var.Y();
                rootAppState4 = rootAppState2;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new ph(modifier2, function1, rootAppState4, function2, i, i2);
            }
        }
        i3 |= 48;
        function3 = function1;
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                rootAppState2 = rootAppState;
                if (qc5Var.i(rootAppState2)) {
                }
                i3 |= i6;
            } else {
                rootAppState2 = rootAppState;
            }
            i3 |= i6;
        } else {
            rootAppState2 = rootAppState;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if (qc5Var.i(function2)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        }
        if ((i3 & 1171) == 1170) {
            qc5Var.a0();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 4) != 0) {
                    rootAppState3 = new RootAppState(null, null, false, null, 15, null);
                } else {
                    rootAppState3 = rootAppState2;
                }
            } else {
                if (i5 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 4) != 0) {
                    rootAppState3 = new RootAppState(null, null, false, null, 15, null);
                } else {
                    rootAppState3 = rootAppState2;
                }
            }
            qc5Var.r();
            context = (Context) qc5Var.k(AndroidCompositionLocals_androidKt.b);
            Object[] objArrCopyOf3 = Arrays.copyOf(new qb8[0], 0);
            z9a z9aVar3 = new z9a(nr.L1, new fi(context, 23));
            zI = qc5Var.i(context);
            objS = qc5Var.S();
            j48 j48Var3 = s43.a;
            if (zI) {
                objS = new qo(context, 23);
                qc5Var.o0(objS);
            } else {
                objS = new qo(context, 23);
                qc5Var.o0(objS);
            }
            ha8Var = (ha8) qr7.m(objArrCopyOf3, z9aVar3, null, (ma5) objS, qc5Var, 0, 4);
            BootstrapData bootstrapData3 = (BootstrapData) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchBootstrapData());
            StytchTheme stytchTheme3 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            if (rootAppState3.getDeeplinkTokenPair() != null) {
                currentRoute = Routes.DeeplinkParser.INSTANCE;
            } else {
                currentRoute = rootAppState3.getCurrentRoute();
                if (currentRoute == null) {
                    currentRoute = Routes.Loading.INSTANCE;
                }
            }
            Route route3 = currentRoute;
            DeepLinkParserScreenViewModel deepLinkParserScreenViewModel3 = (DeepLinkParserScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, DeepLinkParserScreenViewModel.class);
            DiscoveryScreenViewModel discoveryScreenViewModel3 = (DiscoveryScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, DiscoveryScreenViewModel.class);
            EmailConfirmationScreenViewModel emailConfirmationScreenViewModel3 = (EmailConfirmationScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, EmailConfirmationScreenViewModel.class);
            EmailMethodSelectionScreenViewModel emailMethodSelectionScreenViewModel3 = (EmailMethodSelectionScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, EmailMethodSelectionScreenViewModel.class);
            EmailOTPEntryScreenViewModel emailOTPEntryScreenViewModel3 = (EmailOTPEntryScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, EmailOTPEntryScreenViewModel.class);
            ErrorScreenViewModel errorScreenViewModel3 = (ErrorScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, ErrorScreenViewModel.class);
            MainScreenViewModel mainScreenViewModel3 = (MainScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, MainScreenViewModel.class);
            MFAEnrollmentSelectionScreenViewModel mFAEnrollmentSelectionScreenViewModel3 = (MFAEnrollmentSelectionScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, MFAEnrollmentSelectionScreenViewModel.class);
            PasswordAuthenticateScreenViewModel passwordAuthenticateScreenViewModel3 = (PasswordAuthenticateScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, PasswordAuthenticateScreenViewModel.class);
            PasswordForgotScreenViewModel passwordForgotScreenViewModel3 = (PasswordForgotScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, PasswordForgotScreenViewModel.class);
            PasswordResetScreenViewModel passwordResetScreenViewModel3 = (PasswordResetScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, PasswordResetScreenViewModel.class);
            PasswordSetNewScreenViewModel passwordSetNewScreenViewModel3 = (PasswordSetNewScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, PasswordSetNewScreenViewModel.class);
            RecoveryCodesEntryScreenViewModel recoveryCodesEntryScreenViewModel3 = (RecoveryCodesEntryScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, RecoveryCodesEntryScreenViewModel.class);
            RecoveryCodesSaveScreenViewModel recoveryCodesSaveScreenViewModel3 = (RecoveryCodesSaveScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, RecoveryCodesSaveScreenViewModel.class);
            SMSOTPEnrollmentScreenViewModel sMSOTPEnrollmentScreenViewModel3 = (SMSOTPEnrollmentScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, SMSOTPEnrollmentScreenViewModel.class);
            SMSOTPEntryScreenViewModel sMSOTPEntryScreenViewModel3 = (SMSOTPEntryScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, SMSOTPEntryScreenViewModel.class);
            SSODiscoveryEmailScreenViewModel sSODiscoveryEmailScreenViewModel3 = (SSODiscoveryEmailScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, SSODiscoveryEmailScreenViewModel.class);
            SSODiscoveryFallbackScreenViewModel sSODiscoveryFallbackScreenViewModel3 = (SSODiscoveryFallbackScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, SSODiscoveryFallbackScreenViewModel.class);
            SSODiscoveryMenuScreenViewModel sSODiscoveryMenuScreenViewModel3 = (SSODiscoveryMenuScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, SSODiscoveryMenuScreenViewModel.class);
            TOTPEnrollmentScreenViewModel tOTPEnrollmentScreenViewModel3 = (TOTPEnrollmentScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, TOTPEnrollmentScreenViewModel.class);
            TOTPEntryScreenViewModel tOTPEntryScreenViewModel3 = (TOTPEntryScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, TOTPEntryScreenViewModel.class);
            Route currentRoute4 = rootAppState3.getCurrentRoute();
            qc5Var.e0(-492438991);
            zI2 = qc5Var.i(rootAppState3) | qc5Var.i(ha8Var);
            objS2 = qc5Var.S();
            if (zI2) {
                objS2 = new StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$1$1(rootAppState3, ha8Var, null);
                qc5Var.o0(objS2);
            } else {
                objS2 = new StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$1$1(rootAppState3, ha8Var, null);
                qc5Var.o0(objS2);
            }
            qc5Var.q(false);
            xze.f((bb5) objS2, qc5Var, currentRoute4);
            etb.a(ojf.i(modifier3.e(m8b.c), ojf.g(qc5Var)), null, tcf.b(((StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme())).getBackgroundColor()), 0L, 0.0f, xse.k(1906641118, new AnonymousClass2(rootAppState3, bootstrapData3, ha8Var, route3, stytchTheme3, deepLinkParserScreenViewModel3, discoveryScreenViewModel3, emailConfirmationScreenViewModel3, emailMethodSelectionScreenViewModel3, emailOTPEntryScreenViewModel3, errorScreenViewModel3, mainScreenViewModel3, mFAEnrollmentSelectionScreenViewModel3, passwordAuthenticateScreenViewModel3, passwordForgotScreenViewModel3, passwordResetScreenViewModel3, passwordSetNewScreenViewModel3, recoveryCodesEntryScreenViewModel3, recoveryCodesSaveScreenViewModel3, sMSOTPEnrollmentScreenViewModel3, sMSOTPEntryScreenViewModel3, sSODiscoveryEmailScreenViewModel3, sSODiscoveryFallbackScreenViewModel3, sSODiscoveryMenuScreenViewModel3, tOTPEnrollmentScreenViewModel3, tOTPEntryScreenViewModel3, function3), qc5Var), qc5Var, 12582912, 122);
            qc5Var = qc5Var;
            rootAppState4 = rootAppState3;
            modifier2 = modifier3;
        } else {
            qc5Var.a0();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 4) != 0) {
                    rootAppState3 = new RootAppState(null, null, false, null, 15, null);
                } else {
                    rootAppState3 = rootAppState2;
                }
            } else {
                if (i5 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 4) != 0) {
                    rootAppState3 = new RootAppState(null, null, false, null, 15, null);
                } else {
                    rootAppState3 = rootAppState2;
                }
            }
            qc5Var.r();
            context = (Context) qc5Var.k(AndroidCompositionLocals_androidKt.b);
            Object[] objArrCopyOf4 = Arrays.copyOf(new qb8[0], 0);
            z9a z9aVar4 = new z9a(nr.L1, new fi(context, 23));
            zI = qc5Var.i(context);
            objS = qc5Var.S();
            j48 j48Var4 = s43.a;
            if (zI) {
                objS = new qo(context, 23);
                qc5Var.o0(objS);
            } else {
                objS = new qo(context, 23);
                qc5Var.o0(objS);
            }
            ha8Var = (ha8) qr7.m(objArrCopyOf4, z9aVar4, null, (ma5) objS, qc5Var, 0, 4);
            BootstrapData bootstrapData4 = (BootstrapData) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchBootstrapData());
            StytchTheme stytchTheme4 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            if (rootAppState3.getDeeplinkTokenPair() != null) {
                currentRoute = Routes.DeeplinkParser.INSTANCE;
            } else {
                currentRoute = rootAppState3.getCurrentRoute();
                if (currentRoute == null) {
                    currentRoute = Routes.Loading.INSTANCE;
                }
            }
            Route route4 = currentRoute;
            DeepLinkParserScreenViewModel deepLinkParserScreenViewModel4 = (DeepLinkParserScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, DeepLinkParserScreenViewModel.class);
            DiscoveryScreenViewModel discoveryScreenViewModel4 = (DiscoveryScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, DiscoveryScreenViewModel.class);
            EmailConfirmationScreenViewModel emailConfirmationScreenViewModel4 = (EmailConfirmationScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, EmailConfirmationScreenViewModel.class);
            EmailMethodSelectionScreenViewModel emailMethodSelectionScreenViewModel4 = (EmailMethodSelectionScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, EmailMethodSelectionScreenViewModel.class);
            EmailOTPEntryScreenViewModel emailOTPEntryScreenViewModel4 = (EmailOTPEntryScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, EmailOTPEntryScreenViewModel.class);
            ErrorScreenViewModel errorScreenViewModel4 = (ErrorScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, ErrorScreenViewModel.class);
            MainScreenViewModel mainScreenViewModel4 = (MainScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, MainScreenViewModel.class);
            MFAEnrollmentSelectionScreenViewModel mFAEnrollmentSelectionScreenViewModel4 = (MFAEnrollmentSelectionScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, MFAEnrollmentSelectionScreenViewModel.class);
            PasswordAuthenticateScreenViewModel passwordAuthenticateScreenViewModel4 = (PasswordAuthenticateScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, PasswordAuthenticateScreenViewModel.class);
            PasswordForgotScreenViewModel passwordForgotScreenViewModel4 = (PasswordForgotScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, PasswordForgotScreenViewModel.class);
            PasswordResetScreenViewModel passwordResetScreenViewModel4 = (PasswordResetScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, PasswordResetScreenViewModel.class);
            PasswordSetNewScreenViewModel passwordSetNewScreenViewModel4 = (PasswordSetNewScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, PasswordSetNewScreenViewModel.class);
            RecoveryCodesEntryScreenViewModel recoveryCodesEntryScreenViewModel4 = (RecoveryCodesEntryScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, RecoveryCodesEntryScreenViewModel.class);
            RecoveryCodesSaveScreenViewModel recoveryCodesSaveScreenViewModel4 = (RecoveryCodesSaveScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, RecoveryCodesSaveScreenViewModel.class);
            SMSOTPEnrollmentScreenViewModel sMSOTPEnrollmentScreenViewModel4 = (SMSOTPEnrollmentScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, SMSOTPEnrollmentScreenViewModel.class);
            SMSOTPEntryScreenViewModel sMSOTPEntryScreenViewModel4 = (SMSOTPEntryScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, SMSOTPEntryScreenViewModel.class);
            SSODiscoveryEmailScreenViewModel sSODiscoveryEmailScreenViewModel4 = (SSODiscoveryEmailScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, SSODiscoveryEmailScreenViewModel.class);
            SSODiscoveryFallbackScreenViewModel sSODiscoveryFallbackScreenViewModel4 = (SSODiscoveryFallbackScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, SSODiscoveryFallbackScreenViewModel.class);
            SSODiscoveryMenuScreenViewModel sSODiscoveryMenuScreenViewModel4 = (SSODiscoveryMenuScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, SSODiscoveryMenuScreenViewModel.class);
            TOTPEnrollmentScreenViewModel tOTPEnrollmentScreenViewModel4 = (TOTPEnrollmentScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, TOTPEnrollmentScreenViewModel.class);
            TOTPEntryScreenViewModel tOTPEntryScreenViewModel4 = (TOTPEntryScreenViewModel) StytchB2BAuthenticationApp$createViewModelHelper(function2, TOTPEntryScreenViewModel.class);
            Route currentRoute5 = rootAppState3.getCurrentRoute();
            qc5Var.e0(-492438991);
            zI2 = qc5Var.i(rootAppState3) | qc5Var.i(ha8Var);
            objS2 = qc5Var.S();
            if (zI2) {
                objS2 = new StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$1$1(rootAppState3, ha8Var, null);
                qc5Var.o0(objS2);
            } else {
                objS2 = new StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$1$1(rootAppState3, ha8Var, null);
                qc5Var.o0(objS2);
            }
            qc5Var.q(false);
            xze.f((bb5) objS2, qc5Var, currentRoute5);
            etb.a(ojf.i(modifier3.e(m8b.c), ojf.g(qc5Var)), null, tcf.b(((StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme())).getBackgroundColor()), 0L, 0.0f, xse.k(1906641118, new AnonymousClass2(rootAppState3, bootstrapData4, ha8Var, route4, stytchTheme4, deepLinkParserScreenViewModel4, discoveryScreenViewModel4, emailConfirmationScreenViewModel4, emailMethodSelectionScreenViewModel4, emailOTPEntryScreenViewModel4, errorScreenViewModel4, mainScreenViewModel4, mFAEnrollmentSelectionScreenViewModel4, passwordAuthenticateScreenViewModel4, passwordForgotScreenViewModel4, passwordResetScreenViewModel4, passwordSetNewScreenViewModel4, recoveryCodesEntryScreenViewModel4, recoveryCodesSaveScreenViewModel4, sMSOTPEnrollmentScreenViewModel4, sMSOTPEntryScreenViewModel4, sSODiscoveryEmailScreenViewModel4, sSODiscoveryFallbackScreenViewModel4, sSODiscoveryMenuScreenViewModel4, tOTPEnrollmentScreenViewModel4, tOTPEntryScreenViewModel4, function3), qc5Var), qc5Var, 12582912, 122);
            qc5Var = qc5Var;
            rootAppState4 = rootAppState3;
            modifier2 = modifier3;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new ph(modifier2, function1, rootAppState4, function2, i, i2);
        }
    }

    private static final <T extends etc> T StytchB2BAuthenticationApp$createViewModelHelper(Function1 function1, Class<T> cls) {
        cls.getClass();
        Object objInvoke = function1.invoke(cls);
        objInvoke.getClass();
        return (T) objInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic StytchB2BAuthenticationApp$lambda$1(Modifier modifier, Function1 function1, RootAppState rootAppState, Function1 function2, int i, int i2, Composer composer, int i3) {
        StytchB2BAuthenticationApp(modifier, function1, rootAppState, function2, composer, bc3.h(i | 1), i2);
        return iic.a;
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class AnonymousClass2 implements bb5 {
        final /* synthetic */ BootstrapData $bootstrapData;
        final /* synthetic */ DeepLinkParserScreenViewModel $deepLinkViewModel;
        final /* synthetic */ DiscoveryScreenViewModel $discoveryViewModel;
        final /* synthetic */ Function1 $dispatch;
        final /* synthetic */ EmailConfirmationScreenViewModel $emailConfirmationScreenViewModel;
        final /* synthetic */ EmailMethodSelectionScreenViewModel $emailMethodSelectionViewModel;
        final /* synthetic */ EmailOTPEntryScreenViewModel $emailOTPEntryViewModel;
        final /* synthetic */ ErrorScreenViewModel $errorViewModel;
        final /* synthetic */ MainScreenViewModel $mainViewModel;
        final /* synthetic */ MFAEnrollmentSelectionScreenViewModel $mfaEnrollmentViewModel;
        final /* synthetic */ ha8 $navController;
        final /* synthetic */ PasswordAuthenticateScreenViewModel $passwordAuthenticateViewModel;
        final /* synthetic */ PasswordForgotScreenViewModel $passwordForgotViewModel;
        final /* synthetic */ PasswordResetScreenViewModel $passwordResetViewModel;
        final /* synthetic */ PasswordSetNewScreenViewModel $passwordSetNewViewModel;
        final /* synthetic */ RecoveryCodesEntryScreenViewModel $recoveryCodesEntryViewModel;
        final /* synthetic */ RecoveryCodesSaveScreenViewModel $recoveryCodesSaveViewModel;
        final /* synthetic */ RootAppState $rootAppState;
        final /* synthetic */ SMSOTPEnrollmentScreenViewModel $smsOTPEnrollmentViewModel;
        final /* synthetic */ SMSOTPEntryScreenViewModel $smsOTPEntryViewModel;
        final /* synthetic */ SSODiscoveryEmailScreenViewModel $ssoDiscoveryEmailViewModel;
        final /* synthetic */ SSODiscoveryFallbackScreenViewModel $ssoDiscoveryFallbackViewModel;
        final /* synthetic */ SSODiscoveryMenuScreenViewModel $ssoDiscoveryMenuViewModel;
        final /* synthetic */ Route $startDestination;
        final /* synthetic */ StytchTheme $theme;
        final /* synthetic */ TOTPEnrollmentScreenViewModel $totpEnrollmentViewModel;
        final /* synthetic */ TOTPEntryScreenViewModel $totpEntryViewModel;

        public AnonymousClass2(RootAppState rootAppState, BootstrapData bootstrapData, ha8 ha8Var, Route route, StytchTheme stytchTheme, DeepLinkParserScreenViewModel deepLinkParserScreenViewModel, DiscoveryScreenViewModel discoveryScreenViewModel, EmailConfirmationScreenViewModel emailConfirmationScreenViewModel, EmailMethodSelectionScreenViewModel emailMethodSelectionScreenViewModel, EmailOTPEntryScreenViewModel emailOTPEntryScreenViewModel, ErrorScreenViewModel errorScreenViewModel, MainScreenViewModel mainScreenViewModel, MFAEnrollmentSelectionScreenViewModel mFAEnrollmentSelectionScreenViewModel, PasswordAuthenticateScreenViewModel passwordAuthenticateScreenViewModel, PasswordForgotScreenViewModel passwordForgotScreenViewModel, PasswordResetScreenViewModel passwordResetScreenViewModel, PasswordSetNewScreenViewModel passwordSetNewScreenViewModel, RecoveryCodesEntryScreenViewModel recoveryCodesEntryScreenViewModel, RecoveryCodesSaveScreenViewModel recoveryCodesSaveScreenViewModel, SMSOTPEnrollmentScreenViewModel sMSOTPEnrollmentScreenViewModel, SMSOTPEntryScreenViewModel sMSOTPEntryScreenViewModel, SSODiscoveryEmailScreenViewModel sSODiscoveryEmailScreenViewModel, SSODiscoveryFallbackScreenViewModel sSODiscoveryFallbackScreenViewModel, SSODiscoveryMenuScreenViewModel sSODiscoveryMenuScreenViewModel, TOTPEnrollmentScreenViewModel tOTPEnrollmentScreenViewModel, TOTPEntryScreenViewModel tOTPEntryScreenViewModel, Function1 function1) {
            this.$rootAppState = rootAppState;
            this.$bootstrapData = bootstrapData;
            this.$navController = ha8Var;
            this.$startDestination = route;
            this.$theme = stytchTheme;
            this.$deepLinkViewModel = deepLinkParserScreenViewModel;
            this.$discoveryViewModel = discoveryScreenViewModel;
            this.$emailConfirmationScreenViewModel = emailConfirmationScreenViewModel;
            this.$emailMethodSelectionViewModel = emailMethodSelectionScreenViewModel;
            this.$emailOTPEntryViewModel = emailOTPEntryScreenViewModel;
            this.$errorViewModel = errorScreenViewModel;
            this.$mainViewModel = mainScreenViewModel;
            this.$mfaEnrollmentViewModel = mFAEnrollmentSelectionScreenViewModel;
            this.$passwordAuthenticateViewModel = passwordAuthenticateScreenViewModel;
            this.$passwordForgotViewModel = passwordForgotScreenViewModel;
            this.$passwordResetViewModel = passwordResetScreenViewModel;
            this.$passwordSetNewViewModel = passwordSetNewScreenViewModel;
            this.$recoveryCodesEntryViewModel = recoveryCodesEntryScreenViewModel;
            this.$recoveryCodesSaveViewModel = recoveryCodesSaveScreenViewModel;
            this.$smsOTPEnrollmentViewModel = sMSOTPEnrollmentScreenViewModel;
            this.$smsOTPEntryViewModel = sMSOTPEntryScreenViewModel;
            this.$ssoDiscoveryEmailViewModel = sSODiscoveryEmailScreenViewModel;
            this.$ssoDiscoveryFallbackViewModel = sSODiscoveryFallbackScreenViewModel;
            this.$ssoDiscoveryMenuViewModel = sSODiscoveryMenuScreenViewModel;
            this.$totpEnrollmentViewModel = tOTPEnrollmentScreenViewModel;
            this.$totpEntryViewModel = tOTPEntryScreenViewModel;
            this.$dispatch = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final iic invoke$lambda$9$lambda$7$lambda$1$lambda$0(final StytchTheme stytchTheme, final DeepLinkParserScreenViewModel deepLinkParserScreenViewModel, final RootAppState rootAppState, final DiscoveryScreenViewModel discoveryScreenViewModel, final EmailConfirmationScreenViewModel emailConfirmationScreenViewModel, final EmailMethodSelectionScreenViewModel emailMethodSelectionScreenViewModel, final EmailOTPEntryScreenViewModel emailOTPEntryScreenViewModel, final ErrorScreenViewModel errorScreenViewModel, final MainScreenViewModel mainScreenViewModel, final MFAEnrollmentSelectionScreenViewModel mFAEnrollmentSelectionScreenViewModel, final PasswordAuthenticateScreenViewModel passwordAuthenticateScreenViewModel, final PasswordForgotScreenViewModel passwordForgotScreenViewModel, final PasswordResetScreenViewModel passwordResetScreenViewModel, final PasswordSetNewScreenViewModel passwordSetNewScreenViewModel, final RecoveryCodesEntryScreenViewModel recoveryCodesEntryScreenViewModel, final RecoveryCodesSaveScreenViewModel recoveryCodesSaveScreenViewModel, final SMSOTPEnrollmentScreenViewModel sMSOTPEnrollmentScreenViewModel, final SMSOTPEntryScreenViewModel sMSOTPEntryScreenViewModel, final SSODiscoveryEmailScreenViewModel sSODiscoveryEmailScreenViewModel, final SSODiscoveryFallbackScreenViewModel sSODiscoveryFallbackScreenViewModel, final SSODiscoveryMenuScreenViewModel sSODiscoveryMenuScreenViewModel, final TOTPEnrollmentScreenViewModel tOTPEnrollmentScreenViewModel, final TOTPEntryScreenViewModel tOTPEntryScreenViewModel, fa8 fa8Var) {
            fa8Var.getClass();
            z23 z23Var = new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$1
                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    uz4 uz4Var = m8b.c;
                    ds0 ds0Var = mm5.B1;
                    StytchTheme stytchTheme2 = stytchTheme;
                    iw2 iw2VarA = hw2.a(kjd.e, ds0Var, composer, 54);
                    int iB = cjf.b(composer);
                    qc5 qc5Var = (qc5) composer;
                    gx8 gx8VarM = qc5Var.m();
                    Modifier modifierF = gjf.f(composer, uz4Var);
                    m43.r.getClass();
                    f63 f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    bjf.j(l43.f, composer, iw2VarA);
                    bjf.j(l43.e, composer, gx8VarM);
                    nr nrVar = l43.g;
                    if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB))) {
                        hh3.v(iB, qc5Var, iB, nrVar);
                    }
                    bjf.j(l43.d, composer, modifierF);
                    LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme2.getPrimaryTextColor()), composer, 0);
                    qc5Var.q(true);
                }

                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }
            }, true, 961330617);
            vb8 vb8Var = fa8Var.h;
            vb8Var.getClass();
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.Loading.class), z23Var));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.DeeplinkParser.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$2
                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    DeepLinkParserScreenKt.DeepLinkParserScreen(deepLinkParserScreenViewModel, rootAppState.getDeeplinkTokenPair(), composer, 0, 0);
                }

                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }
            }, true, -728738448)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.Discovery.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$3
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    DiscoveryScreenKt.DiscoveryScreen(discoveryScreenViewModel, composer, 0);
                }
            }, true, -960001167)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.EmailConfirmation.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$4
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    EmailConfirmationScreenKt.EmailConfirmationScreen(EmailConfirmationScreenRoute.EmailConfirmation.INSTANCE, emailConfirmationScreenViewModel, composer, 6);
                }
            }, true, -1191263886)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.EmailMethodSelection.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$5
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    EmailMethodSelectionScreenKt.EmailMethodSelectionScreen(emailMethodSelectionScreenViewModel, composer, 0);
                }
            }, true, -1422526605)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.EmailOTPEntry.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$6
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    EmailOTPEntryScreenKt.EmailOTPEntryScreen(emailOTPEntryScreenViewModel, composer, 0);
                }
            }, true, -1653789324)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.Error.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$7
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    ErrorScreenKt.ErrorScreen(errorScreenViewModel, composer, 0);
                }
            }, true, -1885052043)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.Main.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$8
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    MainScreenKt.MainScreen(mainScreenViewModel, composer, 0);
                }
            }, true, -2116314762)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.MFAEnrollmentSelection.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$9
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    MFAEnrollmentSelectionKt.MFAEnrollmentSelectionScreen(mFAEnrollmentSelectionScreenViewModel, composer, 0);
                }
            }, true, 1947389815)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.PasswordAuthenticate.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$10
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    PasswordAuthenticateScreenKt.PasswordAuthenticateScreen(passwordAuthenticateScreenViewModel, composer, 0);
                }
            }, true, 1716127096)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.PasswordForgot.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$11
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    PasswordForgotScreenKt.PasswordForgotScreen(passwordForgotScreenViewModel, composer, 0);
                }
            }, true, 558736582)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.PasswordReset.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$12
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    PasswordResetScreenKt.PasswordResetScreen(passwordResetScreenViewModel, composer, 0);
                }
            }, true, 327473863)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.PasswordResetVerifyConfirmation.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$13
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    EmailConfirmationScreenKt.EmailConfirmationScreen(EmailConfirmationScreenRoute.PasswordResetVerifyConfirmation.INSTANCE, emailConfirmationScreenViewModel, composer, 6);
                }
            }, true, 96211144)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.PasswordSetNew.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$14
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    PasswordSetNewScreenKt.PasswordSetNewScreen(passwordSetNewScreenViewModel, composer, 0);
                }
            }, true, -135051575)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.PasswordSetNewConfirmation.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$15
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    EmailConfirmationScreenKt.EmailConfirmationScreen(EmailConfirmationScreenRoute.PasswordSetNewConfirmation.INSTANCE, emailConfirmationScreenViewModel, composer, 6);
                }
            }, true, -366314294)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.RecoveryCodeEntry.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$16
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    RecoveryCodesEntryScreenKt.RecoveryCodesEntryScreen(recoveryCodesEntryScreenViewModel, composer, 0);
                }
            }, true, -597577013)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.RecoveryCodeSave.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$17
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    RecoveryCodesSaveScreenKt.RecoveryCodesSaveScreen(recoveryCodesSaveScreenViewModel, composer, 0);
                }
            }, true, -828839732)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.SMSOTPEnrollment.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$18
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    SMSOTPEnrollmentScreenKt.SMSOTPEnrollmentScreen(sMSOTPEnrollmentScreenViewModel, composer, 0);
                }
            }, true, -1060102451)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.SMSOTPEntry.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$19
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    SMSOTPEntryScreenKt.SMSOTPEntryScreen(sMSOTPEntryScreenViewModel, composer, 0);
                }
            }, true, -1291365170)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.SSODiscoveryEmail.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$20
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    SSODiscoveryEmailScreenKt.SSODiscoveryEmailScreen(sSODiscoveryEmailScreenViewModel, composer, 0);
                }
            }, true, -1522627889)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.SSODiscoveryFallback.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$21
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    SSODiscoveryFallbackScreenKt.SSODiscoveryFallbackScreen(sSODiscoveryFallbackScreenViewModel, composer, 0);
                }
            }, true, 1979526885)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.SSODiscoveryMenu.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$22
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    SSODiscoveryMenuScreenKt.SSODiscoveryMenuScreen(sSODiscoveryMenuScreenViewModel, composer, 0);
                }
            }, true, 1748264166)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.Success.class), ComposableSingletons$StytchB2BAuthenticationAppKt.INSTANCE.m41getLambda1$sdk_release()));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.TOTPEnrollment.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$23
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    TOTPEnrollmentScreenKt.TOTPEnrollmentScreen(tOTPEnrollmentScreenViewModel, composer, 0);
                }
            }, true, 1285738728)));
            fa8Var.d(new z33((y33) vb8Var.b(zlf.b(y33.class)), yo9.a(Routes.TOTPEntry.class), new z23(new db5() { // from class: com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$2$1$1$1$1$24
                @Override // defpackage.db5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((ws) obj, (n98) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return iic.a;
                }

                public final void invoke(ws wsVar, n98 n98Var, Composer composer, int i) {
                    wsVar.getClass();
                    n98Var.getClass();
                    TOTPEntryScreenKt.TOTPEntryScreen(tOTPEntryScreenViewModel, composer, 0);
                }
            }, true, 1054476009)));
            return iic.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final iic invoke$lambda$9$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(Function1 function1) {
            function1.invoke(new SetGenericError(null, null, null, 4, null));
            return iic.a;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0113  */
        /* JADX WARN: Code duplicated, block: B:23:0x0117  */
        /* JADX WARN: Code duplicated, block: B:28:0x0132  */
        /* JADX WARN: Code duplicated, block: B:34:0x01f8  */
        /* JADX WARN: Code duplicated, block: B:37:0x0245  */
        /* JADX WARN: Code duplicated, block: B:38:0x0247  */
        /* JADX WARN: Code duplicated, block: B:40:0x0253  */
        /* JADX WARN: Code duplicated, block: B:41:0x0256  */
        /* JADX WARN: Code duplicated, block: B:44:0x0275  */
        /* JADX WARN: Code duplicated, block: B:47:0x0282  */
        /* JADX WARN: Code duplicated, block: B:48:0x0284  */
        /* JADX WARN: Code duplicated, block: B:51:0x0298  */
        /* JADX WARN: Code duplicated, block: B:56:0x02c6  */
        /* JADX WARN: Code duplicated, block: B:58:0x02fd  */
        /* JADX WARN: Code duplicated, block: B:60:0x0305  */
        /* JADX WARN: Code duplicated, block: B:65:0x0323  */
        /* JADX WARN: Code duplicated, block: B:71:0x0364  */
        /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
        public final void invoke(Composer composer, int i) {
            EmailMethodSelectionScreenViewModel emailMethodSelectionScreenViewModel;
            nr nrVar;
            es0 es0Var;
            int iB;
            final EmailMethodSelectionScreenViewModel emailMethodSelectionScreenViewModel2;
            boolean zI;
            Object objS;
            final RootAppState rootAppState;
            Composer composer2;
            ErrorDetails errorDetails;
            Integer errorMessageId;
            boolean z;
            String strH;
            String str;
            boolean zG;
            Object objS2;
            boolean z2;
            int iB2;
            if ((i & 3) == 2) {
                qc5 qc5Var = (qc5) composer;
                if (qc5Var.G()) {
                    qc5Var.Y();
                    return;
                }
            }
            r08 r08Var = r08.b;
            Modifier modifierK = xbf.k(r08Var, 0.0f, 64.0f, 0.0f, 0.0f);
            uz4 uz4Var = m8b.c;
            Modifier modifierE = modifierK.e(uz4Var);
            BootstrapData bootstrapData = this.$bootstrapData;
            ha8 ha8Var = this.$navController;
            Route route = this.$startDestination;
            final StytchTheme stytchTheme = this.$theme;
            final DeepLinkParserScreenViewModel deepLinkParserScreenViewModel = this.$deepLinkViewModel;
            RootAppState rootAppState2 = this.$rootAppState;
            final DiscoveryScreenViewModel discoveryScreenViewModel = this.$discoveryViewModel;
            final EmailConfirmationScreenViewModel emailConfirmationScreenViewModel = this.$emailConfirmationScreenViewModel;
            EmailMethodSelectionScreenViewModel emailMethodSelectionScreenViewModel3 = this.$emailMethodSelectionViewModel;
            final EmailOTPEntryScreenViewModel emailOTPEntryScreenViewModel = this.$emailOTPEntryViewModel;
            final ErrorScreenViewModel errorScreenViewModel = this.$errorViewModel;
            final MainScreenViewModel mainScreenViewModel = this.$mainViewModel;
            final MFAEnrollmentSelectionScreenViewModel mFAEnrollmentSelectionScreenViewModel = this.$mfaEnrollmentViewModel;
            final PasswordAuthenticateScreenViewModel passwordAuthenticateScreenViewModel = this.$passwordAuthenticateViewModel;
            final PasswordForgotScreenViewModel passwordForgotScreenViewModel = this.$passwordForgotViewModel;
            final PasswordResetScreenViewModel passwordResetScreenViewModel = this.$passwordResetViewModel;
            final PasswordSetNewScreenViewModel passwordSetNewScreenViewModel = this.$passwordSetNewViewModel;
            final RecoveryCodesEntryScreenViewModel recoveryCodesEntryScreenViewModel = this.$recoveryCodesEntryViewModel;
            final RecoveryCodesSaveScreenViewModel recoveryCodesSaveScreenViewModel = this.$recoveryCodesSaveViewModel;
            final SMSOTPEnrollmentScreenViewModel sMSOTPEnrollmentScreenViewModel = this.$smsOTPEnrollmentViewModel;
            final SMSOTPEntryScreenViewModel sMSOTPEntryScreenViewModel = this.$smsOTPEntryViewModel;
            final SSODiscoveryEmailScreenViewModel sSODiscoveryEmailScreenViewModel = this.$ssoDiscoveryEmailViewModel;
            final SSODiscoveryFallbackScreenViewModel sSODiscoveryFallbackScreenViewModel = this.$ssoDiscoveryFallbackViewModel;
            final SSODiscoveryMenuScreenViewModel sSODiscoveryMenuScreenViewModel = this.$ssoDiscoveryMenuViewModel;
            final TOTPEnrollmentScreenViewModel tOTPEnrollmentScreenViewModel = this.$totpEnrollmentViewModel;
            final TOTPEntryScreenViewModel tOTPEntryScreenViewModel = this.$totpEntryViewModel;
            final Function1 function1 = this.$dispatch;
            iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, composer, 0);
            int iB3 = cjf.b(composer);
            qc5 qc5Var2 = (qc5) composer;
            gx8 gx8VarM = qc5Var2.m();
            Modifier modifierF = gjf.f(composer, modifierE);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var2.i0();
            if (qc5Var2.S) {
                qc5Var2.l(f63Var);
            } else {
                qc5Var2.r0();
            }
            nr nrVar2 = l43.f;
            bjf.j(nrVar2, composer, iw2VarA);
            nr nrVar3 = l43.e;
            bjf.j(nrVar3, composer, gx8VarM);
            nr nrVar4 = l43.g;
            if (!qc5Var2.S) {
                emailMethodSelectionScreenViewModel = emailMethodSelectionScreenViewModel3;
                if (!rg6.d(qc5Var2.S(), Integer.valueOf(iB3))) {
                }
                nrVar = l43.d;
                bjf.j(nrVar, composer, modifierF);
                Modifier modifierI = xbf.i(uz4Var.e(new bx6(1.0f, true)), 32.0f, 0.0f);
                es0Var = mm5.Z;
                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer, 0);
                iB = cjf.b(composer);
                gx8 gx8VarM2 = qc5Var2.m();
                Modifier modifierF2 = gjf.f(composer, modifierI);
                qc5Var2.i0();
                if (qc5Var2.S) {
                    qc5Var2.l(f63Var);
                } else {
                    qc5Var2.r0();
                }
                bjf.j(nrVar2, composer, z1aVarA);
                bjf.j(nrVar3, composer, gx8VarM2);
                if (qc5Var2.S || !rg6.d(qc5Var2.S(), Integer.valueOf(iB))) {
                    hh3.v(iB, qc5Var2, iB, nrVar4);
                }
                bjf.j(nrVar, composer, modifierF2);
                qc5Var2.e0(-913711074);
                boolean zI2 = qc5Var2.i(stytchTheme) | qc5Var2.i(deepLinkParserScreenViewModel) | qc5Var2.i(rootAppState2) | qc5Var2.i(discoveryScreenViewModel) | qc5Var2.i(emailConfirmationScreenViewModel);
                emailMethodSelectionScreenViewModel2 = emailMethodSelectionScreenViewModel;
                zI = zI2 | qc5Var2.i(emailMethodSelectionScreenViewModel2) | qc5Var2.i(emailOTPEntryScreenViewModel) | qc5Var2.i(errorScreenViewModel) | qc5Var2.i(mainScreenViewModel) | qc5Var2.i(mFAEnrollmentSelectionScreenViewModel) | qc5Var2.i(passwordAuthenticateScreenViewModel) | qc5Var2.i(passwordForgotScreenViewModel) | qc5Var2.i(passwordResetScreenViewModel) | qc5Var2.i(passwordSetNewScreenViewModel) | qc5Var2.i(recoveryCodesEntryScreenViewModel) | qc5Var2.i(recoveryCodesSaveScreenViewModel) | qc5Var2.i(sMSOTPEnrollmentScreenViewModel) | qc5Var2.i(sMSOTPEntryScreenViewModel) | qc5Var2.i(sSODiscoveryEmailScreenViewModel) | qc5Var2.i(sSODiscoveryFallbackScreenViewModel) | qc5Var2.i(sSODiscoveryMenuScreenViewModel) | qc5Var2.i(tOTPEnrollmentScreenViewModel) | qc5Var2.i(tOTPEntryScreenViewModel);
                objS = qc5Var2.S();
                j48 j48Var = s43.a;
                if (!zI || objS == j48Var) {
                    rootAppState = rootAppState2;
                    objS = new Function1() { // from class: com.stytch.sdk.ui.b2b.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return StytchB2BAuthenticationAppKt.AnonymousClass2.invoke$lambda$9$lambda$7$lambda$1$lambda$0(stytchTheme, deepLinkParserScreenViewModel, rootAppState, discoveryScreenViewModel, emailConfirmationScreenViewModel, emailMethodSelectionScreenViewModel2, emailOTPEntryScreenViewModel, errorScreenViewModel, mainScreenViewModel, mFAEnrollmentSelectionScreenViewModel, passwordAuthenticateScreenViewModel, passwordForgotScreenViewModel, passwordResetScreenViewModel, passwordSetNewScreenViewModel, recoveryCodesEntryScreenViewModel, recoveryCodesSaveScreenViewModel, sMSOTPEnrollmentScreenViewModel, sMSOTPEntryScreenViewModel, sSODiscoveryEmailScreenViewModel, sSODiscoveryFallbackScreenViewModel, sSODiscoveryMenuScreenViewModel, tOTPEnrollmentScreenViewModel, tOTPEntryScreenViewModel, (fa8) obj);
                        }
                    };
                    qc5Var2.o0(objS);
                } else {
                    rootAppState = rootAppState2;
                }
                qc5Var2.q(false);
                mlf.b(ha8Var, route, null, null, null, null, null, null, null, (Function1) objS, composer, 0);
                composer2 = composer;
                errorDetails = rootAppState.getErrorDetails();
                qc5Var2.e0(-913556946);
                if (errorDetails == null) {
                    z2 = false;
                } else {
                    errorMessageId = errorDetails.getErrorMessageId();
                    qc5Var2.e0(-913553983);
                    if (errorMessageId == null) {
                        strH = null;
                        z = false;
                    } else {
                        int iIntValue = errorMessageId.intValue();
                        z = false;
                        String[] strArr = (String[]) errorDetails.getArguments().toArray(new String[0]);
                        strH = j5f.h(iIntValue, Arrays.copyOf(strArr, strArr.length), composer2);
                    }
                    qc5Var2.q(z);
                    if (strH == null) {
                        strH = errorDetails.getErrorText();
                    }
                    str = strH;
                    qc5Var2.e0(-913547447);
                    if (str == null) {
                        z2 = false;
                    } else {
                        qc5Var2.e0(-1251323335);
                        zG = qc5Var2.g(function1);
                        objS2 = qc5Var2.S();
                        if (zG || objS2 == j48Var) {
                            objS2 = new ma5() { // from class: com.stytch.sdk.ui.b2b.c
                                @Override // defpackage.ma5
                                public final Object invoke() {
                                    return StytchB2BAuthenticationAppKt.AnonymousClass2.invoke$lambda$9$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(function1);
                                }
                            };
                            qc5Var2.o0(objS2);
                        }
                        z2 = false;
                        qc5Var2.q(false);
                        FormFieldStatusKt.m112FormFieldStatusUvT535Q(null, true, str, 0, (ma5) objS2, composer2, 48, 9);
                    }
                    qc5Var2.q(z2);
                }
                qc5Var2.q(z2);
                qc5Var2.q(true);
                qc5Var2.e0(1797814871);
                if (!bootstrapData.getDisableSDKWatermark()) {
                    Modifier modifierI2 = xbf.i(dmd.b(m8b.d(r08Var, 1.0f), tcf.c(255, 255, 255, 128), cjf.a), 0.0f, 8.0f);
                    z1a z1aVarA2 = y1a.a(kjd.e, es0Var, composer2, 6);
                    iB2 = cjf.b(composer2);
                    gx8 gx8VarM3 = qc5Var2.m();
                    Modifier modifierF3 = gjf.f(composer2, modifierI2);
                    qc5Var2.i0();
                    if (qc5Var2.S) {
                        qc5Var2.l(f63Var);
                    } else {
                        qc5Var2.r0();
                    }
                    bjf.j(nrVar2, composer2, z1aVarA2);
                    bjf.j(nrVar3, composer2, gx8VarM3);
                    if (qc5Var2.S || !rg6.d(qc5Var2.S(), Integer.valueOf(iB2))) {
                        hh3.v(iB2, qc5Var2, iB2, nrVar4);
                    }
                    bjf.j(nrVar, composer2, modifierF3);
                    xse.a(pof.d(composer2, R.drawable.powered_by_stytch), j5f.i(composer2, R.string.stytch_watermark_text), m8b.f(r08Var, 19.0f), null, null, 0.0f, null, composer, 384, 120);
                    composer2 = composer;
                    qc5Var2.q(true);
                }
                qc5Var2.q(false);
                qc5Var2.q(true);
                if (this.$rootAppState.isLoading()) {
                    LoadingDialogKt.LoadingDialog(composer2, 0);
                }
            }
            emailMethodSelectionScreenViewModel = emailMethodSelectionScreenViewModel3;
            hh3.v(iB3, qc5Var2, iB3, nrVar4);
            nrVar = l43.d;
            bjf.j(nrVar, composer, modifierF);
            Modifier modifierI3 = xbf.i(uz4Var.e(new bx6(1.0f, true)), 32.0f, 0.0f);
            es0Var = mm5.Z;
            z1a z1aVarA3 = y1a.a(kjd.a, es0Var, composer, 0);
            iB = cjf.b(composer);
            gx8 gx8VarM4 = qc5Var2.m();
            Modifier modifierF4 = gjf.f(composer, modifierI3);
            qc5Var2.i0();
            if (qc5Var2.S) {
                qc5Var2.l(f63Var);
            } else {
                qc5Var2.r0();
            }
            bjf.j(nrVar2, composer, z1aVarA3);
            bjf.j(nrVar3, composer, gx8VarM4);
            if (qc5Var2.S) {
                hh3.v(iB, qc5Var2, iB, nrVar4);
            } else {
                hh3.v(iB, qc5Var2, iB, nrVar4);
            }
            bjf.j(nrVar, composer, modifierF4);
            qc5Var2.e0(-913711074);
            boolean zI3 = qc5Var2.i(stytchTheme) | qc5Var2.i(deepLinkParserScreenViewModel) | qc5Var2.i(rootAppState2) | qc5Var2.i(discoveryScreenViewModel) | qc5Var2.i(emailConfirmationScreenViewModel);
            emailMethodSelectionScreenViewModel2 = emailMethodSelectionScreenViewModel;
            zI = zI3 | qc5Var2.i(emailMethodSelectionScreenViewModel2) | qc5Var2.i(emailOTPEntryScreenViewModel) | qc5Var2.i(errorScreenViewModel) | qc5Var2.i(mainScreenViewModel) | qc5Var2.i(mFAEnrollmentSelectionScreenViewModel) | qc5Var2.i(passwordAuthenticateScreenViewModel) | qc5Var2.i(passwordForgotScreenViewModel) | qc5Var2.i(passwordResetScreenViewModel) | qc5Var2.i(passwordSetNewScreenViewModel) | qc5Var2.i(recoveryCodesEntryScreenViewModel) | qc5Var2.i(recoveryCodesSaveScreenViewModel) | qc5Var2.i(sMSOTPEnrollmentScreenViewModel) | qc5Var2.i(sMSOTPEntryScreenViewModel) | qc5Var2.i(sSODiscoveryEmailScreenViewModel) | qc5Var2.i(sSODiscoveryFallbackScreenViewModel) | qc5Var2.i(sSODiscoveryMenuScreenViewModel) | qc5Var2.i(tOTPEnrollmentScreenViewModel) | qc5Var2.i(tOTPEntryScreenViewModel);
            objS = qc5Var2.S();
            j48 j48Var2 = s43.a;
            if (zI) {
                rootAppState = rootAppState2;
                objS = new Function1() { // from class: com.stytch.sdk.ui.b2b.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return StytchB2BAuthenticationAppKt.AnonymousClass2.invoke$lambda$9$lambda$7$lambda$1$lambda$0(stytchTheme, deepLinkParserScreenViewModel, rootAppState, discoveryScreenViewModel, emailConfirmationScreenViewModel, emailMethodSelectionScreenViewModel2, emailOTPEntryScreenViewModel, errorScreenViewModel, mainScreenViewModel, mFAEnrollmentSelectionScreenViewModel, passwordAuthenticateScreenViewModel, passwordForgotScreenViewModel, passwordResetScreenViewModel, passwordSetNewScreenViewModel, recoveryCodesEntryScreenViewModel, recoveryCodesSaveScreenViewModel, sMSOTPEnrollmentScreenViewModel, sMSOTPEntryScreenViewModel, sSODiscoveryEmailScreenViewModel, sSODiscoveryFallbackScreenViewModel, sSODiscoveryMenuScreenViewModel, tOTPEnrollmentScreenViewModel, tOTPEntryScreenViewModel, (fa8) obj);
                    }
                };
                qc5Var2.o0(objS);
            } else {
                rootAppState = rootAppState2;
                objS = new Function1() { // from class: com.stytch.sdk.ui.b2b.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return StytchB2BAuthenticationAppKt.AnonymousClass2.invoke$lambda$9$lambda$7$lambda$1$lambda$0(stytchTheme, deepLinkParserScreenViewModel, rootAppState, discoveryScreenViewModel, emailConfirmationScreenViewModel, emailMethodSelectionScreenViewModel2, emailOTPEntryScreenViewModel, errorScreenViewModel, mainScreenViewModel, mFAEnrollmentSelectionScreenViewModel, passwordAuthenticateScreenViewModel, passwordForgotScreenViewModel, passwordResetScreenViewModel, passwordSetNewScreenViewModel, recoveryCodesEntryScreenViewModel, recoveryCodesSaveScreenViewModel, sMSOTPEnrollmentScreenViewModel, sMSOTPEntryScreenViewModel, sSODiscoveryEmailScreenViewModel, sSODiscoveryFallbackScreenViewModel, sSODiscoveryMenuScreenViewModel, tOTPEnrollmentScreenViewModel, tOTPEntryScreenViewModel, (fa8) obj);
                    }
                };
                qc5Var2.o0(objS);
            }
            qc5Var2.q(false);
            mlf.b(ha8Var, route, null, null, null, null, null, null, null, (Function1) objS, composer, 0);
            composer2 = composer;
            errorDetails = rootAppState.getErrorDetails();
            qc5Var2.e0(-913556946);
            if (errorDetails == null) {
                z2 = false;
            } else {
                errorMessageId = errorDetails.getErrorMessageId();
                qc5Var2.e0(-913553983);
                if (errorMessageId == null) {
                    strH = null;
                    z = false;
                } else {
                    int iIntValue2 = errorMessageId.intValue();
                    z = false;
                    String[] strArr2 = (String[]) errorDetails.getArguments().toArray(new String[0]);
                    strH = j5f.h(iIntValue2, Arrays.copyOf(strArr2, strArr2.length), composer2);
                }
                qc5Var2.q(z);
                if (strH == null) {
                    strH = errorDetails.getErrorText();
                }
                str = strH;
                qc5Var2.e0(-913547447);
                if (str == null) {
                    z2 = false;
                } else {
                    qc5Var2.e0(-1251323335);
                    zG = qc5Var2.g(function1);
                    objS2 = qc5Var2.S();
                    if (zG) {
                        objS2 = new ma5() { // from class: com.stytch.sdk.ui.b2b.c
                            @Override // defpackage.ma5
                            public final Object invoke() {
                                return StytchB2BAuthenticationAppKt.AnonymousClass2.invoke$lambda$9$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(function1);
                            }
                        };
                        qc5Var2.o0(objS2);
                    } else {
                        objS2 = new ma5() { // from class: com.stytch.sdk.ui.b2b.c
                            @Override // defpackage.ma5
                            public final Object invoke() {
                                return StytchB2BAuthenticationAppKt.AnonymousClass2.invoke$lambda$9$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(function1);
                            }
                        };
                        qc5Var2.o0(objS2);
                    }
                    z2 = false;
                    qc5Var2.q(false);
                    FormFieldStatusKt.m112FormFieldStatusUvT535Q(null, true, str, 0, (ma5) objS2, composer2, 48, 9);
                }
                qc5Var2.q(z2);
            }
            qc5Var2.q(z2);
            qc5Var2.q(true);
            qc5Var2.e0(1797814871);
            if (!bootstrapData.getDisableSDKWatermark()) {
                Modifier modifierI4 = xbf.i(dmd.b(m8b.d(r08Var, 1.0f), tcf.c(255, 255, 255, 128), cjf.a), 0.0f, 8.0f);
                z1a z1aVarA4 = y1a.a(kjd.e, es0Var, composer2, 6);
                iB2 = cjf.b(composer2);
                gx8 gx8VarM5 = qc5Var2.m();
                Modifier modifierF5 = gjf.f(composer2, modifierI4);
                qc5Var2.i0();
                if (qc5Var2.S) {
                    qc5Var2.l(f63Var);
                } else {
                    qc5Var2.r0();
                }
                bjf.j(nrVar2, composer2, z1aVarA4);
                bjf.j(nrVar3, composer2, gx8VarM5);
                if (qc5Var2.S) {
                    hh3.v(iB2, qc5Var2, iB2, nrVar4);
                } else {
                    hh3.v(iB2, qc5Var2, iB2, nrVar4);
                }
                bjf.j(nrVar, composer2, modifierF5);
                xse.a(pof.d(composer2, R.drawable.powered_by_stytch), j5f.i(composer2, R.string.stytch_watermark_text), m8b.f(r08Var, 19.0f), null, null, 0.0f, null, composer, 384, 120);
                composer2 = composer;
                qc5Var2.q(true);
            }
            qc5Var2.q(false);
            qc5Var2.q(true);
            if (this.$rootAppState.isLoading()) {
                LoadingDialogKt.LoadingDialog(composer2, 0);
            }
        }

        @Override // defpackage.bb5
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Composer) obj, ((Number) obj2).intValue());
            return iic.a;
        }
    }
}
