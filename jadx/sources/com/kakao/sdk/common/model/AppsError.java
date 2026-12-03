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
public final class AppsError extends KakaoSdkError {
    public static final Companion Companion = new Companion();
    private final AppsErrorCause reason;
    private final AppsErrorResponse response;
    private final int statusCode;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return AppsError$$serializer.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AppsError(int i, String str, int i2, AppsErrorCause appsErrorCause, AppsErrorResponse appsErrorResponse) {
        super(str, 0);
        if (15 != (i & 15)) {
            zpf.b(i, 15, AppsError$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.statusCode = i2;
        this.reason = appsErrorCause;
        this.response = appsErrorResponse;
    }

    public static final void d(AppsError appsError, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        KakaoSdkError.c(appsError, l53Var, pluginGeneratedSerialDescriptor);
        l53Var.k(1, appsError.statusCode, pluginGeneratedSerialDescriptor);
        l53Var.h(pluginGeneratedSerialDescriptor, 2, AppsErrorCauseSerializer.INSTANCE, appsError.reason);
        l53Var.h(pluginGeneratedSerialDescriptor, 3, AppsErrorResponse$$serializer.INSTANCE, appsError.response);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppsError)) {
            return false;
        }
        AppsError appsError = (AppsError) obj;
        return this.statusCode == appsError.statusCode && this.reason == appsError.reason && rg6.d(this.response, appsError.response);
    }

    public final int hashCode() {
        return this.response.hashCode() + ((this.reason.hashCode() + (Integer.hashCode(this.statusCode) * 31)) * 31);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "AppsError(statusCode=" + this.statusCode + ", reason=" + this.reason + ", response=" + this.response + ")";
    }
}
