package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class MemberResponseCommonData implements Parcelable {
    private final MemberData member;
    private final String memberId;
    private final OrganizationData organization;
    private final String requestId;
    private final int statusCode;
    public static final Parcelable.Creator<MemberResponseCommonData> CREATOR = new Creator();
    public static final int $stable = 8;

    public MemberResponseCommonData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "member_id") String str2, MemberData memberData, OrganizationData organizationData) {
        str.getClass();
        str2.getClass();
        memberData.getClass();
        organizationData.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.memberId = str2;
        this.member = memberData;
        this.organization = organizationData;
    }

    public static /* synthetic */ MemberResponseCommonData copy$default(MemberResponseCommonData memberResponseCommonData, int i, String str, String str2, MemberData memberData, OrganizationData organizationData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = memberResponseCommonData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = memberResponseCommonData.requestId;
        }
        if ((i2 & 4) != 0) {
            str2 = memberResponseCommonData.memberId;
        }
        if ((i2 & 8) != 0) {
            memberData = memberResponseCommonData.member;
        }
        if ((i2 & 16) != 0) {
            organizationData = memberResponseCommonData.organization;
        }
        OrganizationData organizationData2 = organizationData;
        String str3 = str2;
        return memberResponseCommonData.copy(i, str, str3, memberData, organizationData2);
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

    public final MemberData component4() {
        return this.member;
    }

    public final OrganizationData component5() {
        return this.organization;
    }

    public final MemberResponseCommonData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "member_id") String str2, MemberData memberData, OrganizationData organizationData) {
        str.getClass();
        str2.getClass();
        memberData.getClass();
        organizationData.getClass();
        return new MemberResponseCommonData(i, str, str2, memberData, organizationData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberResponseCommonData)) {
            return false;
        }
        MemberResponseCommonData memberResponseCommonData = (MemberResponseCommonData) obj;
        return this.statusCode == memberResponseCommonData.statusCode && rg6.d(this.requestId, memberResponseCommonData.requestId) && rg6.d(this.memberId, memberResponseCommonData.memberId) && rg6.d(this.member, memberResponseCommonData.member) && rg6.d(this.organization, memberResponseCommonData.organization);
    }

    public final MemberData getMember() {
        return this.member;
    }

    public final String getMemberId() {
        return this.memberId;
    }

    public final OrganizationData getOrganization() {
        return this.organization;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        return this.organization.hashCode() + ((this.member.hashCode() + ksb.h(ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId), 31, this.memberId)) * 31);
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        String str2 = this.memberId;
        MemberData memberData = this.member;
        OrganizationData organizationData = this.organization;
        StringBuilder sbQ = hh3.q(i, "MemberResponseCommonData(statusCode=", ", requestId=", str, ", memberId=");
        sbQ.append(str2);
        sbQ.append(", member=");
        sbQ.append(memberData);
        sbQ.append(", organization=");
        sbQ.append(organizationData);
        sbQ.append(")");
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
        parcel.writeString(this.memberId);
        this.member.writeToParcel(parcel, i);
        this.organization.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<MemberResponseCommonData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MemberResponseCommonData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new MemberResponseCommonData(parcel.readInt(), parcel.readString(), parcel.readString(), MemberData.CREATOR.createFromParcel(parcel), OrganizationData.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MemberResponseCommonData[] newArray(int i) {
            return new MemberResponseCommonData[i];
        }
    }
}
