package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.oe9;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class ConnectionRoleAssignment implements Parcelable {
    private final String roleId;
    public static final Parcelable.Creator<ConnectionRoleAssignment> CREATOR = new Creator();
    public static final int $stable = 8;

    public ConnectionRoleAssignment(@zm6(name = "role_id") String str) {
        str.getClass();
        this.roleId = str;
    }

    public static /* synthetic */ ConnectionRoleAssignment copy$default(ConnectionRoleAssignment connectionRoleAssignment, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = connectionRoleAssignment.roleId;
        }
        return connectionRoleAssignment.copy(str);
    }

    public final String component1() {
        return this.roleId;
    }

    public final ConnectionRoleAssignment copy(@zm6(name = "role_id") String str) {
        str.getClass();
        return new ConnectionRoleAssignment(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ConnectionRoleAssignment) && rg6.d(this.roleId, ((ConnectionRoleAssignment) obj).roleId);
    }

    public final String getRoleId() {
        return this.roleId;
    }

    public int hashCode() {
        return this.roleId.hashCode();
    }

    public String toString() {
        return oe9.m("ConnectionRoleAssignment(roleId=", this.roleId, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.roleId);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<ConnectionRoleAssignment> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ConnectionRoleAssignment createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ConnectionRoleAssignment(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ConnectionRoleAssignment[] newArray(int i) {
            return new ConnectionRoleAssignment[i];
        }
    }
}
