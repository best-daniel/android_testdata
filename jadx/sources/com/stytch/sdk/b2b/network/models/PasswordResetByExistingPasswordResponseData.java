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
public final class PasswordResetByExistingPasswordResponseData implements IB2BAuthDataWithMFA, Parcelable {
    private final String intermediateSessionToken;
    private final MemberData member;
    private final boolean memberAuthenticated;
    private final SDKDeviceHistory memberDevice;
    private final String memberEmailId;
    private final String memberId;
    private final B2BSessionData memberSession;
    private final MFARequired mfaRequired;
    private final OrganizationData organization;
    private final PrimaryRequired primaryRequired;
    private final String requestId;
    private final String sessionJwt;
    private final String sessionToken;
    private final int statusCode;
    public static final Parcelable.Creator<PasswordResetByExistingPasswordResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public PasswordResetByExistingPasswordResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "member_session") B2BSessionData b2BSessionData, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, MemberData memberData, OrganizationData organizationData, @zm6(name = "member_email_id") String str4, @zm6(name = "member_id") String str5, @zm6(name = "member_authenticated") boolean z, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str6, @zm6(name = "mfa_required") MFARequired mFARequired, @zm6(name = "primary_required") PrimaryRequired primaryRequired, @zm6(name = "member_device") SDKDeviceHistory sDKDeviceHistory) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        memberData.getClass();
        organizationData.getClass();
        str4.getClass();
        str5.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.memberSession = b2BSessionData;
        this.sessionJwt = str2;
        this.sessionToken = str3;
        this.member = memberData;
        this.organization = organizationData;
        this.memberEmailId = str4;
        this.memberId = str5;
        this.memberAuthenticated = z;
        this.intermediateSessionToken = str6;
        this.mfaRequired = mFARequired;
        this.primaryRequired = primaryRequired;
        this.memberDevice = sDKDeviceHistory;
    }

    public final int component1() {
        return this.statusCode;
    }

    public final boolean component10() {
        return this.memberAuthenticated;
    }

    public final String component11() {
        return this.intermediateSessionToken;
    }

    public final MFARequired component12() {
        return this.mfaRequired;
    }

    public final PrimaryRequired component13() {
        return this.primaryRequired;
    }

    public final SDKDeviceHistory component14() {
        return this.memberDevice;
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

    public final String component8() {
        return this.memberEmailId;
    }

    public final String component9() {
        return this.memberId;
    }

    public final PasswordResetByExistingPasswordResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "member_session") B2BSessionData b2BSessionData, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, MemberData memberData, OrganizationData organizationData, @zm6(name = "member_email_id") String str4, @zm6(name = "member_id") String str5, @zm6(name = "member_authenticated") boolean z, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str6, @zm6(name = "mfa_required") MFARequired mFARequired, @zm6(name = "primary_required") PrimaryRequired primaryRequired, @zm6(name = "member_device") SDKDeviceHistory sDKDeviceHistory) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        memberData.getClass();
        organizationData.getClass();
        str4.getClass();
        str5.getClass();
        return new PasswordResetByExistingPasswordResponseData(i, str, b2BSessionData, str2, str3, memberData, organizationData, str4, str5, z, str6, mFARequired, primaryRequired, sDKDeviceHistory);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordResetByExistingPasswordResponseData)) {
            return false;
        }
        PasswordResetByExistingPasswordResponseData passwordResetByExistingPasswordResponseData = (PasswordResetByExistingPasswordResponseData) obj;
        return this.statusCode == passwordResetByExistingPasswordResponseData.statusCode && rg6.d(this.requestId, passwordResetByExistingPasswordResponseData.requestId) && rg6.d(this.memberSession, passwordResetByExistingPasswordResponseData.memberSession) && rg6.d(this.sessionJwt, passwordResetByExistingPasswordResponseData.sessionJwt) && rg6.d(this.sessionToken, passwordResetByExistingPasswordResponseData.sessionToken) && rg6.d(this.member, passwordResetByExistingPasswordResponseData.member) && rg6.d(this.organization, passwordResetByExistingPasswordResponseData.organization) && rg6.d(this.memberEmailId, passwordResetByExistingPasswordResponseData.memberEmailId) && rg6.d(this.memberId, passwordResetByExistingPasswordResponseData.memberId) && this.memberAuthenticated == passwordResetByExistingPasswordResponseData.memberAuthenticated && rg6.d(this.intermediateSessionToken, passwordResetByExistingPasswordResponseData.intermediateSessionToken) && rg6.d(this.mfaRequired, passwordResetByExistingPasswordResponseData.mfaRequired) && rg6.d(this.primaryRequired, passwordResetByExistingPasswordResponseData.primaryRequired) && rg6.d(this.memberDevice, passwordResetByExistingPasswordResponseData.memberDevice);
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA
    public String getIntermediateSessionToken() {
        return this.intermediateSessionToken;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA
    public MemberData getMember() {
        return this.member;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA
    public boolean getMemberAuthenticated() {
        return this.memberAuthenticated;
    }

    public final SDKDeviceHistory getMemberDevice() {
        return this.memberDevice;
    }

    public final String getMemberEmailId() {
        return this.memberEmailId;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA
    public String getMemberId() {
        return this.memberId;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA
    public B2BSessionData getMemberSession() {
        return this.memberSession;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA
    public MFARequired getMfaRequired() {
        return this.mfaRequired;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA
    public OrganizationData getOrganization() {
        return this.organization;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA
    public PrimaryRequired getPrimaryRequired() {
        return this.primaryRequired;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA, com.stytch.sdk.common.network.models.CommonAuthenticationData
    public String getSessionJwt() {
        return this.sessionJwt;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA, com.stytch.sdk.common.network.models.CommonAuthenticationData
    public String getSessionToken() {
        return this.sessionToken;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        int iH = ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId);
        B2BSessionData b2BSessionData = this.memberSession;
        int i = ksb.i(ksb.h(ksb.h((this.organization.hashCode() + ((this.member.hashCode() + ksb.h(ksb.h((iH + (b2BSessionData == null ? 0 : b2BSessionData.hashCode())) * 31, 31, this.sessionJwt), 31, this.sessionToken)) * 31)) * 31, 31, this.memberEmailId), 31, this.memberId), 31, this.memberAuthenticated);
        String str = this.intermediateSessionToken;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        MFARequired mFARequired = this.mfaRequired;
        int iHashCode2 = (iHashCode + (mFARequired == null ? 0 : mFARequired.hashCode())) * 31;
        PrimaryRequired primaryRequired = this.primaryRequired;
        int iHashCode3 = (iHashCode2 + (primaryRequired == null ? 0 : primaryRequired.hashCode())) * 31;
        SDKDeviceHistory sDKDeviceHistory = this.memberDevice;
        return iHashCode3 + (sDKDeviceHistory != null ? sDKDeviceHistory.hashCode() : 0);
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        B2BSessionData b2BSessionData = this.memberSession;
        String str2 = this.sessionJwt;
        String str3 = this.sessionToken;
        MemberData memberData = this.member;
        OrganizationData organizationData = this.organization;
        String str4 = this.memberEmailId;
        String str5 = this.memberId;
        boolean z = this.memberAuthenticated;
        String str6 = this.intermediateSessionToken;
        MFARequired mFARequired = this.mfaRequired;
        PrimaryRequired primaryRequired = this.primaryRequired;
        SDKDeviceHistory sDKDeviceHistory = this.memberDevice;
        StringBuilder sbQ = hh3.q(i, "PasswordResetByExistingPasswordResponseData(statusCode=", ", requestId=", str, ", memberSession=");
        sbQ.append(b2BSessionData);
        sbQ.append(", sessionJwt=");
        sbQ.append(str2);
        sbQ.append(", sessionToken=");
        sbQ.append(str3);
        sbQ.append(", member=");
        sbQ.append(memberData);
        sbQ.append(", organization=");
        sbQ.append(organizationData);
        sbQ.append(", memberEmailId=");
        sbQ.append(str4);
        sbQ.append(", memberId=");
        sbQ.append(str5);
        sbQ.append(", memberAuthenticated=");
        sbQ.append(z);
        sbQ.append(", intermediateSessionToken=");
        sbQ.append(str6);
        sbQ.append(", mfaRequired=");
        sbQ.append(mFARequired);
        sbQ.append(", primaryRequired=");
        sbQ.append(primaryRequired);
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
        B2BSessionData b2BSessionData = this.memberSession;
        if (b2BSessionData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            b2BSessionData.writeToParcel(parcel, i);
        }
        parcel.writeString(this.sessionJwt);
        parcel.writeString(this.sessionToken);
        this.member.writeToParcel(parcel, i);
        this.organization.writeToParcel(parcel, i);
        parcel.writeString(this.memberEmailId);
        parcel.writeString(this.memberId);
        parcel.writeInt(this.memberAuthenticated ? 1 : 0);
        parcel.writeString(this.intermediateSessionToken);
        MFARequired mFARequired = this.mfaRequired;
        if (mFARequired == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mFARequired.writeToParcel(parcel, i);
        }
        PrimaryRequired primaryRequired = this.primaryRequired;
        if (primaryRequired == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            primaryRequired.writeToParcel(parcel, i);
        }
        SDKDeviceHistory sDKDeviceHistory = this.memberDevice;
        if (sDKDeviceHistory == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            sDKDeviceHistory.writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<PasswordResetByExistingPasswordResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PasswordResetByExistingPasswordResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new PasswordResetByExistingPasswordResponseData(parcel.readInt(), parcel.readString(), parcel.readInt() == 0 ? null : B2BSessionData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), MemberData.CREATOR.createFromParcel(parcel), OrganizationData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readInt() == 0 ? null : MFARequired.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : PrimaryRequired.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : SDKDeviceHistory.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PasswordResetByExistingPasswordResponseData[] newArray(int i) {
            return new PasswordResetByExistingPasswordResponseData[i];
        }
    }
}
