package com.stytch.sdk.common.errors;

import androidx.activity.result.ActivityResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class UnknownOAuthOrSSOError extends StytchSDKError {
    public static final int $stable = 8;
    private final ActivityResult result;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnknownOAuthOrSSOError(ActivityResult activityResult) {
        super("The OAuth or SSO flow completed unexpectedly", null, 2, null);
        activityResult.getClass();
        this.result = activityResult;
    }

    public static /* synthetic */ UnknownOAuthOrSSOError copy$default(UnknownOAuthOrSSOError unknownOAuthOrSSOError, ActivityResult activityResult, int i, Object obj) {
        if ((i & 1) != 0) {
            activityResult = unknownOAuthOrSSOError.result;
        }
        return unknownOAuthOrSSOError.copy(activityResult);
    }

    public final ActivityResult component1() {
        return this.result;
    }

    public final UnknownOAuthOrSSOError copy(ActivityResult activityResult) {
        activityResult.getClass();
        return new UnknownOAuthOrSSOError(activityResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UnknownOAuthOrSSOError) && rg6.d(this.result, ((UnknownOAuthOrSSOError) obj).result);
    }

    public final ActivityResult getResult() {
        return this.result;
    }

    public int hashCode() {
        return this.result.hashCode();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "UnknownOAuthOrSSOError(result=" + this.result + ")";
    }
}
