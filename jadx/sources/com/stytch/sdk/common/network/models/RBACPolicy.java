package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.dwd;
import defpackage.in6;
import defpackage.ov2;
import defpackage.rg6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class RBACPolicy implements Parcelable {
    private final List<RBACPolicyResource> resources;
    private final List<RBACPolicyRole> roles;
    public static final Parcelable.Creator<RBACPolicy> CREATOR = new Creator();
    public static final int $stable = 8;

    public RBACPolicy(List<RBACPolicyRole> list, List<RBACPolicyResource> list2) {
        list.getClass();
        list2.getClass();
        this.roles = list;
        this.resources = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RBACPolicy copy$default(RBACPolicy rBACPolicy, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = rBACPolicy.roles;
        }
        if ((i & 2) != 0) {
            list2 = rBACPolicy.resources;
        }
        return rBACPolicy.copy(list, list2);
    }

    public final Map<String, Map<String, Boolean>> allPermissionsForCaller(List<String> list) {
        list.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (RBACPolicyResource rBACPolicyResource : this.resources) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (String str : rBACPolicyResource.getActions()) {
                linkedHashMap2.put(str, Boolean.valueOf(callerIsAuthorized(list, rBACPolicyResource.getResourceId(), str)));
            }
            linkedHashMap.put(rBACPolicyResource.getResourceId(), linkedHashMap2);
        }
        return linkedHashMap;
    }

    public final boolean callerIsAuthorized(List<String> list, String str, String str2) {
        Object obj;
        RBACPermission rBACPermission;
        list.getClass();
        str.getClass();
        str2.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            RBACPolicyRole rBACPolicyRole = getRolesByID().get((String) it.next());
            if (rBACPolicyRole != null) {
                arrayList.add(rBACPolicyRole);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            ov2.A(arrayList2, ((RBACPolicyRole) obj2).getPermissions());
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            if (rg6.d(((RBACPermission) obj3).getResourceId(), str)) {
                arrayList3.add(obj3);
            }
        }
        int size3 = arrayList3.size();
        int i3 = 0;
        do {
            if (i3 >= size3) {
                obj = null;
                break;
            }
            obj = arrayList3.get(i3);
            i3++;
            rBACPermission = (RBACPermission) obj;
            if (rBACPermission.getActions().contains(str2)) {
                break;
            }
        } while (!rBACPermission.getActions().contains("*"));
        return ((RBACPermission) obj) != null;
    }

    public final List<RBACPolicyRole> component1() {
        return this.roles;
    }

    public final List<RBACPolicyResource> component2() {
        return this.resources;
    }

    public final RBACPolicy copy(List<RBACPolicyRole> list, List<RBACPolicyResource> list2) {
        list.getClass();
        list2.getClass();
        return new RBACPolicy(list, list2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RBACPolicy)) {
            return false;
        }
        RBACPolicy rBACPolicy = (RBACPolicy) obj;
        return rg6.d(this.roles, rBACPolicy.roles) && rg6.d(this.resources, rBACPolicy.resources);
    }

    public final List<RBACPolicyResource> getResources() {
        return this.resources;
    }

    public final List<RBACPolicyRole> getRoles() {
        return this.roles;
    }

    public final Map<String, RBACPolicyRole> getRolesByID() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (RBACPolicyRole rBACPolicyRole : this.roles) {
            linkedHashMap.put(rBACPolicyRole.getRoleId(), rBACPolicyRole);
        }
        return linkedHashMap;
    }

    public int hashCode() {
        return this.resources.hashCode() + (this.roles.hashCode() * 31);
    }

    public String toString() {
        return "RBACPolicy(roles=" + this.roles + ", resources=" + this.resources + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Iterator itQ = ch0.q(this.roles, parcel);
        while (itQ.hasNext()) {
            ((RBACPolicyRole) itQ.next()).writeToParcel(parcel, i);
        }
        Iterator itQ2 = ch0.q(this.resources, parcel);
        while (itQ2.hasNext()) {
            ((RBACPolicyResource) itQ2.next()).writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<RBACPolicy> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RBACPolicy createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            int iG = 0;
            int iG2 = 0;
            while (iG2 != i) {
                iG2 = dwd.g(RBACPolicyRole.CREATOR, parcel, arrayList, iG2, 1);
            }
            int i2 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i2);
            while (iG != i2) {
                iG = dwd.g(RBACPolicyResource.CREATOR, parcel, arrayList2, iG, 1);
            }
            return new RBACPolicy(arrayList, arrayList2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RBACPolicy[] newArray(int i) {
            return new RBACPolicy[i];
        }
    }
}
