package com.stytch.sdk.ui.b2c.screens;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.Composer;
import com.stytch.sdk.ui.b2c.AuthenticationActivity;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.b2c.data.OTPMethods;
import com.stytch.sdk.ui.b2c.data.PasswordResetDetails;
import com.stytch.sdk.ui.b2c.data.PasswordResetType;
import com.stytch.sdk.ui.b2c.data.StytchProduct;
import com.stytch.sdk.ui.b2c.data.StytchProductConfig;
import com.stytch.sdk.ui.b2c.screens.PasswordResetSentScreen;
import com.stytch.sdk.ui.b2c.screens.PasswordResetSentScreenViewModel;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import defpackage.bb5;
import defpackage.etc;
import defpackage.ge6;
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
import defpackage.rg6;
import defpackage.s43;
import defpackage.se7;
import defpackage.ub8;
import defpackage.ul5;
import defpackage.xp6;
import defpackage.xze;
import defpackage.y68;
import defpackage.yo9;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class PasswordResetSentScreen extends hp implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<PasswordResetSentScreen> CREATOR = new Creator();
    private final PasswordResetDetails details;

    public PasswordResetSentScreen(PasswordResetDetails passwordResetDetails) {
        passwordResetDetails.getClass();
        this.details = passwordResetDetails;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic Content$lambda$5$lambda$4(PasswordResetSentScreenViewModel passwordResetSentScreenViewModel, PasswordResetSentScreen passwordResetSentScreen) {
        PasswordResetSentScreenViewModel.onResendPasswordResetStart$default(passwordResetSentScreenViewModel, passwordResetSentScreen.details.getParameters(), null, 2, null);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic Content$lambda$7$lambda$6(PasswordResetSentScreenViewModel passwordResetSentScreenViewModel, PasswordResetSentScreen passwordResetSentScreen, StytchProductConfig stytchProductConfig) {
        PasswordResetSentScreenViewModel.sendEML$default(passwordResetSentScreenViewModel, passwordResetSentScreen.details.getParameters().getEmail(), stytchProductConfig.getEmailMagicLinksOptions(), stytchProductConfig.getLocale(), null, 8, null);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic Content$lambda$9$lambda$8(PasswordResetSentScreenViewModel passwordResetSentScreenViewModel, PasswordResetSentScreen passwordResetSentScreen, StytchProductConfig stytchProductConfig) {
        PasswordResetSentScreenViewModel.sendEmailOTP$default(passwordResetSentScreenViewModel, passwordResetSentScreen.details.getParameters().getEmail(), stytchProductConfig.getOtpOptions(), stytchProductConfig.getLocale(), null, 8, null);
        return iic.a;
    }

    public static /* synthetic */ PasswordResetSentScreen copy$default(PasswordResetSentScreen passwordResetSentScreen, PasswordResetDetails passwordResetDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            passwordResetDetails = passwordResetSentScreen.details;
        }
        return passwordResetSentScreen.copy(passwordResetDetails);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x019d  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d3  */
    @Override // defpackage.hp
    public void Content(Composer composer, int i) {
        ApplicationUIState applicationUIState;
        boolean z;
        boolean zI;
        boolean z2;
        Object obj;
        boolean zI2;
        Object obj2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.e0(1463522363);
        pb8 pb8Var = (pb8) ub8.c(ub8.a, qc5Var);
        final StytchProductConfig stytchProductConfig = (StytchProductConfig) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchProductConfig());
        Object objK = qc5Var.k(se7.a);
        objK.getClass();
        ktc ktcVarFactory = PasswordResetSentScreenViewModel.Companion.factory(((AuthenticationActivity) objK).getSavedStateHandle$sdk_release());
        qc5Var.f0(1729797275);
        ptc ptcVarA = og7.a(qc5Var);
        if (ptcVarA == null) {
            oq3.j("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            return;
        }
        etc etcVarG = jkf.G(yo9.a(PasswordResetSentScreenViewModel.class), ptcVarA, ktcVarFactory, ptcVarA instanceof ul5 ? ((ul5) ptcVarA).getDefaultViewModelCreationExtras() : qi3.b, qc5Var);
        qc5Var.q(false);
        final PasswordResetSentScreenViewModel passwordResetSentScreenViewModel = (PasswordResetSentScreenViewModel) etcVarG;
        y68 y68VarB = m0f.b(passwordResetSentScreenViewModel.getUiState(), qc5Var, 0);
        qc5Var.e0(-943647852);
        boolean zI3 = qc5Var.i(passwordResetSentScreenViewModel) | qc5Var.i(pb8Var);
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        Object obj3 = objS;
        if (zI3 || objS == j48Var) {
            PasswordResetSentScreen$Content$1$1 passwordResetSentScreen$Content$1$1 = new PasswordResetSentScreen$Content$1$1(passwordResetSentScreenViewModel, pb8Var, null);
            qc5Var.o0(passwordResetSentScreen$Content$1$1);
            obj3 = passwordResetSentScreen$Content$1$1;
        }
        qc5Var.q(false);
        xze.f((bb5) obj3, qc5Var, iic.a);
        ApplicationUIState applicationUIState2 = (ApplicationUIState) y68VarB.getValue();
        qc5Var.e0(-943636855);
        boolean zI4 = qc5Var.i(pb8Var);
        Object objS2 = qc5Var.S();
        Object obj4 = objS2;
        if (zI4 || objS2 == j48Var) {
            PasswordResetSentScreen$Content$2$1 passwordResetSentScreen$Content$2$1 = new PasswordResetSentScreen$Content$2$1(pb8Var);
            qc5Var.o0(passwordResetSentScreen$Content$2$1);
            obj4 = passwordResetSentScreen$Content$2$1;
        }
        ma5 ma5Var = (ma5) obj4;
        qc5Var.q(false);
        String email = this.details.getParameters().getEmail();
        qc5Var.e0(-943633675);
        boolean zI5 = qc5Var.i(passwordResetSentScreenViewModel);
        Object objS3 = qc5Var.S();
        Object obj5 = objS3;
        if (zI5 || objS3 == j48Var) {
            PasswordResetSentScreen$Content$3$1 passwordResetSentScreen$Content$3$1 = new PasswordResetSentScreen$Content$3$1(passwordResetSentScreenViewModel);
            qc5Var.o0(passwordResetSentScreen$Content$3$1);
            obj5 = passwordResetSentScreen$Content$3$1;
        }
        qc5Var.q(false);
        ma5 ma5Var2 = (ma5) ((xp6) obj5);
        qc5Var.e0(-943631720);
        boolean zI6 = qc5Var.i(passwordResetSentScreenViewModel);
        Object objS4 = qc5Var.S();
        Object obj6 = objS4;
        if (zI6 || objS4 == j48Var) {
            PasswordResetSentScreen$Content$4$1 passwordResetSentScreen$Content$4$1 = new PasswordResetSentScreen$Content$4$1(passwordResetSentScreenViewModel);
            qc5Var.o0(passwordResetSentScreen$Content$4$1);
            obj6 = passwordResetSentScreen$Content$4$1;
        }
        qc5Var.q(false);
        ma5 ma5Var3 = (ma5) ((xp6) obj6);
        qc5Var.e0(-943629385);
        int i2 = (i & 14) ^ 6;
        boolean zI7 = qc5Var.i(passwordResetSentScreenViewModel) | ((i2 > 4 && qc5Var.i(this)) || (i & 6) == 4);
        Object objS5 = qc5Var.S();
        Object obj7 = objS5;
        if (zI7 || objS5 == j48Var) {
            ge6 ge6Var = new ge6(23, passwordResetSentScreenViewModel, this);
            qc5Var.o0(ge6Var);
            obj7 = ge6Var;
        }
        ma5 ma5Var4 = (ma5) obj7;
        qc5Var.q(false);
        PasswordResetType resetType = this.details.getResetType();
        boolean zContains = stytchProductConfig.getProducts().contains(StytchProduct.EMAIL_MAGIC_LINKS);
        boolean z3 = stytchProductConfig.getProducts().contains(StytchProduct.OTP) && stytchProductConfig.getOtpOptions().getMethods().contains(OTPMethods.EMAIL);
        qc5Var.e0(-943616719);
        boolean zI8 = qc5Var.i(passwordResetSentScreenViewModel);
        if (i2 <= 4 || !qc5Var.i(this)) {
            applicationUIState = applicationUIState2;
            if ((i & 6) != 4) {
                z = false;
            }
            zI = z | zI8 | qc5Var.i(stytchProductConfig);
            Object objS6 = qc5Var.S();
            if (!zI || objS6 == j48Var) {
                z2 = false;
                final boolean z4 = false ? 1 : 0;
                ma5 ma5Var5 = new ma5() { // from class: yt8
                    @Override // defpackage.ma5
                    public final Object invoke() {
                        int i3 = z4;
                        StytchProductConfig stytchProductConfig2 = stytchProductConfig;
                        PasswordResetSentScreen passwordResetSentScreen = this;
                        PasswordResetSentScreenViewModel passwordResetSentScreenViewModel2 = passwordResetSentScreenViewModel;
                        switch (i3) {
                            case 0:
                                return PasswordResetSentScreen.Content$lambda$7$lambda$6(passwordResetSentScreenViewModel2, passwordResetSentScreen, stytchProductConfig2);
                            default:
                                return PasswordResetSentScreen.Content$lambda$9$lambda$8(passwordResetSentScreenViewModel2, passwordResetSentScreen, stytchProductConfig2);
                        }
                    }
                };
                qc5Var.o0(ma5Var5);
                obj = ma5Var5;
            } else {
                z2 = false;
                obj = objS6;
            }
            ma5 ma5Var6 = (ma5) obj;
            qc5Var.q(z2);
            qc5Var.e0(-943608950);
            zI2 = qc5Var.i(passwordResetSentScreenViewModel) | ((i2 <= 4 && qc5Var.i(this)) || (i & 6) == 4) | qc5Var.i(stytchProductConfig);
            Object objS7 = qc5Var.S();
            obj2 = objS7;
            if (zI2 || objS7 == j48Var) {
                final int i3 = 1;
                ma5 ma5Var7 = new ma5() { // from class: yt8
                    @Override // defpackage.ma5
                    public final Object invoke() {
                        int i4 = i3;
                        StytchProductConfig stytchProductConfig2 = stytchProductConfig;
                        PasswordResetSentScreen passwordResetSentScreen = this;
                        PasswordResetSentScreenViewModel passwordResetSentScreenViewModel2 = passwordResetSentScreenViewModel;
                        switch (i4) {
                            case 0:
                                return PasswordResetSentScreen.Content$lambda$7$lambda$6(passwordResetSentScreenViewModel2, passwordResetSentScreen, stytchProductConfig2);
                            default:
                                return PasswordResetSentScreen.Content$lambda$9$lambda$8(passwordResetSentScreenViewModel2, passwordResetSentScreen, stytchProductConfig2);
                        }
                    }
                };
                qc5Var.o0(ma5Var7);
                obj2 = ma5Var7;
            }
            qc5Var.q(false);
            PasswordResetSentScreenKt.PasswordResetSentScreenComposable(applicationUIState, ma5Var, email, ma5Var2, ma5Var3, ma5Var4, resetType, zContains, z3, ma5Var6, (ma5) obj2, qc5Var, 0, 0);
            qc5Var.q(false);
        }
        applicationUIState = applicationUIState2;
        z = true;
        zI = z | zI8 | qc5Var.i(stytchProductConfig);
        Object objS8 = qc5Var.S();
        if (zI) {
            z2 = false;
            final int z5 = false ? 1 : 0;
            ma5 ma5Var8 = new ma5() { // from class: yt8
                @Override // defpackage.ma5
                public final Object invoke() {
                    int i4 = z5;
                    StytchProductConfig stytchProductConfig2 = stytchProductConfig;
                    PasswordResetSentScreen passwordResetSentScreen = this;
                    PasswordResetSentScreenViewModel passwordResetSentScreenViewModel2 = passwordResetSentScreenViewModel;
                    switch (i4) {
                        case 0:
                            return PasswordResetSentScreen.Content$lambda$7$lambda$6(passwordResetSentScreenViewModel2, passwordResetSentScreen, stytchProductConfig2);
                        default:
                            return PasswordResetSentScreen.Content$lambda$9$lambda$8(passwordResetSentScreenViewModel2, passwordResetSentScreen, stytchProductConfig2);
                    }
                }
            };
            qc5Var.o0(ma5Var8);
            obj = ma5Var8;
        } else {
            z2 = false;
            final int z6 = false ? 1 : 0;
            ma5 ma5Var9 = new ma5() { // from class: yt8
                @Override // defpackage.ma5
                public final Object invoke() {
                    int i4 = z6;
                    StytchProductConfig stytchProductConfig2 = stytchProductConfig;
                    PasswordResetSentScreen passwordResetSentScreen = this;
                    PasswordResetSentScreenViewModel passwordResetSentScreenViewModel2 = passwordResetSentScreenViewModel;
                    switch (i4) {
                        case 0:
                            return PasswordResetSentScreen.Content$lambda$7$lambda$6(passwordResetSentScreenViewModel2, passwordResetSentScreen, stytchProductConfig2);
                        default:
                            return PasswordResetSentScreen.Content$lambda$9$lambda$8(passwordResetSentScreenViewModel2, passwordResetSentScreen, stytchProductConfig2);
                    }
                }
            };
            qc5Var.o0(ma5Var9);
            obj = ma5Var9;
        }
        ma5 ma5Var10 = (ma5) obj;
        qc5Var.q(z2);
        qc5Var.e0(-943608950);
        zI2 = qc5Var.i(passwordResetSentScreenViewModel) | ((i2 <= 4 && qc5Var.i(this)) || (i & 6) == 4) | qc5Var.i(stytchProductConfig);
        Object objS9 = qc5Var.S();
        obj2 = objS9;
        if (zI2) {
            final int i4 = 1;
            ma5 ma5Var11 = new ma5() { // from class: yt8
                @Override // defpackage.ma5
                public final Object invoke() {
                    int i5 = i4;
                    StytchProductConfig stytchProductConfig2 = stytchProductConfig;
                    PasswordResetSentScreen passwordResetSentScreen = this;
                    PasswordResetSentScreenViewModel passwordResetSentScreenViewModel2 = passwordResetSentScreenViewModel;
                    switch (i5) {
                        case 0:
                            return PasswordResetSentScreen.Content$lambda$7$lambda$6(passwordResetSentScreenViewModel2, passwordResetSentScreen, stytchProductConfig2);
                        default:
                            return PasswordResetSentScreen.Content$lambda$9$lambda$8(passwordResetSentScreenViewModel2, passwordResetSentScreen, stytchProductConfig2);
                    }
                }
            };
            qc5Var.o0(ma5Var11);
            obj2 = ma5Var11;
        } else {
            final int i5 = 1;
            ma5 ma5Var12 = new ma5() { // from class: yt8
                @Override // defpackage.ma5
                public final Object invoke() {
                    int i6 = i5;
                    StytchProductConfig stytchProductConfig2 = stytchProductConfig;
                    PasswordResetSentScreen passwordResetSentScreen = this;
                    PasswordResetSentScreenViewModel passwordResetSentScreenViewModel2 = passwordResetSentScreenViewModel;
                    switch (i6) {
                        case 0:
                            return PasswordResetSentScreen.Content$lambda$7$lambda$6(passwordResetSentScreenViewModel2, passwordResetSentScreen, stytchProductConfig2);
                        default:
                            return PasswordResetSentScreen.Content$lambda$9$lambda$8(passwordResetSentScreenViewModel2, passwordResetSentScreen, stytchProductConfig2);
                    }
                }
            };
            qc5Var.o0(ma5Var12);
            obj2 = ma5Var12;
        }
        qc5Var.q(false);
        PasswordResetSentScreenKt.PasswordResetSentScreenComposable(applicationUIState, ma5Var, email, ma5Var2, ma5Var3, ma5Var4, resetType, zContains, z3, ma5Var10, (ma5) obj2, qc5Var, 0, 0);
        qc5Var.q(false);
    }

    public final PasswordResetDetails component1() {
        return this.details;
    }

    public final PasswordResetSentScreen copy(PasswordResetDetails passwordResetDetails) {
        passwordResetDetails.getClass();
        return new PasswordResetSentScreen(passwordResetDetails);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PasswordResetSentScreen) && rg6.d(this.details, ((PasswordResetSentScreen) obj).details);
    }

    public final PasswordResetDetails getDetails() {
        return this.details;
    }

    public int hashCode() {
        return this.details.hashCode();
    }

    public String toString() {
        return "PasswordResetSentScreen(details=" + this.details + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.details.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<PasswordResetSentScreen> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PasswordResetSentScreen createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new PasswordResetSentScreen(PasswordResetDetails.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PasswordResetSentScreen[] newArray(int i) {
            return new PasswordResetSentScreen[i];
        }
    }
}
