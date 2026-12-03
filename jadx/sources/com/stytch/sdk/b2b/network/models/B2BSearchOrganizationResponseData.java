package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class B2BSearchOrganizationResponseData implements Parcelable {
    private final InternalOrganizationData organization;
    public static final Parcelable.Creator<B2BSearchOrganizationResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ B2BSearchOrganizationResponseData(InternalOrganizationData internalOrganizationData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : internalOrganizationData);
    }

    public static /* synthetic */ B2BSearchOrganizationResponseData copy$default(B2BSearchOrganizationResponseData b2BSearchOrganizationResponseData, InternalOrganizationData internalOrganizationData, int i, Object obj) {
        if ((i & 1) != 0) {
            internalOrganizationData = b2BSearchOrganizationResponseData.organization;
        }
        return b2BSearchOrganizationResponseData.copy(internalOrganizationData);
    }

    public final InternalOrganizationData component1() {
        return this.organization;
    }

    public final B2BSearchOrganizationResponseData copy(InternalOrganizationData internalOrganizationData) {
        return new B2BSearchOrganizationResponseData(internalOrganizationData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof B2BSearchOrganizationResponseData) && rg6.d(this.organization, ((B2BSearchOrganizationResponseData) obj).organization);
    }

    public final InternalOrganizationData getOrganization() {
        return this.organization;
    }

    public int hashCode() {
        InternalOrganizationData internalOrganizationData = this.organization;
        if (internalOrganizationData == null) {
            return 0;
        }
        return internalOrganizationData.hashCode();
    }

    public String toString() {
        return "B2BSearchOrganizationResponseData(organization=" + this.organization + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        InternalOrganizationData internalOrganizationData = this.organization;
        if (internalOrganizationData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            internalOrganizationData.writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BSearchOrganizationResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSearchOrganizationResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new B2BSearchOrganizationResponseData(parcel.readInt() == 0 ? null : InternalOrganizationData.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSearchOrganizationResponseData[] newArray(int i) {
            return new B2BSearchOrganizationResponseData[i];
        }
    }

    public B2BSearchOrganizationResponseData(InternalOrganizationData internalOrganizationData) {
        this.organization = internalOrganizationData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public B2BSearchOrganizationResponseData() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
