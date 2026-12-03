package com.stytch.sdk.common.network.models;

import com.stytch.sdk.common.network.StytchDataResponse;
import defpackage.in6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class CommonResponses {
    public static final int $stable = 0;
    public static final CommonResponses INSTANCE = new CommonResponses();

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class BasicResponse extends StytchDataResponse<BasicData> {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BasicResponse(BasicData basicData) {
            super(basicData);
            basicData.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Biometrics {
        public static final int $stable = 0;
        public static final Biometrics INSTANCE = new Biometrics();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateStartResponse extends StytchDataResponse<BiometricsStartResponse> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AuthenticateStartResponse(BiometricsStartResponse biometricsStartResponse) {
                super(biometricsStartResponse);
                biometricsStartResponse.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class RegisterStartResponse extends StytchDataResponse<BiometricsStartResponse> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RegisterStartResponse(BiometricsStartResponse biometricsStartResponse) {
                super(biometricsStartResponse);
                biometricsStartResponse.getClass();
            }
        }

        private Biometrics() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Bootstrap {
        public static final int $stable = 0;
        public static final Bootstrap INSTANCE = new Bootstrap();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class BootstrapResponse extends StytchDataResponse<BootstrapData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BootstrapResponse(BootstrapData bootstrapData) {
                super(bootstrapData);
                bootstrapData.getClass();
            }
        }

        private Bootstrap() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class NoResponse extends StytchDataResponse<NoResponseData> {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoResponse(NoResponseData noResponseData) {
            super(noResponseData);
            noResponseData.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class SendResponse extends StytchDataResponse<BasicData> {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SendResponse(BasicData basicData) {
            super(basicData);
            basicData.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Sessions {
        public static final int $stable = 0;
        public static final Sessions INSTANCE = new Sessions();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class RevokeResponse extends StytchDataResponse<BasicData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RevokeResponse(BasicData basicData) {
                super(basicData);
                basicData.getClass();
            }
        }

        private Sessions() {
        }
    }

    private CommonResponses() {
    }
}
