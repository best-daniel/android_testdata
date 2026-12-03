package com.stytch.sdk.common.errors;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class StytchFailedToCreateCodeChallengeError extends StytchSDKError {
    public static final int $stable = 8;
    private final Throwable exception;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchFailedToCreateCodeChallengeError(Throwable th) {
        super("Failed to generate a PKCE code challenge", th, null);
        th.getClass();
        this.exception = th;
    }

    public static /* synthetic */ StytchFailedToCreateCodeChallengeError copy$default(StytchFailedToCreateCodeChallengeError stytchFailedToCreateCodeChallengeError, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = stytchFailedToCreateCodeChallengeError.exception;
        }
        return stytchFailedToCreateCodeChallengeError.copy(th);
    }

    public final Throwable component1() {
        return this.exception;
    }

    public final StytchFailedToCreateCodeChallengeError copy(Throwable th) {
        th.getClass();
        return new StytchFailedToCreateCodeChallengeError(th);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StytchFailedToCreateCodeChallengeError) && rg6.d(this.exception, ((StytchFailedToCreateCodeChallengeError) obj).exception);
    }

    @Override // com.stytch.sdk.common.errors.StytchSDKError
    public Throwable getException() {
        return this.exception;
    }

    public int hashCode() {
        return this.exception.hashCode();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "StytchFailedToCreateCodeChallengeError(exception=" + this.exception + ")";
    }
}
