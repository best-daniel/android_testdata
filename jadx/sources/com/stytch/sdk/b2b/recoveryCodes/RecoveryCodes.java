package com.stytch.sdk.b2b.recoveryCodes;

import com.stytch.sdk.b2b.network.models.RecoveryCodeGetResponseData;
import com.stytch.sdk.b2b.network.models.RecoveryCodeRecoverResponseData;
import com.stytch.sdk.b2b.network.models.RecoveryCodeRotateResponseData;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.ch0;
import defpackage.ih1;
import defpackage.jf3;
import defpackage.ksb;
import defpackage.px3;
import defpackage.rg6;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface RecoveryCodes {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class RecoverParameters {
        public static final int $stable = 0;
        private final String memberId;
        private final String organizationId;
        private final String recoveryCode;
        private final int sessionDurationMinutes;

        public RecoverParameters(String str, String str2, int i, String str3) {
            ih1.x(str, str2, str3);
            this.organizationId = str;
            this.memberId = str2;
            this.sessionDurationMinutes = i;
            this.recoveryCode = str3;
        }

        public static /* synthetic */ RecoverParameters copy$default(RecoverParameters recoverParameters, String str, String str2, int i, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = recoverParameters.organizationId;
            }
            if ((i2 & 2) != 0) {
                str2 = recoverParameters.memberId;
            }
            if ((i2 & 4) != 0) {
                i = recoverParameters.sessionDurationMinutes;
            }
            if ((i2 & 8) != 0) {
                str3 = recoverParameters.recoveryCode;
            }
            return recoverParameters.copy(str, str2, i, str3);
        }

        public final String component1() {
            return this.organizationId;
        }

        public final String component2() {
            return this.memberId;
        }

        public final int component3() {
            return this.sessionDurationMinutes;
        }

        public final String component4() {
            return this.recoveryCode;
        }

        public final RecoverParameters copy(String str, String str2, int i, String str3) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            return new RecoverParameters(str, str2, i, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RecoverParameters)) {
                return false;
            }
            RecoverParameters recoverParameters = (RecoverParameters) obj;
            return rg6.d(this.organizationId, recoverParameters.organizationId) && rg6.d(this.memberId, recoverParameters.memberId) && this.sessionDurationMinutes == recoverParameters.sessionDurationMinutes && rg6.d(this.recoveryCode, recoverParameters.recoveryCode);
        }

        public final String getMemberId() {
            return this.memberId;
        }

        public final String getOrganizationId() {
            return this.organizationId;
        }

        public final String getRecoveryCode() {
            return this.recoveryCode;
        }

        public final int getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
        }

        public int hashCode() {
            return this.recoveryCode.hashCode() + px3.c(this.sessionDurationMinutes, ksb.h(this.organizationId.hashCode() * 31, 31, this.memberId), 31);
        }

        public String toString() {
            String str = this.organizationId;
            String str2 = this.memberId;
            int i = this.sessionDurationMinutes;
            String str3 = this.recoveryCode;
            StringBuilder sbO = ch0.o("RecoverParameters(organizationId=", str, ", memberId=", str2, ", sessionDurationMinutes=");
            sbO.append(i);
            sbO.append(", recoveryCode=");
            sbO.append(str3);
            sbO.append(")");
            return sbO.toString();
        }
    }

    Object get(jf3<? super StytchResult<RecoveryCodeGetResponseData>> jf3Var);

    void get(Function1 function1);

    CompletableFuture<StytchResult<RecoveryCodeGetResponseData>> getCompletable();

    Object recover(RecoverParameters recoverParameters, jf3<? super StytchResult<RecoveryCodeRecoverResponseData>> jf3Var);

    void recover(RecoverParameters recoverParameters, Function1 function1);

    CompletableFuture<StytchResult<RecoveryCodeRecoverResponseData>> recoverCompletable(RecoverParameters recoverParameters);

    Object rotate(jf3<? super StytchResult<RecoveryCodeRotateResponseData>> jf3Var);

    void rotate(Function1 function1);

    CompletableFuture<StytchResult<RecoveryCodeRotateResponseData>> rotateCompletable();
}
