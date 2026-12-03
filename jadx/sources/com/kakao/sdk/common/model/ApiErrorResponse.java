package com.kakao.sdk.common.model;

import defpackage.hh3;
import defpackage.k40;
import defpackage.ksb;
import defpackage.kva;
import defpackage.l53;
import defpackage.lob;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zpf;
import java.io.Serializable;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva
public final class ApiErrorResponse implements Serializable {
    public static final Companion Companion = new Companion();
    private final List<String> allowedScopes;
    private final String apiType;
    private final int code;
    private final String msg;
    private final String reason;
    private final List<String> requiredScopes;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return ApiErrorResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ApiErrorResponse(int i, int i2, String str, String str2, String str3, List list, List list2) {
        if (3 != (i & 3)) {
            zpf.b(i, 3, ApiErrorResponse$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.code = i2;
        this.msg = str;
        if ((i & 4) == 0) {
            this.reason = null;
        } else {
            this.reason = str2;
        }
        if ((i & 8) == 0) {
            this.apiType = null;
        } else {
            this.apiType = str3;
        }
        if ((i & 16) == 0) {
            this.requiredScopes = null;
        } else {
            this.requiredScopes = list;
        }
        if ((i & 32) == 0) {
            this.allowedScopes = null;
        } else {
            this.allowedScopes = list2;
        }
    }

    public static final void f(ApiErrorResponse apiErrorResponse, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        l53Var.k(0, apiErrorResponse.code, pluginGeneratedSerialDescriptor);
        l53Var.q(pluginGeneratedSerialDescriptor, 1, apiErrorResponse.msg);
        if (l53Var.E(pluginGeneratedSerialDescriptor) || apiErrorResponse.reason != null) {
            l53Var.r(pluginGeneratedSerialDescriptor, 2, lob.a, apiErrorResponse.reason);
        }
        if (l53Var.E(pluginGeneratedSerialDescriptor) || apiErrorResponse.apiType != null) {
            l53Var.r(pluginGeneratedSerialDescriptor, 3, lob.a, apiErrorResponse.apiType);
        }
        if (l53Var.E(pluginGeneratedSerialDescriptor) || apiErrorResponse.requiredScopes != null) {
            l53Var.r(pluginGeneratedSerialDescriptor, 4, new k40(lob.a, 0), apiErrorResponse.requiredScopes);
        }
        if (!l53Var.E(pluginGeneratedSerialDescriptor) && apiErrorResponse.allowedScopes == null) {
            return;
        }
        l53Var.r(pluginGeneratedSerialDescriptor, 5, new k40(lob.a, 0), apiErrorResponse.allowedScopes);
    }

    public final List a() {
        return this.allowedScopes;
    }

    public final int b() {
        return this.code;
    }

    public final String c() {
        return this.msg;
    }

    public final String d() {
        return this.reason;
    }

    public final List e() {
        return this.requiredScopes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApiErrorResponse)) {
            return false;
        }
        ApiErrorResponse apiErrorResponse = (ApiErrorResponse) obj;
        return this.code == apiErrorResponse.code && rg6.d(this.msg, apiErrorResponse.msg) && rg6.d(this.reason, apiErrorResponse.reason) && rg6.d(this.apiType, apiErrorResponse.apiType) && rg6.d(this.requiredScopes, apiErrorResponse.requiredScopes) && rg6.d(this.allowedScopes, apiErrorResponse.allowedScopes);
    }

    public final int hashCode() {
        int iH = ksb.h(Integer.hashCode(this.code) * 31, 31, this.msg);
        String str = this.reason;
        int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.apiType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.requiredScopes;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.allowedScopes;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        int i = this.code;
        String str = this.msg;
        String str2 = this.reason;
        String str3 = this.apiType;
        List<String> list = this.requiredScopes;
        List<String> list2 = this.allowedScopes;
        StringBuilder sbQ = hh3.q(i, "ApiErrorResponse(code=", ", msg=", str, ", reason=");
        qq6.o(sbQ, str2, ", apiType=", str3, ", requiredScopes=");
        sbQ.append(list);
        sbQ.append(", allowedScopes=");
        sbQ.append(list2);
        sbQ.append(")");
        return sbQ.toString();
    }

    public ApiErrorResponse(int i, List list, List list2) {
        this.code = i;
        this.msg = "requiredScopes not exist";
        this.reason = null;
        this.apiType = null;
        this.requiredScopes = list;
        this.allowedScopes = list2;
    }
}
