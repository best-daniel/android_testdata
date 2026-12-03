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
public final class GroupRoleAssignment implements Parcelable {
    private final String group;
    private final String roleId;
    public static final Parcelable.Creator<GroupRoleAssignment> CREATOR = new Creator();
    public static final int $stable = 8;

    public GroupRoleAssignment(@zm6(name = "role_id") String str, String str2) {
        str.getClass();
        str2.getClass();
        this.roleId = str;
        this.group = str2;
    }

    public static /* synthetic */ GroupRoleAssignment copy$default(GroupRoleAssignment groupRoleAssignment, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = groupRoleAssignment.roleId;
        }
        if ((i & 2) != 0) {
            str2 = groupRoleAssignment.group;
        }
        return groupRoleAssignment.copy(str, str2);
    }

    public final String component1() {
        return this.roleId;
    }

    public final String component2() {
        return this.group;
    }

    public final GroupRoleAssignment copy(@zm6(name = "role_id") String str, String str2) {
        str.getClass();
        str2.getClass();
        return new GroupRoleAssignment(str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupRoleAssignment)) {
            return false;
        }
        GroupRoleAssignment groupRoleAssignment = (GroupRoleAssignment) obj;
        return rg6.d(this.roleId, groupRoleAssignment.roleId) && rg6.d(this.group, groupRoleAssignment.group);
    }

    public final String getGroup() {
        return this.group;
    }

    public final String getRoleId() {
        return this.roleId;
    }

    public int hashCode() {
        return this.group.hashCode() + (this.roleId.hashCode() * 31);
    }

    public String toString() {
        return px3.j("GroupRoleAssignment(roleId=", this.roleId, ", group=", this.group, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.roleId);
        parcel.writeString(this.group);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<GroupRoleAssignment> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GroupRoleAssignment createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new GroupRoleAssignment(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GroupRoleAssignment[] newArray(int i) {
            return new GroupRoleAssignment[i];
        }
    }
}
