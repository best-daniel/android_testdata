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
public final class OrganizationUpdateResponseData implements Parcelable {
    private final OrganizationData organization;
    private final String requestId;
    private final int statusCode;
    public static final Parcelable.Creator<OrganizationUpdateResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public OrganizationUpdateResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, OrganizationData organizationData) {
        str.getClass();
        organizationData.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.organization = organizationData;
    }

    public static /* synthetic */ OrganizationUpdateResponseData copy$default(OrganizationUpdateResponseData organizationUpdateResponseData, int i, String str, OrganizationData organizationData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = organizationUpdateResponseData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = organizationUpdateResponseData.requestId;
        }
        if ((i2 & 4) != 0) {
            organizationData = organizationUpdateResponseData.organization;
        }
        return organizationUpdateResponseData.copy(i, str, organizationData);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final String component2() {
        return this.requestId;
    }

    public final OrganizationData component3() {
        return this.organization;
    }

    public final OrganizationUpdateResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, OrganizationData organizationData) {
        str.getClass();
        organizationData.getClass();
        return new OrganizationUpdateResponseData(i, str, organizationData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrganizationUpdateResponseData)) {
            return false;
        }
        OrganizationUpdateResponseData organizationUpdateResponseData = (OrganizationUpdateResponseData) obj;
        return this.statusCode == organizationUpdateResponseData.statusCode && rg6.d(this.requestId, organizationUpdateResponseData.requestId) && rg6.d(this.organization, organizationUpdateResponseData.organization);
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
        return this.organization.hashCode() + ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId);
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        OrganizationData organizationData = this.organization;
        StringBuilder sbQ = hh3.q(i, "OrganizationUpdateResponseData(statusCode=", ", requestId=", str, ", organization=");
        sbQ.append(organizationData);
        sbQ.append(")");
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
        this.organization.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<OrganizationUpdateResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrganizationUpdateResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OrganizationUpdateResponseData(parcel.readInt(), parcel.readString(), OrganizationData.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrganizationUpdateResponseData[] newArray(int i) {
            return new OrganizationUpdateResponseData[i];
        }
    }
}
