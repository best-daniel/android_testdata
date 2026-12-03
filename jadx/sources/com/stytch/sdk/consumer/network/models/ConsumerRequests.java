package com.stytch.sdk.consumer.network.models;

import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.common.network.models.NameData;
import com.stytch.sdk.common.pkcePairManager.PKCEPairManagerImplKt;
import defpackage.ch0;
import defpackage.ih1;
import defpackage.in6;
import defpackage.ksb;
import defpackage.oe9;
import defpackage.px3;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ConsumerRequests {
    public static final int $stable = 0;
    public static final ConsumerRequests INSTANCE = new ConsumerRequests();

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Biometrics {
        public static final int $stable = 0;
        public static final Biometrics INSTANCE = new Biometrics();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateRequest {
            public static final int $stable = 0;
            private final String biometricRegistrationId;
            private final int sessionDurationMinutes;
            private final String signature;

            public AuthenticateRequest(String str, @zm6(name = "biometric_registration_id") String str2, @zm6(name = "session_duration_minutes") int i) {
                str.getClass();
                str2.getClass();
                this.signature = str;
                this.biometricRegistrationId = str2;
                this.sessionDurationMinutes = i;
            }

            public static /* synthetic */ AuthenticateRequest copy$default(AuthenticateRequest authenticateRequest, String str, String str2, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = authenticateRequest.signature;
                }
                if ((i2 & 2) != 0) {
                    str2 = authenticateRequest.biometricRegistrationId;
                }
                if ((i2 & 4) != 0) {
                    i = authenticateRequest.sessionDurationMinutes;
                }
                return authenticateRequest.copy(str, str2, i);
            }

            public final String component1() {
                return this.signature;
            }

            public final String component2() {
                return this.biometricRegistrationId;
            }

            public final int component3() {
                return this.sessionDurationMinutes;
            }

            public final AuthenticateRequest copy(String str, @zm6(name = "biometric_registration_id") String str2, @zm6(name = "session_duration_minutes") int i) {
                str.getClass();
                str2.getClass();
                return new AuthenticateRequest(str, str2, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AuthenticateRequest)) {
                    return false;
                }
                AuthenticateRequest authenticateRequest = (AuthenticateRequest) obj;
                return rg6.d(this.signature, authenticateRequest.signature) && rg6.d(this.biometricRegistrationId, authenticateRequest.biometricRegistrationId) && this.sessionDurationMinutes == authenticateRequest.sessionDurationMinutes;
            }

            public final String getBiometricRegistrationId() {
                return this.biometricRegistrationId;
            }

            public final int getSessionDurationMinutes() {
                return this.sessionDurationMinutes;
            }

            public final String getSignature() {
                return this.signature;
            }

            public int hashCode() {
                return Integer.hashCode(this.sessionDurationMinutes) + ksb.h(this.signature.hashCode() * 31, 31, this.biometricRegistrationId);
            }

            public String toString() {
                return ch0.h(this.sessionDurationMinutes, ")", ch0.o("AuthenticateRequest(signature=", this.signature, ", biometricRegistrationId=", this.biometricRegistrationId, ", sessionDurationMinutes="));
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateStartRequest {
            public static final int $stable = 0;
            private final String publicKey;

            public AuthenticateStartRequest(@zm6(name = "public_key") String str) {
                str.getClass();
                this.publicKey = str;
            }

            public static /* synthetic */ AuthenticateStartRequest copy$default(AuthenticateStartRequest authenticateStartRequest, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = authenticateStartRequest.publicKey;
                }
                return authenticateStartRequest.copy(str);
            }

            public final String component1() {
                return this.publicKey;
            }

            public final AuthenticateStartRequest copy(@zm6(name = "public_key") String str) {
                str.getClass();
                return new AuthenticateStartRequest(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof AuthenticateStartRequest) && rg6.d(this.publicKey, ((AuthenticateStartRequest) obj).publicKey);
            }

            public final String getPublicKey() {
                return this.publicKey;
            }

            public int hashCode() {
                return this.publicKey.hashCode();
            }

            public String toString() {
                return oe9.m("AuthenticateStartRequest(publicKey=", this.publicKey, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class RegisterRequest {
            public static final int $stable = 0;
            private final String biometricRegistrationId;
            private final int sessionDurationMinutes;
            private final String signature;

            public RegisterRequest(String str, @zm6(name = "biometric_registration_id") String str2, @zm6(name = "session_duration_minutes") int i) {
                str.getClass();
                str2.getClass();
                this.signature = str;
                this.biometricRegistrationId = str2;
                this.sessionDurationMinutes = i;
            }

            public static /* synthetic */ RegisterRequest copy$default(RegisterRequest registerRequest, String str, String str2, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = registerRequest.signature;
                }
                if ((i2 & 2) != 0) {
                    str2 = registerRequest.biometricRegistrationId;
                }
                if ((i2 & 4) != 0) {
                    i = registerRequest.sessionDurationMinutes;
                }
                return registerRequest.copy(str, str2, i);
            }

            public final String component1() {
                return this.signature;
            }

            public final String component2() {
                return this.biometricRegistrationId;
            }

            public final int component3() {
                return this.sessionDurationMinutes;
            }

            public final RegisterRequest copy(String str, @zm6(name = "biometric_registration_id") String str2, @zm6(name = "session_duration_minutes") int i) {
                str.getClass();
                str2.getClass();
                return new RegisterRequest(str, str2, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof RegisterRequest)) {
                    return false;
                }
                RegisterRequest registerRequest = (RegisterRequest) obj;
                return rg6.d(this.signature, registerRequest.signature) && rg6.d(this.biometricRegistrationId, registerRequest.biometricRegistrationId) && this.sessionDurationMinutes == registerRequest.sessionDurationMinutes;
            }

            public final String getBiometricRegistrationId() {
                return this.biometricRegistrationId;
            }

            public final int getSessionDurationMinutes() {
                return this.sessionDurationMinutes;
            }

            public final String getSignature() {
                return this.signature;
            }

            public int hashCode() {
                return Integer.hashCode(this.sessionDurationMinutes) + ksb.h(this.signature.hashCode() * 31, 31, this.biometricRegistrationId);
            }

            public String toString() {
                return ch0.h(this.sessionDurationMinutes, ")", ch0.o("RegisterRequest(signature=", this.signature, ", biometricRegistrationId=", this.biometricRegistrationId, ", sessionDurationMinutes="));
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class RegisterStartRequest {
            public static final int $stable = 0;
            private final String publicKey;

            public RegisterStartRequest(@zm6(name = "public_key") String str) {
                str.getClass();
                this.publicKey = str;
            }

            public static /* synthetic */ RegisterStartRequest copy$default(RegisterStartRequest registerStartRequest, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = registerStartRequest.publicKey;
                }
                return registerStartRequest.copy(str);
            }

            public final String component1() {
                return this.publicKey;
            }

            public final RegisterStartRequest copy(@zm6(name = "public_key") String str) {
                str.getClass();
                return new RegisterStartRequest(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof RegisterStartRequest) && rg6.d(this.publicKey, ((RegisterStartRequest) obj).publicKey);
            }

            public final String getPublicKey() {
                return this.publicKey;
            }

            public int hashCode() {
                return this.publicKey.hashCode();
            }

            public String toString() {
                return oe9.m("RegisterStartRequest(publicKey=", this.publicKey, ")");
            }
        }

        private Biometrics() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Crypto {
        public static final int $stable = 0;
        public static final Crypto INSTANCE = new Crypto();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class CryptoWalletAuthenticateRequest {
            public static final int $stable = 0;
            private final String cryptoWalletAddress;
            private final CryptoWalletType cryptoWalletType;
            private final int sessionDurationMinutes;
            private final String signature;

            public CryptoWalletAuthenticateRequest(@zm6(name = "crypto_wallet_address") String str, @zm6(name = "crypto_wallet_type") CryptoWalletType cryptoWalletType, String str2, @zm6(name = "session_duration_minutes") int i) {
                str.getClass();
                cryptoWalletType.getClass();
                str2.getClass();
                this.cryptoWalletAddress = str;
                this.cryptoWalletType = cryptoWalletType;
                this.signature = str2;
                this.sessionDurationMinutes = i;
            }

            public static /* synthetic */ CryptoWalletAuthenticateRequest copy$default(CryptoWalletAuthenticateRequest cryptoWalletAuthenticateRequest, String str, CryptoWalletType cryptoWalletType, String str2, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = cryptoWalletAuthenticateRequest.cryptoWalletAddress;
                }
                if ((i2 & 2) != 0) {
                    cryptoWalletType = cryptoWalletAuthenticateRequest.cryptoWalletType;
                }
                if ((i2 & 4) != 0) {
                    str2 = cryptoWalletAuthenticateRequest.signature;
                }
                if ((i2 & 8) != 0) {
                    i = cryptoWalletAuthenticateRequest.sessionDurationMinutes;
                }
                return cryptoWalletAuthenticateRequest.copy(str, cryptoWalletType, str2, i);
            }

            public final String component1() {
                return this.cryptoWalletAddress;
            }

            public final CryptoWalletType component2() {
                return this.cryptoWalletType;
            }

            public final String component3() {
                return this.signature;
            }

            public final int component4() {
                return this.sessionDurationMinutes;
            }

            public final CryptoWalletAuthenticateRequest copy(@zm6(name = "crypto_wallet_address") String str, @zm6(name = "crypto_wallet_type") CryptoWalletType cryptoWalletType, String str2, @zm6(name = "session_duration_minutes") int i) {
                str.getClass();
                cryptoWalletType.getClass();
                str2.getClass();
                return new CryptoWalletAuthenticateRequest(str, cryptoWalletType, str2, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof CryptoWalletAuthenticateRequest)) {
                    return false;
                }
                CryptoWalletAuthenticateRequest cryptoWalletAuthenticateRequest = (CryptoWalletAuthenticateRequest) obj;
                return rg6.d(this.cryptoWalletAddress, cryptoWalletAuthenticateRequest.cryptoWalletAddress) && this.cryptoWalletType == cryptoWalletAuthenticateRequest.cryptoWalletType && rg6.d(this.signature, cryptoWalletAuthenticateRequest.signature) && this.sessionDurationMinutes == cryptoWalletAuthenticateRequest.sessionDurationMinutes;
            }

            public final String getCryptoWalletAddress() {
                return this.cryptoWalletAddress;
            }

            public final CryptoWalletType getCryptoWalletType() {
                return this.cryptoWalletType;
            }

            public final int getSessionDurationMinutes() {
                return this.sessionDurationMinutes;
            }

            public final String getSignature() {
                return this.signature;
            }

            public int hashCode() {
                return Integer.hashCode(this.sessionDurationMinutes) + ksb.h((this.cryptoWalletType.hashCode() + (this.cryptoWalletAddress.hashCode() * 31)) * 31, 31, this.signature);
            }

            public String toString() {
                return "CryptoWalletAuthenticateRequest(cryptoWalletAddress=" + this.cryptoWalletAddress + ", cryptoWalletType=" + this.cryptoWalletType + ", signature=" + this.signature + ", sessionDurationMinutes=" + this.sessionDurationMinutes + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class CryptoWalletAuthenticateStartRequest {
            public static final int $stable = 0;
            private final String cryptoWalletAddress;
            private final CryptoWalletType cryptoWalletType;

            public CryptoWalletAuthenticateStartRequest(@zm6(name = "crypto_wallet_address") String str, @zm6(name = "crypto_wallet_type") CryptoWalletType cryptoWalletType) {
                str.getClass();
                cryptoWalletType.getClass();
                this.cryptoWalletAddress = str;
                this.cryptoWalletType = cryptoWalletType;
            }

            public static /* synthetic */ CryptoWalletAuthenticateStartRequest copy$default(CryptoWalletAuthenticateStartRequest cryptoWalletAuthenticateStartRequest, String str, CryptoWalletType cryptoWalletType, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = cryptoWalletAuthenticateStartRequest.cryptoWalletAddress;
                }
                if ((i & 2) != 0) {
                    cryptoWalletType = cryptoWalletAuthenticateStartRequest.cryptoWalletType;
                }
                return cryptoWalletAuthenticateStartRequest.copy(str, cryptoWalletType);
            }

            public final String component1() {
                return this.cryptoWalletAddress;
            }

            public final CryptoWalletType component2() {
                return this.cryptoWalletType;
            }

            public final CryptoWalletAuthenticateStartRequest copy(@zm6(name = "crypto_wallet_address") String str, @zm6(name = "crypto_wallet_type") CryptoWalletType cryptoWalletType) {
                str.getClass();
                cryptoWalletType.getClass();
                return new CryptoWalletAuthenticateStartRequest(str, cryptoWalletType);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof CryptoWalletAuthenticateStartRequest)) {
                    return false;
                }
                CryptoWalletAuthenticateStartRequest cryptoWalletAuthenticateStartRequest = (CryptoWalletAuthenticateStartRequest) obj;
                return rg6.d(this.cryptoWalletAddress, cryptoWalletAuthenticateStartRequest.cryptoWalletAddress) && this.cryptoWalletType == cryptoWalletAuthenticateStartRequest.cryptoWalletType;
            }

            public final String getCryptoWalletAddress() {
                return this.cryptoWalletAddress;
            }

            public final CryptoWalletType getCryptoWalletType() {
                return this.cryptoWalletType;
            }

            public int hashCode() {
                return this.cryptoWalletType.hashCode() + (this.cryptoWalletAddress.hashCode() * 31);
            }

            public String toString() {
                return "CryptoWalletAuthenticateStartRequest(cryptoWalletAddress=" + this.cryptoWalletAddress + ", cryptoWalletType=" + this.cryptoWalletType + ")";
            }
        }

        private Crypto() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class TOTP {
        public static final int $stable = 0;
        public static final TOTP INSTANCE = new TOTP();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class TOTPAuthenticateRequest {
            public static final int $stable = 0;
            private final int sessionDurationMinutes;
            private final String totpCode;

            public TOTPAuthenticateRequest(@zm6(name = "totp_code") String str, @zm6(name = "session_duration_minutes") int i) {
                str.getClass();
                this.totpCode = str;
                this.sessionDurationMinutes = i;
            }

            public static /* synthetic */ TOTPAuthenticateRequest copy$default(TOTPAuthenticateRequest tOTPAuthenticateRequest, String str, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = tOTPAuthenticateRequest.totpCode;
                }
                if ((i2 & 2) != 0) {
                    i = tOTPAuthenticateRequest.sessionDurationMinutes;
                }
                return tOTPAuthenticateRequest.copy(str, i);
            }

            public final String component1() {
                return this.totpCode;
            }

            public final int component2() {
                return this.sessionDurationMinutes;
            }

            public final TOTPAuthenticateRequest copy(@zm6(name = "totp_code") String str, @zm6(name = "session_duration_minutes") int i) {
                str.getClass();
                return new TOTPAuthenticateRequest(str, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof TOTPAuthenticateRequest)) {
                    return false;
                }
                TOTPAuthenticateRequest tOTPAuthenticateRequest = (TOTPAuthenticateRequest) obj;
                return rg6.d(this.totpCode, tOTPAuthenticateRequest.totpCode) && this.sessionDurationMinutes == tOTPAuthenticateRequest.sessionDurationMinutes;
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
                return oe9.k(this.sessionDurationMinutes, "TOTPAuthenticateRequest(totpCode=", this.totpCode, ", sessionDurationMinutes=", ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class TOTPCreateRequest {
            public static final int $stable = 0;
            private final int expirationMinutes;

            public TOTPCreateRequest(@zm6(name = "expiration_minutes") int i) {
                this.expirationMinutes = i;
            }

            public static /* synthetic */ TOTPCreateRequest copy$default(TOTPCreateRequest tOTPCreateRequest, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = tOTPCreateRequest.expirationMinutes;
                }
                return tOTPCreateRequest.copy(i);
            }

            public final int component1() {
                return this.expirationMinutes;
            }

            public final TOTPCreateRequest copy(@zm6(name = "expiration_minutes") int i) {
                return new TOTPCreateRequest(i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof TOTPCreateRequest) && this.expirationMinutes == ((TOTPCreateRequest) obj).expirationMinutes;
            }

            public final int getExpirationMinutes() {
                return this.expirationMinutes;
            }

            public int hashCode() {
                return Integer.hashCode(this.expirationMinutes);
            }

            public String toString() {
                return qq6.f(this.expirationMinutes, "TOTPCreateRequest(expirationMinutes=", ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class TOTPRecoverRequest {
            public static final int $stable = 0;
            private final String recoveryCode;
            private final int sessionDurationMinutes;

            public TOTPRecoverRequest(@zm6(name = "recovery_code") String str, @zm6(name = "session_duration_minutes") int i) {
                str.getClass();
                this.recoveryCode = str;
                this.sessionDurationMinutes = i;
            }

            public static /* synthetic */ TOTPRecoverRequest copy$default(TOTPRecoverRequest tOTPRecoverRequest, String str, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = tOTPRecoverRequest.recoveryCode;
                }
                if ((i2 & 2) != 0) {
                    i = tOTPRecoverRequest.sessionDurationMinutes;
                }
                return tOTPRecoverRequest.copy(str, i);
            }

            public final String component1() {
                return this.recoveryCode;
            }

            public final int component2() {
                return this.sessionDurationMinutes;
            }

            public final TOTPRecoverRequest copy(@zm6(name = "recovery_code") String str, @zm6(name = "session_duration_minutes") int i) {
                str.getClass();
                return new TOTPRecoverRequest(str, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof TOTPRecoverRequest)) {
                    return false;
                }
                TOTPRecoverRequest tOTPRecoverRequest = (TOTPRecoverRequest) obj;
                return rg6.d(this.recoveryCode, tOTPRecoverRequest.recoveryCode) && this.sessionDurationMinutes == tOTPRecoverRequest.sessionDurationMinutes;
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
                return oe9.k(this.sessionDurationMinutes, "TOTPRecoverRequest(recoveryCode=", this.recoveryCode, ", sessionDurationMinutes=", ")");
            }
        }

        private TOTP() {
        }
    }

    private ConsumerRequests() {
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class OTP {
        public static final int $stable = 0;
        public static final OTP INSTANCE = new OTP();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class Authenticate {
            public static final int $stable = 0;
            private final String methodId;
            private final int sessionDurationMinutes;
            private final String token;

            public Authenticate(String str, @zm6(name = "method_id") String str2, @zm6(name = "session_duration_minutes") int i) {
                str.getClass();
                str2.getClass();
                this.token = str;
                this.methodId = str2;
                this.sessionDurationMinutes = i;
            }

            public static /* synthetic */ Authenticate copy$default(Authenticate authenticate, String str, String str2, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = authenticate.token;
                }
                if ((i2 & 2) != 0) {
                    str2 = authenticate.methodId;
                }
                if ((i2 & 4) != 0) {
                    i = authenticate.sessionDurationMinutes;
                }
                return authenticate.copy(str, str2, i);
            }

            public final String component1() {
                return this.token;
            }

            public final String component2() {
                return this.methodId;
            }

            public final int component3() {
                return this.sessionDurationMinutes;
            }

            public final Authenticate copy(String str, @zm6(name = "method_id") String str2, @zm6(name = "session_duration_minutes") int i) {
                str.getClass();
                str2.getClass();
                return new Authenticate(str, str2, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Authenticate)) {
                    return false;
                }
                Authenticate authenticate = (Authenticate) obj;
                return rg6.d(this.token, authenticate.token) && rg6.d(this.methodId, authenticate.methodId) && this.sessionDurationMinutes == authenticate.sessionDurationMinutes;
            }

            public final String getMethodId() {
                return this.methodId;
            }

            public final int getSessionDurationMinutes() {
                return this.sessionDurationMinutes;
            }

            public final String getToken() {
                return this.token;
            }

            public int hashCode() {
                return Integer.hashCode(this.sessionDurationMinutes) + ksb.h(this.token.hashCode() * 31, 31, this.methodId);
            }

            public String toString() {
                return ch0.h(this.sessionDurationMinutes, ")", ch0.o("Authenticate(token=", this.token, ", methodId=", this.methodId, ", sessionDurationMinutes="));
            }
        }

        private OTP() {
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class WhatsApp {
            public static final int $stable = 0;
            private final Integer expirationMinutes;
            private final Locale locale;
            private final String phoneNumber;

            public WhatsApp(@zm6(name = "phone_number") String str, @zm6(name = "expiration_minutes") Integer num, Locale locale) {
                str.getClass();
                this.phoneNumber = str;
                this.expirationMinutes = num;
                this.locale = locale;
            }

            public static /* synthetic */ WhatsApp copy$default(WhatsApp whatsApp, String str, Integer num, Locale locale, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = whatsApp.phoneNumber;
                }
                if ((i & 2) != 0) {
                    num = whatsApp.expirationMinutes;
                }
                if ((i & 4) != 0) {
                    locale = whatsApp.locale;
                }
                return whatsApp.copy(str, num, locale);
            }

            public final String component1() {
                return this.phoneNumber;
            }

            public final Integer component2() {
                return this.expirationMinutes;
            }

            public final Locale component3() {
                return this.locale;
            }

            public final WhatsApp copy(@zm6(name = "phone_number") String str, @zm6(name = "expiration_minutes") Integer num, Locale locale) {
                str.getClass();
                return new WhatsApp(str, num, locale);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof WhatsApp)) {
                    return false;
                }
                WhatsApp whatsApp = (WhatsApp) obj;
                return rg6.d(this.phoneNumber, whatsApp.phoneNumber) && rg6.d(this.expirationMinutes, whatsApp.expirationMinutes) && this.locale == whatsApp.locale;
            }

            public final Integer getExpirationMinutes() {
                return this.expirationMinutes;
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final String getPhoneNumber() {
                return this.phoneNumber;
            }

            public int hashCode() {
                int iHashCode = this.phoneNumber.hashCode() * 31;
                Integer num = this.expirationMinutes;
                int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
                Locale locale = this.locale;
                return iHashCode2 + (locale != null ? locale.hashCode() : 0);
            }

            public String toString() {
                String str = this.phoneNumber;
                Integer num = this.expirationMinutes;
                Locale locale = this.locale;
                StringBuilder sb = new StringBuilder("WhatsApp(phoneNumber=");
                sb.append(str);
                sb.append(", expirationMinutes=");
                sb.append(num);
                sb.append(", locale=");
                return ch0.k(sb, locale, ")");
            }

            public /* synthetic */ WhatsApp(String str, Integer num, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, num, (i & 4) != 0 ? null : locale);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class SMS {
            public static final int $stable = 0;
            private final boolean enableAutofill;
            private final Integer expirationMinutes;
            private final Locale locale;
            private final String phoneNumber;

            public SMS(@zm6(name = "phone_number") String str, @zm6(name = "expiration_minutes") Integer num, @zm6(name = "enable_autofill") boolean z, Locale locale) {
                str.getClass();
                this.phoneNumber = str;
                this.expirationMinutes = num;
                this.enableAutofill = z;
                this.locale = locale;
            }

            public static /* synthetic */ SMS copy$default(SMS sms, String str, Integer num, boolean z, Locale locale, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = sms.phoneNumber;
                }
                if ((i & 2) != 0) {
                    num = sms.expirationMinutes;
                }
                if ((i & 4) != 0) {
                    z = sms.enableAutofill;
                }
                if ((i & 8) != 0) {
                    locale = sms.locale;
                }
                return sms.copy(str, num, z, locale);
            }

            public final String component1() {
                return this.phoneNumber;
            }

            public final Integer component2() {
                return this.expirationMinutes;
            }

            public final boolean component3() {
                return this.enableAutofill;
            }

            public final Locale component4() {
                return this.locale;
            }

            public final SMS copy(@zm6(name = "phone_number") String str, @zm6(name = "expiration_minutes") Integer num, @zm6(name = "enable_autofill") boolean z, Locale locale) {
                str.getClass();
                return new SMS(str, num, z, locale);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SMS)) {
                    return false;
                }
                SMS sms = (SMS) obj;
                return rg6.d(this.phoneNumber, sms.phoneNumber) && rg6.d(this.expirationMinutes, sms.expirationMinutes) && this.enableAutofill == sms.enableAutofill && this.locale == sms.locale;
            }

            public final boolean getEnableAutofill() {
                return this.enableAutofill;
            }

            public final Integer getExpirationMinutes() {
                return this.expirationMinutes;
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final String getPhoneNumber() {
                return this.phoneNumber;
            }

            public int hashCode() {
                int iHashCode = this.phoneNumber.hashCode() * 31;
                Integer num = this.expirationMinutes;
                int i = ksb.i((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.enableAutofill);
                Locale locale = this.locale;
                return i + (locale != null ? locale.hashCode() : 0);
            }

            public String toString() {
                return "SMS(phoneNumber=" + this.phoneNumber + ", expirationMinutes=" + this.expirationMinutes + ", enableAutofill=" + this.enableAutofill + ", locale=" + this.locale + ")";
            }

            public /* synthetic */ SMS(String str, Integer num, boolean z, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, num, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : locale);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class Email {
            public static final int $stable = 0;
            private final String email;
            private final Integer expirationMinutes;
            private final Locale locale;
            private final String loginTemplateId;
            private final String signupTemplateId;

            public Email(String str, @zm6(name = "expiration_minutes") Integer num, @zm6(name = "login_template_id") String str2, @zm6(name = "signup_template_id") String str3, Locale locale) {
                str.getClass();
                this.email = str;
                this.expirationMinutes = num;
                this.loginTemplateId = str2;
                this.signupTemplateId = str3;
                this.locale = locale;
            }

            public static /* synthetic */ Email copy$default(Email email, String str, Integer num, String str2, String str3, Locale locale, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = email.email;
                }
                if ((i & 2) != 0) {
                    num = email.expirationMinutes;
                }
                if ((i & 4) != 0) {
                    str2 = email.loginTemplateId;
                }
                if ((i & 8) != 0) {
                    str3 = email.signupTemplateId;
                }
                if ((i & 16) != 0) {
                    locale = email.locale;
                }
                Locale locale2 = locale;
                String str4 = str2;
                return email.copy(str, num, str4, str3, locale2);
            }

            public final String component1() {
                return this.email;
            }

            public final Integer component2() {
                return this.expirationMinutes;
            }

            public final String component3() {
                return this.loginTemplateId;
            }

            public final String component4() {
                return this.signupTemplateId;
            }

            public final Locale component5() {
                return this.locale;
            }

            public final Email copy(String str, @zm6(name = "expiration_minutes") Integer num, @zm6(name = "login_template_id") String str2, @zm6(name = "signup_template_id") String str3, Locale locale) {
                str.getClass();
                return new Email(str, num, str2, str3, locale);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Email)) {
                    return false;
                }
                Email email = (Email) obj;
                return rg6.d(this.email, email.email) && rg6.d(this.expirationMinutes, email.expirationMinutes) && rg6.d(this.loginTemplateId, email.loginTemplateId) && rg6.d(this.signupTemplateId, email.signupTemplateId) && this.locale == email.locale;
            }

            public final String getEmail() {
                return this.email;
            }

            public final Integer getExpirationMinutes() {
                return this.expirationMinutes;
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final String getLoginTemplateId() {
                return this.loginTemplateId;
            }

            public final String getSignupTemplateId() {
                return this.signupTemplateId;
            }

            public int hashCode() {
                int iHashCode = this.email.hashCode() * 31;
                Integer num = this.expirationMinutes;
                int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
                String str = this.loginTemplateId;
                int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.signupTemplateId;
                int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
                Locale locale = this.locale;
                return iHashCode4 + (locale != null ? locale.hashCode() : 0);
            }

            public String toString() {
                String str = this.email;
                Integer num = this.expirationMinutes;
                String str2 = this.loginTemplateId;
                String str3 = this.signupTemplateId;
                Locale locale = this.locale;
                StringBuilder sb = new StringBuilder("Email(email=");
                sb.append(str);
                sb.append(", expirationMinutes=");
                sb.append(num);
                sb.append(", loginTemplateId=");
                qq6.o(sb, str2, ", signupTemplateId=", str3, ", locale=");
                return ch0.k(sb, locale, ")");
            }

            public /* synthetic */ Email(String str, Integer num, String str2, String str3, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, num, str2, str3, (i & 16) != 0 ? null : locale);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Passwords {
        public static final int $stable = 0;
        public static final Passwords INSTANCE = new Passwords();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateRequest {
            public static final int $stable = 0;
            private final String email;
            private final String password;
            private final int sessionDurationMinutes;

            public AuthenticateRequest(String str, String str2, @zm6(name = "session_duration_minutes") int i) {
                str.getClass();
                str2.getClass();
                this.email = str;
                this.password = str2;
                this.sessionDurationMinutes = i;
            }

            public static /* synthetic */ AuthenticateRequest copy$default(AuthenticateRequest authenticateRequest, String str, String str2, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = authenticateRequest.email;
                }
                if ((i2 & 2) != 0) {
                    str2 = authenticateRequest.password;
                }
                if ((i2 & 4) != 0) {
                    i = authenticateRequest.sessionDurationMinutes;
                }
                return authenticateRequest.copy(str, str2, i);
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

            public final AuthenticateRequest copy(String str, String str2, @zm6(name = "session_duration_minutes") int i) {
                str.getClass();
                str2.getClass();
                return new AuthenticateRequest(str, str2, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AuthenticateRequest)) {
                    return false;
                }
                AuthenticateRequest authenticateRequest = (AuthenticateRequest) obj;
                return rg6.d(this.email, authenticateRequest.email) && rg6.d(this.password, authenticateRequest.password) && this.sessionDurationMinutes == authenticateRequest.sessionDurationMinutes;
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
                return ch0.h(this.sessionDurationMinutes, ")", ch0.o("AuthenticateRequest(email=", this.email, ", password=", this.password, ", sessionDurationMinutes="));
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class CreateRequest {
            public static final int $stable = 0;
            private final String email;
            private final String password;
            private final int sessionDurationMinutes;

            public CreateRequest(String str, String str2, @zm6(name = "session_duration_minutes") int i) {
                str.getClass();
                str2.getClass();
                this.email = str;
                this.password = str2;
                this.sessionDurationMinutes = i;
            }

            public static /* synthetic */ CreateRequest copy$default(CreateRequest createRequest, String str, String str2, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = createRequest.email;
                }
                if ((i2 & 2) != 0) {
                    str2 = createRequest.password;
                }
                if ((i2 & 4) != 0) {
                    i = createRequest.sessionDurationMinutes;
                }
                return createRequest.copy(str, str2, i);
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

            public final CreateRequest copy(String str, String str2, @zm6(name = "session_duration_minutes") int i) {
                str.getClass();
                str2.getClass();
                return new CreateRequest(str, str2, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof CreateRequest)) {
                    return false;
                }
                CreateRequest createRequest = (CreateRequest) obj;
                return rg6.d(this.email, createRequest.email) && rg6.d(this.password, createRequest.password) && this.sessionDurationMinutes == createRequest.sessionDurationMinutes;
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
                return ch0.h(this.sessionDurationMinutes, ")", ch0.o("CreateRequest(email=", this.email, ", password=", this.password, ", sessionDurationMinutes="));
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class PasswordResetByExistingPasswordRequest {
            public static final int $stable = 0;
            private final String email;
            private final String existingPassword;
            private final String newPassword;
            private final int sessionDurationMinutes;

            public PasswordResetByExistingPasswordRequest(String str, @zm6(name = "existing_password") String str2, @zm6(name = "new_password") String str3, @zm6(name = "session_duration_minutes") int i) {
                ih1.x(str, str2, str3);
                this.email = str;
                this.existingPassword = str2;
                this.newPassword = str3;
                this.sessionDurationMinutes = i;
            }

            public static /* synthetic */ PasswordResetByExistingPasswordRequest copy$default(PasswordResetByExistingPasswordRequest passwordResetByExistingPasswordRequest, String str, String str2, String str3, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = passwordResetByExistingPasswordRequest.email;
                }
                if ((i2 & 2) != 0) {
                    str2 = passwordResetByExistingPasswordRequest.existingPassword;
                }
                if ((i2 & 4) != 0) {
                    str3 = passwordResetByExistingPasswordRequest.newPassword;
                }
                if ((i2 & 8) != 0) {
                    i = passwordResetByExistingPasswordRequest.sessionDurationMinutes;
                }
                return passwordResetByExistingPasswordRequest.copy(str, str2, str3, i);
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

            public final PasswordResetByExistingPasswordRequest copy(String str, @zm6(name = "existing_password") String str2, @zm6(name = "new_password") String str3, @zm6(name = "session_duration_minutes") int i) {
                str.getClass();
                str2.getClass();
                str3.getClass();
                return new PasswordResetByExistingPasswordRequest(str, str2, str3, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof PasswordResetByExistingPasswordRequest)) {
                    return false;
                }
                PasswordResetByExistingPasswordRequest passwordResetByExistingPasswordRequest = (PasswordResetByExistingPasswordRequest) obj;
                return rg6.d(this.email, passwordResetByExistingPasswordRequest.email) && rg6.d(this.existingPassword, passwordResetByExistingPasswordRequest.existingPassword) && rg6.d(this.newPassword, passwordResetByExistingPasswordRequest.newPassword) && this.sessionDurationMinutes == passwordResetByExistingPasswordRequest.sessionDurationMinutes;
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
                StringBuilder sbO = ch0.o("PasswordResetByExistingPasswordRequest(email=", str, ", existingPassword=", str2, ", newPassword=");
                sbO.append(str3);
                sbO.append(", sessionDurationMinutes=");
                sbO.append(i);
                sbO.append(")");
                return sbO.toString();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class StrengthCheckRequest {
            public static final int $stable = 0;
            private final String email;
            private final String password;

            public StrengthCheckRequest(String str, String str2) {
                str2.getClass();
                this.email = str;
                this.password = str2;
            }

            public static /* synthetic */ StrengthCheckRequest copy$default(StrengthCheckRequest strengthCheckRequest, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = strengthCheckRequest.email;
                }
                if ((i & 2) != 0) {
                    str2 = strengthCheckRequest.password;
                }
                return strengthCheckRequest.copy(str, str2);
            }

            public final String component1() {
                return this.email;
            }

            public final String component2() {
                return this.password;
            }

            public final StrengthCheckRequest copy(String str, String str2) {
                str2.getClass();
                return new StrengthCheckRequest(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof StrengthCheckRequest)) {
                    return false;
                }
                StrengthCheckRequest strengthCheckRequest = (StrengthCheckRequest) obj;
                return rg6.d(this.email, strengthCheckRequest.email) && rg6.d(this.password, strengthCheckRequest.password);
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
                return px3.j("StrengthCheckRequest(email=", this.email, ", password=", this.password, ")");
            }
        }

        private Passwords() {
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class ResetBySessionRequest {
            public static final int $stable = 0;
            private final Locale locale;
            private final String password;
            private final int sessionDurationMinutes;

            public ResetBySessionRequest(String str, @zm6(name = "session_duration_minutes") int i, Locale locale) {
                str.getClass();
                this.password = str;
                this.sessionDurationMinutes = i;
                this.locale = locale;
            }

            public static /* synthetic */ ResetBySessionRequest copy$default(ResetBySessionRequest resetBySessionRequest, String str, int i, Locale locale, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = resetBySessionRequest.password;
                }
                if ((i2 & 2) != 0) {
                    i = resetBySessionRequest.sessionDurationMinutes;
                }
                if ((i2 & 4) != 0) {
                    locale = resetBySessionRequest.locale;
                }
                return resetBySessionRequest.copy(str, i, locale);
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

            public final ResetBySessionRequest copy(String str, @zm6(name = "session_duration_minutes") int i, Locale locale) {
                str.getClass();
                return new ResetBySessionRequest(str, i, locale);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ResetBySessionRequest)) {
                    return false;
                }
                ResetBySessionRequest resetBySessionRequest = (ResetBySessionRequest) obj;
                return rg6.d(this.password, resetBySessionRequest.password) && this.sessionDurationMinutes == resetBySessionRequest.sessionDurationMinutes && this.locale == resetBySessionRequest.locale;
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
                return ch0.k(ch0.m(i, "ResetBySessionRequest(password=", str, ", sessionDurationMinutes=", ", locale="), this.locale, ")");
            }

            public /* synthetic */ ResetBySessionRequest(String str, int i, Locale locale, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, i, (i2 & 4) != 0 ? null : locale);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class ResetByEmailRequest {
            public static final int $stable = 0;
            private final String codeVerifier;
            private final Locale locale;
            private final String password;
            private final int sessionDurationMinutes;
            private final String token;

            public ResetByEmailRequest(String str, String str2, @zm6(name = "session_duration_minutes") int i, @zm6(name = PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER) String str3, Locale locale) {
                ih1.x(str, str2, str3);
                this.token = str;
                this.password = str2;
                this.sessionDurationMinutes = i;
                this.codeVerifier = str3;
                this.locale = locale;
            }

            public static /* synthetic */ ResetByEmailRequest copy$default(ResetByEmailRequest resetByEmailRequest, String str, String str2, int i, String str3, Locale locale, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = resetByEmailRequest.token;
                }
                if ((i2 & 2) != 0) {
                    str2 = resetByEmailRequest.password;
                }
                if ((i2 & 4) != 0) {
                    i = resetByEmailRequest.sessionDurationMinutes;
                }
                if ((i2 & 8) != 0) {
                    str3 = resetByEmailRequest.codeVerifier;
                }
                if ((i2 & 16) != 0) {
                    locale = resetByEmailRequest.locale;
                }
                Locale locale2 = locale;
                int i3 = i;
                return resetByEmailRequest.copy(str, str2, i3, str3, locale2);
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

            public final String component4() {
                return this.codeVerifier;
            }

            public final Locale component5() {
                return this.locale;
            }

            public final ResetByEmailRequest copy(String str, String str2, @zm6(name = "session_duration_minutes") int i, @zm6(name = PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER) String str3, Locale locale) {
                str.getClass();
                str2.getClass();
                str3.getClass();
                return new ResetByEmailRequest(str, str2, i, str3, locale);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ResetByEmailRequest)) {
                    return false;
                }
                ResetByEmailRequest resetByEmailRequest = (ResetByEmailRequest) obj;
                return rg6.d(this.token, resetByEmailRequest.token) && rg6.d(this.password, resetByEmailRequest.password) && this.sessionDurationMinutes == resetByEmailRequest.sessionDurationMinutes && rg6.d(this.codeVerifier, resetByEmailRequest.codeVerifier) && this.locale == resetByEmailRequest.locale;
            }

            public final String getCodeVerifier() {
                return this.codeVerifier;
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
                int iH = ksb.h(px3.c(this.sessionDurationMinutes, ksb.h(this.token.hashCode() * 31, 31, this.password), 31), 31, this.codeVerifier);
                Locale locale = this.locale;
                return iH + (locale == null ? 0 : locale.hashCode());
            }

            public String toString() {
                String str = this.token;
                String str2 = this.password;
                int i = this.sessionDurationMinutes;
                String str3 = this.codeVerifier;
                Locale locale = this.locale;
                StringBuilder sbO = ch0.o("ResetByEmailRequest(token=", str, ", password=", str2, ", sessionDurationMinutes=");
                sbO.append(i);
                sbO.append(", codeVerifier=");
                sbO.append(str3);
                sbO.append(", locale=");
                return ch0.k(sbO, locale, ")");
            }

            public /* synthetic */ ResetByEmailRequest(String str, String str2, int i, String str3, Locale locale, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, i, str3, (i2 & 16) != 0 ? null : locale);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class ResetByEmailStartRequest {
            public static final int $stable = 0;
            private final String codeChallenge;
            private final String email;
            private final Locale locale;
            private final Integer loginExpirationMinutes;
            private final String loginRedirectUrl;
            private final Integer resetPasswordExpirationMinutes;
            private final String resetPasswordRedirectUrl;
            private final String resetPasswordTemplateId;

            public ResetByEmailStartRequest(String str, @zm6(name = PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE) String str2, @zm6(name = "login_redirect_url") String str3, @zm6(name = "login_expiration_minutes") Integer num, @zm6(name = "reset_password_redirect_url") String str4, @zm6(name = "reset_password_expiration_minutes") Integer num2, @zm6(name = "reset_password_template_id") String str5, Locale locale) {
                str.getClass();
                str2.getClass();
                this.email = str;
                this.codeChallenge = str2;
                this.loginRedirectUrl = str3;
                this.loginExpirationMinutes = num;
                this.resetPasswordRedirectUrl = str4;
                this.resetPasswordExpirationMinutes = num2;
                this.resetPasswordTemplateId = str5;
                this.locale = locale;
            }

            public static /* synthetic */ ResetByEmailStartRequest copy$default(ResetByEmailStartRequest resetByEmailStartRequest, String str, String str2, String str3, Integer num, String str4, Integer num2, String str5, Locale locale, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = resetByEmailStartRequest.email;
                }
                if ((i & 2) != 0) {
                    str2 = resetByEmailStartRequest.codeChallenge;
                }
                if ((i & 4) != 0) {
                    str3 = resetByEmailStartRequest.loginRedirectUrl;
                }
                if ((i & 8) != 0) {
                    num = resetByEmailStartRequest.loginExpirationMinutes;
                }
                if ((i & 16) != 0) {
                    str4 = resetByEmailStartRequest.resetPasswordRedirectUrl;
                }
                if ((i & 32) != 0) {
                    num2 = resetByEmailStartRequest.resetPasswordExpirationMinutes;
                }
                if ((i & 64) != 0) {
                    str5 = resetByEmailStartRequest.resetPasswordTemplateId;
                }
                if ((i & 128) != 0) {
                    locale = resetByEmailStartRequest.locale;
                }
                String str6 = str5;
                Locale locale2 = locale;
                String str7 = str4;
                Integer num3 = num2;
                return resetByEmailStartRequest.copy(str, str2, str3, num, str7, num3, str6, locale2);
            }

            public final String component1() {
                return this.email;
            }

            public final String component2() {
                return this.codeChallenge;
            }

            public final String component3() {
                return this.loginRedirectUrl;
            }

            public final Integer component4() {
                return this.loginExpirationMinutes;
            }

            public final String component5() {
                return this.resetPasswordRedirectUrl;
            }

            public final Integer component6() {
                return this.resetPasswordExpirationMinutes;
            }

            public final String component7() {
                return this.resetPasswordTemplateId;
            }

            public final Locale component8() {
                return this.locale;
            }

            public final ResetByEmailStartRequest copy(String str, @zm6(name = PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE) String str2, @zm6(name = "login_redirect_url") String str3, @zm6(name = "login_expiration_minutes") Integer num, @zm6(name = "reset_password_redirect_url") String str4, @zm6(name = "reset_password_expiration_minutes") Integer num2, @zm6(name = "reset_password_template_id") String str5, Locale locale) {
                str.getClass();
                str2.getClass();
                return new ResetByEmailStartRequest(str, str2, str3, num, str4, num2, str5, locale);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ResetByEmailStartRequest)) {
                    return false;
                }
                ResetByEmailStartRequest resetByEmailStartRequest = (ResetByEmailStartRequest) obj;
                return rg6.d(this.email, resetByEmailStartRequest.email) && rg6.d(this.codeChallenge, resetByEmailStartRequest.codeChallenge) && rg6.d(this.loginRedirectUrl, resetByEmailStartRequest.loginRedirectUrl) && rg6.d(this.loginExpirationMinutes, resetByEmailStartRequest.loginExpirationMinutes) && rg6.d(this.resetPasswordRedirectUrl, resetByEmailStartRequest.resetPasswordRedirectUrl) && rg6.d(this.resetPasswordExpirationMinutes, resetByEmailStartRequest.resetPasswordExpirationMinutes) && rg6.d(this.resetPasswordTemplateId, resetByEmailStartRequest.resetPasswordTemplateId) && this.locale == resetByEmailStartRequest.locale;
            }

            public final String getCodeChallenge() {
                return this.codeChallenge;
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
                int iH = ksb.h(this.email.hashCode() * 31, 31, this.codeChallenge);
                String str = this.loginRedirectUrl;
                int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
                Integer num = this.loginExpirationMinutes;
                int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
                String str2 = this.resetPasswordRedirectUrl;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                Integer num2 = this.resetPasswordExpirationMinutes;
                int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
                String str3 = this.resetPasswordTemplateId;
                int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
                Locale locale = this.locale;
                return iHashCode5 + (locale != null ? locale.hashCode() : 0);
            }

            public String toString() {
                String str = this.email;
                String str2 = this.codeChallenge;
                String str3 = this.loginRedirectUrl;
                Integer num = this.loginExpirationMinutes;
                String str4 = this.resetPasswordRedirectUrl;
                Integer num2 = this.resetPasswordExpirationMinutes;
                String str5 = this.resetPasswordTemplateId;
                Locale locale = this.locale;
                StringBuilder sbO = ch0.o("ResetByEmailStartRequest(email=", str, ", codeChallenge=", str2, ", loginRedirectUrl=");
                sbO.append(str3);
                sbO.append(", loginExpirationMinutes=");
                sbO.append(num);
                sbO.append(", resetPasswordRedirectUrl=");
                sbO.append(str4);
                sbO.append(", resetPasswordExpirationMinutes=");
                sbO.append(num2);
                sbO.append(", resetPasswordTemplateId=");
                sbO.append(str5);
                sbO.append(", locale=");
                sbO.append(locale);
                sbO.append(")");
                return sbO.toString();
            }

            public /* synthetic */ ResetByEmailStartRequest(String str, String str2, String str3, Integer num, String str4, Integer num2, String str5, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, num, str4, num2, str5, (i & 128) != 0 ? null : locale);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class User {
        public static final int $stable = 0;
        public static final User INSTANCE = new User();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class SearchRequest {
            public static final int $stable = 0;
            private final String email;

            public SearchRequest(String str) {
                str.getClass();
                this.email = str;
            }

            public static /* synthetic */ SearchRequest copy$default(SearchRequest searchRequest, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = searchRequest.email;
                }
                return searchRequest.copy(str);
            }

            public final String component1() {
                return this.email;
            }

            public final SearchRequest copy(String str) {
                str.getClass();
                return new SearchRequest(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof SearchRequest) && rg6.d(this.email, ((SearchRequest) obj).email);
            }

            public final String getEmail() {
                return this.email;
            }

            public int hashCode() {
                return this.email.hashCode();
            }

            public String toString() {
                return oe9.m("SearchRequest(email=", this.email, ")");
            }
        }

        private User() {
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class UpdateRequest {
            public static final int $stable = 8;
            private final NameData name;
            private final Map<String, Object> untrustedMetadata;

            public /* synthetic */ UpdateRequest(NameData nameData, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : nameData, (i & 2) != 0 ? null : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ UpdateRequest copy$default(UpdateRequest updateRequest, NameData nameData, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    nameData = updateRequest.name;
                }
                if ((i & 2) != 0) {
                    map = updateRequest.untrustedMetadata;
                }
                return updateRequest.copy(nameData, map);
            }

            public final NameData component1() {
                return this.name;
            }

            public final Map<String, Object> component2() {
                return this.untrustedMetadata;
            }

            public final UpdateRequest copy(NameData nameData, @zm6(name = "untrusted_metadata") Map<String, ? extends Object> map) {
                return new UpdateRequest(nameData, map);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof UpdateRequest)) {
                    return false;
                }
                UpdateRequest updateRequest = (UpdateRequest) obj;
                return rg6.d(this.name, updateRequest.name) && rg6.d(this.untrustedMetadata, updateRequest.untrustedMetadata);
            }

            public final NameData getName() {
                return this.name;
            }

            public final Map<String, Object> getUntrustedMetadata() {
                return this.untrustedMetadata;
            }

            public int hashCode() {
                NameData nameData = this.name;
                int iHashCode = (nameData == null ? 0 : nameData.hashCode()) * 31;
                Map<String, Object> map = this.untrustedMetadata;
                return iHashCode + (map != null ? map.hashCode() : 0);
            }

            public String toString() {
                return "UpdateRequest(name=" + this.name + ", untrustedMetadata=" + this.untrustedMetadata + ")";
            }

            public UpdateRequest(NameData nameData, @zm6(name = "untrusted_metadata") Map<String, ? extends Object> map) {
                this.name = nameData;
                this.untrustedMetadata = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public UpdateRequest() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class WebAuthn {
        public static final int $stable = 0;
        public static final WebAuthn INSTANCE = new WebAuthn();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class RegisterRequest {
            public static final int $stable = 0;
            private final String publicKeyCredential;

            public RegisterRequest(@zm6(name = "public_key_credential") String str) {
                str.getClass();
                this.publicKeyCredential = str;
            }

            public static /* synthetic */ RegisterRequest copy$default(RegisterRequest registerRequest, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = registerRequest.publicKeyCredential;
                }
                return registerRequest.copy(str);
            }

            public final String component1() {
                return this.publicKeyCredential;
            }

            public final RegisterRequest copy(@zm6(name = "public_key_credential") String str) {
                str.getClass();
                return new RegisterRequest(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof RegisterRequest) && rg6.d(this.publicKeyCredential, ((RegisterRequest) obj).publicKeyCredential);
            }

            public final String getPublicKeyCredential() {
                return this.publicKeyCredential;
            }

            public int hashCode() {
                return this.publicKeyCredential.hashCode();
            }

            public String toString() {
                return oe9.m("RegisterRequest(publicKeyCredential=", this.publicKeyCredential, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class UpdateRequest {
            public static final int $stable = 0;
            private final String name;

            public UpdateRequest(String str) {
                str.getClass();
                this.name = str;
            }

            public static /* synthetic */ UpdateRequest copy$default(UpdateRequest updateRequest, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = updateRequest.name;
                }
                return updateRequest.copy(str);
            }

            public final String component1() {
                return this.name;
            }

            public final UpdateRequest copy(String str) {
                str.getClass();
                return new UpdateRequest(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof UpdateRequest) && rg6.d(this.name, ((UpdateRequest) obj).name);
            }

            public final String getName() {
                return this.name;
            }

            public int hashCode() {
                return this.name.hashCode();
            }

            public String toString() {
                return oe9.m("UpdateRequest(name=", this.name, ")");
            }
        }

        private WebAuthn() {
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateStartRequest {
            public static final int $stable = 0;
            private final String domain;
            private final Boolean isPasskey;
            private final String userId;

            public /* synthetic */ AuthenticateStartRequest(String str, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, str2, (i & 4) != 0 ? Boolean.FALSE : bool);
            }

            public static /* synthetic */ AuthenticateStartRequest copy$default(AuthenticateStartRequest authenticateStartRequest, String str, String str2, Boolean bool, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = authenticateStartRequest.userId;
                }
                if ((i & 2) != 0) {
                    str2 = authenticateStartRequest.domain;
                }
                if ((i & 4) != 0) {
                    bool = authenticateStartRequest.isPasskey;
                }
                return authenticateStartRequest.copy(str, str2, bool);
            }

            public final String component1() {
                return this.userId;
            }

            public final String component2() {
                return this.domain;
            }

            public final Boolean component3() {
                return this.isPasskey;
            }

            public final AuthenticateStartRequest copy(@zm6(name = "user_id") String str, String str2, @zm6(name = "return_passkey_credential_options") Boolean bool) {
                str2.getClass();
                return new AuthenticateStartRequest(str, str2, bool);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AuthenticateStartRequest)) {
                    return false;
                }
                AuthenticateStartRequest authenticateStartRequest = (AuthenticateStartRequest) obj;
                return rg6.d(this.userId, authenticateStartRequest.userId) && rg6.d(this.domain, authenticateStartRequest.domain) && rg6.d(this.isPasskey, authenticateStartRequest.isPasskey);
            }

            public final String getDomain() {
                return this.domain;
            }

            public final String getUserId() {
                return this.userId;
            }

            public int hashCode() {
                String str = this.userId;
                int iH = ksb.h((str == null ? 0 : str.hashCode()) * 31, 31, this.domain);
                Boolean bool = this.isPasskey;
                return iH + (bool != null ? bool.hashCode() : 0);
            }

            public final Boolean isPasskey() {
                return this.isPasskey;
            }

            public String toString() {
                String str = this.userId;
                String str2 = this.domain;
                Boolean bool = this.isPasskey;
                StringBuilder sbO = ch0.o("AuthenticateStartRequest(userId=", str, ", domain=", str2, ", isPasskey=");
                sbO.append(bool);
                sbO.append(")");
                return sbO.toString();
            }

            public AuthenticateStartRequest(@zm6(name = "user_id") String str, String str2, @zm6(name = "return_passkey_credential_options") Boolean bool) {
                str2.getClass();
                this.userId = str;
                this.domain = str2;
                this.isPasskey = bool;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateRequest {
            public static final int $stable = 8;
            private final String publicKeyCredential;
            private final Map<String, Object> sessionCustomClaims;
            private final int sessionDurationMinutes;
            private final String sessionJwt;
            private final String sessionToken;

            public /* synthetic */ AuthenticateRequest(String str, int i, Map map, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, i, (i2 & 4) != 0 ? null : map, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : str3);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AuthenticateRequest copy$default(AuthenticateRequest authenticateRequest, String str, int i, Map map, String str2, String str3, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = authenticateRequest.publicKeyCredential;
                }
                if ((i2 & 2) != 0) {
                    i = authenticateRequest.sessionDurationMinutes;
                }
                if ((i2 & 4) != 0) {
                    map = authenticateRequest.sessionCustomClaims;
                }
                if ((i2 & 8) != 0) {
                    str2 = authenticateRequest.sessionJwt;
                }
                if ((i2 & 16) != 0) {
                    str3 = authenticateRequest.sessionToken;
                }
                String str4 = str3;
                Map map2 = map;
                return authenticateRequest.copy(str, i, map2, str2, str4);
            }

            public final String component1() {
                return this.publicKeyCredential;
            }

            public final int component2() {
                return this.sessionDurationMinutes;
            }

            public final Map<String, Object> component3() {
                return this.sessionCustomClaims;
            }

            public final String component4() {
                return this.sessionJwt;
            }

            public final String component5() {
                return this.sessionToken;
            }

            public final AuthenticateRequest copy(@zm6(name = "public_key_credential") String str, @zm6(name = "session_duration_minutes") int i, @zm6(name = "session_custom_claims") Map<String, ? extends Object> map, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3) {
                str.getClass();
                return new AuthenticateRequest(str, i, map, str2, str3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AuthenticateRequest)) {
                    return false;
                }
                AuthenticateRequest authenticateRequest = (AuthenticateRequest) obj;
                return rg6.d(this.publicKeyCredential, authenticateRequest.publicKeyCredential) && this.sessionDurationMinutes == authenticateRequest.sessionDurationMinutes && rg6.d(this.sessionCustomClaims, authenticateRequest.sessionCustomClaims) && rg6.d(this.sessionJwt, authenticateRequest.sessionJwt) && rg6.d(this.sessionToken, authenticateRequest.sessionToken);
            }

            public final String getPublicKeyCredential() {
                return this.publicKeyCredential;
            }

            public final Map<String, Object> getSessionCustomClaims() {
                return this.sessionCustomClaims;
            }

            public final int getSessionDurationMinutes() {
                return this.sessionDurationMinutes;
            }

            public final String getSessionJwt() {
                return this.sessionJwt;
            }

            public final String getSessionToken() {
                return this.sessionToken;
            }

            public int hashCode() {
                int iC = px3.c(this.sessionDurationMinutes, this.publicKeyCredential.hashCode() * 31, 31);
                Map<String, Object> map = this.sessionCustomClaims;
                int iHashCode = (iC + (map == null ? 0 : map.hashCode())) * 31;
                String str = this.sessionJwt;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.sessionToken;
                return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                String str = this.publicKeyCredential;
                int i = this.sessionDurationMinutes;
                Map<String, Object> map = this.sessionCustomClaims;
                String str2 = this.sessionJwt;
                String str3 = this.sessionToken;
                StringBuilder sbM = ch0.m(i, "AuthenticateRequest(publicKeyCredential=", str, ", sessionDurationMinutes=", ", sessionCustomClaims=");
                sbM.append(map);
                sbM.append(", sessionJwt=");
                sbM.append(str2);
                sbM.append(", sessionToken=");
                return ch0.l(sbM, str3, ")");
            }

            public AuthenticateRequest(@zm6(name = "public_key_credential") String str, @zm6(name = "session_duration_minutes") int i, @zm6(name = "session_custom_claims") Map<String, ? extends Object> map, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3) {
                str.getClass();
                this.publicKeyCredential = str;
                this.sessionDurationMinutes = i;
                this.sessionCustomClaims = map;
                this.sessionJwt = str2;
                this.sessionToken = str3;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class RegisterStartRequest {
            public static final int $stable = 0;
            private final String authenticatorType;
            private final String domain;
            private final Boolean isPasskey;
            private final String userAgent;

            public /* synthetic */ RegisterStartRequest(String str, String str2, String str3, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? Boolean.FALSE : bool);
            }

            public static /* synthetic */ RegisterStartRequest copy$default(RegisterStartRequest registerStartRequest, String str, String str2, String str3, Boolean bool, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = registerStartRequest.domain;
                }
                if ((i & 2) != 0) {
                    str2 = registerStartRequest.userAgent;
                }
                if ((i & 4) != 0) {
                    str3 = registerStartRequest.authenticatorType;
                }
                if ((i & 8) != 0) {
                    bool = registerStartRequest.isPasskey;
                }
                return registerStartRequest.copy(str, str2, str3, bool);
            }

            public final String component1() {
                return this.domain;
            }

            public final String component2() {
                return this.userAgent;
            }

            public final String component3() {
                return this.authenticatorType;
            }

            public final Boolean component4() {
                return this.isPasskey;
            }

            public final RegisterStartRequest copy(String str, @zm6(name = "user_agent") String str2, @zm6(name = "authenticator_type") String str3, @zm6(name = "return_passkey_credential_options") Boolean bool) {
                str.getClass();
                return new RegisterStartRequest(str, str2, str3, bool);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof RegisterStartRequest)) {
                    return false;
                }
                RegisterStartRequest registerStartRequest = (RegisterStartRequest) obj;
                return rg6.d(this.domain, registerStartRequest.domain) && rg6.d(this.userAgent, registerStartRequest.userAgent) && rg6.d(this.authenticatorType, registerStartRequest.authenticatorType) && rg6.d(this.isPasskey, registerStartRequest.isPasskey);
            }

            public final String getAuthenticatorType() {
                return this.authenticatorType;
            }

            public final String getDomain() {
                return this.domain;
            }

            public final String getUserAgent() {
                return this.userAgent;
            }

            public int hashCode() {
                int iHashCode = this.domain.hashCode() * 31;
                String str = this.userAgent;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.authenticatorType;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                Boolean bool = this.isPasskey;
                return iHashCode3 + (bool != null ? bool.hashCode() : 0);
            }

            public final Boolean isPasskey() {
                return this.isPasskey;
            }

            public String toString() {
                String str = this.domain;
                String str2 = this.userAgent;
                String str3 = this.authenticatorType;
                Boolean bool = this.isPasskey;
                StringBuilder sbO = ch0.o("RegisterStartRequest(domain=", str, ", userAgent=", str2, ", authenticatorType=");
                sbO.append(str3);
                sbO.append(", isPasskey=");
                sbO.append(bool);
                sbO.append(")");
                return sbO.toString();
            }

            public RegisterStartRequest(String str, @zm6(name = "user_agent") String str2, @zm6(name = "authenticator_type") String str3, @zm6(name = "return_passkey_credential_options") Boolean bool) {
                str.getClass();
                this.domain = str;
                this.userAgent = str2;
                this.authenticatorType = str3;
                this.isPasskey = bool;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class OAuth {
        public static final int $stable = 0;
        public static final OAuth INSTANCE = new OAuth();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AttachRequest {
            public static final int $stable = 0;
            private final String provider;

            public AttachRequest(String str) {
                str.getClass();
                this.provider = str;
            }

            public static /* synthetic */ AttachRequest copy$default(AttachRequest attachRequest, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = attachRequest.provider;
                }
                return attachRequest.copy(str);
            }

            public final String component1() {
                return this.provider;
            }

            public final AttachRequest copy(String str) {
                str.getClass();
                return new AttachRequest(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof AttachRequest) && rg6.d(this.provider, ((AttachRequest) obj).provider);
            }

            public final String getProvider() {
                return this.provider;
            }

            public int hashCode() {
                return this.provider.hashCode();
            }

            public String toString() {
                return oe9.m("AttachRequest(provider=", this.provider, ")");
            }
        }

        private OAuth() {
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Google {
            public static final int $stable = 0;
            public static final Google INSTANCE = new Google();

            private Google() {
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class AuthenticateRequest {
                public static final int $stable = 0;
                private final String idToken;
                private final String nonce;
                private final String oauthAttachToken;
                private final int sessionDurationMinutes;

                public AuthenticateRequest(@zm6(name = "id_token") String str, String str2, @zm6(name = "session_duration_minutes") int i, @zm6(name = "oauth_attach_token") String str3) {
                    str.getClass();
                    str2.getClass();
                    this.idToken = str;
                    this.nonce = str2;
                    this.sessionDurationMinutes = i;
                    this.oauthAttachToken = str3;
                }

                public static /* synthetic */ AuthenticateRequest copy$default(AuthenticateRequest authenticateRequest, String str, String str2, int i, String str3, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        str = authenticateRequest.idToken;
                    }
                    if ((i2 & 2) != 0) {
                        str2 = authenticateRequest.nonce;
                    }
                    if ((i2 & 4) != 0) {
                        i = authenticateRequest.sessionDurationMinutes;
                    }
                    if ((i2 & 8) != 0) {
                        str3 = authenticateRequest.oauthAttachToken;
                    }
                    return authenticateRequest.copy(str, str2, i, str3);
                }

                public final String component1() {
                    return this.idToken;
                }

                public final String component2() {
                    return this.nonce;
                }

                public final int component3() {
                    return this.sessionDurationMinutes;
                }

                public final String component4() {
                    return this.oauthAttachToken;
                }

                public final AuthenticateRequest copy(@zm6(name = "id_token") String str, String str2, @zm6(name = "session_duration_minutes") int i, @zm6(name = "oauth_attach_token") String str3) {
                    str.getClass();
                    str2.getClass();
                    return new AuthenticateRequest(str, str2, i, str3);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof AuthenticateRequest)) {
                        return false;
                    }
                    AuthenticateRequest authenticateRequest = (AuthenticateRequest) obj;
                    return rg6.d(this.idToken, authenticateRequest.idToken) && rg6.d(this.nonce, authenticateRequest.nonce) && this.sessionDurationMinutes == authenticateRequest.sessionDurationMinutes && rg6.d(this.oauthAttachToken, authenticateRequest.oauthAttachToken);
                }

                public final String getIdToken() {
                    return this.idToken;
                }

                public final String getNonce() {
                    return this.nonce;
                }

                public final String getOauthAttachToken() {
                    return this.oauthAttachToken;
                }

                public final int getSessionDurationMinutes() {
                    return this.sessionDurationMinutes;
                }

                public int hashCode() {
                    int iC = px3.c(this.sessionDurationMinutes, ksb.h(this.idToken.hashCode() * 31, 31, this.nonce), 31);
                    String str = this.oauthAttachToken;
                    return iC + (str == null ? 0 : str.hashCode());
                }

                public String toString() {
                    String str = this.idToken;
                    String str2 = this.nonce;
                    int i = this.sessionDurationMinutes;
                    String str3 = this.oauthAttachToken;
                    StringBuilder sbO = ch0.o("AuthenticateRequest(idToken=", str, ", nonce=", str2, ", sessionDurationMinutes=");
                    sbO.append(i);
                    sbO.append(", oauthAttachToken=");
                    sbO.append(str3);
                    sbO.append(")");
                    return sbO.toString();
                }

                public /* synthetic */ AuthenticateRequest(String str, String str2, int i, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, str2, i, (i2 & 8) != 0 ? null : str3);
                }
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class ThirdParty {
            public static final int $stable = 0;
            public static final ThirdParty INSTANCE = new ThirdParty();

            private ThirdParty() {
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class AuthenticateRequest {
                public static final int $stable = 8;
                private final String codeVerifier;
                private final Map<String, Object> sessionCustomClaims;
                private final int sessionDurationMinutes;
                private final String sessionJwt;
                private final String sessionToken;
                private final String token;

                public AuthenticateRequest(String str, @zm6(name = "session_duration_minutes") int i, @zm6(name = "session_custom_claims") Map<String, ? extends Object> map, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, @zm6(name = PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER) String str4) {
                    str.getClass();
                    str4.getClass();
                    this.token = str;
                    this.sessionDurationMinutes = i;
                    this.sessionCustomClaims = map;
                    this.sessionJwt = str2;
                    this.sessionToken = str3;
                    this.codeVerifier = str4;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ AuthenticateRequest copy$default(AuthenticateRequest authenticateRequest, String str, int i, Map map, String str2, String str3, String str4, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        str = authenticateRequest.token;
                    }
                    if ((i2 & 2) != 0) {
                        i = authenticateRequest.sessionDurationMinutes;
                    }
                    if ((i2 & 4) != 0) {
                        map = authenticateRequest.sessionCustomClaims;
                    }
                    if ((i2 & 8) != 0) {
                        str2 = authenticateRequest.sessionJwt;
                    }
                    if ((i2 & 16) != 0) {
                        str3 = authenticateRequest.sessionToken;
                    }
                    if ((i2 & 32) != 0) {
                        str4 = authenticateRequest.codeVerifier;
                    }
                    String str5 = str3;
                    String str6 = str4;
                    return authenticateRequest.copy(str, i, map, str2, str5, str6);
                }

                public final String component1() {
                    return this.token;
                }

                public final int component2() {
                    return this.sessionDurationMinutes;
                }

                public final Map<String, Object> component3() {
                    return this.sessionCustomClaims;
                }

                public final String component4() {
                    return this.sessionJwt;
                }

                public final String component5() {
                    return this.sessionToken;
                }

                public final String component6() {
                    return this.codeVerifier;
                }

                public final AuthenticateRequest copy(String str, @zm6(name = "session_duration_minutes") int i, @zm6(name = "session_custom_claims") Map<String, ? extends Object> map, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, @zm6(name = PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER) String str4) {
                    str.getClass();
                    str4.getClass();
                    return new AuthenticateRequest(str, i, map, str2, str3, str4);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof AuthenticateRequest)) {
                        return false;
                    }
                    AuthenticateRequest authenticateRequest = (AuthenticateRequest) obj;
                    return rg6.d(this.token, authenticateRequest.token) && this.sessionDurationMinutes == authenticateRequest.sessionDurationMinutes && rg6.d(this.sessionCustomClaims, authenticateRequest.sessionCustomClaims) && rg6.d(this.sessionJwt, authenticateRequest.sessionJwt) && rg6.d(this.sessionToken, authenticateRequest.sessionToken) && rg6.d(this.codeVerifier, authenticateRequest.codeVerifier);
                }

                public final String getCodeVerifier() {
                    return this.codeVerifier;
                }

                public final Map<String, Object> getSessionCustomClaims() {
                    return this.sessionCustomClaims;
                }

                public final int getSessionDurationMinutes() {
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
                    int iC = px3.c(this.sessionDurationMinutes, this.token.hashCode() * 31, 31);
                    Map<String, Object> map = this.sessionCustomClaims;
                    int iHashCode = (iC + (map == null ? 0 : map.hashCode())) * 31;
                    String str = this.sessionJwt;
                    int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                    String str2 = this.sessionToken;
                    return this.codeVerifier.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
                }

                public String toString() {
                    String str = this.token;
                    int i = this.sessionDurationMinutes;
                    Map<String, Object> map = this.sessionCustomClaims;
                    String str2 = this.sessionJwt;
                    String str3 = this.sessionToken;
                    String str4 = this.codeVerifier;
                    StringBuilder sbM = ch0.m(i, "AuthenticateRequest(token=", str, ", sessionDurationMinutes=", ", sessionCustomClaims=");
                    sbM.append(map);
                    sbM.append(", sessionJwt=");
                    sbM.append(str2);
                    sbM.append(", sessionToken=");
                    return qq6.j(sbM, str3, ", codeVerifier=", str4, ")");
                }

                public /* synthetic */ AuthenticateRequest(String str, int i, Map map, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, i, (i2 & 4) != 0 ? null : map, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : str3, str4);
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Session {
        public static final int $stable = 0;
        public static final Session INSTANCE = new Session();

        private Session() {
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class SessionAttestRequest {
            public static final int $stable = 0;
            private final String profileId;
            private final Integer sessionDurationMinutes;
            private final String sessionJwt;
            private final String sessionToken;
            private final String token;

            public SessionAttestRequest(@zm6(name = "profile_id") String str, String str2, @zm6(name = "session_duration_minutes") Integer num, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str4) {
                str.getClass();
                str2.getClass();
                this.profileId = str;
                this.token = str2;
                this.sessionDurationMinutes = num;
                this.sessionJwt = str3;
                this.sessionToken = str4;
            }

            public static /* synthetic */ SessionAttestRequest copy$default(SessionAttestRequest sessionAttestRequest, String str, String str2, Integer num, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = sessionAttestRequest.profileId;
                }
                if ((i & 2) != 0) {
                    str2 = sessionAttestRequest.token;
                }
                if ((i & 4) != 0) {
                    num = sessionAttestRequest.sessionDurationMinutes;
                }
                if ((i & 8) != 0) {
                    str3 = sessionAttestRequest.sessionJwt;
                }
                if ((i & 16) != 0) {
                    str4 = sessionAttestRequest.sessionToken;
                }
                String str5 = str4;
                Integer num2 = num;
                return sessionAttestRequest.copy(str, str2, num2, str3, str5);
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

            public final SessionAttestRequest copy(@zm6(name = "profile_id") String str, String str2, @zm6(name = "session_duration_minutes") Integer num, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str4) {
                str.getClass();
                str2.getClass();
                return new SessionAttestRequest(str, str2, num, str3, str4);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SessionAttestRequest)) {
                    return false;
                }
                SessionAttestRequest sessionAttestRequest = (SessionAttestRequest) obj;
                return rg6.d(this.profileId, sessionAttestRequest.profileId) && rg6.d(this.token, sessionAttestRequest.token) && rg6.d(this.sessionDurationMinutes, sessionAttestRequest.sessionDurationMinutes) && rg6.d(this.sessionJwt, sessionAttestRequest.sessionJwt) && rg6.d(this.sessionToken, sessionAttestRequest.sessionToken);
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
                StringBuilder sbO = ch0.o("SessionAttestRequest(profileId=", str, ", token=", str2, ", sessionDurationMinutes=");
                sbO.append(num);
                sbO.append(", sessionJwt=");
                sbO.append(str3);
                sbO.append(", sessionToken=");
                return ch0.l(sbO, str4, ")");
            }

            public /* synthetic */ SessionAttestRequest(String str, String str2, Integer num, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class MagicLinks {
        public static final int $stable = 0;
        public static final MagicLinks INSTANCE = new MagicLinks();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateRequest {
            public static final int $stable = 0;
            private final String codeVerifier;
            private final int sessionDurationMinutes;
            private final String token;

            public AuthenticateRequest(String str, @zm6(name = PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER) String str2, @zm6(name = "session_duration_minutes") int i) {
                str.getClass();
                str2.getClass();
                this.token = str;
                this.codeVerifier = str2;
                this.sessionDurationMinutes = i;
            }

            public static /* synthetic */ AuthenticateRequest copy$default(AuthenticateRequest authenticateRequest, String str, String str2, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = authenticateRequest.token;
                }
                if ((i2 & 2) != 0) {
                    str2 = authenticateRequest.codeVerifier;
                }
                if ((i2 & 4) != 0) {
                    i = authenticateRequest.sessionDurationMinutes;
                }
                return authenticateRequest.copy(str, str2, i);
            }

            public final String component1() {
                return this.token;
            }

            public final String component2() {
                return this.codeVerifier;
            }

            public final int component3() {
                return this.sessionDurationMinutes;
            }

            public final AuthenticateRequest copy(String str, @zm6(name = PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER) String str2, @zm6(name = "session_duration_minutes") int i) {
                str.getClass();
                str2.getClass();
                return new AuthenticateRequest(str, str2, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AuthenticateRequest)) {
                    return false;
                }
                AuthenticateRequest authenticateRequest = (AuthenticateRequest) obj;
                return rg6.d(this.token, authenticateRequest.token) && rg6.d(this.codeVerifier, authenticateRequest.codeVerifier) && this.sessionDurationMinutes == authenticateRequest.sessionDurationMinutes;
            }

            public final String getCodeVerifier() {
                return this.codeVerifier;
            }

            public final int getSessionDurationMinutes() {
                return this.sessionDurationMinutes;
            }

            public final String getToken() {
                return this.token;
            }

            public int hashCode() {
                return Integer.hashCode(this.sessionDurationMinutes) + ksb.h(this.token.hashCode() * 31, 31, this.codeVerifier);
            }

            public String toString() {
                return ch0.h(this.sessionDurationMinutes, ")", ch0.o("AuthenticateRequest(token=", this.token, ", codeVerifier=", this.codeVerifier, ", sessionDurationMinutes="));
            }
        }

        private MagicLinks() {
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Email {
            public static final int $stable = 0;
            public static final Email INSTANCE = new Email();

            private Email() {
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class LoginOrCreateUserRequest {
                public static final int $stable = 0;
                private final String codeChallenge;
                private final String email;
                private final Locale locale;
                private final String loginMagicLinkUrl;
                private final String loginTemplateId;
                private final String signupMagicLinkUrl;
                private final String signupTemplateId;

                public LoginOrCreateUserRequest(String str, @zm6(name = "login_magic_link_url") String str2, @zm6(name = "signup_magic_link_url") String str3, @zm6(name = PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE) String str4, @zm6(name = "login_template_id") String str5, @zm6(name = "signup_template_id") String str6, Locale locale) {
                    str.getClass();
                    str4.getClass();
                    this.email = str;
                    this.loginMagicLinkUrl = str2;
                    this.signupMagicLinkUrl = str3;
                    this.codeChallenge = str4;
                    this.loginTemplateId = str5;
                    this.signupTemplateId = str6;
                    this.locale = locale;
                }

                public static /* synthetic */ LoginOrCreateUserRequest copy$default(LoginOrCreateUserRequest loginOrCreateUserRequest, String str, String str2, String str3, String str4, String str5, String str6, Locale locale, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = loginOrCreateUserRequest.email;
                    }
                    if ((i & 2) != 0) {
                        str2 = loginOrCreateUserRequest.loginMagicLinkUrl;
                    }
                    if ((i & 4) != 0) {
                        str3 = loginOrCreateUserRequest.signupMagicLinkUrl;
                    }
                    if ((i & 8) != 0) {
                        str4 = loginOrCreateUserRequest.codeChallenge;
                    }
                    if ((i & 16) != 0) {
                        str5 = loginOrCreateUserRequest.loginTemplateId;
                    }
                    if ((i & 32) != 0) {
                        str6 = loginOrCreateUserRequest.signupTemplateId;
                    }
                    if ((i & 64) != 0) {
                        locale = loginOrCreateUserRequest.locale;
                    }
                    String str7 = str6;
                    Locale locale2 = locale;
                    String str8 = str5;
                    String str9 = str3;
                    return loginOrCreateUserRequest.copy(str, str2, str9, str4, str8, str7, locale2);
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

                public final String component4() {
                    return this.codeChallenge;
                }

                public final String component5() {
                    return this.loginTemplateId;
                }

                public final String component6() {
                    return this.signupTemplateId;
                }

                public final Locale component7() {
                    return this.locale;
                }

                public final LoginOrCreateUserRequest copy(String str, @zm6(name = "login_magic_link_url") String str2, @zm6(name = "signup_magic_link_url") String str3, @zm6(name = PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE) String str4, @zm6(name = "login_template_id") String str5, @zm6(name = "signup_template_id") String str6, Locale locale) {
                    str.getClass();
                    str4.getClass();
                    return new LoginOrCreateUserRequest(str, str2, str3, str4, str5, str6, locale);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof LoginOrCreateUserRequest)) {
                        return false;
                    }
                    LoginOrCreateUserRequest loginOrCreateUserRequest = (LoginOrCreateUserRequest) obj;
                    return rg6.d(this.email, loginOrCreateUserRequest.email) && rg6.d(this.loginMagicLinkUrl, loginOrCreateUserRequest.loginMagicLinkUrl) && rg6.d(this.signupMagicLinkUrl, loginOrCreateUserRequest.signupMagicLinkUrl) && rg6.d(this.codeChallenge, loginOrCreateUserRequest.codeChallenge) && rg6.d(this.loginTemplateId, loginOrCreateUserRequest.loginTemplateId) && rg6.d(this.signupTemplateId, loginOrCreateUserRequest.signupTemplateId) && this.locale == loginOrCreateUserRequest.locale;
                }

                public final String getCodeChallenge() {
                    return this.codeChallenge;
                }

                public final String getEmail() {
                    return this.email;
                }

                public final Locale getLocale() {
                    return this.locale;
                }

                public final String getLoginMagicLinkUrl() {
                    return this.loginMagicLinkUrl;
                }

                public final String getLoginTemplateId() {
                    return this.loginTemplateId;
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
                    int iH = ksb.h((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.codeChallenge);
                    String str3 = this.loginTemplateId;
                    int iHashCode3 = (iH + (str3 == null ? 0 : str3.hashCode())) * 31;
                    String str4 = this.signupTemplateId;
                    int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                    Locale locale = this.locale;
                    return iHashCode4 + (locale != null ? locale.hashCode() : 0);
                }

                public String toString() {
                    String str = this.email;
                    String str2 = this.loginMagicLinkUrl;
                    String str3 = this.signupMagicLinkUrl;
                    String str4 = this.codeChallenge;
                    String str5 = this.loginTemplateId;
                    String str6 = this.signupTemplateId;
                    Locale locale = this.locale;
                    StringBuilder sbO = ch0.o("LoginOrCreateUserRequest(email=", str, ", loginMagicLinkUrl=", str2, ", signupMagicLinkUrl=");
                    qq6.o(sbO, str3, ", codeChallenge=", str4, ", loginTemplateId=");
                    qq6.o(sbO, str5, ", signupTemplateId=", str6, ", locale=");
                    return ch0.k(sbO, locale, ")");
                }

                public /* synthetic */ LoginOrCreateUserRequest(String str, String str2, String str3, String str4, String str5, String str6, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, str2, str3, str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : locale);
                }
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class SendRequest {
            public static final int $stable = 0;
            private final String codeChallenge;
            private final String email;
            private final Locale locale;
            private final Integer loginExpirationMinutes;
            private final String loginMagicLinkUrl;
            private final String loginTemplateId;
            private final Integer signupExpirationMinutes;
            private final String signupMagicLinkUrl;
            private final String signupTemplateId;

            public /* synthetic */ SendRequest(String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, String str6, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, num, num2, str4, str5, str6, (i & 256) != 0 ? null : locale);
            }

            public static /* synthetic */ SendRequest copy$default(SendRequest sendRequest, String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, String str6, Locale locale, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = sendRequest.email;
                }
                if ((i & 2) != 0) {
                    str2 = sendRequest.loginMagicLinkUrl;
                }
                if ((i & 4) != 0) {
                    str3 = sendRequest.signupMagicLinkUrl;
                }
                if ((i & 8) != 0) {
                    num = sendRequest.loginExpirationMinutes;
                }
                if ((i & 16) != 0) {
                    num2 = sendRequest.signupExpirationMinutes;
                }
                if ((i & 32) != 0) {
                    str4 = sendRequest.loginTemplateId;
                }
                if ((i & 64) != 0) {
                    str5 = sendRequest.signupTemplateId;
                }
                if ((i & 128) != 0) {
                    str6 = sendRequest.codeChallenge;
                }
                if ((i & 256) != 0) {
                    locale = sendRequest.locale;
                }
                String str7 = str6;
                Locale locale2 = locale;
                String str8 = str4;
                String str9 = str5;
                Integer num3 = num2;
                String str10 = str3;
                return sendRequest.copy(str, str2, str10, num, num3, str8, str9, str7, locale2);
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

            public final String component8() {
                return this.codeChallenge;
            }

            public final Locale component9() {
                return this.locale;
            }

            public final SendRequest copy(String str, @zm6(name = "login_magic_link_url") String str2, @zm6(name = "signup_magic_link_url") String str3, @zm6(name = "login_expiration_minutes") Integer num, @zm6(name = "signup_expiration_minutes") Integer num2, @zm6(name = "login_template_id") String str4, @zm6(name = "signup_template_id") String str5, @zm6(name = PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE) String str6, Locale locale) {
                str.getClass();
                return new SendRequest(str, str2, str3, num, num2, str4, str5, str6, locale);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SendRequest)) {
                    return false;
                }
                SendRequest sendRequest = (SendRequest) obj;
                return rg6.d(this.email, sendRequest.email) && rg6.d(this.loginMagicLinkUrl, sendRequest.loginMagicLinkUrl) && rg6.d(this.signupMagicLinkUrl, sendRequest.signupMagicLinkUrl) && rg6.d(this.loginExpirationMinutes, sendRequest.loginExpirationMinutes) && rg6.d(this.signupExpirationMinutes, sendRequest.signupExpirationMinutes) && rg6.d(this.loginTemplateId, sendRequest.loginTemplateId) && rg6.d(this.signupTemplateId, sendRequest.signupTemplateId) && rg6.d(this.codeChallenge, sendRequest.codeChallenge) && this.locale == sendRequest.locale;
            }

            public final String getCodeChallenge() {
                return this.codeChallenge;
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
                String str5 = this.codeChallenge;
                int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
                Locale locale = this.locale;
                return iHashCode8 + (locale != null ? locale.hashCode() : 0);
            }

            public String toString() {
                String str = this.email;
                String str2 = this.loginMagicLinkUrl;
                String str3 = this.signupMagicLinkUrl;
                Integer num = this.loginExpirationMinutes;
                Integer num2 = this.signupExpirationMinutes;
                String str4 = this.loginTemplateId;
                String str5 = this.signupTemplateId;
                String str6 = this.codeChallenge;
                Locale locale = this.locale;
                StringBuilder sbO = ch0.o("SendRequest(email=", str, ", loginMagicLinkUrl=", str2, ", signupMagicLinkUrl=");
                sbO.append(str3);
                sbO.append(", loginExpirationMinutes=");
                sbO.append(num);
                sbO.append(", signupExpirationMinutes=");
                sbO.append(num2);
                sbO.append(", loginTemplateId=");
                sbO.append(str4);
                sbO.append(", signupTemplateId=");
                qq6.o(sbO, str5, ", codeChallenge=", str6, ", locale=");
                return ch0.k(sbO, locale, ")");
            }

            public SendRequest(String str, @zm6(name = "login_magic_link_url") String str2, @zm6(name = "signup_magic_link_url") String str3, @zm6(name = "login_expiration_minutes") Integer num, @zm6(name = "signup_expiration_minutes") Integer num2, @zm6(name = "login_template_id") String str4, @zm6(name = "signup_template_id") String str5, @zm6(name = PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE) String str6, Locale locale) {
                str.getClass();
                this.email = str;
                this.loginMagicLinkUrl = str2;
                this.signupMagicLinkUrl = str3;
                this.loginExpirationMinutes = num;
                this.signupExpirationMinutes = num2;
                this.loginTemplateId = str4;
                this.signupTemplateId = str5;
                this.codeChallenge = str6;
                this.locale = locale;
            }
        }
    }
}
