package com.stytch.sdk.common.errors;

import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchFailedToDecryptDataError extends StytchSDKError {
    public static final int $stable = 8;
    private final Throwable exception;

    public StytchFailedToDecryptDataError(Throwable th) {
        super("Failed to decrypt user data", th, null);
        this.exception = th;
    }

    public static /* synthetic */ StytchFailedToDecryptDataError copy$default(StytchFailedToDecryptDataError stytchFailedToDecryptDataError, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = stytchFailedToDecryptDataError.exception;
        }
        return stytchFailedToDecryptDataError.copy(th);
    }

    public final Throwable component1() {
        return this.exception;
    }

    public final StytchFailedToDecryptDataError copy(Throwable th) {
        return new StytchFailedToDecryptDataError(th);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StytchFailedToDecryptDataError) && rg6.d(this.exception, ((StytchFailedToDecryptDataError) obj).exception);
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
        return "StytchFailedToDecryptDataError(exception=" + this.exception + ")";
    }
}
