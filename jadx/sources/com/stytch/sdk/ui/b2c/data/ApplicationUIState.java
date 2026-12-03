package com.stytch.sdk.ui.b2c.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.ui.shared.data.EmailState;
import com.stytch.sdk.ui.shared.data.PasswordState;
import com.stytch.sdk.ui.shared.data.PhoneNumberState;
import defpackage.ksb;
import defpackage.oe9;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ApplicationUIState implements Parcelable {
    public static final String SAVED_STATE_KEY = "StytchAuthApplicationUIState";
    private final EmailState emailState;
    private final String expirationTimeFormatted;
    private final GenericErrorDetails genericErrorMessage;
    private final PasswordState passwordState;
    private final PhoneNumberState phoneNumberState;
    private final boolean showBiometricRegistrationOnLogin;
    private final boolean showLoadingDialog;
    private final boolean showResendDialog;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<ApplicationUIState> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ ApplicationUIState(EmailState emailState, PasswordState passwordState, PhoneNumberState phoneNumberState, GenericErrorDetails genericErrorDetails, boolean z, boolean z2, String str, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new EmailState(null, null, null, null, null, false, false, 127, null) : emailState, (i & 2) != 0 ? new PasswordState(null, null, false, null, 0, false, null, null, 255, null) : passwordState, (i & 4) != 0 ? new PhoneNumberState(null, null, null, null, 15, null) : phoneNumberState, (i & 8) != 0 ? null : genericErrorDetails, (i & 16) != 0 ? false : z, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? "" : str, (i & 128) != 0 ? false : z3);
    }

    public static /* synthetic */ ApplicationUIState copy$default(ApplicationUIState applicationUIState, EmailState emailState, PasswordState passwordState, PhoneNumberState phoneNumberState, GenericErrorDetails genericErrorDetails, boolean z, boolean z2, String str, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            emailState = applicationUIState.emailState;
        }
        if ((i & 2) != 0) {
            passwordState = applicationUIState.passwordState;
        }
        if ((i & 4) != 0) {
            phoneNumberState = applicationUIState.phoneNumberState;
        }
        if ((i & 8) != 0) {
            genericErrorDetails = applicationUIState.genericErrorMessage;
        }
        if ((i & 16) != 0) {
            z = applicationUIState.showLoadingDialog;
        }
        if ((i & 32) != 0) {
            z2 = applicationUIState.showResendDialog;
        }
        if ((i & 64) != 0) {
            str = applicationUIState.expirationTimeFormatted;
        }
        if ((i & 128) != 0) {
            z3 = applicationUIState.showBiometricRegistrationOnLogin;
        }
        String str2 = str;
        boolean z4 = z3;
        boolean z5 = z;
        boolean z6 = z2;
        return applicationUIState.copy(emailState, passwordState, phoneNumberState, genericErrorDetails, z5, z6, str2, z4);
    }

    public final EmailState component1() {
        return this.emailState;
    }

    public final PasswordState component2() {
        return this.passwordState;
    }

    public final PhoneNumberState component3() {
        return this.phoneNumberState;
    }

    public final GenericErrorDetails component4() {
        return this.genericErrorMessage;
    }

    public final boolean component5() {
        return this.showLoadingDialog;
    }

    public final boolean component6() {
        return this.showResendDialog;
    }

    public final String component7() {
        return this.expirationTimeFormatted;
    }

    public final boolean component8() {
        return this.showBiometricRegistrationOnLogin;
    }

    public final ApplicationUIState copy(EmailState emailState, PasswordState passwordState, PhoneNumberState phoneNumberState, GenericErrorDetails genericErrorDetails, boolean z, boolean z2, String str, boolean z3) {
        emailState.getClass();
        passwordState.getClass();
        phoneNumberState.getClass();
        str.getClass();
        return new ApplicationUIState(emailState, passwordState, phoneNumberState, genericErrorDetails, z, z2, str, z3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApplicationUIState)) {
            return false;
        }
        ApplicationUIState applicationUIState = (ApplicationUIState) obj;
        return rg6.d(this.emailState, applicationUIState.emailState) && rg6.d(this.passwordState, applicationUIState.passwordState) && rg6.d(this.phoneNumberState, applicationUIState.phoneNumberState) && rg6.d(this.genericErrorMessage, applicationUIState.genericErrorMessage) && this.showLoadingDialog == applicationUIState.showLoadingDialog && this.showResendDialog == applicationUIState.showResendDialog && rg6.d(this.expirationTimeFormatted, applicationUIState.expirationTimeFormatted) && this.showBiometricRegistrationOnLogin == applicationUIState.showBiometricRegistrationOnLogin;
    }

    public final EmailState getEmailState() {
        return this.emailState;
    }

    public final String getExpirationTimeFormatted() {
        return this.expirationTimeFormatted;
    }

    public final GenericErrorDetails getGenericErrorMessage() {
        return this.genericErrorMessage;
    }

    public final PasswordState getPasswordState() {
        return this.passwordState;
    }

    public final PhoneNumberState getPhoneNumberState() {
        return this.phoneNumberState;
    }

    public final boolean getShowBiometricRegistrationOnLogin() {
        return this.showBiometricRegistrationOnLogin;
    }

    public final boolean getShowLoadingDialog() {
        return this.showLoadingDialog;
    }

    public final boolean getShowResendDialog() {
        return this.showResendDialog;
    }

    public int hashCode() {
        int iHashCode = (this.phoneNumberState.hashCode() + ((this.passwordState.hashCode() + (this.emailState.hashCode() * 31)) * 31)) * 31;
        GenericErrorDetails genericErrorDetails = this.genericErrorMessage;
        return Boolean.hashCode(this.showBiometricRegistrationOnLogin) + ksb.h(ksb.i(ksb.i((iHashCode + (genericErrorDetails == null ? 0 : genericErrorDetails.hashCode())) * 31, 31, this.showLoadingDialog), 31, this.showResendDialog), 31, this.expirationTimeFormatted);
    }

    public String toString() {
        EmailState emailState = this.emailState;
        PasswordState passwordState = this.passwordState;
        PhoneNumberState phoneNumberState = this.phoneNumberState;
        GenericErrorDetails genericErrorDetails = this.genericErrorMessage;
        boolean z = this.showLoadingDialog;
        boolean z2 = this.showResendDialog;
        String str = this.expirationTimeFormatted;
        boolean z3 = this.showBiometricRegistrationOnLogin;
        StringBuilder sb = new StringBuilder("ApplicationUIState(emailState=");
        sb.append(emailState);
        sb.append(", passwordState=");
        sb.append(passwordState);
        sb.append(", phoneNumberState=");
        sb.append(phoneNumberState);
        sb.append(", genericErrorMessage=");
        sb.append(genericErrorDetails);
        sb.append(", showLoadingDialog=");
        oe9.s(sb, z, ", showResendDialog=", z2, ", expirationTimeFormatted=");
        sb.append(str);
        sb.append(", showBiometricRegistrationOnLogin=");
        sb.append(z3);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.emailState.writeToParcel(parcel, i);
        this.passwordState.writeToParcel(parcel, i);
        this.phoneNumberState.writeToParcel(parcel, i);
        GenericErrorDetails genericErrorDetails = this.genericErrorMessage;
        if (genericErrorDetails == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            genericErrorDetails.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.showLoadingDialog ? 1 : 0);
        parcel.writeInt(this.showResendDialog ? 1 : 0);
        parcel.writeString(this.expirationTimeFormatted);
        parcel.writeInt(this.showBiometricRegistrationOnLogin ? 1 : 0);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<ApplicationUIState> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ApplicationUIState createFromParcel(Parcel parcel) {
            String str;
            boolean z;
            parcel.getClass();
            EmailState emailStateCreateFromParcel = EmailState.CREATOR.createFromParcel(parcel);
            PasswordState passwordStateCreateFromParcel = PasswordState.CREATOR.createFromParcel(parcel);
            PhoneNumberState phoneNumberStateCreateFromParcel = PhoneNumberState.CREATOR.createFromParcel(parcel);
            GenericErrorDetails genericErrorDetailsCreateFromParcel = parcel.readInt() == 0 ? null : GenericErrorDetails.CREATOR.createFromParcel(parcel);
            boolean z2 = false;
            boolean z3 = true;
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            if (parcel.readInt() == 0) {
                z3 = z2;
            }
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
                str = string;
            } else {
                str = string;
                z = false;
            }
            return new ApplicationUIState(emailStateCreateFromParcel, passwordStateCreateFromParcel, phoneNumberStateCreateFromParcel, genericErrorDetailsCreateFromParcel, z2, z3, str, z);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ApplicationUIState[] newArray(int i) {
            return new ApplicationUIState[i];
        }
    }

    public ApplicationUIState(EmailState emailState, PasswordState passwordState, PhoneNumberState phoneNumberState, GenericErrorDetails genericErrorDetails, boolean z, boolean z2, String str, boolean z3) {
        emailState.getClass();
        passwordState.getClass();
        phoneNumberState.getClass();
        str.getClass();
        this.emailState = emailState;
        this.passwordState = passwordState;
        this.phoneNumberState = phoneNumberState;
        this.genericErrorMessage = genericErrorDetails;
        this.showLoadingDialog = z;
        this.showResendDialog = z2;
        this.expirationTimeFormatted = str;
        this.showBiometricRegistrationOnLogin = z3;
    }

    public ApplicationUIState() {
        this(null, null, null, null, false, false, null, false, 255, null);
    }
}
