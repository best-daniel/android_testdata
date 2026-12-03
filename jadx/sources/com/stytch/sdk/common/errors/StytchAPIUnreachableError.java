package com.stytch.sdk.common.errors;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class StytchAPIUnreachableError extends StytchError {
    public static final int $stable = 8;
    private final Throwable exception;
    private final String message;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchAPIUnreachableError(String str, Throwable th) {
        super(str, null);
        str.getClass();
        this.message = str;
        this.exception = th;
    }

    public static /* synthetic */ StytchAPIUnreachableError copy$default(StytchAPIUnreachableError stytchAPIUnreachableError, String str, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = stytchAPIUnreachableError.message;
        }
        if ((i & 2) != 0) {
            th = stytchAPIUnreachableError.exception;
        }
        return stytchAPIUnreachableError.copy(str, th);
    }

    public final String component1() {
        return this.message;
    }

    public final Throwable component2() {
        return this.exception;
    }

    public final StytchAPIUnreachableError copy(String str, Throwable th) {
        str.getClass();
        return new StytchAPIUnreachableError(str, th);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StytchAPIUnreachableError)) {
            return false;
        }
        StytchAPIUnreachableError stytchAPIUnreachableError = (StytchAPIUnreachableError) obj;
        return rg6.d(this.message, stytchAPIUnreachableError.message) && rg6.d(this.exception, stytchAPIUnreachableError.exception);
    }

    public final Throwable getException() {
        return this.exception;
    }

    @Override // com.stytch.sdk.common.errors.StytchError, java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int iHashCode = this.message.hashCode() * 31;
        Throwable th = this.exception;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "StytchAPIUnreachableError(message=" + this.message + ", exception=" + this.exception + ")";
    }

    public /* synthetic */ StytchAPIUnreachableError(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th);
    }
}
