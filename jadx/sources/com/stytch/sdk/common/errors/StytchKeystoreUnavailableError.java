package com.stytch.sdk.common.errors;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchKeystoreUnavailableError extends StytchSDKError {
    public static final int $stable = 0;

    public StytchKeystoreUnavailableError() {
        super("The Android keystore is unavailable on the device. Consider setting allowFallbackToCleartext to true.", null, 2, null);
    }
}
