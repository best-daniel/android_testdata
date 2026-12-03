package com.stytch.sdk.consumer.otp;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.common.network.models.LoginOrCreateOTPData;
import com.stytch.sdk.common.network.models.OTPSendResponseData;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.network.models.OTPsAuthenticateResponseData;
import defpackage.ch0;
import defpackage.jf3;
import defpackage.ksb;
import defpackage.oe9;
import defpackage.px3;
import defpackage.qq6;
import defpackage.rg6;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface OTP {
    Object authenticate(AuthParameters authParameters, jf3<? super StytchResult<OTPsAuthenticateResponseData>> jf3Var);

    void authenticate(AuthParameters authParameters, Function1 function1);

    CompletableFuture<StytchResult<OTPsAuthenticateResponseData>> authenticateCompletable(AuthParameters authParameters);

    EmailOTP getEmail();

    SmsOTP getSms();

    WhatsAppOTP getWhatsapp();

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public interface EmailOTP {
        Object loginOrCreate(Parameters parameters, jf3<? super StytchResult<LoginOrCreateOTPData>> jf3Var);

        void loginOrCreate(Parameters parameters, Function1 function1);

        CompletableFuture<StytchResult<LoginOrCreateOTPData>> loginOrCreateCompletable(Parameters parameters);

        Object send(Parameters parameters, jf3<? super StytchResult<OTPSendResponseData>> jf3Var);

        void send(Parameters parameters, Function1 function1);

        CompletableFuture<StytchResult<OTPSendResponseData>> sendCompletable(Parameters parameters);

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class Parameters implements Parcelable {
            private final String email;
            private final int expirationMinutes;
            private final Locale locale;
            private final String loginTemplateId;
            private final String signupTemplateId;
            public static final Parcelable.Creator<Parameters> CREATOR = new Creator();
            public static final int $stable = 8;

            public /* synthetic */ Parameters(String str, int i, String str2, String str3, Locale locale, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i2 & 2) != 0 ? 10 : i, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : locale);
            }

            public static /* synthetic */ Parameters copy$default(Parameters parameters, String str, int i, String str2, String str3, Locale locale, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = parameters.email;
                }
                if ((i2 & 2) != 0) {
                    i = parameters.expirationMinutes;
                }
                if ((i2 & 4) != 0) {
                    str2 = parameters.loginTemplateId;
                }
                if ((i2 & 8) != 0) {
                    str3 = parameters.signupTemplateId;
                }
                if ((i2 & 16) != 0) {
                    locale = parameters.locale;
                }
                Locale locale2 = locale;
                String str4 = str2;
                return parameters.copy(str, i, str4, str3, locale2);
            }

            public final String component1() {
                return this.email;
            }

            public final int component2() {
                return this.expirationMinutes;
            }

            public final String component3() {
                return this.loginTemplateId;
            }

            public final String component4() {
                return this.signupTemplateId;
            }

            public final Locale component5() {
                return this.locale;
            }

            public final Parameters copy(String str, int i, String str2, String str3, Locale locale) {
                str.getClass();
                return new Parameters(str, i, str2, str3, locale);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Parameters)) {
                    return false;
                }
                Parameters parameters = (Parameters) obj;
                return rg6.d(this.email, parameters.email) && this.expirationMinutes == parameters.expirationMinutes && rg6.d(this.loginTemplateId, parameters.loginTemplateId) && rg6.d(this.signupTemplateId, parameters.signupTemplateId) && this.locale == parameters.locale;
            }

            public final String getEmail() {
                return this.email;
            }

            public final int getExpirationMinutes() {
                return this.expirationMinutes;
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final String getLoginTemplateId() {
                return this.loginTemplateId;
            }

            public final String getSignupTemplateId() {
                return this.signupTemplateId;
            }

            public int hashCode() {
                int iC = px3.c(this.expirationMinutes, this.email.hashCode() * 31, 31);
                String str = this.loginTemplateId;
                int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.signupTemplateId;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                Locale locale = this.locale;
                return iHashCode2 + (locale != null ? locale.hashCode() : 0);
            }

            public String toString() {
                String str = this.email;
                int i = this.expirationMinutes;
                String str2 = this.loginTemplateId;
                String str3 = this.signupTemplateId;
                Locale locale = this.locale;
                StringBuilder sbM = ch0.m(i, "Parameters(email=", str, ", expirationMinutes=", ", loginTemplateId=");
                qq6.o(sbM, str2, ", signupTemplateId=", str3, ", locale=");
                return ch0.k(sbM, locale, ")");
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.getClass();
                parcel.writeString(this.email);
                parcel.writeInt(this.expirationMinutes);
                parcel.writeString(this.loginTemplateId);
                parcel.writeString(this.signupTemplateId);
                Locale locale = this.locale;
                if (locale == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(1);
                    parcel.writeString(locale.name());
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            public static final class Creator implements Parcelable.Creator<Parameters> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Parameters createFromParcel(Parcel parcel) {
                    parcel.getClass();
                    return new Parameters(parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Locale.valueOf(parcel.readString()));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Parameters[] newArray(int i) {
                    return new Parameters[i];
                }
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str, int i) {
                this(str, i, null, null, null, 28, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str, int i, String str2) {
                this(str, i, str2, null, null, 24, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str, int i, String str2, String str3) {
                this(str, i, str2, str3, null, 16, null);
                str.getClass();
            }

            public Parameters(String str, int i, String str2, String str3, Locale locale) {
                str.getClass();
                this.email = str;
                this.expirationMinutes = i;
                this.loginTemplateId = str2;
                this.signupTemplateId = str3;
                this.locale = locale;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str) {
                this(str, 0, null, null, null, 30, null);
                str.getClass();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public interface SmsOTP {
        Object loginOrCreate(Parameters parameters, jf3<? super StytchResult<LoginOrCreateOTPData>> jf3Var);

        void loginOrCreate(Parameters parameters, Function1 function1);

        CompletableFuture<StytchResult<LoginOrCreateOTPData>> loginOrCreateCompletable(Parameters parameters);

        Object send(Parameters parameters, jf3<? super StytchResult<OTPSendResponseData>> jf3Var);

        void send(Parameters parameters, Function1 function1);

        CompletableFuture<StytchResult<OTPSendResponseData>> sendCompletable(Parameters parameters);

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class Parameters implements Parcelable {
            private final int autofillSessionDurationMinutes;
            private final boolean enableAutofill;
            private final int expirationMinutes;
            private final Locale locale;
            private final String phoneNumber;
            public static final Parcelable.Creator<Parameters> CREATOR = new Creator();
            public static final int $stable = 8;

            public /* synthetic */ Parameters(String str, int i, boolean z, int i2, Locale locale, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i3 & 2) != 0 ? 10 : i, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? oe9.g(StytchClient.INSTANCE) : i2, (i3 & 16) != 0 ? null : locale);
            }

            public static /* synthetic */ Parameters copy$default(Parameters parameters, String str, int i, boolean z, int i2, Locale locale, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = parameters.phoneNumber;
                }
                if ((i3 & 2) != 0) {
                    i = parameters.expirationMinutes;
                }
                if ((i3 & 4) != 0) {
                    z = parameters.enableAutofill;
                }
                if ((i3 & 8) != 0) {
                    i2 = parameters.autofillSessionDurationMinutes;
                }
                if ((i3 & 16) != 0) {
                    locale = parameters.locale;
                }
                Locale locale2 = locale;
                boolean z2 = z;
                return parameters.copy(str, i, z2, i2, locale2);
            }

            public final String component1() {
                return this.phoneNumber;
            }

            public final int component2() {
                return this.expirationMinutes;
            }

            public final boolean component3() {
                return this.enableAutofill;
            }

            public final int component4() {
                return this.autofillSessionDurationMinutes;
            }

            public final Locale component5() {
                return this.locale;
            }

            public final Parameters copy(String str, int i, boolean z, int i2, Locale locale) {
                str.getClass();
                return new Parameters(str, i, z, i2, locale);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Parameters)) {
                    return false;
                }
                Parameters parameters = (Parameters) obj;
                return rg6.d(this.phoneNumber, parameters.phoneNumber) && this.expirationMinutes == parameters.expirationMinutes && this.enableAutofill == parameters.enableAutofill && this.autofillSessionDurationMinutes == parameters.autofillSessionDurationMinutes && this.locale == parameters.locale;
            }

            public final int getAutofillSessionDurationMinutes() {
                return this.autofillSessionDurationMinutes;
            }

            public final boolean getEnableAutofill() {
                return this.enableAutofill;
            }

            public final int getExpirationMinutes() {
                return this.expirationMinutes;
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final String getPhoneNumber() {
                return this.phoneNumber;
            }

            public int hashCode() {
                int iC = px3.c(this.autofillSessionDurationMinutes, ksb.i(px3.c(this.expirationMinutes, this.phoneNumber.hashCode() * 31, 31), 31, this.enableAutofill), 31);
                Locale locale = this.locale;
                return iC + (locale == null ? 0 : locale.hashCode());
            }

            public String toString() {
                String str = this.phoneNumber;
                int i = this.expirationMinutes;
                boolean z = this.enableAutofill;
                int i2 = this.autofillSessionDurationMinutes;
                Locale locale = this.locale;
                StringBuilder sbM = ch0.m(i, "Parameters(phoneNumber=", str, ", expirationMinutes=", ", enableAutofill=");
                sbM.append(z);
                sbM.append(", autofillSessionDurationMinutes=");
                sbM.append(i2);
                sbM.append(", locale=");
                return ch0.k(sbM, locale, ")");
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.getClass();
                parcel.writeString(this.phoneNumber);
                parcel.writeInt(this.expirationMinutes);
                parcel.writeInt(this.enableAutofill ? 1 : 0);
                parcel.writeInt(this.autofillSessionDurationMinutes);
                Locale locale = this.locale;
                if (locale == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(1);
                    parcel.writeString(locale.name());
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            public static final class Creator implements Parcelable.Creator<Parameters> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Parameters createFromParcel(Parcel parcel) {
                    parcel.getClass();
                    return new Parameters(parcel.readString(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt() == 0 ? null : Locale.valueOf(parcel.readString()));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Parameters[] newArray(int i) {
                    return new Parameters[i];
                }
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str, int i) {
                this(str, i, false, 0, null, 28, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str, int i, boolean z) {
                this(str, i, z, 0, null, 24, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str, int i, boolean z, int i2) {
                this(str, i, z, i2, null, 16, null);
                str.getClass();
            }

            public Parameters(String str, int i, boolean z, int i2, Locale locale) {
                str.getClass();
                this.phoneNumber = str;
                this.expirationMinutes = i;
                this.enableAutofill = z;
                this.autofillSessionDurationMinutes = i2;
                this.locale = locale;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str) {
                this(str, 0, false, 0, null, 30, null);
                str.getClass();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public interface WhatsAppOTP {
        Object loginOrCreate(Parameters parameters, jf3<? super StytchResult<LoginOrCreateOTPData>> jf3Var);

        void loginOrCreate(Parameters parameters, Function1 function1);

        CompletableFuture<StytchResult<LoginOrCreateOTPData>> loginOrCreateCompletable(Parameters parameters);

        Object send(Parameters parameters, jf3<? super StytchResult<OTPSendResponseData>> jf3Var);

        void send(Parameters parameters, Function1 function1);

        CompletableFuture<StytchResult<OTPSendResponseData>> sendCompletable(Parameters parameters);

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class Parameters implements Parcelable {
            private final int expirationMinutes;
            private final Locale locale;
            private final String phoneNumber;
            public static final Parcelable.Creator<Parameters> CREATOR = new Creator();
            public static final int $stable = 8;

            public /* synthetic */ Parameters(String str, int i, Locale locale, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i2 & 2) != 0 ? 10 : i, (i2 & 4) != 0 ? null : locale);
            }

            public static /* synthetic */ Parameters copy$default(Parameters parameters, String str, int i, Locale locale, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = parameters.phoneNumber;
                }
                if ((i2 & 2) != 0) {
                    i = parameters.expirationMinutes;
                }
                if ((i2 & 4) != 0) {
                    locale = parameters.locale;
                }
                return parameters.copy(str, i, locale);
            }

            public final String component1() {
                return this.phoneNumber;
            }

            public final int component2() {
                return this.expirationMinutes;
            }

            public final Locale component3() {
                return this.locale;
            }

            public final Parameters copy(String str, int i, Locale locale) {
                str.getClass();
                return new Parameters(str, i, locale);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Parameters)) {
                    return false;
                }
                Parameters parameters = (Parameters) obj;
                return rg6.d(this.phoneNumber, parameters.phoneNumber) && this.expirationMinutes == parameters.expirationMinutes && this.locale == parameters.locale;
            }

            public final int getExpirationMinutes() {
                return this.expirationMinutes;
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final String getPhoneNumber() {
                return this.phoneNumber;
            }

            public int hashCode() {
                int iC = px3.c(this.expirationMinutes, this.phoneNumber.hashCode() * 31, 31);
                Locale locale = this.locale;
                return iC + (locale == null ? 0 : locale.hashCode());
            }

            public String toString() {
                String str = this.phoneNumber;
                int i = this.expirationMinutes;
                return ch0.k(ch0.m(i, "Parameters(phoneNumber=", str, ", expirationMinutes=", ", locale="), this.locale, ")");
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.getClass();
                parcel.writeString(this.phoneNumber);
                parcel.writeInt(this.expirationMinutes);
                Locale locale = this.locale;
                if (locale == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(1);
                    parcel.writeString(locale.name());
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            public static final class Creator implements Parcelable.Creator<Parameters> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Parameters createFromParcel(Parcel parcel) {
                    parcel.getClass();
                    return new Parameters(parcel.readString(), parcel.readInt(), parcel.readInt() == 0 ? null : Locale.valueOf(parcel.readString()));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Parameters[] newArray(int i) {
                    return new Parameters[i];
                }
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str, int i) {
                this(str, i, null, 4, null);
                str.getClass();
            }

            public Parameters(String str, int i, Locale locale) {
                str.getClass();
                this.phoneNumber = str;
                this.expirationMinutes = i;
                this.locale = locale;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str) {
                this(str, 0, null, 6, null);
                str.getClass();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class AuthParameters {
        public static final int $stable = 0;
        private final String methodId;
        private final int sessionDurationMinutes;
        private final String token;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AuthParameters(String str, String str2) {
            this(str, str2, 0, 4, null);
            str.getClass();
            str2.getClass();
        }

        public static /* synthetic */ AuthParameters copy$default(AuthParameters authParameters, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = authParameters.token;
            }
            if ((i2 & 2) != 0) {
                str2 = authParameters.methodId;
            }
            if ((i2 & 4) != 0) {
                i = authParameters.sessionDurationMinutes;
            }
            return authParameters.copy(str, str2, i);
        }

        public final String component1() {
            return this.token;
        }

        public final String component2() {
            return this.methodId;
        }

        public final int component3() {
            return this.sessionDurationMinutes;
        }

        public final AuthParameters copy(String str, String str2, int i) {
            str.getClass();
            str2.getClass();
            return new AuthParameters(str, str2, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AuthParameters)) {
                return false;
            }
            AuthParameters authParameters = (AuthParameters) obj;
            return rg6.d(this.token, authParameters.token) && rg6.d(this.methodId, authParameters.methodId) && this.sessionDurationMinutes == authParameters.sessionDurationMinutes;
        }

        public final String getMethodId() {
            return this.methodId;
        }

        public final int getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
        }

        public final String getToken() {
            return this.token;
        }

        public int hashCode() {
            return Integer.hashCode(this.sessionDurationMinutes) + ksb.h(this.token.hashCode() * 31, 31, this.methodId);
        }

        public String toString() {
            return ch0.h(this.sessionDurationMinutes, ")", ch0.o("AuthParameters(token=", this.token, ", methodId=", this.methodId, ", sessionDurationMinutes="));
        }

        public AuthParameters(String str, String str2, int i) {
            str.getClass();
            str2.getClass();
            this.token = str;
            this.methodId = str2;
            this.sessionDurationMinutes = i;
        }

        public /* synthetic */ AuthParameters(String str, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i2 & 4) != 0 ? oe9.g(StytchClient.INSTANCE) : i);
        }
    }
}
