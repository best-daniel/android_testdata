package com.kakao.sdk.auth.model;

import defpackage.kva;
import defpackage.l53;
import defpackage.rg6;
import defpackage.zpf;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva
public final class CertTokenInfo {
    public static final Companion Companion = new Companion();
    private final OAuthToken token;
    private final String txId;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return CertTokenInfo$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CertTokenInfo(int i, OAuthToken oAuthToken, String str) {
        if (3 != (i & 3)) {
            zpf.b(i, 3, CertTokenInfo$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.token = oAuthToken;
        this.txId = str;
    }

    public static final void a(CertTokenInfo certTokenInfo, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        l53Var.h(pluginGeneratedSerialDescriptor, 0, OAuthToken$$serializer.INSTANCE, certTokenInfo.token);
        l53Var.q(pluginGeneratedSerialDescriptor, 1, certTokenInfo.txId);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CertTokenInfo)) {
            return false;
        }
        CertTokenInfo certTokenInfo = (CertTokenInfo) obj;
        return rg6.d(this.token, certTokenInfo.token) && rg6.d(this.txId, certTokenInfo.txId);
    }

    public final int hashCode() {
        return this.txId.hashCode() + (this.token.hashCode() * 31);
    }

    public final String toString() {
        return "CertTokenInfo(token=" + this.token + ", txId=" + this.txId + ")";
    }
}
