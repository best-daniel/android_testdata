package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.in6;
import defpackage.ksb;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class SCIMGroup implements Parcelable {
    private final String connectionId;
    private final String groupId;
    private final String groupName;
    private final String organizationId;
    public static final Parcelable.Creator<SCIMGroup> CREATOR = new Creator();
    public static final int $stable = 8;

    public SCIMGroup(@zm6(name = "organization_id") String str, @zm6(name = "connection_id") String str2, @zm6(name = "group_id") String str3, @zm6(name = "group_name") String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.organizationId = str;
        this.connectionId = str2;
        this.groupId = str3;
        this.groupName = str4;
    }

    public static /* synthetic */ SCIMGroup copy$default(SCIMGroup sCIMGroup, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sCIMGroup.organizationId;
        }
        if ((i & 2) != 0) {
            str2 = sCIMGroup.connectionId;
        }
        if ((i & 4) != 0) {
            str3 = sCIMGroup.groupId;
        }
        if ((i & 8) != 0) {
            str4 = sCIMGroup.groupName;
        }
        return sCIMGroup.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.organizationId;
    }

    public final String component2() {
        return this.connectionId;
    }

    public final String component3() {
        return this.groupId;
    }

    public final String component4() {
        return this.groupName;
    }

    public final SCIMGroup copy(@zm6(name = "organization_id") String str, @zm6(name = "connection_id") String str2, @zm6(name = "group_id") String str3, @zm6(name = "group_name") String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new SCIMGroup(str, str2, str3, str4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SCIMGroup)) {
            return false;
        }
        SCIMGroup sCIMGroup = (SCIMGroup) obj;
        return rg6.d(this.organizationId, sCIMGroup.organizationId) && rg6.d(this.connectionId, sCIMGroup.connectionId) && rg6.d(this.groupId, sCIMGroup.groupId) && rg6.d(this.groupName, sCIMGroup.groupName);
    }

    public final String getConnectionId() {
        return this.connectionId;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final String getOrganizationId() {
        return this.organizationId;
    }

    public int hashCode() {
        return this.groupName.hashCode() + ksb.h(ksb.h(this.organizationId.hashCode() * 31, 31, this.connectionId), 31, this.groupId);
    }

    public String toString() {
        String str = this.organizationId;
        String str2 = this.connectionId;
        return qq6.j(ch0.o("SCIMGroup(organizationId=", str, ", connectionId=", str2, ", groupId="), this.groupId, ", groupName=", this.groupName, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.organizationId);
        parcel.writeString(this.connectionId);
        parcel.writeString(this.groupId);
        parcel.writeString(this.groupName);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<SCIMGroup> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SCIMGroup createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new SCIMGroup(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SCIMGroup[] newArray(int i) {
            return new SCIMGroup[i];
        }
    }
}
