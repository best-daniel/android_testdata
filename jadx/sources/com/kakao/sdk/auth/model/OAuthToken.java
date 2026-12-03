package com.kakao.sdk.auth.model;

import com.kakao.sdk.common.model.ClientError;
import com.kakao.sdk.common.model.ClientErrorCause;
import defpackage.if3;
import defpackage.k40;
import defpackage.ksb;
import defpackage.kva;
import defpackage.l53;
import defpackage.lob;
import defpackage.rg6;
import defpackage.sob;
import defpackage.yo9;
import defpackage.zpf;
import java.util.Date;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva
public final class OAuthToken {
    public static final Companion Companion = new Companion();
    private final String accessToken;
    private final Date accessTokenExpiresAt;
    private final String idToken;
    private final String refreshToken;
    private final Date refreshTokenExpiresAt;
    private final List<String> scopes;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public static OAuthToken a(AccessTokenResponse accessTokenResponse, OAuthToken oAuthToken) {
            Date dateE;
            accessTokenResponse.getClass();
            long time = new Date().getTime();
            String strA = accessTokenResponse.a();
            Date date = new Date((accessTokenResponse.b() * 1000) + time);
            String strD = accessTokenResponse.d();
            List listF = null;
            if (strD == null) {
                strD = oAuthToken != null ? oAuthToken.d() : null;
                if (strD == null) {
                    throw new ClientError(ClientErrorCause.TokenNotFound, "Refresh token not found in the response.");
                }
            }
            if (accessTokenResponse.d() != null) {
                Long lE = accessTokenResponse.e();
                dateE = lE != null ? new Date((lE.longValue() * 1000) + time) : new Date(time);
            } else {
                dateE = oAuthToken != null ? oAuthToken.e() : null;
                dateE.getClass();
            }
            String strF = accessTokenResponse.f();
            if (strF != null) {
                listF = sob.Y(strF, new String[]{" "}, 6);
            } else if (oAuthToken != null) {
                listF = oAuthToken.f();
            }
            return new OAuthToken(strA, date, strD, dateE, accessTokenResponse.c(), listF);
        }

        public final KSerializer serializer() {
            return OAuthToken$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ OAuthToken(int i, String str, Date date, String str2, Date date2, String str3, List list) {
        if (15 != (i & 15)) {
            zpf.b(i, 15, OAuthToken$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.accessToken = str;
        this.accessTokenExpiresAt = date;
        this.refreshToken = str2;
        this.refreshTokenExpiresAt = date2;
        if ((i & 16) == 0) {
            this.idToken = null;
        } else {
            this.idToken = str3;
        }
        if ((i & 32) == 0) {
            this.scopes = null;
        } else {
            this.scopes = list;
        }
    }

    public static OAuthToken a(OAuthToken oAuthToken) {
        String str = oAuthToken.accessToken;
        Date date = oAuthToken.accessTokenExpiresAt;
        String str2 = oAuthToken.refreshToken;
        Date date2 = oAuthToken.refreshTokenExpiresAt;
        String str3 = oAuthToken.idToken;
        List<String> list = oAuthToken.scopes;
        str.getClass();
        date.getClass();
        str2.getClass();
        date2.getClass();
        return new OAuthToken(str, date, str2, date2, str3, list);
    }

    public static final void g(OAuthToken oAuthToken, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        l53Var.q(pluginGeneratedSerialDescriptor, 0, oAuthToken.accessToken);
        l53Var.h(pluginGeneratedSerialDescriptor, 1, new if3(yo9.a(Date.class), new KSerializer[0]), oAuthToken.accessTokenExpiresAt);
        l53Var.q(pluginGeneratedSerialDescriptor, 2, oAuthToken.refreshToken);
        l53Var.h(pluginGeneratedSerialDescriptor, 3, new if3(yo9.a(Date.class), new KSerializer[0]), oAuthToken.refreshTokenExpiresAt);
        if (l53Var.E(pluginGeneratedSerialDescriptor) || oAuthToken.idToken != null) {
            l53Var.r(pluginGeneratedSerialDescriptor, 4, lob.a, oAuthToken.idToken);
        }
        if (!l53Var.E(pluginGeneratedSerialDescriptor) && oAuthToken.scopes == null) {
            return;
        }
        l53Var.r(pluginGeneratedSerialDescriptor, 5, new k40(lob.a, 0), oAuthToken.scopes);
    }

    public final String b() {
        return this.accessToken;
    }

    public final String c() {
        return this.idToken;
    }

    public final String d() {
        return this.refreshToken;
    }

    public final Date e() {
        return this.refreshTokenExpiresAt;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OAuthToken)) {
            return false;
        }
        OAuthToken oAuthToken = (OAuthToken) obj;
        return rg6.d(this.accessToken, oAuthToken.accessToken) && rg6.d(this.accessTokenExpiresAt, oAuthToken.accessTokenExpiresAt) && rg6.d(this.refreshToken, oAuthToken.refreshToken) && rg6.d(this.refreshTokenExpiresAt, oAuthToken.refreshTokenExpiresAt) && rg6.d(this.idToken, oAuthToken.idToken) && rg6.d(this.scopes, oAuthToken.scopes);
    }

    public final List f() {
        return this.scopes;
    }

    public final int hashCode() {
        int iHashCode = (this.refreshTokenExpiresAt.hashCode() + ksb.h((this.accessTokenExpiresAt.hashCode() + (this.accessToken.hashCode() * 31)) * 31, 31, this.refreshToken)) * 31;
        String str = this.idToken;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.scopes;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "OAuthToken(accessToken=" + this.accessToken + ", accessTokenExpiresAt=" + this.accessTokenExpiresAt + ", refreshToken=" + this.refreshToken + ", refreshTokenExpiresAt=" + this.refreshTokenExpiresAt + ", idToken=" + this.idToken + ", scopes=" + this.scopes + ")";
    }

    public OAuthToken(String str, Date date, String str2, Date date2, String str3, List list) {
        str.getClass();
        this.accessToken = str;
        this.accessTokenExpiresAt = date;
        this.refreshToken = str2;
        this.refreshTokenExpiresAt = date2;
        this.idToken = str3;
        this.scopes = list;
    }
}
