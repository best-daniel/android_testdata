package com.stytch.sdk.common.errors;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class StytchInternalError extends StytchSDKError {
    public static final int $stable = 8;
    private final Throwable exception;
    private final String message;

    public /* synthetic */ StytchInternalError(Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : th, (i & 2) != 0 ? "An internal error has occurred. Please contact Stytch if this occurs." : str);
    }

    public static /* synthetic */ StytchInternalError copy$default(StytchInternalError stytchInternalError, Throwable th, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            th = stytchInternalError.exception;
        }
        if ((i & 2) != 0) {
            str = stytchInternalError.message;
        }
        return stytchInternalError.copy(th, str);
    }

    public final Throwable component1() {
        return this.exception;
    }

    public final String component2() {
        return this.message;
    }

    public final StytchInternalError copy(Throwable th, String str) {
        str.getClass();
        return new StytchInternalError(th, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StytchInternalError)) {
            return false;
        }
        StytchInternalError stytchInternalError = (StytchInternalError) obj;
        return rg6.d(this.exception, stytchInternalError.exception) && rg6.d(this.message, stytchInternalError.message);
    }

    @Override // com.stytch.sdk.common.errors.StytchSDKError
    public Throwable getException() {
        return this.exception;
    }

    @Override // com.stytch.sdk.common.errors.StytchError, java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public int hashCode() {
        Throwable th = this.exception;
        return this.message.hashCode() + ((th == null ? 0 : th.hashCode()) * 31);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "StytchInternalError(exception=" + this.exception + ", message=" + this.message + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StytchInternalError() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchInternalError(Throwable th, String str) {
        super(str, th, null);
        str.getClass();
        this.exception = th;
        this.message = str;
    }
}
