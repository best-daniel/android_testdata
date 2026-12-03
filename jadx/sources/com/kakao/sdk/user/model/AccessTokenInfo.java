package com.kakao.sdk.user.model;

import defpackage.gl7;
import defpackage.hh3;
import defpackage.kva;
import defpackage.l53;
import defpackage.px3;
import defpackage.rg6;
import defpackage.zpf;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva
public final class AccessTokenInfo {
    public static final Companion Companion = new Companion();
    private final int appId;
    private final long expiresIn;
    private final Long expiresInMillis;
    private final Long id;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return AccessTokenInfo$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ AccessTokenInfo(int i, Long l, long j, int i2, Long l2) {
        if (15 != (i & 15)) {
            zpf.b(i, 15, AccessTokenInfo$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = l;
        this.expiresIn = j;
        this.appId = i2;
        this.expiresInMillis = l2;
    }

    public static final void a(AccessTokenInfo accessTokenInfo, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        gl7 gl7Var = gl7.a;
        l53Var.r(pluginGeneratedSerialDescriptor, 0, gl7Var, accessTokenInfo.id);
        l53Var.D(pluginGeneratedSerialDescriptor, 1, accessTokenInfo.expiresIn);
        l53Var.k(2, accessTokenInfo.appId, pluginGeneratedSerialDescriptor);
        l53Var.r(pluginGeneratedSerialDescriptor, 3, gl7Var, accessTokenInfo.expiresInMillis);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccessTokenInfo)) {
            return false;
        }
        AccessTokenInfo accessTokenInfo = (AccessTokenInfo) obj;
        return rg6.d(this.id, accessTokenInfo.id) && this.expiresIn == accessTokenInfo.expiresIn && this.appId == accessTokenInfo.appId && rg6.d(this.expiresInMillis, accessTokenInfo.expiresInMillis);
    }

    public final int hashCode() {
        Long l = this.id;
        int iC = px3.c(this.appId, hh3.e((l == null ? 0 : l.hashCode()) * 31, this.expiresIn, 31), 31);
        Long l2 = this.expiresInMillis;
        return iC + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return "AccessTokenInfo(id=" + this.id + ", expiresIn=" + this.expiresIn + ", appId=" + this.appId + ", expiresInMillis=" + this.expiresInMillis + ")";
    }
}
