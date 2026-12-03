package com.stytch.sdk.common.errors;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class BiometricsAlreadyEnrolledError extends StytchSDKError {
    public static final int $stable = 0;
    public static final BiometricsAlreadyEnrolledError INSTANCE = new BiometricsAlreadyEnrolledError();

    private BiometricsAlreadyEnrolledError() {
        super("There is already a biometric factor enrolled on this device. Fully authenticate with all factors and remove the existing registration before attempting to register again.", null, 2, null);
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof BiometricsAlreadyEnrolledError);
    }

    public int hashCode() {
        return 951298010;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "BiometricsAlreadyEnrolledError";
    }
}
