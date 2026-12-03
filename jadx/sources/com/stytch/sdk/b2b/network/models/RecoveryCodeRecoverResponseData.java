package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.network.models.SDKDeviceHistory;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;
import defpackage.px3;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class RecoveryCodeRecoverResponseData implements IB2BAuthData, Parcelable {
    private final MemberData member;
    private final SDKDeviceHistory memberDevice;
    private final String memberId;
    private final B2BSessionData memberSession;
    private final OrganizationData organization;
    private final int recoveryCodesRemaining;
    private final String requestId;
    private final String sessionJwt;
    private final String sessionToken;
    private final int statusCode;
    public static final Parcelable.Creator<RecoveryCodeRecoverResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public RecoveryCodeRecoverResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "member_id") String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str4, @zm6(name = "member_session") B2BSessionData b2BSessionData, MemberData memberData, OrganizationData organizationData, @zm6(name = "recovery_codes_remaining") int i2, @zm6(name = "member_device") SDKDeviceHistory sDKDeviceHistory) {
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
        this.recoveryCodesRemaining = i2;
        this.memberDevice = sDKDeviceHistory;
    }

    public static /* synthetic */ RecoveryCodeRecoverResponseData copy$default(RecoveryCodeRecoverResponseData recoveryCodeRecoverResponseData, int i, String str, String str2, String str3, String str4, B2BSessionData b2BSessionData, MemberData memberData, OrganizationData organizationData, int i2, SDKDeviceHistory sDKDeviceHistory, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = recoveryCodeRecoverResponseData.statusCode;
        }
        if ((i3 & 2) != 0) {
            str = recoveryCodeRecoverResponseData.requestId;
        }
        if ((i3 & 4) != 0) {
            str2 = recoveryCodeRecoverResponseData.memberId;
        }
        if ((i3 & 8) != 0) {
            str3 = recoveryCodeRecoverResponseData.sessionToken;
        }
        if ((i3 & 16) != 0) {
            str4 = recoveryCodeRecoverResponseData.sessionJwt;
        }
        if ((i3 & 32) != 0) {
            b2BSessionData = recoveryCodeRecoverResponseData.memberSession;
        }
        if ((i3 & 64) != 0) {
            memberData = recoveryCodeRecoverResponseData.member;
        }
        if ((i3 & 128) != 0) {
            organizationData = recoveryCodeRecoverResponseData.organization;
        }
        if ((i3 & 256) != 0) {
            i2 = recoveryCodeRecoverResponseData.recoveryCodesRemaining;
        }
        if ((i3 & 512) != 0) {
            sDKDeviceHistory = recoveryCodeRecoverResponseData.memberDevice;
        }
        int i4 = i2;
        SDKDeviceHistory sDKDeviceHistory2 = sDKDeviceHistory;
        MemberData memberData2 = memberData;
        OrganizationData organizationData2 = organizationData;
        String str5 = str4;
        B2BSessionData b2BSessionData2 = b2BSessionData;
        return recoveryCodeRecoverResponseData.copy(i, str, str2, str3, str5, b2BSessionData2, memberData2, organizationData2, i4, sDKDeviceHistory2);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final SDKDeviceHistory component10() {
        return this.memberDevice;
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

    public final int component9() {
        return this.recoveryCodesRemaining;
    }

    public final RecoveryCodeRecoverResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "member_id") String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str4, @zm6(name = "member_session") B2BSessionData b2BSessionData, MemberData memberData, OrganizationData organizationData, @zm6(name = "recovery_codes_remaining") int i2, @zm6(name = "member_device") SDKDeviceHistory sDKDeviceHistory) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        b2BSessionData.getClass();
        memberData.getClass();
        organizationData.getClass();
        return new RecoveryCodeRecoverResponseData(i, str, str2, str3, str4, b2BSessionData, memberData, organizationData, i2, sDKDeviceHistory);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecoveryCodeRecoverResponseData)) {
            return false;
        }
        RecoveryCodeRecoverResponseData recoveryCodeRecoverResponseData = (RecoveryCodeRecoverResponseData) obj;
        return this.statusCode == recoveryCodeRecoverResponseData.statusCode && rg6.d(this.requestId, recoveryCodeRecoverResponseData.requestId) && rg6.d(this.memberId, recoveryCodeRecoverResponseData.memberId) && rg6.d(this.sessionToken, recoveryCodeRecoverResponseData.sessionToken) && rg6.d(this.sessionJwt, recoveryCodeRecoverResponseData.sessionJwt) && rg6.d(this.memberSession, recoveryCodeRecoverResponseData.memberSession) && rg6.d(this.member, recoveryCodeRecoverResponseData.member) && rg6.d(this.organization, recoveryCodeRecoverResponseData.organization) && this.recoveryCodesRemaining == recoveryCodeRecoverResponseData.recoveryCodesRemaining && rg6.d(this.memberDevice, recoveryCodeRecoverResponseData.memberDevice);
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

    public final int getRecoveryCodesRemaining() {
        return this.recoveryCodesRemaining;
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
        int iC = px3.c(this.recoveryCodesRemaining, (this.organization.hashCode() + ((this.member.hashCode() + ((this.memberSession.hashCode() + ksb.h(ksb.h(ksb.h(ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId), 31, this.memberId), 31, this.sessionToken), 31, this.sessionJwt)) * 31)) * 31)) * 31, 31);
        SDKDeviceHistory sDKDeviceHistory = this.memberDevice;
        return iC + (sDKDeviceHistory == null ? 0 : sDKDeviceHistory.hashCode());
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
        int i2 = this.recoveryCodesRemaining;
        SDKDeviceHistory sDKDeviceHistory = this.memberDevice;
        StringBuilder sbQ = hh3.q(i, "RecoveryCodeRecoverResponseData(statusCode=", ", requestId=", str, ", memberId=");
        qq6.o(sbQ, str2, ", sessionToken=", str3, ", sessionJwt=");
        sbQ.append(str4);
        sbQ.append(", memberSession=");
        sbQ.append(b2BSessionData);
        sbQ.append(", member=");
        sbQ.append(memberData);
        sbQ.append(", organization=");
        sbQ.append(organizationData);
        sbQ.append(", recoveryCodesRemaining=");
        sbQ.append(i2);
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
        parcel.writeInt(this.recoveryCodesRemaining);
        SDKDeviceHistory sDKDeviceHistory = this.memberDevice;
        if (sDKDeviceHistory == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            sDKDeviceHistory.writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<RecoveryCodeRecoverResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RecoveryCodeRecoverResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new RecoveryCodeRecoverResponseData(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), B2BSessionData.CREATOR.createFromParcel(parcel), MemberData.CREATOR.createFromParcel(parcel), OrganizationData.CREATOR.createFromParcel(parcel), parcel.readInt(), parcel.readInt() == 0 ? null : SDKDeviceHistory.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RecoveryCodeRecoverResponseData[] newArray(int i) {
            return new RecoveryCodeRecoverResponseData[i];
        }
    }
}
