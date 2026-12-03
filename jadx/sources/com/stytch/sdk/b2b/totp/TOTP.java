package com.stytch.sdk.b2b.totp;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.SetMFAEnrollment;
import com.stytch.sdk.b2b.network.models.TOTPAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.TOTPCreateResponseData;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.ch0;
import defpackage.ih1;
import defpackage.jf3;
import defpackage.ksb;
import defpackage.rg6;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface TOTP {
    Object authenticate(AuthenticateParameters authenticateParameters, jf3<? super StytchResult<TOTPAuthenticateResponseData>> jf3Var);

    void authenticate(AuthenticateParameters authenticateParameters, Function1 function1);

    CompletableFuture<StytchResult<TOTPAuthenticateResponseData>> authenticateCompletable(AuthenticateParameters authenticateParameters);

    Object create(CreateParameters createParameters, jf3<? super StytchResult<TOTPCreateResponseData>> jf3Var);

    void create(CreateParameters createParameters, Function1 function1);

    CompletableFuture<StytchResult<TOTPCreateResponseData>> createCompletable(CreateParameters createParameters);

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class CreateParameters {
        public static final int $stable = 0;
        private final Integer expirationMinutes;
        private final String memberId;
        private final String organizationId;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public CreateParameters(String str, String str2) {
            this(str, str2, null, 4, null);
            str.getClass();
            str2.getClass();
        }

        public static /* synthetic */ CreateParameters copy$default(CreateParameters createParameters, String str, String str2, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                str = createParameters.organizationId;
            }
            if ((i & 2) != 0) {
                str2 = createParameters.memberId;
            }
            if ((i & 4) != 0) {
                num = createParameters.expirationMinutes;
            }
            return createParameters.copy(str, str2, num);
        }

        public final String component1() {
            return this.organizationId;
        }

        public final String component2() {
            return this.memberId;
        }

        public final Integer component3() {
            return this.expirationMinutes;
        }

        public final CreateParameters copy(String str, String str2, Integer num) {
            str.getClass();
            str2.getClass();
            return new CreateParameters(str, str2, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CreateParameters)) {
                return false;
            }
            CreateParameters createParameters = (CreateParameters) obj;
            return rg6.d(this.organizationId, createParameters.organizationId) && rg6.d(this.memberId, createParameters.memberId) && rg6.d(this.expirationMinutes, createParameters.expirationMinutes);
        }

        public final Integer getExpirationMinutes() {
            return this.expirationMinutes;
        }

        public final String getMemberId() {
            return this.memberId;
        }

        public final String getOrganizationId() {
            return this.organizationId;
        }

        public int hashCode() {
            int iH = ksb.h(this.organizationId.hashCode() * 31, 31, this.memberId);
            Integer num = this.expirationMinutes;
            return iH + (num == null ? 0 : num.hashCode());
        }

        public String toString() {
            String str = this.organizationId;
            String str2 = this.memberId;
            Integer num = this.expirationMinutes;
            StringBuilder sbO = ch0.o("CreateParameters(organizationId=", str, ", memberId=", str2, ", expirationMinutes=");
            sbO.append(num);
            sbO.append(")");
            return sbO.toString();
        }

        public CreateParameters(String str, String str2, Integer num) {
            str.getClass();
            str2.getClass();
            this.organizationId = str;
            this.memberId = str2;
            this.expirationMinutes = num;
        }

        public /* synthetic */ CreateParameters(String str, String str2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : num);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class AuthenticateParameters {
        public static final int $stable = 0;
        private final String code;
        private final String memberId;
        private final String organizationId;
        private final int sessionDurationMinutes;
        private final Boolean setDefaultMFAMethod;
        private final SetMFAEnrollment setMFAEnrollment;

        public /* synthetic */ AuthenticateParameters(String str, String str2, String str3, SetMFAEnrollment setMFAEnrollment, Boolean bool, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i2 & 8) != 0 ? null : setMFAEnrollment, (i2 & 16) != 0 ? null : bool, (i2 & 32) != 0 ? StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getOptions$sdk_release().getDefaultSessionDuration() : i);
        }

        public static /* synthetic */ AuthenticateParameters copy$default(AuthenticateParameters authenticateParameters, String str, String str2, String str3, SetMFAEnrollment setMFAEnrollment, Boolean bool, int i, int i2, Object obj) {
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
                bool = authenticateParameters.setDefaultMFAMethod;
            }
            if ((i2 & 32) != 0) {
                i = authenticateParameters.sessionDurationMinutes;
            }
            Boolean bool2 = bool;
            int i3 = i;
            return authenticateParameters.copy(str, str2, str3, setMFAEnrollment, bool2, i3);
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

        public final Boolean component5() {
            return this.setDefaultMFAMethod;
        }

        public final int component6() {
            return this.sessionDurationMinutes;
        }

        public final AuthenticateParameters copy(String str, String str2, String str3, SetMFAEnrollment setMFAEnrollment, Boolean bool, int i) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            return new AuthenticateParameters(str, str2, str3, setMFAEnrollment, bool, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AuthenticateParameters)) {
                return false;
            }
            AuthenticateParameters authenticateParameters = (AuthenticateParameters) obj;
            return rg6.d(this.organizationId, authenticateParameters.organizationId) && rg6.d(this.memberId, authenticateParameters.memberId) && rg6.d(this.code, authenticateParameters.code) && this.setMFAEnrollment == authenticateParameters.setMFAEnrollment && rg6.d(this.setDefaultMFAMethod, authenticateParameters.setDefaultMFAMethod) && this.sessionDurationMinutes == authenticateParameters.sessionDurationMinutes;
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

        public final Boolean getSetDefaultMFAMethod() {
            return this.setDefaultMFAMethod;
        }

        public final SetMFAEnrollment getSetMFAEnrollment() {
            return this.setMFAEnrollment;
        }

        public int hashCode() {
            int iH = ksb.h(ksb.h(this.organizationId.hashCode() * 31, 31, this.memberId), 31, this.code);
            SetMFAEnrollment setMFAEnrollment = this.setMFAEnrollment;
            int iHashCode = (iH + (setMFAEnrollment == null ? 0 : setMFAEnrollment.hashCode())) * 31;
            Boolean bool = this.setDefaultMFAMethod;
            return Integer.hashCode(this.sessionDurationMinutes) + ((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31);
        }

        public String toString() {
            String str = this.organizationId;
            String str2 = this.memberId;
            String str3 = this.code;
            SetMFAEnrollment setMFAEnrollment = this.setMFAEnrollment;
            Boolean bool = this.setDefaultMFAMethod;
            int i = this.sessionDurationMinutes;
            StringBuilder sbO = ch0.o("AuthenticateParameters(organizationId=", str, ", memberId=", str2, ", code=");
            sbO.append(str3);
            sbO.append(", setMFAEnrollment=");
            sbO.append(setMFAEnrollment);
            sbO.append(", setDefaultMFAMethod=");
            sbO.append(bool);
            sbO.append(", sessionDurationMinutes=");
            sbO.append(i);
            sbO.append(")");
            return sbO.toString();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AuthenticateParameters(String str, String str2, String str3, SetMFAEnrollment setMFAEnrollment) {
            this(str, str2, str3, setMFAEnrollment, null, 0, 48, null);
            ih1.x(str, str2, str3);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AuthenticateParameters(String str, String str2, String str3, SetMFAEnrollment setMFAEnrollment, Boolean bool) {
            this(str, str2, str3, setMFAEnrollment, bool, 0, 32, null);
            ih1.x(str, str2, str3);
        }

        public AuthenticateParameters(String str, String str2, String str3, SetMFAEnrollment setMFAEnrollment, Boolean bool, int i) {
            ih1.x(str, str2, str3);
            this.organizationId = str;
            this.memberId = str2;
            this.code = str3;
            this.setMFAEnrollment = setMFAEnrollment;
            this.setDefaultMFAMethod = bool;
            this.sessionDurationMinutes = i;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AuthenticateParameters(String str, String str2, String str3) {
            this(str, str2, str3, null, null, 0, 56, null);
            ih1.x(str, str2, str3);
        }
    }
}
