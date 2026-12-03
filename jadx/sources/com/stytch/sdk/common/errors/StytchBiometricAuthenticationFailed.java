package com.stytch.sdk.common.errors;

import defpackage.oe9;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchBiometricAuthenticationFailed extends StytchSDKError {
    public static final int $stable = 0;
    private final String reason;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchBiometricAuthenticationFailed(String str) {
        super("Biometric authentication failed", null, 2, null);
        str.getClass();
        this.reason = str;
    }

    public static /* synthetic */ StytchBiometricAuthenticationFailed copy$default(StytchBiometricAuthenticationFailed stytchBiometricAuthenticationFailed, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = stytchBiometricAuthenticationFailed.reason;
        }
        return stytchBiometricAuthenticationFailed.copy(str);
    }

    public final String component1() {
        return this.reason;
    }

    public final StytchBiometricAuthenticationFailed copy(String str) {
        str.getClass();
        return new StytchBiometricAuthenticationFailed(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StytchBiometricAuthenticationFailed) && rg6.d(this.reason, ((StytchBiometricAuthenticationFailed) obj).reason);
    }

    public final String getReason() {
        return this.reason;
    }

    public int hashCode() {
        return this.reason.hashCode();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return oe9.m("StytchBiometricAuthenticationFailed(reason=", this.reason, ")");
    }
}
