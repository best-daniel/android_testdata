package com.stytch.sdk.common.errors;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class StytchMissingPublicKeyError extends StytchSDKError {
    public static final int $stable = 8;
    private final Throwable exception;

    public StytchMissingPublicKeyError(Throwable th) {
        super("Failed to retrieve the public key. Add a new biometric registration.", th, null);
        this.exception = th;
    }

    public static /* synthetic */ StytchMissingPublicKeyError copy$default(StytchMissingPublicKeyError stytchMissingPublicKeyError, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = stytchMissingPublicKeyError.exception;
        }
        return stytchMissingPublicKeyError.copy(th);
    }

    public final Throwable component1() {
        return this.exception;
    }

    public final StytchMissingPublicKeyError copy(Throwable th) {
        return new StytchMissingPublicKeyError(th);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StytchMissingPublicKeyError) && rg6.d(this.exception, ((StytchMissingPublicKeyError) obj).exception);
    }

    @Override // com.stytch.sdk.common.errors.StytchSDKError
    public Throwable getException() {
        return this.exception;
    }

    public int hashCode() {
        Throwable th = this.exception;
        if (th == null) {
            return 0;
        }
        return th.hashCode();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "StytchMissingPublicKeyError(exception=" + this.exception + ")";
    }
}
