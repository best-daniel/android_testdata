package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.network.models.SDKDeviceHistory;
import defpackage.ch0;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class SSOAuthenticateResponseData implements IB2BAuthDataWithMFA, Parcelable {
    private final String intermediateSessionToken;
    private final MemberData member;
    private final boolean memberAuthenticated;
    private final SDKDeviceHistory memberDevice;
    private final String memberId;
    private final B2BSessionData memberSession;
    private final MFARequired mfaRequired;
    private final OrganizationData organization;
    private final String organizationId;
    private final PrimaryRequired primaryRequired;
    private final boolean resetSession;
    private final String sessionJwt;
    private final String sessionToken;
    public static final Parcelable.Creator<SSOAuthenticateResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public SSOAuthenticateResponseData(@zm6(name = "organization_id") String str, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, @zm6(name = "member_session") B2BSessionData b2BSessionData, @zm6(name = "reset_session") boolean z, @zm6(name = "member_id") String str4, MemberData memberData, OrganizationData organizationData, @zm6(name = "member_authenticated") boolean z2, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str5, @zm6(name = "mfa_required") MFARequired mFARequired, @zm6(name = "primary_required") PrimaryRequired primaryRequired, @zm6(name = "member_device") SDKDeviceHistory sDKDeviceHistory) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        memberData.getClass();
        organizationData.getClass();
        this.organizationId = str;
        this.sessionJwt = str2;
        this.sessionToken = str3;
        this.memberSession = b2BSessionData;
        this.resetSession = z;
        this.memberId = str4;
        this.member = memberData;
        this.organization = organizationData;
        this.memberAuthenticated = z2;
        this.intermediateSessionToken = str5;
        this.mfaRequired = mFARequired;
        this.primaryRequired = primaryRequired;
        this.memberDevice = sDKDeviceHistory;
    }

    public static /* synthetic */ SSOAuthenticateResponseData copy$default(SSOAuthenticateResponseData sSOAuthenticateResponseData, String str, String str2, String str3, B2BSessionData b2BSessionData, boolean z, String str4, MemberData memberData, OrganizationData organizationData, boolean z2, String str5, MFARequired mFARequired, PrimaryRequired primaryRequired, SDKDeviceHistory sDKDeviceHistory, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sSOAuthenticateResponseData.organizationId;
        }
        return sSOAuthenticateResponseData.copy(str, (i & 2) != 0 ? sSOAuthenticateResponseData.sessionJwt : str2, (i & 4) != 0 ? sSOAuthenticateResponseData.sessionToken : str3, (i & 8) != 0 ? sSOAuthenticateResponseData.memberSession : b2BSessionData, (i & 16) != 0 ? sSOAuthenticateResponseData.resetSession : z, (i & 32) != 0 ? sSOAuthenticateResponseData.memberId : str4, (i & 64) != 0 ? sSOAuthenticateResponseData.member : memberData, (i & 128) != 0 ? sSOAuthenticateResponseData.organization : organizationData, (i & 256) != 0 ? sSOAuthenticateResponseData.memberAuthenticated : z2, (i & 512) != 0 ? sSOAuthenticateResponseData.intermediateSessionToken : str5, (i & 1024) != 0 ? sSOAuthenticateResponseData.mfaRequired : mFARequired, (i & 2048) != 0 ? sSOAuthenticateResponseData.primaryRequired : primaryRequired, (i & 4096) != 0 ? sSOAuthenticateResponseData.memberDevice : sDKDeviceHistory);
    }

    public final String component1() {
        return this.organizationId;
    }

    public final String component10() {
        return this.intermediateSessionToken;
    }

    public final MFARequired component11() {
        return this.mfaRequired;
    }

    public final PrimaryRequired component12() {
        return this.primaryRequired;
    }

    public final SDKDeviceHistory component13() {
        return this.memberDevice;
    }

    public final String component2() {
        return this.sessionJwt;
    }

    public final String component3() {
        return this.sessionToken;
    }

    public final B2BSessionData component4() {
        return this.memberSession;
    }

    public final boolean component5() {
        return this.resetSession;
    }

    public final String component6() {
        return this.memberId;
    }

    public final MemberData component7() {
        return this.member;
    }

    public final OrganizationData component8() {
        return this.organization;
    }

    public final boolean component9() {
        return this.memberAuthenticated;
    }

    public final SSOAuthenticateResponseData copy(@zm6(name = "organization_id") String str, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, @zm6(name = "member_session") B2BSessionData b2BSessionData, @zm6(name = "reset_session") boolean z, @zm6(name = "member_id") String str4, MemberData memberData, OrganizationData organizationData, @zm6(name = "member_authenticated") boolean z2, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str5, @zm6(name = "mfa_required") MFARequired mFARequired, @zm6(name = "primary_required") PrimaryRequired primaryRequired, @zm6(name = "member_device") SDKDeviceHistory sDKDeviceHistory) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        memberData.getClass();
        organizationData.getClass();
        return new SSOAuthenticateResponseData(str, str2, str3, b2BSessionData, z, str4, memberData, organizationData, z2, str5, mFARequired, primaryRequired, sDKDeviceHistory);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SSOAuthenticateResponseData)) {
            return false;
        }
        SSOAuthenticateResponseData sSOAuthenticateResponseData = (SSOAuthenticateResponseData) obj;
        return rg6.d(this.organizationId, sSOAuthenticateResponseData.organizationId) && rg6.d(this.sessionJwt, sSOAuthenticateResponseData.sessionJwt) && rg6.d(this.sessionToken, sSOAuthenticateResponseData.sessionToken) && rg6.d(this.memberSession, sSOAuthenticateResponseData.memberSession) && this.resetSession == sSOAuthenticateResponseData.resetSession && rg6.d(this.memberId, sSOAuthenticateResponseData.memberId) && rg6.d(this.member, sSOAuthenticateResponseData.member) && rg6.d(this.organization, sSOAuthenticateResponseData.organization) && this.memberAuthenticated == sSOAuthenticateResponseData.memberAuthenticated && rg6.d(this.intermediateSessionToken, sSOAuthenticateResponseData.intermediateSessionToken) && rg6.d(this.mfaRequired, sSOAuthenticateResponseData.mfaRequired) && rg6.d(this.primaryRequired, sSOAuthenticateResponseData.primaryRequired) && rg6.d(this.memberDevice, sSOAuthenticateResponseData.memberDevice);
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

    public final boolean getResetSession() {
        return this.resetSession;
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
        int iH = ksb.h(ksb.h(this.organizationId.hashCode() * 31, 31, this.sessionJwt), 31, this.sessionToken);
        B2BSessionData b2BSessionData = this.memberSession;
        int i = ksb.i((this.organization.hashCode() + ((this.member.hashCode() + ksb.h(ksb.i((iH + (b2BSessionData == null ? 0 : b2BSessionData.hashCode())) * 31, 31, this.resetSession), 31, this.memberId)) * 31)) * 31, 31, this.memberAuthenticated);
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
        String str = this.organizationId;
        String str2 = this.sessionJwt;
        String str3 = this.sessionToken;
        B2BSessionData b2BSessionData = this.memberSession;
        boolean z = this.resetSession;
        String str4 = this.memberId;
        MemberData memberData = this.member;
        OrganizationData organizationData = this.organization;
        boolean z2 = this.memberAuthenticated;
        String str5 = this.intermediateSessionToken;
        MFARequired mFARequired = this.mfaRequired;
        PrimaryRequired primaryRequired = this.primaryRequired;
        SDKDeviceHistory sDKDeviceHistory = this.memberDevice;
        StringBuilder sbO = ch0.o("SSOAuthenticateResponseData(organizationId=", str, ", sessionJwt=", str2, ", sessionToken=");
        sbO.append(str3);
        sbO.append(", memberSession=");
        sbO.append(b2BSessionData);
        sbO.append(", resetSession=");
        sbO.append(z);
        sbO.append(", memberId=");
        sbO.append(str4);
        sbO.append(", member=");
        sbO.append(memberData);
        sbO.append(", organization=");
        sbO.append(organizationData);
        sbO.append(", memberAuthenticated=");
        sbO.append(z2);
        sbO.append(", intermediateSessionToken=");
        sbO.append(str5);
        sbO.append(", mfaRequired=");
        sbO.append(mFARequired);
        sbO.append(", primaryRequired=");
        sbO.append(primaryRequired);
        sbO.append(", memberDevice=");
        sbO.append(sDKDeviceHistory);
        sbO.append(")");
        return sbO.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.organizationId);
        parcel.writeString(this.sessionJwt);
        parcel.writeString(this.sessionToken);
        B2BSessionData b2BSessionData = this.memberSession;
        if (b2BSessionData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            b2BSessionData.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.resetSession ? 1 : 0);
        parcel.writeString(this.memberId);
        this.member.writeToParcel(parcel, i);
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
    public static final class Creator implements Parcelable.Creator<SSOAuthenticateResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SSOAuthenticateResponseData createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            B2BSessionData b2BSessionDataCreateFromParcel = parcel.readInt() == 0 ? null : B2BSessionData.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                z2 = false;
                z = true;
            } else {
                z = false;
                z2 = false;
            }
            return new SSOAuthenticateResponseData(string, string2, string3, b2BSessionDataCreateFromParcel, z, parcel.readString(), MemberData.CREATOR.createFromParcel(parcel), OrganizationData.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? z2 : true, parcel.readString(), parcel.readInt() == 0 ? null : MFARequired.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : PrimaryRequired.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? SDKDeviceHistory.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SSOAuthenticateResponseData[] newArray(int i) {
            return new SSOAuthenticateResponseData[i];
        }
    }
}
