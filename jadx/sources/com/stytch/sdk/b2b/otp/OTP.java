package com.stytch.sdk.b2b.otp;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.B2BDiscoveryOTPEmailAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.B2BDiscoveryOTPEmailSendResponseData;
import com.stytch.sdk.b2b.network.models.B2BOTPsEmailAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.B2BOTPsEmailLoginOrSignupResponseData;
import com.stytch.sdk.b2b.network.models.SMSAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.SetMFAEnrollment;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.common.network.models.BasicData;
import com.stytch.sdk.common.network.models.Locale;
import defpackage.ch0;
import defpackage.ih1;
import defpackage.jf3;
import defpackage.ksb;
import defpackage.px3;
import defpackage.qq6;
import defpackage.rg6;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface OTP {
    Email getEmail();

    SMS getSms();

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public interface Email {
        Object authenticate(AuthenticateParameters authenticateParameters, jf3<? super StytchResult<B2BOTPsEmailAuthenticateResponseData>> jf3Var);

        void authenticate(AuthenticateParameters authenticateParameters, Function1 function1);

        CompletableFuture<StytchResult<B2BOTPsEmailAuthenticateResponseData>> authenticateCompletable(AuthenticateParameters authenticateParameters);

        Discovery getDiscovery();

        Object loginOrSignup(LoginOrSignupParameters loginOrSignupParameters, jf3<? super StytchResult<B2BOTPsEmailLoginOrSignupResponseData>> jf3Var);

        void loginOrSignup(LoginOrSignupParameters loginOrSignupParameters, Function1 function1);

        CompletableFuture<StytchResult<B2BOTPsEmailLoginOrSignupResponseData>> loginOrSignupCompletable(LoginOrSignupParameters loginOrSignupParameters);

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public interface Discovery {

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @JacocoExcludeGenerated
            public static final class AuthenticateParameters {
                public static final int $stable = 0;
                private final String code;
                private final String emailAddress;

                public AuthenticateParameters(String str, String str2) {
                    str.getClass();
                    str2.getClass();
                    this.code = str;
                    this.emailAddress = str2;
                }

                public static /* synthetic */ AuthenticateParameters copy$default(AuthenticateParameters authenticateParameters, String str, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = authenticateParameters.code;
                    }
                    if ((i & 2) != 0) {
                        str2 = authenticateParameters.emailAddress;
                    }
                    return authenticateParameters.copy(str, str2);
                }

                public final String component1() {
                    return this.code;
                }

                public final String component2() {
                    return this.emailAddress;
                }

                public final AuthenticateParameters copy(String str, String str2) {
                    str.getClass();
                    str2.getClass();
                    return new AuthenticateParameters(str, str2);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof AuthenticateParameters)) {
                        return false;
                    }
                    AuthenticateParameters authenticateParameters = (AuthenticateParameters) obj;
                    return rg6.d(this.code, authenticateParameters.code) && rg6.d(this.emailAddress, authenticateParameters.emailAddress);
                }

                public final String getCode() {
                    return this.code;
                }

                public final String getEmailAddress() {
                    return this.emailAddress;
                }

                public int hashCode() {
                    return this.emailAddress.hashCode() + (this.code.hashCode() * 31);
                }

                public String toString() {
                    return px3.j("AuthenticateParameters(code=", this.code, ", emailAddress=", this.emailAddress, ")");
                }
            }

            Object authenticate(AuthenticateParameters authenticateParameters, jf3<? super StytchResult<B2BDiscoveryOTPEmailAuthenticateResponseData>> jf3Var);

            void authenticate(AuthenticateParameters authenticateParameters, Function1 function1);

            CompletableFuture<StytchResult<B2BDiscoveryOTPEmailAuthenticateResponseData>> authenticateCompletable(AuthenticateParameters authenticateParameters);

            Object send(SendParameters sendParameters, jf3<? super StytchResult<B2BDiscoveryOTPEmailSendResponseData>> jf3Var);

            void send(SendParameters sendParameters, Function1 function1);

            CompletableFuture<StytchResult<B2BDiscoveryOTPEmailSendResponseData>> sendCompletable(SendParameters sendParameters);

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @JacocoExcludeGenerated
            public static final class SendParameters {
                public static final int $stable = 0;
                private final String emailAddress;
                private final Locale locale;
                private final String loginTemplateId;

                public /* synthetic */ SendParameters(String str, String str2, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : locale);
                }

                public static /* synthetic */ SendParameters copy$default(SendParameters sendParameters, String str, String str2, Locale locale, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = sendParameters.emailAddress;
                    }
                    if ((i & 2) != 0) {
                        str2 = sendParameters.loginTemplateId;
                    }
                    if ((i & 4) != 0) {
                        locale = sendParameters.locale;
                    }
                    return sendParameters.copy(str, str2, locale);
                }

                public final String component1() {
                    return this.emailAddress;
                }

                public final String component2() {
                    return this.loginTemplateId;
                }

                public final Locale component3() {
                    return this.locale;
                }

                public final SendParameters copy(String str, String str2, Locale locale) {
                    str.getClass();
                    return new SendParameters(str, str2, locale);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof SendParameters)) {
                        return false;
                    }
                    SendParameters sendParameters = (SendParameters) obj;
                    return rg6.d(this.emailAddress, sendParameters.emailAddress) && rg6.d(this.loginTemplateId, sendParameters.loginTemplateId) && this.locale == sendParameters.locale;
                }

                public final String getEmailAddress() {
                    return this.emailAddress;
                }

                public final Locale getLocale() {
                    return this.locale;
                }

                public final String getLoginTemplateId() {
                    return this.loginTemplateId;
                }

                public int hashCode() {
                    int iHashCode = this.emailAddress.hashCode() * 31;
                    String str = this.loginTemplateId;
                    int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                    Locale locale = this.locale;
                    return iHashCode2 + (locale != null ? locale.hashCode() : 0);
                }

                public String toString() {
                    String str = this.emailAddress;
                    String str2 = this.loginTemplateId;
                    return ch0.k(ch0.o("SendParameters(emailAddress=", str, ", loginTemplateId=", str2, ", locale="), this.locale, ")");
                }

                /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
                public SendParameters(String str, String str2) {
                    this(str, str2, null, 4, null);
                    str.getClass();
                }

                public SendParameters(String str, String str2, Locale locale) {
                    str.getClass();
                    this.emailAddress = str;
                    this.loginTemplateId = str2;
                    this.locale = locale;
                }

                /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
                public SendParameters(String str) {
                    this(str, null, null, 6, null);
                    str.getClass();
                }
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class LoginOrSignupParameters {
            public static final int $stable = 0;
            private final String emailAddress;
            private final Locale locale;
            private final String loginTemplateId;
            private final String organizationId;
            private final String signupTemplateId;

            public LoginOrSignupParameters(String str, String str2, String str3, String str4, Locale locale) {
                str.getClass();
                str2.getClass();
                this.organizationId = str;
                this.emailAddress = str2;
                this.loginTemplateId = str3;
                this.signupTemplateId = str4;
                this.locale = locale;
            }

            public static /* synthetic */ LoginOrSignupParameters copy$default(LoginOrSignupParameters loginOrSignupParameters, String str, String str2, String str3, String str4, Locale locale, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = loginOrSignupParameters.organizationId;
                }
                if ((i & 2) != 0) {
                    str2 = loginOrSignupParameters.emailAddress;
                }
                if ((i & 4) != 0) {
                    str3 = loginOrSignupParameters.loginTemplateId;
                }
                if ((i & 8) != 0) {
                    str4 = loginOrSignupParameters.signupTemplateId;
                }
                if ((i & 16) != 0) {
                    locale = loginOrSignupParameters.locale;
                }
                Locale locale2 = locale;
                String str5 = str3;
                return loginOrSignupParameters.copy(str, str2, str5, str4, locale2);
            }

            public final String component1() {
                return this.organizationId;
            }

            public final String component2() {
                return this.emailAddress;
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

            public final LoginOrSignupParameters copy(String str, String str2, String str3, String str4, Locale locale) {
                str.getClass();
                str2.getClass();
                return new LoginOrSignupParameters(str, str2, str3, str4, locale);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof LoginOrSignupParameters)) {
                    return false;
                }
                LoginOrSignupParameters loginOrSignupParameters = (LoginOrSignupParameters) obj;
                return rg6.d(this.organizationId, loginOrSignupParameters.organizationId) && rg6.d(this.emailAddress, loginOrSignupParameters.emailAddress) && rg6.d(this.loginTemplateId, loginOrSignupParameters.loginTemplateId) && rg6.d(this.signupTemplateId, loginOrSignupParameters.signupTemplateId) && this.locale == loginOrSignupParameters.locale;
            }

            public final String getEmailAddress() {
                return this.emailAddress;
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final String getLoginTemplateId() {
                return this.loginTemplateId;
            }

            public final String getOrganizationId() {
                return this.organizationId;
            }

            public final String getSignupTemplateId() {
                return this.signupTemplateId;
            }

            public int hashCode() {
                int iH = ksb.h(this.organizationId.hashCode() * 31, 31, this.emailAddress);
                String str = this.loginTemplateId;
                int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.signupTemplateId;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                Locale locale = this.locale;
                return iHashCode2 + (locale != null ? locale.hashCode() : 0);
            }

            public String toString() {
                String str = this.organizationId;
                String str2 = this.emailAddress;
                String str3 = this.loginTemplateId;
                String str4 = this.signupTemplateId;
                Locale locale = this.locale;
                StringBuilder sbO = ch0.o("LoginOrSignupParameters(organizationId=", str, ", emailAddress=", str2, ", loginTemplateId=");
                qq6.o(sbO, str3, ", signupTemplateId=", str4, ", locale=");
                return ch0.k(sbO, locale, ")");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public LoginOrSignupParameters(String str, String str2, String str3) {
                this(str, str2, str3, null, null, 24, null);
                str.getClass();
                str2.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public LoginOrSignupParameters(String str, String str2, String str3, String str4) {
                this(str, str2, str3, str4, null, 16, null);
                str.getClass();
                str2.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public LoginOrSignupParameters(String str, String str2) {
                this(str, str2, null, null, null, 28, null);
                str.getClass();
                str2.getClass();
            }

            public /* synthetic */ LoginOrSignupParameters(String str, String str2, String str3, String str4, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : locale);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class AuthenticateParameters {
            public static final int $stable = 0;
            private final String code;
            private final String emailAddress;
            private final Locale locale;
            private final String organizationId;
            private final int sessionDurationMinutes;

            public /* synthetic */ AuthenticateParameters(String str, String str2, String str3, Locale locale, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, (i2 & 8) != 0 ? null : locale, (i2 & 16) != 0 ? StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getOptions$sdk_release().getDefaultSessionDuration() : i);
            }

            public static /* synthetic */ AuthenticateParameters copy$default(AuthenticateParameters authenticateParameters, String str, String str2, String str3, Locale locale, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = authenticateParameters.code;
                }
                if ((i2 & 2) != 0) {
                    str2 = authenticateParameters.organizationId;
                }
                if ((i2 & 4) != 0) {
                    str3 = authenticateParameters.emailAddress;
                }
                if ((i2 & 8) != 0) {
                    locale = authenticateParameters.locale;
                }
                if ((i2 & 16) != 0) {
                    i = authenticateParameters.sessionDurationMinutes;
                }
                int i3 = i;
                String str4 = str3;
                return authenticateParameters.copy(str, str2, str4, locale, i3);
            }

            public final String component1() {
                return this.code;
            }

            public final String component2() {
                return this.organizationId;
            }

            public final String component3() {
                return this.emailAddress;
            }

            public final Locale component4() {
                return this.locale;
            }

            public final int component5() {
                return this.sessionDurationMinutes;
            }

            public final AuthenticateParameters copy(String str, String str2, String str3, Locale locale, int i) {
                str.getClass();
                str2.getClass();
                str3.getClass();
                return new AuthenticateParameters(str, str2, str3, locale, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AuthenticateParameters)) {
                    return false;
                }
                AuthenticateParameters authenticateParameters = (AuthenticateParameters) obj;
                return rg6.d(this.code, authenticateParameters.code) && rg6.d(this.organizationId, authenticateParameters.organizationId) && rg6.d(this.emailAddress, authenticateParameters.emailAddress) && this.locale == authenticateParameters.locale && this.sessionDurationMinutes == authenticateParameters.sessionDurationMinutes;
            }

            public final String getCode() {
                return this.code;
            }

            public final String getEmailAddress() {
                return this.emailAddress;
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final String getOrganizationId() {
                return this.organizationId;
            }

            public final int getSessionDurationMinutes() {
                return this.sessionDurationMinutes;
            }

            public int hashCode() {
                int iH = ksb.h(ksb.h(this.code.hashCode() * 31, 31, this.organizationId), 31, this.emailAddress);
                Locale locale = this.locale;
                return Integer.hashCode(this.sessionDurationMinutes) + ((iH + (locale == null ? 0 : locale.hashCode())) * 31);
            }

            public String toString() {
                String str = this.code;
                String str2 = this.organizationId;
                String str3 = this.emailAddress;
                Locale locale = this.locale;
                int i = this.sessionDurationMinutes;
                StringBuilder sbO = ch0.o("AuthenticateParameters(code=", str, ", organizationId=", str2, ", emailAddress=");
                sbO.append(str3);
                sbO.append(", locale=");
                sbO.append(locale);
                sbO.append(", sessionDurationMinutes=");
                return ch0.h(i, ")", sbO);
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public AuthenticateParameters(String str, String str2, String str3, Locale locale) {
                this(str, str2, str3, locale, 0, 16, null);
                ih1.x(str, str2, str3);
            }

            public AuthenticateParameters(String str, String str2, String str3, Locale locale, int i) {
                ih1.x(str, str2, str3);
                this.code = str;
                this.organizationId = str2;
                this.emailAddress = str3;
                this.locale = locale;
                this.sessionDurationMinutes = i;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public AuthenticateParameters(String str, String str2, String str3) {
                this(str, str2, str3, null, 0, 24, null);
                ih1.x(str, str2, str3);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public interface SMS {
        Object authenticate(AuthenticateParameters authenticateParameters, jf3<? super StytchResult<SMSAuthenticateResponseData>> jf3Var);

        void authenticate(AuthenticateParameters authenticateParameters, Function1 function1);

        CompletableFuture<StytchResult<SMSAuthenticateResponseData>> authenticateCompletable(AuthenticateParameters authenticateParameters);

        Object send(SendParameters sendParameters, jf3<? super StytchResult<BasicData>> jf3Var);

        void send(SendParameters sendParameters, Function1 function1);

        CompletableFuture<StytchResult<BasicData>> sendCompletable(SendParameters sendParameters);

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class AuthenticateParameters {
            public static final int $stable = 0;
            private final String code;
            private final String memberId;
            private final String organizationId;
            private final int sessionDurationMinutes;
            private final SetMFAEnrollment setMFAEnrollment;

            public /* synthetic */ AuthenticateParameters(String str, String str2, String str3, SetMFAEnrollment setMFAEnrollment, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, (i2 & 8) != 0 ? null : setMFAEnrollment, (i2 & 16) != 0 ? StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getOptions$sdk_release().getDefaultSessionDuration() : i);
            }

            public static /* synthetic */ AuthenticateParameters copy$default(AuthenticateParameters authenticateParameters, String str, String str2, String str3, SetMFAEnrollment setMFAEnrollment, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = authenticateParameters.organizationId;
                }
                if ((i2 & 2) != 0) {
                    str2 = authenticateParameters.memberId;
                }
                if ((i2 & 4) != 0) {
                    str3 = authenticateParameters.code;
                }
                if ((i2 & 8) != 0) {
                    setMFAEnrollment = authenticateParameters.setMFAEnrollment;
                }
                if ((i2 & 16) != 0) {
                    i = authenticateParameters.sessionDurationMinutes;
                }
                int i3 = i;
                String str4 = str3;
                return authenticateParameters.copy(str, str2, str4, setMFAEnrollment, i3);
            }

            public final String component1() {
                return this.organizationId;
            }

            public final String component2() {
                return this.memberId;
            }

            public final String component3() {
                return this.code;
            }

            public final SetMFAEnrollment component4() {
                return this.setMFAEnrollment;
            }

            public final int component5() {
                return this.sessionDurationMinutes;
            }

            public final AuthenticateParameters copy(String str, String str2, String str3, SetMFAEnrollment setMFAEnrollment, int i) {
                str.getClass();
                str2.getClass();
                str3.getClass();
                return new AuthenticateParameters(str, str2, str3, setMFAEnrollment, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AuthenticateParameters)) {
                    return false;
                }
                AuthenticateParameters authenticateParameters = (AuthenticateParameters) obj;
                return rg6.d(this.organizationId, authenticateParameters.organizationId) && rg6.d(this.memberId, authenticateParameters.memberId) && rg6.d(this.code, authenticateParameters.code) && this.setMFAEnrollment == authenticateParameters.setMFAEnrollment && this.sessionDurationMinutes == authenticateParameters.sessionDurationMinutes;
            }

            public final String getCode() {
                return this.code;
            }

            public final String getMemberId() {
                return this.memberId;
            }

            public final String getOrganizationId() {
                return this.organizationId;
            }

            public final int getSessionDurationMinutes() {
                return this.sessionDurationMinutes;
            }

            public final SetMFAEnrollment getSetMFAEnrollment() {
                return this.setMFAEnrollment;
            }

            public int hashCode() {
                int iH = ksb.h(ksb.h(this.organizationId.hashCode() * 31, 31, this.memberId), 31, this.code);
                SetMFAEnrollment setMFAEnrollment = this.setMFAEnrollment;
                return Integer.hashCode(this.sessionDurationMinutes) + ((iH + (setMFAEnrollment == null ? 0 : setMFAEnrollment.hashCode())) * 31);
            }

            public String toString() {
                String str = this.organizationId;
                String str2 = this.memberId;
                String str3 = this.code;
                SetMFAEnrollment setMFAEnrollment = this.setMFAEnrollment;
                int i = this.sessionDurationMinutes;
                StringBuilder sbO = ch0.o("AuthenticateParameters(organizationId=", str, ", memberId=", str2, ", code=");
                sbO.append(str3);
                sbO.append(", setMFAEnrollment=");
                sbO.append(setMFAEnrollment);
                sbO.append(", sessionDurationMinutes=");
                return ch0.h(i, ")", sbO);
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public AuthenticateParameters(String str, String str2, String str3, SetMFAEnrollment setMFAEnrollment) {
                this(str, str2, str3, setMFAEnrollment, 0, 16, null);
                ih1.x(str, str2, str3);
            }

            public AuthenticateParameters(String str, String str2, String str3, SetMFAEnrollment setMFAEnrollment, int i) {
                ih1.x(str, str2, str3);
                this.organizationId = str;
                this.memberId = str2;
                this.code = str3;
                this.setMFAEnrollment = setMFAEnrollment;
                this.sessionDurationMinutes = i;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public AuthenticateParameters(String str, String str2, String str3) {
                this(str, str2, str3, null, 0, 24, null);
                ih1.x(str, str2, str3);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class SendParameters {
            public static final int $stable = 0;
            private final int autofillSessionDurationMinutes;
            private final boolean enableAutofill;
            private final Locale locale;
            private final String memberId;
            private final String mfaPhoneNumber;
            private final String organizationId;

            public /* synthetic */ SendParameters(String str, String str2, String str3, Locale locale, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : locale, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getOptions$sdk_release().getDefaultSessionDuration() : i);
            }

            public static /* synthetic */ SendParameters copy$default(SendParameters sendParameters, String str, String str2, String str3, Locale locale, boolean z, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = sendParameters.organizationId;
                }
                if ((i2 & 2) != 0) {
                    str2 = sendParameters.memberId;
                }
                if ((i2 & 4) != 0) {
                    str3 = sendParameters.mfaPhoneNumber;
                }
                if ((i2 & 8) != 0) {
                    locale = sendParameters.locale;
                }
                if ((i2 & 16) != 0) {
                    z = sendParameters.enableAutofill;
                }
                if ((i2 & 32) != 0) {
                    i = sendParameters.autofillSessionDurationMinutes;
                }
                boolean z2 = z;
                int i3 = i;
                return sendParameters.copy(str, str2, str3, locale, z2, i3);
            }

            public final String component1() {
                return this.organizationId;
            }

            public final String component2() {
                return this.memberId;
            }

            public final String component3() {
                return this.mfaPhoneNumber;
            }

            public final Locale component4() {
                return this.locale;
            }

            public final boolean component5() {
                return this.enableAutofill;
            }

            public final int component6() {
                return this.autofillSessionDurationMinutes;
            }

            public final SendParameters copy(String str, String str2, String str3, Locale locale, boolean z, int i) {
                str.getClass();
                str2.getClass();
                return new SendParameters(str, str2, str3, locale, z, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SendParameters)) {
                    return false;
                }
                SendParameters sendParameters = (SendParameters) obj;
                return rg6.d(this.organizationId, sendParameters.organizationId) && rg6.d(this.memberId, sendParameters.memberId) && rg6.d(this.mfaPhoneNumber, sendParameters.mfaPhoneNumber) && this.locale == sendParameters.locale && this.enableAutofill == sendParameters.enableAutofill && this.autofillSessionDurationMinutes == sendParameters.autofillSessionDurationMinutes;
            }

            public final int getAutofillSessionDurationMinutes() {
                return this.autofillSessionDurationMinutes;
            }

            public final boolean getEnableAutofill() {
                return this.enableAutofill;
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final String getMemberId() {
                return this.memberId;
            }

            public final String getMfaPhoneNumber() {
                return this.mfaPhoneNumber;
            }

            public final String getOrganizationId() {
                return this.organizationId;
            }

            public int hashCode() {
                int iH = ksb.h(this.organizationId.hashCode() * 31, 31, this.memberId);
                String str = this.mfaPhoneNumber;
                int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
                Locale locale = this.locale;
                return Integer.hashCode(this.autofillSessionDurationMinutes) + ksb.i((iHashCode + (locale != null ? locale.hashCode() : 0)) * 31, 31, this.enableAutofill);
            }

            public String toString() {
                String str = this.organizationId;
                String str2 = this.memberId;
                String str3 = this.mfaPhoneNumber;
                Locale locale = this.locale;
                boolean z = this.enableAutofill;
                int i = this.autofillSessionDurationMinutes;
                StringBuilder sbO = ch0.o("SendParameters(organizationId=", str, ", memberId=", str2, ", mfaPhoneNumber=");
                sbO.append(str3);
                sbO.append(", locale=");
                sbO.append(locale);
                sbO.append(", enableAutofill=");
                sbO.append(z);
                sbO.append(", autofillSessionDurationMinutes=");
                sbO.append(i);
                sbO.append(")");
                return sbO.toString();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public SendParameters(String str, String str2, String str3) {
                this(str, str2, str3, null, false, 0, 56, null);
                str.getClass();
                str2.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public SendParameters(String str, String str2, String str3, Locale locale) {
                this(str, str2, str3, locale, false, 0, 48, null);
                str.getClass();
                str2.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public SendParameters(String str, String str2, String str3, Locale locale, boolean z) {
                this(str, str2, str3, locale, z, 0, 32, null);
                str.getClass();
                str2.getClass();
            }

            public SendParameters(String str, String str2, String str3, Locale locale, boolean z, int i) {
                str.getClass();
                str2.getClass();
                this.organizationId = str;
                this.memberId = str2;
                this.mfaPhoneNumber = str3;
                this.locale = locale;
                this.enableAutofill = z;
                this.autofillSessionDurationMinutes = i;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public SendParameters(String str, String str2) {
                this(str, str2, null, null, false, 0, 60, null);
                str.getClass();
                str2.getClass();
            }
        }
    }
}
