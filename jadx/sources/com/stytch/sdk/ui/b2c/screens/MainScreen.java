package com.stytch.sdk.ui.b2c.screens;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.Composer;
import com.stytch.sdk.ui.b2c.AuthenticationActivity;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.b2c.data.OAuthProvider;
import com.stytch.sdk.ui.b2c.data.OTPOptions;
import com.stytch.sdk.ui.b2c.data.StytchProductConfig;
import com.stytch.sdk.ui.b2c.screens.MainScreen;
import com.stytch.sdk.ui.b2c.screens.MainScreenViewModel;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import defpackage.bb5;
import defpackage.etc;
import defpackage.hp;
import defpackage.iic;
import defpackage.j48;
import defpackage.jkf;
import defpackage.ktc;
import defpackage.m0f;
import defpackage.ma5;
import defpackage.og7;
import defpackage.oq3;
import defpackage.pb8;
import defpackage.ptc;
import defpackage.qc5;
import defpackage.qi3;
import defpackage.s43;
import defpackage.se7;
import defpackage.ub8;
import defpackage.ul5;
import defpackage.xp6;
import defpackage.xze;
import defpackage.y68;
import defpackage.yo9;
import defpackage.zv3;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class MainScreen extends hp implements Parcelable {
    public static final MainScreen INSTANCE = new MainScreen();
    public static final Parcelable.Creator<MainScreen> CREATOR = new Creator();
    public static final int $stable = 8;

    private MainScreen() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic Content$lambda$10$lambda$9(MainScreenViewModel mainScreenViewModel, StytchProductConfig stytchProductConfig, OTPOptions oTPOptions) {
        oTPOptions.getClass();
        MainScreenViewModel.sendWhatsAppOTP$default(mainScreenViewModel, oTPOptions, stytchProductConfig.getLocale(), null, 4, null);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic Content$lambda$2$lambda$1(MainScreenViewModel mainScreenViewModel, AuthenticationActivity authenticationActivity, OAuthProvider oAuthProvider, StytchProductConfig stytchProductConfig) {
        oAuthProvider.getClass();
        stytchProductConfig.getClass();
        MainScreenViewModel.onStartOAuthLogin$default(mainScreenViewModel, authenticationActivity, oAuthProvider, stytchProductConfig, null, 8, null);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic Content$lambda$8$lambda$7(MainScreenViewModel mainScreenViewModel, StytchProductConfig stytchProductConfig, OTPOptions oTPOptions) {
        oTPOptions.getClass();
        MainScreenViewModel.sendSmsOTP$default(mainScreenViewModel, oTPOptions, stytchProductConfig.getLocale(), null, 4, null);
        return iic.a;
    }

    @Override // defpackage.hp
    public void Content(Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.e0(-2010274239);
        pb8 pb8Var = (pb8) ub8.c(ub8.a, qc5Var);
        final StytchProductConfig stytchProductConfig = (StytchProductConfig) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchProductConfig());
        Object objK = qc5Var.k(se7.a);
        objK.getClass();
        AuthenticationActivity authenticationActivity = (AuthenticationActivity) objK;
        ktc ktcVarFactory = MainScreenViewModel.Companion.factory(authenticationActivity.getSavedStateHandle$sdk_release());
        qc5Var.f0(1729797275);
        ptc ptcVarA = og7.a(qc5Var);
        if (ptcVarA == null) {
            oq3.j("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            return;
        }
        etc etcVarG = jkf.G(yo9.a(MainScreenViewModel.class), ptcVarA, ktcVarFactory, ptcVarA instanceof ul5 ? ((ul5) ptcVarA).getDefaultViewModelCreationExtras() : qi3.b, qc5Var);
        final int i2 = 0;
        qc5Var.q(false);
        final MainScreenViewModel mainScreenViewModel = (MainScreenViewModel) etcVarG;
        y68 y68VarB = m0f.b(mainScreenViewModel.getUiState(), qc5Var, 0);
        qc5Var.e0(253750930);
        boolean zI = qc5Var.i(mainScreenViewModel) | qc5Var.i(pb8Var) | qc5Var.i(authenticationActivity);
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        if (zI || objS == j48Var) {
            objS = new MainScreen$Content$1$1(mainScreenViewModel, pb8Var, authenticationActivity, null);
            qc5Var.o0(objS);
        }
        qc5Var.q(false);
        xze.f((bb5) objS, qc5Var, iic.a);
        ApplicationUIState applicationUIState = (ApplicationUIState) y68VarB.getValue();
        qc5Var.e0(253764934);
        boolean zI2 = qc5Var.i(mainScreenViewModel) | qc5Var.i(authenticationActivity);
        Object objS2 = qc5Var.S();
        if (zI2 || objS2 == j48Var) {
            objS2 = new zv3(21, mainScreenViewModel, authenticationActivity);
            qc5Var.o0(objS2);
        }
        bb5 bb5Var = (bb5) objS2;
        qc5Var.q(false);
        qc5Var.e0(253768600);
        boolean zI3 = qc5Var.i(mainScreenViewModel);
        Object objS3 = qc5Var.S();
        if (zI3 || objS3 == j48Var) {
            objS3 = new MainScreen$Content$3$1(mainScreenViewModel);
            qc5Var.o0(objS3);
        }
        qc5Var.q(false);
        Function1 function1 = (Function1) ((xp6) objS3);
        qc5Var.e0(253770807);
        boolean zI4 = qc5Var.i(mainScreenViewModel);
        Object objS4 = qc5Var.S();
        if (zI4 || objS4 == j48Var) {
            objS4 = new MainScreen$Content$4$1(mainScreenViewModel);
            qc5Var.o0(objS4);
        }
        Function1 function2 = (Function1) objS4;
        qc5Var.q(false);
        qc5Var.e0(253772983);
        boolean zI5 = qc5Var.i(mainScreenViewModel);
        Object objS5 = qc5Var.S();
        if (zI5 || objS5 == j48Var) {
            objS5 = new MainScreen$Content$5$1(mainScreenViewModel);
            qc5Var.o0(objS5);
        }
        qc5Var.q(false);
        Function1 function3 = (Function1) ((xp6) objS5);
        qc5Var.e0(253775159);
        boolean zI6 = qc5Var.i(mainScreenViewModel);
        Object objS6 = qc5Var.S();
        if (zI6 || objS6 == j48Var) {
            objS6 = new MainScreen$Content$6$1(mainScreenViewModel);
            qc5Var.o0(objS6);
        }
        qc5Var.q(false);
        Function1 function4 = (Function1) ((xp6) objS6);
        qc5Var.e0(253777034);
        boolean zI7 = qc5Var.i(mainScreenViewModel) | qc5Var.i(stytchProductConfig);
        Object objS7 = qc5Var.S();
        if (zI7 || objS7 == j48Var) {
            objS7 = new Function1() { // from class: jn7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i3 = i2;
                    StytchProductConfig stytchProductConfig2 = stytchProductConfig;
                    MainScreenViewModel mainScreenViewModel2 = mainScreenViewModel;
                    OTPOptions oTPOptions = (OTPOptions) obj;
                    switch (i3) {
                        case 0:
                            return MainScreen.Content$lambda$8$lambda$7(mainScreenViewModel2, stytchProductConfig2, oTPOptions);
                        default:
                            return MainScreen.Content$lambda$10$lambda$9(mainScreenViewModel2, stytchProductConfig2, oTPOptions);
                    }
                }
            };
            qc5Var.o0(objS7);
        }
        Function1 function5 = (Function1) objS7;
        qc5Var.q(false);
        qc5Var.e0(253779663);
        boolean zI8 = qc5Var.i(mainScreenViewModel) | qc5Var.i(stytchProductConfig);
        Object objS8 = qc5Var.S();
        if (zI8 || objS8 == j48Var) {
            final int i3 = 1;
            objS8 = new Function1() { // from class: jn7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = i3;
                    StytchProductConfig stytchProductConfig2 = stytchProductConfig;
                    MainScreenViewModel mainScreenViewModel2 = mainScreenViewModel;
                    OTPOptions oTPOptions = (OTPOptions) obj;
                    switch (i4) {
                        case 0:
                            return MainScreen.Content$lambda$8$lambda$7(mainScreenViewModel2, stytchProductConfig2, oTPOptions);
                        default:
                            return MainScreen.Content$lambda$10$lambda$9(mainScreenViewModel2, stytchProductConfig2, oTPOptions);
                    }
                }
            };
            qc5Var.o0(objS8);
        }
        Function1 function6 = (Function1) objS8;
        qc5Var.q(false);
        qc5Var.e0(253782746);
        boolean zI9 = qc5Var.i(authenticationActivity);
        Object objS9 = qc5Var.S();
        if (zI9 || objS9 == j48Var) {
            objS9 = new MainScreen$Content$9$1(authenticationActivity);
            qc5Var.o0(objS9);
        }
        qc5Var.q(false);
        MainScreenKt.MainScreenComposable(applicationUIState, bb5Var, function1, function2, function3, function4, function5, function6, (ma5) ((xp6) objS9), mainScreenViewModel.getProductComponents(stytchProductConfig.getProducts(), authenticationActivity), mainScreenViewModel.getTabTitleOrdering(stytchProductConfig.getProducts(), stytchProductConfig.getOtpOptions().getMethods()), qc5Var, 0, 0);
        qc5Var.q(false);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(1);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<MainScreen> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MainScreen createFromParcel(Parcel parcel) {
            parcel.getClass();
            parcel.readInt();
            return MainScreen.INSTANCE;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MainScreen[] newArray(int i) {
            return new MainScreen[i];
        }
    }
}
