package com.stytch.sdk.consumer.magicLinks;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.common.network.models.BasicData;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.network.models.IAuthData;
import defpackage.ch0;
import defpackage.jf3;
import defpackage.oe9;
import defpackage.rg6;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface MagicLinks {
    Object authenticate(AuthParameters authParameters, jf3<? super StytchResult<? extends IAuthData>> jf3Var);

    void authenticate(AuthParameters authParameters, Function1 function1);

    CompletableFuture<StytchResult<IAuthData>> authenticateCompletable(AuthParameters authParameters);

    EmailMagicLinks getEmail();

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public interface EmailMagicLinks {
        Object loginOrCreate(Parameters parameters, jf3<? super StytchResult<BasicData>> jf3Var);

        void loginOrCreate(Parameters parameters, Function1 function1);

        CompletableFuture<StytchResult<BasicData>> loginOrCreateCompletable(Parameters parameters);

        Object send(Parameters parameters, jf3<? super StytchResult<BasicData>> jf3Var);

        void send(Parameters parameters, Function1 function1);

        CompletableFuture<StytchResult<BasicData>> sendCompletable(Parameters parameters);

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class Parameters implements Parcelable {
            private final String email;
            private final Locale locale;
            private final Integer loginExpirationMinutes;
            private final String loginMagicLinkUrl;
            private final String loginTemplateId;
            private final Integer signupExpirationMinutes;
            private final String signupMagicLinkUrl;
            private final String signupTemplateId;
            public static final Parcelable.Creator<Parameters> CREATOR = new Creator();
            public static final int $stable = 8;

            public /* synthetic */ Parameters(String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : locale);
            }

            public static /* synthetic */ Parameters copy$default(Parameters parameters, String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, Locale locale, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = parameters.email;
                }
                if ((i & 2) != 0) {
                    str2 = parameters.loginMagicLinkUrl;
                }
                if ((i & 4) != 0) {
                    str3 = parameters.signupMagicLinkUrl;
                }
                if ((i & 8) != 0) {
                    num = parameters.loginExpirationMinutes;
                }
                if ((i & 16) != 0) {
                    num2 = parameters.signupExpirationMinutes;
                }
                if ((i & 32) != 0) {
                    str4 = parameters.loginTemplateId;
                }
                if ((i & 64) != 0) {
                    str5 = parameters.signupTemplateId;
                }
                if ((i & 128) != 0) {
                    locale = parameters.locale;
                }
                String str6 = str5;
                Locale locale2 = locale;
                Integer num3 = num2;
                String str7 = str4;
                return parameters.copy(str, str2, str3, num, num3, str7, str6, locale2);
            }

            public final String component1() {
                return this.email;
            }

            public final String component2() {
                return this.loginMagicLinkUrl;
            }

            public final String component3() {
                return this.signupMagicLinkUrl;
            }

            public final Integer component4() {
                return this.loginExpirationMinutes;
            }

            public final Integer component5() {
                return this.signupExpirationMinutes;
            }

            public final String component6() {
                return this.loginTemplateId;
            }

            public final String component7() {
                return this.signupTemplateId;
            }

            public final Locale component8() {
                return this.locale;
            }

            public final Parameters copy(String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, Locale locale) {
                str.getClass();
                return new Parameters(str, str2, str3, num, num2, str4, str5, locale);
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
                return rg6.d(this.email, parameters.email) && rg6.d(this.loginMagicLinkUrl, parameters.loginMagicLinkUrl) && rg6.d(this.signupMagicLinkUrl, parameters.signupMagicLinkUrl) && rg6.d(this.loginExpirationMinutes, parameters.loginExpirationMinutes) && rg6.d(this.signupExpirationMinutes, parameters.signupExpirationMinutes) && rg6.d(this.loginTemplateId, parameters.loginTemplateId) && rg6.d(this.signupTemplateId, parameters.signupTemplateId) && this.locale == parameters.locale;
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

            public final String getLoginMagicLinkUrl() {
                return this.loginMagicLinkUrl;
            }

            public final String getLoginTemplateId() {
                return this.loginTemplateId;
            }

            public final Integer getSignupExpirationMinutes() {
                return this.signupExpirationMinutes;
            }

            public final String getSignupMagicLinkUrl() {
                return this.signupMagicLinkUrl;
            }

            public final String getSignupTemplateId() {
                return this.signupTemplateId;
            }

            public int hashCode() {
                int iHashCode = this.email.hashCode() * 31;
                String str = this.loginMagicLinkUrl;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.signupMagicLinkUrl;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                Integer num = this.loginExpirationMinutes;
                int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
                Integer num2 = this.signupExpirationMinutes;
                int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
                String str3 = this.loginTemplateId;
                int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.signupTemplateId;
                int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
                Locale locale = this.locale;
                return iHashCode7 + (locale != null ? locale.hashCode() : 0);
            }

            public String toString() {
                String str = this.email;
                String str2 = this.loginMagicLinkUrl;
                String str3 = this.signupMagicLinkUrl;
                Integer num = this.loginExpirationMinutes;
                Integer num2 = this.signupExpirationMinutes;
                String str4 = this.loginTemplateId;
                String str5 = this.signupTemplateId;
                Locale locale = this.locale;
                StringBuilder sbO = ch0.o("Parameters(email=", str, ", loginMagicLinkUrl=", str2, ", signupMagicLinkUrl=");
                sbO.append(str3);
                sbO.append(", loginExpirationMinutes=");
                sbO.append(num);
                sbO.append(", signupExpirationMinutes=");
                sbO.append(num2);
                sbO.append(", loginTemplateId=");
                sbO.append(str4);
                sbO.append(", signupTemplateId=");
                sbO.append(str5);
                sbO.append(", locale=");
                sbO.append(locale);
                sbO.append(")");
                return sbO.toString();
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.getClass();
                parcel.writeString(this.email);
                parcel.writeString(this.loginMagicLinkUrl);
                parcel.writeString(this.signupMagicLinkUrl);
                Integer num = this.loginExpirationMinutes;
                if (num == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(1);
                    parcel.writeInt(num.intValue());
                }
                Integer num2 = this.signupExpirationMinutes;
                if (num2 == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(1);
                    parcel.writeInt(num2.intValue());
                }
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
                    return new Parameters(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Locale.valueOf(parcel.readString()) : null);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Parameters[] newArray(int i) {
                    return new Parameters[i];
                }
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str, String str2) {
                this(str, str2, null, null, null, null, null, null, 252, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str, String str2, String str3) {
                this(str, str2, str3, null, null, null, null, null, 248, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str, String str2, String str3, Integer num) {
                this(str, str2, str3, num, null, null, null, null, 240, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str, String str2, String str3, Integer num, Integer num2) {
                this(str, str2, str3, num, num2, null, null, null, 224, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str, String str2, String str3, Integer num, Integer num2, String str4) {
                this(str, str2, str3, num, num2, str4, null, null, 192, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str, String str2, String str3, Integer num, Integer num2, String str4, String str5) {
                this(str, str2, str3, num, num2, str4, str5, null, 128, null);
                str.getClass();
            }

            public Parameters(String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, Locale locale) {
                str.getClass();
                this.email = str;
                this.loginMagicLinkUrl = str2;
                this.signupMagicLinkUrl = str3;
                this.loginExpirationMinutes = num;
                this.signupExpirationMinutes = num2;
                this.loginTemplateId = str4;
                this.signupTemplateId = str5;
                this.locale = locale;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str) {
                this(str, null, null, null, null, null, null, null, 254, null);
                str.getClass();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class AuthParameters {
        public static final int $stable = 0;
        private final int sessionDurationMinutes;
        private final String token;

        public /* synthetic */ AuthParameters(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? oe9.g(StytchClient.INSTANCE) : i);
        }

        public static /* synthetic */ AuthParameters copy$default(AuthParameters authParameters, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = authParameters.token;
            }
            if ((i2 & 2) != 0) {
                i = authParameters.sessionDurationMinutes;
            }
            return authParameters.copy(str, i);
        }

        public final String component1() {
            return this.token;
        }

        public final int component2() {
            return this.sessionDurationMinutes;
        }

        public final AuthParameters copy(String str, int i) {
            str.getClass();
            return new AuthParameters(str, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AuthParameters)) {
                return false;
            }
            AuthParameters authParameters = (AuthParameters) obj;
            return rg6.d(this.token, authParameters.token) && this.sessionDurationMinutes == authParameters.sessionDurationMinutes;
        }

        public final int getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
        }

        public final String getToken() {
            return this.token;
        }

        public int hashCode() {
            return Integer.hashCode(this.sessionDurationMinutes) + (this.token.hashCode() * 31);
        }

        public String toString() {
            return oe9.k(this.sessionDurationMinutes, "AuthParameters(token=", this.token, ", sessionDurationMinutes=", ")");
        }

        public AuthParameters(String str, int i) {
            str.getClass();
            this.token = str;
            this.sessionDurationMinutes = i;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AuthParameters(String str) {
            this(str, 0, 2, null);
            str.getClass();
        }
    }
}
