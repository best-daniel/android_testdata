package com.stytch.sdk.ui.b2c.screens;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.Composer;
import com.stytch.sdk.ui.b2c.AuthenticationActivity;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.b2c.data.OTPDetails;
import com.stytch.sdk.ui.b2c.data.StytchProduct;
import com.stytch.sdk.ui.b2c.data.StytchProductConfig;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import defpackage.bb5;
import defpackage.ch0;
import defpackage.e86;
import defpackage.etc;
import defpackage.ge6;
import defpackage.hp;
import defpackage.iic;
import defpackage.j48;
import defpackage.jkf;
import defpackage.jl2;
import defpackage.ksb;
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
import defpackage.x21;
import defpackage.xp6;
import defpackage.xze;
import defpackage.y68;
import defpackage.yo9;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class OTPConfirmationScreen extends hp implements Parcelable {
    private final String emailAddress;
    private final boolean isReturningUser;
    private final OTPDetails resendParameters;
    public static final Parcelable.Creator<OTPConfirmationScreen> CREATOR = new Creator();
    public static final int $stable = 8;

    public OTPConfirmationScreen(OTPDetails oTPDetails, boolean z, String str) {
        oTPDetails.getClass();
        this.resendParameters = oTPDetails;
        this.isReturningUser = z;
        this.emailAddress = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic Content$lambda$5$lambda$4(OTPConfirmationScreenViewModel oTPConfirmationScreenViewModel, OTPConfirmationScreen oTPConfirmationScreen) {
        OTPConfirmationScreenViewModel.resendOTP$default(oTPConfirmationScreenViewModel, oTPConfirmationScreen.resendParameters, null, 2, null);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic Content$lambda$7$lambda$6(OTPConfirmationScreenViewModel oTPConfirmationScreenViewModel, StytchProductConfig stytchProductConfig, String str) {
        str.getClass();
        OTPConfirmationScreenViewModel.authenticateOTP$default(oTPConfirmationScreenViewModel, str, stytchProductConfig.getSessionOptions(), null, 4, null);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic Content$lambda$9$lambda$8(OTPConfirmationScreenViewModel oTPConfirmationScreenViewModel, OTPConfirmationScreen oTPConfirmationScreen, StytchProductConfig stytchProductConfig) {
        OTPConfirmationScreenViewModel.sendResetPasswordEmail$default(oTPConfirmationScreenViewModel, oTPConfirmationScreen.emailAddress, stytchProductConfig.getPasswordOptions(), stytchProductConfig.getLocale(), null, 8, null);
        return iic.a;
    }

    public static /* synthetic */ OTPConfirmationScreen copy$default(OTPConfirmationScreen oTPConfirmationScreen, OTPDetails oTPDetails, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            oTPDetails = oTPConfirmationScreen.resendParameters;
        }
        if ((i & 2) != 0) {
            z = oTPConfirmationScreen.isReturningUser;
        }
        if ((i & 4) != 0) {
            str = oTPConfirmationScreen.emailAddress;
        }
        return oTPConfirmationScreen.copy(oTPDetails, z, str);
    }

    @Override // defpackage.hp
    public void Content(Composer composer, int i) {
        String phoneNumber;
        qc5 qc5Var = (qc5) composer;
        qc5Var.e0(1108252091);
        StytchProductConfig stytchProductConfig = (StytchProductConfig) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchProductConfig());
        Object objK = qc5Var.k(se7.a);
        objK.getClass();
        AuthenticationActivity authenticationActivity = (AuthenticationActivity) objK;
        pb8 pb8Var = (pb8) ub8.c(ub8.a, qc5Var);
        OTPDetails oTPDetails = this.resendParameters;
        if (oTPDetails instanceof OTPDetails.EmailOTP) {
            phoneNumber = ((OTPDetails.EmailOTP) oTPDetails).getParameters().getEmail();
        } else if (oTPDetails instanceof OTPDetails.SmsOTP) {
            phoneNumber = ((OTPDetails.SmsOTP) oTPDetails).getParameters().getPhoneNumber();
        } else {
            if (!(oTPDetails instanceof OTPDetails.WhatsAppOTP)) {
                x21.d();
                return;
            }
            phoneNumber = ((OTPDetails.WhatsAppOTP) oTPDetails).getParameters().getPhoneNumber();
        }
        String str = phoneNumber;
        ktc ktcVarFactory = OTPConfirmationScreenViewModel.Companion.factory(authenticationActivity.getSavedStateHandle$sdk_release());
        qc5Var.f0(1729797275);
        ptc ptcVarA = og7.a(qc5Var);
        if (ptcVarA == null) {
            oq3.j("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            return;
        }
        etc etcVarG = jkf.G(yo9.a(OTPConfirmationScreenViewModel.class), ptcVarA, ktcVarFactory, ptcVarA instanceof ul5 ? ((ul5) ptcVarA).getDefaultViewModelCreationExtras() : qi3.b, qc5Var);
        qc5Var.q(false);
        OTPConfirmationScreenViewModel oTPConfirmationScreenViewModel = (OTPConfirmationScreenViewModel) etcVarG;
        y68 y68VarB = m0f.b(oTPConfirmationScreenViewModel.getUiState(), qc5Var, 0);
        qc5Var.e0(1027297552);
        int i2 = (i & 14) ^ 6;
        boolean zI = qc5Var.i(oTPConfirmationScreenViewModel) | ((i2 > 4 && qc5Var.i(this)) || (i & 6) == 4) | qc5Var.i(authenticationActivity) | qc5Var.i(pb8Var);
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        if (zI || objS == j48Var) {
            OTPConfirmationScreen$Content$1$1 oTPConfirmationScreen$Content$1$1 = new OTPConfirmationScreen$Content$1$1(oTPConfirmationScreenViewModel, this, authenticationActivity, pb8Var, null);
            qc5Var.o0(oTPConfirmationScreen$Content$1$1);
            objS = oTPConfirmationScreen$Content$1$1;
        }
        qc5Var.q(false);
        xze.f((bb5) objS, qc5Var, iic.a);
        ApplicationUIState applicationUIState = (ApplicationUIState) y68VarB.getValue();
        List<StytchProduct> products = stytchProductConfig.getProducts();
        boolean z = this.isReturningUser;
        qc5Var.e0(1027318909);
        boolean zI2 = qc5Var.i(pb8Var);
        Object objS2 = qc5Var.S();
        if (zI2 || objS2 == j48Var) {
            objS2 = new OTPConfirmationScreen$Content$2$1(pb8Var);
            qc5Var.o0(objS2);
        }
        ma5 ma5Var = (ma5) objS2;
        qc5Var.q(false);
        qc5Var.e0(1027320393);
        boolean zI3 = qc5Var.i(oTPConfirmationScreenViewModel);
        Object objS3 = qc5Var.S();
        if (zI3 || objS3 == j48Var) {
            objS3 = new OTPConfirmationScreen$Content$3$1(oTPConfirmationScreenViewModel);
            qc5Var.o0(objS3);
        }
        qc5Var.q(false);
        ma5 ma5Var2 = (ma5) ((xp6) objS3);
        qc5Var.e0(1027322348);
        boolean zI4 = qc5Var.i(oTPConfirmationScreenViewModel);
        Object objS4 = qc5Var.S();
        if (zI4 || objS4 == j48Var) {
            objS4 = new OTPConfirmationScreen$Content$4$1(oTPConfirmationScreenViewModel);
            qc5Var.o0(objS4);
        }
        qc5Var.q(false);
        ma5 ma5Var3 = (ma5) ((xp6) objS4);
        qc5Var.e0(1027324184);
        boolean zI5 = qc5Var.i(oTPConfirmationScreenViewModel) | ((i2 > 4 && qc5Var.i(this)) || (i & 6) == 4);
        Object objS5 = qc5Var.S();
        if (zI5 || objS5 == j48Var) {
            objS5 = new ge6(19, oTPConfirmationScreenViewModel, this);
            qc5Var.o0(objS5);
        }
        ma5 ma5Var4 = (ma5) objS5;
        qc5Var.q(false);
        qc5Var.e0(1027326616);
        boolean zI6 = qc5Var.i(oTPConfirmationScreenViewModel) | qc5Var.i(stytchProductConfig);
        Object objS6 = qc5Var.S();
        if (zI6 || objS6 == j48Var) {
            objS6 = new e86(25, oTPConfirmationScreenViewModel, stytchProductConfig);
            qc5Var.o0(objS6);
        }
        Function1 function1 = (Function1) objS6;
        qc5Var.q(false);
        qc5Var.e0(1027330290);
        boolean zI7 = ((i2 > 4 && qc5Var.i(this)) || (i & 6) == 4) | qc5Var.i(oTPConfirmationScreenViewModel) | qc5Var.i(stytchProductConfig);
        Object objS7 = qc5Var.S();
        if (zI7 || objS7 == j48Var) {
            objS7 = new jl2(26, oTPConfirmationScreenViewModel, this, stytchProductConfig);
            qc5Var.o0(objS7);
        }
        qc5Var.q(false);
        OTPConfirmationScreenKt.OTPConfirmationScreenComposable(applicationUIState, products, str, z, ma5Var, ma5Var2, ma5Var3, ma5Var4, function1, (ma5) objS7, qc5Var, 0);
        qc5Var.q(false);
    }

    public final OTPDetails component1() {
        return this.resendParameters;
    }

    public final boolean component2() {
        return this.isReturningUser;
    }

    public final String component3() {
        return this.emailAddress;
    }

    public final OTPConfirmationScreen copy(OTPDetails oTPDetails, boolean z, String str) {
        oTPDetails.getClass();
        return new OTPConfirmationScreen(oTPDetails, z, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OTPConfirmationScreen)) {
            return false;
        }
        OTPConfirmationScreen oTPConfirmationScreen = (OTPConfirmationScreen) obj;
        return rg6.d(this.resendParameters, oTPConfirmationScreen.resendParameters) && this.isReturningUser == oTPConfirmationScreen.isReturningUser && rg6.d(this.emailAddress, oTPConfirmationScreen.emailAddress);
    }

    public final String getEmailAddress() {
        return this.emailAddress;
    }

    public final OTPDetails getResendParameters() {
        return this.resendParameters;
    }

    public int hashCode() {
        int i = ksb.i(this.resendParameters.hashCode() * 31, 31, this.isReturningUser);
        String str = this.emailAddress;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final boolean isReturningUser() {
        return this.isReturningUser;
    }

    public String toString() {
        OTPDetails oTPDetails = this.resendParameters;
        boolean z = this.isReturningUser;
        String str = this.emailAddress;
        StringBuilder sb = new StringBuilder("OTPConfirmationScreen(resendParameters=");
        sb.append(oTPDetails);
        sb.append(", isReturningUser=");
        sb.append(z);
        sb.append(", emailAddress=");
        return ch0.l(sb, str, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.resendParameters, i);
        parcel.writeInt(this.isReturningUser ? 1 : 0);
        parcel.writeString(this.emailAddress);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<OTPConfirmationScreen> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OTPConfirmationScreen createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OTPConfirmationScreen((OTPDetails) parcel.readParcelable(OTPConfirmationScreen.class.getClassLoader()), parcel.readInt() != 0, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OTPConfirmationScreen[] newArray(int i) {
            return new OTPConfirmationScreen[i];
        }
    }

    public /* synthetic */ OTPConfirmationScreen(OTPDetails oTPDetails, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(oTPDetails, z, (i & 4) != 0 ? null : str);
    }
}
