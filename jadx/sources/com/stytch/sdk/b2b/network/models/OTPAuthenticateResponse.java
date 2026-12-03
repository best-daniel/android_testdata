package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.ConstantsKt;
import defpackage.in6;
import defpackage.ksb;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class OTPAuthenticateResponse implements IB2BAuthData, Parcelable {
    private final MemberData member;
    private final String memberId;
    private final B2BSessionData memberSession;
    private final String methodId;
    private final OrganizationData organization;
    private final String organizationId;
    private final boolean resetSession;
    private final String sessionJwt;
    private final String sessionToken;
    public static final Parcelable.Creator<OTPAuthenticateResponse> CREATOR = new Creator();
    public static final int $stable = 8;

    public OTPAuthenticateResponse(@zm6(name = "member_id") String str, MemberData memberData, @zm6(name = "organization_id") String str2, @zm6(name = "method_id") String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str4, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str5, @zm6(name = "session") B2BSessionData b2BSessionData, @zm6(name = "reset_session") boolean z, OrganizationData organizationData) {
        str.getClass();
        memberData.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        b2BSessionData.getClass();
        organizationData.getClass();
        this.memberId = str;
        this.member = memberData;
        this.organizationId = str2;
        this.methodId = str3;
        this.sessionJwt = str4;
        this.sessionToken = str5;
        this.memberSession = b2BSessionData;
        this.resetSession = z;
        this.organization = organizationData;
    }

    public static /* synthetic */ OTPAuthenticateResponse copy$default(OTPAuthenticateResponse oTPAuthenticateResponse, String str, MemberData memberData, String str2, String str3, String str4, String str5, B2BSessionData b2BSessionData, boolean z, OrganizationData organizationData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oTPAuthenticateResponse.memberId;
        }
        if ((i & 2) != 0) {
            memberData = oTPAuthenticateResponse.member;
        }
        if ((i & 4) != 0) {
            str2 = oTPAuthenticateResponse.organizationId;
        }
        if ((i & 8) != 0) {
            str3 = oTPAuthenticateResponse.methodId;
        }
        if ((i & 16) != 0) {
            str4 = oTPAuthenticateResponse.sessionJwt;
        }
        if ((i & 32) != 0) {
            str5 = oTPAuthenticateResponse.sessionToken;
        }
        if ((i & 64) != 0) {
            b2BSessionData = oTPAuthenticateResponse.memberSession;
        }
        if ((i & 128) != 0) {
            z = oTPAuthenticateResponse.resetSession;
        }
        if ((i & 256) != 0) {
            organizationData = oTPAuthenticateResponse.organization;
        }
        boolean z2 = z;
        OrganizationData organizationData2 = organizationData;
        String str6 = str5;
        B2BSessionData b2BSessionData2 = b2BSessionData;
        String str7 = str4;
        String str8 = str2;
        return oTPAuthenticateResponse.copy(str, memberData, str8, str3, str7, str6, b2BSessionData2, z2, organizationData2);
    }

    public final String component1() {
        return this.memberId;
    }

    public final MemberData component2() {
        return this.member;
    }

    public final String component3() {
        return this.organizationId;
    }

    public final String component4() {
        return this.methodId;
    }

    public final String component5() {
        return this.sessionJwt;
    }

    public final String component6() {
        return this.sessionToken;
    }

    public final B2BSessionData component7() {
        return this.memberSession;
    }

    public final boolean component8() {
        return this.resetSession;
    }

    public final OrganizationData component9() {
        return this.organization;
    }

    public final OTPAuthenticateResponse copy(@zm6(name = "member_id") String str, MemberData memberData, @zm6(name = "organization_id") String str2, @zm6(name = "method_id") String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str4, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str5, @zm6(name = "session") B2BSessionData b2BSessionData, @zm6(name = "reset_session") boolean z, OrganizationData organizationData) {
        str.getClass();
        memberData.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        b2BSessionData.getClass();
        organizationData.getClass();
        return new OTPAuthenticateResponse(str, memberData, str2, str3, str4, str5, b2BSessionData, z, organizationData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OTPAuthenticateResponse)) {
            return false;
        }
        OTPAuthenticateResponse oTPAuthenticateResponse = (OTPAuthenticateResponse) obj;
        return rg6.d(this.memberId, oTPAuthenticateResponse.memberId) && rg6.d(this.member, oTPAuthenticateResponse.member) && rg6.d(this.organizationId, oTPAuthenticateResponse.organizationId) && rg6.d(this.methodId, oTPAuthenticateResponse.methodId) && rg6.d(this.sessionJwt, oTPAuthenticateResponse.sessionJwt) && rg6.d(this.sessionToken, oTPAuthenticateResponse.sessionToken) && rg6.d(this.memberSession, oTPAuthenticateResponse.memberSession) && this.resetSession == oTPAuthenticateResponse.resetSession && rg6.d(this.organization, oTPAuthenticateResponse.organization);
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthData
    public MemberData getMember() {
        return this.member;
    }

    public final String getMemberId() {
        return this.memberId;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthData
    public B2BSessionData getMemberSession() {
        return this.memberSession;
    }

    public final String getMethodId() {
        return this.methodId;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthData
    public OrganizationData getOrganization() {
        return this.organization;
    }

    public final String getOrganizationId() {
        return this.organizationId;
    }

    public final boolean getResetSession() {
        return this.resetSession;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthData, com.stytch.sdk.common.network.models.CommonAuthenticationData
    public String getSessionJwt() {
        return this.sessionJwt;
    }

    @Override // com.stytch.sdk.b2b.network.models.IB2BAuthData, com.stytch.sdk.common.network.models.CommonAuthenticationData
    public String getSessionToken() {
        return this.sessionToken;
    }

    public int hashCode() {
        return this.organization.hashCode() + ksb.i((this.memberSession.hashCode() + ksb.h(ksb.h(ksb.h(ksb.h((this.member.hashCode() + (this.memberId.hashCode() * 31)) * 31, 31, this.organizationId), 31, this.methodId), 31, this.sessionJwt), 31, this.sessionToken)) * 31, 31, this.resetSession);
    }

    public String toString() {
        String str = this.memberId;
        MemberData memberData = this.member;
        String str2 = this.organizationId;
        String str3 = this.methodId;
        String str4 = this.sessionJwt;
        String str5 = this.sessionToken;
        B2BSessionData b2BSessionData = this.memberSession;
        boolean z = this.resetSession;
        OrganizationData organizationData = this.organization;
        StringBuilder sb = new StringBuilder("OTPAuthenticateResponse(memberId=");
        sb.append(str);
        sb.append(", member=");
        sb.append(memberData);
        sb.append(", organizationId=");
        qq6.o(sb, str2, ", methodId=", str3, ", sessionJwt=");
        qq6.o(sb, str4, ", sessionToken=", str5, ", memberSession=");
        sb.append(b2BSessionData);
        sb.append(", resetSession=");
        sb.append(z);
        sb.append(", organization=");
        sb.append(organizationData);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.memberId);
        this.member.writeToParcel(parcel, i);
        parcel.writeString(this.organizationId);
        parcel.writeString(this.methodId);
        parcel.writeString(this.sessionJwt);
        parcel.writeString(this.sessionToken);
        this.memberSession.writeToParcel(parcel, i);
        parcel.writeInt(this.resetSession ? 1 : 0);
        this.organization.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<OTPAuthenticateResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OTPAuthenticateResponse createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OTPAuthenticateResponse(parcel.readString(), MemberData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), B2BSessionData.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, OrganizationData.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OTPAuthenticateResponse[] newArray(int i) {
            return new OTPAuthenticateResponse[i];
        }
    }
}
