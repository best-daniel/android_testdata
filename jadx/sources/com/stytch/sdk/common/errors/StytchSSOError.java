package com.stytch.sdk.common.errors;

import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchSSOError extends StytchSDKError {
    public static final int $stable = 8;
    private final Throwable exception;

    public /* synthetic */ StytchSSOError(Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : th);
    }

    public static /* synthetic */ StytchSSOError copy$default(StytchSSOError stytchSSOError, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = stytchSSOError.exception;
        }
        return stytchSSOError.copy(th);
    }

    public final Throwable component1() {
        return this.exception;
    }

    public final StytchSSOError copy(Throwable th) {
        return new StytchSSOError(th);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StytchSSOError) && rg6.d(this.exception, ((StytchSSOError) obj).exception);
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
        return "StytchSSOError(exception=" + this.exception + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StytchSSOError() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public StytchSSOError(Throwable th) {
        super("", th, null);
        this.exception = th;
    }
}
