package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.dwd;
import defpackage.in6;
import defpackage.rg6;
import defpackage.zm6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class B2BSCIMGetConnectionGroupsResponseData implements Parcelable {
    private final String nextCursor;
    private final List<SCIMGroup> scimGroups;
    public static final Parcelable.Creator<B2BSCIMGetConnectionGroupsResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public B2BSCIMGetConnectionGroupsResponseData(@zm6(name = "scim_groups") List<SCIMGroup> list, @zm6(name = "next_cursor") String str) {
        list.getClass();
        this.scimGroups = list;
        this.nextCursor = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ B2BSCIMGetConnectionGroupsResponseData copy$default(B2BSCIMGetConnectionGroupsResponseData b2BSCIMGetConnectionGroupsResponseData, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = b2BSCIMGetConnectionGroupsResponseData.scimGroups;
        }
        if ((i & 2) != 0) {
            str = b2BSCIMGetConnectionGroupsResponseData.nextCursor;
        }
        return b2BSCIMGetConnectionGroupsResponseData.copy(list, str);
    }

    public final List<SCIMGroup> component1() {
        return this.scimGroups;
    }

    public final String component2() {
        return this.nextCursor;
    }

    public final B2BSCIMGetConnectionGroupsResponseData copy(@zm6(name = "scim_groups") List<SCIMGroup> list, @zm6(name = "next_cursor") String str) {
        list.getClass();
        return new B2BSCIMGetConnectionGroupsResponseData(list, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B2BSCIMGetConnectionGroupsResponseData)) {
            return false;
        }
        B2BSCIMGetConnectionGroupsResponseData b2BSCIMGetConnectionGroupsResponseData = (B2BSCIMGetConnectionGroupsResponseData) obj;
        return rg6.d(this.scimGroups, b2BSCIMGetConnectionGroupsResponseData.scimGroups) && rg6.d(this.nextCursor, b2BSCIMGetConnectionGroupsResponseData.nextCursor);
    }

    public final String getNextCursor() {
        return this.nextCursor;
    }

    public final List<SCIMGroup> getScimGroups() {
        return this.scimGroups;
    }

    public int hashCode() {
        int iHashCode = this.scimGroups.hashCode() * 31;
        String str = this.nextCursor;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "B2BSCIMGetConnectionGroupsResponseData(scimGroups=" + this.scimGroups + ", nextCursor=" + this.nextCursor + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Iterator itQ = ch0.q(this.scimGroups, parcel);
        while (itQ.hasNext()) {
            ((SCIMGroup) itQ.next()).writeToParcel(parcel, i);
        }
        parcel.writeString(this.nextCursor);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BSCIMGetConnectionGroupsResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSCIMGetConnectionGroupsResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            int iG = 0;
            while (iG != i) {
                iG = dwd.g(SCIMGroup.CREATOR, parcel, arrayList, iG, 1);
            }
            return new B2BSCIMGetConnectionGroupsResponseData(arrayList, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSCIMGetConnectionGroupsResponseData[] newArray(int i) {
            return new B2BSCIMGetConnectionGroupsResponseData[i];
        }
    }

    public /* synthetic */ B2BSCIMGetConnectionGroupsResponseData(List list, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? null : str);
    }
}
