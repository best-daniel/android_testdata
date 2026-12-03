package com.google.android.play.core.integrity;

import defpackage.ch0;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class k extends StandardIntegrityManager.PrepareIntegrityTokenRequest {
    private final long a;
    private final int b;

    public /* synthetic */ k(long j, int i, String str, j jVar) {
        this.a = j;
        this.b = i;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.PrepareIntegrityTokenRequest
    public final int a() {
        return this.b;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.PrepareIntegrityTokenRequest
    public final long b() {
        return this.a;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.PrepareIntegrityTokenRequest
    public final String c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof StandardIntegrityManager.PrepareIntegrityTokenRequest) {
            StandardIntegrityManager.PrepareIntegrityTokenRequest prepareIntegrityTokenRequest = (StandardIntegrityManager.PrepareIntegrityTokenRequest) obj;
            if (this.a == prepareIntegrityTokenRequest.b() && this.b == prepareIntegrityTokenRequest.a()) {
                prepareIntegrityTokenRequest.c();
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        return (this.b ^ ((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003)) * 1000003;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrepareIntegrityTokenRequest{cloudProjectNumber=");
        sb.append(this.a);
        sb.append(", webViewRequestMode=");
        return ch0.h(this.b, ", sessionId=null}", sb);
    }
}
