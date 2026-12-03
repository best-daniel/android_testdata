package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.rg6;
import defpackage.zm6;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class RBACPermission implements Parcelable {
    private final List<String> actions;
    private final String resourceId;
    public static final Parcelable.Creator<RBACPermission> CREATOR = new Creator();
    public static final int $stable = 8;

    public RBACPermission(@zm6(name = "resource_id") String str, List<String> list) {
        str.getClass();
        list.getClass();
        this.resourceId = str;
        this.actions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RBACPermission copy$default(RBACPermission rBACPermission, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = rBACPermission.resourceId;
        }
        if ((i & 2) != 0) {
            list = rBACPermission.actions;
        }
        return rBACPermission.copy(str, list);
    }

    public final String component1() {
        return this.resourceId;
    }

    public final List<String> component2() {
        return this.actions;
    }

    public final RBACPermission copy(@zm6(name = "resource_id") String str, List<String> list) {
        str.getClass();
        list.getClass();
        return new RBACPermission(str, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RBACPermission)) {
            return false;
        }
        RBACPermission rBACPermission = (RBACPermission) obj;
        return rg6.d(this.resourceId, rBACPermission.resourceId) && rg6.d(this.actions, rBACPermission.actions);
    }

    public final List<String> getActions() {
        return this.actions;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public int hashCode() {
        return this.actions.hashCode() + (this.resourceId.hashCode() * 31);
    }

    public String toString() {
        return "RBACPermission(resourceId=" + this.resourceId + ", actions=" + this.actions + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.resourceId);
        parcel.writeStringList(this.actions);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<RBACPermission> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RBACPermission createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new RBACPermission(parcel.readString(), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RBACPermission[] newArray(int i) {
            return new RBACPermission[i];
        }
    }
}
