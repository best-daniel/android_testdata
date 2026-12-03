package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.px3;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class SCIMGroupImplicitRoleAssignment implements Parcelable {
    private final String groupId;
    private final String roleId;
    public static final Parcelable.Creator<SCIMGroupImplicitRoleAssignment> CREATOR = new Creator();
    public static final int $stable = 8;

    public SCIMGroupImplicitRoleAssignment(@zm6(name = "role_id") String str, @zm6(name = "group_id") String str2) {
        str.getClass();
        str2.getClass();
        this.roleId = str;
        this.groupId = str2;
    }

    public static /* synthetic */ SCIMGroupImplicitRoleAssignment copy$default(SCIMGroupImplicitRoleAssignment sCIMGroupImplicitRoleAssignment, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sCIMGroupImplicitRoleAssignment.roleId;
        }
        if ((i & 2) != 0) {
            str2 = sCIMGroupImplicitRoleAssignment.groupId;
        }
        return sCIMGroupImplicitRoleAssignment.copy(str, str2);
    }

    public final String component1() {
        return this.roleId;
    }

    public final String component2() {
        return this.groupId;
    }

    public final SCIMGroupImplicitRoleAssignment copy(@zm6(name = "role_id") String str, @zm6(name = "group_id") String str2) {
        str.getClass();
        str2.getClass();
        return new SCIMGroupImplicitRoleAssignment(str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SCIMGroupImplicitRoleAssignment)) {
            return false;
        }
        SCIMGroupImplicitRoleAssignment sCIMGroupImplicitRoleAssignment = (SCIMGroupImplicitRoleAssignment) obj;
        return rg6.d(this.roleId, sCIMGroupImplicitRoleAssignment.roleId) && rg6.d(this.groupId, sCIMGroupImplicitRoleAssignment.groupId);
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getRoleId() {
        return this.roleId;
    }

    public int hashCode() {
        return this.groupId.hashCode() + (this.roleId.hashCode() * 31);
    }

    public String toString() {
        return px3.j("SCIMGroupImplicitRoleAssignment(roleId=", this.roleId, ", groupId=", this.groupId, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.roleId);
        parcel.writeString(this.groupId);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<SCIMGroupImplicitRoleAssignment> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SCIMGroupImplicitRoleAssignment createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new SCIMGroupImplicitRoleAssignment(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SCIMGroupImplicitRoleAssignment[] newArray(int i) {
            return new SCIMGroupImplicitRoleAssignment[i];
        }
    }
}
