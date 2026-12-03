package com.stytch.sdk.consumer.crypto;

import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.network.models.CryptoWalletAuthenticateStartResponseData;
import com.stytch.sdk.consumer.network.models.CryptoWalletType;
import com.stytch.sdk.consumer.network.models.CryptoWalletsAuthenticateResponseData;
import defpackage.jf3;
import defpackage.ksb;
import defpackage.oe9;
import defpackage.rg6;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface CryptoWallet {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class AuthenticateStartParameters {
        public static final int $stable = 0;
        private final String cryptoWalletAddress;
        private final CryptoWalletType cryptoWalletType;

        public AuthenticateStartParameters(String str, CryptoWalletType cryptoWalletType) {
            str.getClass();
            cryptoWalletType.getClass();
            this.cryptoWalletAddress = str;
            this.cryptoWalletType = cryptoWalletType;
        }

        public static /* synthetic */ AuthenticateStartParameters copy$default(AuthenticateStartParameters authenticateStartParameters, String str, CryptoWalletType cryptoWalletType, int i, Object obj) {
            if ((i & 1) != 0) {
                str = authenticateStartParameters.cryptoWalletAddress;
            }
            if ((i & 2) != 0) {
                cryptoWalletType = authenticateStartParameters.cryptoWalletType;
            }
            return authenticateStartParameters.copy(str, cryptoWalletType);
        }

        public final String component1() {
            return this.cryptoWalletAddress;
        }

        public final CryptoWalletType component2() {
            return this.cryptoWalletType;
        }

        public final AuthenticateStartParameters copy(String str, CryptoWalletType cryptoWalletType) {
            str.getClass();
            cryptoWalletType.getClass();
            return new AuthenticateStartParameters(str, cryptoWalletType);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AuthenticateStartParameters)) {
                return false;
            }
            AuthenticateStartParameters authenticateStartParameters = (AuthenticateStartParameters) obj;
            return rg6.d(this.cryptoWalletAddress, authenticateStartParameters.cryptoWalletAddress) && this.cryptoWalletType == authenticateStartParameters.cryptoWalletType;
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
            return "AuthenticateStartParameters(cryptoWalletAddress=" + this.cryptoWalletAddress + ", cryptoWalletType=" + this.cryptoWalletType + ")";
        }
    }

    Object authenticate(AuthenticateParameters authenticateParameters, jf3<? super StytchResult<CryptoWalletsAuthenticateResponseData>> jf3Var);

    void authenticate(AuthenticateParameters authenticateParameters, Function1 function1);

    CompletableFuture<StytchResult<CryptoWalletsAuthenticateResponseData>> authenticateCompletable(AuthenticateParameters authenticateParameters);

    Object authenticateStart(AuthenticateStartParameters authenticateStartParameters, jf3<? super StytchResult<CryptoWalletAuthenticateStartResponseData>> jf3Var);

    void authenticateStart(AuthenticateStartParameters authenticateStartParameters, Function1 function1);

    CompletableFuture<StytchResult<CryptoWalletAuthenticateStartResponseData>> authenticateStartCompletable(AuthenticateStartParameters authenticateStartParameters);

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class AuthenticateParameters {
        public static final int $stable = 0;
        private final String cryptoWalletAddress;
        private final CryptoWalletType cryptoWalletType;
        private final int sessionDurationMinutes;
        private final String signature;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AuthenticateParameters(String str, CryptoWalletType cryptoWalletType, String str2) {
            this(str, cryptoWalletType, str2, 0, 8, null);
            str.getClass();
            cryptoWalletType.getClass();
            str2.getClass();
        }

        public static /* synthetic */ AuthenticateParameters copy$default(AuthenticateParameters authenticateParameters, String str, CryptoWalletType cryptoWalletType, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = authenticateParameters.cryptoWalletAddress;
            }
            if ((i2 & 2) != 0) {
                cryptoWalletType = authenticateParameters.cryptoWalletType;
            }
            if ((i2 & 4) != 0) {
                str2 = authenticateParameters.signature;
            }
            if ((i2 & 8) != 0) {
                i = authenticateParameters.sessionDurationMinutes;
            }
            return authenticateParameters.copy(str, cryptoWalletType, str2, i);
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

        public final AuthenticateParameters copy(String str, CryptoWalletType cryptoWalletType, String str2, int i) {
            str.getClass();
            cryptoWalletType.getClass();
            str2.getClass();
            return new AuthenticateParameters(str, cryptoWalletType, str2, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AuthenticateParameters)) {
                return false;
            }
            AuthenticateParameters authenticateParameters = (AuthenticateParameters) obj;
            return rg6.d(this.cryptoWalletAddress, authenticateParameters.cryptoWalletAddress) && this.cryptoWalletType == authenticateParameters.cryptoWalletType && rg6.d(this.signature, authenticateParameters.signature) && this.sessionDurationMinutes == authenticateParameters.sessionDurationMinutes;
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
            return "AuthenticateParameters(cryptoWalletAddress=" + this.cryptoWalletAddress + ", cryptoWalletType=" + this.cryptoWalletType + ", signature=" + this.signature + ", sessionDurationMinutes=" + this.sessionDurationMinutes + ")";
        }

        public AuthenticateParameters(String str, CryptoWalletType cryptoWalletType, String str2, int i) {
            str.getClass();
            cryptoWalletType.getClass();
            str2.getClass();
            this.cryptoWalletAddress = str;
            this.cryptoWalletType = cryptoWalletType;
            this.signature = str2;
            this.sessionDurationMinutes = i;
        }

        public /* synthetic */ AuthenticateParameters(String str, CryptoWalletType cryptoWalletType, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, cryptoWalletType, str2, (i2 & 8) != 0 ? oe9.g(StytchClient.INSTANCE) : i);
        }
    }
}
