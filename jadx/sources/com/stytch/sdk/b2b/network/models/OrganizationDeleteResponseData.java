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
public final class OrganizationDeleteResponseData implements Parcelable {
    private final String organizationId;
    private final String requestId;
    private final int statusCode;
    public static final Parcelable.Creator<OrganizationDeleteResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public OrganizationDeleteResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "organization_id") String str2) {
        str.getClass();
        str2.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.organizationId = str2;
    }

    public static /* synthetic */ OrganizationDeleteResponseData copy$default(OrganizationDeleteResponseData organizationDeleteResponseData, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = organizationDeleteResponseData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = organizationDeleteResponseData.requestId;
        }
        if ((i2 & 4) != 0) {
            str2 = organizationDeleteResponseData.organizationId;
        }
        return organizationDeleteResponseData.copy(i, str, str2);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final String component2() {
        return this.requestId;
    }

    public final String component3() {
        return this.organizationId;
    }

    public final OrganizationDeleteResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "organization_id") String str2) {
        str.getClass();
        str2.getClass();
        return new OrganizationDeleteResponseData(i, str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrganizationDeleteResponseData)) {
            return false;
        }
        OrganizationDeleteResponseData organizationDeleteResponseData = (OrganizationDeleteResponseData) obj;
        return this.statusCode == organizationDeleteResponseData.statusCode && rg6.d(this.requestId, organizationDeleteResponseData.requestId) && rg6.d(this.organizationId, organizationDeleteResponseData.organizationId);
    }

    public final String getOrganizationId() {
        return this.organizationId;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        return this.organizationId.hashCode() + ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId);
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        return ch0.l(hh3.q(i, "OrganizationDeleteResponseData(statusCode=", ", requestId=", str, ", organizationId="), this.organizationId, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
        parcel.writeString(this.organizationId);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<OrganizationDeleteResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrganizationDeleteResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OrganizationDeleteResponseData(parcel.readInt(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrganizationDeleteResponseData[] newArray(int i) {
            return new OrganizationDeleteResponseData[i];
        }
    }
}
