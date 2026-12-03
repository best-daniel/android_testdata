package com.kakao.sdk.common.model;

import defpackage.kva;
import defpackage.l53;
import defpackage.rg6;
import defpackage.zpf;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva
public final class ApiError extends KakaoSdkError {
    public static final Companion Companion = new Companion();
    private final ApiErrorCause reason;
    private final ApiErrorResponse response;
    private final int statusCode;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return ApiError$$serializer.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ApiError(int i, String str, int i2, ApiErrorCause apiErrorCause, ApiErrorResponse apiErrorResponse) {
        super(str, 0);
        if (15 != (i & 15)) {
            zpf.b(i, 15, ApiError$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.statusCode = i2;
        this.reason = apiErrorCause;
        this.response = apiErrorResponse;
    }

    public static final void h(ApiError apiError, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        KakaoSdkError.c(apiError, l53Var, pluginGeneratedSerialDescriptor);
        l53Var.k(1, apiError.statusCode, pluginGeneratedSerialDescriptor);
        l53Var.h(pluginGeneratedSerialDescriptor, 2, ApiErrorCauseSerializer.INSTANCE, apiError.reason);
        l53Var.h(pluginGeneratedSerialDescriptor, 3, ApiErrorResponse$$serializer.INSTANCE, apiError.response);
    }

    public final ApiErrorCause d() {
        return this.reason;
    }

    public final ApiErrorResponse e() {
        return this.response;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApiError)) {
            return false;
        }
        ApiError apiError = (ApiError) obj;
        return this.statusCode == apiError.statusCode && this.reason == apiError.reason && rg6.d(this.response, apiError.response);
    }

    public final int f() {
        return this.statusCode;
    }

    public final boolean g() {
        return this.reason == ApiErrorCause.InvalidToken && rg6.d(this.response.d(), "ACCESS_TOKEN_EXPIRED");
    }

    public final int hashCode() {
        return this.response.hashCode() + ((this.reason.hashCode() + (Integer.hashCode(this.statusCode) * 31)) * 31);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "ApiError(statusCode=" + this.statusCode + ", reason=" + this.reason + ", response=" + this.response + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiError(int i, ApiErrorCause apiErrorCause, ApiErrorResponse apiErrorResponse) {
        super(apiErrorResponse.c());
        apiErrorCause.getClass();
        apiErrorResponse.getClass();
        this.statusCode = i;
        this.reason = apiErrorCause;
        this.response = apiErrorResponse;
    }
}
