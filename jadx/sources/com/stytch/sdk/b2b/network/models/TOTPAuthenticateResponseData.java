package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.network.models.SDKDeviceHistory;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class TOTPAuthenticateResponseData implements IB2BAuthData, Parcelable {
    private final MemberData member;
    private final SDKDeviceHistory memberDevice;
    private final String memberId;
    private final B2BSessionData memberSession;
    private final OrganizationData organization;
    private final String requestId;
    private final String sessionJwt;
    private final String sessionToken;
    private final int statusCode;
    public static final Parcelable.Creator<TOTPAuthenticateResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public TOTPAuthenticateResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "member_id") String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str4, @zm6(name = "member_session") B2BSessionData b2BSessionData, MemberData memberData, OrganizationData organizationData, @zm6(name = "member_device") SDKDeviceHistory sDKDeviceHistory) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        b2BSessionData.getClass();
        memberData.getClass();
        organizationData.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.memberId = str2;
        this.sessionToken = str3;
        this.sessionJwt = str4;
        this.memberSession = b2BSessionData;
        this.member = memberData;
        this.organization = organizationData;
        this.memberDevice = sDKDeviceHistory;
    }

    public static /* synthetic */ TOTPAuthenticateResponseData copy$default(TOTPAuthenticateResponseData tOTPAuthenticateResponseData, int i, String str, String str2, String str3, String str4, B2BSessionData b2BSessionData, MemberData memberData, OrganizationData organizationData, SDKDeviceHistory sDKDeviceHistory, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = tOTPAuthenticateResponseData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = tOTPAuthenticateResponseData.requestId;
        }
        if ((i2 & 4) != 0) {
            str2 = tOTPAuthenticateResponseData.memberId;
        }
        if ((i2 & 8) != 0) {
            str3 = tOTPAuthenticateResponseData.sessionToken;
        }
        if ((i2 & 16) != 0) {
            str4 = tOTPAuthenticateResponseData.sessionJwt;
        }
        if ((i2 & 32) != 0) {
            b2BSessionData = tOTPAuthenticateResponseData.memberSession;
        }
        if ((i2 & 64) != 0) {
            memberData = tOTPAuthenticateResponseData.member;
        }
        if ((i2 & 128) != 0) {
            organizationData = tOTPAuthenticateResponseData.organization;
        }
        if ((i2 & 256) != 0) {
            sDKDeviceHistory = tOTPAuthenticateResponseData.memberDevice;
        }
        OrganizationData organizationData2 = organizationData;
        SDKDeviceHistory sDKDeviceHistory2 = sDKDeviceHistory;
        B2BSessionData b2BSessionData2 = b2BSessionData;
        MemberData memberData2 = memberData;
        String str5 = str4;
        String str6 = str2;
        return tOTPAuthenticateResponseData.copy(i, str, str6, str3, str5, b2BSessionData2, memberData2, organizationData2, sDKDeviceHistory2);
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

    public final String component4() {
        return this.sessionToken;
    }

    public final String component5() {
        return this.sessionJwt;
    }

    public final B2BSessionData component6() {
        return this.memberSession;
    }

    public final MemberData component7() {
        return this.member;
    }

    public final OrganizationData component8() {
        return this.organization;
    }

    public final SDKDeviceHistory component9() {
        return this.memberDevice;
    }

    public final TOTPAuthenticateResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "member_id") String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str4, @zm6(name = "member_session") B2BSessionData b2BSessionData, MemberData memberData, OrganizationData organizationData, @zm6(name = "member_device") SDKDeviceHistory sDKDeviceHistory) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        b2BSessionData.getClass();
        memberData.getClass();
        organizationData.getClass();
        return new TOTPAuthenticateResponseData(i, str, str2, str3, str4, b2BSessionData, memberData, organizationData, sDKDeviceHistory);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TOTPAuthenticateResponseData)) {
            return false;
        }
        TOTPAuthenticateResponseData tOTPAuthenticateResponseData = (TOTPAuthenticateResponseData) obj;
        return this.statusCode == tOTPAuthenticateResponseData.statusCode && rg6.d(this.requestId, tOTPAuthenticateResponseData.requestId) && rg6.d(this.memberId, tOTPAuthenticateResponseData.memberId) && rg6.d(this.sessionToken, tOTPAuthenticateResponseData.sessionToken) && rg6.d(this.sessionJwt, tOTPAuthenticateResponseData.sessionJwt) && rg6.d(this.memberSession, tOTPAuthenticateResponseData.memberSession) && rg6.d(this.member, tOTPAuthenticateResponseData.member) && rg6.d(this.organization, tOTPAuthenticateResponseData.organization) && rg6.d(this.memberDevice, tOTPAuthenticateResponseData.memberDevice);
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
        int iHashCode = (this.organization.hashCode() + ((this.member.hashCode() + ((this.memberSession.hashCode() + ksb.h(ksb.h(ksb.h(ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId), 31, this.memberId), 31, this.sessionToken), 31, this.sessionJwt)) * 31)) * 31)) * 31;
        SDKDeviceHistory sDKDeviceHistory = this.memberDevice;
        return iHashCode + (sDKDeviceHistory == null ? 0 : sDKDeviceHistory.hashCode());
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        String str2 = this.memberId;
        String str3 = this.sessionToken;
        String str4 = this.sessionJwt;
        B2BSessionData b2BSessionData = this.memberSession;
        MemberData memberData = this.member;
        OrganizationData organizationData = this.organization;
        SDKDeviceHistory sDKDeviceHistory = this.memberDevice;
        StringBuilder sbQ = hh3.q(i, "TOTPAuthenticateResponseData(statusCode=", ", requestId=", str, ", memberId=");
        qq6.o(sbQ, str2, ", sessionToken=", str3, ", sessionJwt=");
        sbQ.append(str4);
        sbQ.append(", memberSession=");
        sbQ.append(b2BSessionData);
        sbQ.append(", member=");
        sbQ.append(memberData);
        sbQ.append(", organization=");
        sbQ.append(organizationData);
        sbQ.append(", memberDevice=");
        sbQ.append(sDKDeviceHistory);
        sbQ.append(")");
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
        parcel.writeString(this.memberId);
        parcel.writeString(this.sessionToken);
        parcel.writeString(this.sessionJwt);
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
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<TOTPAuthenticateResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TOTPAuthenticateResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new TOTPAuthenticateResponseData(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), B2BSessionData.CREATOR.createFromParcel(parcel), MemberData.CREATOR.createFromParcel(parcel), OrganizationData.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : SDKDeviceHistory.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TOTPAuthenticateResponseData[] newArray(int i) {
            return new TOTPAuthenticateResponseData[i];
        }
    }
}
