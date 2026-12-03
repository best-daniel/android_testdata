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
public final class RBACEmailImplicitRoleAssignment implements Parcelable {
    private final String domain;
    private final String roleId;
    public static final Parcelable.Creator<RBACEmailImplicitRoleAssignment> CREATOR = new Creator();
    public static final int $stable = 8;

    public RBACEmailImplicitRoleAssignment(@zm6(name = "role_id") String str, String str2) {
        str.getClass();
        str2.getClass();
        this.roleId = str;
        this.domain = str2;
    }

    public static /* synthetic */ RBACEmailImplicitRoleAssignment copy$default(RBACEmailImplicitRoleAssignment rBACEmailImplicitRoleAssignment, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = rBACEmailImplicitRoleAssignment.roleId;
        }
        if ((i & 2) != 0) {
            str2 = rBACEmailImplicitRoleAssignment.domain;
        }
        return rBACEmailImplicitRoleAssignment.copy(str, str2);
    }

    public final String component1() {
        return this.roleId;
    }

    public final String component2() {
        return this.domain;
    }

    public final RBACEmailImplicitRoleAssignment copy(@zm6(name = "role_id") String str, String str2) {
        str.getClass();
        str2.getClass();
        return new RBACEmailImplicitRoleAssignment(str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RBACEmailImplicitRoleAssignment)) {
            return false;
        }
        RBACEmailImplicitRoleAssignment rBACEmailImplicitRoleAssignment = (RBACEmailImplicitRoleAssignment) obj;
        return rg6.d(this.roleId, rBACEmailImplicitRoleAssignment.roleId) && rg6.d(this.domain, rBACEmailImplicitRoleAssignment.domain);
    }

    public final String getDomain() {
        return this.domain;
    }

    public final String getRoleId() {
        return this.roleId;
    }

    public int hashCode() {
        return this.domain.hashCode() + (this.roleId.hashCode() * 31);
    }

    public String toString() {
        return px3.j("RBACEmailImplicitRoleAssignment(roleId=", this.roleId, ", domain=", this.domain, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.roleId);
        parcel.writeString(this.domain);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<RBACEmailImplicitRoleAssignment> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RBACEmailImplicitRoleAssignment createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new RBACEmailImplicitRoleAssignment(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RBACEmailImplicitRoleAssignment[] newArray(int i) {
            return new RBACEmailImplicitRoleAssignment[i];
        }
    }
}
