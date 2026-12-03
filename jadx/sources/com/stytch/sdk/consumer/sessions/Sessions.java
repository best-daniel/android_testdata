package com.stytch.sdk.consumer.sessions;

import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.common.network.models.BasicData;
import com.stytch.sdk.consumer.network.models.IAuthData;
import com.stytch.sdk.consumer.network.models.SessionAttestResponseData;
import com.stytch.sdk.consumer.network.models.SessionData;
import defpackage.ch0;
import defpackage.g8a;
import defpackage.ih1;
import defpackage.jf3;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zkb;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface Sessions {
    Object attest(AttestParams attestParams, jf3<? super StytchResult<SessionAttestResponseData>> jf3Var);

    void attest(AttestParams attestParams, Function1 function1);

    CompletableFuture<StytchResult<SessionAttestResponseData>> attestCompletable(AttestParams attestParams);

    Object authenticate(AuthParams authParams, jf3<? super StytchResult<? extends IAuthData>> jf3Var);

    void authenticate(AuthParams authParams, Function1 function1);

    CompletableFuture<StytchResult<IAuthData>> authenticateCompletable(AuthParams authParams);

    zkb getOnChange();

    String getSessionJwt();

    String getSessionToken();

    SessionData getSync();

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
    public static final class AttestParams {
        public static final int $stable = 0;
        private final String profileId;
        private final Integer sessionDurationMinutes;
        private final String sessionJwt;
        private final String sessionToken;
        private final String token;

        public AttestParams(String str, String str2, Integer num, String str3, String str4) {
            str.getClass();
            str2.getClass();
            this.profileId = str;
            this.token = str2;
            this.sessionDurationMinutes = num;
            this.sessionJwt = str3;
            this.sessionToken = str4;
        }

        public static /* synthetic */ AttestParams copy$default(AttestParams attestParams, String str, String str2, Integer num, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = attestParams.profileId;
            }
            if ((i & 2) != 0) {
                str2 = attestParams.token;
            }
            if ((i & 4) != 0) {
                num = attestParams.sessionDurationMinutes;
            }
            if ((i & 8) != 0) {
                str3 = attestParams.sessionJwt;
            }
            if ((i & 16) != 0) {
                str4 = attestParams.sessionToken;
            }
            String str5 = str4;
            Integer num2 = num;
            return attestParams.copy(str, str2, num2, str3, str5);
        }

        public final String component1() {
            return this.profileId;
        }

        public final String component2() {
            return this.token;
        }

        public final Integer component3() {
            return this.sessionDurationMinutes;
        }

        public final String component4() {
            return this.sessionJwt;
        }

        public final String component5() {
            return this.sessionToken;
        }

        public final AttestParams copy(String str, String str2, Integer num, String str3, String str4) {
            str.getClass();
            str2.getClass();
            return new AttestParams(str, str2, num, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AttestParams)) {
                return false;
            }
            AttestParams attestParams = (AttestParams) obj;
            return rg6.d(this.profileId, attestParams.profileId) && rg6.d(this.token, attestParams.token) && rg6.d(this.sessionDurationMinutes, attestParams.sessionDurationMinutes) && rg6.d(this.sessionJwt, attestParams.sessionJwt) && rg6.d(this.sessionToken, attestParams.sessionToken);
        }

        public final String getProfileId() {
            return this.profileId;
        }

        public final Integer getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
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
            Integer num = this.sessionDurationMinutes;
            int iHashCode = (iH + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.sessionJwt;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.sessionToken;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            String str = this.profileId;
            String str2 = this.token;
            Integer num = this.sessionDurationMinutes;
            String str3 = this.sessionJwt;
            String str4 = this.sessionToken;
            StringBuilder sbO = ch0.o("AttestParams(profileId=", str, ", token=", str2, ", sessionDurationMinutes=");
            sbO.append(num);
            sbO.append(", sessionJwt=");
            sbO.append(str3);
            sbO.append(", sessionToken=");
            return ch0.l(sbO, str4, ")");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AttestParams(String str, String str2, Integer num) {
            this(str, str2, num, null, null, 24, null);
            str.getClass();
            str2.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AttestParams(String str, String str2, Integer num, String str3) {
            this(str, str2, num, str3, null, 16, null);
            str.getClass();
            str2.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AttestParams(String str, String str2) {
            this(str, str2, null, null, null, 28, null);
            str.getClass();
            str2.getClass();
        }

        public /* synthetic */ AttestParams(String str, String str2, Integer num, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class DefaultImpls {
        public static /* synthetic */ Object revoke$default(Sessions sessions, RevokeParams revokeParams, jf3 jf3Var, int i, Object obj) {
            if (obj != null) {
                g8a.r("Super calls with default arguments not supported in this target, function: revoke");
                return null;
            }
            int i2 = 1;
            if ((i & 1) != 0) {
                revokeParams = new RevokeParams(false, i2, null);
            }
            return sessions.revoke(revokeParams, (jf3<? super StytchResult<BasicData>>) jf3Var);
        }

        public static /* synthetic */ CompletableFuture revokeCompletable$default(Sessions sessions, RevokeParams revokeParams, int i, Object obj) {
            if (obj != null) {
                g8a.r("Super calls with default arguments not supported in this target, function: revokeCompletable");
                return null;
            }
            int i2 = 1;
            if ((i & 1) != 0) {
                revokeParams = new RevokeParams(false, i2, null);
            }
            return sessions.revokeCompletable(revokeParams);
        }

        public static /* synthetic */ void revoke$default(Sessions sessions, RevokeParams revokeParams, Function1 function1, int i, Object obj) {
            if (obj != null) {
                g8a.r("Super calls with default arguments not supported in this target, function: revoke");
                return;
            }
            int i2 = 1;
            if ((i & 1) != 0) {
                revokeParams = new RevokeParams(false, i2, null);
            }
            sessions.revoke(revokeParams, function1);
        }
    }
}
