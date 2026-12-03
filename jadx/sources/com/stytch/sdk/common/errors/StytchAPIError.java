package com.stytch.sdk.common.errors;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.ch0;
import defpackage.ksb;
import defpackage.qq6;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class StytchAPIError extends StytchError {
    public static final int $stable = 0;
    private final StytchAPIErrorType errorType;
    private final String message;
    private final String requestId;
    private final int statusCode;
    private final String url;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchAPIError(String str, StytchAPIErrorType stytchAPIErrorType, String str2, String str3, int i) {
        super(str2, null);
        stytchAPIErrorType.getClass();
        str2.getClass();
        this.requestId = str;
        this.errorType = stytchAPIErrorType;
        this.message = str2;
        this.url = str3;
        this.statusCode = i;
    }

    public static /* synthetic */ StytchAPIError copy$default(StytchAPIError stytchAPIError, String str, StytchAPIErrorType stytchAPIErrorType, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stytchAPIError.requestId;
        }
        if ((i2 & 2) != 0) {
            stytchAPIErrorType = stytchAPIError.errorType;
        }
        if ((i2 & 4) != 0) {
            str2 = stytchAPIError.message;
        }
        if ((i2 & 8) != 0) {
            str3 = stytchAPIError.url;
        }
        if ((i2 & 16) != 0) {
            i = stytchAPIError.statusCode;
        }
        int i3 = i;
        String str4 = str2;
        return stytchAPIError.copy(str, stytchAPIErrorType, str4, str3, i3);
    }

    public final String component1() {
        return this.requestId;
    }

    public final StytchAPIErrorType component2() {
        return this.errorType;
    }

    public final String component3() {
        return this.message;
    }

    public final String component4() {
        return this.url;
    }

    public final int component5() {
        return this.statusCode;
    }

    public final StytchAPIError copy(String str, StytchAPIErrorType stytchAPIErrorType, String str2, String str3, int i) {
        stytchAPIErrorType.getClass();
        str2.getClass();
        return new StytchAPIError(str, stytchAPIErrorType, str2, str3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StytchAPIError)) {
            return false;
        }
        StytchAPIError stytchAPIError = (StytchAPIError) obj;
        return rg6.d(this.requestId, stytchAPIError.requestId) && this.errorType == stytchAPIError.errorType && rg6.d(this.message, stytchAPIError.message) && rg6.d(this.url, stytchAPIError.url) && this.statusCode == stytchAPIError.statusCode;
    }

    public final StytchAPIErrorType getErrorType() {
        return this.errorType;
    }

    @Override // com.stytch.sdk.common.errors.StytchError, java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.requestId;
        int iH = ksb.h((this.errorType.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31, 31, this.message);
        String str2 = this.url;
        return Integer.hashCode(this.statusCode) + ((iH + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final boolean isUnrecoverableError$sdk_release() {
        return StytchAPIErrorKt.UNRECOVERABLE_ERRORS.contains(this.errorType);
    }

    @Override // java.lang.Throwable
    public String toString() {
        String str = this.requestId;
        StytchAPIErrorType stytchAPIErrorType = this.errorType;
        String str2 = this.message;
        String str3 = this.url;
        int i = this.statusCode;
        StringBuilder sb = new StringBuilder("StytchAPIError(requestId=");
        sb.append(str);
        sb.append(", errorType=");
        sb.append(stytchAPIErrorType);
        sb.append(", message=");
        qq6.o(sb, str2, ", url=", str3, ", statusCode=");
        return ch0.h(i, ")", sb);
    }

    public /* synthetic */ StytchAPIError(String str, StytchAPIErrorType stytchAPIErrorType, String str2, String str3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, stytchAPIErrorType, str2, (i2 & 8) != 0 ? null : str3, i);
    }
}
