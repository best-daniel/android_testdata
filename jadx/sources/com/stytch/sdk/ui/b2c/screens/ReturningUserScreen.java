package com.stytch.sdk.ui.b2c.screens;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.Composer;
import com.stytch.sdk.ui.b2c.AuthenticationActivity;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.b2c.data.OTPMethods;
import com.stytch.sdk.ui.b2c.data.StytchProduct;
import com.stytch.sdk.ui.b2c.data.StytchProductConfig;
import com.stytch.sdk.ui.b2c.screens.ReturningUserScreen;
import com.stytch.sdk.ui.b2c.screens.ReturningUserScreenViewModel;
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
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ReturningUserScreen extends hp implements Parcelable {
    public static final ReturningUserScreen INSTANCE = new ReturningUserScreen();
    public static final Parcelable.Creator<ReturningUserScreen> CREATOR = new Creator();
    public static final int $stable = 8;

    private ReturningUserScreen() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic Content$lambda$11$lambda$10(ReturningUserScreenViewModel returningUserScreenViewModel, StytchProductConfig stytchProductConfig) {
        ReturningUserScreenViewModel.onForgotPasswordClicked$default(returningUserScreenViewModel, stytchProductConfig.getPasswordOptions(), stytchProductConfig.getLocale(), null, 4, null);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic Content$lambda$5$lambda$4(ReturningUserScreenViewModel returningUserScreenViewModel, StytchProductConfig stytchProductConfig) {
        ReturningUserScreenViewModel.authenticate$default(returningUserScreenViewModel, stytchProductConfig.getSessionOptions(), stytchProductConfig.getPasswordOptions(), stytchProductConfig.getLocale(), null, 8, null);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic Content$lambda$7$lambda$6(ReturningUserScreenViewModel returningUserScreenViewModel, StytchProductConfig stytchProductConfig) {
        ReturningUserScreenViewModel.sendEML$default(returningUserScreenViewModel, stytchProductConfig.getEmailMagicLinksOptions(), stytchProductConfig.getLocale(), null, 4, null);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic Content$lambda$9$lambda$8(ReturningUserScreenViewModel returningUserScreenViewModel, StytchProductConfig stytchProductConfig) {
        ReturningUserScreenViewModel.sendEmailOTP$default(returningUserScreenViewModel, stytchProductConfig.getOtpOptions(), stytchProductConfig.getLocale(), null, 4, null);
        return iic.a;
    }

    @Override // defpackage.hp
    public void Content(Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.e0(1897373403);
        final StytchProductConfig stytchProductConfig = (StytchProductConfig) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchProductConfig());
        Object objK = qc5Var.k(se7.a);
        objK.getClass();
        AuthenticationActivity authenticationActivity = (AuthenticationActivity) objK;
        pb8 pb8Var = (pb8) ub8.c(ub8.a, qc5Var);
        ktc ktcVarFactory = ReturningUserScreenViewModel.Companion.factory(authenticationActivity.getSavedStateHandle$sdk_release());
        qc5Var.f0(1729797275);
        ptc ptcVarA = og7.a(qc5Var);
        if (ptcVarA == null) {
            oq3.j("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            return;
        }
        etc etcVarG = jkf.G(yo9.a(ReturningUserScreenViewModel.class), ptcVarA, ktcVarFactory, ptcVarA instanceof ul5 ? ((ul5) ptcVarA).getDefaultViewModelCreationExtras() : qi3.b, qc5Var);
        final int i2 = 0;
        qc5Var.q(false);
        final ReturningUserScreenViewModel returningUserScreenViewModel = (ReturningUserScreenViewModel) etcVarG;
        y68 y68VarB = m0f.b(returningUserScreenViewModel.getUiState(), qc5Var, 0);
        qc5Var.e0(409572085);
        boolean zI = qc5Var.i(returningUserScreenViewModel) | qc5Var.i(authenticationActivity) | qc5Var.i(pb8Var);
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        if (zI || objS == j48Var) {
            objS = new ReturningUserScreen$Content$1$1(returningUserScreenViewModel, authenticationActivity, pb8Var, null);
            qc5Var.o0(objS);
        }
        qc5Var.q(false);
        xze.f((bb5) objS, qc5Var, iic.a);
        ApplicationUIState applicationUIState = (ApplicationUIState) y68VarB.getValue();
        boolean zContains = stytchProductConfig.getProducts().contains(StytchProduct.EMAIL_MAGIC_LINKS);
        final int i3 = 1;
        boolean z = stytchProductConfig.getProducts().contains(StytchProduct.OTP) && stytchProductConfig.getOtpOptions().getMethods().contains(OTPMethods.EMAIL);
        qc5Var.e0(409595866);
        boolean zI2 = qc5Var.i(pb8Var);
        Object objS2 = qc5Var.S();
        if (zI2 || objS2 == j48Var) {
            objS2 = new ReturningUserScreen$Content$2$1(pb8Var);
            qc5Var.o0(objS2);
        }
        ma5 ma5Var = (ma5) objS2;
        qc5Var.q(false);
        qc5Var.e0(409597548);
        boolean zI3 = qc5Var.i(returningUserScreenViewModel);
        Object objS3 = qc5Var.S();
        if (zI3 || objS3 == j48Var) {
            objS3 = new ReturningUserScreen$Content$3$1(returningUserScreenViewModel);
            qc5Var.o0(objS3);
        }
        qc5Var.q(false);
        Function1 function1 = (Function1) ((xp6) objS3);
        qc5Var.e0(409599656);
        boolean zI4 = qc5Var.i(returningUserScreenViewModel);
        Object objS4 = qc5Var.S();
        if (zI4 || objS4 == j48Var) {
            objS4 = new ReturningUserScreen$Content$4$1(returningUserScreenViewModel);
            qc5Var.o0(objS4);
        }
        qc5Var.q(false);
        Function1 function2 = (Function1) ((xp6) objS4);
        qc5Var.e0(409602148);
        boolean zI5 = qc5Var.i(returningUserScreenViewModel) | qc5Var.i(stytchProductConfig);
        Object objS5 = qc5Var.S();
        if (zI5 || objS5 == j48Var) {
            objS5 = new ma5() { // from class: dw9
                @Override // defpackage.ma5
                public final Object invoke() {
                    int i4 = i2;
                    StytchProductConfig stytchProductConfig2 = stytchProductConfig;
                    ReturningUserScreenViewModel returningUserScreenViewModel2 = returningUserScreenViewModel;
                    switch (i4) {
                        case 0:
                            return ReturningUserScreen.Content$lambda$5$lambda$4(returningUserScreenViewModel2, stytchProductConfig2);
                        case 1:
                            return ReturningUserScreen.Content$lambda$7$lambda$6(returningUserScreenViewModel2, stytchProductConfig2);
                        case 2:
                            return ReturningUserScreen.Content$lambda$9$lambda$8(returningUserScreenViewModel2, stytchProductConfig2);
                        default:
                            return ReturningUserScreen.Content$lambda$11$lambda$10(returningUserScreenViewModel2, stytchProductConfig2);
                    }
                }
            };
            qc5Var.o0(objS5);
        }
        ma5 ma5Var2 = (ma5) objS5;
        qc5Var.q(false);
        qc5Var.e0(409609693);
        boolean zI6 = qc5Var.i(returningUserScreenViewModel) | qc5Var.i(stytchProductConfig);
        Object objS6 = qc5Var.S();
        if (zI6 || objS6 == j48Var) {
            objS6 = new ma5() { // from class: dw9
                @Override // defpackage.ma5
                public final Object invoke() {
                    int i4 = i3;
                    StytchProductConfig stytchProductConfig2 = stytchProductConfig;
                    ReturningUserScreenViewModel returningUserScreenViewModel2 = returningUserScreenViewModel;
                    switch (i4) {
                        case 0:
                            return ReturningUserScreen.Content$lambda$5$lambda$4(returningUserScreenViewModel2, stytchProductConfig2);
                        case 1:
                            return ReturningUserScreen.Content$lambda$7$lambda$6(returningUserScreenViewModel2, stytchProductConfig2);
                        case 2:
                            return ReturningUserScreen.Content$lambda$9$lambda$8(returningUserScreenViewModel2, stytchProductConfig2);
                        default:
                            return ReturningUserScreen.Content$lambda$11$lambda$10(returningUserScreenViewModel2, stytchProductConfig2);
                    }
                }
            };
            qc5Var.o0(objS6);
        }
        ma5 ma5Var3 = (ma5) objS6;
        qc5Var.q(false);
        qc5Var.e0(409613206);
        boolean zI7 = qc5Var.i(returningUserScreenViewModel) | qc5Var.i(stytchProductConfig);
        Object objS7 = qc5Var.S();
        if (zI7 || objS7 == j48Var) {
            final int i4 = 2;
            objS7 = new ma5() { // from class: dw9
                @Override // defpackage.ma5
                public final Object invoke() {
                    int i5 = i4;
                    StytchProductConfig stytchProductConfig2 = stytchProductConfig;
                    ReturningUserScreenViewModel returningUserScreenViewModel2 = returningUserScreenViewModel;
                    switch (i5) {
                        case 0:
                            return ReturningUserScreen.Content$lambda$5$lambda$4(returningUserScreenViewModel2, stytchProductConfig2);
                        case 1:
                            return ReturningUserScreen.Content$lambda$7$lambda$6(returningUserScreenViewModel2, stytchProductConfig2);
                        case 2:
                            return ReturningUserScreen.Content$lambda$9$lambda$8(returningUserScreenViewModel2, stytchProductConfig2);
                        default:
                            return ReturningUserScreen.Content$lambda$11$lambda$10(returningUserScreenViewModel2, stytchProductConfig2);
                    }
                }
            };
            qc5Var.o0(objS7);
        }
        ma5 ma5Var4 = (ma5) objS7;
        qc5Var.q(false);
        qc5Var.e0(409616957);
        boolean zI8 = qc5Var.i(returningUserScreenViewModel) | qc5Var.i(stytchProductConfig);
        Object objS8 = qc5Var.S();
        if (zI8 || objS8 == j48Var) {
            final int i5 = 3;
            objS8 = new ma5() { // from class: dw9
                @Override // defpackage.ma5
                public final Object invoke() {
                    int i6 = i5;
                    StytchProductConfig stytchProductConfig2 = stytchProductConfig;
                    ReturningUserScreenViewModel returningUserScreenViewModel2 = returningUserScreenViewModel;
                    switch (i6) {
                        case 0:
                            return ReturningUserScreen.Content$lambda$5$lambda$4(returningUserScreenViewModel2, stytchProductConfig2);
                        case 1:
                            return ReturningUserScreen.Content$lambda$7$lambda$6(returningUserScreenViewModel2, stytchProductConfig2);
                        case 2:
                            return ReturningUserScreen.Content$lambda$9$lambda$8(returningUserScreenViewModel2, stytchProductConfig2);
                        default:
                            return ReturningUserScreen.Content$lambda$11$lambda$10(returningUserScreenViewModel2, stytchProductConfig2);
                    }
                }
            };
            qc5Var.o0(objS8);
        }
        qc5Var.q(false);
        ReturningUserScreenKt.ReturningUserScreenComposable(applicationUIState, zContains, z, ma5Var, function1, function2, ma5Var2, ma5Var3, ma5Var4, (ma5) objS8, qc5Var, 0);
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
    public static final class Creator implements Parcelable.Creator<ReturningUserScreen> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ReturningUserScreen createFromParcel(Parcel parcel) {
            parcel.getClass();
            parcel.readInt();
            return ReturningUserScreen.INSTANCE;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ReturningUserScreen[] newArray(int i) {
            return new ReturningUserScreen[i];
        }
    }
}
