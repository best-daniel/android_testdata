package com.kakao.sdk.common.model;

import defpackage.kva;
import defpackage.l53;
import defpackage.lob;
import defpackage.px3;
import defpackage.rg6;
import defpackage.zpf;
import java.io.Serializable;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva
public final class AuthErrorResponse implements Serializable {
    public static final Companion Companion = new Companion();
    private final String error;
    private final String errorDescription;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return AuthErrorResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ AuthErrorResponse(int i, String str, String str2) {
        if (3 != (i & 3)) {
            zpf.b(i, 3, AuthErrorResponse$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.error = str;
        this.errorDescription = str2;
    }

    public static final void c(AuthErrorResponse authErrorResponse, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        l53Var.q(pluginGeneratedSerialDescriptor, 0, authErrorResponse.error);
        l53Var.r(pluginGeneratedSerialDescriptor, 1, lob.a, authErrorResponse.errorDescription);
    }

    public final String a() {
        return this.error;
    }

    public final String b() {
        return this.errorDescription;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthErrorResponse)) {
            return false;
        }
        AuthErrorResponse authErrorResponse = (AuthErrorResponse) obj;
        return rg6.d(this.error, authErrorResponse.error) && rg6.d(this.errorDescription, authErrorResponse.errorDescription);
    }

    public final int hashCode() {
        int iHashCode = this.error.hashCode() * 31;
        String str = this.errorDescription;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return px3.j("AuthErrorResponse(error=", this.error, ", errorDescription=", this.errorDescription, ")");
    }

    public AuthErrorResponse(String str, String str2) {
        this.error = str;
        this.errorDescription = str2;
    }
}
