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
public final class AuthError extends KakaoSdkError {
    public static final Companion Companion = new Companion();
    private final AuthErrorCause reason;
    private final AuthErrorResponse response;
    private final int statusCode;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return AuthError$$serializer.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AuthError(int i, String str, int i2, AuthErrorCause authErrorCause, AuthErrorResponse authErrorResponse) {
        super(str, 0);
        if (15 != (i & 15)) {
            zpf.b(i, 15, AuthError$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.statusCode = i2;
        this.reason = authErrorCause;
        this.response = authErrorResponse;
    }

    public static final void e(AuthError authError, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        KakaoSdkError.c(authError, l53Var, pluginGeneratedSerialDescriptor);
        l53Var.k(1, authError.statusCode, pluginGeneratedSerialDescriptor);
        l53Var.h(pluginGeneratedSerialDescriptor, 2, AuthErrorCauseSerializer.INSTANCE, authError.reason);
        l53Var.h(pluginGeneratedSerialDescriptor, 3, AuthErrorResponse$$serializer.INSTANCE, authError.response);
    }

    public final AuthErrorCause d() {
        return this.reason;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthError)) {
            return false;
        }
        AuthError authError = (AuthError) obj;
        return this.statusCode == authError.statusCode && this.reason == authError.reason && rg6.d(this.response, authError.response);
    }

    public final int hashCode() {
        return this.response.hashCode() + ((this.reason.hashCode() + (Integer.hashCode(this.statusCode) * 31)) * 31);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "AuthError(statusCode=" + this.statusCode + ", reason=" + this.reason + ", response=" + this.response + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AuthError(int i, AuthErrorCause authErrorCause, AuthErrorResponse authErrorResponse) {
        authErrorCause.getClass();
        authErrorResponse.getClass();
        String strB = authErrorResponse.b();
        super(strB == null ? authErrorResponse.a() : strB);
        this.statusCode = i;
        this.reason = authErrorCause;
        this.response = authErrorResponse;
    }
}
