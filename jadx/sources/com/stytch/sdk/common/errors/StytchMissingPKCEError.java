package com.stytch.sdk.common.errors;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class StytchMissingPKCEError extends StytchSDKError {
    public static final int $stable = 8;
    private final Throwable exception;

    public StytchMissingPKCEError(Throwable th) {
        super("The PKCE code challenge or code verifier is missing. Make sure this flow is completed on the same device on which it was started.", th, null);
        this.exception = th;
    }

    public static /* synthetic */ StytchMissingPKCEError copy$default(StytchMissingPKCEError stytchMissingPKCEError, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = stytchMissingPKCEError.exception;
        }
        return stytchMissingPKCEError.copy(th);
    }

    public final Throwable component1() {
        return this.exception;
    }

    public final StytchMissingPKCEError copy(Throwable th) {
        return new StytchMissingPKCEError(th);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StytchMissingPKCEError) && rg6.d(this.exception, ((StytchMissingPKCEError) obj).exception);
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
        return "StytchMissingPKCEError(exception=" + this.exception + ")";
    }
}
