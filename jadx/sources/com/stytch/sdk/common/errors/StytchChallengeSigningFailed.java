package com.stytch.sdk.common.errors;

import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchChallengeSigningFailed extends StytchSDKError {
    public static final int $stable = 8;
    private final Throwable exception;

    public StytchChallengeSigningFailed(Throwable th) {
        super("Failed to sign the challenge with the key.", th, null);
        this.exception = th;
    }

    public static /* synthetic */ StytchChallengeSigningFailed copy$default(StytchChallengeSigningFailed stytchChallengeSigningFailed, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = stytchChallengeSigningFailed.exception;
        }
        return stytchChallengeSigningFailed.copy(th);
    }

    public final Throwable component1() {
        return this.exception;
    }

    public final StytchChallengeSigningFailed copy(Throwable th) {
        return new StytchChallengeSigningFailed(th);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StytchChallengeSigningFailed) && rg6.d(this.exception, ((StytchChallengeSigningFailed) obj).exception);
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
        return "StytchChallengeSigningFailed(exception=" + this.exception + ")";
    }
}
