package com.stytch.sdk.consumer.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.ConstantsKt;
import defpackage.ch0;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class OAuthData implements IAuthData, Parcelable {
    private final String oauthUserRegistrationId;
    private final String providerSubject;
    private final String providerType;
    private final OAuthProviderValues providerValues;
    private final String requestId;
    private final SessionData session;
    private final String sessionJwt;
    private final String sessionToken;
    private final int statusCode;
    private final UserData user;
    public static final Parcelable.Creator<OAuthData> CREATOR = new Creator();
    public static final int $stable = 8;

    public OAuthData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, SessionData sessionData, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, UserData userData, @zm6(name = "oauth_user_registration_id") String str4, @zm6(name = "provider_subject") String str5, @zm6(name = "provider_type") String str6, @zm6(name = "provider_values") OAuthProviderValues oAuthProviderValues) {
        str.getClass();
        sessionData.getClass();
        str2.getClass();
        str3.getClass();
        userData.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        oAuthProviderValues.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.session = sessionData;
        this.sessionJwt = str2;
        this.sessionToken = str3;
        this.user = userData;
        this.oauthUserRegistrationId = str4;
        this.providerSubject = str5;
        this.providerType = str6;
        this.providerValues = oAuthProviderValues;
    }

    public static /* synthetic */ OAuthData copy$default(OAuthData oAuthData, int i, String str, SessionData sessionData, String str2, String str3, UserData userData, String str4, String str5, String str6, OAuthProviderValues oAuthProviderValues, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = oAuthData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = oAuthData.requestId;
        }
        if ((i2 & 4) != 0) {
            sessionData = oAuthData.session;
        }
        if ((i2 & 8) != 0) {
            str2 = oAuthData.sessionJwt;
        }
        if ((i2 & 16) != 0) {
            str3 = oAuthData.sessionToken;
        }
        if ((i2 & 32) != 0) {
            userData = oAuthData.user;
        }
        if ((i2 & 64) != 0) {
            str4 = oAuthData.oauthUserRegistrationId;
        }
        if ((i2 & 128) != 0) {
            str5 = oAuthData.providerSubject;
        }
        if ((i2 & 256) != 0) {
            str6 = oAuthData.providerType;
        }
        if ((i2 & 512) != 0) {
            oAuthProviderValues = oAuthData.providerValues;
        }
        String str7 = str6;
        OAuthProviderValues oAuthProviderValues2 = oAuthProviderValues;
        String str8 = str4;
        String str9 = str5;
        String str10 = str3;
        UserData userData2 = userData;
        return oAuthData.copy(i, str, sessionData, str2, str10, userData2, str8, str9, str7, oAuthProviderValues2);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final OAuthProviderValues component10() {
        return this.providerValues;
    }

    public final String component2() {
        return this.requestId;
    }

    public final SessionData component3() {
        return this.session;
    }

    public final String component4() {
        return this.sessionJwt;
    }

    public final String component5() {
        return this.sessionToken;
    }

    public final UserData component6() {
        return this.user;
    }

    public final String component7() {
        return this.oauthUserRegistrationId;
    }

    public final String component8() {
        return this.providerSubject;
    }

    public final String component9() {
        return this.providerType;
    }

    public final OAuthData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, SessionData sessionData, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, UserData userData, @zm6(name = "oauth_user_registration_id") String str4, @zm6(name = "provider_subject") String str5, @zm6(name = "provider_type") String str6, @zm6(name = "provider_values") OAuthProviderValues oAuthProviderValues) {
        str.getClass();
        sessionData.getClass();
        str2.getClass();
        str3.getClass();
        userData.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        oAuthProviderValues.getClass();
        return new OAuthData(i, str, sessionData, str2, str3, userData, str4, str5, str6, oAuthProviderValues);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OAuthData)) {
            return false;
        }
        OAuthData oAuthData = (OAuthData) obj;
        return this.statusCode == oAuthData.statusCode && rg6.d(this.requestId, oAuthData.requestId) && rg6.d(this.session, oAuthData.session) && rg6.d(this.sessionJwt, oAuthData.sessionJwt) && rg6.d(this.sessionToken, oAuthData.sessionToken) && rg6.d(this.user, oAuthData.user) && rg6.d(this.oauthUserRegistrationId, oAuthData.oauthUserRegistrationId) && rg6.d(this.providerSubject, oAuthData.providerSubject) && rg6.d(this.providerType, oAuthData.providerType) && rg6.d(this.providerValues, oAuthData.providerValues);
    }

    public final String getOauthUserRegistrationId() {
        return this.oauthUserRegistrationId;
    }

    public final String getProviderSubject() {
        return this.providerSubject;
    }

    public final String getProviderType() {
        return this.providerType;
    }

    public final OAuthProviderValues getProviderValues() {
        return this.providerValues;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    @Override // com.stytch.sdk.consumer.network.models.IAuthData
    public SessionData getSession() {
        return this.session;
    }

    @Override // com.stytch.sdk.consumer.network.models.IAuthData, com.stytch.sdk.common.network.models.CommonAuthenticationData
    public String getSessionJwt() {
        return this.sessionJwt;
    }

    @Override // com.stytch.sdk.consumer.network.models.IAuthData, com.stytch.sdk.common.network.models.CommonAuthenticationData
    public String getSessionToken() {
        return this.sessionToken;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    @Override // com.stytch.sdk.consumer.network.models.IAuthData
    public UserData getUser() {
        return this.user;
    }

    public int hashCode() {
        return this.providerValues.hashCode() + ksb.h(ksb.h(ksb.h((this.user.hashCode() + ksb.h(ksb.h((this.session.hashCode() + ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId)) * 31, 31, this.sessionJwt), 31, this.sessionToken)) * 31, 31, this.oauthUserRegistrationId), 31, this.providerSubject), 31, this.providerType);
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        SessionData sessionData = this.session;
        String str2 = this.sessionJwt;
        String str3 = this.sessionToken;
        UserData userData = this.user;
        String str4 = this.oauthUserRegistrationId;
        String str5 = this.providerSubject;
        String str6 = this.providerType;
        OAuthProviderValues oAuthProviderValues = this.providerValues;
        StringBuilder sbQ = hh3.q(i, "OAuthData(statusCode=", ", requestId=", str, ", session=");
        sbQ.append(sessionData);
        sbQ.append(", sessionJwt=");
        sbQ.append(str2);
        sbQ.append(", sessionToken=");
        sbQ.append(str3);
        sbQ.append(", user=");
        sbQ.append(userData);
        sbQ.append(", oauthUserRegistrationId=");
        qq6.o(sbQ, str4, ", providerSubject=", str5, ", providerType=");
        sbQ.append(str6);
        sbQ.append(", providerValues=");
        sbQ.append(oAuthProviderValues);
        sbQ.append(")");
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
        this.session.writeToParcel(parcel, i);
        parcel.writeString(this.sessionJwt);
        parcel.writeString(this.sessionToken);
        this.user.writeToParcel(parcel, i);
        parcel.writeString(this.oauthUserRegistrationId);
        parcel.writeString(this.providerSubject);
        parcel.writeString(this.providerType);
        this.providerValues.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class OAuthProviderValues implements Parcelable {
        private final String accessToken;
        private final String idToken;
        private final String refreshToken;
        private final List<String> scopes;
        public static final Parcelable.Creator<OAuthProviderValues> CREATOR = new Creator();
        public static final int $stable = 8;

        public OAuthProviderValues(@zm6(name = "access_token") String str, @zm6(name = "refresh_token") String str2, @zm6(name = "id_token") String str3, List<String> list) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            list.getClass();
            this.accessToken = str;
            this.refreshToken = str2;
            this.idToken = str3;
            this.scopes = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OAuthProviderValues copy$default(OAuthProviderValues oAuthProviderValues, String str, String str2, String str3, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = oAuthProviderValues.accessToken;
            }
            if ((i & 2) != 0) {
                str2 = oAuthProviderValues.refreshToken;
            }
            if ((i & 4) != 0) {
                str3 = oAuthProviderValues.idToken;
            }
            if ((i & 8) != 0) {
                list = oAuthProviderValues.scopes;
            }
            return oAuthProviderValues.copy(str, str2, str3, list);
        }

        public final String component1() {
            return this.accessToken;
        }

        public final String component2() {
            return this.refreshToken;
        }

        public final String component3() {
            return this.idToken;
        }

        public final List<String> component4() {
            return this.scopes;
        }

        public final OAuthProviderValues copy(@zm6(name = "access_token") String str, @zm6(name = "refresh_token") String str2, @zm6(name = "id_token") String str3, List<String> list) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            list.getClass();
            return new OAuthProviderValues(str, str2, str3, list);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OAuthProviderValues)) {
                return false;
            }
            OAuthProviderValues oAuthProviderValues = (OAuthProviderValues) obj;
            return rg6.d(this.accessToken, oAuthProviderValues.accessToken) && rg6.d(this.refreshToken, oAuthProviderValues.refreshToken) && rg6.d(this.idToken, oAuthProviderValues.idToken) && rg6.d(this.scopes, oAuthProviderValues.scopes);
        }

        public final String getAccessToken() {
            return this.accessToken;
        }

        public final String getIdToken() {
            return this.idToken;
        }

        public final String getRefreshToken() {
            return this.refreshToken;
        }

        public final List<String> getScopes() {
            return this.scopes;
        }

        public int hashCode() {
            return this.scopes.hashCode() + ksb.h(ksb.h(this.accessToken.hashCode() * 31, 31, this.refreshToken), 31, this.idToken);
        }

        public String toString() {
            String str = this.accessToken;
            String str2 = this.refreshToken;
            String str3 = this.idToken;
            List<String> list = this.scopes;
            StringBuilder sbO = ch0.o("OAuthProviderValues(accessToken=", str, ", refreshToken=", str2, ", idToken=");
            sbO.append(str3);
            sbO.append(", scopes=");
            sbO.append(list);
            sbO.append(")");
            return sbO.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.accessToken);
            parcel.writeString(this.refreshToken);
            parcel.writeString(this.idToken);
            parcel.writeStringList(this.scopes);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<OAuthProviderValues> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OAuthProviderValues createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new OAuthProviderValues(parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OAuthProviderValues[] newArray(int i) {
                return new OAuthProviderValues[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<OAuthData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OAuthData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OAuthData(parcel.readInt(), parcel.readString(), SessionData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), UserData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), OAuthProviderValues.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OAuthData[] newArray(int i) {
            return new OAuthData[i];
        }
    }
}
