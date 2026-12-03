package com.kakao.sdk.auth.model;

import defpackage.ch0;
import defpackage.gl7;
import defpackage.hh3;
import defpackage.ksb;
import defpackage.kva;
import defpackage.l53;
import defpackage.lob;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zpf;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva
public final class AccessTokenResponse {
    public static final Companion Companion = new Companion();
    private final String accessToken;
    private final long accessTokenExpiresIn;
    private final String idToken;
    private final String refreshToken;
    private final Long refreshTokenExpiresIn;
    private final String scope;
    private final String scopes;
    private final String tokenType;
    private final String txId;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return AccessTokenResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ AccessTokenResponse(int i, String str, String str2, long j, Long l, String str3, String str4, String str5, String str6, String str7) {
        if (37 != (i & 37)) {
            zpf.b(i, 37, AccessTokenResponse$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.accessToken = str;
        if ((i & 2) == 0) {
            this.refreshToken = null;
        } else {
            this.refreshToken = str2;
        }
        this.accessTokenExpiresIn = j;
        if ((i & 8) == 0) {
            this.refreshTokenExpiresIn = null;
        } else {
            this.refreshTokenExpiresIn = l;
        }
        if ((i & 16) == 0) {
            this.idToken = null;
        } else {
            this.idToken = str3;
        }
        this.tokenType = str4;
        if ((i & 64) == 0) {
            this.scope = null;
        } else {
            this.scope = str5;
        }
        if ((i & 128) == 0) {
            this.scopes = null;
        } else {
            this.scopes = str6;
        }
        if ((i & 256) == 0) {
            this.txId = null;
        } else {
            this.txId = str7;
        }
    }

    public static final void g(AccessTokenResponse accessTokenResponse, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        l53Var.q(pluginGeneratedSerialDescriptor, 0, accessTokenResponse.accessToken);
        if (l53Var.E(pluginGeneratedSerialDescriptor) || accessTokenResponse.refreshToken != null) {
            l53Var.r(pluginGeneratedSerialDescriptor, 1, lob.a, accessTokenResponse.refreshToken);
        }
        l53Var.D(pluginGeneratedSerialDescriptor, 2, accessTokenResponse.accessTokenExpiresIn);
        if (l53Var.E(pluginGeneratedSerialDescriptor) || accessTokenResponse.refreshTokenExpiresIn != null) {
            l53Var.r(pluginGeneratedSerialDescriptor, 3, gl7.a, accessTokenResponse.refreshTokenExpiresIn);
        }
        if (l53Var.E(pluginGeneratedSerialDescriptor) || accessTokenResponse.idToken != null) {
            l53Var.r(pluginGeneratedSerialDescriptor, 4, lob.a, accessTokenResponse.idToken);
        }
        l53Var.q(pluginGeneratedSerialDescriptor, 5, accessTokenResponse.tokenType);
        if (l53Var.E(pluginGeneratedSerialDescriptor) || accessTokenResponse.scope != null) {
            l53Var.r(pluginGeneratedSerialDescriptor, 6, lob.a, accessTokenResponse.scope);
        }
        if (l53Var.E(pluginGeneratedSerialDescriptor) || accessTokenResponse.scopes != null) {
            l53Var.r(pluginGeneratedSerialDescriptor, 7, lob.a, accessTokenResponse.scopes);
        }
        if (!l53Var.E(pluginGeneratedSerialDescriptor) && accessTokenResponse.txId == null) {
            return;
        }
        l53Var.r(pluginGeneratedSerialDescriptor, 8, lob.a, accessTokenResponse.txId);
    }

    public final String a() {
        return this.accessToken;
    }

    public final long b() {
        return this.accessTokenExpiresIn;
    }

    public final String c() {
        return this.idToken;
    }

    public final String d() {
        return this.refreshToken;
    }

    public final Long e() {
        return this.refreshTokenExpiresIn;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccessTokenResponse)) {
            return false;
        }
        AccessTokenResponse accessTokenResponse = (AccessTokenResponse) obj;
        return rg6.d(this.accessToken, accessTokenResponse.accessToken) && rg6.d(this.refreshToken, accessTokenResponse.refreshToken) && this.accessTokenExpiresIn == accessTokenResponse.accessTokenExpiresIn && rg6.d(this.refreshTokenExpiresIn, accessTokenResponse.refreshTokenExpiresIn) && rg6.d(this.idToken, accessTokenResponse.idToken) && rg6.d(this.tokenType, accessTokenResponse.tokenType) && rg6.d(this.scope, accessTokenResponse.scope) && rg6.d(this.scopes, accessTokenResponse.scopes) && rg6.d(this.txId, accessTokenResponse.txId);
    }

    public final String f() {
        return this.scope;
    }

    public final int hashCode() {
        int iHashCode = this.accessToken.hashCode() * 31;
        String str = this.refreshToken;
        int iE = hh3.e((iHashCode + (str == null ? 0 : str.hashCode())) * 31, this.accessTokenExpiresIn, 31);
        Long l = this.refreshTokenExpiresIn;
        int iHashCode2 = (iE + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.idToken;
        int iH = ksb.h((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.tokenType);
        String str3 = this.scope;
        int iHashCode3 = (iH + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.scopes;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.txId;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        String str = this.accessToken;
        String str2 = this.refreshToken;
        long j = this.accessTokenExpiresIn;
        Long l = this.refreshTokenExpiresIn;
        String str3 = this.idToken;
        String str4 = this.tokenType;
        String str5 = this.scope;
        String str6 = this.scopes;
        String str7 = this.txId;
        StringBuilder sbO = ch0.o("AccessTokenResponse(accessToken=", str, ", refreshToken=", str2, ", accessTokenExpiresIn=");
        sbO.append(j);
        sbO.append(", refreshTokenExpiresIn=");
        sbO.append(l);
        qq6.o(sbO, ", idToken=", str3, ", tokenType=", str4);
        qq6.o(sbO, ", scope=", str5, ", scopes=", str6);
        return hh3.k(sbO, ", txId=", str7, ")");
    }
}
