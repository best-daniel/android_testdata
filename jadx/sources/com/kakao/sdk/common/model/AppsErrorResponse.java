package com.kakao.sdk.common.model;

import defpackage.kva;
import defpackage.l53;
import defpackage.px3;
import defpackage.rg6;
import defpackage.zpf;
import java.io.Serializable;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva
public final class AppsErrorResponse implements Serializable {
    public static final Companion Companion = new Companion();
    private final String errorCode;
    private final String errorMessage;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return AppsErrorResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ AppsErrorResponse(int i, String str, String str2) {
        if (3 != (i & 3)) {
            zpf.b(i, 3, AppsErrorResponse$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.errorCode = str;
        this.errorMessage = str2;
    }

    public static final void a(AppsErrorResponse appsErrorResponse, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        l53Var.q(pluginGeneratedSerialDescriptor, 0, appsErrorResponse.errorCode);
        l53Var.q(pluginGeneratedSerialDescriptor, 1, appsErrorResponse.errorMessage);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppsErrorResponse)) {
            return false;
        }
        AppsErrorResponse appsErrorResponse = (AppsErrorResponse) obj;
        return rg6.d(this.errorCode, appsErrorResponse.errorCode) && rg6.d(this.errorMessage, appsErrorResponse.errorMessage);
    }

    public final int hashCode() {
        return this.errorMessage.hashCode() + (this.errorCode.hashCode() * 31);
    }

    public final String toString() {
        return px3.j("AppsErrorResponse(errorCode=", this.errorCode, ", errorMessage=", this.errorMessage, ")");
    }
}
