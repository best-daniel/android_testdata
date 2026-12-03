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
public final class OAuthAuthenticateResponseData implements IB2BAuthDataWithMFA, Parcelable {
    private final String intermediateSessionToken;
    private final MemberData member;
    private final boolean memberAuthenticated;
    private final SDKDeviceHistory memberDevice;
    private final String memberId;
    private final B2BSessionData memberSession;
    private final MFARequired mfaRequired;
    private final OrganizationData organization;
    private final PrimaryRequired primaryRequired;
    private final OAuthProviderValues providerValues;
    private final String requestId;
    private final String sessionJwt;
    private final String sessionToken;
    private final int statusCode;
    public static final Parcelable.Creator<OAuthAuthenticateResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public OAuthAuthenticateResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str3, @zm6(name = "member_session") B2BSessionData b2BSessionData, @zm6(name = "provider_values") OAuthProviderValues oAuthProviderValues, @zm6(name = "member_id") String str4, MemberData memberData, OrganizationData organizationData, @zm6(name = "member_authenticated") boolean z, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str5, @zm6(name = "mfa_required") MFARequired mFARequired, @zm6(name = "primary_required") PrimaryRequired primaryRequired, @zm6(name = "member_device") SDKDeviceHistory sDKDeviceHistory) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        oAuthProviderValues.getClass();
        str4.getClass();
        memberData.getClass();
        organizationData.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.sessionToken = str2;
        this.sessionJwt = str3;
        this.memberSession = b2BSessionData;
        this.providerValues = oAuthProviderValues;
        this.memberId = str4;
        this.member = memberData;
        this.organization = organizationData;
        this.memberAuthenticated = z;
        this.intermediateSessionToken = str5;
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

    public final String component3() {
        return this.sessionToken;
    }

    public final String component4() {
        return this.sessionJwt;
    }

    public final B2BSessionData component5() {
        return this.memberSession;
    }

    public final OAuthProviderValues component6() {
        return this.providerValues;
    }

    public final String component7() {
        return this.memberId;
    }

    public final MemberData component8() {
        return this.member;
    }

    public final OrganizationData component9() {
        return this.organization;
    }

    public final OAuthAuthenticateResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str3, @zm6(name = "member_session") B2BSessionData b2BSessionData, @zm6(name = "provider_values") OAuthProviderValues oAuthProviderValues, @zm6(name = "member_id") String str4, MemberData memberData, OrganizationData organizationData, @zm6(name = "member_authenticated") boolean z, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str5, @zm6(name = "mfa_required") MFARequired mFARequired, @zm6(name = "primary_required") PrimaryRequired primaryRequired, @zm6(name = "member_device") SDKDeviceHistory sDKDeviceHistory) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        oAuthProviderValues.getClass();
        str4.getClass();
        memberData.getClass();
        organizationData.getClass();
        return new OAuthAuthenticateResponseData(i, str, str2, str3, b2BSessionData, oAuthProviderValues, str4, memberData, organizationData, z, str5, mFARequired, primaryRequired, sDKDeviceHistory);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OAuthAuthenticateResponseData)) {
            return false;
        }
        OAuthAuthenticateResponseData oAuthAuthenticateResponseData = (OAuthAuthenticateResponseData) obj;
        return this.statusCode == oAuthAuthenticateResponseData.statusCode && rg6.d(this.requestId, oAuthAuthenticateResponseData.requestId) && rg6.d(this.sessionToken, oAuthAuthenticateResponseData.sessionToken) && rg6.d(this.sessionJwt, oAuthAuthenticateResponseData.sessionJwt) && rg6.d(this.memberSession, oAuthAuthenticateResponseData.memberSession) && rg6.d(this.providerValues, oAuthAuthenticateResponseData.providerValues) && rg6.d(this.memberId, oAuthAuthenticateResponseData.memberId) && rg6.d(this.member, oAuthAuthenticateResponseData.member) && rg6.d(this.organization, oAuthAuthenticateResponseData.organization) && this.memberAuthenticated == oAuthAuthenticateResponseData.memberAuthenticated && rg6.d(this.intermediateSessionToken, oAuthAuthenticateResponseData.intermediateSessionToken) && rg6.d(this.mfaRequired, oAuthAuthenticateResponseData.mfaRequired) && rg6.d(this.primaryRequired, oAuthAuthenticateResponseData.primaryRequired) && rg6.d(this.memberDevice, oAuthAuthenticateResponseData.memberDevice);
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

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA
    public PrimaryRequired getPrimaryRequired() {
        return this.primaryRequired;
    }

    public final OAuthProviderValues getProviderValues() {
        return this.providerValues;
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
        int iH = ksb.h(ksb.h(ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId), 31, this.sessionToken), 31, this.sessionJwt);
        B2BSessionData b2BSessionData = this.memberSession;
        int i = ksb.i((this.organization.hashCode() + ((this.member.hashCode() + ksb.h((this.providerValues.hashCode() + ((iH + (b2BSessionData == null ? 0 : b2BSessionData.hashCode())) * 31)) * 31, 31, this.memberId)) * 31)) * 31, 31, this.memberAuthenticated);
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
        String str2 = this.sessionToken;
        String str3 = this.sessionJwt;
        B2BSessionData b2BSessionData = this.memberSession;
        OAuthProviderValues oAuthProviderValues = this.providerValues;
        String str4 = this.memberId;
        MemberData memberData = this.member;
        OrganizationData organizationData = this.organization;
        boolean z = this.memberAuthenticated;
        String str5 = this.intermediateSessionToken;
        MFARequired mFARequired = this.mfaRequired;
        PrimaryRequired primaryRequired = this.primaryRequired;
        SDKDeviceHistory sDKDeviceHistory = this.memberDevice;
        StringBuilder sbQ = hh3.q(i, "OAuthAuthenticateResponseData(statusCode=", ", requestId=", str, ", sessionToken=");
        qq6.o(sbQ, str2, ", sessionJwt=", str3, ", memberSession=");
        sbQ.append(b2BSessionData);
        sbQ.append(", providerValues=");
        sbQ.append(oAuthProviderValues);
        sbQ.append(", memberId=");
        sbQ.append(str4);
        sbQ.append(", member=");
        sbQ.append(memberData);
        sbQ.append(", organization=");
        sbQ.append(organizationData);
        sbQ.append(", memberAuthenticated=");
        sbQ.append(z);
        sbQ.append(", intermediateSessionToken=");
        sbQ.append(str5);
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
        parcel.writeString(this.sessionToken);
        parcel.writeString(this.sessionJwt);
        B2BSessionData b2BSessionData = this.memberSession;
        if (b2BSessionData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            b2BSessionData.writeToParcel(parcel, i);
        }
        this.providerValues.writeToParcel(parcel, i);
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
    public static final class Creator implements Parcelable.Creator<OAuthAuthenticateResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OAuthAuthenticateResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OAuthAuthenticateResponseData(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : B2BSessionData.CREATOR.createFromParcel(parcel), OAuthProviderValues.CREATOR.createFromParcel(parcel), parcel.readString(), MemberData.CREATOR.createFromParcel(parcel), OrganizationData.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readString(), parcel.readInt() == 0 ? null : MFARequired.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : PrimaryRequired.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : SDKDeviceHistory.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OAuthAuthenticateResponseData[] newArray(int i) {
            return new OAuthAuthenticateResponseData[i];
        }
    }
}
