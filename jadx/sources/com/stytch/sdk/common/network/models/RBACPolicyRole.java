package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.dwd;
import defpackage.ih1;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class RBACPolicyRole implements Parcelable {
    private final String description;
    private final List<RBACPermission> permissions;
    private final String roleId;
    public static final Parcelable.Creator<RBACPolicyRole> CREATOR = new Creator();
    public static final int $stable = 8;

    public RBACPolicyRole(@zm6(name = "role_id") String str, String str2, List<RBACPermission> list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.roleId = str;
        this.description = str2;
        this.permissions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RBACPolicyRole copy$default(RBACPolicyRole rBACPolicyRole, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = rBACPolicyRole.roleId;
        }
        if ((i & 2) != 0) {
            str2 = rBACPolicyRole.description;
        }
        if ((i & 4) != 0) {
            list = rBACPolicyRole.permissions;
        }
        return rBACPolicyRole.copy(str, str2, list);
    }

    public final String component1() {
        return this.roleId;
    }

    public final String component2() {
        return this.description;
    }

    public final List<RBACPermission> component3() {
        return this.permissions;
    }

    public final RBACPolicyRole copy(@zm6(name = "role_id") String str, String str2, List<RBACPermission> list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        return new RBACPolicyRole(str, str2, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RBACPolicyRole)) {
            return false;
        }
        RBACPolicyRole rBACPolicyRole = (RBACPolicyRole) obj;
        return rg6.d(this.roleId, rBACPolicyRole.roleId) && rg6.d(this.description, rBACPolicyRole.description) && rg6.d(this.permissions, rBACPolicyRole.permissions);
    }

    public final String getDescription() {
        return this.description;
    }

    public final List<RBACPermission> getPermissions() {
        return this.permissions;
    }

    public final String getRoleId() {
        return this.roleId;
    }

    public int hashCode() {
        return this.permissions.hashCode() + ksb.h(this.roleId.hashCode() * 31, 31, this.description);
    }

    public String toString() {
        String str = this.roleId;
        String str2 = this.description;
        return ih1.k(ch0.o("RBACPolicyRole(roleId=", str, ", description=", str2, ", permissions="), this.permissions, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.roleId);
        parcel.writeString(this.description);
        Iterator itQ = ch0.q(this.permissions, parcel);
        while (itQ.hasNext()) {
            ((RBACPermission) itQ.next()).writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<RBACPolicyRole> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RBACPolicyRole createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            int iG = 0;
            while (iG != i) {
                iG = dwd.g(RBACPermission.CREATOR, parcel, arrayList, iG, 1);
            }
            return new RBACPolicyRole(string, string2, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RBACPolicyRole[] newArray(int i) {
            return new RBACPolicyRole[i];
        }
    }
}
