package com.stytch.sdk.b2b.passwords;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.B2BPasswordDiscoveryAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.B2BPasswordDiscoveryResetByEmailResponseData;
import com.stytch.sdk.b2b.network.models.EmailResetResponseData;
import com.stytch.sdk.b2b.network.models.PasswordResetByExistingPasswordResponseData;
import com.stytch.sdk.b2b.network.models.PasswordsAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.SessionResetResponseData;
import com.stytch.sdk.b2b.network.models.StrengthCheckResponseData;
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
public interface Passwords {
    Object authenticate(AuthParameters authParameters, jf3<? super StytchResult<PasswordsAuthenticateResponseData>> jf3Var);

    void authenticate(AuthParameters authParameters, Function1 function1);

    CompletableFuture<StytchResult<PasswordsAuthenticateResponseData>> authenticateCompletable(AuthParameters authParameters);

    Discovery getDiscovery();

    Object resetByEmail(ResetByEmailParameters resetByEmailParameters, jf3<? super StytchResult<EmailResetResponseData>> jf3Var);

    void resetByEmail(ResetByEmailParameters resetByEmailParameters, Function1 function1);

    CompletableFuture<StytchResult<EmailResetResponseData>> resetByEmailCompletable(ResetByEmailParameters resetByEmailParameters);

    Object resetByEmailStart(ResetByEmailStartParameters resetByEmailStartParameters, jf3<? super StytchResult<BasicData>> jf3Var);

    void resetByEmailStart(ResetByEmailStartParameters resetByEmailStartParameters, Function1 function1);

    CompletableFuture<StytchResult<BasicData>> resetByEmailStartCompletable(ResetByEmailStartParameters resetByEmailStartParameters);

    Object resetByExisting(ResetByExistingPasswordParameters resetByExistingPasswordParameters, jf3<? super StytchResult<PasswordResetByExistingPasswordResponseData>> jf3Var);

    void resetByExisting(ResetByExistingPasswordParameters resetByExistingPasswordParameters, Function1 function1);

    CompletableFuture<StytchResult<PasswordResetByExistingPasswordResponseData>> resetByExistingCompletable(ResetByExistingPasswordParameters resetByExistingPasswordParameters);

    Object resetBySession(ResetBySessionParameters resetBySessionParameters, jf3<? super StytchResult<SessionResetResponseData>> jf3Var);

    void resetBySession(ResetBySessionParameters resetBySessionParameters, Function1 function1);

    CompletableFuture<StytchResult<SessionResetResponseData>> resetBySessionCompletable(ResetBySessionParameters resetBySessionParameters);

    Object strengthCheck(StrengthCheckParameters strengthCheckParameters, jf3<? super StytchResult<StrengthCheckResponseData>> jf3Var);

    void strengthCheck(StrengthCheckParameters strengthCheckParameters, Function1 function1);

    CompletableFuture<StytchResult<StrengthCheckResponseData>> strengthCheckCompletable(StrengthCheckParameters strengthCheckParameters);

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class StrengthCheckParameters {
        public static final int $stable = 0;
        private final String email;
        private final String password;

        public StrengthCheckParameters(String str, String str2) {
            str2.getClass();
            this.email = str;
            this.password = str2;
        }

        public static /* synthetic */ StrengthCheckParameters copy$default(StrengthCheckParameters strengthCheckParameters, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = strengthCheckParameters.email;
            }
            if ((i & 2) != 0) {
                str2 = strengthCheckParameters.password;
            }
            return strengthCheckParameters.copy(str, str2);
        }

        public final String component1() {
            return this.email;
        }

        public final String component2() {
            return this.password;
        }

        public final StrengthCheckParameters copy(String str, String str2) {
            str2.getClass();
            return new StrengthCheckParameters(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StrengthCheckParameters)) {
                return false;
            }
            StrengthCheckParameters strengthCheckParameters = (StrengthCheckParameters) obj;
            return rg6.d(this.email, strengthCheckParameters.email) && rg6.d(this.password, strengthCheckParameters.password);
        }

        public final String getEmail() {
            return this.email;
        }

        public final String getPassword() {
            return this.password;
        }

        public int hashCode() {
            String str = this.email;
            return this.password.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public String toString() {
            return px3.j("StrengthCheckParameters(email=", this.email, ", password=", this.password, ")");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public StrengthCheckParameters(String str) {
            this(null, str, 1, 0 == true ? 1 : 0);
            str.getClass();
        }

        public /* synthetic */ StrengthCheckParameters(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, str2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public interface Discovery {

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class AuthenticateParameters {
            public static final int $stable = 0;
            private final String emailAddress;
            private final String password;

            public AuthenticateParameters(String str, String str2) {
                str.getClass();
                str2.getClass();
                this.emailAddress = str;
                this.password = str2;
            }

            public static /* synthetic */ AuthenticateParameters copy$default(AuthenticateParameters authenticateParameters, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = authenticateParameters.emailAddress;
                }
                if ((i & 2) != 0) {
                    str2 = authenticateParameters.password;
                }
                return authenticateParameters.copy(str, str2);
            }

            public final String component1() {
                return this.emailAddress;
            }

            public final String component2() {
                return this.password;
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
                return rg6.d(this.emailAddress, authenticateParameters.emailAddress) && rg6.d(this.password, authenticateParameters.password);
            }

            public final String getEmailAddress() {
                return this.emailAddress;
            }

            public final String getPassword() {
                return this.password;
            }

            public int hashCode() {
                return this.password.hashCode() + (this.emailAddress.hashCode() * 31);
            }

            public String toString() {
                return px3.j("AuthenticateParameters(emailAddress=", this.emailAddress, ", password=", this.password, ")");
            }
        }

        Object authenticate(AuthenticateParameters authenticateParameters, jf3<? super StytchResult<B2BPasswordDiscoveryAuthenticateResponseData>> jf3Var);

        void authenticate(AuthenticateParameters authenticateParameters, Function1 function1);

        CompletableFuture<StytchResult<B2BPasswordDiscoveryAuthenticateResponseData>> authenticateCompletable(AuthenticateParameters authenticateParameters);

        Object resetByEmail(ResetByEmailParameters resetByEmailParameters, jf3<? super StytchResult<B2BPasswordDiscoveryResetByEmailResponseData>> jf3Var);

        void resetByEmail(ResetByEmailParameters resetByEmailParameters, Function1 function1);

        CompletableFuture<StytchResult<B2BPasswordDiscoveryResetByEmailResponseData>> resetByEmailCompletable(ResetByEmailParameters resetByEmailParameters);

        Object resetByEmailStart(ResetByEmailStartParameters resetByEmailStartParameters, jf3<? super StytchResult<BasicData>> jf3Var);

        void resetByEmailStart(ResetByEmailStartParameters resetByEmailStartParameters, Function1 function1);

        CompletableFuture<StytchResult<BasicData>> resetByEmailStartCompletable(ResetByEmailStartParameters resetByEmailStartParameters);

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class ResetByEmailParameters {
            public static final int $stable = 0;
            private final Locale locale;
            private final String password;
            private final String passwordResetToken;

            public ResetByEmailParameters(String str, String str2, Locale locale) {
                str.getClass();
                str2.getClass();
                this.passwordResetToken = str;
                this.password = str2;
                this.locale = locale;
            }

            public static /* synthetic */ ResetByEmailParameters copy$default(ResetByEmailParameters resetByEmailParameters, String str, String str2, Locale locale, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = resetByEmailParameters.passwordResetToken;
                }
                if ((i & 2) != 0) {
                    str2 = resetByEmailParameters.password;
                }
                if ((i & 4) != 0) {
                    locale = resetByEmailParameters.locale;
                }
                return resetByEmailParameters.copy(str, str2, locale);
            }

            public final String component1() {
                return this.passwordResetToken;
            }

            public final String component2() {
                return this.password;
            }

            public final Locale component3() {
                return this.locale;
            }

            public final ResetByEmailParameters copy(String str, String str2, Locale locale) {
                str.getClass();
                str2.getClass();
                return new ResetByEmailParameters(str, str2, locale);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ResetByEmailParameters)) {
                    return false;
                }
                ResetByEmailParameters resetByEmailParameters = (ResetByEmailParameters) obj;
                return rg6.d(this.passwordResetToken, resetByEmailParameters.passwordResetToken) && rg6.d(this.password, resetByEmailParameters.password) && this.locale == resetByEmailParameters.locale;
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final String getPassword() {
                return this.password;
            }

            public final String getPasswordResetToken() {
                return this.passwordResetToken;
            }

            public int hashCode() {
                int iH = ksb.h(this.passwordResetToken.hashCode() * 31, 31, this.password);
                Locale locale = this.locale;
                return iH + (locale == null ? 0 : locale.hashCode());
            }

            public String toString() {
                String str = this.passwordResetToken;
                String str2 = this.password;
                return ch0.k(ch0.o("ResetByEmailParameters(passwordResetToken=", str, ", password=", str2, ", locale="), this.locale, ")");
            }

            public /* synthetic */ ResetByEmailParameters(String str, String str2, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? null : locale);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class ResetByEmailStartParameters {
            public static final int $stable = 0;
            private final String discoveryRedirectUrl;
            private final String emailAddress;
            private final Locale locale;
            private final Integer resetPasswordExpirationMinutes;
            private final String resetPasswordRedirectUrl;
            private final String resetPasswordTemplateId;
            private final String verifyEmailTemplateId;

            public /* synthetic */ ResetByEmailStartParameters(String str, String str2, String str3, Integer num, String str4, String str5, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : locale);
            }

            public static /* synthetic */ ResetByEmailStartParameters copy$default(ResetByEmailStartParameters resetByEmailStartParameters, String str, String str2, String str3, Integer num, String str4, String str5, Locale locale, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = resetByEmailStartParameters.emailAddress;
                }
                if ((i & 2) != 0) {
                    str2 = resetByEmailStartParameters.discoveryRedirectUrl;
                }
                if ((i & 4) != 0) {
                    str3 = resetByEmailStartParameters.resetPasswordRedirectUrl;
                }
                if ((i & 8) != 0) {
                    num = resetByEmailStartParameters.resetPasswordExpirationMinutes;
                }
                if ((i & 16) != 0) {
                    str4 = resetByEmailStartParameters.resetPasswordTemplateId;
                }
                if ((i & 32) != 0) {
                    str5 = resetByEmailStartParameters.verifyEmailTemplateId;
                }
                if ((i & 64) != 0) {
                    locale = resetByEmailStartParameters.locale;
                }
                String str6 = str5;
                Locale locale2 = locale;
                String str7 = str4;
                String str8 = str3;
                return resetByEmailStartParameters.copy(str, str2, str8, num, str7, str6, locale2);
            }

            public final String component1() {
                return this.emailAddress;
            }

            public final String component2() {
                return this.discoveryRedirectUrl;
            }

            public final String component3() {
                return this.resetPasswordRedirectUrl;
            }

            public final Integer component4() {
                return this.resetPasswordExpirationMinutes;
            }

            public final String component5() {
                return this.resetPasswordTemplateId;
            }

            public final String component6() {
                return this.verifyEmailTemplateId;
            }

            public final Locale component7() {
                return this.locale;
            }

            public final ResetByEmailStartParameters copy(String str, String str2, String str3, Integer num, String str4, String str5, Locale locale) {
                str.getClass();
                return new ResetByEmailStartParameters(str, str2, str3, num, str4, str5, locale);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ResetByEmailStartParameters)) {
                    return false;
                }
                ResetByEmailStartParameters resetByEmailStartParameters = (ResetByEmailStartParameters) obj;
                return rg6.d(this.emailAddress, resetByEmailStartParameters.emailAddress) && rg6.d(this.discoveryRedirectUrl, resetByEmailStartParameters.discoveryRedirectUrl) && rg6.d(this.resetPasswordRedirectUrl, resetByEmailStartParameters.resetPasswordRedirectUrl) && rg6.d(this.resetPasswordExpirationMinutes, resetByEmailStartParameters.resetPasswordExpirationMinutes) && rg6.d(this.resetPasswordTemplateId, resetByEmailStartParameters.resetPasswordTemplateId) && rg6.d(this.verifyEmailTemplateId, resetByEmailStartParameters.verifyEmailTemplateId) && this.locale == resetByEmailStartParameters.locale;
            }

            public final String getDiscoveryRedirectUrl() {
                return this.discoveryRedirectUrl;
            }

            public final String getEmailAddress() {
                return this.emailAddress;
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final Integer getResetPasswordExpirationMinutes() {
                return this.resetPasswordExpirationMinutes;
            }

            public final String getResetPasswordRedirectUrl() {
                return this.resetPasswordRedirectUrl;
            }

            public final String getResetPasswordTemplateId() {
                return this.resetPasswordTemplateId;
            }

            public final String getVerifyEmailTemplateId() {
                return this.verifyEmailTemplateId;
            }

            public int hashCode() {
                int iHashCode = this.emailAddress.hashCode() * 31;
                String str = this.discoveryRedirectUrl;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.resetPasswordRedirectUrl;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                Integer num = this.resetPasswordExpirationMinutes;
                int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
                String str3 = this.resetPasswordTemplateId;
                int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.verifyEmailTemplateId;
                int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
                Locale locale = this.locale;
                return iHashCode6 + (locale != null ? locale.hashCode() : 0);
            }

            public String toString() {
                String str = this.emailAddress;
                String str2 = this.discoveryRedirectUrl;
                String str3 = this.resetPasswordRedirectUrl;
                Integer num = this.resetPasswordExpirationMinutes;
                String str4 = this.resetPasswordTemplateId;
                String str5 = this.verifyEmailTemplateId;
                Locale locale = this.locale;
                StringBuilder sbO = ch0.o("ResetByEmailStartParameters(emailAddress=", str, ", discoveryRedirectUrl=", str2, ", resetPasswordRedirectUrl=");
                sbO.append(str3);
                sbO.append(", resetPasswordExpirationMinutes=");
                sbO.append(num);
                sbO.append(", resetPasswordTemplateId=");
                qq6.o(sbO, str4, ", verifyEmailTemplateId=", str5, ", locale=");
                return ch0.k(sbO, locale, ")");
            }

            public ResetByEmailStartParameters(String str, String str2, String str3, Integer num, String str4, String str5, Locale locale) {
                str.getClass();
                this.emailAddress = str;
                this.discoveryRedirectUrl = str2;
                this.resetPasswordRedirectUrl = str3;
                this.resetPasswordExpirationMinutes = num;
                this.resetPasswordTemplateId = str4;
                this.verifyEmailTemplateId = str5;
                this.locale = locale;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class ResetBySessionParameters {
        public static final int $stable = 0;
        private final Locale locale;
        private final String organizationId;
        private final String password;

        public ResetBySessionParameters(String str, String str2, Locale locale) {
            str.getClass();
            str2.getClass();
            this.organizationId = str;
            this.password = str2;
            this.locale = locale;
        }

        public static /* synthetic */ ResetBySessionParameters copy$default(ResetBySessionParameters resetBySessionParameters, String str, String str2, Locale locale, int i, Object obj) {
            if ((i & 1) != 0) {
                str = resetBySessionParameters.organizationId;
            }
            if ((i & 2) != 0) {
                str2 = resetBySessionParameters.password;
            }
            if ((i & 4) != 0) {
                locale = resetBySessionParameters.locale;
            }
            return resetBySessionParameters.copy(str, str2, locale);
        }

        public final String component1() {
            return this.organizationId;
        }

        public final String component2() {
            return this.password;
        }

        public final Locale component3() {
            return this.locale;
        }

        public final ResetBySessionParameters copy(String str, String str2, Locale locale) {
            str.getClass();
            str2.getClass();
            return new ResetBySessionParameters(str, str2, locale);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ResetBySessionParameters)) {
                return false;
            }
            ResetBySessionParameters resetBySessionParameters = (ResetBySessionParameters) obj;
            return rg6.d(this.organizationId, resetBySessionParameters.organizationId) && rg6.d(this.password, resetBySessionParameters.password) && this.locale == resetBySessionParameters.locale;
        }

        public final Locale getLocale() {
            return this.locale;
        }

        public final String getOrganizationId() {
            return this.organizationId;
        }

        public final String getPassword() {
            return this.password;
        }

        public int hashCode() {
            int iH = ksb.h(this.organizationId.hashCode() * 31, 31, this.password);
            Locale locale = this.locale;
            return iH + (locale == null ? 0 : locale.hashCode());
        }

        public String toString() {
            String str = this.organizationId;
            String str2 = this.password;
            return ch0.k(ch0.o("ResetBySessionParameters(organizationId=", str, ", password=", str2, ", locale="), this.locale, ")");
        }

        public /* synthetic */ ResetBySessionParameters(String str, String str2, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : locale);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class ResetByEmailParameters {
        public static final int $stable = 0;
        private final Locale locale;
        private final String password;
        private final int sessionDurationMinutes;
        private final String token;

        public /* synthetic */ ResetByEmailParameters(String str, String str2, int i, Locale locale, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i2 & 4) != 0 ? StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getOptions$sdk_release().getDefaultSessionDuration() : i, (i2 & 8) != 0 ? null : locale);
        }

        public static /* synthetic */ ResetByEmailParameters copy$default(ResetByEmailParameters resetByEmailParameters, String str, String str2, int i, Locale locale, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = resetByEmailParameters.token;
            }
            if ((i2 & 2) != 0) {
                str2 = resetByEmailParameters.password;
            }
            if ((i2 & 4) != 0) {
                i = resetByEmailParameters.sessionDurationMinutes;
            }
            if ((i2 & 8) != 0) {
                locale = resetByEmailParameters.locale;
            }
            return resetByEmailParameters.copy(str, str2, i, locale);
        }

        public final String component1() {
            return this.token;
        }

        public final String component2() {
            return this.password;
        }

        public final int component3() {
            return this.sessionDurationMinutes;
        }

        public final Locale component4() {
            return this.locale;
        }

        public final ResetByEmailParameters copy(String str, String str2, int i, Locale locale) {
            str.getClass();
            str2.getClass();
            return new ResetByEmailParameters(str, str2, i, locale);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ResetByEmailParameters)) {
                return false;
            }
            ResetByEmailParameters resetByEmailParameters = (ResetByEmailParameters) obj;
            return rg6.d(this.token, resetByEmailParameters.token) && rg6.d(this.password, resetByEmailParameters.password) && this.sessionDurationMinutes == resetByEmailParameters.sessionDurationMinutes && this.locale == resetByEmailParameters.locale;
        }

        public final Locale getLocale() {
            return this.locale;
        }

        public final String getPassword() {
            return this.password;
        }

        public final int getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
        }

        public final String getToken() {
            return this.token;
        }

        public int hashCode() {
            int iC = px3.c(this.sessionDurationMinutes, ksb.h(this.token.hashCode() * 31, 31, this.password), 31);
            Locale locale = this.locale;
            return iC + (locale == null ? 0 : locale.hashCode());
        }

        public String toString() {
            String str = this.token;
            String str2 = this.password;
            int i = this.sessionDurationMinutes;
            Locale locale = this.locale;
            StringBuilder sbO = ch0.o("ResetByEmailParameters(token=", str, ", password=", str2, ", sessionDurationMinutes=");
            sbO.append(i);
            sbO.append(", locale=");
            sbO.append(locale);
            sbO.append(")");
            return sbO.toString();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ResetByEmailParameters(String str, String str2, int i) {
            this(str, str2, i, null, 8, null);
            str.getClass();
            str2.getClass();
        }

        public ResetByEmailParameters(String str, String str2, int i, Locale locale) {
            str.getClass();
            str2.getClass();
            this.token = str;
            this.password = str2;
            this.sessionDurationMinutes = i;
            this.locale = locale;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ResetByEmailParameters(String str, String str2) {
            this(str, str2, 0, null, 12, null);
            str.getClass();
            str2.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class AuthParameters {
        public static final int $stable = 0;
        private final String emailAddress;
        private final Locale locale;
        private final String organizationId;
        private final String password;
        private final int sessionDurationMinutes;

        public /* synthetic */ AuthParameters(String str, String str2, String str3, int i, Locale locale, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i2 & 8) != 0 ? StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getOptions$sdk_release().getDefaultSessionDuration() : i, (i2 & 16) != 0 ? null : locale);
        }

        public static /* synthetic */ AuthParameters copy$default(AuthParameters authParameters, String str, String str2, String str3, int i, Locale locale, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = authParameters.organizationId;
            }
            if ((i2 & 2) != 0) {
                str2 = authParameters.emailAddress;
            }
            if ((i2 & 4) != 0) {
                str3 = authParameters.password;
            }
            if ((i2 & 8) != 0) {
                i = authParameters.sessionDurationMinutes;
            }
            if ((i2 & 16) != 0) {
                locale = authParameters.locale;
            }
            Locale locale2 = locale;
            String str4 = str3;
            return authParameters.copy(str, str2, str4, i, locale2);
        }

        public final String component1() {
            return this.organizationId;
        }

        public final String component2() {
            return this.emailAddress;
        }

        public final String component3() {
            return this.password;
        }

        public final int component4() {
            return this.sessionDurationMinutes;
        }

        public final Locale component5() {
            return this.locale;
        }

        public final AuthParameters copy(String str, String str2, String str3, int i, Locale locale) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            return new AuthParameters(str, str2, str3, i, locale);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AuthParameters)) {
                return false;
            }
            AuthParameters authParameters = (AuthParameters) obj;
            return rg6.d(this.organizationId, authParameters.organizationId) && rg6.d(this.emailAddress, authParameters.emailAddress) && rg6.d(this.password, authParameters.password) && this.sessionDurationMinutes == authParameters.sessionDurationMinutes && this.locale == authParameters.locale;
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

        public final String getPassword() {
            return this.password;
        }

        public final int getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
        }

        public int hashCode() {
            int iC = px3.c(this.sessionDurationMinutes, ksb.h(ksb.h(this.organizationId.hashCode() * 31, 31, this.emailAddress), 31, this.password), 31);
            Locale locale = this.locale;
            return iC + (locale == null ? 0 : locale.hashCode());
        }

        public String toString() {
            String str = this.organizationId;
            String str2 = this.emailAddress;
            String str3 = this.password;
            int i = this.sessionDurationMinutes;
            Locale locale = this.locale;
            StringBuilder sbO = ch0.o("AuthParameters(organizationId=", str, ", emailAddress=", str2, ", password=");
            sbO.append(str3);
            sbO.append(", sessionDurationMinutes=");
            sbO.append(i);
            sbO.append(", locale=");
            return ch0.k(sbO, locale, ")");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AuthParameters(String str, String str2, String str3, int i) {
            this(str, str2, str3, i, null, 16, null);
            ih1.x(str, str2, str3);
        }

        public AuthParameters(String str, String str2, String str3, int i, Locale locale) {
            ih1.x(str, str2, str3);
            this.organizationId = str;
            this.emailAddress = str2;
            this.password = str3;
            this.sessionDurationMinutes = i;
            this.locale = locale;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AuthParameters(String str, String str2, String str3) {
            this(str, str2, str3, 0, null, 24, null);
            ih1.x(str, str2, str3);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class ResetByExistingPasswordParameters {
        public static final int $stable = 0;
        private final String emailAddress;
        private final String existingPassword;
        private final Locale locale;
        private final String newPassword;
        private final String organizationId;
        private final int sessionDurationMinutes;

        public /* synthetic */ ResetByExistingPasswordParameters(String str, String str2, String str3, String str4, int i, Locale locale, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, (i2 & 16) != 0 ? StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getOptions$sdk_release().getDefaultSessionDuration() : i, (i2 & 32) != 0 ? null : locale);
        }

        public static /* synthetic */ ResetByExistingPasswordParameters copy$default(ResetByExistingPasswordParameters resetByExistingPasswordParameters, String str, String str2, String str3, String str4, int i, Locale locale, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = resetByExistingPasswordParameters.organizationId;
            }
            if ((i2 & 2) != 0) {
                str2 = resetByExistingPasswordParameters.emailAddress;
            }
            if ((i2 & 4) != 0) {
                str3 = resetByExistingPasswordParameters.existingPassword;
            }
            if ((i2 & 8) != 0) {
                str4 = resetByExistingPasswordParameters.newPassword;
            }
            if ((i2 & 16) != 0) {
                i = resetByExistingPasswordParameters.sessionDurationMinutes;
            }
            if ((i2 & 32) != 0) {
                locale = resetByExistingPasswordParameters.locale;
            }
            int i3 = i;
            Locale locale2 = locale;
            return resetByExistingPasswordParameters.copy(str, str2, str3, str4, i3, locale2);
        }

        public final String component1() {
            return this.organizationId;
        }

        public final String component2() {
            return this.emailAddress;
        }

        public final String component3() {
            return this.existingPassword;
        }

        public final String component4() {
            return this.newPassword;
        }

        public final int component5() {
            return this.sessionDurationMinutes;
        }

        public final Locale component6() {
            return this.locale;
        }

        public final ResetByExistingPasswordParameters copy(String str, String str2, String str3, String str4, int i, Locale locale) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            str4.getClass();
            return new ResetByExistingPasswordParameters(str, str2, str3, str4, i, locale);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ResetByExistingPasswordParameters)) {
                return false;
            }
            ResetByExistingPasswordParameters resetByExistingPasswordParameters = (ResetByExistingPasswordParameters) obj;
            return rg6.d(this.organizationId, resetByExistingPasswordParameters.organizationId) && rg6.d(this.emailAddress, resetByExistingPasswordParameters.emailAddress) && rg6.d(this.existingPassword, resetByExistingPasswordParameters.existingPassword) && rg6.d(this.newPassword, resetByExistingPasswordParameters.newPassword) && this.sessionDurationMinutes == resetByExistingPasswordParameters.sessionDurationMinutes && this.locale == resetByExistingPasswordParameters.locale;
        }

        public final String getEmailAddress() {
            return this.emailAddress;
        }

        public final String getExistingPassword() {
            return this.existingPassword;
        }

        public final Locale getLocale() {
            return this.locale;
        }

        public final String getNewPassword() {
            return this.newPassword;
        }

        public final String getOrganizationId() {
            return this.organizationId;
        }

        public final int getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
        }

        public int hashCode() {
            int iC = px3.c(this.sessionDurationMinutes, ksb.h(ksb.h(ksb.h(this.organizationId.hashCode() * 31, 31, this.emailAddress), 31, this.existingPassword), 31, this.newPassword), 31);
            Locale locale = this.locale;
            return iC + (locale == null ? 0 : locale.hashCode());
        }

        public String toString() {
            String str = this.organizationId;
            String str2 = this.emailAddress;
            String str3 = this.existingPassword;
            String str4 = this.newPassword;
            int i = this.sessionDurationMinutes;
            Locale locale = this.locale;
            StringBuilder sbO = ch0.o("ResetByExistingPasswordParameters(organizationId=", str, ", emailAddress=", str2, ", existingPassword=");
            qq6.o(sbO, str3, ", newPassword=", str4, ", sessionDurationMinutes=");
            sbO.append(i);
            sbO.append(", locale=");
            sbO.append(locale);
            sbO.append(")");
            return sbO.toString();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ResetByExistingPasswordParameters(String str, String str2, String str3, String str4, int i) {
            this(str, str2, str3, str4, i, null, 32, null);
            str.getClass();
            str2.getClass();
            str3.getClass();
            str4.getClass();
        }

        public ResetByExistingPasswordParameters(String str, String str2, String str3, String str4, int i, Locale locale) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            str4.getClass();
            this.organizationId = str;
            this.emailAddress = str2;
            this.existingPassword = str3;
            this.newPassword = str4;
            this.sessionDurationMinutes = i;
            this.locale = locale;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ResetByExistingPasswordParameters(String str, String str2, String str3, String str4) {
            this(str, str2, str3, str4, 0, null, 48, null);
            str.getClass();
            str2.getClass();
            str3.getClass();
            str4.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class ResetByEmailStartParameters {
        public static final int $stable = 0;
        private final String emailAddress;
        private final Locale locale;
        private final String loginRedirectUrl;
        private final String organizationId;
        private final Integer resetPasswordExpirationMinutes;
        private final String resetPasswordRedirectUrl;
        private final String resetPasswordTemplateId;
        private final String verifyEmailTemplateId;

        public /* synthetic */ ResetByEmailStartParameters(String str, String str2, String str3, String str4, Integer num, String str5, String str6, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : locale);
        }

        public static /* synthetic */ ResetByEmailStartParameters copy$default(ResetByEmailStartParameters resetByEmailStartParameters, String str, String str2, String str3, String str4, Integer num, String str5, String str6, Locale locale, int i, Object obj) {
            if ((i & 1) != 0) {
                str = resetByEmailStartParameters.organizationId;
            }
            if ((i & 2) != 0) {
                str2 = resetByEmailStartParameters.emailAddress;
            }
            if ((i & 4) != 0) {
                str3 = resetByEmailStartParameters.loginRedirectUrl;
            }
            if ((i & 8) != 0) {
                str4 = resetByEmailStartParameters.resetPasswordRedirectUrl;
            }
            if ((i & 16) != 0) {
                num = resetByEmailStartParameters.resetPasswordExpirationMinutes;
            }
            if ((i & 32) != 0) {
                str5 = resetByEmailStartParameters.resetPasswordTemplateId;
            }
            if ((i & 64) != 0) {
                str6 = resetByEmailStartParameters.verifyEmailTemplateId;
            }
            if ((i & 128) != 0) {
                locale = resetByEmailStartParameters.locale;
            }
            String str7 = str6;
            Locale locale2 = locale;
            Integer num2 = num;
            String str8 = str5;
            return resetByEmailStartParameters.copy(str, str2, str3, str4, num2, str8, str7, locale2);
        }

        public final String component1() {
            return this.organizationId;
        }

        public final String component2() {
            return this.emailAddress;
        }

        public final String component3() {
            return this.loginRedirectUrl;
        }

        public final String component4() {
            return this.resetPasswordRedirectUrl;
        }

        public final Integer component5() {
            return this.resetPasswordExpirationMinutes;
        }

        public final String component6() {
            return this.resetPasswordTemplateId;
        }

        public final String component7() {
            return this.verifyEmailTemplateId;
        }

        public final Locale component8() {
            return this.locale;
        }

        public final ResetByEmailStartParameters copy(String str, String str2, String str3, String str4, Integer num, String str5, String str6, Locale locale) {
            str.getClass();
            str2.getClass();
            return new ResetByEmailStartParameters(str, str2, str3, str4, num, str5, str6, locale);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ResetByEmailStartParameters)) {
                return false;
            }
            ResetByEmailStartParameters resetByEmailStartParameters = (ResetByEmailStartParameters) obj;
            return rg6.d(this.organizationId, resetByEmailStartParameters.organizationId) && rg6.d(this.emailAddress, resetByEmailStartParameters.emailAddress) && rg6.d(this.loginRedirectUrl, resetByEmailStartParameters.loginRedirectUrl) && rg6.d(this.resetPasswordRedirectUrl, resetByEmailStartParameters.resetPasswordRedirectUrl) && rg6.d(this.resetPasswordExpirationMinutes, resetByEmailStartParameters.resetPasswordExpirationMinutes) && rg6.d(this.resetPasswordTemplateId, resetByEmailStartParameters.resetPasswordTemplateId) && rg6.d(this.verifyEmailTemplateId, resetByEmailStartParameters.verifyEmailTemplateId) && this.locale == resetByEmailStartParameters.locale;
        }

        public final String getEmailAddress() {
            return this.emailAddress;
        }

        public final Locale getLocale() {
            return this.locale;
        }

        public final String getLoginRedirectUrl() {
            return this.loginRedirectUrl;
        }

        public final String getOrganizationId() {
            return this.organizationId;
        }

        public final Integer getResetPasswordExpirationMinutes() {
            return this.resetPasswordExpirationMinutes;
        }

        public final String getResetPasswordRedirectUrl() {
            return this.resetPasswordRedirectUrl;
        }

        public final String getResetPasswordTemplateId() {
            return this.resetPasswordTemplateId;
        }

        public final String getVerifyEmailTemplateId() {
            return this.verifyEmailTemplateId;
        }

        public int hashCode() {
            int iH = ksb.h(this.organizationId.hashCode() * 31, 31, this.emailAddress);
            String str = this.loginRedirectUrl;
            int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.resetPasswordRedirectUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.resetPasswordExpirationMinutes;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            String str3 = this.resetPasswordTemplateId;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.verifyEmailTemplateId;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Locale locale = this.locale;
            return iHashCode5 + (locale != null ? locale.hashCode() : 0);
        }

        public String toString() {
            String str = this.organizationId;
            String str2 = this.emailAddress;
            String str3 = this.loginRedirectUrl;
            String str4 = this.resetPasswordRedirectUrl;
            Integer num = this.resetPasswordExpirationMinutes;
            String str5 = this.resetPasswordTemplateId;
            String str6 = this.verifyEmailTemplateId;
            Locale locale = this.locale;
            StringBuilder sbO = ch0.o("ResetByEmailStartParameters(organizationId=", str, ", emailAddress=", str2, ", loginRedirectUrl=");
            qq6.o(sbO, str3, ", resetPasswordRedirectUrl=", str4, ", resetPasswordExpirationMinutes=");
            sbO.append(num);
            sbO.append(", resetPasswordTemplateId=");
            sbO.append(str5);
            sbO.append(", verifyEmailTemplateId=");
            sbO.append(str6);
            sbO.append(", locale=");
            sbO.append(locale);
            sbO.append(")");
            return sbO.toString();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ResetByEmailStartParameters(String str, String str2, String str3) {
            this(str, str2, str3, null, null, null, null, null, 248, null);
            str.getClass();
            str2.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ResetByEmailStartParameters(String str, String str2, String str3, String str4) {
            this(str, str2, str3, str4, null, null, null, null, 240, null);
            str.getClass();
            str2.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ResetByEmailStartParameters(String str, String str2, String str3, String str4, Integer num) {
            this(str, str2, str3, str4, num, null, null, null, 224, null);
            str.getClass();
            str2.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ResetByEmailStartParameters(String str, String str2, String str3, String str4, Integer num, String str5) {
            this(str, str2, str3, str4, num, str5, null, null, 192, null);
            str.getClass();
            str2.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ResetByEmailStartParameters(String str, String str2, String str3, String str4, Integer num, String str5, String str6) {
            this(str, str2, str3, str4, num, str5, str6, null, 128, null);
            str.getClass();
            str2.getClass();
        }

        public ResetByEmailStartParameters(String str, String str2, String str3, String str4, Integer num, String str5, String str6, Locale locale) {
            str.getClass();
            str2.getClass();
            this.organizationId = str;
            this.emailAddress = str2;
            this.loginRedirectUrl = str3;
            this.resetPasswordRedirectUrl = str4;
            this.resetPasswordExpirationMinutes = num;
            this.resetPasswordTemplateId = str5;
            this.verifyEmailTemplateId = str6;
            this.locale = locale;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ResetByEmailStartParameters(String str, String str2) {
            this(str, str2, null, null, null, null, null, null, 252, null);
            str.getClass();
            str2.getClass();
        }
    }
}
