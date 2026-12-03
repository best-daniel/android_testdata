package com.stytch.sdk.consumer.totp;

import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.network.models.TOTPAuthenticateResponseData;
import com.stytch.sdk.consumer.network.models.TOTPCreateResponseData;
import com.stytch.sdk.consumer.network.models.TOTPRecoverResponseData;
import com.stytch.sdk.consumer.network.models.TOTPRecoveryCodesResponseData;
import defpackage.jf3;
import defpackage.oe9;
import defpackage.qq6;
import defpackage.rg6;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface TOTP {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class CreateParameters {
        public static final int $stable = 0;
        private final int expirationMinutes;

        public CreateParameters(int i) {
            this.expirationMinutes = i;
        }

        public static /* synthetic */ CreateParameters copy$default(CreateParameters createParameters, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = createParameters.expirationMinutes;
            }
            return createParameters.copy(i);
        }

        public final int component1() {
            return this.expirationMinutes;
        }

        public final CreateParameters copy(int i) {
            return new CreateParameters(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof CreateParameters) && this.expirationMinutes == ((CreateParameters) obj).expirationMinutes;
        }

        public final int getExpirationMinutes() {
            return this.expirationMinutes;
        }

        public int hashCode() {
            return Integer.hashCode(this.expirationMinutes);
        }

        public String toString() {
            return qq6.f(this.expirationMinutes, "CreateParameters(expirationMinutes=", ")");
        }
    }

    Object authenticate(AuthenticateParameters authenticateParameters, jf3<? super StytchResult<TOTPAuthenticateResponseData>> jf3Var);

    void authenticate(AuthenticateParameters authenticateParameters, Function1 function1);

    CompletableFuture<StytchResult<TOTPAuthenticateResponseData>> authenticateCompletable(AuthenticateParameters authenticateParameters);

    Object create(CreateParameters createParameters, jf3<? super StytchResult<TOTPCreateResponseData>> jf3Var);

    void create(CreateParameters createParameters, Function1 function1);

    CompletableFuture<StytchResult<TOTPCreateResponseData>> createCompletable(CreateParameters createParameters);

    Object recover(RecoverParameters recoverParameters, jf3<? super StytchResult<TOTPRecoverResponseData>> jf3Var);

    void recover(RecoverParameters recoverParameters, Function1 function1);

    CompletableFuture<StytchResult<TOTPRecoverResponseData>> recoverCompletable(RecoverParameters recoverParameters);

    Object recoveryCodes(jf3<? super StytchResult<TOTPRecoveryCodesResponseData>> jf3Var);

    void recoveryCodes(Function1 function1);

    CompletableFuture<StytchResult<TOTPRecoveryCodesResponseData>> recoveryCodesCompletable();

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class AuthenticateParameters {
        public static final int $stable = 0;
        private final int sessionDurationMinutes;
        private final String totpCode;

        public /* synthetic */ AuthenticateParameters(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? oe9.g(StytchClient.INSTANCE) : i);
        }

        public static /* synthetic */ AuthenticateParameters copy$default(AuthenticateParameters authenticateParameters, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = authenticateParameters.totpCode;
            }
            if ((i2 & 2) != 0) {
                i = authenticateParameters.sessionDurationMinutes;
            }
            return authenticateParameters.copy(str, i);
        }

        public final String component1() {
            return this.totpCode;
        }

        public final int component2() {
            return this.sessionDurationMinutes;
        }

        public final AuthenticateParameters copy(String str, int i) {
            str.getClass();
            return new AuthenticateParameters(str, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AuthenticateParameters)) {
                return false;
            }
            AuthenticateParameters authenticateParameters = (AuthenticateParameters) obj;
            return rg6.d(this.totpCode, authenticateParameters.totpCode) && this.sessionDurationMinutes == authenticateParameters.sessionDurationMinutes;
        }

        public final int getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
        }

        public final String getTotpCode() {
            return this.totpCode;
        }

        public int hashCode() {
            return Integer.hashCode(this.sessionDurationMinutes) + (this.totpCode.hashCode() * 31);
        }

        public String toString() {
            return oe9.k(this.sessionDurationMinutes, "AuthenticateParameters(totpCode=", this.totpCode, ", sessionDurationMinutes=", ")");
        }

        public AuthenticateParameters(String str, int i) {
            str.getClass();
            this.totpCode = str;
            this.sessionDurationMinutes = i;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AuthenticateParameters(String str) {
            this(str, 0, 2, null);
            str.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class RecoverParameters {
        public static final int $stable = 0;
        private final String recoveryCode;
        private final int sessionDurationMinutes;

        public /* synthetic */ RecoverParameters(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? oe9.g(StytchClient.INSTANCE) : i);
        }

        public static /* synthetic */ RecoverParameters copy$default(RecoverParameters recoverParameters, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = recoverParameters.recoveryCode;
            }
            if ((i2 & 2) != 0) {
                i = recoverParameters.sessionDurationMinutes;
            }
            return recoverParameters.copy(str, i);
        }

        public final String component1() {
            return this.recoveryCode;
        }

        public final int component2() {
            return this.sessionDurationMinutes;
        }

        public final RecoverParameters copy(String str, int i) {
            str.getClass();
            return new RecoverParameters(str, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RecoverParameters)) {
                return false;
            }
            RecoverParameters recoverParameters = (RecoverParameters) obj;
            return rg6.d(this.recoveryCode, recoverParameters.recoveryCode) && this.sessionDurationMinutes == recoverParameters.sessionDurationMinutes;
        }

        public final String getRecoveryCode() {
            return this.recoveryCode;
        }

        public final int getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
        }

        public int hashCode() {
            return Integer.hashCode(this.sessionDurationMinutes) + (this.recoveryCode.hashCode() * 31);
        }

        public String toString() {
            return oe9.k(this.sessionDurationMinutes, "RecoverParameters(recoveryCode=", this.recoveryCode, ", sessionDurationMinutes=", ")");
        }

        public RecoverParameters(String str, int i) {
            str.getClass();
            this.recoveryCode = str;
            this.sessionDurationMinutes = i;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public RecoverParameters(String str) {
            this(str, 0, 2, null);
            str.getClass();
        }
    }
}
