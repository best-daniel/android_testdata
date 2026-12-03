package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.network.models.SDKDeviceHistory;
import defpackage.in6;
import defpackage.ksb;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class B2BEMLAuthenticateData implements IB2BAuthDataWithMFA, Parcelable {
    private final String intermediateSessionToken;
    private final MemberData member;
    private final boolean memberAuthenticated;
    private final SDKDeviceHistory memberDevice;
    private final String memberId;
    private final B2BSessionData memberSession;
    private final String methodId;
    private final MFARequired mfaRequired;
    private final OrganizationData organization;
    private final String organizationId;
    private final PrimaryRequired primaryRequired;
    private final boolean resetSessions;
    private final String sessionJwt;
    private final String sessionToken;
    public static final Parcelable.Creator<B2BEMLAuthenticateData> CREATOR = new Creator();
    public static final int $stable = 8;

    public B2BEMLAuthenticateData(MemberData memberData, @zm6(name = "organization_id") String str, @zm6(name = "method_id") String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str4, @zm6(name = "member_session") B2BSessionData b2BSessionData, @zm6(name = "reset_sessions") boolean z, @zm6(name = "member_id") String str5, OrganizationData organizationData, @zm6(name = "member_authenticated") boolean z2, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str6, @zm6(name = "mfa_required") MFARequired mFARequired, @zm6(name = "primary_required") PrimaryRequired primaryRequired, @zm6(name = "member_device") SDKDeviceHistory sDKDeviceHistory) {
        memberData.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        organizationData.getClass();
        this.member = memberData;
        this.organizationId = str;
        this.methodId = str2;
        this.sessionToken = str3;
        this.sessionJwt = str4;
        this.memberSession = b2BSessionData;
        this.resetSessions = z;
        this.memberId = str5;
        this.organization = organizationData;
        this.memberAuthenticated = z2;
        this.intermediateSessionToken = str6;
        this.mfaRequired = mFARequired;
        this.primaryRequired = primaryRequired;
        this.memberDevice = sDKDeviceHistory;
    }

    public final MemberData component1() {
        return this.member;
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
        return this.organizationId;
    }

    public final String component3() {
        return this.methodId;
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

    public final boolean component7() {
        return this.resetSessions;
    }

    public final String component8() {
        return this.memberId;
    }

    public final OrganizationData component9() {
        return this.organization;
    }

    public final B2BEMLAuthenticateData copy(MemberData memberData, @zm6(name = "organization_id") String str, @zm6(name = "method_id") String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str4, @zm6(name = "member_session") B2BSessionData b2BSessionData, @zm6(name = "reset_sessions") boolean z, @zm6(name = "member_id") String str5, OrganizationData organizationData, @zm6(name = "member_authenticated") boolean z2, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str6, @zm6(name = "mfa_required") MFARequired mFARequired, @zm6(name = "primary_required") PrimaryRequired primaryRequired, @zm6(name = "member_device") SDKDeviceHistory sDKDeviceHistory) {
        memberData.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        organizationData.getClass();
        return new B2BEMLAuthenticateData(memberData, str, str2, str3, str4, b2BSessionData, z, str5, organizationData, z2, str6, mFARequired, primaryRequired, sDKDeviceHistory);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B2BEMLAuthenticateData)) {
            return false;
        }
        B2BEMLAuthenticateData b2BEMLAuthenticateData = (B2BEMLAuthenticateData) obj;
        return rg6.d(this.member, b2BEMLAuthenticateData.member) && rg6.d(this.organizationId, b2BEMLAuthenticateData.organizationId) && rg6.d(this.methodId, b2BEMLAuthenticateData.methodId) && rg6.d(this.sessionToken, b2BEMLAuthenticateData.sessionToken) && rg6.d(this.sessionJwt, b2BEMLAuthenticateData.sessionJwt) && rg6.d(this.memberSession, b2BEMLAuthenticateData.memberSession) && this.resetSessions == b2BEMLAuthenticateData.resetSessions && rg6.d(this.memberId, b2BEMLAuthenticateData.memberId) && rg6.d(this.organization, b2BEMLAuthenticateData.organization) && this.memberAuthenticated == b2BEMLAuthenticateData.memberAuthenticated && rg6.d(this.intermediateSessionToken, b2BEMLAuthenticateData.intermediateSessionToken) && rg6.d(this.mfaRequired, b2BEMLAuthenticateData.mfaRequired) && rg6.d(this.primaryRequired, b2BEMLAuthenticateData.primaryRequired) && rg6.d(this.memberDevice, b2BEMLAuthenticateData.memberDevice);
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

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA
    public String getMemberId() {
        return this.memberId;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA
    public B2BSessionData getMemberSession() {
        return this.memberSession;
    }

    public final String getMethodId() {
        return this.methodId;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA
    public MFARequired getMfaRequired() {
        return this.mfaRequired;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA
    public OrganizationData getOrganization() {
        return this.organization;
    }

    public final String getOrganizationId() {
        return this.organizationId;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA
    public PrimaryRequired getPrimaryRequired() {
        return this.primaryRequired;
    }

    public final boolean getResetSessions() {
        return this.resetSessions;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA, com.stytch.sdk.common.network.models.CommonAuthenticationData
    public String getSessionJwt() {
        return this.sessionJwt;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA, com.stytch.sdk.common.network.models.CommonAuthenticationData
    public String getSessionToken() {
        return this.sessionToken;
    }

    public int hashCode() {
        int iH = ksb.h(ksb.h(ksb.h(ksb.h(this.member.hashCode() * 31, 31, this.organizationId), 31, this.methodId), 31, this.sessionToken), 31, this.sessionJwt);
        B2BSessionData b2BSessionData = this.memberSession;
        int i = ksb.i((this.organization.hashCode() + ksb.h(ksb.i((iH + (b2BSessionData == null ? 0 : b2BSessionData.hashCode())) * 31, 31, this.resetSessions), 31, this.memberId)) * 31, 31, this.memberAuthenticated);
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
        MemberData memberData = this.member;
        String str = this.organizationId;
        String str2 = this.methodId;
        String str3 = this.sessionToken;
        String str4 = this.sessionJwt;
        B2BSessionData b2BSessionData = this.memberSession;
        boolean z = this.resetSessions;
        String str5 = this.memberId;
        OrganizationData organizationData = this.organization;
        boolean z2 = this.memberAuthenticated;
        String str6 = this.intermediateSessionToken;
        MFARequired mFARequired = this.mfaRequired;
        PrimaryRequired primaryRequired = this.primaryRequired;
        SDKDeviceHistory sDKDeviceHistory = this.memberDevice;
        StringBuilder sb = new StringBuilder("B2BEMLAuthenticateData(member=");
        sb.append(memberData);
        sb.append(", organizationId=");
        sb.append(str);
        sb.append(", methodId=");
        qq6.o(sb, str2, ", sessionToken=", str3, ", sessionJwt=");
        sb.append(str4);
        sb.append(", memberSession=");
        sb.append(b2BSessionData);
        sb.append(", resetSessions=");
        sb.append(z);
        sb.append(", memberId=");
        sb.append(str5);
        sb.append(", organization=");
        sb.append(organizationData);
        sb.append(", memberAuthenticated=");
        sb.append(z2);
        sb.append(", intermediateSessionToken=");
        sb.append(str6);
        sb.append(", mfaRequired=");
        sb.append(mFARequired);
        sb.append(", primaryRequired=");
        sb.append(primaryRequired);
        sb.append(", memberDevice=");
        sb.append(sDKDeviceHistory);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.member.writeToParcel(parcel, i);
        parcel.writeString(this.organizationId);
        parcel.writeString(this.methodId);
        parcel.writeString(this.sessionToken);
        parcel.writeString(this.sessionJwt);
        B2BSessionData b2BSessionData = this.memberSession;
        if (b2BSessionData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            b2BSessionData.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.resetSessions ? 1 : 0);
        parcel.writeString(this.memberId);
        this.organization.writeToParcel(parcel, i);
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
    public static final class Creator implements Parcelable.Creator<B2BEMLAuthenticateData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BEMLAuthenticateData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new B2BEMLAuthenticateData(MemberData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : B2BSessionData.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readString(), OrganizationData.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readString(), parcel.readInt() == 0 ? null : MFARequired.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : PrimaryRequired.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : SDKDeviceHistory.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BEMLAuthenticateData[] newArray(int i) {
            return new B2BEMLAuthenticateData[i];
        }
    }
}
