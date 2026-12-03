package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class OrganizationMemberDeleteResponseData implements Parcelable {
    private final String memberId;
    private final String requestId;
    private final int statusCode;
    public static final Parcelable.Creator<OrganizationMemberDeleteResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public OrganizationMemberDeleteResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "member_id") String str2) {
        str.getClass();
        str2.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.memberId = str2;
    }

    public static /* synthetic */ OrganizationMemberDeleteResponseData copy$default(OrganizationMemberDeleteResponseData organizationMemberDeleteResponseData, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = organizationMemberDeleteResponseData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = organizationMemberDeleteResponseData.requestId;
        }
        if ((i2 & 4) != 0) {
            str2 = organizationMemberDeleteResponseData.memberId;
        }
        return organizationMemberDeleteResponseData.copy(i, str, str2);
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

    public final OrganizationMemberDeleteResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "member_id") String str2) {
        str.getClass();
        str2.getClass();
        return new OrganizationMemberDeleteResponseData(i, str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrganizationMemberDeleteResponseData)) {
            return false;
        }
        OrganizationMemberDeleteResponseData organizationMemberDeleteResponseData = (OrganizationMemberDeleteResponseData) obj;
        return this.statusCode == organizationMemberDeleteResponseData.statusCode && rg6.d(this.requestId, organizationMemberDeleteResponseData.requestId) && rg6.d(this.memberId, organizationMemberDeleteResponseData.memberId);
    }

    public final String getMemberId() {
        return this.memberId;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        return this.memberId.hashCode() + ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId);
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        return ch0.l(hh3.q(i, "OrganizationMemberDeleteResponseData(statusCode=", ", requestId=", str, ", memberId="), this.memberId, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
        parcel.writeString(this.memberId);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<OrganizationMemberDeleteResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrganizationMemberDeleteResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OrganizationMemberDeleteResponseData(parcel.readInt(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrganizationMemberDeleteResponseData[] newArray(int i) {
            return new OrganizationMemberDeleteResponseData[i];
        }
    }
}
