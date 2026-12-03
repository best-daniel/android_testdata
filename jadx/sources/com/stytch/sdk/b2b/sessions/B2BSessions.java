package com.stytch.sdk.b2b.sessions;

import com.stytch.sdk.b2b.network.models.B2BSessionAttestResponseData;
import com.stytch.sdk.b2b.network.models.B2BSessionData;
import com.stytch.sdk.b2b.network.models.SessionExchangeResponseData;
import com.stytch.sdk.b2b.network.models.SessionsAuthenticateResponseData;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.common.network.models.BasicData;
import com.stytch.sdk.common.network.models.Locale;
import defpackage.ch0;
import defpackage.g8a;
import defpackage.ih1;
import defpackage.jf3;
import defpackage.ksb;
import defpackage.px3;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zkb;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface B2BSessions {
    Object attest(AttestParams attestParams, jf3<? super StytchResult<B2BSessionAttestResponseData>> jf3Var);

    void attest(AttestParams attestParams, Function1 function1);

    CompletableFuture<StytchResult<B2BSessionAttestResponseData>> attestCompletable(AttestParams attestParams);

    Object authenticate(AuthParams authParams, jf3<? super StytchResult<SessionsAuthenticateResponseData>> jf3Var);

    void authenticate(AuthParams authParams, Function1 function1);

    CompletableFuture<StytchResult<SessionsAuthenticateResponseData>> authenticateCompletable(AuthParams authParams);

    Object exchange(ExchangeParameters exchangeParameters, jf3<? super StytchResult<SessionExchangeResponseData>> jf3Var);

    void exchange(ExchangeParameters exchangeParameters, Function1 function1);

    CompletableFuture<StytchResult<SessionExchangeResponseData>> exchangeCompletable(ExchangeParameters exchangeParameters);

    zkb getOnChange();

    String getSessionJwt();

    String getSessionToken();

    B2BSessionData getSync();

    void onChange(Function1 function1);

    Object revoke(RevokeParams revokeParams, jf3<? super StytchResult<BasicData>> jf3Var);

    void revoke(RevokeParams revokeParams, Function1 function1);

    CompletableFuture<StytchResult<BasicData>> revokeCompletable(RevokeParams revokeParams);

    void updateSession(String str, String str2);

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class AuthParams {
        public static final int $stable = 0;
        private final Integer sessionDurationMinutes;

        public /* synthetic */ AuthParams(Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num);
        }

        public static /* synthetic */ AuthParams copy$default(AuthParams authParams, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                num = authParams.sessionDurationMinutes;
            }
            return authParams.copy(num);
        }

        public final Integer component1() {
            return this.sessionDurationMinutes;
        }

        public final AuthParams copy(Integer num) {
            return new AuthParams(num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AuthParams) && rg6.d(this.sessionDurationMinutes, ((AuthParams) obj).sessionDurationMinutes);
        }

        public final Integer getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
        }

        public int hashCode() {
            Integer num = this.sessionDurationMinutes;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        public String toString() {
            return "AuthParams(sessionDurationMinutes=" + this.sessionDurationMinutes + ")";
        }

        public AuthParams(Integer num) {
            this.sessionDurationMinutes = num;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public AuthParams() {
            this(null, 1, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class RevokeParams {
        public static final int $stable = 0;
        private final boolean forceClear;

        public /* synthetic */ RevokeParams(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }

        public static /* synthetic */ RevokeParams copy$default(RevokeParams revokeParams, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = revokeParams.forceClear;
            }
            return revokeParams.copy(z);
        }

        public final boolean component1() {
            return this.forceClear;
        }

        public final RevokeParams copy(boolean z) {
            return new RevokeParams(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RevokeParams) && this.forceClear == ((RevokeParams) obj).forceClear;
        }

        public final boolean getForceClear() {
            return this.forceClear;
        }

        public int hashCode() {
            return Boolean.hashCode(this.forceClear);
        }

        public String toString() {
            return ih1.j("RevokeParams(forceClear=", ")", this.forceClear);
        }

        public RevokeParams(boolean z) {
            this.forceClear = z;
        }

        public RevokeParams() {
            this(false, 1, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class ExchangeParameters {
        public static final int $stable = 0;
        private final Locale locale;
        private final String organizationId;
        private final int sessionDurationMinutes;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ExchangeParameters(String str, int i) {
            this(str, i, null, 4, null);
            str.getClass();
        }

        public static /* synthetic */ ExchangeParameters copy$default(ExchangeParameters exchangeParameters, String str, int i, Locale locale, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = exchangeParameters.organizationId;
            }
            if ((i2 & 2) != 0) {
                i = exchangeParameters.sessionDurationMinutes;
            }
            if ((i2 & 4) != 0) {
                locale = exchangeParameters.locale;
            }
            return exchangeParameters.copy(str, i, locale);
        }

        public final String component1() {
            return this.organizationId;
        }

        public final int component2() {
            return this.sessionDurationMinutes;
        }

        public final Locale component3() {
            return this.locale;
        }

        public final ExchangeParameters copy(String str, int i, Locale locale) {
            str.getClass();
            return new ExchangeParameters(str, i, locale);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ExchangeParameters)) {
                return false;
            }
            ExchangeParameters exchangeParameters = (ExchangeParameters) obj;
            return rg6.d(this.organizationId, exchangeParameters.organizationId) && this.sessionDurationMinutes == exchangeParameters.sessionDurationMinutes && this.locale == exchangeParameters.locale;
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
            int iC = px3.c(this.sessionDurationMinutes, this.organizationId.hashCode() * 31, 31);
            Locale locale = this.locale;
            return iC + (locale == null ? 0 : locale.hashCode());
        }

        public String toString() {
            String str = this.organizationId;
            int i = this.sessionDurationMinutes;
            return ch0.k(ch0.m(i, "ExchangeParameters(organizationId=", str, ", sessionDurationMinutes=", ", locale="), this.locale, ")");
        }

        public ExchangeParameters(String str, int i, Locale locale) {
            str.getClass();
            this.organizationId = str;
            this.sessionDurationMinutes = i;
            this.locale = locale;
        }

        public /* synthetic */ ExchangeParameters(String str, int i, Locale locale, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, (i2 & 4) != 0 ? null : locale);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class AttestParams {
        public static final int $stable = 0;
        private final String organizationId;
        private final String profileId;
        private final String sessionJwt;
        private final String sessionToken;
        private final String token;

        public AttestParams(String str, String str2, String str3, String str4, String str5) {
            str.getClass();
            str2.getClass();
            this.profileId = str;
            this.token = str2;
            this.organizationId = str3;
            this.sessionJwt = str4;
            this.sessionToken = str5;
        }

        public static /* synthetic */ AttestParams copy$default(AttestParams attestParams, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = attestParams.profileId;
            }
            if ((i & 2) != 0) {
                str2 = attestParams.token;
            }
            if ((i & 4) != 0) {
                str3 = attestParams.organizationId;
            }
            if ((i & 8) != 0) {
                str4 = attestParams.sessionJwt;
            }
            if ((i & 16) != 0) {
                str5 = attestParams.sessionToken;
            }
            String str6 = str5;
            String str7 = str3;
            return attestParams.copy(str, str2, str7, str4, str6);
        }

        public final String component1() {
            return this.profileId;
        }

        public final String component2() {
            return this.token;
        }

        public final String component3() {
            return this.organizationId;
        }

        public final String component4() {
            return this.sessionJwt;
        }

        public final String component5() {
            return this.sessionToken;
        }

        public final AttestParams copy(String str, String str2, String str3, String str4, String str5) {
            str.getClass();
            str2.getClass();
            return new AttestParams(str, str2, str3, str4, str5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AttestParams)) {
                return false;
            }
            AttestParams attestParams = (AttestParams) obj;
            return rg6.d(this.profileId, attestParams.profileId) && rg6.d(this.token, attestParams.token) && rg6.d(this.organizationId, attestParams.organizationId) && rg6.d(this.sessionJwt, attestParams.sessionJwt) && rg6.d(this.sessionToken, attestParams.sessionToken);
        }

        public final String getOrganizationId() {
            return this.organizationId;
        }

        public final String getProfileId() {
            return this.profileId;
        }

        public final String getSessionJwt() {
            return this.sessionJwt;
        }

        public final String getSessionToken() {
            return this.sessionToken;
        }

        public final String getToken() {
            return this.token;
        }

        public int hashCode() {
            int iH = ksb.h(this.profileId.hashCode() * 31, 31, this.token);
            String str = this.organizationId;
            int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.sessionJwt;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.sessionToken;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            String str = this.profileId;
            String str2 = this.token;
            String str3 = this.organizationId;
            String str4 = this.sessionJwt;
            String str5 = this.sessionToken;
            StringBuilder sbO = ch0.o("AttestParams(profileId=", str, ", token=", str2, ", organizationId=");
            qq6.o(sbO, str3, ", sessionJwt=", str4, ", sessionToken=");
            return ch0.l(sbO, str5, ")");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AttestParams(String str, String str2, String str3) {
            this(str, str2, str3, null, null, 24, null);
            str.getClass();
            str2.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AttestParams(String str, String str2, String str3, String str4) {
            this(str, str2, str3, str4, null, 16, null);
            str.getClass();
            str2.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AttestParams(String str, String str2) {
            this(str, str2, null, null, null, 28, null);
            str.getClass();
            str2.getClass();
        }

        public /* synthetic */ AttestParams(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class DefaultImpls {
        public static /* synthetic */ Object revoke$default(B2BSessions b2BSessions, RevokeParams revokeParams, jf3 jf3Var, int i, Object obj) {
            if (obj != null) {
                g8a.r("Super calls with default arguments not supported in this target, function: revoke");
                return null;
            }
            int i2 = 1;
            if ((i & 1) != 0) {
                revokeParams = new RevokeParams(false, i2, null);
            }
            return b2BSessions.revoke(revokeParams, (jf3<? super StytchResult<BasicData>>) jf3Var);
        }

        public static /* synthetic */ CompletableFuture revokeCompletable$default(B2BSessions b2BSessions, RevokeParams revokeParams, int i, Object obj) {
            if (obj != null) {
                g8a.r("Super calls with default arguments not supported in this target, function: revokeCompletable");
                return null;
            }
            int i2 = 1;
            if ((i & 1) != 0) {
                revokeParams = new RevokeParams(false, i2, null);
            }
            return b2BSessions.revokeCompletable(revokeParams);
        }

        public static /* synthetic */ void revoke$default(B2BSessions b2BSessions, RevokeParams revokeParams, Function1 function1, int i, Object obj) {
            if (obj != null) {
                g8a.r("Super calls with default arguments not supported in this target, function: revoke");
                return;
            }
            int i2 = 1;
            if ((i & 1) != 0) {
                revokeParams = new RevokeParams(false, i2, null);
            }
            b2BSessions.revoke(revokeParams, function1);
        }
    }
}
