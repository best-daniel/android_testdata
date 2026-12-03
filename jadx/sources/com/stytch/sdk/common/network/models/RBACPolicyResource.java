package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.ih1;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class RBACPolicyResource implements Parcelable {
    private final List<String> actions;
    private final String description;
    private final String resourceId;
    public static final Parcelable.Creator<RBACPolicyResource> CREATOR = new Creator();
    public static final int $stable = 8;

    public RBACPolicyResource(@zm6(name = "resource_id") String str, String str2, List<String> list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.resourceId = str;
        this.description = str2;
        this.actions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RBACPolicyResource copy$default(RBACPolicyResource rBACPolicyResource, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = rBACPolicyResource.resourceId;
        }
        if ((i & 2) != 0) {
            str2 = rBACPolicyResource.description;
        }
        if ((i & 4) != 0) {
            list = rBACPolicyResource.actions;
        }
        return rBACPolicyResource.copy(str, str2, list);
    }

    public final String component1() {
        return this.resourceId;
    }

    public final String component2() {
        return this.description;
    }

    public final List<String> component3() {
        return this.actions;
    }

    public final RBACPolicyResource copy(@zm6(name = "resource_id") String str, String str2, List<String> list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        return new RBACPolicyResource(str, str2, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RBACPolicyResource)) {
            return false;
        }
        RBACPolicyResource rBACPolicyResource = (RBACPolicyResource) obj;
        return rg6.d(this.resourceId, rBACPolicyResource.resourceId) && rg6.d(this.description, rBACPolicyResource.description) && rg6.d(this.actions, rBACPolicyResource.actions);
    }

    public final List<String> getActions() {
        return this.actions;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public int hashCode() {
        return this.actions.hashCode() + ksb.h(this.resourceId.hashCode() * 31, 31, this.description);
    }

    public String toString() {
        String str = this.resourceId;
        String str2 = this.description;
        return ih1.k(ch0.o("RBACPolicyResource(resourceId=", str, ", description=", str2, ", actions="), this.actions, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.resourceId);
        parcel.writeString(this.description);
        parcel.writeStringList(this.actions);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<RBACPolicyResource> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RBACPolicyResource createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new RBACPolicyResource(parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RBACPolicyResource[] newArray(int i) {
            return new RBACPolicyResource[i];
        }
    }
}
