package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.ConstantsKt;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class SessionsAuthenticateResponseData implements IB2BAuthData, Parcelable {
    private final MemberData member;
    private final B2BSessionData memberSession;
    private final OrganizationData organization;
    private final String requestId;
    private final String sessionJwt;
    private final String sessionToken;
    private final int statusCode;
    public static final Parcelable.Creator<SessionsAuthenticateResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public SessionsAuthenticateResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "member_session") B2BSessionData b2BSessionData, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, MemberData memberData, OrganizationData organizationData) {
        str.getClass();
        b2BSessionData.getClass();
        str2.getClass();
        str3.getClass();
        memberData.getClass();
        organizationData.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.memberSession = b2BSessionData;
        this.sessionJwt = str2;
        this.sessionToken = str3;
        this.member = memberData;
        this.organization = organizationData;
    }

    public static /* synthetic */ SessionsAuthenticateResponseData copy$default(SessionsAuthenticateResponseData sessionsAuthenticateResponseData, int i, String str, B2BSessionData b2BSessionData, String str2, String str3, MemberData memberData, OrganizationData organizationData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sessionsAuthenticateResponseData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = sessionsAuthenticateResponseData.requestId;
        }
        if ((i2 & 4) != 0) {
            b2BSessionData = sessionsAuthenticateResponseData.memberSession;
        }
        if ((i2 & 8) != 0) {
            str2 = sessionsAuthenticateResponseData.sessionJwt;
        }
        if ((i2 & 16) != 0) {
            str3 = sessionsAuthenticateResponseData.sessionToken;
        }
        if ((i2 & 32) != 0) {
            memberData = sessionsAuthenticateResponseData.member;
        }
        if ((i2 & 64) != 0) {
            organizationData = sessionsAuthenticateResponseData.organization;
        }
        MemberData memberData2 = memberData;
        OrganizationData organizationData2 = organizationData;
        String str4 = str3;
        B2BSessionData b2BSessionData2 = b2BSessionData;
        return sessionsAuthenticateResponseData.copy(i, str, b2BSessionData2, str2, str4, memberData2, organizationData2);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final String component2() {
        return this.requestId;
    }

    public final B2BSessionData component3() {
        return this.memberSession;
    }

    public final String component4() {
        return this.sessionJwt;
    }

    public final String component5() {
        return this.sessionToken;
    }

    public final MemberData component6() {
        return this.member;
    }

    public final OrganizationData component7() {
        return this.organization;
    }

    public final SessionsAuthenticateResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "member_session") B2BSessionData b2BSessionData, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, MemberData memberData, OrganizationData organizationData) {
        str.getClass();
        b2BSessionData.getClass();
        str2.getClass();
        str3.getClass();
        memberData.getClass();
        organizationData.getClass();
        return new SessionsAuthenticateResponseData(i, str, b2BSessionData, str2, str3, memberData, organizationData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionsAuthenticateResponseData)) {
            return false;
        }
        SessionsAuthenticateResponseData sessionsAuthenticateResponseData = (SessionsAuthenticateResponseData) obj;
        return this.statusCode == sessionsAuthenticateResponseData.statusCode && rg6.d(this.requestId, sessionsAuthenticateResponseData.requestId) && rg6.d(this.memberSession, sessionsAuthenticateResponseData.memberSession) && rg6.d(this.sessionJwt, sessionsAuthenticateResponseData.sessionJwt) && rg6.d(this.sessionToken, sessionsAuthenticateResponseData.sessionToken) && rg6.d(this.member, sessionsAuthenticateResponseData.member) && rg6.d(this.organization, sessionsAuthenticateResponseData.organization);
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthData
    public MemberData getMember() {
        return this.member;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthData
    public B2BSessionData getMemberSession() {
        return this.memberSession;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthData
    public OrganizationData getOrganization() {
        return this.organization;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthData, com.stytch.sdk.common.network.models.CommonAuthenticationData
    public String getSessionJwt() {
        return this.sessionJwt;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthData, com.stytch.sdk.common.network.models.CommonAuthenticationData
    public String getSessionToken() {
        return this.sessionToken;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        return this.organization.hashCode() + ((this.member.hashCode() + ksb.h(ksb.h((this.memberSession.hashCode() + ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId)) * 31, 31, this.sessionJwt), 31, this.sessionToken)) * 31);
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        B2BSessionData b2BSessionData = this.memberSession;
        String str2 = this.sessionJwt;
        String str3 = this.sessionToken;
        MemberData memberData = this.member;
        OrganizationData organizationData = this.organization;
        StringBuilder sbQ = hh3.q(i, "SessionsAuthenticateResponseData(statusCode=", ", requestId=", str, ", memberSession=");
        sbQ.append(b2BSessionData);
        sbQ.append(", sessionJwt=");
        sbQ.append(str2);
        sbQ.append(", sessionToken=");
        sbQ.append(str3);
        sbQ.append(", member=");
        sbQ.append(memberData);
        sbQ.append(", organization=");
        sbQ.append(organizationData);
        sbQ.append(")");
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
        this.memberSession.writeToParcel(parcel, i);
        parcel.writeString(this.sessionJwt);
        parcel.writeString(this.sessionToken);
        this.member.writeToParcel(parcel, i);
        this.organization.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<SessionsAuthenticateResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SessionsAuthenticateResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new SessionsAuthenticateResponseData(parcel.readInt(), parcel.readString(), B2BSessionData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), MemberData.CREATOR.createFromParcel(parcel), OrganizationData.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SessionsAuthenticateResponseData[] newArray(int i) {
            return new SessionsAuthenticateResponseData[i];
        }
    }
}
