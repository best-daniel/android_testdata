package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.ConstantsKt;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class IntermediateSessionExchangeResponseData implements IB2BAuthDataWithMFA, Parcelable {
    private final String intermediateSessionToken;
    private final MemberData member;
    private final boolean memberAuthenticated;
    private final String memberId;
    private final B2BSessionData memberSession;
    private final MFARequired mfaRequired;
    private final OrganizationData organization;
    private final PrimaryRequired primaryRequired;
    private final String requestId;
    private final String sessionJwt;
    private final String sessionToken;
    private final int statusCode;
    public static final Parcelable.Creator<IntermediateSessionExchangeResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public IntermediateSessionExchangeResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "member_session") B2BSessionData b2BSessionData, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, @zm6(name = "member_id") String str4, MemberData memberData, OrganizationData organizationData, @zm6(name = "member_authenticated") boolean z, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str5, @zm6(name = "mfa_required") MFARequired mFARequired, @zm6(name = "primary_required") PrimaryRequired primaryRequired) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        memberData.getClass();
        organizationData.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.memberSession = b2BSessionData;
        this.sessionJwt = str2;
        this.sessionToken = str3;
        this.memberId = str4;
        this.member = memberData;
        this.organization = organizationData;
        this.memberAuthenticated = z;
        this.intermediateSessionToken = str5;
        this.mfaRequired = mFARequired;
        this.primaryRequired = primaryRequired;
    }

    public static /* synthetic */ IntermediateSessionExchangeResponseData copy$default(IntermediateSessionExchangeResponseData intermediateSessionExchangeResponseData, int i, String str, B2BSessionData b2BSessionData, String str2, String str3, String str4, MemberData memberData, OrganizationData organizationData, boolean z, String str5, MFARequired mFARequired, PrimaryRequired primaryRequired, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = intermediateSessionExchangeResponseData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = intermediateSessionExchangeResponseData.requestId;
        }
        if ((i2 & 4) != 0) {
            b2BSessionData = intermediateSessionExchangeResponseData.memberSession;
        }
        if ((i2 & 8) != 0) {
            str2 = intermediateSessionExchangeResponseData.sessionJwt;
        }
        if ((i2 & 16) != 0) {
            str3 = intermediateSessionExchangeResponseData.sessionToken;
        }
        if ((i2 & 32) != 0) {
            str4 = intermediateSessionExchangeResponseData.memberId;
        }
        if ((i2 & 64) != 0) {
            memberData = intermediateSessionExchangeResponseData.member;
        }
        if ((i2 & 128) != 0) {
            organizationData = intermediateSessionExchangeResponseData.organization;
        }
        if ((i2 & 256) != 0) {
            z = intermediateSessionExchangeResponseData.memberAuthenticated;
        }
        if ((i2 & 512) != 0) {
            str5 = intermediateSessionExchangeResponseData.intermediateSessionToken;
        }
        if ((i2 & 1024) != 0) {
            mFARequired = intermediateSessionExchangeResponseData.mfaRequired;
        }
        if ((i2 & 2048) != 0) {
            primaryRequired = intermediateSessionExchangeResponseData.primaryRequired;
        }
        MFARequired mFARequired2 = mFARequired;
        PrimaryRequired primaryRequired2 = primaryRequired;
        boolean z2 = z;
        String str6 = str5;
        MemberData memberData2 = memberData;
        OrganizationData organizationData2 = organizationData;
        String str7 = str3;
        String str8 = str4;
        return intermediateSessionExchangeResponseData.copy(i, str, b2BSessionData, str2, str7, str8, memberData2, organizationData2, z2, str6, mFARequired2, primaryRequired2);
    }

    public final int component1() {
        return this.statusCode;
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

    public final IntermediateSessionExchangeResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "member_session") B2BSessionData b2BSessionData, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, @zm6(name = "member_id") String str4, MemberData memberData, OrganizationData organizationData, @zm6(name = "member_authenticated") boolean z, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str5, @zm6(name = "mfa_required") MFARequired mFARequired, @zm6(name = "primary_required") PrimaryRequired primaryRequired) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        memberData.getClass();
        organizationData.getClass();
        return new IntermediateSessionExchangeResponseData(i, str, b2BSessionData, str2, str3, str4, memberData, organizationData, z, str5, mFARequired, primaryRequired);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IntermediateSessionExchangeResponseData)) {
            return false;
        }
        IntermediateSessionExchangeResponseData intermediateSessionExchangeResponseData = (IntermediateSessionExchangeResponseData) obj;
        return this.statusCode == intermediateSessionExchangeResponseData.statusCode && rg6.d(this.requestId, intermediateSessionExchangeResponseData.requestId) && rg6.d(this.memberSession, intermediateSessionExchangeResponseData.memberSession) && rg6.d(this.sessionJwt, intermediateSessionExchangeResponseData.sessionJwt) && rg6.d(this.sessionToken, intermediateSessionExchangeResponseData.sessionToken) && rg6.d(this.memberId, intermediateSessionExchangeResponseData.memberId) && rg6.d(this.member, intermediateSessionExchangeResponseData.member) && rg6.d(this.organization, intermediateSessionExchangeResponseData.organization) && this.memberAuthenticated == intermediateSessionExchangeResponseData.memberAuthenticated && rg6.d(this.intermediateSessionToken, intermediateSessionExchangeResponseData.intermediateSessionToken) && rg6.d(this.mfaRequired, intermediateSessionExchangeResponseData.mfaRequired) && rg6.d(this.primaryRequired, intermediateSessionExchangeResponseData.primaryRequired);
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
        int i = ksb.i((this.organization.hashCode() + ((this.member.hashCode() + ksb.h(ksb.h(ksb.h((iH + (b2BSessionData == null ? 0 : b2BSessionData.hashCode())) * 31, 31, this.sessionJwt), 31, this.sessionToken), 31, this.memberId)) * 31)) * 31, 31, this.memberAuthenticated);
        String str = this.intermediateSessionToken;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        MFARequired mFARequired = this.mfaRequired;
        int iHashCode2 = (iHashCode + (mFARequired == null ? 0 : mFARequired.hashCode())) * 31;
        PrimaryRequired primaryRequired = this.primaryRequired;
        return iHashCode2 + (primaryRequired != null ? primaryRequired.hashCode() : 0);
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        B2BSessionData b2BSessionData = this.memberSession;
        String str2 = this.sessionJwt;
        String str3 = this.sessionToken;
        String str4 = this.memberId;
        MemberData memberData = this.member;
        OrganizationData organizationData = this.organization;
        boolean z = this.memberAuthenticated;
        String str5 = this.intermediateSessionToken;
        MFARequired mFARequired = this.mfaRequired;
        PrimaryRequired primaryRequired = this.primaryRequired;
        StringBuilder sbQ = hh3.q(i, "IntermediateSessionExchangeResponseData(statusCode=", ", requestId=", str, ", memberSession=");
        sbQ.append(b2BSessionData);
        sbQ.append(", sessionJwt=");
        sbQ.append(str2);
        sbQ.append(", sessionToken=");
        qq6.o(sbQ, str3, ", memberId=", str4, ", member=");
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
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<IntermediateSessionExchangeResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final IntermediateSessionExchangeResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new IntermediateSessionExchangeResponseData(parcel.readInt(), parcel.readString(), parcel.readInt() == 0 ? null : B2BSessionData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), MemberData.CREATOR.createFromParcel(parcel), OrganizationData.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readString(), parcel.readInt() == 0 ? null : MFARequired.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? PrimaryRequired.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final IntermediateSessionExchangeResponseData[] newArray(int i) {
            return new IntermediateSessionExchangeResponseData[i];
        }
    }
}
