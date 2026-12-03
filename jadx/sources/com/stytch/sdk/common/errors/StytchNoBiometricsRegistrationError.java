package com.stytch.sdk.common.errors;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchNoBiometricsRegistrationError extends StytchSDKError {
    public static final int $stable = 0;

    public StytchNoBiometricsRegistrationError() {
        super("There is no biometric registration available. Authenticate with another method and add a new biometric registration first.", null, 2, null);
    }
}
