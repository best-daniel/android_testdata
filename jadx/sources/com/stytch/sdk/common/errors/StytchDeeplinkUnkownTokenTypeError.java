package com.stytch.sdk.common.errors;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchDeeplinkUnkownTokenTypeError extends StytchSDKError implements StytchDeeplinkError {
    public static final int $stable = 0;

    public StytchDeeplinkUnkownTokenTypeError() {
        super("The deeplink received has an unknown token type.", null, 2, null);
    }
}
