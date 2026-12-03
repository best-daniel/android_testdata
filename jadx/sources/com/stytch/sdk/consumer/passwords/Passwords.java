package com.stytch.sdk.consumer.passwords;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.common.network.models.BasicData;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.network.models.B2CPasswordsAuthenticateResponseData;
import com.stytch.sdk.consumer.network.models.CreateResponse;
import com.stytch.sdk.consumer.network.models.PasswordsEmailResetResponseData;
import com.stytch.sdk.consumer.network.models.PasswordsExistingPasswordResetResponseData;
import com.stytch.sdk.consumer.network.models.PasswordsSessionResetResponseData;
import com.stytch.sdk.consumer.network.models.StrengthCheckResponse;
import defpackage.ch0;
import defpackage.ih1;
import defpackage.jf3;
import defpackage.ksb;
import defpackage.oe9;
import defpackage.px3;
import defpackage.rg6;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface Passwords {
    Object authenticate(AuthParameters authParameters, jf3<? super StytchResult<B2CPasswordsAuthenticateResponseData>> jf3Var);

    void authenticate(AuthParameters authParameters, Function1 function1);

    CompletableFuture<StytchResult<B2CPasswordsAuthenticateResponseData>> authenticateCompletable(AuthParameters authParameters);

    Object create(CreateParameters createParameters, jf3<? super StytchResult<CreateResponse>> jf3Var);

    void create(CreateParameters createParameters, Function1 function1);

    CompletableFuture<StytchResult<CreateResponse>> createCompletable(CreateParameters createParameters);

    Object resetByEmail(ResetByEmailParameters resetByEmailParameters, jf3<? super StytchResult<PasswordsEmailResetResponseData>> jf3Var);

    void resetByEmail(ResetByEmailParameters resetByEmailParameters, Function1 function1);

    CompletableFuture<StytchResult<PasswordsEmailResetResponseData>> resetByEmailCompletable(ResetByEmailParameters resetByEmailParameters);

    Object resetByEmailStart(ResetByEmailStartParameters resetByEmailStartParameters, jf3<? super StytchResult<BasicData>> jf3Var);

    void resetByEmailStart(ResetByEmailStartParameters resetByEmailStartParameters, Function1 function1);

    CompletableFuture<StytchResult<BasicData>> resetByEmailStartCompletable(ResetByEmailStartParameters resetByEmailStartParameters);

    Object resetByExistingPassword(ResetByExistingPasswordParameters resetByExistingPasswordParameters, jf3<? super StytchResult<PasswordsExistingPasswordResetResponseData>> jf3Var);

    void resetByExistingPassword(ResetByExistingPasswordParameters resetByExistingPasswordParameters, Function1 function1);

    CompletableFuture<StytchResult<PasswordsExistingPasswordResetResponseData>> resetByExistingPasswordCompletable(ResetByExistingPasswordParameters resetByExistingPasswordParameters);

    Object resetBySession(ResetBySessionParameters resetBySessionParameters, jf3<? super StytchResult<PasswordsSessionResetResponseData>> jf3Var);

    void resetBySession(ResetBySessionParameters resetBySessionParameters, Function1 function1);

    CompletableFuture<StytchResult<PasswordsSessionResetResponseData>> resetBySessionCompletable(ResetBySessionParameters resetBySessionParameters);

    Object strengthCheck(StrengthCheckParameters strengthCheckParameters, jf3<? super StytchResult<StrengthCheckResponse>> jf3Var);

    void strengthCheck(StrengthCheckParameters strengthCheckParameters, Function1 function1);

    CompletableFuture<StytchResult<StrengthCheckResponse>> strengthCheckCompletable(StrengthCheckParameters strengthCheckParameters);

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class ResetByEmailStartParameters implements Parcelable {
        private final String email;
        private final Locale locale;
        private final Integer loginExpirationMinutes;
        private final String loginRedirectUrl;
        private final Integer resetPasswordExpirationMinutes;
        private final String resetPasswordRedirectUrl;
        private final String resetPasswordTemplateId;
        public static final Parcelable.Creator<ResetByEmailStartParameters> CREATOR = new Creator();
        public static final int $stable = 8;

        public /* synthetic */ ResetByEmailStartParameters(String str, String str2, Integer num, String str3, Integer num2, String str4, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : locale);
        }

        public static /* synthetic */ ResetByEmailStartParameters copy$default(ResetByEmailStartParameters resetByEmailStartParameters, String str, String str2, Integer num, String str3, Integer num2, String str4, Locale locale, int i, Object obj) {
            if ((i & 1) != 0) {
                str = resetByEmailStartParameters.email;
            }
            if ((i & 2) != 0) {
                str2 = resetByEmailStartParameters.loginRedirectUrl;
            }
            if ((i & 4) != 0) {
                num = resetByEmailStartParameters.loginExpirationMinutes;
            }
            if ((i & 8) != 0) {
                str3 = resetByEmailStartParameters.resetPasswordRedirectUrl;
            }
            if ((i & 16) != 0) {
                num2 = resetByEmailStartParameters.resetPasswordExpirationMinutes;
            }
            if ((i & 32) != 0) {
                str4 = resetByEmailStartParameters.resetPasswordTemplateId;
            }
            if ((i & 64) != 0) {
                locale = resetByEmailStartParameters.locale;
            }
            String str5 = str4;
            Locale locale2 = locale;
            Integer num3 = num2;
            Integer num4 = num;
            return resetByEmailStartParameters.copy(str, str2, num4, str3, num3, str5, locale2);
        }

        public final String component1() {
            return this.email;
        }

        public final String component2() {
            return this.loginRedirectUrl;
        }

        public final Integer component3() {
            return this.loginExpirationMinutes;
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

        public final Locale component7() {
            return this.locale;
        }

        public final ResetByEmailStartParameters copy(String str, String str2, Integer num, String str3, Integer num2, String str4, Locale locale) {
            str.getClass();
            return new ResetByEmailStartParameters(str, str2, num, str3, num2, str4, locale);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ResetByEmailStartParameters)) {
                return false;
            }
            ResetByEmailStartParameters resetByEmailStartParameters = (ResetByEmailStartParameters) obj;
            return rg6.d(this.email, resetByEmailStartParameters.email) && rg6.d(this.loginRedirectUrl, resetByEmailStartParameters.loginRedirectUrl) && rg6.d(this.loginExpirationMinutes, resetByEmailStartParameters.loginExpirationMinutes) && rg6.d(this.resetPasswordRedirectUrl, resetByEmailStartParameters.resetPasswordRedirectUrl) && rg6.d(this.resetPasswordExpirationMinutes, resetByEmailStartParameters.resetPasswordExpirationMinutes) && rg6.d(this.resetPasswordTemplateId, resetByEmailStartParameters.resetPasswordTemplateId) && this.locale == resetByEmailStartParameters.locale;
        }

        public final String getEmail() {
            return this.email;
        }

        public final Locale getLocale() {
            return this.locale;
        }

        public final Integer getLoginExpirationMinutes() {
            return this.loginExpirationMinutes;
        }

        public final String getLoginRedirectUrl() {
            return this.loginRedirectUrl;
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

        public int hashCode() {
            int iHashCode = this.email.hashCode() * 31;
            String str = this.loginRedirectUrl;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.loginExpirationMinutes;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            String str2 = this.resetPasswordRedirectUrl;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num2 = this.resetPasswordExpirationMinutes;
            int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str3 = this.resetPasswordTemplateId;
            int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Locale locale = this.locale;
            return iHashCode6 + (locale != null ? locale.hashCode() : 0);
        }

        public String toString() {
            String str = this.email;
            String str2 = this.loginRedirectUrl;
            Integer num = this.loginExpirationMinutes;
            String str3 = this.resetPasswordRedirectUrl;
            Integer num2 = this.resetPasswordExpirationMinutes;
            String str4 = this.resetPasswordTemplateId;
            Locale locale = this.locale;
            StringBuilder sbO = ch0.o("ResetByEmailStartParameters(email=", str, ", loginRedirectUrl=", str2, ", loginExpirationMinutes=");
            sbO.append(num);
            sbO.append(", resetPasswordRedirectUrl=");
            sbO.append(str3);
            sbO.append(", resetPasswordExpirationMinutes=");
            sbO.append(num2);
            sbO.append(", resetPasswordTemplateId=");
            sbO.append(str4);
            sbO.append(", locale=");
            return ch0.k(sbO, locale, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.email);
            parcel.writeString(this.loginRedirectUrl);
            Integer num = this.loginExpirationMinutes;
            if (num == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num.intValue());
            }
            parcel.writeString(this.resetPasswordRedirectUrl);
            Integer num2 = this.resetPasswordExpirationMinutes;
            if (num2 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num2.intValue());
            }
            parcel.writeString(this.resetPasswordTemplateId);
            Locale locale = this.locale;
            if (locale == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeString(locale.name());
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<ResetByEmailStartParameters> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ResetByEmailStartParameters createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new ResetByEmailStartParameters(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readInt() != 0 ? Locale.valueOf(parcel.readString()) : null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ResetByEmailStartParameters[] newArray(int i) {
                return new ResetByEmailStartParameters[i];
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ResetByEmailStartParameters(String str, String str2) {
            this(str, str2, null, null, null, null, null, 124, null);
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ResetByEmailStartParameters(String str, String str2, Integer num) {
            this(str, str2, num, null, null, null, null, 120, null);
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ResetByEmailStartParameters(String str, String str2, Integer num, String str3) {
            this(str, str2, num, str3, null, null, null, 112, null);
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ResetByEmailStartParameters(String str, String str2, Integer num, String str3, Integer num2) {
            this(str, str2, num, str3, num2, null, null, 96, null);
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ResetByEmailStartParameters(String str, String str2, Integer num, String str3, Integer num2, String str4) {
            this(str, str2, num, str3, num2, str4, null, 64, null);
            str.getClass();
        }

        public ResetByEmailStartParameters(String str, String str2, Integer num, String str3, Integer num2, String str4, Locale locale) {
            str.getClass();
            this.email = str;
            this.loginRedirectUrl = str2;
            this.loginExpirationMinutes = num;
            this.resetPasswordRedirectUrl = str3;
            this.resetPasswordExpirationMinutes = num2;
            this.resetPasswordTemplateId = str4;
            this.locale = locale;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ResetByEmailStartParameters(String str) {
            this(str, null, null, null, null, null, null, 126, null);
            str.getClass();
        }
    }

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
    @JacocoExcludeGenerated
    public static final class ResetByExistingPasswordParameters {
        public static final int $stable = 0;
        private final String email;
        private final String existingPassword;
        private final String newPassword;
        private final int sessionDurationMinutes;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ResetByExistingPasswordParameters(String str, String str2, String str3) {
            this(str, str2, str3, 0, 8, null);
            ih1.x(str, str2, str3);
        }

        public static /* synthetic */ ResetByExistingPasswordParameters copy$default(ResetByExistingPasswordParameters resetByExistingPasswordParameters, String str, String str2, String str3, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = resetByExistingPasswordParameters.email;
            }
            if ((i2 & 2) != 0) {
                str2 = resetByExistingPasswordParameters.existingPassword;
            }
            if ((i2 & 4) != 0) {
                str3 = resetByExistingPasswordParameters.newPassword;
            }
            if ((i2 & 8) != 0) {
                i = resetByExistingPasswordParameters.sessionDurationMinutes;
            }
            return resetByExistingPasswordParameters.copy(str, str2, str3, i);
        }

        public final String component1() {
            return this.email;
        }

        public final String component2() {
            return this.existingPassword;
        }

        public final String component3() {
            return this.newPassword;
        }

        public final int component4() {
            return this.sessionDurationMinutes;
        }

        public final ResetByExistingPasswordParameters copy(String str, String str2, String str3, int i) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            return new ResetByExistingPasswordParameters(str, str2, str3, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ResetByExistingPasswordParameters)) {
                return false;
            }
            ResetByExistingPasswordParameters resetByExistingPasswordParameters = (ResetByExistingPasswordParameters) obj;
            return rg6.d(this.email, resetByExistingPasswordParameters.email) && rg6.d(this.existingPassword, resetByExistingPasswordParameters.existingPassword) && rg6.d(this.newPassword, resetByExistingPasswordParameters.newPassword) && this.sessionDurationMinutes == resetByExistingPasswordParameters.sessionDurationMinutes;
        }

        public final String getEmail() {
            return this.email;
        }

        public final String getExistingPassword() {
            return this.existingPassword;
        }

        public final String getNewPassword() {
            return this.newPassword;
        }

        public final int getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
        }

        public int hashCode() {
            return Integer.hashCode(this.sessionDurationMinutes) + ksb.h(ksb.h(this.email.hashCode() * 31, 31, this.existingPassword), 31, this.newPassword);
        }

        public String toString() {
            String str = this.email;
            String str2 = this.existingPassword;
            String str3 = this.newPassword;
            int i = this.sessionDurationMinutes;
            StringBuilder sbO = ch0.o("ResetByExistingPasswordParameters(email=", str, ", existingPassword=", str2, ", newPassword=");
            sbO.append(str3);
            sbO.append(", sessionDurationMinutes=");
            sbO.append(i);
            sbO.append(")");
            return sbO.toString();
        }

        public ResetByExistingPasswordParameters(String str, String str2, String str3, int i) {
            ih1.x(str, str2, str3);
            this.email = str;
            this.existingPassword = str2;
            this.newPassword = str3;
            this.sessionDurationMinutes = i;
        }

        public /* synthetic */ ResetByExistingPasswordParameters(String str, String str2, String str3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i2 & 8) != 0 ? oe9.g(StytchClient.INSTANCE) : i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class AuthParameters {
        public static final int $stable = 0;
        private final String email;
        private final String password;
        private final int sessionDurationMinutes;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AuthParameters(String str, String str2) {
            this(str, str2, 0, 4, null);
            str.getClass();
            str2.getClass();
        }

        public static /* synthetic */ AuthParameters copy$default(AuthParameters authParameters, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = authParameters.email;
            }
            if ((i2 & 2) != 0) {
                str2 = authParameters.password;
            }
            if ((i2 & 4) != 0) {
                i = authParameters.sessionDurationMinutes;
            }
            return authParameters.copy(str, str2, i);
        }

        public final String component1() {
            return this.email;
        }

        public final String component2() {
            return this.password;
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
            return rg6.d(this.email, authParameters.email) && rg6.d(this.password, authParameters.password) && this.sessionDurationMinutes == authParameters.sessionDurationMinutes;
        }

        public final String getEmail() {
            return this.email;
        }

        public final String getPassword() {
            return this.password;
        }

        public final int getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
        }

        public int hashCode() {
            return Integer.hashCode(this.sessionDurationMinutes) + ksb.h(this.email.hashCode() * 31, 31, this.password);
        }

        public String toString() {
            return ch0.h(this.sessionDurationMinutes, ")", ch0.o("AuthParameters(email=", this.email, ", password=", this.password, ", sessionDurationMinutes="));
        }

        public AuthParameters(String str, String str2, int i) {
            str.getClass();
            str2.getClass();
            this.email = str;
            this.password = str2;
            this.sessionDurationMinutes = i;
        }

        public /* synthetic */ AuthParameters(String str, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i2 & 4) != 0 ? oe9.g(StytchClient.INSTANCE) : i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class CreateParameters {
        public static final int $stable = 0;
        private final String email;
        private final String password;
        private final int sessionDurationMinutes;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public CreateParameters(String str, String str2) {
            this(str, str2, 0, 4, null);
            str.getClass();
            str2.getClass();
        }

        public static /* synthetic */ CreateParameters copy$default(CreateParameters createParameters, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = createParameters.email;
            }
            if ((i2 & 2) != 0) {
                str2 = createParameters.password;
            }
            if ((i2 & 4) != 0) {
                i = createParameters.sessionDurationMinutes;
            }
            return createParameters.copy(str, str2, i);
        }

        public final String component1() {
            return this.email;
        }

        public final String component2() {
            return this.password;
        }

        public final int component3() {
            return this.sessionDurationMinutes;
        }

        public final CreateParameters copy(String str, String str2, int i) {
            str.getClass();
            str2.getClass();
            return new CreateParameters(str, str2, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CreateParameters)) {
                return false;
            }
            CreateParameters createParameters = (CreateParameters) obj;
            return rg6.d(this.email, createParameters.email) && rg6.d(this.password, createParameters.password) && this.sessionDurationMinutes == createParameters.sessionDurationMinutes;
        }

        public final String getEmail() {
            return this.email;
        }

        public final String getPassword() {
            return this.password;
        }

        public final int getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
        }

        public int hashCode() {
            return Integer.hashCode(this.sessionDurationMinutes) + ksb.h(this.email.hashCode() * 31, 31, this.password);
        }

        public String toString() {
            return ch0.h(this.sessionDurationMinutes, ")", ch0.o("CreateParameters(email=", this.email, ", password=", this.password, ", sessionDurationMinutes="));
        }

        public CreateParameters(String str, String str2, int i) {
            str.getClass();
            str2.getClass();
            this.email = str;
            this.password = str2;
            this.sessionDurationMinutes = i;
        }

        public /* synthetic */ CreateParameters(String str, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i2 & 4) != 0 ? oe9.g(StytchClient.INSTANCE) : i);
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
            this(str, str2, (i2 & 4) != 0 ? oe9.g(StytchClient.INSTANCE) : i, (i2 & 8) != 0 ? null : locale);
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
    public static final class ResetBySessionParameters {
        public static final int $stable = 0;
        private final Locale locale;
        private final String password;
        private final int sessionDurationMinutes;

        public /* synthetic */ ResetBySessionParameters(String str, int i, Locale locale, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? oe9.g(StytchClient.INSTANCE) : i, (i2 & 4) != 0 ? null : locale);
        }

        public static /* synthetic */ ResetBySessionParameters copy$default(ResetBySessionParameters resetBySessionParameters, String str, int i, Locale locale, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = resetBySessionParameters.password;
            }
            if ((i2 & 2) != 0) {
                i = resetBySessionParameters.sessionDurationMinutes;
            }
            if ((i2 & 4) != 0) {
                locale = resetBySessionParameters.locale;
            }
            return resetBySessionParameters.copy(str, i, locale);
        }

        public final String component1() {
            return this.password;
        }

        public final int component2() {
            return this.sessionDurationMinutes;
        }

        public final Locale component3() {
            return this.locale;
        }

        public final ResetBySessionParameters copy(String str, int i, Locale locale) {
            str.getClass();
            return new ResetBySessionParameters(str, i, locale);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ResetBySessionParameters)) {
                return false;
            }
            ResetBySessionParameters resetBySessionParameters = (ResetBySessionParameters) obj;
            return rg6.d(this.password, resetBySessionParameters.password) && this.sessionDurationMinutes == resetBySessionParameters.sessionDurationMinutes && this.locale == resetBySessionParameters.locale;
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

        public int hashCode() {
            int iC = px3.c(this.sessionDurationMinutes, this.password.hashCode() * 31, 31);
            Locale locale = this.locale;
            return iC + (locale == null ? 0 : locale.hashCode());
        }

        public String toString() {
            String str = this.password;
            int i = this.sessionDurationMinutes;
            return ch0.k(ch0.m(i, "ResetBySessionParameters(password=", str, ", sessionDurationMinutes=", ", locale="), this.locale, ")");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ResetBySessionParameters(String str, int i) {
            this(str, i, null, 4, null);
            str.getClass();
        }

        public ResetBySessionParameters(String str, int i, Locale locale) {
            str.getClass();
            this.password = str;
            this.sessionDurationMinutes = i;
            this.locale = locale;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ResetBySessionParameters(String str) {
            this(str, 0, null, 6, null);
            str.getClass();
        }
    }
}
