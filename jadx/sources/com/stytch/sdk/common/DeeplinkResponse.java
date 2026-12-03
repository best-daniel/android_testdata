package com.stytch.sdk.common;

import com.stytch.sdk.b2b.network.models.DiscoveryAuthenticateResponseData;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.common.network.models.CommonAuthenticationData;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public abstract class DeeplinkResponse {
    public static final int $stable = 0;
    private final StytchResult<Object> result;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class Auth extends DeeplinkResponse {
        public static final int $stable = 0;
        private final StytchResult<CommonAuthenticationData> result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Auth(StytchResult<? extends CommonAuthenticationData> stytchResult) {
            super(stytchResult, null);
            stytchResult.getClass();
            this.result = stytchResult;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Auth copy$default(Auth auth, StytchResult stytchResult, int i, Object obj) {
            if ((i & 1) != 0) {
                stytchResult = auth.result;
            }
            return auth.copy(stytchResult);
        }

        public final StytchResult<CommonAuthenticationData> component1() {
            return this.result;
        }

        public final Auth copy(StytchResult<? extends CommonAuthenticationData> stytchResult) {
            stytchResult.getClass();
            return new Auth(stytchResult);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Auth) && rg6.d(this.result, ((Auth) obj).result);
        }

        @Override // com.stytch.sdk.common.DeeplinkResponse
        public StytchResult<CommonAuthenticationData> getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Auth(result=" + this.result + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class Discovery extends DeeplinkResponse {
        public static final int $stable = 0;
        private final StytchResult<DiscoveryAuthenticateResponseData> result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Discovery(StytchResult<DiscoveryAuthenticateResponseData> stytchResult) {
            super(stytchResult, null);
            stytchResult.getClass();
            this.result = stytchResult;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Discovery copy$default(Discovery discovery, StytchResult stytchResult, int i, Object obj) {
            if ((i & 1) != 0) {
                stytchResult = discovery.result;
            }
            return discovery.copy(stytchResult);
        }

        public final StytchResult<DiscoveryAuthenticateResponseData> component1() {
            return this.result;
        }

        public final Discovery copy(StytchResult<DiscoveryAuthenticateResponseData> stytchResult) {
            stytchResult.getClass();
            return new Discovery(stytchResult);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Discovery) && rg6.d(this.result, ((Discovery) obj).result);
        }

        @Override // com.stytch.sdk.common.DeeplinkResponse
        public StytchResult<DiscoveryAuthenticateResponseData> getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Discovery(result=" + this.result + ")";
        }
    }

    private DeeplinkResponse(StytchResult<? extends Object> stytchResult) {
        this.result = stytchResult;
    }

    public StytchResult<Object> getResult() {
        return this.result;
    }

    public /* synthetic */ DeeplinkResponse(StytchResult stytchResult, DefaultConstructorMarker defaultConstructorMarker) {
        this(stytchResult);
    }
}
