package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.network.models.SDKDeviceHistory;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class SMSAuthenticateResponseData implements IB2BAuthData, Parcelable {
    private final MemberData member;
    private final SDKDeviceHistory memberDevice;
    private final B2BSessionData memberSession;
    private final OrganizationData organization;
    private final String requestId;
    private final String sessionJwt;
    private final String sessionToken;
    private final int statusCode;
    public static final Parcelable.Creator<SMSAuthenticateResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public SMSAuthenticateResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "member_session") B2BSessionData b2BSessionData, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, MemberData memberData, OrganizationData organizationData, @zm6(name = "member_device") SDKDeviceHistory sDKDeviceHistory) {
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
        this.memberDevice = sDKDeviceHistory;
    }

    public static /* synthetic */ SMSAuthenticateResponseData copy$default(SMSAuthenticateResponseData sMSAuthenticateResponseData, int i, String str, B2BSessionData b2BSessionData, String str2, String str3, MemberData memberData, OrganizationData organizationData, SDKDeviceHistory sDKDeviceHistory, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sMSAuthenticateResponseData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = sMSAuthenticateResponseData.requestId;
        }
        if ((i2 & 4) != 0) {
            b2BSessionData = sMSAuthenticateResponseData.memberSession;
        }
        if ((i2 & 8) != 0) {
            str2 = sMSAuthenticateResponseData.sessionJwt;
        }
        if ((i2 & 16) != 0) {
            str3 = sMSAuthenticateResponseData.sessionToken;
        }
        if ((i2 & 32) != 0) {
            memberData = sMSAuthenticateResponseData.member;
        }
        if ((i2 & 64) != 0) {
            organizationData = sMSAuthenticateResponseData.organization;
        }
        if ((i2 & 128) != 0) {
            sDKDeviceHistory = sMSAuthenticateResponseData.memberDevice;
        }
        OrganizationData organizationData2 = organizationData;
        SDKDeviceHistory sDKDeviceHistory2 = sDKDeviceHistory;
        String str4 = str3;
        MemberData memberData2 = memberData;
        return sMSAuthenticateResponseData.copy(i, str, b2BSessionData, str2, str4, memberData2, organizationData2, sDKDeviceHistory2);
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

    public final SDKDeviceHistory component8() {
        return this.memberDevice;
    }

    public final SMSAuthenticateResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "member_session") B2BSessionData b2BSessionData, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, MemberData memberData, OrganizationData organizationData, @zm6(name = "member_device") SDKDeviceHistory sDKDeviceHistory) {
        str.getClass();
        b2BSessionData.getClass();
        str2.getClass();
        str3.getClass();
        memberData.getClass();
        organizationData.getClass();
        return new SMSAuthenticateResponseData(i, str, b2BSessionData, str2, str3, memberData, organizationData, sDKDeviceHistory);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SMSAuthenticateResponseData)) {
            return false;
        }
        SMSAuthenticateResponseData sMSAuthenticateResponseData = (SMSAuthenticateResponseData) obj;
        return this.statusCode == sMSAuthenticateResponseData.statusCode && rg6.d(this.requestId, sMSAuthenticateResponseData.requestId) && rg6.d(this.memberSession, sMSAuthenticateResponseData.memberSession) && rg6.d(this.sessionJwt, sMSAuthenticateResponseData.sessionJwt) && rg6.d(this.sessionToken, sMSAuthenticateResponseData.sessionToken) && rg6.d(this.member, sMSAuthenticateResponseData.member) && rg6.d(this.organization, sMSAuthenticateResponseData.organization) && rg6.d(this.memberDevice, sMSAuthenticateResponseData.memberDevice);
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthData
    public MemberData getMember() {
        return this.member;
    }

    public final SDKDeviceHistory getMemberDevice() {
        return this.memberDevice;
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
        int iHashCode = (this.organization.hashCode() + ((this.member.hashCode() + ksb.h(ksb.h((this.memberSession.hashCode() + ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId)) * 31, 31, this.sessionJwt), 31, this.sessionToken)) * 31)) * 31;
        SDKDeviceHistory sDKDeviceHistory = this.memberDevice;
        return iHashCode + (sDKDeviceHistory == null ? 0 : sDKDeviceHistory.hashCode());
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        B2BSessionData b2BSessionData = this.memberSession;
        String str2 = this.sessionJwt;
        String str3 = this.sessionToken;
        MemberData memberData = this.member;
        OrganizationData organizationData = this.organization;
        SDKDeviceHistory sDKDeviceHistory = this.memberDevice;
        StringBuilder sbQ = hh3.q(i, "SMSAuthenticateResponseData(statusCode=", ", requestId=", str, ", memberSession=");
        sbQ.append(b2BSessionData);
        sbQ.append(", sessionJwt=");
        sbQ.append(str2);
        sbQ.append(", sessionToken=");
        sbQ.append(str3);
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
        this.memberSession.writeToParcel(parcel, i);
        parcel.writeString(this.sessionJwt);
        parcel.writeString(this.sessionToken);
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
    public static final class Creator implements Parcelable.Creator<SMSAuthenticateResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SMSAuthenticateResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new SMSAuthenticateResponseData(parcel.readInt(), parcel.readString(), B2BSessionData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), MemberData.CREATOR.createFromParcel(parcel), OrganizationData.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : SDKDeviceHistory.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SMSAuthenticateResponseData[] newArray(int i) {
            return new SMSAuthenticateResponseData[i];
        }
    }
}
