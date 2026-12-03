package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.ih1;
import defpackage.in6;
import defpackage.ksb;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class OIDCConnection implements Parcelable {
    private final String authorizationUrl;
    private final String clientId;
    private final String clientSecret;
    private final String connectionId;
    private final String displayName;
    private final String issuer;
    private final String jwksUrl;
    private final String organizationId;
    private final String redirectUrl;
    private final String status;
    private final String tokenUrl;
    private final String userInfoUrl;
    public static final Parcelable.Creator<OIDCConnection> CREATOR = new Creator();
    public static final int $stable = 8;

    public OIDCConnection(@zm6(name = "organization_id") String str, @zm6(name = "connection_id") String str2, String str3, @zm6(name = "display_name") String str4, @zm6(name = "redirect_url") String str5, String str6, @zm6(name = "client_id") String str7, @zm6(name = "client_secret") String str8, @zm6(name = "authorization_url") String str9, @zm6(name = "token_url") String str10, @zm6(name = "userinfo_url") String str11, @zm6(name = "jwks_url") String str12) {
        ih1.t(str, str2, str3, str4, str5);
        ih1.t(str6, str7, str8, str9, str10);
        str11.getClass();
        str12.getClass();
        this.organizationId = str;
        this.connectionId = str2;
        this.status = str3;
        this.displayName = str4;
        this.redirectUrl = str5;
        this.issuer = str6;
        this.clientId = str7;
        this.clientSecret = str8;
        this.authorizationUrl = str9;
        this.tokenUrl = str10;
        this.userInfoUrl = str11;
        this.jwksUrl = str12;
    }

    public static /* synthetic */ OIDCConnection copy$default(OIDCConnection oIDCConnection, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oIDCConnection.organizationId;
        }
        if ((i & 2) != 0) {
            str2 = oIDCConnection.connectionId;
        }
        if ((i & 4) != 0) {
            str3 = oIDCConnection.status;
        }
        if ((i & 8) != 0) {
            str4 = oIDCConnection.displayName;
        }
        if ((i & 16) != 0) {
            str5 = oIDCConnection.redirectUrl;
        }
        if ((i & 32) != 0) {
            str6 = oIDCConnection.issuer;
        }
        if ((i & 64) != 0) {
            str7 = oIDCConnection.clientId;
        }
        if ((i & 128) != 0) {
            str8 = oIDCConnection.clientSecret;
        }
        if ((i & 256) != 0) {
            str9 = oIDCConnection.authorizationUrl;
        }
        if ((i & 512) != 0) {
            str10 = oIDCConnection.tokenUrl;
        }
        if ((i & 1024) != 0) {
            str11 = oIDCConnection.userInfoUrl;
        }
        if ((i & 2048) != 0) {
            str12 = oIDCConnection.jwksUrl;
        }
        String str13 = str11;
        String str14 = str12;
        String str15 = str9;
        String str16 = str10;
        String str17 = str7;
        String str18 = str8;
        String str19 = str5;
        String str20 = str6;
        return oIDCConnection.copy(str, str2, str3, str4, str19, str20, str17, str18, str15, str16, str13, str14);
    }

    public final String component1() {
        return this.organizationId;
    }

    public final String component10() {
        return this.tokenUrl;
    }

    public final String component11() {
        return this.userInfoUrl;
    }

    public final String component12() {
        return this.jwksUrl;
    }

    public final String component2() {
        return this.connectionId;
    }

    public final String component3() {
        return this.status;
    }

    public final String component4() {
        return this.displayName;
    }

    public final String component5() {
        return this.redirectUrl;
    }

    public final String component6() {
        return this.issuer;
    }

    public final String component7() {
        return this.clientId;
    }

    public final String component8() {
        return this.clientSecret;
    }

    public final String component9() {
        return this.authorizationUrl;
    }

    public final OIDCConnection copy(@zm6(name = "organization_id") String str, @zm6(name = "connection_id") String str2, String str3, @zm6(name = "display_name") String str4, @zm6(name = "redirect_url") String str5, String str6, @zm6(name = "client_id") String str7, @zm6(name = "client_secret") String str8, @zm6(name = "authorization_url") String str9, @zm6(name = "token_url") String str10, @zm6(name = "userinfo_url") String str11, @zm6(name = "jwks_url") String str12) {
        ih1.t(str, str2, str3, str4, str5);
        ih1.t(str6, str7, str8, str9, str10);
        str11.getClass();
        str12.getClass();
        return new OIDCConnection(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OIDCConnection)) {
            return false;
        }
        OIDCConnection oIDCConnection = (OIDCConnection) obj;
        return rg6.d(this.organizationId, oIDCConnection.organizationId) && rg6.d(this.connectionId, oIDCConnection.connectionId) && rg6.d(this.status, oIDCConnection.status) && rg6.d(this.displayName, oIDCConnection.displayName) && rg6.d(this.redirectUrl, oIDCConnection.redirectUrl) && rg6.d(this.issuer, oIDCConnection.issuer) && rg6.d(this.clientId, oIDCConnection.clientId) && rg6.d(this.clientSecret, oIDCConnection.clientSecret) && rg6.d(this.authorizationUrl, oIDCConnection.authorizationUrl) && rg6.d(this.tokenUrl, oIDCConnection.tokenUrl) && rg6.d(this.userInfoUrl, oIDCConnection.userInfoUrl) && rg6.d(this.jwksUrl, oIDCConnection.jwksUrl);
    }

    public final String getAuthorizationUrl() {
        return this.authorizationUrl;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getClientSecret() {
        return this.clientSecret;
    }

    public final String getConnectionId() {
        return this.connectionId;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getIssuer() {
        return this.issuer;
    }

    public final String getJwksUrl() {
        return this.jwksUrl;
    }

    public final String getOrganizationId() {
        return this.organizationId;
    }

    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTokenUrl() {
        return this.tokenUrl;
    }

    public final String getUserInfoUrl() {
        return this.userInfoUrl;
    }

    public int hashCode() {
        return this.jwksUrl.hashCode() + ksb.h(ksb.h(ksb.h(ksb.h(ksb.h(ksb.h(ksb.h(ksb.h(ksb.h(ksb.h(this.organizationId.hashCode() * 31, 31, this.connectionId), 31, this.status), 31, this.displayName), 31, this.redirectUrl), 31, this.issuer), 31, this.clientId), 31, this.clientSecret), 31, this.authorizationUrl), 31, this.tokenUrl), 31, this.userInfoUrl);
    }

    public String toString() {
        String str = this.organizationId;
        String str2 = this.connectionId;
        String str3 = this.status;
        String str4 = this.displayName;
        String str5 = this.redirectUrl;
        String str6 = this.issuer;
        String str7 = this.clientId;
        String str8 = this.clientSecret;
        String str9 = this.authorizationUrl;
        String str10 = this.tokenUrl;
        String str11 = this.userInfoUrl;
        String str12 = this.jwksUrl;
        StringBuilder sbO = ch0.o("OIDCConnection(organizationId=", str, ", connectionId=", str2, ", status=");
        qq6.o(sbO, str3, ", displayName=", str4, ", redirectUrl=");
        qq6.o(sbO, str5, ", issuer=", str6, ", clientId=");
        qq6.o(sbO, str7, ", clientSecret=", str8, ", authorizationUrl=");
        qq6.o(sbO, str9, ", tokenUrl=", str10, ", userInfoUrl=");
        return qq6.j(sbO, str11, ", jwksUrl=", str12, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.organizationId);
        parcel.writeString(this.connectionId);
        parcel.writeString(this.status);
        parcel.writeString(this.displayName);
        parcel.writeString(this.redirectUrl);
        parcel.writeString(this.issuer);
        parcel.writeString(this.clientId);
        parcel.writeString(this.clientSecret);
        parcel.writeString(this.authorizationUrl);
        parcel.writeString(this.tokenUrl);
        parcel.writeString(this.userInfoUrl);
        parcel.writeString(this.jwksUrl);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<OIDCConnection> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OIDCConnection createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OIDCConnection(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OIDCConnection[] newArray(int i) {
            return new OIDCConnection[i];
        }
    }
}
