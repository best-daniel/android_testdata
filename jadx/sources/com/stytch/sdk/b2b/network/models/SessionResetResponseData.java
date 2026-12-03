package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.network.models.SDKDeviceHistory;
import defpackage.ch0;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class SessionResetResponseData implements IB2BAuthData, Parcelable {
    private final MemberData member;
    private final SDKDeviceHistory memberDevice;
    private final String memberId;
    private final B2BSessionData memberSession;
    private final OrganizationData organization;
    private final String requestId;
    private final String sessionJwt;
    private final String sessionToken;
    private final int statusCode;
    public static final Parcelable.Creator<SessionResetResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public SessionResetResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "member_id") String str2, @zm6(name = "member_session") B2BSessionData b2BSessionData, MemberData memberData, OrganizationData organizationData, @zm6(name = "member_device") SDKDeviceHistory sDKDeviceHistory, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str4) {
        str.getClass();
        str2.getClass();
        b2BSessionData.getClass();
        memberData.getClass();
        organizationData.getClass();
        str3.getClass();
        str4.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.memberId = str2;
        this.memberSession = b2BSessionData;
        this.member = memberData;
        this.organization = organizationData;
        this.memberDevice = sDKDeviceHistory;
        this.sessionJwt = str3;
        this.sessionToken = str4;
    }

    public static /* synthetic */ SessionResetResponseData copy$default(SessionResetResponseData sessionResetResponseData, int i, String str, String str2, B2BSessionData b2BSessionData, MemberData memberData, OrganizationData organizationData, SDKDeviceHistory sDKDeviceHistory, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sessionResetResponseData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = sessionResetResponseData.requestId;
        }
        if ((i2 & 4) != 0) {
            str2 = sessionResetResponseData.memberId;
        }
        if ((i2 & 8) != 0) {
            b2BSessionData = sessionResetResponseData.memberSession;
        }
        if ((i2 & 16) != 0) {
            memberData = sessionResetResponseData.member;
        }
        if ((i2 & 32) != 0) {
            organizationData = sessionResetResponseData.organization;
        }
        if ((i2 & 64) != 0) {
            sDKDeviceHistory = sessionResetResponseData.memberDevice;
        }
        if ((i2 & 128) != 0) {
            str3 = sessionResetResponseData.sessionJwt;
        }
        if ((i2 & 256) != 0) {
            str4 = sessionResetResponseData.sessionToken;
        }
        String str5 = str3;
        String str6 = str4;
        OrganizationData organizationData2 = organizationData;
        SDKDeviceHistory sDKDeviceHistory2 = sDKDeviceHistory;
        MemberData memberData2 = memberData;
        String str7 = str2;
        return sessionResetResponseData.copy(i, str, str7, b2BSessionData, memberData2, organizationData2, sDKDeviceHistory2, str5, str6);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final String component2() {
        return this.requestId;
    }

    public final String component3() {
        return this.memberId;
    }

    public final B2BSessionData component4() {
        return this.memberSession;
    }

    public final MemberData component5() {
        return this.member;
    }

    public final OrganizationData component6() {
        return this.organization;
    }

    public final SDKDeviceHistory component7() {
        return this.memberDevice;
    }

    public final String component8() {
        return this.sessionJwt;
    }

    public final String component9() {
        return this.sessionToken;
    }

    public final SessionResetResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "member_id") String str2, @zm6(name = "member_session") B2BSessionData b2BSessionData, MemberData memberData, OrganizationData organizationData, @zm6(name = "member_device") SDKDeviceHistory sDKDeviceHistory, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str4) {
        str.getClass();
        str2.getClass();
        b2BSessionData.getClass();
        memberData.getClass();
        organizationData.getClass();
        str3.getClass();
        str4.getClass();
        return new SessionResetResponseData(i, str, str2, b2BSessionData, memberData, organizationData, sDKDeviceHistory, str3, str4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionResetResponseData)) {
            return false;
        }
        SessionResetResponseData sessionResetResponseData = (SessionResetResponseData) obj;
        return this.statusCode == sessionResetResponseData.statusCode && rg6.d(this.requestId, sessionResetResponseData.requestId) && rg6.d(this.memberId, sessionResetResponseData.memberId) && rg6.d(this.memberSession, sessionResetResponseData.memberSession) && rg6.d(this.member, sessionResetResponseData.member) && rg6.d(this.organization, sessionResetResponseData.organization) && rg6.d(this.memberDevice, sessionResetResponseData.memberDevice) && rg6.d(this.sessionJwt, sessionResetResponseData.sessionJwt) && rg6.d(this.sessionToken, sessionResetResponseData.sessionToken);
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthData
    public MemberData getMember() {
        return this.member;
    }

    public final SDKDeviceHistory getMemberDevice() {
        return this.memberDevice;
    }

    public final String getMemberId() {
        return this.memberId;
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
        int iHashCode = (this.organization.hashCode() + ((this.member.hashCode() + ((this.memberSession.hashCode() + ksb.h(ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId), 31, this.memberId)) * 31)) * 31)) * 31;
        SDKDeviceHistory sDKDeviceHistory = this.memberDevice;
        return this.sessionToken.hashCode() + ksb.h((iHashCode + (sDKDeviceHistory == null ? 0 : sDKDeviceHistory.hashCode())) * 31, 31, this.sessionJwt);
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        String str2 = this.memberId;
        B2BSessionData b2BSessionData = this.memberSession;
        MemberData memberData = this.member;
        OrganizationData organizationData = this.organization;
        SDKDeviceHistory sDKDeviceHistory = this.memberDevice;
        String str3 = this.sessionJwt;
        String str4 = this.sessionToken;
        StringBuilder sbQ = hh3.q(i, "SessionResetResponseData(statusCode=", ", requestId=", str, ", memberId=");
        sbQ.append(str2);
        sbQ.append(", memberSession=");
        sbQ.append(b2BSessionData);
        sbQ.append(", member=");
        sbQ.append(memberData);
        sbQ.append(", organization=");
        sbQ.append(organizationData);
        sbQ.append(", memberDevice=");
        sbQ.append(sDKDeviceHistory);
        sbQ.append(", sessionJwt=");
        sbQ.append(str3);
        sbQ.append(", sessionToken=");
        return ch0.l(sbQ, str4, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
        parcel.writeString(this.memberId);
        this.memberSession.writeToParcel(parcel, i);
        this.member.writeToParcel(parcel, i);
        this.organization.writeToParcel(parcel, i);
        SDKDeviceHistory sDKDeviceHistory = this.memberDevice;
        if (sDKDeviceHistory == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            sDKDeviceHistory.writeToParcel(parcel, i);
        }
        parcel.writeString(this.sessionJwt);
        parcel.writeString(this.sessionToken);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<SessionResetResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SessionResetResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new SessionResetResponseData(parcel.readInt(), parcel.readString(), parcel.readString(), B2BSessionData.CREATOR.createFromParcel(parcel), MemberData.CREATOR.createFromParcel(parcel), OrganizationData.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : SDKDeviceHistory.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SessionResetResponseData[] newArray(int i) {
            return new SessionResetResponseData[i];
        }
    }
}
