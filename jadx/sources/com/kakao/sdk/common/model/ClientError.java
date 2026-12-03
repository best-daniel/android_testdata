package com.kakao.sdk.common.model;

import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ClientError extends KakaoSdkError {
    private final String msg;
    private final ClientErrorCause reason;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ClientError(ClientErrorCause clientErrorCause) {
        String strValue;
        Description description = (Description) clientErrorCause.getClass().getField(clientErrorCause.name()).getAnnotation(Description.class);
        this(clientErrorCause, (description == null || (strValue = description.value()) == null) ? "Client-side error" : strValue);
    }

    @Override // com.kakao.sdk.common.model.KakaoSdkError
    public final String b() {
        return this.msg;
    }

    public final ClientErrorCause d() {
        return this.reason;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClientError)) {
            return false;
        }
        ClientError clientError = (ClientError) obj;
        return this.reason == clientError.reason && rg6.d(this.msg, clientError.msg);
    }

    public final int hashCode() {
        return this.msg.hashCode() + (this.reason.hashCode() * 31);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "ClientError(reason=" + this.reason + ", msg=" + this.msg + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClientError(ClientErrorCause clientErrorCause, String str) {
        super(str);
        clientErrorCause.getClass();
        this.reason = clientErrorCause;
        this.msg = str;
    }
}
